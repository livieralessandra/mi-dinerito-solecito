#!/bin/bash
set -eu
cd "$(dirname "$0")"
export PATH="$ANDROID_HOME/build-tools/35.0.0:$PATH"
jar="$ANDROID_HOME/platforms/android-35/android.jar"
out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT
mkdir -p "$out"/{assets,classes,res/drawable-nodpi}
cp -R res/* "$out/res/"
cp ../icon-192.png "$out/res/drawable-nodpi/sun.png"
python3 - "$out" <<'PY'
import sys,pathlib
s=pathlib.Path('../index.html').read_text()
s=s.replace('localStorage.getItem(key)','Phone.read()').replace('localStorage.setItem(key,JSON.stringify(next))','if(!Phone.write(JSON.stringify(next)))throw Error()')
s=s.replace('<footer>',"""<button class="soft" style="margin:0 auto 18px" onclick="Phone.pin()">☀ Agregar widget al inicio</button><footer>""").replace('este navegador','esta app')
s=s.replace('onclick="backup()"','onclick="Phone.backup()"')
s='\n'.join(l for l in s.splitlines() if 'serviceWorker' not in l and not l.startswith('<link '))
pathlib.Path(sys.argv[1]+'/assets/index.html').write_text(s)
PY
aapt2 compile --dir "$out/res" -o "$out/res.zip"
aapt2 link -I "$jar" --manifest AndroidManifest.xml --java "$out" -A "$out/assets" -o "$out/app.apk" "$out/res.zip"
if [[ -n "${ECJ:-}" ]]; then compiler=(java -jar "$ECJ");else compiler=(javac);fi
"${compiler[@]}" -encoding UTF-8 -source 8 -target 8 -classpath "$jar" -d "$out/classes" *.java "$out/mx/solecito/dinerito/R.java"
d8 --min-api 26 --lib "$jar" --output "$out" "$out"/classes/mx/solecito/dinerito/*.class
(cd "$out";zip -q app.apk classes.dex)
zipalign -f 4 "$out/app.apk" "$out/aligned.apk"
apksigner sign --ks "$KEYSTORE" --ks-pass env:KS_PASS --out ../Solecito.apk "$out/aligned.apk"
apksigner verify --verbose ../Solecito.apk
