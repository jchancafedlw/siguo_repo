/**
 * Resumen Objeto : buscarProductos.js
 * Descripción : JavaScript que sirve para Buscar Productos.
 * el mantenimiento de islas. Fecha de Creación : 08/08/2016. PR de Creación :
 * OSINE_SFS-598. Autor :  Cristian Gonzalez.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones Motivo Fecha Nombre Descripción
 * ---------------------------------------------------------------------------------------------------
 */
$(function(){
	boton.closeDialog();
	mantenimientoProductoDetalleIsla.procesarGridProductosBusqueda("ProductosDetalleIslas_buscarProducto");
	$("#btnGuardarProducto").on('click',function(){
		validarGuardarProducto();
	});
	$('#btnBuscarProducto').on('click', function() {
		mantenimientoProductoDetalleIsla.procesarGridProductosBusqueda("ProductosDetalleIslas_buscarProducto");
	});
	$('#idNombreCorto, #idNombreLargo').keyup(function(e){
	    if(e.keyCode == 13){
	    	mantenimientoProductoDetalleIsla.procesarGridProductosBusqueda("ProductosDetalleIslas_buscarProducto");
	    }
	});
	
	$('#valorActualTotalizadorVentas').numeric(constant.valida.alphanum.decimalTanques);
	
});
function validarGuardarProducto(){
	confirmer.open("¿Ud. est&aacute; seguro de asociar un nuevo Producto ?","mantenimientoProductoDetalleIsla.asociarProducto()");
}