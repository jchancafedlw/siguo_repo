/**
* Resumen                        
* Objeto                 : mantenimientoBombas.js
* Descripción            : JavaScript que maneja inserción y modificación de bombas.
* Fecha de Creación      : 04/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Víctor Rojas.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/


$(function(){
	boton.closeDialog(); 
	$('#btnGuardarBomba').click(validarGuardar);
	confirmer.start();
	$('#idCaudalNominal').alphanum(constant.valida.alphanum.numeros);
	$('#idPresionNominal').alphanum(constant.valida.alphanum.numeros);
	$('#idVelocidadMotor').alphanum(constant.valida.alphanum.numeros);
	$('#idPotenciaMotor').numeric(constant.valida.alphanum.decimal);
	$("#marcaBomba").alphanum(constant.valida.alphanum.alfanumerico);
	$("#certificacionBomba").alphanum(constant.valida.alphanum.alfanumerico);
	$("#marcaMotor").alphanum(constant.valida.alphanum.alfanumerico);
	$("#certificacionMotor").alphanum(constant.valida.alphanum.alfanumerico);
    twoDigits();
});

function validarGuardar(){
	var validar = $('#formMantenimientoBomba').validateAllForm("divMensajeValidaFormMantBombas");
	
	var accion = '';
	if ($('#accionMantenimientoBomba').val() == 'modificar') {
		accion = 'editar';
		pregunta=constant.preguntaConfirmacion.edit;
	}else if( $('#accionMantenimientoBomba').val() == 'insertar'){
		accion = 'guardar';
		pregunta=constant.preguntaConfirmacion.save;
	}
	if (validar) {
		confirmer.open(pregunta,"guardarBomba()");
	}
}


function guardarBomba(){
	$.ajax({
		url: baseURL +  "pages/sistemaBombasIncendio/guardarBomba",
		type:'POST',
		async:false,
		data:{
			accion:$('#accionMantenimientoBomba').val(),
			idBombaIncendio:$('#idBombaIncendio').val(),
			'idTipoBomba.idMaestroColumna':$('#idTipoBomba').val(),
			caudalNominal:$('#idCaudalNominal').val(),
			'idTipoMotor.idMaestroColumna':$('#idTipoMotor').val(),
			presionNominal:$('#idPresionNominal').val(),
			potenciaMotor:$('#idPotenciaMotor').val(),
			'idUnidadMedidaPotencia.idUnidadMedida':$('#idUnidadMedidaPotencia').val(),
			velocidadMotor:$('#idVelocidadMotor').val(),
			'idUnidadSupervisada.idUnidadSupervisada': $('#idUnidadSupervisada').val(),
			marcaBomba : $("#marcaBomba").val(),
			certificacionBomba : $("#certificacionBomba").val(),
			marcaMotor : $("#marcaMotor").val(),
			certificacionMotor : $("#certificacionMotor").val()
        },
		beforeSend:muestraLoading,
		success:function(data){
			ocultaLoading();
			if (data.resultado=="SUCCESS") {
				mensajeGrowl("success", data.mensaje,"");
				$("#dialogMantenimientoBombas").dialog("close");
				mantenimientoBombas.procesarGridBombas('Bombas');
			}else{
				mensajeGrowl("error", data.mensaje,"");
			}
		},
		error:errorAjax		
	});
}



