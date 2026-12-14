# Swag Labs: pruebas E2E en Android

Pruebas automatizadas de la app de demostración **Swag Labs** (Sauce Labs), escritas en Gherkin en español.

**Tecnologías:** Java 17 · Appium 3 (UiAutomator2) · Selenium 4 · Cucumber 7 · JUnit 5 · Maven

**Última ejecución local:** 17 pruebas, 0 fallos, en un emulador Pixel 8 Pro.

## Capturas

| Compra exitosa | Dos productos en el carrito | Carrito vacío |
|:---:|:---:|:---:|
| <img src="docs/capturas/compra-exitosa.png" width="220" alt="Confirmación de la compra"> | <img src="docs/capturas/carrito-dos-productos.png" width="220" alt="Carrito con dos productos"> | <img src="docs/capturas/carrito-vacio.png" width="220" alt="Carrito vacío"> |

| Checkout sin nombre | Usuario bloqueado | Contraseña incorrecta |
|:---:|:---:|:---:|
| <img src="docs/capturas/checkout-sin-nombre.png" width="220" alt="Error: First Name is required"> | <img src="docs/capturas/usuario-bloqueado.png" width="220" alt="Error de usuario bloqueado"> | <img src="docs/capturas/login-clave-incorrecta.png" width="220" alt="Error de contraseña incorrecta"> |

## Qué se prueba

| Archivo | Casos |
|---|---|
| `compra.feature` | Compra completa y usuario bloqueado |
| `login.feature` | Usuario vacío, contraseña vacía, contraseña incorrecta y cierre de sesión |
| `carrito.feature` | Agregar dos productos, quitar un producto y checkout sin nombre |
| `catalogo.feature` | Ordenar por nombre y precio, y ver el detalle de un producto |
| `checkout.feature` | Apellido vacío, código postal vacío, total con impuestos y seguir comprando |

## Requisitos

- JDK 17 y Maven (IntelliJ IDEA ya incluye Maven)
- Node.js y Android SDK
- Un emulador encendido con Swag Labs instalada (el APK no está en este repositorio)
- Variables de entorno `JAVA_HOME` y `ANDROID_HOME`

## Cómo ejecutarlo

1. Instala Appium y su driver (solo la primera vez):

   ```powershell
   npm install -g appium
   appium driver install uiautomator2
   ```

2. Inicia Appium y deja esa terminal abierta:

   ```powershell
   appium
   ```

   En Windows también puedes usar `start-appium.ps1`, que lee `JAVA_HOME` y `ANDROID_HOME` de las variables de tu usuario.

3. En otra terminal, ejecuta las pruebas:

   ```powershell
   mvn test
   ```

   También puedes ejecutar `RunCucumberTest` desde IntelliJ.

4. Abre el reporte con capturas: `target/cucumber-report.html`.

Para usar otro dispositivo, cambia `device.name` en `src/test/resources/config.properties`. El nombre aparece con `adb devices`.

## Estructura

```text
src/test/
├── java/com/qa/
│   ├── driver/   Conexión con Appium
│   ├── hooks/    Inicio, cierre y capturas
│   ├── pages/    Pantallas de la app (Page Objects)
│   ├── runner/   Ejecución de Cucumber
│   └── steps/    Pasos de Gherkin
└── resources/
    ├── features/ Escenarios
    └── config.properties
```

## Notas

- La app muestra "THANK YOU FOR YOU ORDER", con esa errata. La prueba comprueba el texto tal como aparece.
- Los usuarios y la contraseña son los datos públicos de la demo.
