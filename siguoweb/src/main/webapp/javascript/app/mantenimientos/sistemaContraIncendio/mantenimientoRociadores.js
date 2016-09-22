$(function() {
	boton.closeDialog();
	$('#btnGuardarRociador').click(validarGuardarRociador);
	validarIngresoDato();
	validarCambiosRadio();
	twoDigits();	
});
	
function inicioMantRociador(){
	$(document).ready(function() {	
		 if(!($('#idUbicacion2').is(":visible"))){
			 invalidaUbicacion2();		
		 } else {
			 validaUbicacion2();
		 }
		if(!($('#idUbicacion1').is(":visible"))){			
			 invalidaUbicacion1();		
		 } else {
			 validaUbicacion1();
		 }
	 });
}
function validarIngresoDato(){
	$('#idMarca1').alphanum(constant.valida.alphanum.alfanumerico);
	$('#idMarca2').alphanum(constant.valida.alphanum.alfanumerico);
	$('#idCantidad1').alphanum(constant.valida.alphanum.numeros);
	$('#idCantidad2').alphanum(constant.valida.alphanum.numeros);
	$('#idTemperatura1').numeric(constant.valida.alphanum.decimal);
	$('#idTemperatura2').numeric(constant.valida.alphanum.decimal);
	$('#idFactork1').numeric(constant.valida.alphanum.decimal);
	$('#idFactork2').numeric(constant.valida.alphanum.decimal);
}


function validarCambiosRadio(){
	$('input:radio[name="radios1"]').change(function(){
		 var radio1 = $('input:radio[name="radios1"]:checked').val();
		 if(radio1=="No"){
			 $("#idtabla1 input , #idtabla1 select").attr('disabled',true);
			 $('#idMarca1').val("");
			 $('#idCantidad1').val("");
			 $('#idTemperatura1').val("");
			 $('#idFactork1').val("");
			 $('#idColorBulbo1').val("");
			 invalidaUbicacion1();			 
		 }else if(radio1=="Si"){
			 $("#idtabla1 input , #idtabla1 select").prop('disabled',false);
			 validaUbicacion1();
		 }
		 if(!($('#idUbicacion2').is(":visible"))){
			 invalidaUbicacion2();		
		 }
	 });
	
	 $('input:radio[name="radios2"]').change(function(){
		 var radio2 = $('input:radio[name="radios2"]:checked').val();
		 if(radio2=="No"){
			 $("#idtabla2 input , #idtabla2 select").attr('disabled',true);
			 $('#idMarca2').val("");
			 $('#idCantidad2').val("");
			 $('#idTemperatura2').val("");
			 $('#idFactork2').val("");
			 $('#idColorBulbo2').val("");
			 invalidaUbicacion2();
		 }else if(radio2=="Si"){
			 $("#idtabla2 input , #idtabla2 select").prop('disabled',false);
			 validaUbicacion2();
		 }
		 if(!($('#idUbicacion1').is(":visible"))){
			 invalidaUbicacion1();		
		 }
	 });
} 

function invalidaUbicacion2(){
	 $('#idCantidad2').removeAttr("validate");
	 $('#idMarca2').removeAttr("validate");
	 $('#idColorBulbo2').removeAttr("validate");
	 $('#idTemperatura2').removeAttr("validate");
	 $('#idFactork2').removeAttr("validate");
}

function validaUbicacion2(){
	 $('#idCantidad2').attr('validate',"[O]");
	 $('#idMarca2').attr('validate',"[O]");
	 $('#idColorBulbo2').attr('validate',"[O]");
	 $('#idTemperatura2').attr('validate',"[O]");
	 $('#idFactork2').attr('validate',"[O]");
}


function invalidaUbicacion1(){
	 $('#idCantidad1').removeAttr("validate");
	 $('#idMarca1').removeAttr("validate");
	 $('#idColorBulbo1').removeAttr("validate");
	 $('#idTemperatura1').removeAttr("validate");
	 $('#idFactork1').removeAttr("validate");
}

function validaUbicacion1(){
	 $('#idCantidad1').attr('validate',"[O]");
	 $('#idMarca1').attr('validate',"[O]");
	 $('#idColorBulbo1').attr('validate',"[O]");
	 $('#idTemperatura1').attr('validate',"[O]");
	 $('#idFactork1').attr('validate',"[O]");
}

function validaFormulario(radiobool1, radiobool2){
	if(radiobool1 && radiobool2){
		return true;
	}
}
 
function validarGuardarRociador(){
   var validar = $('#formMantenimientoRociador').validateAllForm("divMensajeValidaFormMantRociador");
   
	var accion = '';
	if($('#accionMantenimientoRociador').val() == 'modificar'){
		accion = 'editar';
	}else if($('#accionMantenimientoRociador').val() == 'insertar'){
		accion = 'guardar';
	}
	if(validar){
		if(accion=='editar'){
			confirmer.open(constant.preguntaConfirmacion.edit,"actualizarRociador()");
		}else {
		confirmer.open(constant.preguntaConfirmacion.save,"guardarRociador()");
		}
	}
}

function guardarRociador(){
	var path = "pages/rociadores/"; 
	
	var parametros = "_=p";
		parametros += "&accion=insertar";
		parametros += "&idUnidadSupervisada="+$('#idUnidadSupervisada').val();
		
		var radio1 = $('input:radio[name="radios1"]:checked').val();
		var radio2 = $('input:radio[name="radios2"]:checked').val();
		
		if( radio1=="Si"  && radio2=="Si") {
			parametros += "&ubicacion=ambos";
			parametros += "&rociadorlist[0].idRociador="+$('#idRoceador1').val();
			parametros += "&rociadorlist[0].idUnidadSupervisada.idUnidadSupervisada="+$('#idUnidadSupervisada').val();
			parametros += "&rociadorlist[0].cantidad="+$('#idCantidad1').val();
			parametros += "&rociadorlist[0].idColorBulbo.idMaestroColumna="+$('#idColorBulbo1').val();
			parametros += "&rociadorlist[0].marca="+$('#idMarca1').val().trim().toUpperCase();
			parametros += "&rociadorlist[0].temperatura="+$('#idTemperatura1').val();
			parametros += "&rociadorlist[0].factorK="+$('#idFactork1').val();
			parametros += "&rociadorlist[0].idTipoUbicacionRociador.codigo="+$('#radio1si').attr('codigo');
			parametros += "&rociadorlist[0].estadoUbicacion=1";
			parametros += "&rociadorlist[1].idRociador="+$('#idRoceador2').val();
			parametros += "&rociadorlist[1].idUnidadSupervisada.idUnidadSupervisada="+$('#idUnidadSupervisada').val();
			parametros += "&rociadorlist[1].cantidad="+$('#idCantidad2').val();
			parametros += "&rociadorlist[1].idColorBulbo.idMaestroColumna="+$('#idColorBulbo2').val();
			parametros += "&rociadorlist[1].marca="+$('#idMarca2').val();
			parametros += "&rociadorlist[1].temperatura="+$('#idTemperatura2').val();
			parametros += "&rociadorlist[1].factorK="+$('#idFactork2').val();
			parametros += "&rociadorlist[1].idTipoUbicacionRociador.codigo="+$('#radio2si').attr('codigo');
			parametros += "&rociadorlist[1].estadoUbicacion=1";		
		}else if (radio1=="Si") {
			parametros += "&ubicacion=cuarto";
			parametros += "&rociadorlist[0].idRociador="+$('#idRoceador1').val();
			parametros += "&rociadorlist[0].idUnidadSupervisada.idUnidadSupervisada="+$('#idUnidadSupervisada').val();
			parametros += "&rociadorlist[0].cantidad="+$('#idCantidad1').val();
			parametros += "&rociadorlist[0].idColorBulbo.idMaestroColumna="+$('#idColorBulbo1').val();
			parametros += "&rociadorlist[0].marca="+$('#idMarca1').val().trim().toUpperCase();
			parametros += "&rociadorlist[0].temperatura="+$('#idTemperatura1').val();
			parametros += "&rociadorlist[0].factorK="+$('#idFactork1').val();
			parametros += "&rociadorlist[0].idTipoUbicacionRociador.codigo="+$('#radio1si').attr('codigo');
			parametros += "&rociadorlist[0].estadoUbicacion=1";			
		}else if(radio2=="Si"){
			parametros += "&ubicacion=plataforma";
			parametros += "&rociadorlist[0].idRociador="+$('#idRoceador2').val();
			parametros += "&rociadorlist[0].idUnidadSupervisada.idUnidadSupervisada="+$('#idUnidadSupervisada').val();
			parametros += "&rociadorlist[0].cantidad="+$('#idCantidad2').val();
			parametros += "&rociadorlist[0].idColorBulbo.idMaestroColumna="+$('#idColorBulbo2').val();
			parametros += "&rociadorlist[0].marca="+$('#idMarca2').val().trim().toUpperCase();
			parametros += "&rociadorlist[0].temperatura="+$('#idTemperatura2').val();
			parametros += "&rociadorlist[0].factorK="+$('#idFactork2').val();
			parametros += "&rociadorlist[0].idTipoUbicacionRociador.codigo="+$('#radio2si').attr('codigo');
			parametros += "&rociadorlist[0].estadoUbicacion=1";
		}else if(radio1=="No") {
			parametros += "&ubicacion=cuarto";
			parametros += "&rociadorlist[0].idRociador="+$('#idRoceador1').val();
			parametros += "&rociadorlist[0].idUnidadSupervisada.idUnidadSupervisada="+$('#idUnidadSupervisada').val();
			parametros += "&rociadorlist[0].idTipoUbicacionRociador.codigo="+$('#radio1no').attr('codigo');
			parametros += "&rociadorlist[0].estadoUbicacion=0";
		}
		else if(radio2=="No") {
			parametros += "&ubicacion=plataforma";
			parametros += "&rociadorlist[0].idRociador="+$('#idRoceador2').val();
			parametros += "&rociadorlist[0].idUnidadSupervisada.idUnidadSupervisada="+$('#idUnidadSupervisada').val();
			parametros += "&rociadorlist[0].idTipoUbicacionRociador.codigo="+$('#radio2no').attr('codigo');
			parametros += "&rociadorlist[0].estadoUbicacion=0";
		}
		
		$.ajax({
			url : baseURL + path + "guardarRociador",
			type : 'POST',
			async:false,
			data : parametros,
			beforeSend:muestraLoading,
			success:function(data){
		            ocultaLoading();
		            if(data.resultado=="SUCCESS"){
		                mensajeGrowl("success", data.mensaje, "");
		                mantenimientoRociadores.procesamientoRociadores();
		                $('#dialogMantenimientoRociadores').dialog('close');
		            } else {
		                mensajeGrowl("error", data.mensaje, "");
		            }
		      },
		      error:errorAjax
		});
		
}

function actualizarRociador(){
	var path = "pages/rociadores/"; 
	var cuarto = 'CUARTO DE BOMBAS CONTRA INCENDIO';
	var parametros = "_=p";
	parametros += "&accion=modificar";
	parametros += "&idUnidadSupervisada="+$('#idUnidadSupervisada').val();
	parametros += "&idUnidadSupervisada="+"";
	
	if($('#idUbicacion2:visible').length == 0){
		parametros += "&ubicacion=cuarto";
		parametros += "&rociadorlist[0].idUnidadSupervisada.idUnidadSupervisada="+$('#idUnidadSupervisada').val();
		parametros += "&rociadorlist[0].idRociador="+$('#idRoceador1').val();
		parametros += "&rociadorlist[0].cantidad="+$('#idCantidad1').val();
		parametros += "&rociadorlist[0].idColorBulbo.idMaestroColumna="+$('#idColorBulbo1').val();
		parametros += "&rociadorlist[0].marca="+$('#idMarca1').val().trim().toUpperCase();
		parametros += "&rociadorlist[0].temperatura="+$('#idTemperatura1').val();
		parametros += "&rociadorlist[0].factorK="+$('#idFactork1').val();
		if($('input:radio[name="radios1"]:checked').val()=='Si'){
			parametros += "&rociadorlist[0].estadoUbicacion=1";
			parametros += "&rociadorlist[0].idTipoUbicacionRociador.codigo="+$('#radio1si').attr('codigo');
		} else {
			parametros += "&rociadorlist[0].estadoUbicacion=0";
			parametros += "&rociadorlist[0].idTipoUbicacionRociador.codigo="+$('#radio1no').attr('codigo');
		}
	}else if($('#idUbicacion1:visible').length == 0){
		parametros += "&ubicacion=plataforma";
		parametros += "&rociadorlist[0].idUnidadSupervisada.idUnidadSupervisada="+$('#idUnidadSupervisada').val();
		parametros += "&rociadorlist[0].idRociador="+$('#idRoceador2').val();
		parametros += "&rociadorlist[0].cantidad="+$('#idCantidad2').val();
		parametros += "&rociadorlist[0].idColorBulbo.idMaestroColumna="+$('#idColorBulbo2').val();
		parametros += "&rociadorlist[0].marca="+$('#idMarca2').val().trim().toUpperCase();
		parametros += "&rociadorlist[0].temperatura="+$('#idTemperatura2').val();
		parametros += "&rociadorlist[0].factorK="+$('#idFactork2').val();
		if($('input:radio[name="radios2"]:checked').val()=='Si'){
			parametros += "&rociadorlist[0].estadoUbicacion=1";
			parametros += "&rociadorlist[0].idTipoUbicacionRociador.codigo="+$('#radio2si').attr('codigo');
		} else {
			parametros += "&rociadorlist[0].estadoUbicacion=0";
			parametros += "&rociadorlist[0].idTipoUbicacionRociador.codigo="+$('#radio2no').attr('codigo');
		}
    }
		
	$.ajax({
		url : baseURL + path + "guardarRociador",
		type : 'POST',
		async: false,
		data : parametros,
		beforeSend:muestraLoading,
		success:function(data){
	            ocultaLoading();
	            if(data.resultado=="SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                mantenimientoRociadores.procesamientoRociadores();
	                $('#dialogMantenimientoRociadores').dialog('close');
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
	      },
	      error:errorAjax
	});
}

