Proyecto de Automatización: Login Automation (Gradle + Cucumber + Selenium)
Este documento describe el proyecto de automatización de pruebas para el flujo de login en la página de demostración "The Internet Herokuapp". El objetivo es validar tanto el inicio de sesión exitoso como el fallido mediante escenarios definidos en Gherkin.
________________________________________
Descripción General
Este proyecto implementa pruebas automatizadas utilizando:
•	Java 17
•	Gradle
•	Cucumber (BDD)
•	Selenium WebDriver
•	JUnit 5
El enfoque está basado en Behavior Driven Development (BDD), donde los escenarios se describen en lenguaje natural y se ejecutan mediante step definitions en Java.
________________________________________
Estructura del Proyecto
src
 └── test
      ├── java
      │    └── com.nelson.automation
      │         ├── runners
      │         │     └── CucumberTestSuite.java
      │         ├── steps
      │         │     └── LoginSteps.java
      │         └── actions
      │               └── LoginActions.java
      └── resources
           └── features
                └── login.feature
________________________________________
Escenarios Automatizados
Login exitoso
•	Usuario válido: "tomsmith"
•	Contraseña válida: "SuperSecretPassword!"
•	Validación: mensaje de éxito
Login fallido
•	Usuario válido
•	Contraseña incorrecta
•	Validación: mensaje de error
________________________________________
Ejecución de las Pruebas
Para ejecutar los escenarios definidos en el archivo login.feature, utilice el siguiente comando desde la raíz del proyecto:
gradlew clean test
Esto ejecutará todos los escenarios definidos y validará los resultados esperados.
________________________________________
Tecnologías Utilizadas
Tecnología	Descripción
Java 17	Lenguaje de programación principal
Gradle	Sistema de construcción y gestión de dependencias
Cucumber	Framework BDD para definir escenarios en Gherkin
Selenium WebDriver	Automatización del navegador
JUnit 5	Motor de ejecución de pruebas
________________________________________
Requisitos Previos
•	Java 17 instalado
•	Gradle Wrapper incluido en el proyecto
•	Navegador Google Chrome o Firefox actualizado
________________________________________
Próximas Mejoras
•	Integración con Serenity BDD para reportes avanzados
•	Capturas de pantalla automáticas
•	Implementación de Page Objects más robustos
•	Ejecución paralela de pruebas
________________________________________
Autor
Nelson Niño
Proyecto de automatización con Gradle y Cucumber.
