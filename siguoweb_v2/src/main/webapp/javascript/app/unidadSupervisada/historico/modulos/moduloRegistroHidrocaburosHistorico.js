var moduloRegistroHidrocaburosTrazabilidad = ( function(){
	// Private variables / properties	
	var mensajeValoresNoEncontrados = "No se ha registrado cambios";
	var path = "pages/registroHidrocarburosTrazabilidad";
	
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
	
	function initDatosRegistroHidrocaburosTrazabilidad(){
		procesarGridRegistroHidrocaburosTrazabilidad();
		
		$('#fieldSetRegistroHidrocaburosHistorico').puifieldset({  
		    toggleable: true  
		});
	}
	
	function procesarGridRegistroHidrocaburosTrazabilidad(){
		var colNames = ['Nro. Registro de Hidrocarburo','Estado','Fecha Emisión','Fecha Firma', 'Nro Expediente SIGED','Fecha Creación', 'Usuario Creador','num Trazabilidad'];
		var colModel = [
		    {name:"numeroRegistroHidrocarburo", width:250, sortable:false, hidden:false, align:"rigth" },
		    {name:"estadoProcesoDescripcion", width:100, sortable:false, hidden:false, align:"rigth" },
		    {name:"fechaEmision", width:100, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"fechaAprobacion", width:100, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"nroExpedienteSiged", width:120, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCreacion", width:150, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"usuarioCreacion", width:150, sortable:false, hidden:false, align:"rigth"},
		    {name:"numTrazabilidad", width:150, sortable:false, hidden:true, align:"rigth"}
		];
		
		var url = baseURL + path + "/findRegistroHidrocaburos";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridRegistroHidrocaburosHistorico", true, null, colNames, colModel, url, postData, "idRegistroHidrocarburo", "Registro de Hidrocarburos", null,"numTrazabilidad");
		
//		grid.jqGrid('setGridParam', 
//				{ onRightClickRow: function(rowid, iRow, iCol, e){ 
//		        	$("#linkVerDireccionesEmpresaHistorico").attr('onClick', "verDireccionEmpresa("+rowid+")");
//				  }
//		
//				} );
		grid.jqGrid('setGridParam',{ 
			subGridBeforeExpand: function(pID, id){
				grid.resetSelection();
				$("#gridRegistroHidrocaburosHistorico .ui-state-hover").removeClass("ui-state-hover");
	        }
		} );
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path + "/trazabilidadRegistroHidrocaburos";
					var postData = {loadonce:true, idRegistroHidrocarburo:row_id};
					
					var subgrid_table_id, pager_id;
					subgrid_table_id = subgrid_id+"_trh";
//					pager_id = "prh_"+subgrid_table_id;
					//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					var resultadoBusqueda;
//					var urlCountTrazabilidad = baseURL + path +"/countRegistroHidrocaburosTrazabilidad";
//					var parametros = { "idRegistroHidrocarburo" : row_id };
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
		observerGrid.register("gridRegistroHidrocaburosHistorico",grid,"resetSelection");
	}

	function eliminarRegistroHidrocarburosHistorico(){
		$("#fieldSetRegistroHidrocaburosHistorico").parent().remove();
	}
	
	// Public API
	return {
		initDatosRegistroHidrocaburosTrazabilidad:initDatosRegistroHidrocaburosTrazabilidad,
		eliminarRegistroHidrocarburosHistorico:eliminarRegistroHidrocarburosHistorico
	};
	
})();


$(function(){
	moduloRegistroHidrocaburosTrazabilidad.initDatosRegistroHidrocaburosTrazabilidad();
});