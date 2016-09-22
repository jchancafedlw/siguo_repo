/**
 * Resumen Objeto : mantenimientoIslas.js 
 * Descripción :Contiene el script que contiene el boton de Guarda Una Isla Nueva
 * inserción de islas. Fecha de Creación : 22/07/2016. PR de
 * Creación : OSINE_SFS-598. Autor :  Cristian Gonzalez Torres.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones Motivo Fecha Nombre Descripción
 * ---------------------------------------------------------------------------------------------------
 */
$(function() {
	boton.closeDialog();
	$("#idTipoRadioGiro").attr('validate',"[O]");
	$('#btnGuardarIsla').on('click', function () {
		mantenimientoIsla.validarGuardarIsla();
    });
	mantenimientoIsla.validarRadioLado();
	$('input:radio[name="ladoisla"]').change(function() {
		mantenimientoIsla.validarRadioLado();
	});
});