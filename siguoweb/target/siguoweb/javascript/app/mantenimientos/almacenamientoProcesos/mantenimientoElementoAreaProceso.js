/**
* Resumen                        
* Objeto                 : mantenimientoElementoAreaProceso.js
* Descripción            : JavaScript que maneja inserción y modificación de Elementos.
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
	confirmer.start();
	
	$('#btnGuardarElementoAreaproceso').click(function() {validaGuardarElemento(constant.accion.insertar);});
	$('#btnEditarElementoAreaproceso').click(function() {validaGuardarElemento(constant.accion.modificar);});
	
	$('#idMarca').alphanum(constant.valida.alphanum.alfanumerico);
	$('#idModelo').alphanum(constant.valida.alphanum.alfanumerico);
	$('#idSerie').alphanum(constant.valida.alphanum.alfanumerico);
	
});

function validaGuardarElemento(accion){
	$('#idMarca').val($.trim($('#idMarca').val()));
	$('#idModelo').val($.trim($('#idModelo').val()));
	$('#idSerie').val($.trim($('#idSerie').val()));
	var validar = $('#formMantElementos').validateAllForm("#divMensajeValidaFormMantElementos");
	var pregunta;
    if(accion==constant.accion.modificar){
    	pregunta=constant.preguntaConfirmacion.edit;
    }else if(accion==constant.accion.insertar){
    	pregunta=constant.preguntaConfirmacion.save;
    }
    if(validar){
    	confirmer.open(pregunta,"guardarElemento('"+accion+"')");
    }
}

function guardarElemento(accion) {
	var testEmision;
	var tipo;
	if(($('#tipoElemento').val())==constant.nombreGridAlmacenamientoProcesos.bomba){
		tipo=constant.codigoElemento.bomba;
	}else if(($('#tipoElemento').val())==constant.nombreGridAlmacenamientoProcesos.compresor){
		tipo=constant.codigoElemento.compresor;
	}
	
    $.ajax({
        url:baseURL + "pages/areaProceso/guardarElemento",
        type:'post',
        async:false,
        data:{
        	accion: accion,
        	tipoElemento: tipo,
        	'idAreaProceso.idAreaProceso': $('#idAreaProceso').val(),
        	idElementoAreaProceso: $('#idElemento').val(),
        	marca: $('#idMarca').val(),
        	modelo: $('#idModelo').val(),
        	serie: $('#idSerie').val(),        	
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");
                $("#dialogMantenimientoElementoAreaProceso").dialog("close");
                mantenimientoElemento.procesarGridElementosAreaProceso($('#tipoElemento').val(),tipo,constant.accion.modificar);
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}

