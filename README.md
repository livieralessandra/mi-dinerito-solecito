# Mi dinerito · Solecito ☀️

[Abre la aplicación](https://livieralessandra.github.io/mi-dinerito-solecito/)

Registra una compra a la vez, por ejemplo “Coca 5” o “súper 1,200”. Toca un movimiento para cambiar su categoría, fecha o precio. El presupuesto reserva la meta de ahorro y avisa al alcanzar el 80 %, el 90 % y el límite. Al cambiar de mes aparece el cierre anterior.

## En el celular

- iPhone · Safari → Compartir → Agregar a Inicio → Abrir como app web → Agregar.
- Android · Chrome → ⋮ → Agregar a la pantalla principal → Instalar.
- [Abrir directamente en el campo de gastos](https://livieralessandra.github.io/mi-dinerito-solecito/?anotar=1).

El ícono abre la app. Las alertas aparecen dentro de ella. Después de la primera carga completa, el navegador puede conservar la app para usarla sin conexión.

## Datos y respaldos

El historial queda en el almacenamiento local del navegador o la app instalada. Instala antes de usarla. Para cambiar de sitio, dispositivo o navegador, descarga un respaldo en la versión anterior y usa **Recuperar respaldo** en la nueva. Importar reemplaza los registros actuales. Guarda la copia en privado. Nunca subas respaldos al repositorio. Los sitios de GitHub Pages del mismo origen comparten almacenamiento. Evita alojar código de terceros que no sea de confianza en el mismo dominio.

## Desarrollo

Aplicación estática sin dependencias. Ejecuta `python3 -m http.server 8000` desde la raíz y abre http://localhost:8000/. Para GitHub Pages utiliza la raíz de la rama main. El manifiesto y el service worker usan rutas relativas.

## Android con widget

[Descargar Solecito 1.0 para Android 8 o posterior](https://github.com/livieralessandra/mi-dinerito-solecito/raw/refs/heads/main/Solecito.apk)

Abre la app instalada desde el APK y toca **Agregar widget al inicio** al final de la pantalla. También puedes mantener presionada la pantalla de inicio y buscar Solecito en Widgets. Toca el saldo para abrir la app o **Anotar gasto** para registrar una compra. Las cifras son visibles para quien pueda ver la pantalla de inicio.

El widget lee los datos de la aplicación Android. Si usabas Chrome, descarga el respaldo en la web y recupéralo en la app Android antes de registrar compras nuevas. Las dos versiones no se sincronizan. Guarda un respaldo antes de desinstalar.

Para compilar desde la raíz usa JDK 17, Android SDK 35 con build-tools 35.0.0, Python 3 y zip. Define ANDROID_HOME, KEYSTORE (ruta absoluta a tu almacén de firma privado) y KS_PASS en tu entorno. Ejecuta `bash android/build.sh`. No subas claves ni respaldos.
