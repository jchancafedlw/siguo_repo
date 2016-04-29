var creacionDetalleEdicionEmpresaSupervisada = (function() {
	// Private variables / properties
	var idTipoPersonaNatural = 'N';
	var idTipoPersonaJuridica = 'J';
	var idTipoIdentificacionRUC = 21;
	var idDialog = $('#idDialogCreacionDetalleEdicionEmpresaSupervisada').val();
	var titulo = $('#tituloDialogCreacionDetalleEdicionEmpresaSupervisada').val();
	var clase = $('#claseDialogCreacionDetalleEdicionEmpresaSupervisada').val();
	var funcionJS = $('#listenerJsDialogCreacionDetalleEdicionEmpresaSupervisada').val();

	// Public Methods
	// function validate(){
	// $("#formCreacionDetalleEdicionEmpresaSupervisada").validationEngine('attach',
	// {
	// // promptPosition: "topRight",
	// promptPosition: "centerRight",
	// // promptPosition: "topLeft",
	// // promptPosition: "inline",
	// scroll: false,
	// onValidationComplete: function(form, status){
	// // alert("The form status is: " +status+", it will never submit");
	// if (status === true){
	// $("#dlgConfirmacion" + idDialog +" #mensaje").html("Esta seguro de
	// guardar la empresa?");
	// $("#dlgConfirmacion" + idDialog).dialog("open");
	// }
	// }
	// });
	// }
	function mostrarFormularioPersona(){
		var tipoPersona = $("#cde_es_cmbTipoPersona").val();
		//alert("call mostrarFormularioPersona-> tipoPersona: "+tipoPersona+", idTipoPersonaNatural: "+idTipoPersonaNatural);
		if(tipoPersona == idTipoPersonaNatural){
			mostrarFormularioPersonaNatural();
		}else{
			mostrarFormularioPersonaJuridica();
		} 
	}
	function dialogCreacionDetalleEdicionEmpresaSupervisada() {
		//cmbTipoPersona();
		filtrarCamposEmpresa();
		mostrarFormularioPersona();
		cmbTipoDocumentoEmpresa();
		txtNumeroDocumento();
		btnGuardarEmpresa();
		autocompleteCIIPrincipal();
		btnCerrar();
		if (clase === 'dialogDetalle') {
			$('#' + idDialog + ' table tr td input').attr('disabled',
					'disabled');
			$('#' + idDialog + ' table tr td select').attr('disabled',
					'disabled');
		}
		dialog(idDialog, titulo, true, clase);
		$('#' + idDialog).on("dialogclose", function(event, ui) {
			$(this).dialog("destroy");
			$(this).remove();
			$("#dlgConfirmacion" + idDialog).dialog("destroy");
			$("#dlgConfirmacion" + idDialog).remove();
		});
	}
	
	function filtrarCamposEmpresa(){
		var alphaOptions = {
			allowNumeric  : false,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : true,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : true,
			allow		  : 'Ñ'
//			forceUpper    : true, 
		};			

		var numericOptions = {
			allowMinus   : false,
		    allowThouSep : false
		};
		
		var numericOnlyOptions = {
				  allowMinus   : false,
			      allowThouSep : false,
			      allowDecSep  : false
			  };
		
		$("#cde_es_txtNombres").alphanum(alphaOptions);
//		$("#cde_es_txtNombres").alphanumeric({allow:"., "});
		$("#new_txtApellidoPaterno").alphanum(alphaOptions);
		$("#new_txtApellidoMaterno").alphanum(alphaOptions);
		$("#cde_es_txtNumeroDocumento").numeric(numericOnlyOptions);
		$("#cde_es_txtTelefono").numeric(numericOptions);
		$("#cde_es_txtCIIU").alphanum(alphaOptions);
		$("#cde_es_txtNumeroDocumento").attr('maxlength','8');
	}
	
	function autocompleteCIIPrincipal(){
		var source = [];
		$.getJSON(baseURL + "pages/unidadSupervisada/findCIIPrincipal2", null, function(data) {			
			if (data.resultado == 0) {				
				source = data.ciius;					
				$("#cde_es_txtCIIU").autocomplete({
				      source: source,
				      appendTo: "#formCreacionDetalleEdicionEmpresaSupervisada",
				      minLength: 1,				    
				      select: function( event, ui ) {
				    	  if(ui.item){
				    		  $("#cde_es_txt_id_CIIU").val(ui.item.id);
				    		  $("#cde_es_txt_cod_CIIU").val(ui.item.codigo);
				    		  $("#cde_es_txt_desc_CIIU").val(ui.item.label);				    		  
				    	  }
				      },
				      //pertimir solo valores seleccionados de la lista
				      change: function(event,ui){
				    	  $(this).val((ui.item ? ui.item.label : ""));
				    	  if(ui.item){
				    		  $("#cde_es_txt_id_CIIU").val(ui.item.id);
				    		  $("#cde_es_txt_cod_CIIU").val(ui.item.codigo);
				    		  $("#cde_es_txt_desc_CIIU").val(ui.item.label);				    		  
				    	  }
				      }		
				    }).data("ui-autocomplete")._renderItem = function( ul, item ) {					
						return $( "<li>" )
						.append( "<a>" + item.codigo + "-" + item.label + "</a>" )
						.appendTo( ul );
					};	
			} else {
				alert("error cargar fuente autocompleteCIIPrincipal");
			}
		});				
	}
	
	function dialogConfirmacionCreacionDetalleEdicionEmpresaSupervisada() {
		btnConfirmacionSi();
		btnConfirmacionNo();
		dialog('dlgConfirmacion' + idDialog, null, false, 'dialogConfirmacion');
	}

	// Private Methods
//	function cmbTipoPersona() {
//		$("#cde_es_cmbTipoPersona")
//				.change(
//						function() {
//							if ($("#cde_es_cmbTipoPersona").val() == idTipoPersonaNatural) {
//								mostrarFormularioPersonaNatural();
//							} else if ($("#cde_es_cmbTipoPersona").val() == idTipoPersonaJuridica) {
//								mostrarFormularioPersonaJuridica();
//							}
//						});
//	}
	function cmbTipoDocumentoEmpresa() {
		$("#cde_es_cmbTipoDocumento").change(function(){
			var selectedTipoDocumentoEmpresa = $("#cde_es_cmbTipoDocumento option:selected").text().trim();
//			alert(selectedTipoDocumentoEmpresa);
			$("#cde_es_cmbTipoDocumentoDescripcion").val(selectedTipoDocumentoEmpresa);
			if ($("#cde_es_cmbTipoDocumento").val() == idTipoIdentificacionRUC) {
				$("#cde_es_cmbTipoPersona").val(idTipoPersonaJuridica).trigger("change");
			} else {
				$("#cde_es_cmbTipoPersona").val(idTipoPersonaNatural).trigger("change");
			}
		});
	}
	function txtNumeroDocumento() {
		$("#cde_es_txtNumeroDocumento")
				.keyup(
						function(e) {
							if ($("#cde_es_cmbTipoDocumento").val() == idTipoIdentificacionRUC) {
								var prefijo = $(this).val().substring(0, 2);
								if (prefijo === '' || prefijo === '2'
										|| prefijo === '20') {
									$("#cde_es_cmbTipoPersona").val(
											idTipoPersonaJuridica).trigger(
											"change");
								} else {
									$("#cde_es_cmbTipoPersona").val(
											idTipoPersonaNatural).trigger(
											"change");
								}
							}
						});
	}
	function btnGuardarEmpresa() {
		$('#cde_es_btnGuardarEmpresaSupervisada').click(function() {			 			
	         var validar = $('#formCreacionDetalleEdicionEmpresaSupervisada').validateAllForm("#divMensajeValidacionEmpresaSupervisada");
	         if (validar) {
//	        	 alert("#dlgConfirmacion" + idDialog +" #mensaje");
	        	 $("#dlgConfirmacion" + idDialog +" #mensaje").html("¿Esta seguro de guardar la empresa?");
				 $("#dlgConfirmacion" + idDialog).dialog("open");
	         }					 
			 return false;
		});
	}
	function btnCerrar() {
		$('#cde_es_btnCerrarDlgEmpresaSupervisada').click(function() {
			$('#' + idDialog).dialog('close');
		});
	}
	function mostrarFormularioPersonaNatural() {		
		$('.cde_es_trEmpresaSupervisadaPersonaNatural').show();
		$('.cde_es_trEmpresaSupervisadaPersonaJuridica').hide();
	}
	function mostrarFormularioPersonaJuridica() {		
		$('.cde_es_trEmpresaSupervisadaPersonaJuridica').show();
		$('.cde_es_trEmpresaSupervisadaPersonaNatural').hide();
	}
	function btnConfirmacionSi() {
		$('#cde_es_btnConfirmacionGuardarEmpresaSupervisadaSi').click( function() {
			$("#dlgConfirmacion" + idDialog).dialog("close");
			$("#cde_es_txtCodigoTipoIdentificacion").val($("#cde_es_cmbTipoDocumento :selected").text());
			$("#cde_es_txtTipoEmpresa").val($("#cde_es_cmbTipoPersona").val());
			$("#cde_es_txtDescripcionTipoEmpresa").val($("#cde_es_cmbTipoPersona :selected").text());
			var URL = null;
			if (clase == 'dialogNuevo') {
				URL = baseURL + "pages/mantenimiento/empresaSupervisada/dialog/creacionDetalleEdicion/crearEmpresaSupervisada";
			} else if (clase == 'dialogEditar') {
				URL = baseURL + "pages/mantenimiento/empresaSupervisada/dialog/creacionDetalleEdicion/editarEmpresaSupervisada";
			}
			$.get(	URL,
					$("#formCreacionDetalleEdicionEmpresaSupervisada").serialize(),
					function(data) {
						if (data.resultado === 0) {
							$('#' + idDialog).dialog(
									'close');
							mensajeGrowl(
									"success",
									"Empresa guardada correctamente",
									"");
							//alert(funcionJS);
							eval(funcionJS);
						} else {
							mensajeGrowl("error",
									"Error",
									data.mensaje);
						}
					});
		});
	}
	function btnConfirmacionNo() {
		$('#cde_es_btnConfirmacionGuardarEmpresaSupervisadaNo').click(function() {
			$("#dlgConfirmacion" + idDialog).dialog("close");
		});
	}

	// Public API
	return {
//		validate : validate,
		dialogCreacionDetalleEdicionEmpresaSupervisada : dialogCreacionDetalleEdicionEmpresaSupervisada,
		dialogConfirmacionCreacionDetalleEdicionEmpresaSupervisada : dialogConfirmacionCreacionDetalleEdicionEmpresaSupervisada
	};
})();

$(function() {
	creacionDetalleEdicionEmpresaSupervisada.dialogCreacionDetalleEdicionEmpresaSupervisada();
//	creacionDetalleEdicionEmpresaSupervisada.validate();
	$("#cde_es_cmbTipoPersona").trigger("change");
	creacionDetalleEdicionEmpresaSupervisada
			.dialogConfirmacionCreacionDetalleEdicionEmpresaSupervisada();
});
