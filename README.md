# Challenge QA Serenity

## Descripción del Proyecto

Este proyecto es un desafío de QA (Quality Assurance) que implementa pruebas automatizadas end-to-end (E2E) para el flujo de compras en el sitio web de SauceDemo utilizando el patrón de diseño ScreenPlay con Serenity BDD y Cucumber. El objetivo es validar el proceso completo de login, agregar productos al carrito, completar el checkout y verificar la confirmación de la compra.

## Tecnologías Utilizadas

- **Java**: Lenguaje de programación principal (versión recomendada: 17).
- **Gradle**: Herramienta de construcción y gestión de dependencias (versión del wrapper incluida).
- **Serenity BDD**: Framework para pruebas BDD y reportes (versión 2.5.0 para core, 3.6.12 para ScreenPlay, 3.6.23 para Cucumber).
- **Cucumber**: Framework para escribir y ejecutar pruebas en lenguaje natural (versión 6.10.4 para Java y JUnit).
- **JUnit**: Framework de pruebas unitarias (versión 4.13.2).
- **WebDriverManager**: Gestión automática de drivers de navegadores (versión 5.5.3).
- **SLF4J**: Framework de logging (versión 2.0.7).

## Requisitos para la Ejecución

- **Java Development Kit (JDK)**: Versión 17 instalada y configurada en el PATH.
- **Gradle**: No es necesario instalarlo globalmente, ya que se incluye el wrapper (`gradlew` para Unix/Linux/Mac, `gradlew.bat` para Windows).
- **Navegador Web**: Chrome, Firefox u otro soportado por Selenium WebDriver (WebDriverManager se encarga de descargar el driver automáticamente).
- **Sistema Operativo**: Compatible con Windows, macOS o Linux.

## Pasos para Ejecutar el Proyecto

1. **Clonar o descargar el repositorio**: Asegúrate de tener el proyecto en tu máquina local.

2. **Navegar al directorio del proyecto**:
   ```
   cd challenge-qa-serenity
   ```````

3. **Ejecutar las pruebas**:
   - En Windows: `gradlew.bat test`
   - En Unix/Linux/Mac: `./gradlew test`

   Esto ejecutará los escenarios definidos en los archivos `.feature` de Cucumber, utilizando el runner `EjecutarLogin.java`.

4. **Verificar los resultados**: Después de la ejecución, los reportes se generarán automáticamente en el directorio `target/site/serenity/`.

## Estructura del Proyecto

El proyecto sigue el patrón de diseño **ScreenPlay**, que promueve la separación de responsabilidades y la reutilización de código en pruebas automatizadas. A continuación, se presenta un mapa de la estructura de directorios y archivos principales:

```
challenge-qa-serenity/
├── build.gradle                           # Archivo de configuración de Gradle con dependencias y plugins
├── settings.gradle                        # Configuración del nombre del proyecto
├── gradlew                                # Script del wrapper de Gradle para Unix/Linux/Mac
├── gradlew.bat                            # Script del wrapper de Gradle para Windows
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── saucedemo/              # Código fuente principal
│   │               ├── actores/            # Define los actores (usuarios) que interactúan con la aplicación
│   │               │   └── ActorUsuario.java  # Representa al usuario que realiza las acciones
│   │               ├── tasks/              # Contiene las tareas (acciones) que los actores pueden realizar
│   │               │   ├── TareaDeLogin.java
│   │               │   ├── TareaDeAgregarAlCarrito.java
│   │               │   └── TareaFinalizarComprar.java
│   │               ├── questions/          # Define las preguntas (verificaciones) que los actores hacen para validar el estado
│   │               │   └── PreguntaMensajeConfirmacion.java
│   │               ├── interfaces/         # Interfaces que definen los elementos de la página web (localizadores)
│   │               │   ├── LoginInterface.java
│   │               │   └── CarritoInterface.java
│   │               ├── models/             # Modelos de datos (DTOs) para representar información utilizada en las pruebas
│   │               │   ├── DTOLogin.java
│   │               │   └── DTOFormulario.java
│   │               └── utils/              # Utilidades auxiliares
│   │                   └── TestContext.java  # Gestiona el contexto del test y el driver de Selenium
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── saucedemo/              # Código de pruebas
│       │           ├── features/           # Archivos .feature de Cucumber que describen los escenarios en Gherkin
│       │           │   └── login.feature   # Escenario principal que cubre el flujo completo de compras
│       │           ├── stepdefinitions/    # Definiciones de pasos que conectan Gherkin con código Java
│       │           │   ├── PasosLogin.java
│       │           │   ├── PasosAgregarAlCarrito.java
│       │           │   ├── PasosCompletarCheckout.java
│       │           │   └── PasosCompletarCompra.java
│       │           └── runner/             # Clases runner para ejecutar las pruebas
│       │               └── EjecutarLogin.java  # Configurado con CucumberWithSerenity
│       └── resources/                      # Recursos de configuración
│           ├── serenity.properties         # Configuración de Serenity BDD (reportes, capturas, etc.)
│           └── cucumber.properties         # Configuración de Cucumber (publicación, snippets, etc.)
└── target/
    └── site/
        └── serenity/                       # Directorio de reportes generados por Serenity
            ├── index.html                 # Reporte principal HTML
            ├── *.json                     # Datos estructurados para integración
            ├── *.png                      # Capturas de pantalla
            └── *_screenshots.html         # Páginas con agrupaciones de screenshots
```

## Archivos Importantes

- **`build.gradle`**: Define las dependencias, plugins y configuración de construcción.
- **`src/test/resources/serenity.properties`**: Configura el comportamiento de Serenity (reportes, capturas de pantalla).
- **`src/test/resources/cucumber.properties`**: Configura Cucumber para la ejecución de features.
- **`src/test/java/com/saucedemo/runner/EjecutarLogin.java`**: Punto de entrada para ejecutar las pruebas.
- **`src/test/java/com/saucedemo/features/login.feature`**: Escenario principal que describe el flujo de compras.

## Reportes de Serenity

Después de ejecutar las pruebas, Serenity genera reportes detallados en el directorio `target/site/serenity/`. Los reportes incluyen:

- **Archivos HTML**: Reportes visuales con resúmenes de pruebas, pasos ejecutados, capturas de pantalla y detalles de fallos. Ejemplos: `index.html`, archivos específicos por escenario.
- **Archivos JSON**: Datos estructurados para integración con otras herramientas (ej. CI/CD).
- **Capturas de Pantalla (PNG)**: Imágenes tomadas durante la ejecución, especialmente en caso de fallos o según la configuración (`FOR_EACH_ACTION`).
- **Archivos de Screenshots HTML**: Páginas que agrupan las capturas de pantalla por escenario.

Para acceder a los reportes, abre `target/site/serenity/index.html` en un navegador web después de la ejecución.
