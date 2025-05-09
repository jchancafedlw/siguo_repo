var creacionUnidadSupervisada = ( function(){
	
	var path="pages/unidadSupervisada";
	
//	function arbolActividades(){
//		$("#cus_treeActividad").fancytree({
////	        click: 	function(event, data) {
////			        	alert(data.node.title);		
////        			},			
////	        beforeExpand: 	function(event, data){
////								alert("before expand");
////							},
////			click:	function(event, data){
////						if(!data.node.isFolder())
////							alert(data.node.title);
////						},
//			 dblclick: function(event, data){
//				 if(!data.node.isFolder()){
//					 /* OSINE_SFS-598 - RSIS 06 - Inicio */
//					 //redir(baseURL+ path +"/nuevo?idActividad="+data.node.key);
//					 $.redirect(baseURL+'pages/unidadSupervisada/componente', {idUnidad:data.node.key, tipo:'IN'});
//					 /* OSINE_SFS-598 - RSIS 06 - Fin */
//				 }				 
//			 },
//			 extensions: ["menu"],
//			 menu: {
//			        selector: "#myMenu",
//			        position: {my: "center"},
//			        create: function(event, data){
//			        	$.ui.fancytree.debug("Menu create ", data.$menu);
//			        },
//			        beforeOpen: function(event, data){
//			        	if(data.node.isFolder()){
//			        		return false;
//			        	}
//			        	$.ui.fancytree.debug("Menu beforeOpen ", data.$menu, data.node);
//			        },
//			        open: function(event, data){		        	
//			        	$.ui.fancytree.debug("Menu open ", data.$menu, data.node);
//			        },
//			        focus: function(event, data){
//			        	$.ui.fancytree.debug("Menu focus ", data.menuId, data.node);
//							},
//			        select: function(event, data){
////			        	alert("Menu select " + data.menuId + ", " + data.node.title);
////			        	alert(data.node.key);
//			        	console.info(data.node.key);
//			        	if(data.node.key==="1_1"){
//			        		redir(baseURL+"pages/unidadSupervisada/nuevo?actividad=2");
//			        	}else if(data.node.key==="2_1" || data.node.key==="2_2" || data.node.key==="2_3"){
//			        		redir(baseURL+"pages/unidadSupervisada/nuevo?actividad=1");
//			        	}
//			        },
//			        close: function(event, data){
//			        	$.ui.fancytree.debug("Menu close ", data.$menu, data.node);
//			        }
//						},
//		});
//	}
	function dialogCreacionUnidadSupervisada(){
//		$("#btnNuevaUnidad").click(function(){						
//			var mensaje = validarUnidadMedida();			
//			if (mensaje.length == 0){				
//				mostrarDialogConfirmacion("¿Esta seguro de guardar la unidad de medida?");
//			}else{
//				var mensaje2 = "";
//				$.each(mensaje, function( index, value ) {
//					mensaje2 += value + "<br />";
//				});			
//				//mensajeGrowl("error", mensaje2, "");
//			}										
//		});	
		
//		arbolActividades();
		
//		$("#cus_treeActividad").fancytree("getRootNode").visit(function(node){
//	        node.setExpanded(true);
//	    });
		
		$('#dialogCrearUnidadSupervisada').dialog({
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
//				$("#dialogConfirmacionCreacion").dialog("destroy");
//				$("#dialogConfirmacionCreacion").remove();
			}
	    });	
		
		
		
		
	}
	return {
		dialogCreacionUnidadSupervisada: dialogCreacionUnidadSupervisada
//		panelBusqueda: panelBusqueda,
//		botonLimpiar: botonLimpiar,
//		botonCrear: botonCrear,
//		procesarGrid: procesarGrid,
//		editarUnidadMedida: editarUnidadMedida
	};		
})();

$(function(){	
	creacionUnidadSupervisada.dialogCreacionUnidadSupervisada();
//	busquedaUnidadMedida.panelBusqueda();
//	busquedaUnidadMedida.botonLimpiar();
//	busquedaUnidadMedida.botonCrear();
//	busquedaUnidadMedida.procesarGrid();		
});

$(document).ready(function() {
    $('#formRegistroUnidad').on('submit', function(e) {
        e.preventDefault();

        const codigo = $('#codigoOsinergmin').val();

        if (codigo.trim() === '' || !/^\d+$/.test(codigo)) {
            mensajeGrowl("warn", "Por favor, ingrese un código Osinergmin válido.", "");
            return;
        }

        $.ajax({
            url: baseURL + "pages/unidadSupervisada/registrarUnidad",
            type: 'get',
            dataType: 'json',
            data: {
                codOsi: codigo
            },
            beforeSend: muestraLoading,
            success: function(data) {
                ocultaLoading();

                if (data.exito) {
                    $("#dialogCrearUnidadSupervisada").dialog("close");
                    mensajeGrowl("success", data.mensaje, "");
                } else {
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error: function(xhr, status, error) {
                ocultaLoading();
                mensajeGrowl("error", "Error del servidor", error);
            }
        });
    });
});



