//var baseURL="/siguoweb/";

$(function(){
		
	$('#btnCrearUnidadMedida').puibutton({  
        icon: 'ui-icon-disk'
    });
	
	$('#btnCrearUnidadMedida').click(function() {
		var mensaje = validarUnidadMedida();
		if (mensaje == ""){
    		mostrarDialogConfirmacion("¿Esta seguro de guardar la unidad de medida?");
		}else{
			mensajeGrowl("error", mensaje, "");
		}
	});
	
	dialogConfirmacion();
});

function limpiar(){
	$("#codigo").val("");
	$("#nombreCorto").val("");
	$("#nombreLargo").val("");
}

function dialogConfirmacion(){
	$('#dialogConfirmacion').dialog({
		resizable: false,
        draggable: false,
        autoOpen: false,
        height: "auto",
        minHeight:20,
        maxWidth: 500, 
        dialogClass: 'dialog' ,
        modal: true
    });
	$('#btnConfirmacionSi').click(function(){
		$("#dialogConfirmacion").dialog("close");
		$data = $("#formUnidadMedida").serialize();
		$.post(baseURL  + "pages/mantenimiento/unidadMedida/create", $data , function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("info", "Registro ingresado correctamente", "");
				limpiar();
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		}); 
	});
	$('#btnConfirmacionNo').click(function(){
		$("#dialogConfirmacion").dialog("close");
	});
}

function validarUnidadMedida(){
	var codigo = $("#codigo").val(); 
	var nombreCorto = $("#nombreCorto").val();
	var nombreLargo = $("#nombreLargo").val();
	if (codigo == ""){
		return "Debe ingresar un codigo";
	}	
	if (nombreCorto == ""){
		return "Debe ingresar un nombre corto";
	}
	if (nombreLargo == ""){
		return "Debe ingresar un nombre largo";
	}	
	return "";
}

function mostrarDialogConfirmacion(mensajeDialog){
	$("#mensaje").html(mensajeDialog);
	$("#dialogConfirmacion").dialog("open");
}