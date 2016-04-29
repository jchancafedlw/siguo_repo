var moduloDatosTecnicosTransporteTrazabilidad = ( function(){
	// Private variables / properties
//	var mensajeValoresNoEncontrados = "No se ha registrado cambios";
	var path = "pages/datosTecnicosTransporteTrazabilidad";
	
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
	
	function initDatosTecnicosTransporteTrazabilidad(){
		
		procesarGridDatosTecnicosTransporteTrazabilidad();
		$('#fieldSetDatosTecnicosTransporteHistorico').puifieldset({  
		    toggleable: true  
		});
	}
	
	function procesarGridDatosTecnicosTransporteTrazabilidad(){
		var colNames = ['Id','Número de Informe','Fecha Informe','Capacidad Total', 'Fecha Creación', 'Usuario Creador','num Trazabilidad'];
		var colModel = [
		    {name:"idDetalleUnidadSupervisada", width:50, sortable:false, hidden:true, align:"rigth" },
		    {name:"numeroInformeTecnico", width:200, sortable:false, hidden:false, align:"rigth" },
		    {name:"fechaInformeTecnico", width:120, sortable:false, hidden:false, align:"rigth", formatter: fecha},
		    {name:"descripcionCapacidadUnidadMedida", width:100, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCreacion", width:150, sortable:false, hidden:false, align:"rigth", formatter: fechaHora},
		    {name:"usuarioCreacion", width:150, sortable:false, hidden:false, align:"rigth"},
		    {name:"numTrazabilidad", width:150, sortable:false, hidden:true, align:"rigth"}
		];
		
		var url = baseURL + path + "/findInformeTecnicoTransporte";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridInformeTecnicoTransporteHistorico", true, null, colNames, colModel, url, postData, "idDetalleUnidadSupervisada", "Informes Tecnico Transporte", null,"numTrazabilidad");
		
		grid.jqGrid('setGridParam',{ 
			subGridBeforeExpand: function(pID, id){
				grid.resetSelection();
				$("#gridInformeTecnicoTransporteHistorico .ui-state-hover").removeClass("ui-state-hover");
	        }
		} );
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path + "/trazabilidadInformeTecnicoTransporte";
					var postData = {loadonce:true, idDetalleUnidadSupervisada:row_id};
					
					var subgrid_table_id, pager_id;
					subgrid_table_id = subgrid_id+"_tcc";
//					var resultadoBusqueda;
//					var urlCountTrazabilidad = baseURL + path +"/countInformeTecnicoTransporteTrazabilidad";
//					var parametros = { "idInformeTecnicoTransporte" : row_id };
//					resultadoBusqueda = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
//					if(resultadoBusqueda.total > 0){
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
		observerGrid.register("gridInformeTecnicoTransporteHistorico",grid,"resetSelection");
	}
	
	function eliminarDatosTecnicosTransporteHistorico(){
		$("#fieldSetDatosTecnicosTransporteHistorico").parent().remove();
	}
	
	// Public API
	return {
		initDatosTecnicosTransporteTrazabilidad:initDatosTecnicosTransporteTrazabilidad,
		eliminarDatosTecnicosTransporteHistorico:eliminarDatosTecnicosTransporteHistorico
	};
	
})();


$(function(){
	moduloDatosTecnicosTransporteTrazabilidad.initDatosTecnicosTransporteTrazabilidad();
});