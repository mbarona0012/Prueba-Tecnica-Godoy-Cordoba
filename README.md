# Prueba de automatizacion Godoy Cordoba

En este proyecto se automatiza la pagina de  **Bioseguridad Godoy Córdoba**, incluye las clases:

1. **EjecucionPrueba**: Login y registro de usuario.
2. **PortalAdmin**: Login en portal administrativo, creación de sectores, temas, subtemas y preguntas.
3. **Evaluaciones**: Login.

Cada flujo se ejecuta en **en una pestaña aparte** y genera su propio PDF de evidencias con capturas las de pantalla una por pagina.

##  Requisitos para alnzar la auto

- Java 18.0.2.1 o superior.
- Maven o Gradle para manejar dependencias.
- Chromedriver instalado en el equipo.
- Librerías incluidas en `pom.xml` o `build.gradle`:
  - Selenium WebDriver
  - WebDriverManager (io.github.bonigarcia)
  - iText7 (para generación de PDFs)
  - Apache Commons IO (para manejo de archivos)

---

## Configuración de proyecto

1. Clonar o descargar el repositorio.
2. Crear la carpeta evidencias  en el directorio del proyecto:


## Esta carpeta almacenará todos los screenshots generados.

Verificar la configuración del perfil de Chrome en Inicio.java:

options.addArguments("Users/Usuario/AppData/Local/Google/Chrome");
options.addArguments("profile-directory=Profile 6");

estas se deben ajustar segun la ruta y el perfil del equipo

## Ejecución de la automatizacion

Abrir el proyecto en VS Code y abrir la carpeta raíz del proyecto

Ejecutar la clase Main

## La ejecución realizará los siguientes pasos en orden:

EjecucionPrueba abre Pestaña principal y ejecuta clase EjecucionPrueba, genera EjecucionPrueba.pdf

PortalAdmin abre Nueva pestaña y ejecuta clase PortalAdmin, URL, genera PortalAdmin.pdf

Evaluaciones abre Nueva pestaña y ejecuta clase Evaluaciones, genera Evaluaciones.pdf

Todos los PDFs se guardarán en el directorio del proyecto

Todas las capturas se guardan en la carpeta evidencias
