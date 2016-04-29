$(function() {

    $('#default').puigrowl();

    iniciar();
    initPopups();

});

function iniciar() {
    $("#btnBusqRuta").button({
        icons: {
            primary: "ui-icon-search"
        },
        text: false

    });
    $("#btnBusqRuta").click(function() {

        buscarRuta();
        

    });
    $('#btnGuardar').click(function() {
        if ($("#txtRuta").val() !== "" && $("#txtNombre").val() !== "") {
            $("#dialogConfirmacionRegistro").dialog("open");
        }
        else
        {
            mensajeGrowl("error", "Campos Obligatorios", "Ingrese los campos obligatorios");
        }
    });

    $('#btnRegresar').click(function() {
        window.location = baseURL + "pages/mantenimientos/modulos/list?tipoBusqueda=1";
    });
}


function buscarRuta() {

    $.get(baseURL + "pages/mantenimientos/modulos/abrirPopup", {
        tipoSelect: "M"
    }, function(data) {

        $("#dialogRuta").html(data);
        $("#dialogRuta").dialog({
            resizable: false,
            draggable: true,
            autoOpen: true,
            height: 330,
            dialogClass: 'dialog',
            width: 650,
            modal: true,
            title: "Rutas disponibles"

        });
    });

}



function initPopups() {
    $("#dialogConfirmacionRegistro").dialog({
        resizable: false,
        draggable: false,
        autoOpen: false,
        height: "auto",
        minHeight: 20,
        maxWidth: 500,
        dialogClass: 'dialog',
        modal: true


    });
    $('#btnConfirmacionSi').click(function() {
        $("#dialogConfirmacionRegistro").dialog("close");

        $.post(baseURL + "pages/mantenimientos/modulos/edit", $("#frmEditarModulo").serialize(), function(data) {
            if (data.resultado === 0) {
                mensajeGrowl("info", "Registro actualizado correctamente", "");

            } else {
                mensajeGrowl("error", "Error", data.mensaje);
            }

        });
    });
    $('#btnConfirmacionNo').click(function() {
        $("#dialogConfirmacionRegistro").dialog("close");
    });

}
