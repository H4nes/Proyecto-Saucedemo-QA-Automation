# Proyecto de Pruebas Automatizadas - SauceDemo

Este proyecto contiene pruebas automatizadas para la aplicación web SauceDemo utilizando Selenium WebDriver, TestNG y Allure para la generación de reportes.

## Descripción

El proyecto automatiza pruebas funcionales en la página de SauceDemo, incluyendo:
- Inicio de sesión
- Agregar productos al carrito
- Remover productos del carrito
- Filtrar productos por precio

Las pruebas se ejecutan en modo headless (sin interfaz gráfica) para mayor eficiencia.

## Estructura del Proyecto

```
ProyectoSauceDemo/
├── src/
│   ├── main/java/          # Código fuente principal (vacío en este proyecto)
│   └── test/java/
│       ├── Pages/          # Clases Page Object Model
│       │   └── SaucePage.java  # Métodos para interactuar con la página de SauceDemo
│       └── Tests/          # Clases de pruebas
│           ├── BaseTest.java   # Configuración base para las pruebas
│           └── PrimerTest.java # Casos de prueba específicos
├── target/                 # Archivos compilados y reportes generados
├── allure-results/         # Resultados de las pruebas para Allure
├── pom.xml                 # Configuración de Maven
├── testng.xml              # Configuración de TestNG
└── README.md               # Este archivo
```

## Prerrequisitos

- Java 11 o superior
- Maven 3.6 o superior
- ChromeDriver (se descarga automáticamente con WebDriverManager)

## Instalación y Configuración

1. Clona o descarga el proyecto.
2. Asegúrate de tener Java y Maven instalados.
3. Ejecuta `mvn clean install` para descargar las dependencias.

## Ejecución de las Pruebas

### Ejecutar todas las pruebas con Maven
```bash
mvn test
```

### Ejecutar pruebas con TestNG
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Ejecutar una clase específica
```bash
mvn test -Dtest=PrimerTest
```

## Generación del Reporte de Allure

Después de ejecutar las pruebas, genera el reporte de Allure:

```bash
mvn allure:report
```

El reporte se generará en `target/allure-report/index.html`. Abre este archivo en tu navegador para ver el reporte interactivo.

### Servir el reporte en un servidor local
```bash
mvn allure:serve
```

Esto iniciará un servidor local y abrirá el reporte en tu navegador predeterminado.

## Tecnologías Utilizadas

- **Selenium WebDriver**: Para la automatización del navegador.
- **TestNG**: Framework para la ejecución de pruebas.
- **Allure**: Para la generación de reportes detallados.
- **WebDriverManager**: Para la gestión automática de drivers.
- **Maven**: Para la gestión de dependencias y construcción del proyecto.

## Configuración de las Pruebas

- Las pruebas se ejecutan en Chrome en modo headless.
- El login se realiza automáticamente con credenciales estándar.
- Los resultados se almacenan en `allure-results/` para generar reportes.

## Contribución

Para contribuir:
1. Realiza cambios en tu rama.
2. Ejecuta las pruebas para asegurar que pasan.
3. Genera el reporte y verifica que se actualice correctamente.

## Notas

- Las pruebas están diseñadas para ejecutarse en un entorno de CI/CD.
- Si encuentras problemas con el navegador, verifica la versión de Chrome y ChromeDriver.</content>
<parameter name="filePath">E:\Recursos\Trabajo\ProyectoSauceDemo\README.md
