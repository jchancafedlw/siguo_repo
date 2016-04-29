var busquedaActividad = ( function(){
	function arbolActividades(){
		$("#cus_treeSeleccionActividad").fancytree({
			click:	function(event, data){
						if(!data.node.isFolder()){
							var id =data.node.key.substring(0, 1);
							$("#sbaActividadCodigo").val(data.node.key);
							$("#baTxtCodigoActividad").val(id);
							$("#sbaActividadDescripcion").val(data.node.title);
						}else{
							$("#sbaActividadCodigo").val("-1");
							$("#sbaActividadDescripcion").val("");
						}
//						alert($("#sbaActividadCodigo").val() + " - " + $("#sbaActividadDescripcion").val());
					}			 
		});
	}
	function dialogSeleccionaBuscarActividad(){
		
		arbolActividades();
		
		$("#cus_treeSeleccionActividad").fancytree("getRootNode").visit(function(node){
	        node.setExpanded(true);
	    });		
		
		$("#sbaSeleccionarActividad").click(function(){
			
			if($("#sbaActividadCodigo").val()=="-1"){
				$("#baTxtActividad").val("");
			}else{
				$('#baTxtCodigoActividad').val($("#sbaActividadCodigo").val());
				$("#baTxtActividad").val($("#sbaActividadCodigo").val() + " - " + $("#sbaActividadDescripcion").val());
			}			
			$('#dialogBuscarActividad').dialog('close');
		});
		
		$('#dialogBuscarActividad').dialog({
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
		dialogSeleccionaBuscarActividad: dialogSeleccionaBuscarActividad
//		panelBusqueda: panelBusqueda,
//		botonLimpiar: botonLimpiar,
//		botonCrear: botonCrear,
//		procesarGrid: procesarGrid,
//		editarUnidadMedida: editarUnidadMedida
	};		
})();

$(function(){	
	busquedaActividad.dialogSeleccionaBuscarActividad();
//	creacionUnidadSupervisada.dialogCreacionUnidadSupervisada();
//	busquedaUnidadMedida.panelBusqueda();
//	busquedaUnidadMedida.botonLimpiar();
//	busquedaUnidadMedida.botonCrear();
//	busquedaUnidadMedida.procesarGrid();		
});

