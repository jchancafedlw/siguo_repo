//var baseURL="/siguoweb/";

$(function(){					
//	$('#btnEditarRegion').click(function() {
//		var mensaje = validarRegion();
//		if (mensaje == ""){
//    		mostrarDialogConfirmacion("¿Esta seguro de editar la región?");
//		}else{
//			mensajeGrowl("error", mensaje, "");
//		}
//	});	
	dialogConfirmacion();	
	accionCombos();	
	btnRegresar();
	agregarDistritos();
	eliminarDistritos();
	procesarGridDistritos();
});

function eliminarDistritos(){
	$("#btnEliminarDistrito").click(function(){
		$("#comando").val("eliminar");
		var mensaje = validarEliminarDistritos();
		if (mensaje == ""){
    		mostrarDialogConfirmacion("¿Esta seguro de eliminar los distritos a la región?");
		}else{
			mensajeGrowl("error", mensaje, "");
		}
		return false;
	});
}

function validarEliminarDistritos(){	
	var grid = $("#gridDistritos");
	select = grid.jqGrid('getGridParam','selarrrow');
	if(select.length==0){
		return "Debe seleccionar al menos una fila";
	}	
	return "";
}


function agregarDistritos(){
	$("#btnAgregarDistrito2").click(function(){
		$("#comando").val("agregar");
		var mensaje = validarAgregarDistritos();
		if (mensaje == ""){
    		mostrarDialogConfirmacion("¿Esta seguro de agregar los distritos a la región?");
		}else{
			mensajeGrowl("error", mensaje, "");
		}
		return false;
	});
}

function validarAgregarDistritos(){
	var comboDepartamento = $("#cmbDepartamentos").val();	
	if (comboDepartamento == ""){
		return "Debe seleccionar un departamento";
	}	
	return "";
}


function btnRegresar(){
	$("#btnBusquedaRegion").click(function(){
		redir(baseURL  + "pages/mantenimiento/region/list");
	});
}


function validarDistrito(){
	var nombre = $("#nombre").val(); 
	var jefe = $("#jefe").val();
	var correoJefe = $("#correoJefe").val();	
	if (nombre == ""){
		return "Debe ingresar un nombre";
	}
	if (jefe == ""){
		return "Debe ingresar un nombre de jefe";
	}
	if (correoJefe == ""){
		return "Debe ingresar un correo de jefe";
	}
	return "";
}

function dialogConfirmacion(){
	$('#dialogConfirmacion').dialog({
		resizable: false,
        draggable: false,
        autoOpen: false,
        height: "auto",
        minHeight:20,
        maxWidth: 500, 
        dialogClass: 'dialog' ,
        modal: true
    });
	$('#btnConfirmacionSi').click(function(){
			$("#dialogConfirmacion").dialog("close");
			var comando = $("#comando").val();
			if(comando==="agregar"){
				$.post(baseURL  + "pages/mantenimiento/region/agregarUbigeosEnRegion", $("#formDistritos").serialize(), function(data) {
					if (data.resultado === 0) {				
						mensajeGrowl("info", "Registro ingresado correctamente", "");
						procesarGridDistritos();
					} else {
						mensajeGrowl("error", "Error", data.mensaje);
					}
				}); 
			}else if(comando==="eliminar"){
				var $data = "idRegion="+$("#idRegion").val();
				var grid = $("#gridDistritos");
				select = grid.jqGrid('getGridParam','selarrrow');				
				$.each(select, function( index, value ) {
					$data += "&listaDistritos["+index+"].codigoDepartamento="+value.substring(0,2);
					$data += "&listaDistritos["+index+"].codigoProvincia="+value.substring(2,4);
					$data += "&listaDistritos["+index+"].codigoDistrito="+value.substring(4,6);
				});				
				$.post(baseURL  + "pages/mantenimiento/region/eliminarUbigeosEnRegion", $data, function(data) {
					if (data.resultado === 0) {				
						mensajeGrowl("info", "Registro ingresado correctamente", "");
						procesarGridDistritos();
					} else {
						mensajeGrowl("error", "Error", data.mensaje);
					}
				}); 
			}					
	});
	$('#btnConfirmacionNo').click(function(){
		$("#dialogConfirmacion").dialog("close");
		return false;
	});
}

function mostrarDialogConfirmacion(mensajeDialog){
	$("#mensaje").html(mensajeDialog);
	$("#dialogConfirmacion").dialog("open");
}


function accionCombos(){
	$('#cmbDepartamentos').change(
		function() {
			$.getJSON(baseURL + "pages/mantenimiento/region/findProvincias", {
				codigoDepartamento : $(this).val(),
				ajax : 'true'
			}, function(data) {
				var html = '<option value="">--Seleccione--</option>';
				var len = data.length;
				for ( var i = 0; i < len; i++) {
					html += '<option value="' + data[i].codigoProvincia + '">'
							+ data[i].descripcion + '</option>';
				}
				html += '</option>';
				$('#cmbProvincias').html(html);
				html = '<option value="">--Seleccione--</option>';
				$('#cmbDistritos').html(html);
			});
	});
	$('#cmbProvincias').change(
		function() {
			$.getJSON(baseURL + "pages/mantenimiento/region/findDistritos", {
				codigoDepartamento : $("#cmbDepartamentos").val(),
				codigoProvincia : $(this).val(),
				ajax : 'true'
			}, function(data) {
				var html = '<option value="">--Seleccione--</option>';
				var len = data.length;
				for ( var i = 0; i < len; i++) {
					html += '<option value="' + data[i].codigoDistrito + '">'
							+ data[i].descripcion + '</option>';
				}
				html += '</option>';
				$('#cmbDistritos').html(html);
			});
	});
}

//id
//var nombres = ['NOMBRE','ACTIVO'];
/*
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
 * */
//function procesarGridGeneric(grupoGrid,idGridContenedor,nombres,columnas){	
//	var $gridContenedor = "#"+ idGridContenedor+grupoGrid;
//	var $idGrid = "grid"+grupoGrid;
//	var $idPager = "paginacion"+grupoGrid;
//	$($gridContenedor).html("");
//	var grid = $("<table>", {
//        "id" : $idGrid
//    });
//    var pager = $("<div>", {
//        "id" : $idPager
//    });
//    $($gridContenedor).append(grid).append(pager);    
//    var nombres = ['NOMBRE','ACTIVO'];
//    var columnas = [              
//      {
//        name : "nombre",
//        width : 200,
//        sortable : false,
//        hidden: false,
//        align : "center"
//      }, 
//	  {
//    	name : "activo",
//        width : 100,
//        sortable : false,
//        align : "center"
//	  }
//    ];
//    
//    postData = {
//    	nombre : $("#nombre").val()		
//	};
//    
//    grid.jqGrid({
//        url: baseURL + "pages/mantenimiento/region/find",
//		datatype: "json",
//		postData: postData,
//		rownumbers : true,
//        hidegrid : false,
//        rowNum : 10,
//        pager : "#paginacion",
//        toppager: true,
//        toppagerOnly: true,
//        emptyrecords : "No se encontraron resultados",
//        loadtext : "Cargando",
//        colNames : nombres,
//        colModel : columnas,
//        height: 200,
//        scrollOffset: 0,
//        viewrecords : true,
//        caption : "",
//        autowidth: true,
//        rowattr: function (row) {
//            if (row.activo === "NO") {
//            	return {"class": "disabled-row"};
//            } 
//        },
//        onSelectRow: function(rowid, status) {
//            grid.resetSelection();
//        },
//        onRightClickRow: function(rowid, iRow, iCol, e){
//        	$('#linkVerRegion').attr('href', baseURL + 'pages/mantenimiento/region/viewRegion?idRegion='+rowid);
//        	$('#linkEditarRegion').attr('href', baseURL + 'pages/mantenimiento/region/editRegion?idRegion='+rowid);
//        	$('#linkEditarDistritosRegion').attr('href', baseURL + 'pages/mantenimiento/region/editDistritosRegion?idRegion='+rowid);
//        },
//        jsonReader : {
//            root : "filas", //la lista de registros a mostrar en el grid
//            page : "pagina", //la pagina actual
//            total : "total", //total de paginas
//            records : "registros", //numero total de registros
//            repeatitems : false,
//            id : "id"
//        },        
//		loadComplete: function(data){
//			$('#contextMenu').parent().remove();
//			$('#divContextMenu').html("<ul id='contextMenu'>"
//					+"<li> <a id='linkVerRegion' data-icon='ui-icon-search' title='Ver Region'></a> </li>"
//        			+"<li> <a id='linkEditarRegion' data-icon='ui-icon-pencil' title='Editar Region'></a></li>"
//        			+"<li> <a id='linkEditarDistritosRegion' data-icon='ui-icon-pencil' title='Editar Distritos por Region'></a></li>"//        			
//        		+"</ul>");
//			$('#contextMenu').puicontextmenu({  
//		    	   target:$('#grid')  
//		    });
//		}          
//    });	
//}

function procesarGridDistritos(){	
	$("#gridContenedorDistritos").html("");
	var grid = $("<table>", {
        "id" : "gridDistritos"
    });
    var pager = $("<div>", {
        "id" : "paginacionDistritos"
    });
    $("#gridContenedorDistritos").append(grid).append(pager);    
    var nombres = ['DEPARTAMENTO','ID_DEPARTAMENTO','PROVINCIA','ID_PROVINCIA','DISTRITO','ID_DISTRITO'];
    var columnas = [   
//       {
//	    name : "cogidoDepartamento",
//	    width : 200,
//	    sortable : false,
//	    hidden: false,
//	    align : "center"
//	  },              
      {
        name : "departamento",
        width : 200,
        sortable : false,
        hidden: false,
        align : "center"
      }, 
      {
          name : "cogidoDepartamento",
          width : 200,
          sortable : false,
          hidden: true,
          align : "center"
      },
      {
          name : "provincia",
          width : 200,
          sortable : false,
          hidden: false,
          align : "center"
      },      
      {
          name : "codigoProvincia",
          width : 200,
          sortable : false,
          hidden: true,
          align : "center"
      },
      {
          name : "distrito",
          width : 200,
          sortable : false,
          hidden: false,
          align : "center"
      },      
      {
          name : "codigoDistrito",
          width : 200,
          sortable : false,
          hidden: true,
          align : "center"
      }
      
    ];
    
    postData = {
    	idRegion : $("#idRegion").val()		
	};
    
    grid.jqGrid({
    	multiselect: true,
        url: baseURL + "pages/mantenimiento/region/findDistritosLista",
		datatype: "json",
		postData: postData,
		rownumbers : true,
        hidegrid : false,
        rowNum : 10,
        pager : "#paginacionDistritos",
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
//        onSelectRow: function(rowid, status) {
//            grid.resetSelection();
//        },
//        onRightClickRow: function(rowid, iRow, iCol, e){
//        	$('#linkVerRegion').attr('href', baseURL + 'pages/mantenimiento/region/viewRegion?idRegion='+rowid);
//        	$('#linkEditarRegion').attr('href', baseURL + 'pages/mantenimiento/region/editRegion?idRegion='+rowid);
//        	$('#linkEditarDistritosRegion').attr('href', baseURL + 'pages/mantenimiento/region/editDistritosRegion?idRegion='+rowid);
//        },
        jsonReader : {
            root : "filas", //la lista de registros a mostrar en el grid
            page : "pagina", //la pagina actual
            total : "total", //total de paginas
            records : "registros", //numero total de registros
            repeatitems : false,
            id : "id"
//            id : "id"
        }
//        ,        
//		loadComplete: function(data){
//			$('#contextMenu').parent().remove();
//			$('#divContextMenu').html("<ul id='contextMenu'>"
//					+"<li> <a id='linkVerRegion' data-icon='ui-icon-search' title='Ver Region'></a> </li>"
//        			+"<li> <a id='linkEditarRegion' data-icon='ui-icon-pencil' title='Editar Region'></a></li>"
//        			+"<li> <a id='linkEditarDistritosRegion' data-icon='ui-icon-pencil' title='Editar Distritos por Region'></a></li>"//        			
//        		+"</ul>");
//			$('#contextMenu').puicontextmenu({  
//		    	   target:$('#grid')  
//		    });
//		}          
    });	
}
