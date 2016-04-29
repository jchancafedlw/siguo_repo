var ns_region_buscar = SIGUO.createNS("SIGUO.REGION.BUSCAR");

ns_region_buscar.limpiar = function (){
	$("#siguoRegSearch_form input[type=text]").each(function( index ) {
		  $(this).val("");
	});
};

ns_region_buscar.botonLimpiar = function(){
	$('#siguoRegSearch_btnLimpiar').click(function(){
		ns_region_buscar.limpiar();
	});
};

ns_region_buscar.panelBusqueda = function(){	
	$('#siguoRegSearch_btnBusquedaNormal').click(function(){
		ns_region_buscar.procesarGrid();
	});
};


ns_region_buscar.procesarGrid= function(){	
	$("#siguoRegSearch_gridContenedor").html("");
	var grid = $("<table>", {
        "id" : "siguoRegSearch_grid"
    });
    var pager = $("<div>", {
        "id" : "siguoRegSearch_paginacion"
    });
    $("#siguoRegSearch_gridContenedor").append(grid).append(pager);    
    var nombres = ['NOMBRE','ACTIVO'];
    var columnas = [              
      {
        name : "nombre",
        width : 200,
        sortable : false,
        hidden: false,
        align : "center"
      }, 
	  {
    	name : "activo",
        width : 100,
        sortable : false,
        align : "center"
	  }
    ];
    
    postData = {
    	nombre : $("#siguoRegSearch_nombre").val()		
	};
    
    grid.jqGrid({
        url: baseURL + "pages/mantenimiento/region/find",
		datatype: "json",
		postData: postData,
		rownumbers : true,
        hidegrid : false,
        rowNum : 10,
        pager : "#siguoRegSearch_paginacion",
        toppager: true,
        toppagerOnly: true,
        emptyrecords : "No se encontraron resultados",
        loadtext : "Cargando",
        colNames : nombres,
        colModel : columnas,
        height: 200,
        scrollOffset: 0,
        viewrecords : true,
        caption : "",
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
        	$('#siguoRegSearch_linkVerRegion').attr('href', baseURL + 'pages/mantenimiento/region/viewRegion?idRegion='+rowid);
        	$('#siguoRegSearch_linkEditarRegion').attr('href', baseURL + 'pages/mantenimiento/region/editRegion?idRegion='+rowid);
        	$('#siguoRegSearch_linkEditarDistritosRegion').attr('href', baseURL + 'pages/mantenimiento/region/editDistritosRegion?idRegion='+rowid);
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
			$('#siguoRegSearch_contextMenu').parent().remove();
			$('#siguoRegSearch_divContextMenu').html("<ul id='siguoRegSearch_contextMenu'>"
					+"<li> <a id='siguoRegSearch_linkVerRegion' data-icon='ui-icon-search' title='Ver Region'></a> </li>"
        			+"<li> <a id='siguoRegSearch_linkEditarRegion' data-icon='ui-icon-pencil' title='Editar Region'></a></li>"
        			+"<li> <a id='siguoRegSearch_linkEditarDistritosRegion' data-icon='ui-icon-pencil' title='Editar Distritos por Region'></a></li>"        			
        		+"</ul>");
			$('#siguoRegSearch_contextMenu').puicontextmenu({  
		    	   target:$('#siguoRegSearch_grid')  
		    });
		}          
    });	
};

ns_region_buscar.botonCrear = function(){
	$('#siguoUniMedSearch_dialogCrearRegion').dialog({
		resizable: false,
        draggable: false,
        autoOpen: false,
        height: 220,
        width: 700,
        dialogClass: 'dialog',
        modal: true       
    });
		
	$("#siguoRegSearch_dialogCrearButton").click(function(){				
		$("#siguoUniMedSearch_dialogCrearRegion").dialog("open");		
		return false;
	});
};

$(function(){		
	ns_region_buscar.panelBusqueda();
	ns_region_buscar.botonLimpiar();
	ns_region_buscar.botonCrear();		
});

	
	


