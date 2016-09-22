/**
 * Resumen Objeto : mantenimientoConsultaIslas.js 
 * Descripción : Sirve para el Consultar Islas, DetalleIslas, Productos
 * inserción y modificación de islas. Fecha de Creación : 22/07/2016.
 * Creación : OSINE_SFS-598. Autor :  Cristian Gonzalez Torres.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones Motivo Fecha Nombre Descripción
 * ---------------------------------------------------------------------------------------------------
 */
$(function() {
	boton.closeDialog();
	mantenimientoIsla.validarRadioLado();
	$('input:radio[name="ladoisla"]').change(function() {
		mantenimientoIsla.validarRadioLado();
	});
	mantenimientoDetalleIsla.cargarDetalleIsla("DetalleIslas","consultar");
});