//var baseURL="/siguoweb/";

$(function(){	
	//$('.panel').puipanel();
	//$('.comboBox').puidropdown();	
	panelBusqueda();
	botonLimpiar();
//	botonCrear();
});

function botonErick(selector){
	$(selector).addClass("button_1");
}

function limpiar(){
	$("#nombre").val("");
}

//function botonCrear(){
//	$('#btnNuevo').puibutton({		
//		icon: 'ui-icon-document',
//        click: function(){
//        	crear();
//        }
//    });
//}

function botonLimpiar(){
	$('#btnLimpiar').click(function(){
		limpiar();
	});
}

function panelBusqueda(){	
	$('#btnBusquedaNormal').click(function(){
    		procesarGrid();
    });
}

function accion(id){
	var detalle="<img src=\""+baseURL+"images/buscar.gif\" onclick=\"redir('"+baseURL+"pages/mantenimiento/region/viewRegion2?idRegion="+id+"');\" style=\"cursor: pointer;\" alt=\"detalle\"/>";
	var editar="<img src=\""+baseURL+"images/editar.gif\" onclick=\"redir('"+baseURL+"pages/mantenimiento/region/editRegion2?idRegion="+id+"')\" style=\"cursor: pointer;\" alt=\"editar\"/>";
	var distrito="<img src=\""+baseURL+"images/file.gif\" onclick=\"redir('"+baseURL+"pages/mantenimiento/region/editDistritosRegion2?editDistritosRegion="+id+"')\" style=\"cursor: pointer;\" alt=\"distritos\"/>";
	return detalle+editar+distrito;
}

function procesarGrid(){	
	$("#gridContenedor").html("");
	var grid = $("<table>", {
        "id" : "grid"
    });
    var pager = $("<div>", {
        "id" : "paginacion"
    });
    $("#gridContenedor").append(grid).append(pager);    
    var nombres = ['NOMBRE','ACTIVO',''];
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
	  },
	  {
    	name : "id",
        width : 100,
        sortable : false,
        align : "center",
        formatter: accion
	  },	  	  
    ];
    
    postData = {
    	nombre : $("#nombre").val()		
	};
    
    grid.jqGrid({
        url: baseURL + "pages/mantenimiento/region/find",
		datatype: "json",
		postData: postData,
		rownumbers : true,
        hidegrid : false,
        rowNum : 10,
        pager : "#paginacion",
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
//        	$('#linkVerRegion').attr('href', baseURL + 'pages/mantenimiento/region/viewRegion?idRegion='+rowid);
//        	$('#linkEditarRegion').attr('href', baseURL + 'pages/mantenimiento/region/editRegion?idRegion='+rowid);
//        	$('#linkEditarDistritosRegion').attr('href', baseURL + 'pages/mantenimiento/region/editDistritosRegion?idRegion='+rowid);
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
//			$('#contextMenu').parent().remove();
//			$('#divContextMenu').html("<ul id='contextMenu'>"
//					+"<li> <a id='linkVerRegion' data-icon='ui-icon-search' title='Ver Region'></a> </li>"
//        			+"<li> <a id='linkEditarRegion' data-icon='ui-icon-pencil' title='Editar Region'></a></li>"
//        			+"<li> <a id='linkEditarDistritosRegion' data-icon='ui-icon-pencil' title='Editar Distritos por Region'></a></li>"//        			
//        		+"</ul>");
//			$('#contextMenu').puicontextmenu({  
//		    	   target:$('#grid')  
//		    });
		}          
    });	
}

//
//jQuery.extend($.fn.fmatter , {
//    currencyFmatterVer : function(cellvalue, options, rowdata) {
//     var consulta;          
//     consulta="<img src=\""+baseURL+"images/buscar.gif\"  onclick=\"window.location.assign('/unidadOperativa/pages/consultaController/verDetalle?idUnidadOperativa="+rowdata.unidadOperativa+"')\"  style=\"cursor: pointer;\" title=\"Ver detalles\"/>";     
//     return consulta;
//    }
//});


//
//function detalle(id){	
//	var URL = baseURL + "pages/mantenimiento/unidadMedida/detalle/"+id;
//	$.get(URL,function(data){
//		$('#dialogDetalleUnidadMedida').html(data);		
//		$("#dialogDetalleUnidadMedida").dialog({
//			title: "Detalle Unidad de Medida",
//	        resizable: false,
//	        closable: false,
//	        draggable: true,
//	        autoOpen: true,
//	        width:'auto',	              
//	        modal: true,
//	        buttons: {
//	            		//"Aceptar":  function(){
//					    //           		$(this).dialog("close");	               
//							           /* jQuery("#grid").jqGrid('saveRow',cl, checksave);
//							             verEditar(cl);
//							              estaEditandose=0;
//							                procesarGrid();  
//						                 */
//	            					//},
//	            		"Salir": function(){
//	            						$(this).dialog("close");
//	            						//cancelar(cl);
//	            				}
//	        		 }
//	    });
//	});		
//}

//function editar(id){	
//	var URL = baseURL + "pages/mantenimiento/unidadMedida/editar/"+id;
//	$.get(URL,function(data){
//		$('#dialogUnidadMedida').html(data);		
//		$("#dialogUnidadMedida").dialog({	
//			title: "Editar Unidad de Medida",
//	        resizable: false,	       
//	        draggable: true,
//	        autoOpen: true,
//	        width:'auto',	              
//	        modal: true,
//	        buttons: {
//	            		"Aceptar":  function(){
//					               		$(this).dialog("close");	               
//							           /* jQuery("#grid").jqGrid('saveRow',cl, checksave);
//							             verEditar(cl);
//							              estaEditandose=0;
//							                procesarGrid();  
//						                 */
//	            					},
//	            		"Cancelar": function(){
//	            						$(this).dialog("close");
//	            						//cancelar(cl);
//	            					}
//	        		 }
//	    });
//	});		
//}
//
//function crear(){	
//	var URL = baseURL + "pages/mantenimiento/unidadMedida/crear";
//	$.get(URL,function(data){
//		$('#dialogUnidadMedida').html(data);		
//		$("#dialogUnidadMedida").dialog({
//			title: "Nueva Unidad de Medida",
//	        resizable: false,	        
//	        draggable: true,
//	        autoOpen: true,
//	        width:'auto',	              
//	        modal: true,
//	        buttons: {
//	            		"Aceptar":  function(){
//					               		$(this).dialog("close");	               
//							           /* jQuery("#grid").jqGrid('saveRow',cl, checksave);
//							             verEditar(cl);
//							              estaEditandose=0;
//							                procesarGrid();  
//						                 */
//	            					},
//	            		"Cancelar": function(){
//	            						$(this).dialog("close");
//	            						//cancelar(cl);
//	            					}
//	        		 }
//	    });
//	});		
//}

