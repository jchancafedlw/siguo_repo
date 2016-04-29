var moduloDatosEmpresaTrazabilidad = ( function(){
	// Private variables / properties	
	var mensajeValoresNoEncontrados = "No se ha registrado cambios";
	var path = "pages/empresaSupervisadaTrazabilidad";
	
	var observerGrid = new ObserverObject();
	
	var colNamesTrazabilidad = ['Id','Tipo de Modificación','Dato Anterior','Dato Actual','Fecha de Modificación','Usuario Modificador'];
	var colModelTrazabilidad = [
		{name:"idEmpresaSupervisada", width:10, sortable:false, hidden:true, align:"left"},
		{name:"tipoCambio", width : 200, sortable : false, hidden:false, align:"left"},
		{name:"datoAnterior", width : 100, sortable : false, hidden:false, align:"left"},
		{name:"datoActual", width : 100, sortable : false, hidden:false, align:"left"},
		{name:"fechaModificacion", width : 80, sortable : false, hidden:false, align:"left", formatter: fechaHora},
		{name:"usuarioModificador", width:80, sortable:false, hidden:false, align:"left"}		
	];
	
	function initDatosEmpresaTrazabilidad(){
		procesarGridDatosGeneralesEmpresaTrazabilidad();
		procesarGridDireccionesEmpresaTrazabilidad();
		procesarGridRepresentanteLegalEmpresaTrazabilidad();
		
		$('#fieldSetDatosEmpresaHistorico').puifieldset({  
		    toggleable: true  
		});
//		dlgDireccionDatosEmpresaHistorico();
	}
	
	function procesarGridDatosGeneralesEmpresaTrazabilidad(){
		var colNames = ['Razón Social','Documento','Tipo Persona','Fecha Creación','Usuario Creador','numTrazabilidad'];
		var colModel = [
		    {name:"razonSocialYNombreCompleto", width:250, sortable:false, hidden:false, align:"rigth" },
		    {name:"codigoYNumeroIdentificacion", width:120, sortable:false, hidden:false, align:"rigth"},
		    {name:"descripcionTipoEmpresa", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCreacion", width:100, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"usuarioCreacion", width:80, sortable:false, hidden:false, align:"left"},
		    {name:"numtrazabilidad", width:80, sortable:false, hidden:true, align:"left"}
		];
		
		var url = baseURL + path + "/findEmpresas";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridDatosEmpresaHistorico", true, null, colNames, colModel, url, postData, "idEmpresaSupervisada", "Datos Generales", null,"numtrazabilidad");
		
//		grid.jqGrid('setGridParam', 
//				{ onRightClickRow: function(rowid, iRow, iCol, e){ 
//		        	$("#linkVerDireccionesEmpresaHistorico").attr('onClick', "verDireccionEmpresa("+rowid+")");
//				  }
//		
//				} );
		
		grid.jqGrid('setGridParam',{ 
			subGridBeforeExpand: function(pID, id){
				grid.resetSelection();
				$("#gridDatosEmpresaHistorico .ui-state-hover").removeClass("ui-state-hover");
	        }
		} );
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path + "/trazabilidadDatosEmpresa";
					var postData = {loadonce:true,idEmpresa:row_id};
					
					var subgrid_table_id, pager_id;
					subgrid_table_id = subgrid_id+"_t";
//					pager_id = "p_"+subgrid_table_id;
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					var resultadoBusqueda;
//					var urlCountTrazabilidad = baseURL + path +"/countDatosEmpresaTrazabilidad";
//					var parametros = { "idEmpresa" : row_id };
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
					            id : "idTrazabilidad"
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
		observerGrid.register("gridDatosEmpresaHistorico",grid,"resetSelection");
		
		// Asociar context menu
//		$("#contextMenuDatosEmpresaHistorico").show();
//		$("#contextMenuDatosEmpresaHistorico").puicontextmenu({  
//	    	   target:$("#gridDatosEmpresaHistorico")  
//	    });
		
	}

	function procesarGridDireccionesEmpresaTrazabilidad(){
		var colNames = ['idDireccion','Dirección Empresa Supervisada','Departamento','Provincia', 'Distrito','Fecha Creación','Usuario Creador','numTrazabilidad'];
		var colModel = [
		    {name:"idDireccion", width:50, sortable:false, hidden:true, align:"rigth" },
		    {name:"direccionCompleta", width:250, sortable:false, hidden:false, align:"rigth" },
		    {name:"departamento.nombre", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"provincia.nombre", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"distrito.nombre", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCreacion", width:100, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"usuarioCreacion", width:80, sortable:false, hidden:false, align:"left"},
		    {name:"numTrazabilidad", width:80, sortable:false, hidden:true, align:"left"}
		];
		
		var url = baseURL + path + "/findDireccionesEmpresa";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridEmpresaDireccionHistorico", true, null, colNames, colModel, url, postData, "idDireccion", "Dirección", null,"numTrazabilidad");
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path + "/trazabilidadDatosEmpresaDirecciones";
					var postData = {loadonce:true,idDireccion:row_id};
					
					var subgrid_table_id, pager_id;
					subgrid_table_id = subgrid_id+"_td";
//					pager_id = "pd_"+subgrid_table_id;
					
//					//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					var resultadoBusqueda;
//					var urlCountTrazabilidad = baseURL + path +"/countDireccionesTrazabilidad";
//					var parametros = { "idDireccion" : row_id };
//					resultadoBusqueda = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					if(resultadoBusqueda.total > 0){
//						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'>");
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
					            id : "idTrazabilidad"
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

					//$("#"+subgrid_table_id).jqGrid('navGrid',"#"+pager_id,{edit:false,add:false,del:false});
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
		observerGrid.register("gridDatosUnidadSupervisadaHistorico",grid,"resetSelection");
	}


	function procesarGridRepresentanteLegalEmpresaTrazabilidad(){
		var colNames = ['Nombre Completo','Documento','Teléfono', 'Correo','Fecha Creación','Usuario Creador','num Trazabilidad'];
		var colModel = [
		    {name:"nombreCompleto", width:250, sortable:false, hidden:false, align:"rigth" },
		    {name:"codigoYNumeroIdentificacion", width:90, sortable:false, hidden:false, align:"rigth"},
		    {name:"telefono", width:80, sortable:false, hidden:false, align:"rigth"},
		    {name:"correo", width:150, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCreacion", width:100, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"usuarioCreacion", width:80, sortable:false, hidden:false, align:"left"},
		    {name:"numTrazabilidad", width:80, sortable:false, hidden:true, align:"left"}
		];
		
		var url = baseURL + path + "/findRepresentanteLegalEmpresa";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridEmpresaRepresentanteLegalHistorico", true, null, colNames, colModel, url, postData, "idEmpresaContacto", "Representante Legal", null,"numTrazabilidad");
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path +"/trazabilidadDatosEmpresaRepresentanteLegal";
					var postData = {loadonce:true,idRepresentanteLegal:row_id};
					var subgrid_table_id, pager_id;
					subgrid_table_id = subgrid_id+"_trl";
//					pager_id = "prl_"+subgrid_table_id;
					
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
					var resultadoBusqueda;
					var urlCountTrazabilidad = baseURL + path +"/countRepresentanteLegalTrazabilidad";
					var parametros = { "idRepresentanteLegal" : row_id };
					resultadoBusqueda = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
					if(resultadoBusqueda.total > 0){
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
					            id : "idEmpresaContacto"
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
					}else{
						$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll' width='100%'><tr><td align='center'>"+mensajeValoresNoEncontrados+"</td></tr></table>");
					}
					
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
		observerGrid.register("gridEmpresaRepresentanteLegalHistorico",grid,"resetSelection");
	}

	function eliminarDatosEmpresaHistorico(){
		$("#fieldSetDatosEmpresaHistorico").parent().remove();
//		$("#contextMenuDatosEmpresaHistorico").parent().remove();
	}

//	function dlgDireccionDatosEmpresaHistorico(){
//		dialog('dlgDireccionDatosEmpresaHistorico', "Empresa Direcciones - Historico", false, 'dialogDetalle');
//	}

//	function verDireccionEmpresa(id){
//		$('#txtIDES').val(id);
//		$('#dlgDireccionDatosEmpresaHistorico').dialog('open');
//	}
	
	// Public API
	return {
		initDatosEmpresaTrazabilidad:initDatosEmpresaTrazabilidad,
		eliminarDatosEmpresaHistorico:eliminarDatosEmpresaHistorico
	};
	
})();


$(function(){
	moduloDatosEmpresaTrazabilidad.initDatosEmpresaTrazabilidad();
});



