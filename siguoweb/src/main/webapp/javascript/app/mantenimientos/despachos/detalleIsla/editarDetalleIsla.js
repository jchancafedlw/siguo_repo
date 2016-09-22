/**
 * Resumen Objeto : islas.js Descripción : JavaScript que maneja las acciones en
 * el mantenimiento de islas. Fecha de Creación : 08/08/2016. PR de Creación :
 * OSINE_SFS-598. Autor :  Cristian Gonzalez.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones Motivo Fecha Nombre Descripción
 * ---------------------------------------------------------------------------------------------------
 */
$(function() {
	boton.closeDialog();
	$('#idTotalMangueraLado1_upd').alphanum(constant.valida.alphanum.numeros);
	$('#idTotalMangueraLado2_upd').alphanum(constant.valida.alphanum.numeros);	
	$('#btnEditarDetalleIsla').on('click', function () {
		mantenimientoDetalleIsla.validarModificarDetalleIsla("editar");
    });
	mantenimientoProductoDetalleIsla.cargarProductosAsociadosPorIdDetalle("ProductosAsociadosEnDetalleEditarTipoDespacho","editar_TipoDespacho");
	$('#btnAbrirBuscarProducto_editar_TipoDespacho').on('click', function(){
		mantenimientoProductoDetalleIsla.abrirBuscarProducto();
		$("#gridPantallaProductosAsociados").val("editar_TipoDespacho");
	});
});