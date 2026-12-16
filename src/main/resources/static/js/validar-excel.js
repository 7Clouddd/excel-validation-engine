var erroresUltimaValidacion = [];

var formulario = document.getElementById('form-validar-excel');
var inputArchivo = document.getElementById('archivo');
var botonDescargar = document.getElementById('descargar-reporte');
var zonaArrastreGlobal = document.getElementById('zona-arrastre-global');

formulario.addEventListener('submit', validarArchivo);
inputArchivo.addEventListener('change', cargarColumnas);
botonDescargar.addEventListener('click', descargarReporte);
window.addEventListener('dragenter', mostrarZonaArrastre);
window.addEventListener('dragover', mantenerZonaArrastre);
window.addEventListener('dragleave', controlarSalidaArrastre);
window.addEventListener('drop', recibirArchivoArrastrado);

function mostrarZonaArrastre(event) {
    event.preventDefault();
    zonaArrastreGlobal.hidden = false;
}
function mantenerZonaArrastre(event) {
    event.preventDefault();
    zonaArrastreGlobal.hidden = false;

    if (event.dataTransfer) {
        event.dataTransfer.dropEffect = 'copy';
    }
}

function controlarSalidaArrastre(event) {
    event.preventDefault();
    if (event.relatedTarget === null) {
        zonaArrastreGlobal.hidden = true;
    }
}

function recibirArchivoArrastrado(event) {
    event.preventDefault();
    zonaArrastreGlobal.hidden = true;
    if (!event.dataTransfer || event.dataTransfer.files.length === 0) {
        return;
    }
    inputArchivo.files = event.dataTransfer.files;
    cargarColumnas();
}

function validarArchivo(event) {

    event.preventDefault();

    var mensaje = document.getElementById('mensaje');
    var botonValidar = document.getElementById('boton-validar');

    if (inputArchivo.files.length === 0) {mostrarMensaje(
            'Debe seleccionar un archivo.',
            true
        );
        return;
    }
    var checkboxes =
        document.querySelectorAll('.columna-obligatoria');

    if (checkboxes.length === 0) {
        mostrarMensaje(
            'Espera a que se carguen las columnas del archivo.',
            true
        );
        return;
    }

    var columnasObligatorias = [];

    Array.prototype.forEach.call(
        checkboxes,
        function (checkbox) {

            if (checkbox.checked) {
                columnasObligatorias.push(checkbox.value);
            }
        }
    );

    var datos = new FormData();
    datos.append('archivo', inputArchivo.files[0]);
    datos.append('reglas', columnasObligatorias.join(','));

    mensaje.hidden = false;
    mensaje.className = 'mensaje';
    mensaje.textContent = 'Validando archivo...';

    botonValidar.disabled = true;
    botonValidar.textContent = 'Validando...';

    fetch('/excel/validar', {method: 'POST', body: datos})
        .then(function (response) {
            if (!response.ok) {
                throw new Error('Error al procesar la solicitud');
            }

            return response.json();
        })
        .then(function (response) {

            mostrarResultado(response);
            restaurarBoton(botonValidar);
        })
        .catch(function () {

            mostrarMensaje('No fue posible validar el archivo.', true);
            erroresUltimaValidacion = [];
            document.getElementById('resultado').hidden = true;
            botonDescargar.hidden = true;

            restaurarBoton(botonValidar);
        });
}

function mostrarResultado(response) {

    var resultado = document.getElementById('resultado');

    erroresUltimaValidacion = response.errores || [];

    if (response.responseCode !== 1) {

        mostrarMensaje(
            response.responseMessage,
            true
        );

        resultado.hidden = true;
        botonDescargar.hidden = true;

        return;
    }

    mostrarMensaje(
        response.responseMessage,
        false
    );

    document.getElementById('total-registros').textContent =
        response.totalRegistros;

    document.getElementById('total-validos').textContent =
        response.totalValidos;

    document.getElementById('total-invalidos').textContent =
        response.totalInvalidos;

    cargarErrores(erroresUltimaValidacion);

    resultado.hidden = false;
    botonDescargar.hidden =
        erroresUltimaValidacion.length === 0;
}

function mostrarMensaje(texto, esError) {

    var mensaje = document.getElementById('mensaje');

    mensaje.hidden = false;
    mensaje.textContent = texto;

    if (esError) {
        mensaje.className = 'mensaje mensaje-error';
    } else {
        mensaje.className = 'mensaje mensaje-correcto';
    }
}

function cargarErrores(errores) {

    var tabla = document.getElementById('tabla-errores');
    tabla.innerHTML = '';

    if (errores.length === 0) {

        var filaSinErrores = document.createElement('tr');
        var celdaSinErrores = document.createElement('td');

        celdaSinErrores.colSpan = 4;
        celdaSinErrores.className = 'sin-errores';
        celdaSinErrores.textContent =
            'No se encontraron errores en los registros.';

        filaSinErrores.appendChild(celdaSinErrores);
        tabla.appendChild(filaSinErrores);

        return;
    }

    errores.forEach(function (error) {

        var fila = document.createElement('tr');

        agregarCelda(fila, error.numeroFila);
        agregarCelda(fila, error.nombreColumna);
        agregarCelda(fila, error.valor);
        agregarCelda(fila, error.descripcion);

        tabla.appendChild(fila);
    });
}

function agregarCelda(fila, valor) {

    var celda = document.createElement('td');

    if (valor === null ||
        valor === undefined ||
        String(valor).trim() === '') {

        celda.textContent = 'Sin valor';
        celda.className = 'valor-vacio';

    } else {
        celda.textContent = valor;
    }

    fila.appendChild(celda);
}

function restaurarBoton(botonValidar) {

    botonValidar.disabled = false;
    botonValidar.textContent = 'Validar archivo';
}

function limpiarResultado() {

    var mensaje = document.getElementById('mensaje');
    var resultado = document.getElementById('resultado');

    erroresUltimaValidacion = [];

    mensaje.hidden = true;
    mensaje.textContent = '';

    resultado.hidden = true;
    botonDescargar.hidden = true;
}
function descargarReporte() {

    if (erroresUltimaValidacion.length === 0) {
        return;
    }
    var filas = [
        ['Fila', 'Columna', 'Valor', 'Descripción']
    ];

    erroresUltimaValidacion.forEach(function (error) {

        filas.push([error.numeroFila, error.nombreColumna, error.valor, error.descripcion]);
    });

    var contenido = filas
        .map(function (fila) {

            return fila.map(prepararValorCsv).join(';');
        })
        .join('\n');

    var archivo = new Blob(
        ['\ufeff' + contenido],
        {
            type: 'text/csv;charset=utf-8;'
        }
    );

    var direccionArchivo = URL.createObjectURL(archivo);
    var enlace = document.createElement('a');

    enlace.href = direccionArchivo;
    enlace.download = 'reporte-errores.csv';

    document.body.appendChild(enlace);
    enlace.click();
    document.body.removeChild(enlace);

    URL.revokeObjectURL(direccionArchivo);
}

function prepararValorCsv(valor) {

    if (valor === null || valor === undefined) {
        return '""';
    }

    var texto = String(valor)
        .replace(/"/g, '""');

    return '"' + texto + '"';
}
function cargarColumnas() {
    limpiarResultado();

    var panel = document.getElementById('configuracion-columnas');
    var lista = document.getElementById('reglas-columnas');
    var archivo = inputArchivo.files[0];

    panel.hidden = true;
    lista.textContent = '';

    if (!archivo) {
        return;
    }

    var datos = new FormData();
    datos.append('archivo', archivo);
    datos.append('vistaPrevia', 'true');

    fetch('/excel/validar', {method: 'POST', body: datos})
        .then(function (respuesta) {
            if (!respuesta.ok) {
                throw new Error('No se pudieron leer los encabezados.');
            }
            return respuesta.json();
        })
        .then(function (resultado) {
            if (inputArchivo.files[0] !== archivo) {
                return;
            }

            if (resultado.responseCode !== 1) {
                mostrarMensaje(resultado.responseMessage, true);
                return;
            }

            if (!resultado.columnas || resultado.columnas.length === 0) {
                mostrarMensaje('No se recibieron los encabezados del Excel.', true);
                return;
            }

            var titulo = document.createElement('p');
            titulo.textContent = 'Selecciona las columnas obligatorias';

            lista.appendChild(titulo);

            resultado.columnas.forEach(function (nombre, indice) {

                var fila = document.createElement('label');
                var checkbox = document.createElement('input');

                checkbox.type = 'checkbox';
                checkbox.value = indice;
                checkbox.className = 'columna-obligatoria';

                fila.appendChild(checkbox);
                fila.appendChild(document.createTextNode(' ' + nombre));

                lista.appendChild(fila);
            });

            panel.hidden = false;
        })
        .catch(function () {
            if (inputArchivo.files[0] === archivo) {
                mostrarMensaje('No se pudieron leer los encabezados.', true);
            }
        });
}