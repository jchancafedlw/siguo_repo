/**
* Resumen                        
* Objeto                 : buscarProductoAsociado.js
* Descripción            : JavaScript que maneja las acciones en la busqueda del producto.
* Fecha de Creación      : 24/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
var nombreCorto=null;
var nombreLargo=null;
$(function(){
	
	$('#btnBuscarProductoBusqueda').click(function() {
		mantenimientoProducto.procesarGridProductoBusqueda('ProductoBusqueda');
	});
	
	$('#btnInsertarProducto').click(function() {validaInsertarProductoBusqueda();});
	
	boton.closeDialog();
});

function validaInsertarProductoBusqueda(){
	if($('#idProductoSeleccionado').val()==null || $('#idProductoSeleccionado').val()==''){
    	mensajeGrowl("warn", "Seleccionar un Producto a insertar.", "");
	}else if($('#idProductoExistente').val()==$('#idProductoSeleccionado').val()){
    	mensajeGrowl("warn", "Seleccionar un Producto diferente al actual.", "");
    }else {
		confirmer.open(constant.preguntaConfirmacion.save,"InsertarProductoBusqueda('"+$('#idProductoSeleccionado').val()+"')");
    }
}

function InsertarProductoBusqueda(idProducto) {
    $.ajax({
        url:baseURL + "pages/almacenamiento/insertarProducto",
        type:'post',
        async:false,
        dataType:'json',
        data:{
        	idProdXCompExistente:$('#idExistente').val(),
        	idProducto:$('#idProductoSeleccionado').val(),
        	idCompartimiento:$('#idCompartimientoProducto').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");
            	$("#dialogBuscarProductosCompartimiento").dialog("close");
                $("#idProductoSeleccionado").val('');
            	
                // GridProductos
            	mantenimientoProducto.procesarGridProducto('ProductoCompartimiento');
                
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}

