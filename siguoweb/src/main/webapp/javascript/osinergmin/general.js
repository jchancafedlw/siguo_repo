/**
* Resumen		
* Objeto			: general.js
* Descripción		: JavaScript donde se maneja las acciones generales del Siguo.
* Fecha de Creación	:  
* PR de Creación	: 
* Autor				: GMD
* =============================================================================================================================================
* Modificaciones |
* Motivo         |  Fecha        |   Nombre                     |     Descripción
* =============================================================================================================================================
* OSINE_SFS-598		04/08/2016		Hernán Torres					Se agregaron opciones para mostrar mensajes de confirmación, validaciones 
*																	y control de errores.
*/

/* OSINE_SFS-598 - RSIS 18 - Inicio */
var baseURL = "/siguoweb/";
var constant = {
		accion:{
			'insertar':'insertar',
			'modificar':'modificar',
			'consultar':'consultar'
		},
		nombreGridAlmacenamientoProcesos:{
			'conformidad': 'CertificadoConformidad',
			'inspeccion':'CertificadoInspeccionAPI510',
			'tanque':'Tanques',
			'bomba':'Bomba',
			'compresor':'Compresor'
		},
		codigoTipoCertificado:{
			'conformidad':'CTAN01',
			'inspeccion':'CTAN02'
		},
		codigoElemento:{
			'bomba':'APR01',
			'compresor':'APR02'
		},
		tipoCertificado:{
			'conformidad':'Conformidad',
			'inspeccion':'Inspeccion API 510',
			'titulo':'Inspección API 510'
		},
		tipoTanque:{
			'pul': 'PUL'
		},
		tipoCoordenada:{
			'utm': 'UTM',
			'geo': 'GEO'
		},
		tipoInstalacion:{
			'superficie': 'TINS01',
			'monticulado': 'TINS02',
			'semimonticulado': 'TINS03',
			'enterrado': 'TINS04'
		},
		codigoRociadorPiloto:{
			'rociadorPiloto': 'SA01'
		},
		estado:{
			'activo':"1",
			'inactivo':"0"
		},
		confirm:{
	        'save':"Se registró satisfactoriamente.",
	        'edit':"Se actualizó el registro satisfactoriamente.",
	        'remove':"Se eliminó el registro satisfactoriamente.",
	        'anular':"Se anuló el registro satisfactoriamente."
	    },
	    preguntaConfirmacion:{
	        'save':"¿Ud. est&aacute; seguro de registrar estos datos?",
	        'edit':"¿Ud. est&aacute; seguro de registrar estos cambios?",
	        'remove':"¿Ud. est&aacute; seguro de eliminar el registro seleccionado?"
	    },
		valida:{
	        alphanum:{
	            nombre:{
	            	allowNumeric	: false, 
	            	allowLatin		: true,
	            	allow			:'ÁÉÍÓÚÑ,.'
	            },
	            nombreDatosContacto:{
	            	allowNumeric		:false, 
	            	allowLatin			:true,
	            	allow				: 'ÁÉÍÓÚÑ'
	            },
	            numeroTipoDocuCE:{
	            	allowNumeric       : true, 
	            	allowLatin		   : true,
	            	allowUpper         : true,
	            },
	            numeros:{
	            	allowNumeric	   : true,
	            	allowLatin         : false,
	            	allowOtherCharSets : false, 
	            	allowSpace	       : false,
	            },         
	            descrip:{
	            	allowNumeric       : true, 
	            	allowLatin		   : true,
	            	allowUpper         : true,
	                allow			   :'!@#$%^&*()+=[]\\\;,/{}|":<>?~`.- _'
	            },
	            letras:{
	            	allowNumeric	   : false, 
	                allowLatin	       : true,
	                allowOtherCharSets : true,
	                allowUpper         : true,
	                allow			   :'/,-,*'
	            },
	            decimal:{ // 10,2 decimales
	            	allowMinus: true,	            	
	            	allowThouSep: false,
	            	maxDecimalPlaces: 2,
	            	maxPreDecimalPlaces : 8
	            },
	            decimalTemp:{ // 8,2 decimales
	            	allowMinus: true,	            	
	            	allowThouSep: false,
	            	maxDecimalPlaces: 2,
	            	maxPreDecimalPlaces : 6
	            },
	            alfanumerico : {
	    			allowUpper		   : true,
	    			allowThouSep       : false,
	    			allow	   		   :'/,-.*'
	    		},
	            decimalTanques:{ // 8 enteros y 02 decimales
	            	allowNumeric  		: true,
	            	maxPreDecimalPlaces : 8,
	            	allowDecSep         : true,
	            	maxDecimalPlaces	: 2,
	            	allowThouSep        : false,
	            	allowMinus          : false,
	            	
	            },
	            decimalEspesor:{ // 8 enteros y 02 decimales
	            	allowNumeric  		: true,
	            	maxPreDecimalPlaces : 8,
	            	allowDecSep         : true,
	            	maxDecimalPlaces	: 2,
	            	allowThouSep        : false,
	            	allowMinus          : false,
	            	
	            },
	            vidaUtil:{ // 3 enteros y 02 decimales
	            	allowNumeric  		: true,
	            	maxPreDecimalPlaces : 3,
	            	allowDecSep         : true,
	            	maxDecimalPlaces	: 2,
	            	allowThouSep        : false,
	            	allowMinus          : false,
	            	
	            },
	            kilometros:{ // 3 entero y 01 decimales
	            	allowNumeric  		: true,
	            	maxPreDecimalPlaces : 3,
	            	allowDecSep         : true,
	            	maxDecimalPlaces	: 1,
	            	allowThouSep        : false,
	            	allowMinus          : false,
	            	
	            },
	            porcentajes:{
	            	allowNumeric  		: true,
	            	max					: 100,
	            	min					: 0,
	            },
	            cantidadBalanzas:{
	            	allowNumeric  		: true,
	            	max					: 99,
	            	min					: 0,
	            },
	            anio:{
	            	allowNumeric  		: true,
	            	min					: 1990,
	            },
	            cantidadBalones:{
	            	allowNumeric  		: true,
	            	max					: 24,
	            	min					: 1,
	            	allowMinus: false,
	            },
	            //Ajuste - mdiosesf - Inicio
	            telefono:{
	            	allowNumeric	   : true,
	            	allowLatin         : false,
	            	allowOtherCharSets : false, 
	            	allowSpace	       : false,
	            	allow	   		   :'#/*'
	            }, 
	            tipoCoordenadaGeo:{
	            	allowPlus           : true, 
	                allowMinus          : true,
	                allowThouSep        : true,
	                allowDecSep         : true
	            }
	            //Ajuste - mdiosesf - Fin
	        }
	    },
		cilindroGnv: {
			idTipoCilindro01: "1400",
			idTipoCilindro02: "1401",
			idTipoCilindro03: "1402",
			idTipoCilindro04: "1403",
			idTipoMaterial01: "1404",
			idTipoMaterial02: "1405",
			idTipoMaterial03: "1406",
			idTipoMaterial04: "1407",
			tipoMaterial01: "Acero",
			tipoMaterial02: "Cilindro interno metálico, recubierto la parte cilindrica con un filamento continuo impregnado - fibra de vidrio",
			tipoMaterial03: "Cilindro interno metálico, recubierto con un filamento continuo impregnado - fibra de vidrio",
			tipoMaterial04: "Cilindro interno no metálico, recubierto con un filamento continuo impregnado en resina - fibra de vidrio"
		}
};

/*
 * funciones para botones con usos comun
 */

var boton={
    closeDialog:function(){
        $('.btnCloseDialog').click(function(){
            var idP=$(this).parent().parent().attr('id');
            $('#'+idP).dialog('close');
        });
    }
};


loading={
	    open:function(){
	        $('#overlay_loading').css('display','');
	    },
	    close:function(){
	        $('#overlay_loading').css('display','none');
	    }
	}

function errorAjax(jqXHR){
    var msj1="El servicio no se encuentra disponible";
    var msj2="Intente mas tarde";
    if(jqXHR!=undefined){
        if(jqXHR.responseText.indexOf('@errorSesionExpired@')>0){
            msj1="Error sesion expirada";
            msj2="La sesion a expirado, por favor vuelva a autenticarse.";
        }
    }
    loading.close();
    mensajeGrowl('error', msj1, msj2);
}

/*
 * funciones para popups de confirmacion.
 */
var confirmer={
    start:function(){
        if($('#dialogComunConf').html()==null || $('#dialogComunConf').html()==undefined){
            var html='<div id="dialogComunConf" class="dialogComunConf" style="display:none;" title="Confirmaci&oacute;n">'+
                        '<div class="cuerpo">'+
                            '<div class="ilb icon"><span class="ui-icon ui-icon-alert" style="float: left;margin: 0 7px 20px 0;"></span></div>'+
                            '<div class="ilb text"><span id="textDialogComunConf"></span></div>'+
                        '</div>'+
                    '<div class="botones">'+
                    '<button id="btnConfDialogComunConf">Aceptar</button><button onclick="confirmer.close()">Cancelar</button></div></div>';
            $(document.body).append(html);    
            $("#dialogComunConf").dialog({resizable: false,autoOpen: false,height: "auto",width: "auto",dialogClass: 'dialog',modal: true,closeText:"Cerrar"});
        }
    },
    open:function(msj,evtClick,objText){
        var textAceptar="Aceptar";
        var textCancelar="Cancelar";
        var title="Confirmación";
        //inicializo botones
        $('#dialogComunConf .botones button').css('display','');
        //Nuevos Texto Botones
        if(objText!=undefined && objText!=''){
            textAceptar=(objText.textAceptar!=undefined)?objText.textAceptar:textAceptar;
            textCancelar=(objText.textCancelar!=undefined)?objText.textCancelar:textCancelar;
            title=(objText.title!=undefined)?objText.title:title;
        }
        //oculto si texto de Botones viene vacio
        if(textAceptar==''){$('#dialogComunConf .botones').find('button:eq(0)').css('display','none');}
        if(textCancelar==''){$('#dialogComunConf .botones').find('button:eq(1)').css('display','none');}
        //Texto Botones
        $('#dialogComunConf .botones').find('button:eq(0)').html(textAceptar);
        $('#dialogComunConf .botones').find('button:eq(1)').html(textCancelar);
        //title
        $('#dialogComunConf').dialog('option', 'title', title);
        //abro popup
        $('#dialogComunConf #textDialogComunConf').html(msj);
        $('#dialogComunConf #btnConfDialogComunConf').attr('onclick',"confirmer.close(); "+evtClick);
        $('#dialogComunConf').dialog('open');
    },
    close:function(){
    	//$('#dialogComunConf').remove();
        $("#dialogComunConf").dialog("close");
        $('#dialogComunConf #textDialogComunConf').html('');
        $('#dialogComunConf #btnConfDialogComunConf').attr('onclick','');
    }
};

function muestraLoading(){
    $('#overlay_loading').css('display','');
}
function ocultaLoading(){
    $('#overlay_loading').css('display','none');
}
function trim(stringToTrim) {
    return stringToTrim.replace(/^\s+|\s+$/g, "");
}

function mensajeGrowl0(type, title, detail) {
    if (type == "success")
        type = "info"

    $('#default').puigrowl('show', [{severity: type, summary: title, detail: detail}]);
}

/**
 * 
 * @param {type} data
 * @returns {String}
 */
function fecha(data){
    if(data == null){
          return "&nbsp;";
    }else{
          if(data == '-62135751600000'){
                 return '01/01/0001';
          }else{
        	  console.log('Here 5');
                 if(typeof data == "string"){
                        return data;
                 }else{
                        return $.datepicker.formatDate('dd/mm/yy',new Date(data));
                 }
          }
    }
}
function fecha_hora(data){
    if(data == null){
          return "&nbsp;";
    }else{
        if(data == '-62135751600000'){
            return '01/01/0001';
        }else{
            if(typeof data == "string"){
                return data;
            }else{
                var date=new Date(data);
                var fecha = $.datepicker.formatDate('dd/mm/yy',new Date(data));
                var hh = date.getHours() < 10 ? "0" + date.getHours() : date.getHours();
                var min = date.getMinutes() < 10 ? "0" + date.getMinutes() : date.getMinutes();
                var ss = date.getSeconds() < 10 ? "0" + date.getSeconds() : date.getSeconds();
                return fecha+" "+hh+":"+min+":"+ss;
            }
        }
    }
}

function quitaSlashDir(dir){
    var sep=dir.split("\\");
    dir=sep[sep.length-1];
    return dir;
}
/* OSINE_SFS-598 - RSIS 18 - Fin */

$(function() {
	baseURL="/siguoweb/";
	$.ajaxSetup({
		cache : false,
		data : {
			wtf : $("#idSesion").val()
		}
	});
	/* OSINE_SFS-598 - RSIS 18 - Inicio */
	$.datepicker.regional['es'] = {
	        closeText: 'Cerrar',
	        prevText: '&#x3c;Ant',
	        nextText: 'Sig&#x3e;',
	        currentText: 'Hoy',
	        monthNames: ['Enero', 'Febrero', 'Marzo', 'Abril', 'Mayo', 'Junio',
	            'Julio', 'Agosto', 'Septiembre', 'Octubre', 'Noviembre',
	            'Diciembre'],
	        monthNamesShort: ['Ene', 'Feb', 'Mar', 'Abr', 'May', 'Jun', 'Jul',
	            'Ago', 'Sep', 'Oct', 'Nov', 'Dic'],
	        dayNames: ['Domingo', 'Lunes', 'Martes', 'Mi&eacute;rcoles',
	            'Jueves', 'Viernes', 'S&aacute;bado'],
	        dayNamesShort: ['Dom', 'Lun', 'Mar', 'Mi&eacute;', 'Juv', 'Vie',
	            'S&aacute;b'],
	        dayNamesMin: ['Do', 'Lu', 'Ma', 'Mi', 'Ju', 'Vi', 'S&aacute;'],
	        weekHeader: 'Sm',
	        dateFormat: 'dd/mm/yy',
	        firstDay: 1,
	        isRTL: false,
	        showMonthAfterYear: false,
	        yearSuffix: ''
	    };
	
	    $.datepicker.setDefaults($.datepicker.regional['es']);
	/* OSINE_SFS-598 - RSIS 18 - Fin */
	/*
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
/* OSINE_SFS-598 - Inicio */
function existeFecha(dt, separador){
	if($(dt).val().trim()!=''){
		if(($(dt).val()).indexOf(separador)!=-1){
			var fechaf = $(dt).val().split(separador);
			if(fechaf.length==3){
				var day = fechaf[0];
				var month = fechaf[1];
				var year = fechaf[2];
				var datep = new Date(year, month - 1, day);	
				if(!datep || datep.getFullYear() == year && datep.getMonth() == month -1 && datep.getDate() == day){
					return true;
				} else 
					return false;
			} else
				return false;
		} else 
			return false;
	} else 
		return true;	
}
/* OSINE_SFS-598 - Inicio */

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

/* OSINE_SFS-598 - Inicio */
function twoDigits(){
	//(10,2)
	$(document).ready(function() {
		 $('.two-digits').each(function(){
			 if($(this).val()!=null){
				 if($(this).val().indexOf('.')!=-1){    
					 if($(this).val().split(".")[1].length < 2){                
			           if(isNaN( parseFloat( this.value))) return;
			           this.value = parseFloat(this.value).toFixed(2);
					 }  
				  } else if ($(this).val().indexOf('.')==-1 && $(this).val().length<=8 && $(this).val().length!=0){ 
				      this.value = this.value+'.00';
				  } 
			 }
			  return this;
		 });
	 });	
	
	$(".two-digits").focusout( function() {	 
		if($(this).val()!=null){
			  if($(this).val().indexOf('.')!=-1){    
			       if($(this).val().split(".")[1].length < 2){                
			    	   if( isNaN( parseFloat( this.value ) ) ) return;
			    	   this.value = parseFloat(this.value).toFixed(2);
			       }  
			  } else if ($(this).val().indexOf('.')==-1 && $(this).val().length<=8 && $(this).val().length!=0){ 
		   	     this.value = this.value+'.00';
		      }
		}
		 return this;
	});
}

function twoDigitsTemp(cantidad){
	//Diferente(10,2)
	$(document).ready(function() {
		 $('.two-digits').each(function(){
			 if($(this).val()!=null){
				 if($(this).val().indexOf('.')!=-1){    
					 if($(this).val().split(".")[1].length < 2){                
			           if(isNaN( parseFloat( this.value))) return;
			           this.value = parseFloat(this.value).toFixed(2);
					 }  
				  } else if ($(this).val().indexOf('.')==-1 && $(this).val().length<=cantidad && $(this).val().length!=0){ 
				      this.value = this.value+'.00';
				  } 
			 }
			  return this;
		 });
	 });	
	
	$(".two-digitsTemp").focusout( function() {	 
		if($(this).val()!=null){
			  if($(this).val().indexOf('.')!=-1){    
			       if($(this).val().split(".")[1].length < 2){                
			    	   if( isNaN( parseFloat( this.value ) ) ) return;
			    	   this.value = parseFloat(this.value).toFixed(2);
			       }  
			  } else if ($(this).val().indexOf('.')==-1 && $(this).val().length<=cantidad && $(this).val().length!=0){ 
		   	     this.value = this.value+'.00';
		      }
		}
		 return this;
	});
}
/* OSINE_SFS-598 - Inicio */

/* OSINE_SFS-598 - RSIS 9 - Inicio */
function armarDireccionCompleto(tipoVia,nombreVia,numeroVia,interior,lote,manzana,kilometro,etapa,block,numeroDepartamento,urbanizacion,destino){
	 var tipoVia=$(tipoVia + '  option:selected').text().trim()!=null && $(tipoVia + '  option:selected').text().trim()!=""?$(tipoVia + '  option:selected').text().trim()+" ":"";
	 var nombreVia=$(nombreVia).val().trim()!=null && $(nombreVia).val().trim()!=""?$(nombreVia).val().trim()+" ":"";
	 var numeroVia=$(numeroVia).val().trim()!=null && $(numeroVia).val().trim()!=""?"NRO. "+$(numeroVia).val().trim()+" ":"";
	 var interior=$(interior).val().trim()!=null && $(interior).val().trim()!=""?"INT. "+$(interior).val().trim()+" ":"";
	 var lote=$(lote).val().trim()!=null && $(lote).val().trim()!=""?"LOT. "+$(lote).val().trim()+" ":"";
	 var manzana=$(manzana).val().trim()!=null && $(manzana).val().trim()!=""?"MZ. "+$(manzana).val().trim()+" ":"";
	 var kilometro=$(kilometro).val().trim()!=null && $(kilometro).val().trim()!=""?"KM. "+$(kilometro).val().trim()+" ":"";
	 var block=$(block).val().trim().trim()!=null && $(block).val().trim().trim()!=""?"BLO/CHA. "+$(block).val().trim()+" ":"";
	 var etapa=$(etapa).val().trim().trim()!=null && $(etapa).val().trim().trim()!=""?"ET. "+$(etapa).val().trim()+" ":"";
	 var numeroDepartamento=$(numeroDepartamento).val().trim()!=null && $(numeroDepartamento).val().trim()!=""?"DEP. "+$(numeroDepartamento).val().trim()+" ":"";
	 var urbanizacion=$(urbanizacion).val().trim()!=null && $(urbanizacion).val().trim()!=""?"URB. "+$(urbanizacion).val().trim()+" ":"";
	 
	 $(destino).val(tipoVia + nombreVia + numeroVia + interior + manzana + lote + kilometro + block + etapa + numeroDepartamento + urbanizacion);
	 $(destino).val(($(destino).val().replace(/([\ \t]+(?=[\ \t])|^\s+|\s+$)/g, '')).trim());
	 
}
/* OSINE_SFS-598 - RSIS 9 - Inicio */
/* OSINE_SFS-598 - RSIS 10 - Inicio */
function armarNombreCompleto(idPrimNomb,idApelPate,idApelMate,idDestino){
    var pn=$.trim($(idPrimNomb).val())!=""?$.trim($(idPrimNomb).val())+" ":"";
    var ap=$.trim($(idApelPate).val())!=""?$.trim($(idApelPate).val())+" ":"";
    var am=$.trim($(idApelMate).val())!=""?$.trim($(idApelMate).val())+" ":"";
    
    if (am != null){
    	 $(idDestino).val(ap+am+pn);
    	 
    }else{
    	$(idDestino).val(ap+ " " + pn);
    }   
}

/* OSINE_SFS-598 - RSIS 10 - Fin */

// REQF-007 - BITMINDS - Inicio
/*
 * funciones para llenado de datos
 */
var fill={
    /*
     * ordenar combo
     */
    sortSelect:function(select, attr, order) {
        /* order > asc, desc */
        if(attr === 'text'){
            if(order === 'asc'){
                $(select).html($(select).children('option').sort(function (x, y) {
                    return $(x).text().toUpperCase() < $(y).text().toUpperCase() ? -1 : 1;
                }));
                $(select).get(0).selectedIndex = 0;
            }
            if(order === 'desc'){
                $(select).html($(select).children('option').sort(function (y, x) {
                    return $(x).text().toUpperCase() < $(y).text().toUpperCase() ? -1 : 1;
                }));
                $(select).get(0).selectedIndex = 0;
            }
        }
    },

    /*
     * llena combo
     */
    combo:function(data,id,desc,tagDestino){
        var html='<option value="">--Seleccione--</option>';
        if (data != null) {
            $.each(data,function(k,v){
                html+='<option value="'+v[id]+'">'+v[desc]+'</option>';
            });
        }
        $(tagDestino).html(html);
    },
    /*
     *llena combo y selecciona el valor con el texto de valorText
     */
    comboValorTxt:function(data,id,desc,tagDestino,valorText){
        var html='<option value="">--Seleccione--</option>';
        if (data != null) {
            $.each(data,function(k,v){
                html+='<option value="'+v[id]+'" ';
                if(v[desc]==valorText){
                    html+=' selected  ';
                }
                html+='>'+v[desc]+'</option>';
            });
        }
        $(tagDestino).html(html);
    },
    /*
     *llena combo y selecciona el valor con el texto de valorId
     */
    comboValorId:function(data,id,desc,tagDestino,valorId){
        var html='<option value="">--Seleccione--</option>';
        if (data != null) {
            $.each(data,function(k,v){
                html+='<option value="'+v[id]+'">'+v[desc]+'</option>';
            });
        }
        $(tagDestino).html(html);
        $(tagDestino).val(valorId);
    },
    clean:function(tagDestino){
        var html='<option value="">--Seleccione--</option>';
        $(tagDestino).html(html);
    }
};
// REQF-007 - BITMINDS - Fin


//Convierte las coordenadas de LAT y LONG a UTM y viceversa.

/* Ellipsoid model constants (actual values here are for WGS84) */
var sm_a = 6378137.0;
var sm_b = 6356752.314;
var sm_EccSquared = 6.69437999013e-03;

var UTMScaleFactor = 0.9996;
var pi = 3.14159265358979;

/*
* DegToRad
*
* Converts degrees to radians.
*
*/
function DegToRad (deg)
{
    return (deg / 180.0 * pi)
}

/*
* RadToDeg
*
* Converts radians to degrees.
*
*/
function RadToDeg (rad)
{
    return (rad / pi * 180.0)
}

/*
* ArcLengthOfMeridian
*
* Computes the ellipsoidal distance from the equator to a point at a
* given latitude.
*
* Reference: Hoffmann-Wellenhof, B., Lichtenegger, H., and Collins, J.,
* GPS: Theory and Practice, 3rd ed.  New York: Springer-Verlag Wien, 1994.
*
* Inputs:
*     phi - Latitude of the point, in radians.
*
* Globals:
*     sm_a - Ellipsoid model major axis.
*     sm_b - Ellipsoid model minor axis.
*
* Returns:
*     The ellipsoidal distance of the point from the equator, in meters.
*
*/
function ArcLengthOfMeridian (phi)
{
    var alpha, beta, gamma, delta, epsilon, n;
    var result;

    /* Precalculate n */
    n = (sm_a - sm_b) / (sm_a + sm_b);

    /* Precalculate alpha */
    alpha = ((sm_a + sm_b) / 2.0)
       * (1.0 + (Math.pow (n, 2.0) / 4.0) + (Math.pow (n, 4.0) / 64.0));

    /* Precalculate beta */
    beta = (-3.0 * n / 2.0) + (9.0 * Math.pow (n, 3.0) / 16.0)
       + (-3.0 * Math.pow (n, 5.0) / 32.0);

    /* Precalculate gamma */
    gamma = (15.0 * Math.pow (n, 2.0) / 16.0)
        + (-15.0 * Math.pow (n, 4.0) / 32.0);

    /* Precalculate delta */
    delta = (-35.0 * Math.pow (n, 3.0) / 48.0)
        + (105.0 * Math.pow (n, 5.0) / 256.0);

    /* Precalculate epsilon */
    epsilon = (315.0 * Math.pow (n, 4.0) / 512.0);

	/* Now calculate the sum of the series and return */
	result = alpha
    * (phi + (beta * Math.sin (2.0 * phi))
        + (gamma * Math.sin (4.0 * phi))
        + (delta * Math.sin (6.0 * phi))
        + (epsilon * Math.sin (8.0 * phi)));

return result;
}

/*
* UTMCentralMeridian
*
* Determines the central meridian for the given UTM zone.
*
* Inputs:
*     zone - An integer value designating the UTM zone, range [1,60].
*
* Returns:
*   The central meridian for the given UTM zone, in radians, or zero
*   if the UTM zone parameter is outside the range [1,60].
*   Range of the central meridian is the radian equivalent of [-177,+177].
*
*/
function UTMCentralMeridian (zone)
{
    var cmeridian;

    cmeridian = DegToRad (-183.0 + (zone * 6.0));

    return cmeridian;
}

/*
* FootpointLatitude
*
* Computes the footpoint latitude for use in converting transverse
* Mercator coordinates to ellipsoidal coordinates.
*
* Reference: Hoffmann-Wellenhof, B., Lichtenegger, H., and Collins, J.,
*   GPS: Theory and Practice, 3rd ed.  New York: Springer-Verlag Wien, 1994.
*
* Inputs:
*   y - The UTM northing coordinate, in meters.
*
* Returns:
*   The footpoint latitude, in radians.
*
*/
function FootpointLatitude (y)
{
    var y_, alpha_, beta_, gamma_, delta_, epsilon_, n;
    var result;
    
    /* Precalculate n (Eq. 10.18) */
    n = (sm_a - sm_b) / (sm_a + sm_b);
    	
    /* Precalculate alpha_ (Eq. 10.22) */
    /* (Same as alpha in Eq. 10.17) */
    alpha_ = ((sm_a + sm_b) / 2.0)
        * (1 + (Math.pow (n, 2.0) / 4) + (Math.pow (n, 4.0) / 64));
    
    /* Precalculate y_ (Eq. 10.23) */
    y_ = y / alpha_;
    
    /* Precalculate beta_ (Eq. 10.22) */
    beta_ = (3.0 * n / 2.0) + (-27.0 * Math.pow (n, 3.0) / 32.0)
        + (269.0 * Math.pow (n, 5.0) / 512.0);
    
    /* Precalculate gamma_ (Eq. 10.22) */
    gamma_ = (21.0 * Math.pow (n, 2.0) / 16.0)
        + (-55.0 * Math.pow (n, 4.0) / 32.0);
    	
    /* Precalculate delta_ (Eq. 10.22) */
    delta_ = (151.0 * Math.pow (n, 3.0) / 96.0)
        + (-417.0 * Math.pow (n, 5.0) / 128.0);
    	
    /* Precalculate epsilon_ (Eq. 10.22) */
    epsilon_ = (1097.0 * Math.pow (n, 4.0) / 512.0);
    	
    /* Now calculate the sum of the series (Eq. 10.21) */
    result = y_ + (beta_ * Math.sin (2.0 * y_))
        + (gamma_ * Math.sin (4.0 * y_))
        + (delta_ * Math.sin (6.0 * y_))
        + (epsilon_ * Math.sin (8.0 * y_));
    
    return result;
}

/*
* MapLatLonToXY
*
* Converts a latitude/longitude pair to x and y coordinates in the
* Transverse Mercator projection.  Note that Transverse Mercator is not
* the same as UTM; a scale factor is required to convert between them.
*
* Reference: Hoffmann-Wellenhof, B., Lichtenegger, H., and Collins, J.,
* GPS: Theory and Practice, 3rd ed.  New York: Springer-Verlag Wien, 1994.
*
* Inputs:
*    phi - Latitude of the point, in radians.
*    lambda - Longitude of the point, in radians.
*    lambda0 - Longitude of the central meridian to be used, in radians.
*
* Outputs:
*    xy - A 2-element array containing the x and y coordinates
*         of the computed point.
*
* Returns:
*    The function does not return a value.
*
*/
function MapLatLonToXY (phi, lambda, lambda0, xy)
{
    var N, nu2, ep2, t, t2, l;
    var l3coef, l4coef, l5coef, l6coef, l7coef, l8coef;
    var tmp;

    /* Precalculate ep2 */
    ep2 = (Math.pow (sm_a, 2.0) - Math.pow (sm_b, 2.0)) / Math.pow (sm_b, 2.0);

    /* Precalculate nu2 */
    nu2 = ep2 * Math.pow (Math.cos (phi), 2.0);

    /* Precalculate N */
    N = Math.pow (sm_a, 2.0) / (sm_b * Math.sqrt (1 + nu2));

    /* Precalculate t */
    t = Math.tan (phi);
    t2 = t * t;
    tmp = (t2 * t2 * t2) - Math.pow (t, 6.0);

    /* Precalculate l */
    l = lambda - lambda0;

    /* Precalculate coefficients for l**n in the equations below
       so a normal human being can read the expressions for easting
       and northing
       -- l**1 and l**2 have coefficients of 1.0 */
    l3coef = 1.0 - t2 + nu2;

    l4coef = 5.0 - t2 + 9 * nu2 + 4.0 * (nu2 * nu2);

    l5coef = 5.0 - 18.0 * t2 + (t2 * t2) + 14.0 * nu2
        - 58.0 * t2 * nu2;

    l6coef = 61.0 - 58.0 * t2 + (t2 * t2) + 270.0 * nu2
        - 330.0 * t2 * nu2;

    l7coef = 61.0 - 479.0 * t2 + 179.0 * (t2 * t2) - (t2 * t2 * t2);

    l8coef = 1385.0 - 3111.0 * t2 + 543.0 * (t2 * t2) - (t2 * t2 * t2);

    /* Calculate easting (x) */
    xy[0] = N * Math.cos (phi) * l
        + (N / 6.0 * Math.pow (Math.cos (phi), 3.0) * l3coef * Math.pow (l, 3.0))
        + (N / 120.0 * Math.pow (Math.cos (phi), 5.0) * l5coef * Math.pow (l, 5.0))
        + (N / 5040.0 * Math.pow (Math.cos (phi), 7.0) * l7coef * Math.pow (l, 7.0));

    /* Calculate northing (y) */
    xy[1] = ArcLengthOfMeridian (phi)
        + (t / 2.0 * N * Math.pow (Math.cos (phi), 2.0) * Math.pow (l, 2.0))
        + (t / 24.0 * N * Math.pow (Math.cos (phi), 4.0) * l4coef * Math.pow (l, 4.0))
        + (t / 720.0 * N * Math.pow (Math.cos (phi), 6.0) * l6coef * Math.pow (l, 6.0))
        + (t / 40320.0 * N * Math.pow (Math.cos (phi), 8.0) * l8coef * Math.pow (l, 8.0));

    return;
}

/*
* MapXYToLatLon
*
* Converts x and y coordinates in the Transverse Mercator projection to
* a latitude/longitude pair.  Note that Transverse Mercator is not
* the same as UTM; a scale factor is required to convert between them.
*
* Reference: Hoffmann-Wellenhof, B., Lichtenegger, H., and Collins, J.,
*   GPS: Theory and Practice, 3rd ed.  New York: Springer-Verlag Wien, 1994.
*
* Inputs:
*   x - The easting of the point, in meters.
*   y - The northing of the point, in meters.
*   lambda0 - Longitude of the central meridian to be used, in radians.
*
* Outputs:
*   philambda - A 2-element containing the latitude and longitude
*               in radians.
*
* Returns:
*   The function does not return a value.
*
* Remarks:
*   The local variables Nf, nuf2, tf, and tf2 serve the same purpose as
*   N, nu2, t, and t2 in MapLatLonToXY, but they are computed with respect
*   to the footpoint latitude phif.
*
*   x1frac, x2frac, x2poly, x3poly, etc. are to enhance readability and
*   to optimize computations.
*
*/
function MapXYToLatLon (x, y, lambda0, philambda)
{
    var phif, Nf, Nfpow, nuf2, ep2, tf, tf2, tf4, cf;
    var x1frac, x2frac, x3frac, x4frac, x5frac, x6frac, x7frac, x8frac;
    var x2poly, x3poly, x4poly, x5poly, x6poly, x7poly, x8poly;
	
    /* Get the value of phif, the footpoint latitude. */
    phif = FootpointLatitude (y);
    	
    /* Precalculate ep2 */
    ep2 = (Math.pow (sm_a, 2.0) - Math.pow (sm_b, 2.0))
          / Math.pow (sm_b, 2.0);
    	
    /* Precalculate cos (phif) */
    cf = Math.cos (phif);
    	
    /* Precalculate nuf2 */
    nuf2 = ep2 * Math.pow (cf, 2.0);
    	
    /* Precalculate Nf and initialize Nfpow */
    Nf = Math.pow (sm_a, 2.0) / (sm_b * Math.sqrt (1 + nuf2));
    Nfpow = Nf;
    	
    /* Precalculate tf */
    tf = Math.tan (phif);
    tf2 = tf * tf;
    tf4 = tf2 * tf2;
    
    /* Precalculate fractional coefficients for x**n in the equations
       below to simplify the expressions for latitude and longitude. */
    x1frac = 1.0 / (Nfpow * cf);
    
    Nfpow *= Nf;   /* now equals Nf**2) */
    x2frac = tf / (2.0 * Nfpow);
    
    Nfpow *= Nf;   /* now equals Nf**3) */
    x3frac = 1.0 / (6.0 * Nfpow * cf);
    
    Nfpow *= Nf;   /* now equals Nf**4) */
    x4frac = tf / (24.0 * Nfpow);
    
    Nfpow *= Nf;   /* now equals Nf**5) */
    x5frac = 1.0 / (120.0 * Nfpow * cf);
    
    Nfpow *= Nf;   /* now equals Nf**6) */
    x6frac = tf / (720.0 * Nfpow);
    
    Nfpow *= Nf;   /* now equals Nf**7) */
    x7frac = 1.0 / (5040.0 * Nfpow * cf);
    
    Nfpow *= Nf;   /* now equals Nf**8) */
    x8frac = tf / (40320.0 * Nfpow);
    
    /* Precalculate polynomial coefficients for x**n.
       -- x**1 does not have a polynomial coefficient. */
    x2poly = -1.0 - nuf2;
    
    x3poly = -1.0 - 2 * tf2 - nuf2;
    
    x4poly = 5.0 + 3.0 * tf2 + 6.0 * nuf2 - 6.0 * tf2 * nuf2
    	- 3.0 * (nuf2 *nuf2) - 9.0 * tf2 * (nuf2 * nuf2);
    
    x5poly = 5.0 + 28.0 * tf2 + 24.0 * tf4 + 6.0 * nuf2 + 8.0 * tf2 * nuf2;
    
    x6poly = -61.0 - 90.0 * tf2 - 45.0 * tf4 - 107.0 * nuf2
    	+ 162.0 * tf2 * nuf2;
    
    x7poly = -61.0 - 662.0 * tf2 - 1320.0 * tf4 - 720.0 * (tf4 * tf2);
    
    x8poly = 1385.0 + 3633.0 * tf2 + 4095.0 * tf4 + 1575 * (tf4 * tf2);
    	
    /* Calculate latitude */
    philambda[0] = phif + x2frac * x2poly * (x * x)
    	+ x4frac * x4poly * Math.pow (x, 4.0)
    	+ x6frac * x6poly * Math.pow (x, 6.0)
    	+ x8frac * x8poly * Math.pow (x, 8.0);
    	
    /* Calculate longitude */
    philambda[1] = lambda0 + x1frac * x
    	+ x3frac * x3poly * Math.pow (x, 3.0)
    	+ x5frac * x5poly * Math.pow (x, 5.0)
    	+ x7frac * x7poly * Math.pow (x, 7.0);
    	
    return;
}

/*
* LatLonToUTMXY
*
* Converts a latitude/longitude pair to x and y coordinates in the
* Universal Transverse Mercator projection.
*
* Inputs:
*   lat - Latitude of the point, in radians.
*   lon - Longitude of the point, in radians.
*   zone - UTM zone to be used for calculating values for x and y.
*          If zone is less than 1 or greater than 60, the routine
*          will determine the appropriate zone from the value of lon.
*
* Outputs:
*   xy - A 2-element array where the UTM x and y values will be stored.
*
* Returns:
*   The UTM zone used for calculating the values of x and y.
*
*/
function LatLonToUTMXY (lat, lon, zone, xy)
{
    MapLatLonToXY (lat, lon, UTMCentralMeridian (zone), xy);

    /* Adjust easting and northing for UTM system. */
    xy[0] = xy[0] * UTMScaleFactor + 500000.0;
    xy[1] = xy[1] * UTMScaleFactor;
    if (xy[1] < 0.0)
        xy[1] = xy[1] + 10000000.0;

    return zone;
}

/*
* UTMXYToLatLon
*
* Converts x and y coordinates in the Universal Transverse Mercator
* projection to a latitude/longitude pair.
*
* Inputs:
*	x - The easting of the point, in meters.
*	y - The northing of the point, in meters.
*	zone - The UTM zone in which the point lies.
*	southhemi - True if the point is in the southern hemisphere;
*               false otherwise.
*
* Outputs:
*	latlon - A 2-element array containing the latitude and
*            longitude of the point, in radians.
*
* Returns:
*	The function does not return a value.
*
*/
function UTMXYToLatLon (x, y, zone, southhemi, latlon)
{
    var cmeridian;
    	
    x -= 500000.0;
    x /= UTMScaleFactor;
    	
    /* If in southern hemisphere, adjust y accordingly. */
    if (southhemi)
    y -= 10000000.0;
    		
    y /= UTMScaleFactor;
    
    cmeridian = UTMCentralMeridian (zone);
    MapXYToLatLon (x, y, cmeridian, latlon);
    	
    return;
}
function validaFormatoLatitudLongitud(valor){
	var reg = new RegExp("^\\-?\\d{0,2}(\\.\\d{0,6})?$");
    
	if(!reg.exec(valor)) {
         return 1;
		}
}

function validaLongitudInput(input) {
	var valido = true;	
	var minLength = parseInt($(input).attr('minlength'));	
	if(minLength!=undefined && !isNaN(minLength) && ($(input).val().length>0 && $(input).val().length<minLength ) ){
		valido = false;
    }	
    return valido;
}

function limpiarMensajesValidacion(objeto){
	$(objeto).hide();
	$("input, select, textarea").removeClass("error");
}