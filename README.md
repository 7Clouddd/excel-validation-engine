# Excel Validation Engine

Aplicación web desarrollada en Java para validar archivos Excel antes de importar información a sistemas empresariales.

El proyecto busca prevenir errores de calidad de datos, identificando registros inválidos, columnas faltantes, campos obligatorios vacíos y otros problemas frecuentes en procesos de carga masiva.

## Estado del proyecto

> En desarrollo.

Actualmente se encuentra implementada la estructura inicial del proyecto, la interfaz web y los modelos utilizados para representar los resultados de validación.

## Objetivos

- Reducir errores durante la importación de información.
- Detectar registros inválidos antes de procesarlos.
- Centralizar diferentes reglas de validación.
- Entregar información clara sobre cada error detectado.
- Permitir la reutilización del motor en distintos procesos empresariales.

## Funcionalidades planificadas

- Carga de archivos `.xls` y `.xlsx`.
- Validación de campos obligatorios.
- Validación de RUT chileno.
- Validación de correos electrónicos.
- Detección de registros duplicados.
- Validación de fechas.
- Validación de montos y valores numéricos.
- Detección de columnas faltantes.
- Configuración de reglas por columna.
- Generación de un archivo con registros válidos.
- Generación de un archivo con registros incorrectos.
- Detalle de fila, columna, valor y descripción de cada error.
- Estadísticas generales de validación.

## Tecnologías

- Java 8.
- Spring Boot 2.7.18.
- Spring MVC.
- Thymeleaf.
- Apache POI.
- Maven.
- Lombok.
- JUnit 5.
- HTML y CSS.
