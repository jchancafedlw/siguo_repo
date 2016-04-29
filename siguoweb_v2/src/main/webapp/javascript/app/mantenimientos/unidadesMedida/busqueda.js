var busquedaUnidadMedida = ( function(){
	//public methods
	
	function limpiar(){
		$("#siguoUniMedSearch_form input[type=text]").each(function( index ) {
			  $(this).val("");
		});
	}
	
	function botonCrear(){
//		$('#dialogCrearUnidadMedida').dialog({
//			resizable: false,
//	        draggable: false,
//	        autoOpen: false,
//	        height: "auto",
//			width: "auto",
//	        dialogClass: 'dialogNuevo',
//	        modal: true	        
//	    });
			
		$("#dialogCrearButton").click(function(){				
			crearUnidadMedida();				
			return false;
		});
	}	
	
	function botonLimpiar(){
		$('#siguoUniMedSearch_form #btnLimpiar').click(function(){
			limpiar();
		});
	}
	
	function panelBusqueda(){	
		$('#siguoUniMedSearch_form #btnBusquedaNormal').click(function(){
			procesarGrid();
			return false;
		});
	}
	
	function procesarGrid(){	
		$("#gridContenedor").html("");
		var grid = $("<table>", { "id" : "gridUnidadMedida" });
	    var pager = $("<div>", {"id" : "paginacionUnidadMedida" });
	    $("#gridContenedor").append(grid).append(pager);    
	    var nombres = [ 'CODIGO','NOMBRE CORTO', 'NOMBRE LARGO', 'ACTIVO'];
	    var columnas = [ 
	      {
	        name : "codigo",
	        width : 50,
	        sortable : false,
	        hidden: false,
	        align : "center"
	      },
	      {
		    name : "nombreCorto",
		    width : 100,
		    sortable : false,
		    align : "center"
		  },
		  {
	    	name : "nombreLargo",
	        width : 250,
	        sortable : false,
	        align : "center"
		  }, 
		  {
	    	name : "activo",
	        width : 100,
	        sortable : false,
	        align : "center"
		  }
	    ];
	    
//	    postData = $("#siguoUniMedSearch_form").serialize();
	    postData = {
	    	codigo: $("#siguoUniMedSearch_form #codigo").val(),
	    	nombreCorto: $("#siguoUniMedSearch_form #nombreCorto").val(),
	    	nombreLargo: $("#siguoUniMedSearch_form #nombreLargo").val()
	    };
	    
	    grid.jqGrid({    	
	        url: baseURL + "pages/mantenimiento/unidadMedida/find",
			datatype: "json",
			postData: postData,
			rownumbers : true,
	        hidegrid : false,
	        rowNum : 10,
	        pager : "#paginacionUnidadMedida",
//	        toppager: true,
//	        toppagerOnly: true,	        
	        emptyrecords : "No se encontraron resultados",
	        loadtext : "Cargando",
	        colNames : nombres,
	        colModel : columnas,
	        height: "auto",
	        scrollOffset: 0,
	        viewrecords : true,
	        caption : "Unidades de Medida",
	        autowidth: true,
	        rowattr: function (row) {
	            if (row.activo === "NO") {
	            	return {"class": "disabled-row"};
	            } 
	        },
	        onSelectRow: function(rowid, status) {
	            grid.resetSelection();
	        },
	        onRightClickRow: function(rowid, iRow, iCol, e){
//	        	$('#linkVerUnidadMedida').attr('href', baseURL + 'pages/mantenimiento/unidadMedida/viewUnidadMedida?idUnidad='+rowid);
	        	$("#linkEditarUnidadMedida").attr('onClick', "busquedaUnidadMedida.editarUnidadMedida("+rowid+")");
	        	
//	        	$('#linkEditarUnidadMedida').attr('href',  baseURL + 'pages/mantenimiento/unidadMedida/editUnidadMedida?idUnidad='+rowid);
//	        	$('#linkEliminarUnidadMedida').attr('href', baseURL + 'pages/mantenimiento/localidad/editLocalidad?idLocalidad='+rowid);
	        },
	        jsonReader : {
	            root : "filas", //la lista de registros a mostrar en el grid
	            page : "pagina", //la pagina actual
	            total : "total", //total de paginas
	            records : "registros", //numero total de registros
	            repeatitems : false,
	            id : "id"
	        },        
			loadComplete: function(data){
				$('#contextMenuUnidadMedida').parent().remove();
				$('#divContextMenu').html(
										 "<ul id='contextMenuUnidadMedida'>"
											+"<li> <a id='linkVerUnidadMedida' data-icon='ui-icon-search' title='Ver Unidad Medida'>Ver</a> </li>"
						        			+"<li> <a id='linkEditarUnidadMedida' data-icon='ui-icon-pencil' title='Editar Unidad Medida'>Editar</a></li>"        			
						        		 +"</ul>");
				$('#contextMenuUnidadMedida').puicontextmenu({  
			    	   target:$('#gridUnidadMedida')  
			    });
			}          
	    });	
	}	
	function editarUnidadMedida(index){
		var URL = baseURL + "pages/mantenimiento/unidadMedida/editUnidadMedida?idUnidad="+index;
		$.get(URL,{ index: index },function(data){
		    $("#editContainer").html(data);
		});
	}
	function crearUnidadMedida(){
		var URL = baseURL + "pages/mantenimiento/unidadMedida/create";
		$.get(URL,{ index: 0 },function(data){
		    $("#createContainer").html(data);
		});
	}
	return {
		panelBusqueda: panelBusqueda,
		botonLimpiar: botonLimpiar,
		botonCrear: botonCrear,
		procesarGrid: procesarGrid,
		editarUnidadMedida: editarUnidadMedida
	};		
})();

$(function(){		
	busquedaUnidadMedida.panelBusqueda();
	busquedaUnidadMedida.botonLimpiar();
	busquedaUnidadMedida.botonCrear();
	busquedaUnidadMedida.procesarGrid();		
});





