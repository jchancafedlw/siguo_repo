var moduloPlacaTrazabilidad = ( function(){
	// Private variables / properties	
//	var mensajeValoresNoEncontrados = "No se ha registrado cambios";
	var path = "pages/placaTrazabilidad";
	
	var observerGrid = new ObserverObject();
	
	var colNamesTrazabilidad = ['Id','Tipo de Modificación','Dato Anterior','Dato Actual','Fecha de Modificación','Usuario Modificador'];
	var colModelTrazabilidad = [
		{name:"index", width:10, sortable:false, hidden:true, align:"left"},
		{name:"tipoCambio", width : 200, sortable : false, hidden:false, align:"left"},
		{name:"datoAnterior", width : 100, sortable : false, hidden:false, align:"left", formatter: formatoPrincipal },
		{name:"datoActual", width : 100, sortable : false, hidden:false, align:"left", formatter: formatoPrincipal},
		{name:"fechaModificacion", width : 80, sortable : false, hidden:false, align:"left", formatter: fechaHora},
		{name:"usuarioModificador", width:80, sortable:false, hidden:false, align:"left"}
	];
	
	function formatoPrincipal(data){
	    if(data == 1){
	          return "Placa Principal";
	    }else{
	          return "Placa Normal";
	    }
	}
	
	function initPlacaTrazabilidad(){
		procesarGridPlacaTrazabilidad();
		
		$('#fieldSetPlacaHistorico').puifieldset({  
		    toggleable: true  
		});
	}
	
	function procesarGridPlacaTrazabilidad(){
		var colNames = ['Id','Tipo Placa','Numero Placa','Fecha Creación','Usuario Creador','num Trazabilidad'];
		var colModel = [
		    {name:"idPlaca", width:10, sortable:false, hidden:true, align:"rigth" },
		    {name:"tipoPlaca.descripcion", width:250, sortable:false, hidden:false, align:"rigth" },
		    {name:"numeroPlaca", width:120, sortable:false, hidden:false, align:"rigth"},
		    {name:"fechaCreacion", width:100, sortable:false, hidden:false, align:"rigth", formatter: fechaHora },
		    {name:"usuarioCreacion", width:80, sortable:false, hidden:false, align:"left"},
		    {name:"numTrazabilidad", width:80, sortable:false, hidden:true, align:"left"}
		];
		
		var url = baseURL + path + "/findPlaca";
		var postData = {loadonce:true, subGrid:true, rownumbers:true};
		var grid = jqgridRemote("gridPlacaHistorico", true, null, colNames, colModel, url, postData, "idPlaca", "Placas", null,"numTrazabilidad");
		
		grid.jqGrid('setGridParam',{ 
			subGridBeforeExpand: function(pID, id){
				grid.resetSelection();
				$("#gridPlacaHistorico .ui-state-hover").removeClass("ui-state-hover");
	        }
		} );
		grid.jqGrid('setGridParam', 
				{ subGridRowExpanded: function(subgrid_id, row_id){
					
					var url = baseURL + path + "/trazabilidadPlaca";
					var postData = {loadonce:true,idPlaca:row_id};
					
					var subgrid_table_id;
					subgrid_table_id = subgrid_id+"_t";
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//					var resultadoBusqueda;
//					var urlCountTrazabilidad = baseURL + path +"/countPlacaTrazabilidad";
//					var parametros = { "idPlaca" : row_id };
//					resultadoBusqueda = consultaAjax(urlCountTrazabilidad, parametros, "json", false);
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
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
		observerGrid.register("gridPlacaHistorico",grid,"resetSelection");
	}

	function eliminarPlacaHistorico(){
		$("#fieldSetPlacaHistorico").parent().remove();
	}

	// Public API
	return {
		initPlacaTrazabilidad:initPlacaTrazabilidad,
		eliminarPlacaHistorico:eliminarPlacaHistorico
	};
	
})();


$(function(){
	moduloPlacaTrazabilidad.initPlacaTrazabilidad();
});