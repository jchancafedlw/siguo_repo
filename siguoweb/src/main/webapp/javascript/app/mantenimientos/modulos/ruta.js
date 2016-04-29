$(function() {

    $('#default').puigrowl();


    $('#btnAceptar').puibutton();
    $('#btnCancelar').puibutton();
    init();
});
function init() {
    $("#tree").fancytree({
        click: function(event, data) {
            $('#pSeleccion').show();

            if (data.node.key.indexOf(".jsp") !== -1) {
                $('#txtRutaSelect').val(data.node.key);
            }
        }}
    );
    $("#btnAceptar").click(function() {
        var ruta = $('#txtRutaSelect').val()

        if (ruta !== null) {
            $('#txtRuta').val(ruta);
        }
        else {
            mensajeGrowl("warn", "Seleccione una ruta", "");
        }



        $("#dialogRuta").dialog("close");
    });

    $("#btnCancelar").click(function() {

        $("#dialogRuta").dialog("close");
    });

}


