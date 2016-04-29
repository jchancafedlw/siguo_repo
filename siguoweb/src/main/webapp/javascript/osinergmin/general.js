$(function() {
	baseURL="/siguoweb/";
	$.ajaxSetup({
		cache : false,
		data : {
			wtf : $("#idSesion").val()
		}
	});/*
	//Descomentar!!! T_T para regresar a la antigua version!
//	$('.btnSimple').puibutton();
//    $('.btnBusquedaNormal').puibutton({
//        icon: 'ui-myicon-search'
//    });
//    $('.btnGuardar').puibutton({
//        icon: 'ui-myicon-save'
//    });
//    $('.btnCancelar').puibutton({
//        icon: 'ui-myicon-cancel'
//    });
//    $('.btnNuevo').puibutton({
//        icon: 'ui-myicon-add'
//    });
//    $('.btnRegresar').puibutton({
//        icon: 'ui-myicon-return'
//    });
//    $('.btnLimpiar').puibutton({
//        icon: 'ui-myicon-clear'
//    });
//    $('.btnMostrarBusquedaAvanzada').puibutton({
//        icon: 'ui-myicon-arrow-4-diag'
//    });     $('.btnIrBusqueda').puibutton({
//        icon: 'ui-myicon-go-find'
//    });*/
    notify();
//    bloqueo();
});

function bloqueo(){
	$(document).ajaxStop(function(){
		$.unblockUI();
	});
	$(document).ajaxStart(function(){
		pintarBloqueo();
	});
}

function pintarBloqueo(){
	$.blockUI({ message: '<h1><img src="'+baseURL+'images/ajaxloadingbar.gif" /></h1>' });
}

/**
 * 
 * @param idDiv identificador del div donde se renderizara el dialog
 * @param title titulo del dialog
 * @param autoopen booleano que indica si el dialog se mostrara al inicializar (true o false)
 * @param dialogClass clase del dialog
 */
function dialog(idDiv, title, autoopen, dialogClass){
	$('#' + idDiv).dialog({ 
		resizable: false,
		draggable: false,
		title: title,
		autoOpen: autoopen,
		height: "auto",
		width: "auto",
		dialogClass: dialogClass,
        modal: true
    });
}

/**
 * 
 * @param idSelect identificador del select
 * @param url URL que devuelve el JSON con los datos
 */
function comboboxMaestroColumna(idSelect, url){
	$.ajax({				
		url : url,
		type : "post",
		success : function(response) {
			if (!response.error) {
				$combo = $("#"+idSelect);
				$combo.empty();						  
				if(response.lista){	
					$items = '<option value="">--Seleccione--</option>';
					$.each(response.lista, function(index, value) {
						$items += "<option value='"+value.idMaestroColumna+"'>"+value.descripcion+"</option>";							  
					});
					$combo.html($items);
				}else{
					$combo.html('<option value="">--Seleccione--</option>');
				}
			} else {						
			}
		},
		error:  function(){
        }
	});
}

/**
 * 
 * @param idTable identificador del table donde se renderiza el jqgrid
 * @param pager booleano que indica si habra paginado (true o false)
 * @param rownum numero de filas a mostrar por pagina
 * @param colNames array con el nombre de las columnas
 * @param colModel array con el column model de las columnas
 * @param url URL que devuelve el JSON con los datos
 * @param postData array con los parametros de la busqueda
 * @param idRow nombre del atributo identificador de la clase DTO
 * @param caption titulo del jqgrid
 * @param loadCompleteFunction funcion que se ejecuta en el evento loadComplete
 * @param colSubgridCollapserName nombre de columna que indica cuando ocultar boton de subgrid debe ser numerico (0 para ocultar)
 * @returns objeto jqgrid inicializado
 */
function jqgridRemote(idTable, pager, rownum, colNames, colModel, url, postData, idRow, caption, loadCompleteFunction, colSubgridCollapserName){
	var idGrid = idTable;
	var grid = $("#"+idGrid);
	var idPager = null;
	var selectorPager = null;
	var loadonce = false;
	var subGrid = false;
	var rownumbers = false;
	if (pager === true){
		idPager = "pager_"+idGrid;
		grid.after("<div id="+idPager+"></div>");
		selectorPager = "#"+idPager;
		if (rownum == null){
			rownum = 10;
		}
	}else{
		rownum = 20;
	}
	
	if (postData == null){
		postData = {};
	}else{
		if(postData.loadonce){
			loadonce = true;	
		}
		if(postData.subGrid){
			subGrid = true;	
		}
		if(postData.rownumbers){
			rownumbers = true;	
		}
	}
	grid.jqGrid({
		url:url,
		datatype: "json",
		postData: postData,
		rownumbers : rownumbers,
		hidegrid : false,
		rowNum : rownum,
		pager : selectorPager,
//		toppager: true,
//		toppagerOnly: true,
//		emptyrecords : "No se encontraron resultados",
		emptyrecords : "",
		loadtext : "Cargando",
        colNames : colNames,
        colModel : colModel,
        cmTemplate : {title:false, resizable:false},
        height : 'auto',
        scrollOffset: 0,
        viewrecords : true,
        caption : caption,
        autowidth: true,
        loadonce: loadonce,
        subGrid:subGrid,
        subGridOptions: {
            "plusicon"  : "ui-icon-circle-plus",
            "minusicon" : "ui-icon-circle-minus",
//            "openicon"  : "ui-icon-circle-triangle-e",
            "openicon": "ui-helper-hidden",
    		// load the subgrid data only once
    		// and the just show/hide
    		"reloadOnExpand" : false,
    		// select the row when the expand column is clicked
    		"selectOnExpand" : true
    	},
//    	subGridWidth : '90%',
        jsonReader : {
            root : "filas", //la lista de registros a mostrar en el grid
            page : "pagina", //la pagina actual
            total : "total", //total de paginas
            records : "registros", //numero total de registros
            repeatitems : false,
            id : idRow
        },
        rowattr: function (row) {
            if (row.activo === "NO") {
            	return {"class": "disabled-row"};
            } 
        },
        onSelectRow: function(rowid, status) {
//            grid.resetSelection();
        },
        loadComplete: function(data){
        	if (typeof(loadCompleteFunction) != 'undefined' && loadCompleteFunction != null) 
        		loadCompleteFunction(data);
        }
	});
	
	if (typeof(colSubgridCollapserName) != 'undefined' && colSubgridCollapserName != null){
		grid.jqGrid('setGridParam',{
            afterInsertRow: function(rowid, aData, rowelem) {
            	var rowData = grid.getRowData(rowid);               	
                if( rowData[colSubgridCollapserName]==0){
	                  $('tr#'+rowid, grid)
	                  .children("td.sgcollapsed")
	                  .html("")
	                  .removeClass('ui-sgcollapsed sgcollapsed');
                }
            }
        });
	}
	return grid;
}
function jqgridRemotePost(idTable, pager, rownum, colNames, colModel, url, postData, idRow, caption, loadCompleteFunction, colSubgridCollapserName){
	var idGrid = idTable;
	var grid = $("#"+idGrid);
	var idPager = null;
	var selectorPager = null;
	var loadonce = false;
	var subGrid = false;
	var rownumbers = false;
	if (pager === true){
		idPager = "pager_"+idGrid;
		grid.after("<div id="+idPager+"></div>");
		selectorPager = "#"+idPager;
		if (rownum == null){
			rownum = 10;
		}
	}else{
		rownum = 20;
	}
	
	if (postData == null){
		postData = {};
	}else{
		if(postData.loadonce){
			loadonce = true;	
		}
		if(postData.subGrid){
			subGrid = true;	
		}
		if(postData.rownumbers){
			rownumbers = true;	
		}
	}
	grid.jqGrid({
		url:url,
		datatype: "json",
		mtype: "POST",
		postData: postData,
		rownumbers : rownumbers,
		hidegrid : false,
		rowNum : rownum,
		pager : selectorPager,
//		toppager: true,
//		toppagerOnly: true,
//		emptyrecords : "No se encontraron resultados",
		emptyrecords : "",
		loadtext : "Cargando",
        colNames : colNames,
        colModel : colModel,
        cmTemplate : {title:false, resizable:false},
        height : 'auto',
        scrollOffset: 0,
        viewrecords : true,
        caption : caption,
        autowidth: true,
        loadonce: loadonce,
        subGrid:subGrid,
        subGridOptions: {
            "plusicon"  : "ui-icon-circle-plus",
            "minusicon" : "ui-icon-circle-minus",
//            "openicon"  : "ui-icon-circle-triangle-e",
            "openicon": "ui-helper-hidden",
    		// load the subgrid data only once
    		// and the just show/hide
    		"reloadOnExpand" : false,
    		// select the row when the expand column is clicked
    		"selectOnExpand" : true
    	},
//    	subGridWidth : '90%',
        jsonReader : {
            root : "filas", //la lista de registros a mostrar en el grid
            page : "pagina", //la pagina actual
            total : "total", //total de paginas
            records : "registros", //numero total de registros
            repeatitems : false,
            id : idRow
        },
        rowattr: function (row) {
            if (row.activo === "NO") {
            	return {"class": "disabled-row"};
            } 
        },
        onSelectRow: function(rowid, status) {
//            grid.resetSelection();
        },
        loadComplete: function(data){
        	if (typeof(loadCompleteFunction) != 'undefined' && loadCompleteFunction != null) 
        		loadCompleteFunction(data);
        }
	});
	
	if (typeof(colSubgridCollapserName) != 'undefined' && colSubgridCollapserName != null){
		grid.jqGrid('setGridParam',{
            afterInsertRow: function(rowid, aData, rowelem) {
            	var rowData = grid.getRowData(rowid);               	
                if( rowData[colSubgridCollapserName]==0){
	                  $('tr#'+rowid, grid)
	                  .children("td.sgcollapsed")
	                  .html("")
	                  .removeClass('ui-sgcollapsed sgcollapsed');
                }
            }
        });
	}
	return grid;
}

function jqgridRemote2(idTable, pager, rownum, colNames, colModel, url, postData, idRow, caption, loadCompleteFunction){
	var idGrid = idTable;
	var grid = $("#"+idGrid);
	var idPager = null;
	var selectorPager = null;
	if (pager === true){
		idPager = "pager_"+idGrid;
		grid.after("<div id="+idPager+"></div>");
		selectorPager = "#"+idPager;
		if (rownum == null){
			rownum = 10;
		}
	}else{
		rownum = 20;
	}
	if (postData == null){
		postData = {};
	}
	grid.jqGrid({
		url:url,
		datatype: "json",
		postData: postData,
		rownumbers : false,
		hidegrid : false,
		rowNum : rownum,
		pager : selectorPager,
//		toppager: true,
//		toppagerOnly: true,
//		emptyrecords : "No se encontraron resultados",
		emptyrecords : "",
		loadtext : "Cargando",
        colNames : colNames,
        colModel : colModel,
        cmTemplate : {title:true, resizable:false},
        height : 'auto',
        scrollOffset: 0,
        viewrecords : true,
        caption : caption,
        autowidth: true,
        jsonReader : {
            root : "filas", //la lista de registros a mostrar en el grid
            page : "pagina", //la pagina actual
            total : "total", //total de paginas
            records : "registros", //numero total de registros
            repeatitems : false,
            id : idRow
        },
        rowattr: function (row) {
            if (row.activo === "NO") {
            	return {"class": "disabled-row"};
            } 
        },
        onSelectRow: function(rowid, status) {
//            grid.resetSelection();
        },
        loadComplete: function(data){
        	if (typeof(loadCompleteFunction) != 'undefined' && loadCompleteFunction != null) 
        		loadCompleteFunction();
        }
	});
	return grid;
}

/**
 * 
 * @param idTable identificador del table donde se renderiza el jqgrid
 * @param pager booleano que indica si habra paginado (true o false)
 * @param rownum numero de filas a mostrar por pagina
 * @param colNames array con el nombre de las columnas
 * @param colModel array con el column model de las columnas
 * @param data array con los datos a mostrar
 * @param idRow nombre del atributo identificador
 * @param caption titulo del jqgrid
 * @returns objeto jqgrid inicializado
 */
function jqgridLocal(idTable, pager, rownum, colNames, colModel, data, idRow, caption){
	var idGrid = idTable;
	var grid = $("#"+idGrid);
	var idPager = null;
	var selectorPager = null;
	if (pager === true){
		idPager = "pager_"+idGrid;
		grid.after("<div id="+idPager+"></div>");
		selectorPager = "#"+idPager;
		if (rownum == null){
			rownum = 10;
		}
	}else{
		rownum = 20;
	}
	grid.jqGrid({
		data: data,
		datatype: "local",
		rownumbers : false,
		hidegrid : false,
		rowNum : rownum,
		pager : selectorPager,
//		toppager: true,
//		toppagerOnly: true,
//		emptyrecords : "No se encontraron resultados",
		emptyrecords : "",
		loadtext : "Cargando",
        colNames : colNames,
        colModel : colModel,
        cmTemplate : {title:false, resizable:false},
        height : 'auto',
        scrollOffset: 0,
        viewrecords : true,
        caption : caption,
        autowidth: true,
        rowattr: function (row) {
            if (row.activo === "NO") {
            	return {"class": "disabled-row"};
            } 
        },
        onSelectRow: function(rowid, status) {
//            grid.resetSelection();
        }
	});
	return grid;
}

/**
 * 
 * @param idDatePicker identificador del input[type=text] donde se renderizara el datepicker
 */
function calendar(idDatePicker){
	$("#"+idDatePicker).datepicker({
		dateFormat: "dd/mm/yy",
		changeMonth: true,
		changeYear: true,
//		showOn: "button",
//		buttonImage: "../../images/calendar.png",
//		buttonImageOnly: true,
		onClose: function(selectedDate) {
		}
    });
}

/**
 * 
 * @param idDatePickerInicio identificador del input[type=text] donde se renderizara el datepicker de fecha inicio
 * @param idDatePickerFin identificador del input[type=text] donde se renderizara el datepicker de fecha fin
 */
function calendarInicioFin(idDatePickerInicio, idDatePickerFin){
	$("#"+idDatePickerInicio).datepicker({
		dateFormat: "dd/mm/yy",
		changeMonth: true,
		changeYear: true,
//		showOn: "button",
//		buttonImage: "../../images/calendar.png",
//		buttonImageOnly: true,
		onClose: function(selectedDate) {
			$("#"+idDatePickerFin).datepicker("option","minDate",selectedDate);
		}
    });
	$("#"+idDatePickerFin).datepicker({
		dateFormat: "dd/mm/yy",
		changeMonth: true,
		changeYear: true,
//		showOn: "button",
//		buttonImage: "../../images/calendar.png",
//		buttonImageOnly: true,
		onClose: function(selectedDate) {
			$("#"+idDatePickerInicio).datepicker("option","maxDate",selectedDate);
		}
    });
}


function notify(){
//    $('#notify').puinotify({  
//        easing: 'easeInOutCirc'  
//    }); 
//    $("#notify").click(function(e) {
//		$('#notify').puinotify('hide');
//	});		
}

function mensajeGrowl(type, title, detail){
	$("#notify").removeClass('error');
	$("#notify").removeClass('success');
	$("#notify").removeClass('warning');
	if(type=="error"){
		$("#notify").addClass('error');
	}else if(type=="success"){
		$("#notify").addClass('success');
	}else if(type=="warn"){
		$("#notify").addClass('warning');
	}else if(type=="info"){
	}
	$('#notify').puinotify(); 
	$('#notify').puinotify('show', '<h1>'+title+'</h1> <p>'+detail+'</p>');
	window.setTimeout(cerrarMessage, 2000);
}

function mensajeGrowl_old(type, title, detail){
	   var html;
	 //detail="otra descripción adicional en caso lo requiera "
	   //title=title.toUpperCase()
	    if(type=="error"){
		// html='<div id="divMensaje" align="center"> </div> <div id="divAlerta"><img src="images/error2.png" class="imgError"><h2 class="error">'+title+'</h2> <p>'+detail+'</p></div>'
		 //html='<img id="divMensaje" src="images/mensajeError3.png" align="center"/>  <div id="divAlerta"><img src="images/error2.png" class="imgMensaje"><span class="error">'+title+'</span> <p>'+detail+'</p></div>'
		  html='<div id="divImagen" ><table> <tr><td><img  src="'+baseURL+'images/energito.png" align="center"/></td>';
			html+='<td align="top"><table class="tablaMensajeError" >  <tr> <td rowspan="2"><img src="'+baseURL+'images/error2.png" class="imgMensaje"></td>  <td class="tdTop"><span class="subTitulo">'+title+'</span></td><td>&nbsp;</td> </tr>  <tr>    <td>'+detail+'</td>';
	        html+=' <td></td> </tr></table></td></tr></div>';
		}
		else if(type=="success"){
		    html='<div id="divImagen" ><table> <tr><td><img  src="'+baseURL+'images/energito.png" align="center"/></td>';
			html+='<td align="top"><table class="tablaMensaje" >  <tr> <td rowspan="2"><img src="'+baseURL+'images/succes.png" class="imgMensaje"></td>  <td class="tdTop"><span class="subTitulo">'+title+'</span></td><td>&nbsp;</td> </tr>  <tr>    <td>'+detail+'</td>';
	        html+=' <td></td> </tr></table></td></tr></div>';
	      

			//html+='<img  src="images/mensajeExito3.png" align="center"/> ';
			
		//	html+='<div id="divAlerta"><img src="images/succes.png" class="imgError"><h2 class="success">'+title+'</h2> <p>'+detail+'</p></div> </div>'
		
		 }
		 else{
		 if(type=="warn"){
		    html='<div id="divImagen" ><table> <tr><td><img  src="'+baseURL+'images/energito.png" align="center"/></td>';
			html+='<td align="top"><table class="tablaMensajeWarning" >  <tr> <td rowspan="2"><img src="'+baseURL+'images/warning.png" class="imgMensaje"></td>  <td class="tdTop"><span class="subTitulo">'+title+'</span></td><td>&nbsp;</td> </tr>  <tr>    <td>'+detail+'</td>';
	        html+=' <td></td> </tr></table></td></tr></div>';
	     } else{
		  if(type=="info"){
		    html='<div id="divImagen" ><table> <tr><td><img  src="'+baseURL+'images/energito.png" align="center"/></td>';
			html+='<td align="top"><table class="tablaMensajeInfo" >  <tr> <td rowspan="2"><img src="'+baseURL+'images/information.png" class="imgMensaje"></td>  <td class="tdTop"><span class="subTitulo">'+title+'</span></td><td>&nbsp;</td> </tr>  <tr>    <td>'+detail+'</td>';
	        html+=' <td></td> </tr></table></td></tr></div>';
	     }
		  }
		  }
		   /*  $('#notify').puinotify({  
	            easing: 'easeInOutCirc'  
	        });*/ 
	    $('#notify').puinotify('show', html);  
	  //  $('#notify').delay(1000).fadeOut('slow');
	    
		window.setTimeout(cerrarMessage, 5000);
		/* $('#notify').delay(5000, function() {
		 alert("delay")
		  if($('#notify').is(":visible")){
	                 $('#notify').puinotify('hide'); 
					 }
	                })*///;)
		 
		//$('#notify').delay(5000).toggle();
	   // $('#notify').puinotify('hide'); 

	}

function cerrarMessage(){
	  if($('#notify').is(":visible")){
	        $('#notify').puinotify('hide'); 
	   }
	 }

function redir(url){
	//IE 7 detectado
//	pintarBloqueo();
	if (document.all && (!document.documentMode || (document.documentMode && document.documentMode < 8))) {
		window.location.replace(url);
	}else{
		window.location = url;
	}
	
}

/*Formateador de fechas*/
function fecha(data){
    if(data == null){
          return "&nbsp;";
    }else{
          if(data == '-62135751600000'){
                 return '01/01/0001';
          }else{
                 if(typeof data == "string"){
                        return data;
                 }else{
                        return $.datepicker.formatDate('dd/mm/yy',new Date(data));
                 }
          }
    }
}

/*Formateador de fechas y hora*/
function fechaHora(data){
    if(data == null){
          return "&nbsp;";
    }else{
          if(data == '-62135751600000'){
                 return '01/01/0001';
          }else{
                 if(typeof data == "string"){
                        return data;
                 }else{
                	 var date = new Date(data);
                	 return $.datepicker.formatDate('dd/mm/yy',date) + " " +
                	 	("00" + date.getHours()).slice(-2) + ":" + 
                	    ("00" + date.getMinutes()).slice(-2) + ":" + 
                	    ("00" + date.getSeconds()).slice(-2);
                 }
          }
    }
}

/*Permite realizar consultas sincronas o asincronas*/
function consultaAjax(url, parametros, dataType, asincrono){
	var resultado;
    $.ajax({
    	async : asincrono,
        data  :  parametros,
        url   :   url,
        type  :  'get',
        dataType:dataType, 
        success:  function (response) {
        	resultado = response;
        },
    	error: function(response) {
    		alert('Sucedio un Error Inesperado');
    	}
    });
    return resultado;
}

/* Clase que permite la ejecucion de una funcion de los objetos registrados a excepción del objeto que la invoca la notificacion*/
function ObserverObject(){
	this.keys = new Array();
	this.data = new Object();
	this.events = new Object();
	
	this.register = function(key, value, event) {
	    if(this.data[key] == null){
	        this.keys.push(key);
	    }
	    this.data[key] = value;
	    this.events[key] = event;
	};

	this.get = function(key) {
	    return this.data[key];
	};
	
	this.size = function(){
		return this.keys.length;
	};
	
	this.notify = function(key){
		for(var x=0;x < this.keys.length; x++){
			if(this.keys[x] != key){
				this.data[this.keys[x]][this.events[this.keys[x]]]();
			}
		}
	};
}

function ftmBoolean(valor){
	if("1"==valor){
		return "SI";
	}else if("0"==valor){
		return "NO";
	}else{
		return "";
	}
}