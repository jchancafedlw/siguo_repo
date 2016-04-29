var ns_macroregion_crear = SIGUO.createNS("SIGUO.MACROREGION.CREAR");

ns_macroregion_crear.limpiar = function(){
	$("#siguoMacRegCreate_form input[type=text]").each(function( index ) {
		  $(this).val("");
	});
};


ns_macroregion_crear.dialogConfirmacion=function(){
	$('#siguoMacRegCreate_dialogConfirmacion').dialog({
		resizable: false,
        draggable: false,
        autoOpen: false,
        height: "auto",
        minHeight:20,
        maxWidth: 500, 
        dialogClass: 'dialog' ,
        modal: true
    });
	$('#siguoMacRegCreate_btnConfirmacionSi').click(function(){
		$("#siguoMacRegCreate_dialogConfirmacion").dialog("close");
		$data = $("#siguoMacRegCreate_form").serialize();
		$.post(baseURL  + "pages/mantenimiento/macroregion/create", $data , function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("info", "Registro ingresado correctamente", "");				
				ns_macroregion_crear.limpiar();
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		}); 
	});
	$('#siguoMacRegCreate_btnConfirmacionNo').click(function(){
		$("#siguoMacRegCreate_dialogConfirmacion").dialog("close");
	});
};

ns_macroregion_crear.validarMacroRegion= function(){
	var nombre = $("#siguoMacRegCreate_nombre").val(); 
	var descripcion = $("#siguoMacRegCreate_descripcion").val();	
	if (nombre == ""){
		return "Debe ingresar un nombre";
	}
	if (descripcion == ""){
		return "Debe ingresar una descripción";
	}	
	return "";
};

ns_macroregion_crear.mostrarDialogConfirmacion= function(mensajeDialog){
	$("#siguoMacRegCreate_mensaje").html(mensajeDialog);
	$("#siguoMacRegCreate_dialogConfirmacion").dialog("open");
};

$(function(){			
	$('#siguoMacRegCreate_btnCrearMacroRegion').click(function() {
		var mensaje = ns_macroregion_crear.validarMacroRegion();
		if (mensaje == ""){
			ns_macroregion_crear.mostrarDialogConfirmacion("¿Esta seguro de guardar la macroregion?");
		}else{
			mensajeGrowl("error", mensaje, "");
		}
	});	
	$('#siguoMacRegCreate_btnCrearMacroRegion_cerrar').click(function() {
		$("#siguoMacRegSearch_dialogCrearMacroregion").dialog("close");
		ns_macroregion_buscar.procesarGrid();
	});	
	ns_macroregion_crear.dialogConfirmacion();		
});






