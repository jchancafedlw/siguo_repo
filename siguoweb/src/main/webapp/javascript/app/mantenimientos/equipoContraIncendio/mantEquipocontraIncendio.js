/**
* Resumen		
* Objeto			: mantEquipocontraIncendio.js
* Descripción		: Clase Javascript mantEquipocontraIncendio.js
* Fecha de Creación	: 30/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS24
* Autor				: vubaldo
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 

$(function(){
	boton.closeDialog(); 
	$('#btnEquipoContraIncendio').click(validarGuardar);
	confirmer.start();
	$("#txtGabinetesManguerasClaseI").alphanum(constant.valida.alphanum.numeros);
	$("#txtGabinetesManguerasClaseIi").alphanum(constant.valida.alphanum.numeros);
	$("#txtGabinetesManguerasClaseIii").alphanum(constant.valida.alphanum.numeros);
	$("#txtConexionBomberos").alphanum(constant.valida.alphanum.numeros);
	$("#txtMonitoresAgua").alphanum(constant.valida.alphanum.numeros);
	$("#txtHidrantedePlanta").alphanum(constant.valida.alphanum.numeros);
});

function validarGuardar(){
	var msjAccion="";		
	var accion = '';
	var validar=$("#formMantEquipoContraIncendio").validateAllForm("#divMensajeValidaFormMantEquipoContraIncendio");
	if ($('#idEquipoContraIncendio').val() != '') {
		accion = 'modificar';
		msjAccion=constant.preguntaConfirmacion.edit;
	}else if( $('#idEquipoContraIncendio').val() == ''){
		accion = 'insertar';
		msjAccion=constant.preguntaConfirmacion.save;
	}
	if (validar) {
		if(accion=="insertar"){
			confirmer.open(msjAccion,"guardarEquipoContraIncendio('"+accion+"')");
		}else if(accion=="modificar"){
			confirmer.open(msjAccion,"guardarEquipoContraIncendio('"+accion+"')");
		}
	}
}

function setCero(variable){
	if(variable==''){
		variable=0;
	}
	return variable;
}

function guardarEquipoContraIncendio(accion){
	var gabineteManguerasClaseI=$('#txtGabinetesManguerasClaseI').val().trim();
	var gabineteManguerasClaseIi=$('#txtGabinetesManguerasClaseIi').val().trim();
	var gabineteManguerasClaseIii=$('#txtGabinetesManguerasClaseIii').val().trim();
	var conexionBomberos=$('#txtConexionBomberos').val().trim();
	var monitoresAgua=$('#txtMonitoresAgua').val().trim();
	var hidrantesPlanta=$('#txtHidrantedePlanta').val().trim();
	gabineteManguerasClaseI=setCero(gabineteManguerasClaseI);
	gabineteManguerasClaseIi=setCero(gabineteManguerasClaseIi);
	gabineteManguerasClaseIii=setCero(gabineteManguerasClaseIii);
	conexionBomberos=setCero(conexionBomberos);
	conexionBomberos=setCero(conexionBomberos);
	monitoresAgua=setCero(monitoresAgua);
	hidrantesPlanta=setCero(hidrantesPlanta);
	
	$.ajax({
        url:baseURL + "pages/equipoContraIncendio/guardarEquipoContraIncendio", 
		type:'POST',
		async:false,
		data:{
			accion:accion,
			gabineteManguerasClaseI:gabineteManguerasClaseI,
        	gabineteManguerasClaseIi:gabineteManguerasClaseIi,
        	gabineteManguerasClaseIii:gabineteManguerasClaseIii,
        	conexionBomberos:conexionBomberos,
        	monitoresAgua:monitoresAgua,
        	hidrantesPlanta:hidrantesPlanta,
        	idEquipoContraIncendio:$('#idEquipoContraIncendio').val(),
        	'idUnidadSupervisada.idUnidadSupervisada':$('#idUnidadSupervisada').val()

			},
		beforeSend:muestraLoading,
		success:function(data){
			ocultaLoading();
			if (data.resultado=="SUCCESS") {
				mensajeGrowl("success", data.mensaje,"");
				$('#idEquipoContraIncendio').val(data.equipo.idEquipoContraIncendio);
			 	$('#txtGabinetesManguerasClaseI').val(data.equipo.gabineteManguerasClaseI);
            	$('#txtGabinetesManguerasClaseIi').val(data.equipo.gabineteManguerasClaseIi);
            	$('#txtGabinetesManguerasClaseIii').val(data.equipo.gabineteManguerasClaseIii);  
            	$('#txtConexionBomberos').val(data.equipo.conexionBomberos);
            	$('#txtMonitoresAgua').val(data.equipo.monitoresAgua);
            	$('#txtHidrantedePlanta').val(data.equipo.hidrantesPlanta);            	
			}else{
				mensajeGrowl("error", data.mensaje,"");
			}
		},
		error:errorAjax		
	});
}



