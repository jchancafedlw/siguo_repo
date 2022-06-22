var TIPO_TANQUE_ESTACIONARIO = 'EST';
var TIPO_CABEZAL_OTROS = 'TCTGNL-03';
var TIPO_CERTIFICADO_OTROS = 'TCTGNL-04';
var TIPO_MATERIAL_ACERO_RECIPIENTE_INT_TANQUE_EST = 'TMTERIGNL-01';
var TIPO_MATERIAL_ACERO_RECIPIENTE_EXT_TANQUE_EST = 'TMTEREGNL-02';

var mantTanqueEstacionarioGnl = {
		
	init: function(){

	    boton.closeDialog();
	    
	    $form = $('#formMantTanqueEstacionarioGnl');
	    $form.find('#btnGuardarTanqueGnl').click(function() {
	    	mantTanqueEstacionarioGnl.validaGuardarTanque(constant.accion.insertar);
	    });
	    $form.find('#btnEditarTanqueGnl').click(function() {
	    	mantTanqueEstacionarioGnl.validaGuardarTanque(constant.accion.modificar);
	    });
	    $form.find('#btnCerrarTanqueGnl').click(function() {
	        $('#dialogMantTanqueEstacionarioGnl').dialog('destroy');
	        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
	        $("link[href*='bootstrap.min.css']").remove();
	    });

	    $form.find('#fechaInstalacionEst').datepicker();
	    $form.find('#fechaCertificacionTanqueEst').datepicker();
	    $form.find('#recipienteIntFechaCertificacionCert').datepicker();
	    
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
	    
	    $form.find("#recipienteIntIdTipoCabezal").change(mantTanqueEstacionarioGnl.onChange_tipoCabezal);
	    $form.find("#recipienteIntIdCertificado").change(mantTanqueEstacionarioGnl.onChange_certificado);
	    $form.find("#recipienteIntIdTipoMaterial").change(mantTanqueEstacionarioGnl.onChange_tipoMaterialRecipienteInt);
	    $form.find("#recipienteExtIdTipoMaterial").change(mantTanqueEstacionarioGnl.onChange_tipoMaterialRecipienteExt);
	    
	    mantTanqueEstacionarioGnl.onChange_tipoCabezal();
	    mantTanqueEstacionarioGnl.onChange_certificado();
	    mantTanqueEstacionarioGnl.onChange_tipoMaterialRecipienteInt();
	    mantTanqueEstacionarioGnl.onChange_tipoMaterialRecipienteExt();
	},
		
	guardarTanque: function(accion){
		$form = $('#formMantTanqueEstacionarioGnl');
		
		var equipamientoTanqueEstacionario = [];
		$('input[name="equipamientoTanqueEstacionario"]:checked').each(function () {
			equipamientoTanqueEstacionario.push($(this).val());
		});

		var data = {
			idTanqueGnl: $form.find("#idTanqueGnl").val(),
			idUnidadSupervisada: $("#IdUnidadSupervisada").val(),
			tipoTanque: TIPO_TANQUE_ESTACIONARIO,
			numero: $form.find("#numero").val(),
			numeroSerie: $form.find("#numeroSerie").val(),
			fechaInstalacion: $form.find("#fechaInstalacionEst").val(),
			idMesFabricacion: $form.find("#idMesFabricacion").val(),
			anioFabricacion: $form.find("#anioFabricacion").val(),
			nombreFabricante: $form.find("#nombreFabricante").val(),
			idSubtipoTanque: $form.find("#idSubtipoTanque").val(),
			idTipoInstalacion: $form.find("#idTipoInstalacion").val(),
			volumenNominal: $form.find("#volumenNominal").val(),
			
			fechaCertificacionTanque: $form.find("#fechaCertificacionTanqueEst").val(),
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
			recipienteIntFechaCertificacion: $form.find("#recipienteIntFechaCertificacionCert").val(),
			recipienteIntIdCertificado: $form.find("#recipienteIntIdCertificado").val(),
			recipienteIntOtroCertificado: $form.find("#recipienteIntOtroCertificado").val(),
			recipienteIntNumCertificado: $form.find("#recipienteIntNumCertificado").val(),
			
			recipienteExtNormaDisenoFabricacion: $form.find("#recipienteExtNormaDisenoFabricacion").val(),
			recipienteExtIdTipoMaterial: $form.find("#recipienteExtIdTipoMaterial").val(),
			recipienteExtTipoAcero: $form.find("#recipienteExtTipoAcero").val(),
			recipienteExtEspesorCuerpo: $form.find("#recipienteExtEspesorCuerpo").val(),
			recipienteExtEspesorCabezal: $form.find("#recipienteExtEspesorCabezal").val(),
			
			nroExpedienteIngreso: $form.find("#nroExpedienteIngreso").val(),
			
			equipamientoTanqueEstacionario: equipamientoTanqueEstacionario,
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
	                $("#dialogMantTanqueEstacionarioGnl").dialog("close");
	                mainTanqueEstacionarioGnl.gridTanqueGnl('TanqueGnl');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	
	validaGuardarTanque: function(accion){
		$form = $('#formMantTanqueEstacionarioGnl');
		
	    var valido = $form.validateAllForm("#divMensajeValidaFormMantTanqueGnl");
	    var fechaFabricacion = $form.find('#anioFabricacion').val();
	    var pregunta;

	    if(accion=='modificar'){
	        pregunta=constant.preguntaConfirmacion.edit;
	    }else if(accion=='insertar'){
	        pregunta=constant.preguntaConfirmacion.save;
	    }

	    if( valido && mantTanqueEstacionarioGnl.validaFechaFabricacion() ){
	        confirmer.open(pregunta,"mantTanqueEstacionarioGnl.guardarTanque('" + accion + "')");
	    }
	},
	
	validaFechaFabricacion: function() {
		$form = $('#formMantTanqueEstacionarioGnl');
		
	    var fechaInstalacion = $form.find("#fechaInstalacionEst").val();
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
		$form = $('#formMantTanqueEstacionarioGnl');
		
		var certificado_seleccionado = $form.find('#recipienteIntIdTipoCabezal').val();
		var certificado_otros = $form.find('#recipienteIntIdTipoCabezal option[data-codigocolumna=' + TIPO_CABEZAL_OTROS + ']').val();
		var disabled = (parseInt(certificado_seleccionado) != parseInt(certificado_otros));
		if( disabled ){
			$form.find('#recipienteIntOtroTipoCabezal').val('');
		}
		$form.find('#recipienteIntOtroTipoCabezal').prop( "disabled", disabled );
	},
	
	onChange_certificado: function(){
		$form = $('#formMantTanqueEstacionarioGnl');
		
		var certificado_seleccionado = $form.find('#recipienteIntIdCertificado').val();
		var certificado_otros = $form.find('#recipienteIntIdCertificado option[data-codigocolumna=' + TIPO_CERTIFICADO_OTROS + ']').val();
		var disabled = (parseInt(certificado_seleccionado) != parseInt(certificado_otros));
		if( disabled ){
			$form.find('#recipienteIntOtroCertificado').val('');
		}
		$form.find('#recipienteIntOtroCertificado').prop( "disabled", disabled );
	},
	
	onChange_tipoMaterialRecipienteInt: function(){
		$form = $('#formMantTanqueEstacionarioGnl');
		var material_seleccionado = $form.find('#recipienteIntIdTipoMaterial').val();
		var material_acero = $form.find('#recipienteIntIdTipoMaterial option[data-codigocolumna=' + TIPO_MATERIAL_ACERO_RECIPIENTE_INT_TANQUE_EST + ']').val();
		var disabled = (parseInt(material_seleccionado) != parseInt(material_acero));
		if( disabled ){
			$form.find('#recipienteIntTipoAcero').val('');
		}
		$form.find('#recipienteIntTipoAcero').prop( "disabled", disabled );
	},
	
	onChange_tipoMaterialRecipienteExt: function(){
		$form = $('#formMantTanqueEstacionarioGnl');
		var material_seleccionado = $form.find('#recipienteExtIdTipoMaterial').val();
		var material_acero = $form.find('#recipienteExtIdTipoMaterial option[data-codigocolumna=' + TIPO_MATERIAL_ACERO_RECIPIENTE_EXT_TANQUE_EST + ']').val();
		var disabled = (parseInt(material_seleccionado) != parseInt(material_acero));
		if( disabled ){
			$form.find('#recipienteExtTipoAcero').val('');
		}
		$form.find('#recipienteExtTipoAcero').prop( "disabled", disabled );
	}

};


$(function() {
	mantTanqueEstacionarioGnl.init();
});
