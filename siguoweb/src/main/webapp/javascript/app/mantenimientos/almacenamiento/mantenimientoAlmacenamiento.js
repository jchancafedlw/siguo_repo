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
		
	confirmer.start();
	
	$('#idNumeroSerieAlmacenamiento').alphanum(constant.valida.alphanum.alfanumerico);
	$('#idAnioFabricacionAlmacenamiento').alphanum(constant.valida.alphanum.numeros);

	$('#idLongitudAlmacenamiento').numeric(constant.valida.alphanum.decimalTanques);
	$('#idDiametroAlmacenamiento').numeric(constant.valida.alphanum.decimalTanques);
	twoDigits();
});

function validaGuardarAlmacenamiento(accion){
	var validar = $('#formMantAlmacenamiento').validateAllForm("#divMensajeValidaFormMantAlmacenamiento");
	
	var validarFechaFabricacion = $('#divMensajeValidaFormMantAlmacenamiento');
	validarFechaFabricacion.hide();
	validarFechaFabricacion.html("");
	var fechaFabricacion=$('#idAnioFabricacionAlmacenamiento').val();
	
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
    $.ajax({
        url:baseURL + "pages/almacenamiento/guardarAlmacenamiento",
        type:'post',
        async:false,
        dataType:'json',
        data:{
        	accion: accion,
        	
        	idAlmacenamiento: $('#idAlmacenamiento').val(),
        	numeroSerie: $('#idNumeroSerieAlmacenamiento').val(),
        	'idMesFabricacion.idMaestroColumna': $('#idMesFabricacion').val(),
        	anioFabricacion: $('#idAnioFabricacionAlmacenamiento').val(),
        	longitud: $('#idLongitudAlmacenamiento').val(),
        	idUnidadMedidaLongitud: $('#idUMLongitudAlmacenamiento').val(),
        	diametro: $('#idDiametroAlmacenamiento').val(),
        	idUnidadMedidaDiametro: $('#idUMDiametroAlmacenamiento').val(),
        	idUbicacionTanque: $('#idUMUbicacionAlmacenamiento').val(),
        	idUnidadSupervisada: $('#IdUnidadSupervisada').val()
        	
        	
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");
            	$("#dialogMantenimientoAlmacenamiento").dialog("close");
            	mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
            	
            	if(accion=='insertar'){
            		$('#idNumeroTanqueAlmacenamiento').val(data.Almacenamiento.idAlmacenamiento);
            	}
                
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}

