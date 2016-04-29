var editarUnidadMedida = ( function(){
	
	function validarUnidadMedida(){
		var codigo = $("#siguoUniMedEdit_form #codigo").val(); 
		var nombreCorto = $("#siguoUniMedEdit_form #nombreCorto").val();
		var nombreLargo = $("#siguoUniMedEdit_form #nombreLargo").val();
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
		$("#dialogConfirmacionEdicion #mensaje").html(mensajeDialog);
		$("#dialogConfirmacionEdicion").dialog("open");
	}
	
	function dialogEditar(){
		$("#btnEditarUnidadMedida").click(function(){			
			var mensaje = validarUnidadMedida();
			if (mensaje == ""){				
				editarUnidadMedida.mostrarDialogConfirmacion("¿Esta seguro de editar la unidad de medida?");
			}else{
				mensajeGrowl("error", mensaje, "");
			}
		});
		$('#dialogEditarUnidadMedida').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: true,
	        height: "auto",
			width: "auto",
	        dialogClass: 'dialogEditar',
	        modal: true,
	        close: function( event, ui ) {
				$(this).dialog("destroy");
				$(this).remove();
				$("#dialogConfirmacionEdicion").dialog("destroy");
				$("#dialogConfirmacionEdicion").remove();
			}
	    });		
		$("#siguoUniMedEdit_form #btnEditarUnidadMedida_cerrar").click(function(){
			$("#dialogEditarUnidadMedida").dialog("close");
		});
		$('#dialogConfirmacionEdicion').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
		$('#dialogConfirmacionEdicion #btnConfirmacionSi').click(function(){			
			$("#dialogConfirmacionEdicion").dialog("close");
			$data = $("#siguoUniMedEdit_form").serialize();
			$.post(baseURL  + "pages/mantenimiento/unidadMedida/editarUnidadMedida", $data, function(data) {
				if (data.resultado === 0) {
					mensajeGrowl("info", "Registro ingresado correctamente", "");
					busquedaUnidadMedida.procesarGrid();
					$("#dialogEditarUnidadMedida").dialog("close");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			}); 										
		});
		$('#dialogConfirmacionEdicion #btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionEdicion").dialog("close");
		});
	}	
	
	return {
		validarUnidadMedida: validarUnidadMedida,
//		dialogConfirmacion: dialogConfirmacion,
		mostrarDialogConfirmacion: mostrarDialogConfirmacion,
		dialogEditar: dialogEditar		
	};	
})();

$(function(){		
//	$('#siguoUniMedEdit_form #btnEditarUnidadMedida').click(function() {
//		
//	});	
//	editarUnidadMedida.dialogConfirmacion();
	editarUnidadMedida.dialogEditar();
});




