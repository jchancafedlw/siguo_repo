/**
* Resumen                        
* Objeto                 : mantenimientoTanques.js
* Descripción            : JavaScript que maneja inserción y modificación de tanques.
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
	$('#btnGuardarTanque').click(function() {validaGuardar(constant.accion.insertar);});
	$('#btnEditarTanque').click(function() {validaGuardar(constant.accion.modificar);});
	
	$('#btnNuevoCertificadoConformidad').click(function() {mantenimientoCertificadosTanque.abrirMantenimientoCertificadosTanque(constant.accion.insertar,"",'grid'+constant.nombreGridAlmacenamientoProcesos.conformidad,constant.tipoCertificado.conformidad);});
	$('#btnNuevoCertificadoInspeccionAPI510').click(function() {mantenimientoCertificadosTanque.abrirMantenimientoCertificadosTanque(constant.accion.insertar,"",'grid'+constant.nombreGridAlmacenamientoProcesos.inspeccion,constant.tipoCertificado.inspeccion);});
	
	confirmer.start();
	
	$('#idNumeroSerie').alphanum(constant.valida.alphanum.alfanumerico);
	$('#idMaterialTapas').alphanum(constant.valida.alphanum.alfanumerico);
	$('#idMaterialCuerpo').alphanum(constant.valida.alphanum.alfanumerico);
	
	$('#idCapacidadNominal').alphanum(constant.valida.alphanum.numeros);
	$('#idAnioFabricacion').alphanum(constant.valida.alphanum.numeros);
	$('#idPresionDisenio').alphanum(constant.valida.alphanum.numeros);
	$('#idPresionPrueba').alphanum(constant.valida.alphanum.numeros);
	$('#idPruebaRadiografica').alphanum(constant.valida.alphanum.numeros);
	//$('#idPruebaRadiografica').numeric(constant.valida.alphanum.porcentajes);
	
	
	$('#idDiamentroInterior').numeric(constant.valida.alphanum.decimalTanques);
	$('#idDiametroExterior').numeric(constant.valida.alphanum.decimalTanques);
	$('#idLongitudCilindro').numeric(constant.valida.alphanum.decimalTanques);
	$('#idLongitudTotal').numeric(constant.valida.alphanum.decimalTanques);
	$('#idEspesorTapas').numeric(constant.valida.alphanum.decimalTanques);
	$('#idEspesorCuerpo').numeric(constant.valida.alphanum.decimalTanques);
	twoDigits();
});

function validaGuardar(accion){
	var validar = $('#formMantTanques').validateAllForm("#divMensajeValidaFormMantTanques");
	var validarFecha = $('#divMensajeValidaFormMantTanques');
	validarFecha.hide();
	validarFecha.html("");
	var anio=$('#idAnioFabricacion').val();
	var pregunta;
    if(accion==constant.accion.modificar){
    	pregunta=constant.preguntaConfirmacion.edit;
    }else if(accion==constant.accion.insertar){
    	pregunta=constant.preguntaConfirmacion.save;
    }
    if(validar){
    	if(validaAnio(anio)){
    		validarFecha.hide();
    		validarFecha.html("");
    		confirmer.open(pregunta,"guardarTanque('"+accion+"')");
    	}else{
    		validarFecha.show();
    		validarFecha.focus();
    		validarFecha.html("* Ingrese un año de fabricación válido.");
    	}
    }
	
}


function validaAnio(year) {
	if(year!="" || year.length!=0){ 
	var text = /^[0-9]+$/;
	if (year != 0) {
    if ((!text.test(year))) {   
        return false;
    }
    var current_year=new Date().getFullYear();
    if((year < 1920) || (year > current_year))
        {
        return false;
        }
    return true;
}
	}else{
		return true;
	}
}


function guardarTanque(accion) {
    $.ajax({
        url:baseURL + "pages/tanque/guardarTanque",
        type:'post',
        async:false,
        data:{
        	accion: accion,
        	
        	idTanque: $('#idTanque').val(),
        	'idTipoTanque.idMaestroColumna': $('#idTipoTanque').val(),
        	serie: $('#idNumeroSerie').val(),
        	capacidadNominal: $('#idCapacidadNominal').val(),
        	'idTipoInstalacion.idMaestroColumna': $('#idTipoInstalacion').val(),
        	anioFabricacion: $('#idAnioFabricacion').val(),
        	presionDisenio: $('#idPresionDisenio').val(),
        	presionPrueba: $('#idPresionPrueba').val(),
        	pruebaRadiografica: $('#idPruebaRadiografica').val(),
        	diametroInterior: $('#idDiamentroInterior').val(),
        	diametroExterior: $('#idDiametroExterior').val(),
        	longitudCilindro: $('#idLongitudCilindro').val(),
        	longitudTotal: $('#idLongitudTotal').val(),
        	espesorTapas: $('#idEspesorTapas').val(),
        	espesorCuerpo: $('#idEspesorCuerpo').val(),
        	materialTapas: $('#idMaterialTapas').val(),
        	materialCuerpo: $('#idMaterialCuerpo').val(),
        	'idUnidadSupervisada.idUnidadSupervisada': $('#idUnidadSupervisada').val(),
        	
        	idUnidadMedidaCapNom: $('#idUMCapacidadNominal').val(),
        	idUnidadMedidaPreDis: $('#idUMPresionDisenio').val(),
        	idUnidadMedidaPrePru: $('#idUMPresionPrueba').val(),
        	idUnidadMedidaPruRad: $('#idUMPruebaRadiografica').val(),
        	idUnidadMedidaDiaInt: $('#idUMDiametroInterior').val(),
        	idUnidadMedidaDiaExt: $('#idUMDiametroExterior').val(),
        	idUnidadMedidaLonCil: $('#idUMLongitudCilindro').val(),
        	idUnidadMedidaLonTot: $('#idUMLongitudTotal').val(),
        	idUnidadMedidaEspTap: $('#idUMEspesorTapa').val(),
        	idUnidadMedidaEspCue: $('#idUMEspesorCuerpo').val(),
        	
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");
            	mantenimientoTanque.procesarGridTanques(constant.nombreGridAlmacenamientoProcesos.tanque);
            	if(accion==constant.accion.insertar){
            		$('#idTanque').val(data.Tanque.idTanque);
            		
            		$('#botonNuevaConformidad input').attr('style', 'display:inline-block');
            		$('#botonNuevaInspeccion input').attr('style', 'display:inline-block');
            		
	            	$('#botonGuardarTanque input').attr('style', 'display:none');
            	}
                
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}

