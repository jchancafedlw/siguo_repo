/**
* Resumen                        
* Objeto                 : mantenimientoAlmacenamiento.js
* Descripción            : JavaScript que maneja inserción y modificación de almacenamientos.
* Fecha de Creación      : 22/07/2016.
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
	$('#btnGuardarAlmacenamiento').click(function() {validaGuardarAlmacenamiento('insertar');});
	$('#btnEditarAlmacenamiento').click(function() {validaGuardarAlmacenamiento('modificar');});
		
	$('#btnGuardarAlmacenamientoTemp').click(function() {validaGuardarAlmacenamientoTemp('insertar');});

		
	confirmer.start();
	
	$('#idNumeroSerieAlmacenamiento').alphanum(constant.valida.alphanum.alfanumerico);
	$('#idAnioFabricacionAlmacenamiento').alphanum(constant.valida.alphanum.numeros);
	$('#idNumeroTanqueAlmacenamiento').alphanum(constant.valida.alphanum.numeros);

	$('#idLongitudAlmacenamiento').numeric(constant.valida.alphanum.decimalTanques);
	$('#idDiametroAlmacenamiento').numeric(constant.valida.alphanum.decimalTanques);
	twoDigits();
	
	// REQF-002 - BITMINDS - Inicio
	/*
	$('#idTipoTanqueAlmacenamiento').change(function(){
		var idMaestroColumna = this.value;
		findUMByTipoTanque(idMaestroColumna);
	});
	*/
	$('#idTipoTanqueAlmacenamiento').change(function(){
		var idMaestroColumna = this.value;
		var cilDim = $('#cilDim');
		var eliDim = $('#eliDim');
		var rectDim = $('#rectDim');
		var cuadDim = $('#cuadDim');
		var cuadDimProfundidad = $('#cuadDimProfundidad');
		var hidden = 'hidden';

		switch(idMaestroColumna) {
			case idTipoTanque.cilindrico:
				// CILINDRICO
				if(cilDim.hasClass(hidden)) {
					cilDim.removeClass(hidden);
				}
				if(!eliDim.hasClass(hidden)) {
					eliDim.addClass(hidden);
				}
				if(!rectDim.hasClass(hidden)) {
					rectDim.addClass(hidden);
				}
				if(!cuadDim.hasClass(hidden)) {
					cuadDim.addClass(hidden);
				}
				break;
			case idTipoTanque.eliptico:
				// ELIPTICO
				if(eliDim.hasClass(hidden)) {
					eliDim.removeClass(hidden);
				}
				if(!cilDim.hasClass(hidden)) {
					cilDim.addClass(hidden);
				}
				if(!rectDim.hasClass(hidden)) {
					rectDim.addClass(hidden);
				}
				if(!cuadDim.hasClass(hidden)) {
					cuadDim.addClass(hidden);
				}
				break;
			case idTipoTanque.rectangular:
				// RECTANGULAR
				if(rectDim.hasClass(hidden)) {
					rectDim.removeClass(hidden);
				}
				if(!cilDim.hasClass(hidden)) {
					cilDim.addClass(hidden);
				}
				if(!eliDim.hasClass(hidden)) {
					eliDim.addClass(hidden);
				}
				if(!cuadDim.hasClass(hidden)) {
					cuadDim.addClass(hidden);
				}
				break;
			case idTipoTanque.cuadrado:
				// CUADRADO
				if(cuadDim.hasClass(hidden)) {
					cuadDim.removeClass(hidden);
				}
				if(!cilDim.hasClass(hidden)) {
					cilDim.addClass(hidden);
				}
				if(!eliDim.hasClass(hidden)) {
					eliDim.addClass(hidden);
				}
				if(!rectDim.hasClass(hidden)) {
					rectDim.addClass(hidden);
				}
				break;
		}
	});
	// REQF-002 - BITMINDS - Fin
	
	// REQF-003 - BITMINDS - Inicio
	$('#idFechaInstalacionAlmacenamiento').datepicker();
	//$('#idProximaPruebaHermeticidadAlmacenamiento').datepicker();
	// REQF-003 - BITMINDS - Fin
	
	
});

function validaGuardarAlmacenamiento(accion){
	var validar = $('#formMantAlmacenamiento').validateAllForm("#divMensajeValidaFormMantAlmacenamiento");
	
	var validarFechaFabricacion = $('#divMensajeValidaFormMantAlmacenamiento');
	validarFechaFabricacion.hide();
	validarFechaFabricacion.html("");
	var fechaFabricacion=$('#idAnioFabricacionAlmacenamiento').val();
	
 
    var isChecked = $('#idProteccionPinturaAlmacenamiento').prop('checked') || 
                    $('#idProteccionCatodicaAlmacenamiento').prop('checked') || 
                    $('#idRevestimientoAlmacenamiento').prop('checked');

    
    if (!isChecked) {
        $('#proteccionGroup').addClass('error');  
        return;
    } else {
        $('#proteccionGroup').removeClass('error');  

    }
    
	var pregunta;
	
    if(accion=='modificar'){
    	pregunta=constant.preguntaConfirmacion.edit;
    }else if(accion=='insertar'){
    	pregunta=constant.preguntaConfirmacion.save;
    }
    
    if(validar){
    	if(validaFechaFabricacion(fechaFabricacion)){
    		validarFechaFabricacion.hide();
    		validarFechaFabricacion.html("");
    		confirmer.open(pregunta,"guardarAlmacenamiento('"+accion+"')");
    	}else{
    		validarFechaFabricacion.show();
    		validarFechaFabricacion.focus();
    		validarFechaFabricacion.html("* Ingrese un año de fabricación válido.");
    	}
    }
}

function validaGuardarAlmacenamientoTemp(accion){
	var validar = $('#formMantAlmacenamiento').validateAllForm("#divMensajeValidaFormMantAlmacenamiento");
	var validarFechaFabricacion = $('#divMensajeValidaFormMantAlmacenamiento');
	validarFechaFabricacion.hide();
	validarFechaFabricacion.html("");
	var fechaFabricacion=$('#idAnioFabricacionAlmacenamiento').val();
    var isChecked = $('#idProteccionPinturaAlmacenamiento').prop('checked') || 
                    $('#idProteccionCatodicaAlmacenamiento').prop('checked') || 
                    $('#idRevestimientoAlmacenamiento').prop('checked');

    
    if (!isChecked) {
        $('#proteccionGroup').addClass('error');  
        return;
    } else {
        $('#proteccionGroup').removeClass('error');  

    }
    
	var pregunta;
	
    if(accion=='modificar'){
    	pregunta=constant.preguntaConfirmacion.edit;
    }else if(accion=='insertar'){
    	pregunta=constant.preguntaConfirmacion.save;
    }
    
    if(validar){
    	if(validaFechaFabricacion(fechaFabricacion)){
    		validarFechaFabricacion.hide();
    		validarFechaFabricacion.html("");
    		confirmer.open(pregunta,"guardarAlmacenamientoTemp('"+accion+"')");
    	}else{
    		validarFechaFabricacion.show();
    		validarFechaFabricacion.focus();
    		validarFechaFabricacion.html("* Ingrese un año de fabricación válido.");
    	}
    }
}


function validaFechaFabricacion(year) {
	if(year!="" || year.length!=0){
		var text = /^[0-9]+$/;
		if (year != 0) {
		    if ((!text.test(year))) {
		        return false;
		    }
		    var current_year=new Date().getFullYear();
		    if((year < 1920) || (year > current_year)){
		        return false;
		    }
		    return true;
		}
	}else{
		return true;
	}
}

function guardarAlmacenamiento(accion) {
	
	var tipoTanque = $('#idTipoTanqueAlmacenamiento').val();
	var profundidad;
	var idUnidadProfundidad;
	var flag = true;	
	
	if (String(nroTanque) === $("#idNumeroTanqueAlmacenamiento").val().trim()){
		flag = false;	
	}
	
	
	switch (tipoTanque) {
		case idTipoTanque.eliptico:
			profundidad = $('#idEliProfundidadAlmacenamiento').val();
			idUnidadProfundidad = $('#idUMEliProfundidadAlmacenamiento').val();
			break;
		case idTipoTanque.rectangular:
			profundidad = $('#idRectProfundidadAlmacenamiento').val();
			idUnidadProfundidad = $('#idUMRectProfundidadAlmacenamiento').val();
			break;
		case idTipoTanque.cuadrado:
			//profundidad = $('#idCuadProfundidadAlmacenamiento').val();
			idUnidadProfundidad = $('#idUMCuadProfundidadAlmacenamiento').val();
			break;
	}
	
	var data = {
        	accion: accion,
			flag: flag,
        	idAlmacenamiento: $('#idAlmacenamiento').val(),
        	numero: $('#idNumeroTanqueAlmacenamiento').val(),
        	numeroSerie: $('#idNumeroSerieAlmacenamiento').val(),
        	'idMesFabricacion.idMaestroColumna': $('#idMesFabricacion').val(),
        	anioFabricacion: $('#idAnioFabricacionAlmacenamiento').val(),
        	longitud: $('#idLongitudAlmacenamiento').val(),
        	idUnidadMedidaLongitud: $('#idUMLongitudAlmacenamiento').val(),
        	diametro: $('#idDiametroAlmacenamiento').val(),
        	idUnidadMedidaDiametro: $('#idUMDiametroAlmacenamiento').val(),
        	tuberiaEnterrada: $('#tuberiaEnterrada').val(),
        	idUbicacionTanque: $('#idUMUbicacionAlmacenamiento').val(),
        	idUnidadSupervisada: $('#IdUnidadSupervisada').val(),
        	// REQF-002 - BITMINDS - Inicio
        	fechaInstalacion: $('#idFechaInstalacionAlmacenamiento').val(),
        	nombreFabricante: $('#idNombreFabricanteAlmacenamiento').val(),
        	idTipoTanque: $('#idTipoTanqueAlmacenamiento').val(),
        	ejeMayor:	$('#idEjeMayorAlmacenamiento').val(),
        	idUnidadEjeMayor: $('#idUMEjeMayorAlmacenamiento').val(),
        	ejeMenor: $('#idEjeMenorAlmacenamiento').val(),
        	idUnidadEjeMenor: $('#idUMEjeMenorAlmacenamiento').val(),
        	profundidad: profundidad,
        	idUnidadProfundidad: idUnidadProfundidad,
        	lado: $('#idLadoAlmacenamiento').val(),
        	idUnidadLado: $('#idUMLadoAlmacenamiento').val(),
        	alto: $('#idAltoAlmacenamiento').val(),
        	idUnidadAlto: $('#idUMAltoAlmacenamiento').val(),
        	ancho: $('#idAnchoAlmacenamiento').val(),
        	idUnidadAncho: $('#idUMAnchoAlmacenamiento').val(),
        	idMaterial: $('#idMaterialAlmacenamiento').val(),
        	espesor: $('#idEspesorAlmacenamiento').val(), 
        	idUnidadEspesor: $('#idUMEspesorAlmacenamiento').val(),
        	idPared: $('#idParedAlmacenamiento').val(),
        	proteccionPintura: $('#idProteccionPinturaAlmacenamiento').is(":checked") ? '1' : '0',
        	proteccionCatodica: $('#idProteccionCatodicaAlmacenamiento').is(":checked") ? '1' : '0',
        	proteccionRevestimiento: $('#idRevestimientoAlmacenamiento').is(":checked") ? '1' : '0'
        	//fechaProxPruebHermeticidad: $('#idProximaPruebaHermeticidadAlmacenamiento').val()
        	// REQF-002 - BITMINDS - Fin  
	};
    $.ajax({
        url:baseURL + "pages/almacenamiento/guardarAlmacenamiento",
        type:'post',
        async:false,
        dataType:'json',
        data: data,
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");
            	$("#dialogMantenimientoAlmacenamiento").dialog("close");
            	mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
            	
//            	if(accion=='insertar'){
//            		$('#idNumeroTanqueAlmacenamiento').val(data.Almacenamiento.idAlmacenamiento);
//            	}
                
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}

function guardarAlmacenamientoTemp(accion) {
	
	var tipoTanque = $('#idTipoTanqueAlmacenamiento').val();
	var idItem= $('#idItem').val();
	var profundidad;
	var idUnidadProfundidad;
	var flag2 = true;
	
	if (String(nroTanque2) === $("#idNumeroTanqueAlmacenamiento").val().trim()){
		flag2 = false;	
	}
	
	switch (tipoTanque) {
		case idTipoTanque.eliptico:
			profundidad = $('#idEliProfundidadAlmacenamiento').val();
			idUnidadProfundidad = $('#idUMEliProfundidadAlmacenamiento').val();
			break;
		case idTipoTanque.rectangular:
			profundidad = $('#idRectProfundidadAlmacenamiento').val();
			idUnidadProfundidad = $('#idUMRectProfundidadAlmacenamiento').val();
			break;
		case idTipoTanque.cuadrado:
			//profundidad = $('#idCuadProfundidadAlmacenamiento').val();
			idUnidadProfundidad = $('#idUMCuadProfundidadAlmacenamiento').val();
			break;
	}
	
	var data = {
        	accion: accion,
        	flag: flag2,
        	idItem:  idItem,
        	idAlmacenamiento: $('#idAlmacenamiento').val(),
        	numero: $('#idNumeroTanqueAlmacenamiento').val(),
        	numeroSerie: $('#idNumeroSerieAlmacenamiento').val(),
        	'idMesFabricacion.idMaestroColumna': $('#idMesFabricacion').val(),
        	anioFabricacion: $('#idAnioFabricacionAlmacenamiento').val(),
        	longitud: $('#idLongitudAlmacenamiento').val(),
        	idUnidadMedidaLongitud: $('#idUMLongitudAlmacenamiento').val(),
        	diametro: $('#idDiametroAlmacenamiento').val(),
        	idUnidadMedidaDiametro: $('#idUMDiametroAlmacenamiento').val(),
        	tuberiaEnterrada: $('#tuberiaEnterrada').val(),
        	idUbicacionTanque: $('#idUMUbicacionAlmacenamiento').val(),
        	idUnidadSupervisada: $('#IdUnidadSupervisada').val(),
        	// REQF-002 - BITMINDS - Inicio
        	fechaInstalacion: $('#idFechaInstalacionAlmacenamiento').val(),
        	nombreFabricante: $('#idNombreFabricanteAlmacenamiento').val(),
        	idTipoTanque: $('#idTipoTanqueAlmacenamiento').val(),
        	ejeMayor:	$('#idEjeMayorAlmacenamiento').val(),
        	idUnidadEjeMayor: $('#idUMEjeMayorAlmacenamiento').val(),
        	ejeMenor: $('#idEjeMenorAlmacenamiento').val(),
        	idUnidadEjeMenor: $('#idUMEjeMenorAlmacenamiento').val(),
        	profundidad: profundidad,
        	idUnidadProfundidad: idUnidadProfundidad,
        	lado: $('#idLadoAlmacenamiento').val(),
        	idUnidadLado: $('#idUMLadoAlmacenamiento').val(),
        	alto: $('#idAltoAlmacenamiento').val(),
        	idUnidadAlto: $('#idUMAltoAlmacenamiento').val(),
        	ancho: $('#idAnchoAlmacenamiento').val(),
        	idUnidadAncho: $('#idUMAnchoAlmacenamiento').val(),
        	idMaterial: $('#idMaterialAlmacenamiento').val(),
        	espesor: $('#idEspesorAlmacenamiento').val(), 
        	idUnidadEspesor: $('#idUMEspesorAlmacenamiento').val(),
        	idPared: $('#idParedAlmacenamiento').val(),
        	proteccionPintura: $('#idProteccionPinturaAlmacenamiento').is(":checked") ? '1' : '0',
        	proteccionCatodica: $('#idProteccionCatodicaAlmacenamiento').is(":checked") ? '1' : '0',
        	proteccionRevestimiento: $('#idRevestimientoAlmacenamiento').is(":checked") ? '1' : '0'
        	//fechaProxPruebHermeticidad: $('#idProximaPruebaHermeticidadAlmacenamiento').val()
        	// REQF-002 - BITMINDS - Fin  
	};
	console.log(data);
    $.ajax({
        url:baseURL + "pages/almacenamiento/guardarAlmacenamientoTemp",
        type:'post',
        async:false,
        dataType:'json',
        data: data,
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");
            	$("#dialogMantenimientoAlmacenamiento").dialog("close");
            	mantenimientoAlmacenamiento.procesarGridAlmacenamientoTemp('AlmacenamientoTemp');
            	mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
            	
//            	if(accion=='insertar'){
//            		$('#idNumeroTanqueAlmacenamiento').val(data.Almacenamiento.idAlmacenamiento);
//            	}
                
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}
