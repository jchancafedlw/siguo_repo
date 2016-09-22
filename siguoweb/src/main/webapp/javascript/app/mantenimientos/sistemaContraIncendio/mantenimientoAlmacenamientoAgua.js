/**
* Resumen                        
* Objeto                 : mantenimientoAlmacenAgua.js
* Descripción            : JavaScript que maneja inserción y modificación de Almacenamiento de Agua.
* Fecha de Creación      : 15/08/2016.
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
	$('#btnGuardarAlmacenAgua').click(validarGuardar);
	confirmer.start();
	$('#idCapacidadAlmacenamiento').numeric(constant.valida.alphanum.decimal);
	twoDigits();
});

function validarGuardar(){
	var validar = $('#formMantenimientoAlmacenAgua').validateAllForm("divMensajeValidaFormMantAlmacenAgua");
	var capacidad= $('#idCapacidadAlmacenamiento').val();
	if(capacidad>0){
		var accion = '';
		if($('#accionMantenimientoAlmacenAgua').val() == 'modificar'){
			accion = 'editar';
			pregunta=constant.preguntaConfirmacion.edit;
		}else if($('#accionMantenimientoAlmacenAgua').val() == 'insertar'){
			accion = 'guardar';
			pregunta=constant.preguntaConfirmacion.save;
		}
		
		if(validar){
			confirmer.open(pregunta,"guardarAlmacenAgua()");
		}
	}else{
		mensajeGrowl("error","Error","La capacidad debe ser mayor a Cero (0)");
	}
	
}


function guardarAlmacenAgua(){
	$.ajax({
		url: baseURL + "pages/almacenamientoAgua/guardarAlmacenamientoAgua",
		type: 'POST',
		async:false,
		data:{
			accion:$('#accionMantenimientoAlmacenAgua').val(),
			idAlmacenamientoAgua:$('#idAlmacenamientoAgua').val(),
			capacidadAlmacenamiento:$('#idCapacidadAlmacenamiento').val(),
			'idTipoMaterial.idMaestroColumna':$('#idTipoMaterial').val(),
			'idUnidadSupervisada.idUnidadSupervisada': $('#idUnidadSupervisada').val()
		       
		},
		beforeSend:muestraLoading,
		success:function(data){
			ocultaLoading();
			if(data.resultado=="SUCCESS"){
				mensajeGrowl("success", data.mensaje,"");
				 $('#dialogMantenimientoAlmacenAgua').dialog("close");
				 mantenimientoAlmacenamientoAgua.procesamientoGridAlmacenamientoAgua('AlmacenamientoAgua');
			}else{
				mensajeGrowl("error", data.mensaje,"");
			}

		},
		error:errorAjax		
	});
}