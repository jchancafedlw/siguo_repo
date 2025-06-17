var general = (function(){ 
	 function inicio(){
		$("#txtRUCUO").alphanum(constant.valida.alphanum.numeros);
		$("#txtRazonSocialUO").alphanum(constant.valida.alphanum.descrip);
		$("#txtNombreComercialUO").alphanum(constant.valida.alphanum.descrip);
		$("#txtObservacionesUO").alphanum(constant.valida.alphanum.descrip);
		var validarDatosGenerales = $('#divMensajeValidaFormDatosGenerales');
		var msjAccion="";
		$('#btnGuardarDatosGenerales').click(function() {
			$('#txtRazonSocialUO').val($('#txtRazonSocialUO').val().trim());
			$('#txtNombreComercialUO').val($('#txtNombreComercialUO').val().trim());
			$('#txtObservacionesUO').val($('#txtObservacionesUO').val().trim());
			var validar = $('#formDatosGenerales').validateAllForm("#divMensajeValidaFormDatosGenerales");
			if(validar){
				if($("#txtRUCUO").val().length==11){
					validarDatosGenerales.hide();
					validarDatosGenerales.html("");
					if($('#tipoDatosGenerales').val()=='IN'){
						msjAccion=constant.preguntaConfirmacion.save;
						confirmer.open(msjAccion,"general.guardarUnidadSupervisada()");
					} else {
						msjAccion=constant.preguntaConfirmacion.edit;
						confirmer.open(msjAccion,"general.guardarUnidadSupervisada()");
					}
				} else {
					validarDatosGenerales.show();
					validarDatosGenerales.focus();
					validarDatosGenerales.html("* Ingrese n&uacute;mero RUC correctamente.");
				}
			} else {
				validarDatosGenerales.show();
				validarDatosGenerales.focus();
				validarDatosGenerales.html("* Ingresar informaci&oacute;n correctamente.");
			}
		});
	}
	function guardarUnidadSupervisada(){
		$.ajax({
            url:baseURL + "pages/datosGenerales/guardarUnidadOperativa", 
            type:'post',
            async:false,
            data:{
            	nombreUnidad:$('#txtRazonSocialUO').val().toUpperCase().trim(),
            	nombreComercial:$('#txtNombreComercialUO').val().toUpperCase().trim(),
            	tipoEstablecimiento:$('#slctTipoEstablecimientoUO').val(),
            	ruc:$('#txtRUCUO').val(),
            	idActividad:$('#idActividadDatosGenerales').val(),
            	observaciones:$('#txtObservacionesUO').val()
            },
            beforeSend:muestraLoading,
            success:function(data){  
            	ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	            	if($('#tipoDatosGenerales').val()=='IN'){ mensajeGrowl("success", constant.confirm.save, ""); } 
	            	else { mensajeGrowl("success", constant.confirm.edit, ""); }	                
	                $('#txtCodOsinergminUO').val(data.codigoOsinergmin);
	            	$('#txtRegistroHidrocarburosUO').val(data.RHO.numeroRegistroHidrocarburo);
	            	$('#txtIdRegistroHidrocarburo').val(data.RHO.idRegistroHidrocarburo);
	            	$('#txtNombreComercialUO').val(data.unidadOperativa.nombreComercial);  
	            	$('#txtEstadoRHO').val(data.RHO.estadoProcesoDescripcion);
	            	$('#txtIdRegistroHidrocarburo').val(data.RHO.idRegistroHidrocarburo);
	            	$('#txtRUCUO').val(data.unidadOperativa.ruc);
	            	$('#tipoDatosGenerales').val(data.tipo);
	            	$('#menuCircular li').removeClass('disabled');
	            	$('#tabsSecciones li').removeClass('disabled');
	            	
	            	$('#tabsSecciones li a').prop( "disabled", false );
	            	$('#tabsSecciones li a').removeClass("estiloSeccionBloqueada");
        		    
	            	$('#tipo').val('MO');
	            	$('#IdUnidadSupervisada').val(data.unidadOperativa.idUnidadSupervisada);
	            	
	            	var titulo='DATOS DE LA UNIDAD OPERATIVA ';
	            	if(data.unidadOperativa!=null && data.unidadOperativa.nombreUnidad!=null){
	            		titulo+=' - ' + data.unidadOperativa.nombreUnidad;
	            		if(data.codigoOsinergmin!=null){
	            			titulo+=' - ' + data.codigoOsinergmin + ' - ACTIVIDAD ';
	            		} else {
	            			titulo+=' - ACTIVIDAD ';
	            		}
	            	} 
	            	if(data.actividad!=null && data.actividad.codigo!=null){
	            		titulo+=' - ' + data.actividad.codigo;
	            		if(data.actividad.nombre!=null){
	            			titulo+=' - ' + data.actividad.nombre;
	            		}
	            	}	            	
	            	
	            	$('#spanTituloGeneral').html(titulo);
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }            	
            },
	        error:errorAjax
		});	
	}
	return {
		inicio:inicio,
		guardarUnidadSupervisada:guardarUnidadSupervisada
	};		
})();
$(function(){	
	confirmer.start();
	boton.closeDialog();
	general.inicio();
});

function actualizarUO(codOsi,idUniSupervisada){
	$.ajax({
        url:baseURL + "pages/datosGenerales/sincronizarUnidadOperativa", 
        type:'post',
        async:false,
        data:{
        	codOsi:codOsi.trim(),
        	uniSupervisada:idUniSupervisada.trim()
        },
        beforeSend:muestraLoading,
        success:function(data){  

        	ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	if($('#tipoDatosGenerales').val()=='MO'){ mensajeGrowl("success", constant.confirm.edit, ""); } 
                $('#txtCodOsinergminUO').val(data.codigoOsinergmin);
                $('#txtRazonSocialUO').val(data.unidadOperativa.nombreUnidad);
            	$('#txtRegistroHidrocarburosUO').val(data.RHO.numeroRegistroHidrocarburo);
            	$('#txtIdRegistroHidrocarburo').val(data.RHO.idRegistroHidrocarburo);
            	$('#txtNombreComercialUO').val(data.unidadOperativa.nombreComercial);  
            	$('#txtEstadoRHO').val(data.RHO.estadoProcesoDescripcion);
            	$('#txtIdRegistroHidrocarburo').val(data.RHO.idRegistroHidrocarburo);
            	$('#txtRUCUO').val(data.unidadOperativa.ruc);
            	$('#tipoDatosGenerales').val(data.tipo);
            	$('#menuCircular li').removeClass('disabled');
            	$('#tabsSecciones li').removeClass('disabled');
            	
            	$('#tabsSecciones li a').prop( "disabled", false );
            	$('#tabsSecciones li a').removeClass("estiloSeccionBloqueada");
    		    
            	$('#tipo').val('MO');
            	$('#IdUnidadSupervisada').val(data.unidadOperativa.idUnidadSupervisada);
            	$('#txtActividadUO').val(data.actividad.codigo+' - '+ data.actividad.nombre);
            	var titulo='DATOS DE LA UNIDAD OPERATIVA ';
            	if(data.unidadOperativa!=null && data.unidadOperativa.nombreUnidad!=null){
            		titulo+=' - ' + data.unidadOperativa.nombreUnidad;
            		if(data.codigoOsinergmin!=null){
            			titulo+=' - ' + data.codigoOsinergmin + ' - ACTIVIDAD ';
            		} else {
            			titulo+=' - ACTIVIDAD ';
            		}
            	} 
            	if(data.actividad!=null && data.actividad.codigo!=null){
            		titulo+=' - ' + data.actividad.codigo;
            		if(data.actividad.nombre!=null){
            			titulo+=' - ' + data.actividad.nombre;
            		}
            	}	            	
            	
            	$('#spanTituloGeneral').html(titulo);
            } else if(data.resultado=="ERROR ACTIVIDAD"){
                mensajeGrowl("error", "No se pudo obtener informacion de SFH. Validar Actividad.", "");

            }else {
                mensajeGrowl("error", data.mensaje, "");
            }            	
        },
        error:errorAjax
	});	
}