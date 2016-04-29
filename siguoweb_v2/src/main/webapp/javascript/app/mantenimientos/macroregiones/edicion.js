var ns_macroregion_editar = SIGUO.createNS("SIGUO.MACROREGION.EDITAR");

ns_macroregion_editar.validarMacroRegion= function(){
	var nombre = $("#siguoMacRegEdit_nombre").val(); 
	var descripcion = $("#siguoMacRegEdit_descripcion").val();	
	if (nombre == ""){
		return "Debe ingresar un nombre";
	}
	if (descripcion == ""){
		return "Debe ingresar una descripción";
	}	
	return "";
};

ns_macroregion_editar.btnRegresar= function(){
	$("#siguoMacRegEdit_btnBusquedaMacroRegion").click(function(){
		//redir(baseURL  + "pages/mantenimiento/macroregion/list");
	});
};

ns_macroregion_editar.dialogConfirmacion= function(){
	$('#siguoMacRegEdit_dialogConfirmacion').dialog({
		resizable: false,
        draggable: false,
        autoOpen: false,
        height: "auto",
        minHeight:20,
        maxWidth: 500, 
        dialogClass: 'dialog' ,
        modal: true
    });
	$('#siguoMacRegEdit_btnConfirmacionSi').click(function(){
		$("#siguoMacRegEdit_dialogConfirmacion").dialog("close");
		$.post(baseURL  + "pages/mantenimiento/macroregion/editarMacroRegion", $("#siguoMacRegEdit_form").serialize(), function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("info", "Registro ingresado correctamente", "");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		}); 
	});
	$('#siguoMacRegEdit_btnConfirmacionNo').click(function(){
		$("#siguoMacRegEdit_dialogConfirmacion").dialog("close");
	});
};

ns_macroregion_editar.mostrarDialogConfirmacion=function(mensajeDialog){
	$("#siguoMacRegEdit_mensaje").html(mensajeDialog);
	$("#siguoMacRegEdit_dialogConfirmacion").dialog("open");
};


$(function(){				
	$('#siguoMacRegEdit_btnEditarMacroRegion').click(function() {
		var mensaje = ns_macroregion_editar.validarMacroRegion();
		if (mensaje == ""){
			ns_macroregion_editar.mostrarDialogConfirmacion("¿Esta seguro de editar la macroregión?");
		}else{
			mensajeGrowl("error", mensaje, "");
		}
	});	
	ns_macroregion_editar.dialogConfirmacion();		
	ns_macroregion_editar.btnRegresar();
});








