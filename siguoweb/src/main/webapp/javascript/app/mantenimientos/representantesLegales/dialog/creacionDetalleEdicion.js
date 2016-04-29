var creacionDetalleEdicionRepresentanteLegal = ( function(){
	// Private variables / properties
	var idDialog = $('#idDialogCreacionDetalleEdicionRepresentanteLegal').val();
	var titulo = $('#tituloDialogCreacionDetalleEdicionRepresentanteLegal').val();
	var clase = $('#claseDialogCreacionDetalleEdicionRepresentanteLegal').val();
	var funcionJS = $('#listenerJsDialogCreacionDetalleEdicionRepresentanteLegal').val();
	
	function cmbTipoDocumentoContacto(){
		$("#cde_ec_cmbTipoDocumento").change(function(){
			var selectedTipoDocumentoEmpresa = $("#cde_ec_cmbTipoDocumento option:selected").text().trim();
			$("#cde_ec_cmbTipoDocumentoDescripcion").val(selectedTipoDocumentoEmpresa);
		});		
	}
	
	function filtrarCamposRepresentante(){
		var alphaOptions = {
			allowNumeric  : false,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : true,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : true,
			allow		  : 'Ñ'
//				forceUpper    : true, 
		};			
		var alphaNumOptions = {
			allowNumeric  : true,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : true,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : true
//					forceUpper    : true, 
		};	
		var numericOptions = {
			allowMinus   : false,
		    allowThouSep : false
		};
		$("#cde_ec_txtApellidoPaterno").alphanum(alphaOptions);
		$("#cde_ec_txtApellidoMaterno").alphanum(alphaOptions);
		$("#cde_ec_txtNombres").alphanum(alphaOptions);
		$("#cde_ec_txtCargo").alphanum(alphaNumOptions);
		$("#cde_ec_txtTelefono").numeric(numericOptions);		
		$("#cde_ec_txtNumeroDocumento").numeric(numericOptions);		
	}
	
	// Public Methods
	function dialogCreacionDetalleEdicionRepresentanteLegal(){
		cmbTipoDocumentoContacto();
		filtrarCamposRepresentante();
		btnGuardarRepresentante();
		btnCerrar();
		if (clase === 'dialogDetalle'){
			$('#'+idDialog+' table tr td input').attr('disabled','disabled');
			$('#'+idDialog+' table tr td select').attr('disabled','disabled');
			$('#'+idDialog+' table tr td textarea').attr('disabled','disabled');
		}
		dialog(idDialog, titulo, true, clase);
		$('#'+idDialog).on("dialogclose", function(event, ui) {
			$(this).dialog("destroy");
			$(this).remove();
			$("#dlgConfirmacion" + idDialog).dialog("destroy");
			$("#dlgConfirmacion" + idDialog).remove();
		});
	}
	
	function dialogConfirmacionCreacionDetalleEdicionRepresentanteLegal(){
		btnConfirmacionSi();
		btnConfirmacionNo();
		dialog('dlgConfirmacion'+ idDialog, null, false, 'dialogConfirmacion');
	}
	
	// Private Methods
	function btnGuardarRepresentante(){
		$('#cde_ec_btnGuardarRepresentanteLegal').click(function() {
			var validar;
	        validar = $('#formCreacionDetalleEdicionRepresentanteLegal').validateAllForm("#divMensajeValidacionRepresentanteLegal");
	        if (validar) {
	        	$("#dlgConfirmacion" + idDialog +" #mensaje").html("Esta seguro de guardar el representante legal?");
				$("#dlgConfirmacion" + idDialog).dialog("open");
	        }							
	    });
	}
	
	function btnCerrar(){
		$('#cde_ec_btnCerrarDlgRepresentanteLegal').click(function() { 
			$('#' + idDialog).dialog('close');
	    });
	}
	
	function btnConfirmacionSi(){
		$('#cde_ec_btnConfirmacionGuardarRepresentanteLegalSi').click(function(){
			$("#dlgConfirmacion"+ idDialog).dialog("close");
			$("#cde_ec_txtCodigoTipoIdentificacion").val($("#cde_ec_cmbTipoDocumento :selected").text());
			var URL = null;
			if (clase =='dialogNuevo'){
				URL = baseURL  + "pages/mantenimiento/representanteLegal/dialog/creacionDetalleEdicion/crearRepresentanteLegal";
			}else if (clase =='dialogEditar'){
				URL = baseURL  + "pages/mantenimiento/representanteLegal/dialog/creacionDetalleEdicion/editarRepresentanteLegal";
			}
			$.get(URL, $("#formCreacionDetalleEdicionRepresentanteLegal").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#' + idDialog).dialog('close');
					mensajeGrowl("success", "Representante Legal guardado correctamente", "");
					//alert(funcionJS);
					eval(funcionJS);
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	
	function btnConfirmacionNo(){
		$('#cde_ec_btnConfirmacionGuardarRepresentanteLegalNo').click(function(){
			$("#dlgConfirmacion"+ idDialog).dialog("close");
		});
	}
	
	// Public API
	return {
		dialogCreacionDetalleEdicionRepresentanteLegal: dialogCreacionDetalleEdicionRepresentanteLegal,
		dialogConfirmacionCreacionDetalleEdicionRepresentanteLegal: dialogConfirmacionCreacionDetalleEdicionRepresentanteLegal
	};  
})();

$(function(){
	creacionDetalleEdicionRepresentanteLegal.dialogCreacionDetalleEdicionRepresentanteLegal();
	creacionDetalleEdicionRepresentanteLegal.dialogConfirmacionCreacionDetalleEdicionRepresentanteLegal();
});
