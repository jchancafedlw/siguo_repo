/**
 * Resumen Objeto : mantenimientoEditarIslas.js Descripción : JavaScript que maneja
 * Modificación de islas. Fecha de Creación : 22/07/2016.
 * Creación : OSINE_SFS-598. Autor :  Cristian Gonzalez Torres.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones Motivo Fecha Nombre Descripción
 * ---------------------------------------------------------------------------------------------------
 */
$(function() {
	boton.closeDialog();
	$('#btnEditarIsla').on('click', function () {
		$('#accionIsla').val("modificar");
		mantenimientoIsla.validarGuardarIsla();
    });
	mantenimientoIsla.validarRadioLado();
	$('input:radio[name="ladoisla"]').change(function() {
		mantenimientoIsla.validarRadioLado();
	});
	mantenimientoDetalleIsla.cargarDetalleIsla("DetalleIslas","editar");
});