var TIPO_TANQUE_MOVIL = 'MOV';
var TIPO_CABEZAL_OTROS = 'TCTGNL-03';
var TIPO_CERTIFICADO_OTROS = 'TCTGNL-04';
var TIPO_MATERIAL_ACERO_RECIPIENTE_INT_TANQUE_MOV = 'TMTMRIGNL-01';
var TIPO_MATERIAL_ACERO_RECIPIENTE_EXT_TANQUE_MOV = 'TMTMREGNL-01';

var mantTanqueMovilGnl = {
		
	init: function(){

	    boton.closeDialog();
	    $form = $('#formMantTanqueMovilGnl');
	    $form.find('#btnGuardarTanqueGnl').click(function() {
	    	mantTanqueMovilGnl.validaGuardarTanque(constant.accion.insertar);
	    });
	    $form.find('#btnEditarTanqueGnl').click(function() {
	    	mantTanqueMovilGnl.validaGuardarTanque(constant.accion.modificar);
	    });
	    $form.find('#btnCerrarTanqueGnl').click(function() {
	        $('#dialogMantTanqueMovilGnl').dialog('destroy');
	        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
	        $("link[href*='bootstrap.min.css']").remove();
	    });

	    $form.find('#fechaInstalacionMov').datepicker();
	    $form.find('#fechaCertificacionTanqueMov').datepicker();
	    $form.find('#recipienteIntFechaCertificacionMov').datepicker();
	    
	    confirmer.start();

	    $form.find('#numeroSerie').alphanum(constant.valida.alphanum.alfanumerico);
	    $form.find('#anioFabricacion').alphanum(constant.valida.alphanum.numeros);
	    $form.find('#volumenNominal').numeric(constant.valida.alphanum.decimalTanques);
	    
	    $form.find('#recipienteIntLongitudTotalNominal').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#recipienteIntDiametro').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#recipienteIntEspesorCuerpo').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#recipienteIntEspesorCabezal').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#recipienteIntTemperaturaMinima').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#recipienteIntPresionMaxima').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#recipienteIntPresionPrueba').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#recipienteIntNumCertificado').alphanum(constant.valida.alphanum.alfanumerico);
	    
	    $form.find('#recipienteExtEspesorCuerpo').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#recipienteExtEspesorCabezal').numeric(constant.valida.alphanum.decimalTanques);
	    
	    $form.find("#recipienteIntIdTipoCabezal").change(mantTanqueMovilGnl.onChange_tipoCabezal);
	    $form.find("#recipienteIntIdCertificado").change(mantTanqueMovilGnl.onChange_certificado);
	    $form.find("#recipienteIntIdTipoMaterial").change(mantTanqueMovilGnl.onChange_tipoMaterialRecipienteInt);
	    $form.find("#recipienteExtIdTipoMaterial").change(mantTanqueMovilGnl.onChange_tipoMaterialRecipienteExt);
	    
	    mantTanqueMovilGnl.onChange_tipoCabezal();
	    mantTanqueMovilGnl.onChange_certificado();
	    mantTanqueMovilGnl.onChange_tipoMaterialRecipienteInt();
	    mantTanqueMovilGnl.onChange_tipoMaterialRecipienteExt();
	},
		
	guardarTanque: function(accion){
		$form = $('#formMantTanqueMovilGnl');
		
		var equipamientoTanqueMovil = [];
		$('input[name="equipamientoTanqueMovil"]:checked').each(function () {
			equipamientoTanqueMovil.push($(this).val());
		});

		var data = {
			idTanqueGnl: $form.find("#idTanqueGnl").val(),
			idUnidadSupervisada: $("#IdUnidadSupervisada").val(),
			tipoTanque: TIPO_TANQUE_MOVIL,
			numero: $form.find("#numero").val(),
			numeroSerie: $form.find("#numeroSerie").val(),
			fechaInstalacion: $form.find("#fechaInstalacionMov").val(),
			idMesFabricacion: $form.find("#idMesFabricacion").val(),
			anioFabricacion: $form.find("#anioFabricacion").val(),
			nombreFabricante: $form.find("#nombreFabricante").val(),
			volumenNominal: $form.find("#volumenNominal").val(),
			
			fechaCertificacionTanque: $form.find("#fechaCertificacionTanqueMov").val(),
			organismoCertificacionTanque: $form.find("#organismoCertificacionTanque").val(),
			
			recipienteIntLongitudTotalNominal: $form.find("#recipienteIntLongitudTotalNominal").val(),
			recipienteIntDiametro: $form.find("#recipienteIntDiametro").val(),
			recipienteIntIdTipoCabezal: $form.find("#recipienteIntIdTipoCabezal").val(),
			recipienteIntOtroTipoCabezal: $form.find("#recipienteIntOtroTipoCabezal").val(),
			recipienteIntIdTipoMaterial: $form.find("#recipienteIntIdTipoMaterial").val(),
			recipienteIntTipoAcero: $form.find("#recipienteIntTipoAcero").val(),
			recipienteIntEspesorCuerpo: $form.find("#recipienteIntEspesorCuerpo").val(),
			recipienteIntEspesorCabezal: $form.find("#recipienteIntEspesorCabezal").val(),
			recipienteIntNormaDisenoFabricacion: $form.find("#recipienteIntNormaDisenoFabricacion").val(),
			recipienteIntTemperaturaMinima: $form.find("#recipienteIntTemperaturaMinima").val(),
			recipienteIntPresionMaxima: $form.find("#recipienteIntPresionMaxima").val(),
			recipienteIntPresionPrueba: $form.find("#recipienteIntPresionPrueba").val(),
			recipienteIntFechaCertificacion: $form.find("#recipienteIntFechaCertificacionMov").val(),
			recipienteIntIdCertificado: $form.find("#recipienteIntIdCertificado").val(),
			recipienteIntOtroCertificado: $form.find("#recipienteIntOtroCertificado").val(),
			recipienteIntNumCertificado: $form.find("#recipienteIntNumCertificado").val(),
			
			recipienteExtNormaDisenoFabricacion: $form.find("#recipienteExtNormaDisenoFabricacion").val(),
			recipienteExtIdTipoMaterial: $form.find("#recipienteExtIdTipoMaterial").val(),
			recipienteExtTipoAcero: $form.find("#recipienteExtTipoAcero").val(),
			recipienteExtEspesorCuerpo: $form.find("#recipienteExtEspesorCuerpo").val(),
			recipienteExtEspesorCabezal: $form.find("#recipienteExtEspesorCabezal").val(),
			
			nroExpedienteIngreso: $form.find("#nroExpedienteIngreso").val(),
			
			equipamientoTanqueMovil: equipamientoTanqueMovil,
		};
	    
	    
	    $.ajax({
	        url:baseURL + "pages/tanqueGnl/guardarMantenimientoTanqueGnl",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data: {accion: accion, json:JSON.stringify(data)},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                $("#dialogMantTanqueMovilGnl").dialog("close");
	                mainTanqueMovilGnl.gridTanqueGnl('TanqueGnl');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	
	validaGuardarTanque: function(accion){
		$form = $('#formMantTanqueMovilGnl');
		
	    var valido = $form.validateAllForm("#divMensajeValidaFormMantTanqueGnl");
	    var fechaFabricacion = $form.find('#anioFabricacion').val();
	    var pregunta;

	    if(accion=='modificar'){
	        pregunta=constant.preguntaConfirmacion.edit;
	    }else if(accion=='insertar'){
	        pregunta=constant.preguntaConfirmacion.save;
	    }

	    if( valido && mantTanqueMovilGnl.validaFechaFabricacion() ){
	        confirmer.open(pregunta,"mantTanqueMovilGnl.guardarTanque('" + accion + "')");
	    }
	},
	
	validaFechaFabricacion: function() {
		$form = $('#formMantTanqueMovilGnl');
		
	    var fechaInstalacion = $form.find("#fechaInstalacionMov").val();
	    var anioFabricacion = $form.find("#anioFabricacion").val();
	    
	    if( fechaInstalacion == '' ){
	 	   return true;
	    }
	    if( anioFabricacion == '' ){
	 	   return true;
	    }
	    if( anioFabricacion.length != 4 ){
	    	alert('El A\u00F1o de Fabricaci\u00F3n no es v\u00E1lido.');
	    	$form.find("#anioFabricacion").focus();
	    	return false;
	    }
	    if( parseInt(anioFabricacion) < 1900 ){
	    	alert('El A\u00F1o de Fabricaci\u00F3n no es v\u00E1lido.');
	    	$form.find("#anioFabricacion").focus();
	    	return false;
	    }
	    
	    var aoDate = fechaInstalacion.split("/");
	    if( aoDate != null ){
	 	   var anioInstalacion = aoDate[2];
	 	   if( parseInt(anioInstalacion) < parseInt(anioFabricacion) ){
	 		   alert('El A\u00F1o de Fabricaci\u00F3n no puede ser posterior al A\u00F1o de Instalaci\u00F3n');
	 		   $form.find("#anioFabricacion").focus();
	 		   return false;
	 	   }
	    }
	    return true;
	},

	onChange_tipoCabezal: function(){
		$form = $('#formMantTanqueMovilGnl');
		
		var certificado_seleccionado = $form.find('#recipienteIntIdTipoCabezal').val();
		var certificado_otros = $form.find('#recipienteIntIdTipoCabezal option[data-codigocolumna=' + TIPO_CABEZAL_OTROS + ']').val();
		var disabled = (parseInt(certificado_seleccionado) != parseInt(certificado_otros));
		if( disabled ){
			$form.find('#recipienteIntOtroTipoCabezal').val('');
		}
		$form.find('#recipienteIntOtroTipoCabezal').prop( "disabled", disabled );
	},
	
	onChange_certificado: function(){
		$form = $('#formMantTanqueMovilGnl');
		
		var certificado_seleccionado = $form.find('#recipienteIntIdCertificado').val();
		var certificado_otros = $form.find('#recipienteIntIdCertificado option[data-codigocolumna=' + TIPO_CERTIFICADO_OTROS + ']').val();
		var disabled = (parseInt(certificado_seleccionado) != parseInt(certificado_otros));
		if( disabled ){
			$form.find('#recipienteIntOtroCertificado').val('');
		}
		$form.find('#recipienteIntOtroCertificado').prop( "disabled", disabled );
	},
	
	onChange_tipoMaterialRecipienteInt: function(){
		$form = $('#formMantTanqueMovilGnl');
		var material_seleccionado = $form.find('#recipienteIntIdTipoMaterial').val();
		console.log('material_seleccionado: ' + material_seleccionado);
		var material_acero = $form.find('#recipienteIntIdTipoMaterial option[data-codigocolumna=' + TIPO_MATERIAL_ACERO_RECIPIENTE_INT_TANQUE_MOV + ']').val();
		console.log('material_seleccionado: ' + material_acero);
		var disabled = (parseInt(material_seleccionado) != parseInt(material_acero));
		console.log('disabled: ' + disabled);
		if( disabled ){
			$form.find('#recipienteIntTipoAcero').val('');
		}
		$form.find('#recipienteIntTipoAcero').prop( "disabled", disabled );
	},
	
	onChange_tipoMaterialRecipienteExt: function(){
		$form = $('#formMantTanqueMovilGnl');
		var material_seleccionado = $form.find('#recipienteExtIdTipoMaterial').val();
		var material_acero = $form.find('#recipienteExtIdTipoMaterial option[data-codigocolumna=' + TIPO_MATERIAL_ACERO_RECIPIENTE_EXT_TANQUE_MOV + ']').val();
		var disabled = (parseInt(material_seleccionado) != parseInt(material_acero));
		if( disabled ){
			$form.find('#recipienteExtTipoAcero').val('');
		}
		$form.find('#recipienteExtTipoAcero').prop( "disabled", disabled );
	}
};


$(function() {
	mantTanqueMovilGnl.init();
});
