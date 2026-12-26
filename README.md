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
