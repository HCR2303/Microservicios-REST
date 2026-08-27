async function eliminarPhone(evento) {
    try {
        const boton = $(evento.currentTarget);

        // 1. Extracción de ambos identificadores (Declaración única)
        const idPhone = boton.data('idphone');
        const idUser = boton.data('idusuario');

        // 2. Ejecución de la API REST para borrar el teléfono
        const response = await axios.delete(`/eliminar-phone?idphone=${idPhone}`);

        if (response.status === 200) {
            // Retroalimentación visual
            alert("Teléfono eliminado exitosamente");

            // 3. Petición GET al controlador utilizando la variable ya extraída
            const htmlActualizado = await axios.get(`/formulario?idusuario=${idUser}`);

            // 4. Inyección segura del fragmento en el DOM
            $('#contenedor-registro').html(htmlActualizado.data);
        }

    } catch (error) {
        console.error("Fallo al procesar la eliminación del teléfono", error);
        alert("Ocurrió un error al intentar eliminar el teléfono");
    }

}

async function eliminarUser(evento) {
    try {
        // Paso 1: Extraer el identificador del usuario desde el atributo data-idusuario
        const idUser = $(evento.currentTarget).data('idusuario');

        // Paso 2: Ejecutar la petición HTTP DELETE al endpoint corregido
        const response = await axios.delete(`/eliminar-user?idusuario=${idUser}`);

        // Paso 3: Validar la respuesta del servidor antes de modificar la interfaz
        if (response.status === 200) {
            window.location.href = '/directorio';
        }

    } catch (error) {
        // Paso 4: Captura de errores (ej. error 500 o desconexión)
        console.error("Fallo al procesar la eliminación del usuario", error);
        alert("Ocurrió un error al intentar eliminar el usuario.");
    }
}

// Paso 1: Declarar el parámetro 'evento' para recibir el contexto del botón que fue presionado.
async function verUsuario(evento) {

    try {
        // Paso 2: Extraer el identificador del usuario desde el atributo de datos (data-id) del botón específico.
        const idUser = $(evento.currentTarget).data('idusuario');

        // Paso 3: Construir la petición utilizando acentos graves (backticks) para interpolar correctamente la variable.
        // Nota: Asegurarse de que el parámetro en la URL (?idUsuario=) coincida exactamente con el 'value' definido en el @RequestParam de Java.
        const response = await axios.get(`/userCard?idusuario=${idUser}`);

        // Paso 4: Registrar el éxito de la operación en consola, mostrando los datos obtenidos del servidor.
        $('#contenedor-tarjeta').html(response.data);

        // 4. Transición visual: Se oculta el directorio y se revela la tarjeta
        $('#contenedor-directorio').hide();
        $('#contenedor-registro').hide();
        $('#contenedor-tarjeta').fadeIn(300);

    } catch (error) {
        console.error("Fallo al inyectar la tarjeta del usuario", error);
    }
}

async function editarUsuario(evento) {

    try {
        // Paso 2: Extraer el identificador del usuario desde el atributo de datos (data-id) del botón específico.
        const idUser = $(evento.currentTarget).data('idusuario');

        // Paso 3: Construir la petición utilizando acentos graves (backticks) para interpolar correctamente la variable.
        // Nota: Asegurarse de que el parámetro en la URL (?idUsuario=) coincida exactamente con el 'value' definido en el @RequestParam de Java.
        const response = await axios.get(`/formulario?idusuario=${idUser}`);

        // Paso 4: Registrar el éxito de la operación en consola, mostrando los datos obtenidos del servidor.
        $('#contenedor-registro').html(response.data);

        // 4. Transición visual: Se oculta el directorio y se revela la tarjeta
        $('#contenedor-directorio').hide();
        $('#contenedor-tarjeta').hide();
        $('#contenedor-registro').fadeIn(300);

    } catch (error) {
        console.error("Fallo al inyectar formulario", error);
    }
}

async function guardarUsuarioAjax(evento) {
    // 1. Prevención del colapso visual: Evita que el navegador recargue la página o se vaya a blanco
    evento.preventDefault();

    // 2. Captura automática de todos los inputs (incluyendo los arreglos dinámicos)
    const formulario = evento.target;
    const datosFormulario = new FormData(formulario);

    try {
        // 3. Petición POST al controlador de Spring Boot
        const response = await axios.post(formulario.action, datosFormulario);

        /* 4. Inyección del fragmento en el DOM.
           'response.data' contiene el HTML literal generado por "RegisterUser :: formUser".
           Se asume que en su 'index' existe un <div id="contenedor-registro">
        */
        $('#contenedor-registro').html(response.data);

        // Opcional: Hacer scroll hacia el mensaje de éxito o error
        document.getElementById('contenedor-registro').scrollIntoView({ behavior: 'smooth' });

    } catch (error) {
        console.error("Fallo de comunicación al intentar guardar el usuario", error);
    }
}

$(document).ready(function(){

    $(document).on("click",".btn-ver",verUsuario);
    $(document).on("click",".btn-editar",editarUsuario);
    $(document).on("click",".btn-eliminar",eliminarUser);
    $(document).on("click",".btn-elimPhone",eliminarPhone);
})