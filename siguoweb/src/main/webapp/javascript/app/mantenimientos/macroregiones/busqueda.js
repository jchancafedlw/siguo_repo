var ns_macroregion_buscar = SIGUO.createNS("SIGUO.MACROREGION.BUSCAR");

ns_macroregion_buscar.limpiar = function(){
	$("#siguoMacRegSearch_form input[type=text]").each(function( index ) {
		  $(this).val("");
	});
};

ns_macroregion_buscar.botonLimpiar = function(){
	$('#siguoMacRegSearch_btnLimpiar').click(function(){
		ns_macroregion_buscar.limpiar();
	});
};

ns_macroregion_buscar.panelBusqueda = function(){	
	$('#siguoMacRegSearch_btnBusquedaNormal').click(function(){
		ns_macroregion_buscar.procesarGrid();
    });
};

ns_macroregion_buscar.botonCrear = function(){
	$('#siguoMacRegSearch_dialogCrearMacroregion').dialog({
		resizable: false,
        draggable: false,
        autoOpen: false,
        width: "auto",
        dialogClass: 'dialog',
        modal: true
    });
		
	$("#siguoMacRegSearch_btnNuevo").click(function(){				
		$("#siguoMacRegSearch_dialogCrearMacroregion").dialog("open");		
		return false;
	});
};

ns_macroregion_buscar.edicion = function(id){
	$( "#siguoMacRegSearch_dialogEditarMacroregion" ).load( baseURL + 'pages/mantenimiento/macroregion/editMacroRegion?idMacroRegion='+rowid+" #siguoMacRefEdit_edit_block", function() {
		  alert("contenido cargado");
	});
};

ns_macroregion_buscar.procesarGrid= function(){	
	$("#siguoMacRegSearch_gridContenedor").html("");
	var grid = $("<table>", {
        "id" : "siguoMacRegSearch_grid"
    });
    var pager = $("<div>", {
        "id" : "siguoMacRegSearch_paginacion"
    });
    $("#siguoMacRegSearch_gridContenedor").append(grid).append(pager);    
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
    	nombre : $("#siguoMacRegSearch_nombre").val()		
	};
    
    grid.jqGrid({
        url: baseURL + "pages/mantenimiento/macroregion/find",
		datatype: "json",
		postData: postData,
		rownumbers : true,
        hidegrid : false,
        rowNum : 10,
        pager : "#siguoMacRegSearch_paginacion",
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
        	//$('#siguoMacRegSearch_linkVerMacroRegion').attr('href', baseURL + 'pages/mantenimiento/macroregion/viewMacroRegion?idMacroRegion='+rowid);
        	//$('#siguoMacRegSearch_linkEditarMacroRegion').attr('href', baseURL + 'pages/mantenimiento/macroregion/editMacroRegion?idMacroRegion='+rowid);
        	$('#siguoMacRegSearch_linkVerMacroRegion').click(function(){        		
        		return false;
        	});
        	$('#siguoMacRegSearch_linkEditarMacroRegion').click(function(){
        		ns_macroregion_buscar.edicion(rowid);
        		return false;
        	});
        },
        jsonReader : {
            root : "filas", //la lista de registros a mostrar en el grid
            page : "pagina", //la pagina actual
            total : "total", //total de paginas
            records : "registros", //numero total de registros
            repeatitems : false,
            id : "idMacroRegion"
        },        
		loadComplete: function(data){
			$('#siguoMacRegSearch_contextMenu').parent().remove();
			$('#siguoMacRegSearch_divContextMenu').html("<ul id='siguoMacRegSearch_contextMenu'>"
					+"<li> <a id='siguoMacRegSearch_linkVerMacroRegion' data-icon='ui-icon-search' title='Ver Macroregion'></a> </li>"
        			+"<li> <a id='siguoMacRegSearch_linkEditarMacroRegion' data-icon='ui-icon-pencil' title='Editar Macroregion'></a></li>"        			
        		+"</ul>");
			$('#siguoMacRegSearch_contextMenu').puicontextmenu({  
		    	   target:$('#siguoMacRegSearch_grid')  
		    });
		}          
    });	
};



$(function(){		
	ns_macroregion_buscar.panelBusqueda();
	ns_macroregion_buscar.botonLimpiar();
	ns_macroregion_buscar.botonCrear();
	ns_macroregion_buscar.procesarGrid();
});




