/**
* Resumen		
* Objeto			: mantenimientoDireccionAgente.js
* Descripción		: Clase JavaScript mantenimientoDireccionAgente
* Fecha de Creación	: 17/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 09
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
var mantDireccionAgente = (function(){ 
	function inicio(){
		 $("#txtNombreViaDUS").alphanum(constant.valida.alphanum.alfanumerico);
		 $("#txtnumeroViaDUS").alphanum(constant.valida.alphanum.numeros);
		 $("#txtInteriorDUS").alphanum(constant.valida.alphanum.alfanumerico);
		 $("#txtLoteDUS").alphanum(constant.valida.alphanum.alfanumerico);
		 $("#txtManzanaDUS").alphanum(constant.valida.alphanum.alfanumerico);
		 
		 $("#txtKilometroDUS").numeric(constant.valida.alphanum.kilometros);
		 $("#txtEtapaDUS").alphanum(constant.valida.alphanum.alfanumerico);
		 $("#txtBlockDUS").alphanum(constant.valida.alphanum.alfanumerico);
		 $("#txtNumeroDepartamentoDUS").alphanum(constant.valida.alphanum.numeros);
		 $("#txtUrbanizacionDUS").alphanum(constant.valida.alphanum.alfanumerico);
		 
		 $("#txtDireccionCompletaDUS").alphanum(constant.valida.alphanum.descrip);
		 $("#txtReferenciaDUS").alphanum(constant.valida.alphanum.descrip);
		 $("#txtTelefonoUnoDUS").alphanum(constant.valida.alphanum.numeros);
		 $("#txtTelefonoDosDUS").alphanum(constant.valida.alphanum.numeros);
		 $("#txtTelefonoTresDUS").alphanum(constant.valida.alphanum.numeros);
		 
		 $("#txtFaxDUS").alphanum(constant.valida.alphanum.numeros);
		// $("#txtCorreoDUS").alphanum(constant.valida.alphanum.alfanumerico);
		 
		 //Ajuste - mdiosesf - Inicio
		 $('#txtPuntoX').numeric(constant.valida.alphanum.tipoCoordenadaGeo);
		 $('#txtPuntoY').numeric(constant.valida.alphanum.tipoCoordenadaGeo);
		 //Ajuste - mdiosesf - Fin
		 $('#txtNombreViaDUS,#txtnumeroViaDUS,#txtInteriorDUS,#txtLoteDUS,#txtManzanaDUS,#txtKilometroDUS,#txtEtapaDUS,#txtBlockDUS,#txtNumeroDepartamentoDUS,#txtUrbanizacionDUS').keyup(function(){
			 armarDireccionCompleto('#cmbTipoViaDUS','#txtNombreViaDUS','#txtnumeroViaDUS','#txtInteriorDUS','#txtLoteDUS',
	        						'#txtManzanaDUS','#txtKilometroDUS','#txtEtapaDUS','#txtBlockDUS',
	        						'#txtNumeroDepartamentoDUS','#txtUrbanizacionDUS','#txtDireccionCompletaDUS');
		 }); 	
		 
		 $('#cmbTipoViaDUS').change(function(){
			 armarDireccionCompleto('#cmbTipoViaDUS','#txtNombreViaDUS','#txtnumeroViaDUS','#txtInteriorDUS','#txtLoteDUS',
	        						'#txtManzanaDUS','#txtKilometroDUS','#txtEtapaDUS','#txtBlockDUS',
	        						'#txtNumeroDepartamentoDUS','#txtUrbanizacionDUS','#txtDireccionCompletaDUS');
		 }); 
		 
		$('#btnGuardarDirecAgente').click(function() {
			validarMantActualizarDireccionUnidadSupervisada ();
		});
		
		$('#cmbDepartamentoDUS').change(function() { 
			mantDireccionAgente.cargarProvincias();
		});
		
		$('#cmbProvinciaDUS').change(function() { 
			mantDireccionAgente.cargarDistritos();
		});
		
		$("input[name=tipoCoordenada]").click( function(){
			mantDireccionAgente.validacionTipoCoordenada();
		});
		
		$("#txtKilometroDUS").focusout( function() {	 
			if($(this).val()!=null){
				  if($(this).val().indexOf('.')!=-1){    
				       if($(this).val().split(".")[1].length == 0){               
				    	   this.value = (this.value).substring(0,(this.value).length-1);
				       }  
				  } 
			}
			return this;
		});
		
		$(document).ready(function() {			
			
			
			mantDireccionAgente.cargarProvincias();			
			$('#cmbProvinciaDUS').val($('#idProvinciaDireccionUnidadSupervisada').val());
			mantDireccionAgente.cargarDistritos();
			$('#cmbDistritoDUS').val($('#idDistritoDireccionUnidadSupervisada').val());
			
			var idDireccionUnidadSupervisada=null;
			if($('#tipoMantDireccionAgente').val()!='insertar'){
				idDireccionUnidadSupervisada=$('#idDireccionUnidadSupervisadaMant').val();
			}			
			mantDireccionAgente.validacionTipoCoordenada();
			
			/*$('#txtPuntoX').blur(function(){
				var valLong = validaFormatoLatitudLongitud($(this).val());
					if(valLong==1){
						validarLatitudLongitud.show();
						validarLatitudLongitud.html("El formato es incorrecto");
					}else {
						validarLatitudLongitud.hide();
						validarLatitudLongitud.html("");
					}
			});
			
			$('#txtPuntoY').blur(function(){
				var valLong = validaFormatoLatitudLongitud($(this).val());
					if(valLong==1){
						validarLatitudLongitud.show();
						validarLatitudLongitud.html("El formato es incorrecto");
					}else {
						validarLatitudLongitud.hide();
						validarLatitudLongitud.html("");
					}
			});*/
		});	
	}
	
	function validacionTipoCoordenada(){
		//validacion del Tipo Coordenada.
		  if($('input[name=tipoCoordenada]:checked').attr('codigo')!=undefined){
		     if($('input[name=tipoCoordenada]:checked').attr('codigo') == constant.tipoCoordenada.utm){
			    	$('#txtPuntoX').removeAttr("validate");  		
			        $('#txtPuntoX').prop("disabled", true);
			        $('#txtPuntoX').attr('readonly', true);
						       
			        $('#txtPuntoY').removeAttr("validate");     
			        $('#txtPuntoY').prop("disabled", true); 
			        $('#txtPuntoY').attr('readonly', true);	
			        
			      /*  $('#txtPuntoX').val("");
			        $('#txtPuntoY').val("");
			        $('#txtZonaPunto').val("");
					$('#txtBandaPunto').val("");
					$('#txtNorthingPunto').val("");
					$('#txtEastingPunto').val("");*/
	
			        $('#txtZonaPunto').prop("disabled", false);
					$('#txtZonaPunto').attr('readonly', false);
			        $('#txtZonaPunto').attr("validate","[O]");
			        $('#txtBandaPunto').prop("disabled", false);
					$('#txtBandaPunto').attr('readonly', false);
			        $('#txtBandaPunto').attr("validate","[O]");
			        $('#txtNorthingPunto').prop("disabled", false);
					$('#txtNorthingPunto').attr('readonly', false);
			        $('#txtNorthingPunto').attr("validate","[O]");
			        $('#txtEastingPunto').prop("disabled", false);
					$('#txtEastingPunto').attr('readonly', false);
			        $('#txtEastingPunto').attr("validate","[O]");       
		     } else if($('input[name=tipoCoordenada]:checked').attr('codigo') == constant.tipoCoordenada.geo){
		       $('#txtPuntoX').prop("disabled", false);
		        $('#txtPuntoX').attr('readonly', false);
				$('#txtPuntoX').attr("validate","[O]");			       
		        $('#txtPuntoY').prop("disabled", false); 
		        $('#txtPuntoY').attr('readonly', false);
				$('#txtPuntoY').attr("validate","[O]");    

				$('#txtZonaPunto').removeAttr("validate"); 
		        $('#txtZonaPunto').prop("disabled", true);
				$('#txtZonaPunto').attr('readonly', true);	
				$('#txtBandaPunto').removeAttr("validate");  
		        $('#txtBandaPunto').prop("disabled", true);
				$('#txtBandaPunto').attr('readonly', true);
				$('#txtNorthingPunto').removeAttr("validate");  
		        $('#txtNorthingPunto').prop("disabled", true);
				$('#txtNorthingPunto').attr('readonly', true);
				$('#txtEastingPunto').removeAttr("validate"); 
		        $('#txtEastingPunto').attr("disabled", true);
				$('#txtEastingPunto').attr('readonly', true);
				 /*	$('#txtPuntoX').val("");
			    $('#txtPuntoY').val("");
				$('#txtZonaPunto').val("");
				$('#txtBandaPunto').val("");
				$('#txtNorthingPunto').val("");
				$('#txtEastingPunto').val("");*/	
		     }
		  } else {
			    $('#txtPuntoX').prop("disabled", true);
		        $('#txtPuntoX').attr('readonly', true);
		        $('#txtPuntoY').prop("disabled", true); 
		        $('#txtPuntoY').attr('readonly', true);

				$('#txtZonaPunto').removeAttr("validate"); 
		        $('#txtZonaPunto').prop("disabled", true);
				$('#txtZonaPunto').attr('readonly', true);	
				$('#txtBandaPunto').removeAttr("validate");  
		        $('#txtBandaPunto').prop("disabled", true);
				$('#txtBandaPunto').attr('readonly', true);
				$('#txtNorthingPunto').removeAttr("validate");  
		        $('#txtNorthingPunto').prop("disabled", true);
				$('#txtNorthingPunto').attr('readonly', true);
				$('#txtEastingPunto').removeAttr("validate"); 
		        $('#txtEastingPunto').attr("disabled", true);
				$('#txtEastingPunto').attr('readonly', true);	  
		  }	  
	}
	
	function getparametros(accion){
		var x=0;
		var parametros = "_=p";
		parametros += "&accion="+accion;
		parametros += "&idUnidadSupervisada="+$('#idUnidadSupervisadaDireccion').val();				 
		if(accion!='insertar'){
			 parametros += "&idDirccionUnidadSuprvisada="+$('#idDireccionUnidadSupervisadaMant').val();	
		}							
		parametros += "&idTipoDireccion.idMaestroColumna="+$('#cmbTipoDireccionDUS').val();				
		parametros += "&departamento.idDepartamento="+$('#cmbDepartamentoDUS').val();		
		parametros += "&provincia.idProvincia="+$('#cmbProvinciaDUS').val();
		parametros += "&distrito.idDistrito="+$('#cmbDistritoDUS').val();
		parametros += "&idTipoVia.idMaestroColumna="+$('#cmbTipoViaDUS').val();
		parametros += "&descripcionVia="+$('#txtNombreViaDUS').val().trim().toUpperCase();
		parametros += "&numeroVia="+$('#txtnumeroViaDUS').val().trim().toUpperCase();				
		parametros += "&interior="+$('#txtInteriorDUS').val().trim().toUpperCase();
		parametros += "&manzana="+$('#txtManzanaDUS').val().trim().toUpperCase();
		parametros += "&lote="+$('#txtLoteDUS').val().trim().toUpperCase();				
		parametros += "&kilometro="+$('#txtKilometroDUS').val().trim().toUpperCase();
		parametros += "&blockChalet="+$('#txtBlockDUS').val().trim().toUpperCase();
		parametros += "&etapa="+$('#txtEtapaDUS').val().trim().toUpperCase();				
		parametros += "&numeroDepartamento="+$('#txtNumeroDepartamentoDUS').val().trim().toUpperCase();
		parametros += "&urbanizacion="+$('#txtUrbanizacionDUS').val().trim().toUpperCase();				
		parametros += "&direccionCompleta="+$('#txtDireccionCompletaDUS').val().trim().toUpperCase();				
		parametros += "&referencia="+$('#txtReferenciaDUS').val().trim().toUpperCase();				
		parametros += "&telefono1="+$('#txtTelefonoUnoDUS').val().trim().toUpperCase();	
		parametros += "&telefono2="+$('#txtTelefonoDosDUS').val().trim().toUpperCase();	
		parametros += "&telefono3="+$('#txtTelefonoTresDUS').val().trim().toUpperCase();				
		parametros += "&fax="+$('#txtFaxDUS').val().trim().toUpperCase();
		parametros += "&correoElectronico="+$('#txtCorreoDUS').val();
		if($('input[name=tipoCoordenada]:checked').attr('id')!=undefined){
			parametros += "&listaCoordenadas[0].tipoCoordenada.idMaestroColumna="+$('input[name=tipoCoordenada]:checked').attr('id');
			parametros += "&listaCoordenadas[0].idCoordenada="+$('#idCoordenadaDA').val();
			if(accion!='insertar'){
				 parametros += "&listaCoordenadas[0].idDireccionUniSup="+$('#idDireccionUnidadSupervisadaMant').val();	
			}	
		}
		if($('#txtPuntoX').val()!='' || $('#txtPuntoY').val()!='' || $('#txtBandaPunto').val()!='' || $('#txtZonaPunto').val()!='' || $('#txtNorthingPunto').val()!='' || $('#txtEastingPunto').val()!=''){
			parametros += "&listaCoordenadas[0].listaPuntos[0].idPunto="+$('#idPuntoDA').val();
			parametros += "&listaCoordenadas[0].listaPuntos[0].coordenadaX="+$('#txtPuntoX').val();				
			parametros += "&listaCoordenadas[0].listaPuntos[0].coordenadaY="+$('#txtPuntoY').val();							
			parametros += "&listaCoordenadas[0].listaPuntos[0].bandautm="+$('#txtBandaPunto').val();
			parametros += "&listaCoordenadas[0].listaPuntos[0].zonautm="+$('#txtZonaPunto').val();	
			parametros += "&listaCoordenadas[0].listaPuntos[0].norteutm="+$('#txtNorthingPunto').val();				
			parametros += "&listaCoordenadas[0].listaPuntos[0].esteutm="+$('#txtEastingPunto').val();
		}
		
		return parametros;
	}

	function validarMantActualizarDireccionUnidadSupervisada (){
		$('#txtNombreViaDUS').val($('#txtNombreViaDUS').val().trim());
		$('#txtnumeroViaDUS').val($('#txtnumeroViaDUS').val().trim());
		$('#txtInteriorDUS').val($('#txtInteriorDUS').val().trim());
		$('#txtLoteDUS').val($('#txtLoteDUS').val().trim());
		$('#txtManzanaDUS').val($('#txtManzanaDUS').val().trim());
		$('#txtKilometroDUS').val($('#txtKilometroDUS').val().trim());
		$('#txtEtapaDUS').val($('#txtEtapaDUS').val().trim());
		$('#txtBlockDUS').val($('#txtBlockDUS').val().trim());
		$('#txtNumeroDepartamentoDUS').val($('#txtNumeroDepartamentoDUS').val().trim());
		$('#txtUrbanizacionDUS').val($('#txtUrbanizacionDUS').val().trim());
		$('#txtDireccionCompletaDUS').val($('#txtDireccionCompletaDUS').val().trim());
		$('#txtReferenciaDUS').val($('#txtReferenciaDUS').val().trim());
		$('#txtTelefonoUnoDUS').val($('#txtTelefonoUnoDUS').val().trim());
		$('#txtTelefonoDosDUS').val($('#txtTelefonoDosDUS').val().trim());
		$('#txtTelefonoTresDUS').val($('#txtTelefonoTresDUS').val().trim());
		$('#txtFaxDUS').val($('#txtFaxDUS').val().trim());
		$('#txtCorreoDUS').val($('#txtCorreoDUS').val().trim());		
		$('#txtPuntoX').val($('#txtPuntoX').val().trim());
		$('#txtPuntoY').val($('#txtPuntoY').val().trim());
		$('#txtZonaPunto').val($('#txtZonaPunto').val().trim());
		$('#txtBandaPunto').val($('#txtBandaPunto').val().trim());
		$('#txtNorthingPunto').val($('#txtNorthingPunto').val().trim());
		$('#txtEastingPunto').val($('#txtEastingPunto').val().trim());
		
		var validar = $('#frmMantDireccionUnidadSupervisada').validateAllForm("#divMensajeValidaFormMantDireccionUnidadSupervisada");
		var validarMensajesError = $('#divMensajeValidaFormMantDireccionUnidadSupervisada');
		validarMensajesError.hide();
		validarMensajesError.html("");
		if($('input[name=tipoCoordenada]:checked').attr('codigo') == constant.tipoCoordenada.utm){
				//Conversión de UTM a Latitud y Longitud
				latlon = new Array(2);
		        utmX =$('#txtEastingPunto').val();
				utmY = $('#txtNorthingPunto').val();
				zone = $('#txtZonaPunto').val();	
				
		        var x, y, zone, southhemi;  

				if(isNaN (parseFloat (utmX))){
					validarMensajesError.show();
					validarMensajesError.html("Por favor ingrese un valor válido para el ESTE UTM");
					 return false;
				}else {
					validarMensajesError.hide();
					validarMensajesError.html("");
				}
		        x = parseFloat (utmX);
		        if (isNaN (parseFloat (utmY))) {
		        	validarMensajesError.show();
		        	validarMensajesError.html("Por favor ingrese un valor válido para NORTE UTM.");
		            return false;
		        }else {
		        	validarMensajesError.hide();
		        	validarMensajesError.html("");
				}
		        y = parseFloat (utmY);
		        if (isNaN (parseInt (zone))) {
		        	validarMensajesError.show();
		        	validarMensajesError.html("Por favor ingrese una zona válida UTM.");
		            return false;
		        }else {
		        	validarMensajesError.hide();
		        	validarMensajesError.html("");
				}
		        zone = parseFloat (zone);
		        southhemi=true;
		        UTMXYToLatLon (x, y, zone, southhemi, latlon);
		        $('#txtPuntoY').val(RadToDeg (latlon[1]));
		        $('#txtPuntoX').val(RadToDeg (latlon[0]));
		        
		        lat = parseFloat ($('#txtPuntoX').val());
		        
				
		        if ((lat < -90.0) || (90.0 < lat)) {  
		        	validarMensajesError.show();
		        	validarMensajesError.html("La latitud ingresada esta fuera de rango.  " +
		                   "Por favor ingrese un valor comprendido entre [-90, 90].");
		            return false;
		        }else {
		        	validarMensajesError.hide();
		        	validarMensajesError.html("");
				}
		        lon = parseFloat ( $('#txtPuntoY').val());
		    	
		        if ((lon < -180.0) || (180.0 <= lon)) {
		        	validarMensajesError.show();
		        	validarMensajesError.html("La longitud ingresada esta fuera de rango.  " +
		                   "Por favor ingrese un valor comprendido entre [-180, 180).");
		            return false;
		        }else {
		        	validarMensajesError.hide();
		        	validarMensajesError.html("");
				}

		     } else if($('input[name=tipoCoordenada]:checked').attr('codigo') == constant.tipoCoordenada.geo){
		    
				if($('#txtPuntoX').val()!="" && $('#txtPuntoY').val()!=""){
				//Conversión de coordenadas de Latitud y Longitud a Coore
				var xy = new Array(2);
				
		        lat = parseFloat ($('#txtPuntoX').val());
		        
		        if ((lat < -90.0) || (90.0 < lat)) {  
		        	validarMensajesError.show();
		        	validarMensajesError.html("La latitud ingresada esta fuera de rango.  " +
		                   "Por favor ingrese un valor comprendido entre [-90, 90].");
		            return false;
		        }else {
		        	validarMensajesError.hide();
		        	validarMensajesError.html("");
				}
		        lon = parseFloat ( $('#txtPuntoY').val());
		    	
		        if ((lon < -180.0) || (180.0 <= lon)) {
		        	validarMensajesError.show();
		        	validarMensajesError.html("La longitud ingresada esta fuera de rango.  " +
		                   "Por favor ingrese un valor comprendido entre [-180, 180).");
		            return false;
		        }else {
		        	validarMensajesError.hide();
		        	validarMensajesError.html("");
				}
		        
		        // Compute the UTM zone.
		        zone1 = Math.floor ((lon + 180.0) / 6) + 1;

		        zone = LatLonToUTMXY (DegToRad (lat), DegToRad (lon), zone1, xy);

				/* Set the output controls.  */
				$("#txtZonaPunto").val(zone);
				$("#txtEastingPunto").val(xy[0]);
				$("#txtNorthingPunto").val(xy[1]);
				$("#txtBandaPunto").val("L");
				
				
				}
		     }
		
		if(validar){
			var accion=$('#accionDireccionUnidadSupervisada').val();
			pregunta = constant.preguntaConfirmacion.edit;
			if(accion=='insertar'){
				pregunta = constant.preguntaConfirmacion.save;
			}
			confirmer.open(pregunta,"mantDireccionAgente.procesarMantActualizarDireccionUnidadSupervisada('"+accion+"')");
		} else {
			mensajeGrowl("warn", "Falta completar la informaci&oacute;n de direcci&oacute;n.", "");
		}
	}
	
	function procesarMantActualizarDireccionUnidadSupervisada (accion){
	    var URL = baseURL + "pages/direccionAgente/actualizarDireccionUnidadSupervisada";
		$.ajax({
			url: URL,
	        type:'post',
	        async:false,
	        data: mantDireccionAgente.getparametros(accion),
			beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                direccionAgente.procesarGridDireccionUnidadSupervisada();
	                $('#dialogMantenimientoDireccionAgente').dialog('close');
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
		});     
	}

	function cargarProvincias(){
		$.ajax({
            url:baseURL+"pages/direccionAgente/findProvincias", 
            type:'get',
            async:false,
            data:{
            	idDepartamento : $('#cmbDepartamentoDUS').val()
            },
            beforeSend:muestraLoading,
            success:function(data){  
            	ocultaLoading();
            	var html = '<option value="">--Seleccione--</option>';
    			var len = data.length;				
    			for (var i=0;i<len;i++) {
    				html += '<option value="' + data[i].idProvincia + '">' + data[i].nombre + '</option>';
    			}
    			html += '</option>';
    			$('#cmbProvinciaDUS').html(html);
    			html = '<option value="">--Seleccione--</option>';
    			$('#cmbDistritoDUS').html(html);
            },
	        error:errorAjax
		});	
	}
	
	function cargarDistritos(){
		$.ajax({
            url:baseURL+"pages/direccionAgente/findDistritos", 
            type:'get',
            async:false,
            data:{
            	idDepartamento : $("#cmbDepartamentoDUS").val(),
    			idProvincia : $("#cmbProvinciaDUS").val()
            },
            beforeSend:muestraLoading,
            success:function(data){  
            	ocultaLoading();
            	var html = '<option value="">--Seleccione--</option>';
    			var len = data.length;
    			for ( var i = 0; i < len; i++) {
    				html += '<option value="' + data[i].idDistrito + '">'
    						+ data[i].nombre + '</option>';
    			}
    			html += '</option>';
    			$('#cmbDistritoDUS').html(html);
            },
	        error:errorAjax
		});	
	}
	return {
		inicio:inicio,
		validarMantActualizarDireccionUnidadSupervisada:validarMantActualizarDireccionUnidadSupervisada,
		procesarMantActualizarDireccionUnidadSupervisada:procesarMantActualizarDireccionUnidadSupervisada,
		cargarProvincias:cargarProvincias,
		cargarDistritos:cargarDistritos,
		getparametros:getparametros,
		validacionTipoCoordenada:validacionTipoCoordenada
	};		
})();
$(function(){	
	confirmer.start();
	boton.closeDialog();
	mantDireccionAgente.inicio();
	$('#txtPuntoX').alphanum(constant.valida.alphanum.alfanumerico);
	
});