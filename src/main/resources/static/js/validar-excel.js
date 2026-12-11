var formulario = document.getElementById('form-validar-excel');
var inputArchivo = document.getElementById('archivo');

formulario.addEventListener('submit', validarArchivo);
inputArchivo.addEventListener('change', limpiarResultado);

function validarArchivo(event) {

    event.preventDefault();

    var mensaje = document.getElementById('mensaje');
    var botonValidar = document.getElementById('boton-validar');

    if (inputArchivo.files.length === 0) {
        mostrarMensaje(
            'Debe seleccionar un archivo.',
            true
        );

        return;
    }

    var datos = new FormData();
    datos.append('archivo', inputArchivo.files[0]);

    mensaje.hidden = false;
    mensaje.className = 'mensaje';
    mensaje.textContent = 'Validando archivo...';

    botonValidar.disabled = true;
    botonValidar.textContent = 'Validando...';

    fetch('/excel/validar', {
        method: 'POST',
        body: datos
    })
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

            mostrarMensaje(
                'No fue posible validar el archivo.',
                true
            );

            restaurarBoton(botonValidar);
        });
}

function mostrarResultado(response) {

    var resultado = document.getElementById('resultado');

    if (response.responseCode !== 1) {

        mostrarMensaje(
            response.responseMessage,
            true
        );

        resultado.hidden = true;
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

    cargarErrores(response.errores);

    resultado.hidden = false;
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

    if (valor === null || valor === '') {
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

    mensaje.hidden = true;
    mensaje.textContent = '';

    resultado.hidden = true;
}