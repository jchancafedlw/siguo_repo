var crearUnidadMedida = ( function(){
	
	function validarUnidadMedida(){
		var codigo = $("#siguoUniMedCreate_form #codigo").val(); 
		var nombreCorto = $("#siguoUniMedCreate_form #nombreCorto").val();
		var nombreLargo = $("#siguoUniMedCreate_form #nombreLargo").val();		
		var msgs = [];
		if (codigo == ""){
			adjuntarError("#siguoUniMedCreate_form #codigo");
//			msgs += "Debe ingresar un codigo";
			msgs.push("Debe ingresar un codigo");
		}else{
			quitarError("#siguoUniMedCreate_form #codigo");
		}	
		if (nombreCorto == ""){
			adjuntarError("#siguoUniMedCreate_form #nombreCorto");
			msgs.push("Debe ingresar un nombre corto");
//			return "Debe ingresar un nombre corto";
		}else{
			quitarError("#siguoUniMedCreate_form #nombreCorto");
		}
		if (nombreLargo == ""){
			adjuntarError("#siguoUniMedCreate_form #nombreLargo");
			msgs.push("Debe ingresar un nombre largo");
//			return "Debe ingresar un nombre largo";
		}else{
			quitarError("#siguoUniMedCreate_form #nombreLargo");
		}	
		return msgs;
	};
	
	function mostrarDialogConfirmacion(mensajeDialog){
		$("#dialogConfirmacionCreacion #mensaje").html(mensajeDialog);
		$("#dialogConfirmacionCreacion").dialog("open");
	};
	
	function limpiar(){		
		$("#siguoUniMedCreate_form input[type=text]").each(function( index ) {
			  $(this).val("");
		});
		quitarError("#siguoUniMedCreate_form #codigo");
		quitarError("#siguoUniMedCreate_form #nombreCorto");
		quitarError("#siguoUniMedCreate_form #nombreLargo");
	};
	
	function dialogCreacion(){
		$("#btnCrearUnidadMedida").click(function(){						
			var mensaje = validarUnidadMedida();			
			if (mensaje.length == 0){				
				mostrarDialogConfirmacion("¿Esta seguro de guardar la unidad de medida?");
			}else{
				var mensaje2 = "";
				$.each(mensaje, function( index, value ) {
					mensaje2 += value + "<br />";
				});			
				//mensajeGrowl("error", mensaje2, "");
			}										
		});		
		
		$('#dialogCrearUnidadMedida').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: true,
	        height: "auto",
			width: "auto",
	        dialogClass: 'dialogNuevo',
	        modal: true,
	        close: function( event, ui ) {
				$(this).dialog("destroy");
				$(this).remove();
				$("#dialogConfirmacionCreacion").dialog("destroy");
				$("#dialogConfirmacionCreacion").remove();
			}
	    });	
		
		$("#siguoUniMedCreate_form #btnCrearUnidadMedida_cerrar").click(function(){
			$("#dialogCrearUnidadMedida").dialog("close");
		});
		
		$('#dialogConfirmacionCreacion').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
				
		$('#dialogConfirmacionCreacion #btnConfirmacionSi').click(function(){
			$("#dialogConfirmacionCrearUnidadMedida").dialog("close");
			$data = $("#siguoUniMedCreate_form").serialize();
			$.post(baseURL  + "pages/mantenimiento/unidadMedida/create", $data , function(data) {
				if (data.resultado === 0) {
					mensajeGrowl("info", "Registro ingresado correctamente", "");
					busquedaUnidadMedida.procesarGrid();
					limpiar();		
					$("#dialogCrearUnidadMedida").dialog("close");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			}); 
		});
		$('#dialogConfirmacionCreacion #btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionCreacion").dialog("close");
		});
	};
	
	function adjuntarError(input){
		$(input).addClass("error");
	}
	
	function quitarError(input){
		$(input).removeClass("error");
	}
			
	return {		
		validarUnidadMedida: validarUnidadMedida,
		mostrarDialogConfirmacion: mostrarDialogConfirmacion,
		limpiar: limpiar,
		dialogCreacion: dialogCreacion
	};		
})();

$(function(){			
//	$('#siguoUniMedCreate_form #btnCrearUnidadMedida').click(function() {
//		var mensaje = crearUnidadMedida.validarUnidadMedida();
//		if (mensaje.length == 0){
//			crearUnidadMedida.mostrarDialogConfirmacion("¿Esta seguro de guardar la unidad de medida?");
//		}else{
//			var mensaje2 = "";
//			$.each(mensaje, function( index, value ) {
//				mensaje2 += value + "<br />";
//			});			
//			//mensajeGrowl("error", mensaje2, "");
//		}
//	});		
	crearUnidadMedida.dialogCreacion();
});

