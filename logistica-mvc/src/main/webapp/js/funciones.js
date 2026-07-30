/**
 * muestra una alerta de SweetAlert para operaciones exitosas.
 * @param {string} titulo - El titulo de la alerta.
 * @param {string} mensaje - El texto de la alerta.
 */
function mostrarAlertaExito(titulo, mensaje) {
    Swal.fire({
        icon: 'success',
        title: titulo,
        text: mensaje,
        confirmButtonText: 'Entendido'
    });
}

/**
 * muestra una alerta de SweetAlert para errores.
 * @param {string} titulo - el titulo de la alerta.
 * @param {string} mensaje - el texto de la alerta.
 */
function mostrarAlertaError(titulo, mensaje) {
    Swal.fire({
        icon: 'error',
        title: titulo,
        text: mensaje,
        confirmButtonText: 'Entendido'
    });
}



/**
 * muestra una alerta de confirmacion antes de redirigir a una URL para eliminar un elemento.
 * @param {string} nombreEntidad - el nombre del elemento que se va a eliminar
 * @param {string} urlDestino - la URL completa a la que se redirige si el usuario confirma.
 */
function confirmarEliminar(nombreEntidad, urlDestino) {
    Swal.fire({
        title: '¿Estás seguro?',
        text: `Se eliminará permanentemente '${nombreEntidad}'. ¡Esta acción no se puede deshacer!`,
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#d33',
        cancelButtonColor: '#3085d6',
        confirmButtonText: 'Sí, eliminar',
        cancelButtonText: 'Cancelar'
    }).then((result) => {
        // Si el usuario hace clic en "Sí, eliminar"
        if (result.isConfirmed) {
            // redirige a la URL que la pagina JSP nos dio
            window.location.href = urlDestino;
        }
    });
}

/**
 * Muestra una alerta de confirmación genérica.
 * @param {string} titulo - El título de la alerta.
 * @param {string} texto - El mensaje de la alerta.
 * @param {string} urlDestino - La URL a la que se redirigirá si el usuario confirma.
 */
function confirmarAccion(titulo, texto, urlDestino) {
    Swal.fire({
        title: titulo,
        text: texto,
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#d33',
        cancelButtonColor: '#3085d6',
        confirmButtonText: 'Sí, continuar',
        cancelButtonText: 'Cancelar'
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = urlDestino;
        }
    });
}

/**
 * confirma y ejecuta un cambio de estado para un viaje (Iniciar/Finalizar).
 * crea y envia un formulario POST.
 * @param {number} viajeId - el id del viaje a modificar.
 * @param {string} accion - la accion a realizar ('iniciar' o 'finalizar').
 * @param {string} ruta - el texto descripcion del viaje para la alerta.
 * @param {string} urlServlet - la url del servlet que procesa la peticion.
 */
function confirmarCambioEstado(viajeId, accion, ruta, urlServlet) {
    const estado = accion === 'iniciar' ? 'Iniciar' : 'Finalizar';
    Swal.fire({
        title: `¿${estado} Viaje?`,
        text: `¿Confirma que desea ${estado.toLowerCase()} el viaje ${ruta}?`,
        icon: 'question',
        showCancelButton: true,
        confirmButtonColor: '#28a745',
        cancelButtonColor: '#dc3545',
        confirmButtonText: `Sí, ${estado}`,
        cancelButtonText: 'Cancelar'
    }).then((result) => {
        if (result.isConfirmed) {
            // crea un formulario en memoria
            const form = document.createElement('form');
            form.method = 'POST';
            form.action = urlServlet; // usa la url pasado por parametro

            // crea el campo oculto para la accion
            const actionInput = document.createElement('input');
            actionInput.type = 'hidden';
            actionInput.name = 'action';
            actionInput.value = accion;

            // crea el campo oculto para el id del viaje
            const idInput = document.createElement('input');
            idInput.type = 'hidden';
            idInput.name = 'viajeId';
            idInput.value = viajeId;

            // agrega los campos al formulario
            form.appendChild(actionInput);
            form.appendChild(idInput);

            // agrega el formulario a la pagina y lo envia
            document.body.appendChild(form);
            form.submit();
        }
    });
}