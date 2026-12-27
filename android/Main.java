package mx.solecito.dinerito;
import android.app.*;
import android.appwidget.*;
import android.content.*;
import android.net.Uri;
import android.os.Bundle;
import android.view.*;
import android.webkit.*;
import android.widget.Toast;
import java.io.*;

public class Main extends Activity {
    WebView web;
    boolean ready,add;
    ValueCallback<Uri[]> chooser;
    void message(String t){Toast.makeText(this,t,Toast.LENGTH_LONG).show();}
    public class Bridge {
        @JavascriptInterface public String read(){return Balance.load(Main.this);}
        @JavascriptInterface public boolean write(String json){
            boolean ok=getSharedPreferences("solo",0).edit().putString("db",json).commit();
            if(ok)Balance.refresh(Main.this);
            return ok;
        }
        @JavascriptInterface public void pin(){runOnUiThread(()->{
            AppWidgetManager m=AppWidgetManager.getInstance(Main.this);
            if(!m.isRequestPinAppWidgetSupported()||!m.requestPinAppWidget(new ComponentName(Main.this,Balance.class),null,null))
                message("Mantén pulsado el inicio y elige Widgets → Solecito");
        });}
        @JavascriptInterface public void backup(){runOnUiThread(()->startActivityForResult(
            new Intent(Intent.ACTION_CREATE_DOCUMENT).setType("application/json").addCategory(Intent.CATEGORY_OPENABLE)
            .putExtra(Intent.EXTRA_TITLE,"Mi-dinerito-Solecito.json"),22));}
    }
    void openEntry(){
        if(!ready||!add)return;
        add=false;
        web.requestFocus();
        web.evaluateJavascript("if(modal.open)modal.close();checkDay();month=today().slice(0,7);page(0);$('line').scrollIntoView({block:'center'});$('line').focus()",x->{
            ((android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE)).showSoftInput(web,0);
        });
    }
    @Override protected void onNewIntent(Intent i){super.onNewIntent(i);add=i.getBooleanExtra("add",false);openEntry();}
    @Override public void onCreate(Bundle state){
        super.onCreate(state);
        add=getIntent().getBooleanExtra("add",false);
        web=new WebView(this);
        web.setOnApplyWindowInsetsListener((v,w)->{
            v.setPadding(w.getSystemWindowInsetLeft(),w.getSystemWindowInsetTop(),w.getSystemWindowInsetRight(),w.getSystemWindowInsetBottom());
            return w.consumeSystemWindowInsets();
        });
        setContentView(web);
        WebSettings prefs=web.getSettings();
        prefs.setAllowFileAccess(false);
        prefs.setAllowContentAccess(false);
        prefs.setBlockNetworkLoads(true);
        prefs.setJavaScriptEnabled(true);
        web.addJavascriptInterface(new Bridge(),"Phone");
        web.setWebViewClient(new WebViewClient(){
            public boolean shouldOverrideUrlLoading(WebView w,WebResourceRequest req){return true;}
            public void onPageFinished(WebView w,String s){ready=true;openEntry();}
        });
        web.setWebChromeClient(new WebChromeClient(){
            public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> cb,FileChooserParams params){
                if(chooser!=null)chooser.onReceiveValue(null);
                chooser=cb;
                startActivityForResult(new Intent(Intent.ACTION_OPEN_DOCUMENT).setType("*/*").addCategory(Intent.CATEGORY_OPENABLE),21);
                return true;
            }
        });
        web.loadUrl("file:///android_asset/index.html");
        Balance.refresh(this);
    }
    @Override protected void onActivityResult(int req,int result,Intent data){
        super.onActivityResult(req,result,data);
        Uri uri=result==RESULT_OK&&data!=null?data.getData():null;
        if(req==21&&chooser!=null){chooser.onReceiveValue(uri==null?null:new Uri[]{uri});chooser=null;}
        if(req==22&&uri!=null){
            try(OutputStream out=getContentResolver().openOutputStream(uri)){
                out.write(Balance.load(this).getBytes("UTF-8"));message("Respaldo guardado");
            }catch(Exception e){message("No se pudo guardar el respaldo");}
        }
    }
}
