var moduloAlmacenamientoTrazabilidad = ( function(){
	// Private variables / properties	
//	var mensajeValoresNoEncontrados = "No se ha registrado cambios";
	var path = "pages/almacenamientoTrazabilidad";
	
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
	
	function initAlmacenamientoTrazabilidad(){
		procesarGridAlmacenamientoTrazabilidad();
		
		$('#fieldSetAlmacenamientoHistorico').puifieldset({  
		    toggleable: true  
		});
	}
	
	function formatoSiNo(data){
	    if(data == 1){
	          return "SI";
	    }else{
	          return "NO";
	    }
	}
	
	function procesarGridAlmacenamientoTrazabilidad(){
		var colNames = ['Id','Tipo Almacenamiento','Capacidad Total','Año Fabricacion','Numero Serie','Fecha Creación','Usuario Creador','numTrazabilidad'];
		var colModel = [
		    {name:"idAlmacenamiento", width:10, sortable:false, hidden:true, align:"rigth" },
		    {name:"tipo.descripcion", width:250, sortable:false, hidden:false, align:"rigth" },
		    {name:"descripcionCapacidadTotal", width:120, sortable:false, hidden:false, align:"rigth"},
		    {name:"anioFabricacion", width:100, sortable:false, hidden:false, align:"rigth", formatter: fecha},
		    {name:"numeroSerie", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCreacion", width:100, sortable:false, hidden:false, align:"rigth", formatter: fechaHora },
		    {name:"usuarioCreacion", width:80, sortable:false, hidden:false, align:"left"},
		    {name:"numTrazabilidad", width:80, sortable:false, hidden:true, align:"left"}
		];
		
		var colNamesCompartimiento = ['Id','Producto(s)','Capacidad','Producto','Exclusivo','Sistema Recuperacion Vaportes','Fecha Creación','Usuario Creador','numTrazabilidad'];
		var colModelCompartimiento = [
		    {name:"idCompartimiento", width:10, sortable:false, hidden:true, align:"rigth" },
		    {name:"productos", width:250, sortable:false, hidden:false, align:"rigth" },
		    {name:"descripcionCapacidad", width:80, sortable:false, hidden:false, align:"rigth"},
		    {name:"unProducto", width:75, sortable:false, hidden:false, align:"rigth", formatter: formatoSiNo},
		    {name:"exclusivo", width:75, sortable:false, hidden:false, align:"rigth", formatter: formatoSiNo},
		    {name:"srv", width:180, sortable:false, hidden:false, align:"rigth", formatter: formatoSiNo},
		    {name:"fechaCreacion", width:100, sortable:false, hidden:false, align:"rigth", formatter: fechaHora },
		    {name:"usuarioCreacion", width:80, sortable:false, hidden:true, align:"left"},
		    {name:"numTrazabilidad", width:80, sortable:false, hidden:true, align:"left"}
		];
		
		var url = baseURL + path + "/findAlmacenamiento";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridAlmacenamientoHistorico", true, null, colNames, colModel, url, postData, "idAlmacenamiento", "Almacenamientos", null,"numTrazabilidad");
		
		grid.jqGrid('setGridParam',{ 
			subGridBeforeExpand: function(pID, id){
				grid.resetSelection();
				$("#gridAlmacenamientoHistorico .ui-state-hover").removeClass("ui-state-hover");
	        }
		} );
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path + "/trazabilidadAlmacenamiento";
					var postData = {loadonce:true,idAlmacenamiento:row_id};
					
					var subgrid_table_id;
					subgrid_table_id = subgrid_id+"_ta";
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					var resultadoBusqueda;
//					var urlCountTrazabilidad = baseURL + path +"/countAlmacenamientoTrazabilidad";
//					var parametros = { "idAlmacenamiento" : row_id };
//					resultadoBusqueda = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
//					if(resultadoBusqueda.total > 0){
						$("#"+subgrid_id).append("<table id='"+subgrid_table_id+"' class='scroll'></table>");
						var subGridTrazabilidad = $("#"+subgrid_table_id).jqGrid({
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
						subGridTrazabilidad.jqGrid('setGridParam',{
							onSelectRow: function(rowid, status) {
									observerGrid.notify(this.id);
						        } 
							} 
						);
						observerGrid.register(subgrid_table_id, subGridTrazabilidad, "resetSelection");
//					}else{
////						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll' width='100%'><tr><td align='center'>"+mensajeValoresNoEncontrados+"</td></tr></table>");
//					}
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
					
					var url = baseURL + path + "/findCompartimiento";
					var postData = {loadonce:true, idAlmacenamiento:row_id};
					
					var subgrid_table_id2;
					subgrid_table_id2 = subgrid_id+"_sgc";
//					var resultadoBusqueda2;
//					var urlCountTrazabilidad = baseURL + path +"/countCompartimiento";
//					var parametros = { "idAlmacenamiento" : row_id };
//					resultadoBusqueda2 = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
//					if(resultadoBusqueda2.total > 0){
						$("#"+subgrid_id).append("<table id='"+subgrid_table_id2+"' class='scroll'></table>");
						var subGridCompartimiento = $("#"+subgrid_table_id2).jqGrid({
							url:url,
							datatype: "json",
							postData: postData,
							colNames : colNamesCompartimiento,
					        colModel : colModelCompartimiento,
					        caption : "Compartimientos",
						   	rowNum:1000,
						   	sortname: 'num',
						    sortorder: "asc",
						    height: '100%',
						    rownumbers : true,
						    autowidth: true,
						    loadonce: true,
					        subGrid:true,
					        subGridOptions: {
					            "plusicon"  : "ui-icon-circle-plus",
					            "minusicon" : "ui-icon-circle-minus",
//					            "openicon"  : "ui-icon-circle-triangle-e",
					            "openicon": "ui-helper-hidden",
					    		// load the subgrid data only once
					    		// and the just show/hide
					    		"reloadOnExpand" : false,
					    		// select the row when the expand column is clicked
					    		"selectOnExpand" : true
					    	},
							jsonReader : {
					            root : "filas", //la lista de registros a mostrar en el grid
					            page : "pagina", //la pagina actual
					            total : "total", //total de paginas
					            records : "registros", //numero total de registros
					            repeatitems : false,
					            id : "idCompartimiento"
					        },
//					        afterInsertRow: function(rowid, aData, rowelem) {
//					        	console.log(rowData["usuarioCreacion"]);
//					        	//alert(rowData["numTrazabilidad"]);
//				            	var rowData = grid.getRowData(rowid);               	
//				                if( rowData["numTrazabilidad"]==0){
//					                  $('tr#'+rowid, grid)
//					                  .children("td.sgcollapsed")
//					                  .html("")
//					                  .removeClass('ui-sgcollapsed sgcollapsed');
//				                }
//				            },
					        subGridRowExpanded: function(subsubgrid_id, row_id){
					    		///////////////////////////////////////////////////////////////////////////
					    		//Primera tabla
					    		var url = baseURL + path + "/trazabilidadCompartimiento";
								var postData = {loadonce:true, idCompartimiento:row_id};
								
								var hsub_subgrid_table_id;
								hsub_subgrid_table_id = subsubgrid_id+"_tus_hsub";
//								var resultadoBusqueda;
//								var urlCountTrazabilidad = baseURL + path +"/countCompartimientoTrazabilidad";
//								var parametros = { "idCompartimiento" : row_id };
//								resultadoBusqueda = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
//								if(resultadoBusqueda.total > 0){
									//$("#"+subsubgrid_id).html("<table id='"+sub_subgrid_table_id+"' class='scroll'></table>");
									$("#"+subsubgrid_id).append("<table id='"+hsub_subgrid_table_id+"' class='scroll'></table>");
									var subGridTrazabilidadCompartimiento = $("#"+hsub_subgrid_table_id).jqGrid({
										url:url,
										datatype: "json",
										postData: postData,
										colNames : colNamesTrazabilidad,
								        colModel : colModelTrazabilidad,
									   	rowNum:1000,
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
									subGridTrazabilidadCompartimiento.jqGrid('setGridParam',{
										onSelectRow: function(rowid, status) {
												if (!status){
													subGridTrazabilidadCompartimiento.resetSelection();
									        	}else{
									        		observerGrid.notify(this.id);
									        	}
									        } 
										} 
									);
									observerGrid.register(hsub_subgrid_table_id, subGridTrazabilidadCompartimiento, "resetSelection");
//								}else{
////									$("#"+subsubgrid_id).html("<table id='"+hsub_subgrid_table_id+"' class='scroll' width='100%'><tr><td align='center'>"+mensajeValoresNoEncontrados+"</td></tr></table>");
//								}
					    	}
						});
						subGridCompartimiento.jqGrid('setGridParam',{
							onSelectRow: function(rowid, status) {
									if (!status){
										subGridCompartimiento.resetSelection();
						        	}else{
						        		observerGrid.notify(this.id);
						        	}
						        } 
							} 
						);
						subGridCompartimiento.jqGrid('setGridParam',{ 
							subGridBeforeExpand: function(pID, id){
								subGridCompartimiento.resetSelection();
								$("#"+subgrid_table_id2+" .ui-state-hover").removeClass("ui-state-hover");
					        }
						} );
						subGridCompartimiento.jqGrid('setGridParam',{
				            afterInsertRow: function(rowid, aData, rowelem) {
				            	var rowData = subGridCompartimiento.getRowData(rowid);
				                if( rowData["numTrazabilidad"]==0){
					                  $('tr#'+rowid, grid)
					                  .children("td.sgcollapsed")
					                  .html("")
					                  .removeClass('ui-sgcollapsed sgcollapsed');
				                }
				            }
				        });
						observerGrid.register(subgrid_table_id2, subGridCompartimiento, "resetSelection");
//					}else{
//						$("#"+subgrid_id).html("<table id='"+subgrid_table_id2+"' class='scroll' width='100%'><tr><td align='center'>"+mensajeValoresNoEncontrados+"</td></tr></table>");
//					}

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
		observerGrid.register("gridAlmacenamientoHistorico",grid,"resetSelection");
		
	}

	
	function eliminarAlmacenamientoHistorico(){
		$("#fieldSetAlmacenamientoHistorico").parent().remove();
	}

	// Public API
	return {
		initAlmacenamientoTrazabilidad:initAlmacenamientoTrazabilidad,
		eliminarAlmacenamientoHistorico:eliminarAlmacenamientoHistorico
	};
	
})();


$(function(){
	moduloAlmacenamientoTrazabilidad.initAlmacenamientoTrazabilidad();
});