
-----------------------------------EXCEL VALIDATOR---------------------------------
----------------------------------------------------------------------------------------------------------------------

Aplicación web desarrollada en Java y Spring Boot para validar archivos Excel de forma dinámica.
Permite cargar archivos .xls y .xlsx, detectar sus encabezados, seleccionar qué columnas se desean validar y mostrar los errores encontrados.
## Capturas

### Inicio
![Inicio](docs/inicio-index.png)

### Archivo cargado
![Archivo cargado](docs/archivo-cargado.png)

### Archivo filtrado
![Archivo filtrado](docs/archivo-filtrado.png)

### Apartado de ayuda
![Apartado de ayuda](docs/apartado-ayuda.png)

## Funcionalidades
---------------------
Carga de archivos Excel .xls y .xlsx
Carga mediante selector de archivo y drag and drop                                                          
Lectura de la primera hoja del archivo
Detección automática de encabezados
Selección dinámica de columnas a validar
Validación de RUT chileno
Detección de RUT duplicados
Validación de correo electrónico
Validación de montos
Validación de fechas
Validación de campos obligatorios
Ignora filas completamente vacías
Muestra total de registros válidos e incorrectos
Muestra detalle de errores por fila y columna
Permite descargar los errores en un archivo CSV
Incluye una página de ayuda para el usuario

## Archivos de ejemplo
El repositorio incluye archivos Excel de prueba en la carpeta examples.

## Tecnologías utilizadas
----------------------------
Java 8
Spring Boot 2.7
Maven
Apache POI
Lombok
Thymeleaf
HTML
CSS
JavaScript
JUnit

## Arquitectura
------------------
Controller → DomainService → Service → Validators
El Controller recibe las solicitudes HTTP y los archivos enviados desde la interfaz.
El DomainService coordina el flujo general de validación y realiza las comprobaciones iniciales del archivo.
El Service procesa el contenido del Excel, recorre las filas y ejecuta las validaciones correspondientes.
Los Validators contienen las reglas específicas para validar RUT, correo, monto, fecha y archivo.

## Flujo de funcionamiento
-----------------------------
El usuario selecciona o arrastra un archivo Excel.
El sistema lee los encabezados de la primera hoja.
La interfaz muestra las columnas detectadas.
El usuario selecciona las columnas que desea validar.
El archivo se envía al backend junto con la selección realizada.
El sistema procesa los registros y aplica las validaciones correspondientes.
Finalmente se muestran los registros válidos, incorrectos y el detalle de los errores encontrados.
Si existen errores, el usuario puede descargar un reporte en formato CSV.

## Validaciones
------------------
### RUT
Valida el formato y el dígito verificador de un RUT chileno.
También detecta RUT repetidos dentro de la misma columna.

### Correo
Valida que el valor tenga un formato de correo electrónico válido.

### Monto
Valida que el valor sea numérico y no sea negativo.

### Fecha
Valida que el contenido pueda ser interpretado correctamente como una fecha.

### Campo obligatorio
Las columnas seleccionadas por el usuario deben contener información.
Esto permite validar columnas genéricas como Documento, Cliente o Estado.

## Formatos soportados
.xls
.xlsx
El tamaño máximo permitido es de 10 MB.

## Resultado de la validación
El sistema muestra el total de registros procesados, los registros válidos, los registros incorrectos y el detalle de los errores encontrados.
Cada error informa la fila, la columna, el valor recibido y una descripción.
Ejemplo:
Fila: 10
Columna: RUT
Valor recibido: 50.016.008-0
Descripción: El RUT ingresado no es válido

## Reporte de errores

Cuando existen errores se puede descargar un archivo llamado reporte-errores.csv.
El reporte contiene la fila, columna, valor recibido y descripción del error.

## Ejecución

Requisitos:
JDK 8 o superior
Maven

## Compilar:
mvn clean compile

## Ejecutar:
mvn spring-boot:run

## Abrir en el navegador:
http://localhost:8080

## Estructura principal
src/main/java/cl/portafolio/excelvalidation
controller
model
service
validation

## Objetivo del proyecto
Este proyecto fue desarrollado como parte de mi portafolio profesional para aplicar conceptos de desarrollo backend con Java y Spring Boot.
Incluye procesamiento de archivos Excel, validaciones de negocio, manejo de errores, arquitectura por capas, integración entre frontend y backend y generación de reportes.

## Autor

Benjamín Arismendi
Analista Programador
