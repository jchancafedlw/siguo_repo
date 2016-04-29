var moduloDatosTecnicosTrazabilidad = ( function(){
	// Private variables / properties
	var path = "pages/datosTecnicosLocalTrazabilidad";
	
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
	
	function initDatosTecnicosTrazabilidad(){
		procesarGridProductoComercializacionTrazabilidad();
		procesarGridCertificadoConformidadTrazabilidad();
		
		$('#fieldSetDatosTecnicosHistorico').puifieldset({  
		    toggleable: true  
		});
	}
	
	function procesarGridProductoComercializacionTrazabilidad(){
		var colNames = ['Id','Producto(s) que Comercializa','Capacidad Total','Fecha Creación', 'Usuario Creador','num Trazabilidad'];
		var colModel = [
		    {name:"idUnidadSupervisada", width:50, sortable:false, hidden:true, align:"rigth" },
		    {name:"nombreProductos", width:250, sortable:false, hidden:false, align:"rigth" },
		    {name:"descripcionCapacidadTotalUnidadMedida", width:120, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCreacion", width:100, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"usuarioCreacion", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"numTrazabilidad", width:100, sortable:false, hidden:true, align:"rigth"}
		];
		
		var url = baseURL + path + "/findProductosComercializacion";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridProductosComercialHistorico", true, null, colNames, colModel, url, postData, "idUnidadSupervisada", "Productos Comercializados", null,"numTrazabilidad");
		
//		grid.jqGrid('setGridParam', 
//				{ onRightClickRow: function(rowid, iRow, iCol, e){ 
//		        	$("#linkVerDireccionesEmpresaHistorico").attr('onClick', "verDireccionEmpresa("+rowid+")");
//				  }
//		
//				} );
		grid.jqGrid('setGridParam',{ 
			subGridBeforeExpand: function(pID, id){
				grid.resetSelection();
				$("#gridProductosComercialHistorico .ui-state-hover").removeClass("ui-state-hover");
	        }
		} );
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path + "/trazabilidadProductosComercializacion";
//					var postData = {loadonce:true, idProducto:row_id};
					var postData = {loadonce:true};
					var subgrid_table_id, pager_id;
					subgrid_table_id = subgrid_id+"_tpc";
//					pager_id = "ppc_"+subgrid_table_id;
					//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					var resultadoBusqueda;
//					var urlCountTrazabilidad = baseURL + path +"/countProductosComercializacionTrazabilidad";
//					var parametros = { "idProducto" : row_id };
//					resultadoBusqueda = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					if(resultadoBusqueda.total > 0){
						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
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
						observerGrid.register(subgrid_table_id,subGrid,"resetSelection");
//					}else{
//						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll' width='100%'><tr><td align='center'>"+mensajeValoresNoEncontrados+"</td></tr></table>");
//					}
//					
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
		observerGrid.register("gridProductosComercialHistorico",grid,"resetSelection");
	}

	function procesarGridCertificadoConformidadTrazabilidad(){
		var colNames = ['Planta Envasadora','Capacidad Total','Firmante', 'Fecha Emisión - Vigencia','Fecha Creación', 'Usuario Creador','num Trazabilidad'];
		var colModel = [
		    {name:"nombrePlanta", width:200, sortable:false, hidden:false, align:"rigth" },
		    {name:"descripcionCapacidadTotalUnidadMedida", width:120, sortable:false, hidden:false, align:"rigth"},
		    {name:"nombreFirmante", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaVigencia", width:150, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCreacion", width:150, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"usuarioCreacion", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"numTrazabilidad", width:100, sortable:false, hidden:true, align:"rigth"}
		];
		
		var url = baseURL + path + "/findCertificadoConformidad";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridCertificadoConformidadHistorico", true, null, colNames, colModel, url, postData, "idCertificadoConformidad", "Certificados de Conformidad", null,"numTrazabilidad");
		
//		grid.jqGrid('setGridParam', 
//				{ onRightClickRow: function(rowid, iRow, iCol, e){ 
//		        	$("#linkVerDireccionesEmpresaHistorico").attr('onClick', "verDireccionEmpresa("+rowid+")");
//				  }
//		
//				} );
		grid.jqGrid('setGridParam',{ 
			subGridBeforeExpand: function(pID, id){
				grid.resetSelection();
				$("#gridCertificadoConformidadHistorico .ui-state-hover").removeClass("ui-state-hover");
	        }
		} );
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path + "/trazabilidadCertificadoConformidad";
					var postData = {loadonce:true, idCertificadoConformidad:row_id};
					
					var subgrid_table_id, pager_id;
					subgrid_table_id = subgrid_id+"_tcc";
//					pager_id = "pcc_"+subgrid_table_id;
					//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					var resultadoBusqueda;
//					var urlCountTrazabilidad = baseURL + path +"/countCertificadoConformidadTrazabilidad";
//					var parametros = { "idCertificadoConformidad" : row_id };
//					resultadoBusqueda = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					if(resultadoBusqueda.total > 0){
//						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table>");
						$("#"+subgrid_table_id).jqGrid({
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
//					}else{
//						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll' width='100%'><tr><td align='center'>"+mensajeValoresNoEncontrados+"</td></tr></table>");
//					}
//					$("#"+subgrid_table_id).jqGrid('navGrid',"#"+pager_id,{edit:false,add:false,del:false});
				  }
				} );
		
		
	}
	
	function eliminarDatosTecnicosHistorico(){
		$("#fieldSetDatosTecnicosHistorico").parent().remove();
	}
	
	// Public API
	return {
		initDatosTecnicosTrazabilidad:initDatosTecnicosTrazabilidad,
		eliminarDatosTecnicosHistorico:eliminarDatosTecnicosHistorico
	};
	
})();


$(function(){
	moduloDatosTecnicosTrazabilidad.initDatosTecnicosTrazabilidad();
});