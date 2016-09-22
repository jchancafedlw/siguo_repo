var mantenimientoBombas = (function(){
	
	
	function fieldsetBombas(){
		
		procesarGridBombas();
	}
	
	function verBomba(index){
		
	}
	
	function editarBomba(index){
		
	}
	
	
	function procesarGridBombas(){
		var colNames = ['Bomba Nro','Tipo Bomba','Caudal Nominal','Presion Nominal','Tipo de Motor','Potencia de Motor','Velocidad de Motor(RPM)'];
		var colModel = [
		                {
		                	name : "numeroBomba",
		    		    	width : 150,
		    		    	sortable : false,
		    		    	hidden: false,
		    		    	align : "center"
		                },
		                {
		                	name : "tipoBomba",
		    		    	width : 150,
		    		    	sortable : false,
		    		    	hidden: false,
		    		    	align : "center"
		                },
		                {
		                	name : "caudalNominal",
		    		    	width : 150,
		    		    	sortable : false,
		    		    	hidden: false,
		    		    	align : "center"
		                },
		                {
		                	name : "presionNominal",
		    		    	width : 150,
		    		    	sortable : false,
		    		    	hidden: false,
		    		    	align : "center"
		                },
		                {
		                	name : "tipoMotor",
		    		    	width : 150,
		    		    	sortable : false,
		    		    	hidden: false,
		    		    	align : "center"
		                },
		                {
		                	name : "potenciaMotor",
		    		    	width : 150,
		    		    	sortable : false,
		    		    	hidden: false,
		    		    	align : "center"
		                },
		                {
		                	name : "velocidadMotor",
		    		    	width : 150,
		    		    	sortable : false,
		    		    	hidden: false,
		    		    	align : "center"
		                },
		             ];
		
		var url = baseURL + "pages/unidadSupervisada/SistemaContraIncendiosxBombasIncendio/findBombas";
		
		var grid = jqgridRemote("gridBombas", false, null, colNames, colModel, url, null, "idBomba", "", null);
		grid.jqGrid('setGridParam',
				{ onRightClickRow: function(rowid, iRow, iCol, e){ 
					var page = grid.getGridParam('page');
		        	var rows = grid.getGridParam('rowNum');
		        	var index = ((page-1)*rows) + iRow - 1;
		        /*
		        	$("#linkVerBomba").attr('onClick', "mantenimientoPlacas.verBomba("+index+")");
		        	$('#linkEditarBomba').attr('onClick', "mantenimientoPlacas.editarBomba("+index+")");
		        	$('#linkEliminarBomba').attr('onClick', "mantenimientoPlacas.eliminarBomba("+index+")");
				*/
				} } );
				 	
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}
		        } 
			} 
		);
		$('#divContextMenuBombas').puicontextmenu({  
	    	   target:$('#gridBombas')  
	    });		
	 }
	
	
	
	$(function(){
		//Placa
		mantenimientoBombas.fieldsetBombas();
		
	});
	
	
	
})();