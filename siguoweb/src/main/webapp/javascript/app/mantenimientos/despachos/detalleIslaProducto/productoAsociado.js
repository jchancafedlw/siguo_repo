/**
 * Resumen Objeto : productoAsociado.js
 * Descripción : JavaScript que sirve para manejar el agregar DetalleIsla
 * el mantenimiento de islas. Fecha de Creación : 08/08/2016. PR de Creación :
 * OSINE_SFS-598. Autor :  Cristian Gonzalez.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones Motivo Fecha Nombre Descripción
 * ---------------------------------------------------------------------------------------------------
 */
$(function() {
	boton.closeDialog();
	mantenimientoProductoDetalleIsla.cargarProductosAsociadosPorIdDetalle("ProductosAsociadosEnDetalle","editar");
	$('#btnAbrirBuscarProducto').on('click', function(){
		mantenimientoProductoDetalleIsla.abrirBuscarProducto();
		$("#gridPantallaProductosAsociados").val("agregar_TipoDespacho");
	});
});