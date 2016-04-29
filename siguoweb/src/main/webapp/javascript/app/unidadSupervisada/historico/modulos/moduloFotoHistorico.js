var moduloFotoTrazabilidad = ( function(){
	// Private variables / properties	
	var mensajeValoresNoEncontrados = "No se ha registrado cambios";
	var path = "pages/fotosTrazabilidad";
	
	var observerGrid = new ObserverObject();
	
	var colNamesTrazabilidad = ['Id','Tipo de Modificación','Dato Anterior','Dato Actual','Fecha de Modificación','Usuario Modificador'];
	var colModelTrazabilidad = [
		{name:"index", width:10, sortable:false, hidden:true, align:"left"},
		{name:"tipoCambio", width : 200, sortable : false, hidden:false, align:"left"},
		{name:"datoAnterior", width : 100, sortable : false, hidden:false, align:"left"},
		{name:"datoActual", width : 100, sortable : false, hidden:false, align:"left"},
		{name:"fechaModificacion", width : 80, sortable : false, hidden:false, align:"left", formatter: fechaHora},
		{name:"usuarioModificador", width:80, sortable:false, hidden:false, align:"left"}		
	];
	
	function initDatosFotoTrazabilidad(){
		procesarGridFotoTrazabilidad();
		
		$('#fieldSetFotoHistorico').puifieldset({  
		    toggleable: true  
		});
	}
	
	function procesarGridFotoTrazabilidad(){
		var colNames = ['Id','Nombre','Titulo','Fecha de Captura','Proceso','Documento','Fecha Creación','Usuario Creador','numTrazabilidad'];
		var colModel = [
			{name:"idDocumentoAdjunto", width:50, sortable:false, hidden:true, align:"rigth" },
		    {name:"nombreArchivo", width:250, sortable:false, hidden:false, align:"rigth" },
		    {name:"titulo", width:120, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCaptura", width:100, sortable:false, hidden:false, align:"rigth", formatter: fecha },
		    {name:"descripcionTipoProceso", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"nroDocumento", width:100, sortable:false, hidden:false, align:"rigth" },
		    {name:"fechaCreacion", width:80, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"usuarioCreacion", width:80, sortable:false, hidden:false, align:"left"},
		    {name:"numTrazabilidad", width:80, sortable:false, hidden:true, align:"left"}
		];
		
		var url = baseURL + path + "/findFoto";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridFotoHistorico", true, null, colNames, colModel, url, postData, "idDocumentoAdjunto", "Foto(s)", null,"numTrazabilidad");
		
//		grid.jqGrid('setGridParam', 
//				{ onRightClickRow: function(rowid, iRow, iCol, e){ 
//		        	$("#linkVerDireccionesEmpresaHistorico").attr('onClick', "verDireccionEmpresa("+rowid+")");
//				  }
//		
//				} );
		grid.jqGrid('setGridParam',{ 
			subGridBeforeExpand: function(pID, id){
				grid.resetSelection();
				$("#gridFotoHistorico .ui-state-hover").removeClass("ui-state-hover");
	        }
		} );
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path + "/trazabilidadFoto";
					var postData = {loadonce:true, idDocumentoAdjunto:row_id};
					
					var subgrid_table_id, pager_id;
					subgrid_table_id = subgrid_id+"_tpth";
//					pager_id = "ppth_"+subgrid_table_id;
					//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					var resultadoBusqueda;
//					var urlCountTrazabilidad = baseURL + path +"/countFotoTrazabilidad";
//					var parametros = { "idFoto" : row_id };
//					resultadoBusqueda = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					if(resultadoBusqueda.total > 0){
//						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table>");
						var subGrid = $("#"+subgrid_table_id).jqGrid({
							url:url,
							datatype: "json",
							postData: postData,
							colNames : colNamesTrazabilidad,
					        colModel : colModelTrazabilidad,
						   	rowNum:1000,
//						   	pager: pager_id,
						   	sortname: 'num',
						    sortorder: "asc",
						    height: '100%',
						    autowidth: true,
							jsonReader : {
					            root : "filas", //la lista de registros a mostrar en el grid
					            page : "pagina", //la pagina actual
					            total : "total", //total de paginas
					            records : "registros", //numero total de registros
					            repeatitems : false,
					            id : "index"
					        }
						});
						subGrid.jqGrid('setGridParam',{
							onSelectRow: function(rowid, status) {
									if (!status){
										subGrid.resetSelection();
						        	}else{
						        		observerGrid.notify(this.id);
						        	}
						        } 
							} 
						);
						observerGrid.register(subgrid_table_id, subGrid, "resetSelection");
//					}else{
//						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll' width='100%'><tr><td align='center'>"+mensajeValoresNoEncontrados+"</td></tr></table>");
//					}
//					$("#"+subgrid_table_id).jqGrid('navGrid',"#"+pager_id,{edit:false,add:false,del:false});
				  }
				} );
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}else{
		        		observerGrid.notify(this.id);
		        	}
		        } 
			} 
		);
		observerGrid.register("gridFotoHistorico",grid,"resetSelection");
	}

	function eliminarFotoHistorico(){
		$("#fieldSetFotoHistorico").parent().remove();
	}
	
	// Public API
	return {
		initDatosFotoTrazabilidad:initDatosFotoTrazabilidad,
		eliminarFotoHistorico:eliminarFotoHistorico
	};
	
})();

$(function(){
	moduloFotoTrazabilidad.initDatosFotoTrazabilidad();
});