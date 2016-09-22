/**
* Resumen                        
* Objeto                 : buscarProductoAsociadoCompartimiento.js
* Descripción            : JavaScript que maneja las acciones en la busqueda del producto desde el 
* 						   Mantenimiento de Compartimientos (Edicion).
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
	
	$('#btnBuscarProductoBusquedaMC').click(function() {
		mantenimientoProducto.procesarGridProductoBusquedaMC('ProductoBusquedaMC');
	});
	
	$('#btnInsertarProductoMC').click(function() {validaInsertarProductoBusquedaMC();});
	
	boton.closeDialog();
});

function validaInsertarProductoBusquedaMC(){
	if($('#idProductoSeleccionadoMC').val()==null || $('#idProductoSeleccionadoMC').val()==''){
		mensajeGrowl("warn", "Seleccionar un Producto a insertar.", "");
	}else if($('#idProductoExistenteMC').val()==$('#idProductoSeleccionadoMC').val()){
		mensajeGrowl("warn", "Seleccionar un Producto diferente al actual.", "");
    }else {
		confirmer.open(constant.preguntaConfirmacion.save,"InsertarProductoBusquedaMC('"+$('#idProductoSeleccionadoMC').val()+"')");
    }
}

function InsertarProductoBusquedaMC(idProducto) {
    $.ajax({
        url:baseURL + "pages/almacenamiento/insertarProducto",
        type:'post',
        async:false,
        data:{
        	idProdXCompExistente:$('#idExistenteMC').val(),
        	idProducto:$('#idProductoSeleccionadoMC').val(),
        	idCompartimiento:$('#idCompartimiento').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");
            	$("#dialogBuscarProductosCompartimientoMC").dialog("close");
                $("#idProductoSeleccionadoMC").val('');
            	
                // GridProductos
                mantenimientoCompartimiento.procesarGridProductoCompartimiento('ProductoAsociado');
                                
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}

