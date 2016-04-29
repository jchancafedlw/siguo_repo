$(function(){
	$('#btnMostrarNuevoCertificado').click(function() {  
    	$('#dialogNuevoCertificado').dialog('open');
    });
	dialogNuevoCertificado();
});

function dialogNuevoCertificado(){
	datepickerFechaEmision('new_dtpFechaEmision','new_dtpFechaVencimiento');
	datepickerFechaVencimiento('new_dtpFechaVencimiento','new_dtpFechaEmision');
	$('#btnCerrarNuevoCertificado').click(function() { 
		$('#dialogNuevoCertificado').dialog('close');
    });
	$('#dialogNuevoCertificado').dialog({ 
		resizable: false,
		draggable: false,
		autoOpen: false,
		height: "auto",
		dialogClass: 'dialog',
        modal: true,
        width: 450,
        open: function( event, ui ) {
        	$("#new_txtCodigoCertificado").val('');
//        	$("#cmbAseguradoras").val('');
//        	$("#dtpFechaInicio").val('');
//        	$("#dtpFechaFin").val('');
//        	$("#cmbTiposPoliza").val('');
//        	$("#cmbTiposMoneda").val('');
//        	$("#txtMonto").val('');
//        	$("#txtMontoUIT").val('');
//        	$("#txtObservaciones").val('');
//        	$("#dtpFechaInicio").datepicker("option","maxDate",null);
//        	$("#dtpFechaFin").datepicker("option","minDate",null);
        } 
    });
}

function datepickerFechaEmision(idDtpFechaEmision, idDtpFechaVencimiento){
	$("#"+idDtpFechaEmision).datepicker({
		dateFormat: "dd/mm/yy",
		changeMonth: true,
		changeYear: true,
		showOn: "button",
		buttonImage: "../../images/calendar.png",
		buttonImageOnly: true,
		onClose: function(selectedDate) {
			$("#"+idDtpFechaVencimiento).datepicker("option","minDate",selectedDate);
		}
    });
}

function datepickerFechaVencimiento(idDtpFechaVencimiento, idDtpFechaEmision){
	$("#"+idDtpFechaVencimiento).datepicker({
		dateFormat: "dd/mm/yy",
		changeMonth: true,
		changeYear: true,
		showOn: "button",
		buttonImage: "../../images/calendar.png",
		buttonImageOnly: true,
		onClose: function(selectedDate) {
			$("#"+idDtpFechaEmision).datepicker("option","maxDate",selectedDate);
		}
    });
}