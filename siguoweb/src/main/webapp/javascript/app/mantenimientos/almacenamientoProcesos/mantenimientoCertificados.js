/**
* Resumen                        
* Objeto                 : mantenimientoCertificados.js
* Descripción            : JavaScript que maneja inserción y modificación de Certificados.
* Fecha de Creación      : 04/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/

$(function() {
	boton.closeDialog();
	$('#btnGuardarCertificado').click(function() {validaGuardarCertificado(constant.accion.insertar);});
	$('#btnEditarCertificado').click(function() {validaGuardarCertificado(constant.accion.modificar);});
	
	confirmer.start();
	
	$('#idNumeroCertificado').alphanum(constant.valida.alphanum.alfanumerico);
	$('#idVidaUtil').numeric(constant.valida.alphanum.vidaUtil);
	$("#idEspesorTapasActual").numeric(constant.valida.alphanum.decimalEspesor);
	$("#idEspesorCuerpoActual").numeric(constant.valida.alphanum.decimalEspesor);
	
	$('#imgSubir').click(abrirPopUpSubirDocumentoCertificado);
	$('#cargarDocumentoCertificado').click(cargarDocumentoCertificado);
	
	// Fechas
	$("#idFechaEmision").mask("99/99/9999",{placeholder:"dd/mm/yyyy"});
	$('#idFechaEmision').datepicker();
	
	$("#idFechaUltimaInspeccion").mask("99/99/9999",{placeholder:"dd/mm/yyyy"});
	$("#idFechaUltimaInspeccion").datepicker({
        onClose: function (selectedDate) {
            $("#idFechaProximaInspeccion").datepicker("option", "minDate", selectedDate);
        }
    });
	$("#idFechaProximaInspeccion").mask("99/99/9999",{placeholder:"dd/mm/yyyy"});
    $("#idFechaProximaInspeccion").datepicker({
        onClose: function (selectedDate) {
            $("#idFechaUltimaInspeccion").datepicker("option", "maxDate", selectedDate);
        }
    });
	
	$("#fileImagenDocumentoCertificado").change(function(){      
	    $("#txtNombreFileImagenDocumentoCertificado").val(quitaSlashDir($("#fileImagenDocumentoCertificado").val())); 
	});
	
	$("#dlgSubImagen").dialog({
	    resizable: false,
	    autoOpen: false,
	    height: "auto",
	    width: "auto",
	    dialogClass: 'dialog',
	    modal: true
	});
	
	twoDigits();	
});

$("#formDocumentoCertificado").ajaxForm({
	beforeSubmit: function () {loading.open();},
    dataType : 'json',
    resetForm : true,
    success : function(data) {
        if (data != null && data.error != null && data.error=='false') {
        	
        	//mensajeGrowl("success", "", data.mensaje);
        	$("#idNombreArchivo").val($('#txtNombreFileImagenDocumentoCertificado').val());
        	$("#dlgSubImagen").dialog("close");
        }else{
        	mensajeGrowl("error", "Error", data.mensaje);
        }
        loading.close();
    }
});

function abrirPopUpSubirDocumentoCertificado() {
    document.getElementById('formularioCertificado').onsubmit = function() {
        return false;
    };
    $('#txtNombreFileImagenDocumentoCertificado').val('');
    $("#nombreArchivo").val($('#idNombreArchivo').val());    
    $("#dlgSubImagen").dialog("open");
}

function cargarDocumentoCertificado() {
	
    if($('input[name="archivos[0]"]').val()!='' && $('txtNombreFileImagenDocumentoCertificado').val() !=''){    	
        $("#formDocumentoCertificado").submit();
    }     
}

function validaGuardarCertificado(accion){
	$('#idNumeroCertificado').val($.trim($('#idNumeroCertificado').val()));
	var fechaValida=false;
	if($("#idFechaEmision").is(":visible")){
		fechaValida=existeFecha('#idFechaEmision', '/');
	} 
	
	if($("#idFechaUltimaInspeccion").is(":visible")){
		fechaValida=existeFecha('#idFechaUltimaInspeccion', '/');
		if(fechaValida){
			fechaValida=existeFecha('#idFechaProximaInspeccion', '/');
		}
	}
	if(fechaValida){	
		$('#divMensajeValidaFormMantCertificados').hide();
		$('#divMensajeValidaFormMantCertificados').html("");
		var validar = $('#formMantCertificados').validateAllForm("#divMensajeValidaFormDocumentoCertificado");
	    var pregunta;
		if(accion==constant.accion.modificar){
	    	pregunta=constant.preguntaConfirmacion.edit;
	    }else if(accion==constant.accion.insertar){
	    	pregunta=constant.preguntaConfirmacion.save;
	    }		
	    if(validar){
	    	confirmer.open(pregunta,"guardarCertificado('"+accion+"')");
	    }
	} else {
		$('#divMensajeValidaFormMantCertificados').show();
		$('#divMensajeValidaFormMantCertificados').focus();
		$('#divMensajeValidaFormMantCertificados').html("* Fecha no v&aacute;lida");
	}
}

function guardarCertificado(accion) {
	var testEmision;
	var tipo;
	if(($('#tipoCertificadoTanque').val())==((constant.nombreGridAlmacenamientoProcesos.conformidad).replace('Certificado',''))){
		tipo=constant.codigoTipoCertificado.conformidad;
	}else if(($('#tipoCertificadoTanque').val())==((constant.nombreGridAlmacenamientoProcesos.inspeccion).replace('Certificado',''))){
		tipo=constant.codigoTipoCertificado.inspeccion;
	}
    $.ajax({
        url:baseURL + "pages/tanque/guardarCertificadoTanque",
        type:'post',
        async:false,
        data:{
        	accion: accion,
        	tipoCertificado: tipo,
        	
        	idTanque: $('#idTanque').val(),
        	idCertificadoTanque: $('#idCertificadoTanque').val(),
        	numeroCertificado: $('#idNumeroCertificado').val(),
        	'idEntidadCertificadora.idMaestroColumna': $('#idEntidadCertificadora').val(),
        	fechaEmision: $('#idFechaEmision').val(),
        	
        	fechaUltimaInspeccion: $('#idFechaUltimaInspeccion').val(),
        	fechaProximaInspeccion: $('#idFechaProximaInspeccion').val(),
        	
        	vidaUtil: $('#idVidaUtil').val(),
        	idUnidadMedidaVidaUtil: $('#idUMVidaUtil').val(),
        	'idDocumentoAdjunto.idDocumentoAdjunto': $('#idDocumentoAdjunto').val(),
        	espesorTapaActual : $("#idEspesorTapasActual").val(),
        	espesorCuerpoActual : $("#idEspesorCuerpoActual").val()
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");
                $("#dialogMantenimientoCertificadosTanque").dialog("close");
                $('#formDocumentoCertificado').find('input').val('');
                $("#idNombreArchivo").val('');
                mantenimientoCertificadosTanque.procesarGridCertificadosTanque(('Certificado'+$('#tipoCertificadoTanque').val()),tipo,constant.accion.modificar);
                
                // Valida Conformidad
                if($('#tipoCertificadoTanque').val()==constant.tipoCertificado.conformidad){
                	botonConformidadMensaje="1";
	        	}
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}

