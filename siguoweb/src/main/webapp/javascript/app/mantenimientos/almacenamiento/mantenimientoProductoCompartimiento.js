/**
* Resumen                        
* Objeto                 : mantenimientoProductoCompartimiento.js
* Descripción            : JavaScript que maneja inserción y eliminación de productos.
* Fecha de Creación      : 22/07/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/

$(function() {
	
	$('#btnAbrirBusquedaProducto').click(function() {abrirBusquedaProductoCompartimiento();});
	
	confirmer.start();
	
	boton.closeDialog();
	//mantenimientoProducto.procesarGridProducto('ProductoCompartimiento');
});

function abrirBusquedaProductoCompartimiento() {
    $.ajax({
        url:baseURL + "pages/almacenamiento/abrirBuscarProductoCompartimiento",
        type:'post',
        async:false,
        data:{
        	idCompartimiento	: $('#idCompartimientoProducto').val(),
        	menu: 'mantenimientoProducto'
        },
        beforeSend:loading.open,
        success:function(data){
            loading.close();
            $("#dialogBuscarProductosCompartimiento").html(data);
            $("#dialogBuscarProductosCompartimiento").dialog({
                resizable: false,
                draggable: true,
                autoOpen: true,
                height:"auto",
                width: "auto",
                position: ['center', 'top+100'],
                modal: true,
                dialogClass: 'dialog',
                title: "Buscar Producto",
                closeText: "Cerrar",
                close: function(event, ui) {
                    $(this).empty();
                }
            });
            mantenimientoProducto.procesarGridProductoBusqueda('ProductoBusqueda');
        },
        
        error:errorAjax
    });
}


