$(function() {
	
    $('#default').puigrowl();

    iniciar();
    limpiar();
    initPopups();
    irBusqueda();
 
});
function limpiar() {
    $("#btnLimpiar").click(function() {

        limpiarCampos();


    });
}
function irBusqueda() {
    $('#btnIrBusqueda').click(function() {
        window.location = baseURL + "pages/mantenimientos/modulos/list";
    });
}
function limpiarCampos() {
    $("#txtRuta").val("");
    $("#txtNombre").val("");
    $("#txtDescripcion").val("");
}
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
}






/* function initPopups() {         
 $("#dialogRuta").dialog({
 dialogClass: 'dialog' ,   
 resizable: false,
 draggable: false,
 autoOpen: false,
 height: "auto",
 width: 400,
 modal: true,
 buttons: {
 "Aceptar": function(){
 if(seleccion==1){
 $("#txtRuta").val($("#txtRutaSelect").val())
 }
 else  if(seleccion==2)
 $("#txtRuta2").val($("#txtRutaSelect").val())
 else
 $("#txtRutaEdtModulo").val($("#txtRutaSelect").val())
 $("#dialogRuta").dialog("close");
 
 },
 "Cancelar": function(){
 $("#dialogRuta").dialog("close");
 
 }
 
 } 
 
 }); 
 }
 */
function buscarRuta() {

    $.get(baseURL + "pages/mantenimientos/modulos/abrirPopup", {
        tipoSelect: "N"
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

        $.post(baseURL + "pages/mantenimientos/modulos/create", $("#frmNuevoModulo").serialize(), function(data) {
            if (data.resultado === 0) {
                mensajeGrowl("info", "Registro creado correctamente", "");
                limpiarCampos();

            } else {
                mensajeGrowl("error", "Error", data.mensaje);
            }

        });
    });
    $('#btnConfirmacionNo').click(function() {
        $("#dialogConfirmacionRegistro").dialog("close");
    });

}