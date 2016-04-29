//var baseURL="/siguoweb/";

$(function(){	
	$('.panel').puipanel();
	$('.comboBox').puidropdown();	
	panelBusqueda();	
	botonCrear();
});

function botonCrear(){
	$('#btnNuevo').puibutton({		
		icon: 'ui-icon-document',
        click: function(){
        	crear();
        }
    });
}

function panelBusqueda(){	
	$('#btnBusquedaNormal').puibutton({		
        icon: 'ui-icon-search',
        click: function(){
    		procesarGrid();
        }
    });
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
    var nombres = [ 'CODIGO','NOMBRE CORTO', 'NOMBRE LARGO', 'TIPO', 'GRUPO','ACTIVO', ' '];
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
        width : 150,
        sortable : false,
        align : "center"
	  }, 
	  {
	    	name : "tipo",
	        width : 60,
	        sortable : false,
	        align : "center"
	  }, 
	  {
	    	name : "grupo",
	        width : 60,
	        sortable : false,
	        align : "center"
	  }, 
	  {
	    	name : "activo",
	        width : 100,
	        sortable : false,
	        align : "center",
	        formatter: estadoActivo
	  },
	  {
			name : "codigo",
			width : 20,
			sortable : false,
			align : "center",
			formatter: accion
	  }
    ];
    grid.jqGrid({
        url: baseURL + "pages/mantenimiento/producto/find",
		datatype: "json",
		postData: {
			nombreCorto: $("#txtNombreCorto").val()	,
			nombreLargo: $("#txtNombreLargo").val()
		},
		rownumbers : true,
        hidegrid : false,
        rowNum : 10,
        pager : "#paginacion",
        emptyrecords : "No se encontraron resultados",
        loadtext : "Cargando",
        colNames : nombres,
        colModel : columnas,
        height: 200,
        viewrecords : true,
        caption : "Listado",
        autowidth: true,
        jsonReader : {
            root : "filas", //la lista de registros a mostrar en el grid
            page : "pagina", //la pagina actual
            total : "total", //total de paginas
            records : "registros", //numero total de registros
            repeatitems : false,
            id : "id"
        },        
		loadComplete: function(data){
		}          
    });	
}

function estadoActivo(activo){
	/*if(activo=="SI")
		return "SI";
		//return "<input type=\"radio\" value=\"Water\" checked=\"checked\" />";
	else
		return "<input type=\"radio\" value=\"Water\" />";*/
	return activo;
}

function accion(id){
	var detalle="<img src=\""+baseURL+"images/buscar.gif\" onclick=\"detalle("+id+");\" style=\"cursor: pointer;\" alt=\"detalle\"/>";
	var editar="<img src=\""+baseURL+"images/editar.gif\" onclick=\"editar("+id+");\" style=\"cursor: pointer;\" alt=\"editar\"/>";
	return editar+detalle;
}


jQuery.extend($.fn.fmatter , {
    currencyFmatterVer : function(cellvalue, options, rowdata) {
     var consulta;
          
            consulta="<img src=\""+baseURL+"images/buscar.gif\"  onclick=\"window.location.assign('/unidadOperativa/pages/consultaController/verDetalle?idUnidadOperativa="+rowdata.unidadOperativa+"')\"  style=\"cursor: pointer;\" title=\"Ver detalles\"/>";
     
        return consulta;
    }
});



function detalle(id){	
	var URL = baseURL + "pages/mantenimiento/producto/detalle/"+id;
	$.get(URL,function(data){
		$('#dialogDetalleProducto').html(data);		
		$("#dialogDetalleProducto").dialog({
			title: "Detalle Producto",
	        resizable: false,
	        closable: false,
	        draggable: true,
	        autoOpen: true,
	        width:'auto',	              
	        modal: true,
	        buttons: {
	            		//"Aceptar":  function(){
					    //           		$(this).dialog("close");	               
							           /* jQuery("#grid").jqGrid('saveRow',cl, checksave);
							             verEditar(cl);
							              estaEditandose=0;
							                procesarGrid();  
						                 */
	            					//},
	            		"Salir": function(){
	            						$(this).dialog("close");
	            						//cancelar(cl);
	            				}
	        		 }
	    });
	});		
}

function editar(id){	
	var URL = baseURL + "pages/mantenimiento/producto/editar/"+id;
	$.get(URL,function(data){
		$('#dialogProducto').html(data);		
		$("#dialogProducto").dialog({	
			title: "Editar Producto",
	        resizable: false,	       
	        draggable: true,
	        autoOpen: true,
	        width:'auto',	              
	        modal: true,
	        buttons: {
	            		"Aceptar":  function(){
					               		$(this).dialog("close");	               
							           /* jQuery("#grid").jqGrid('saveRow',cl, checksave);
							             verEditar(cl);
							              estaEditandose=0;
							                procesarGrid();  
						                 */
	            					},
	            		"Cancelar": function(){
	            						$(this).dialog("close");
	            						//cancelar(cl);
	            					}
	        		 }
	    });
	});		
}

function crear(){	
	var URL = baseURL + "pages/mantenimiento/producto/crear";
	$.get(URL,function(data){
		$('#dialogProducto').html(data);		
		$("#dialogProducto").dialog({
			title: "Nuevo Producto",
	        resizable: false,	        
	        draggable: true,
	        autoOpen: true,
	        width:'auto',	              
	        modal: true,
	        buttons: {
	            		"Aceptar":  function(){
					               		$(this).dialog("close");	               
							           /* jQuery("#grid").jqGrid('saveRow',cl, checksave);
							             verEditar(cl);
							              estaEditandose=0;
							                procesarGrid();  
						                 */
	            					},
	            		"Cancelar": function(){
	            						$(this).dialog("close");
	            						//cancelar(cl);
	            					}
	        		 }
	    });
	});		
}

