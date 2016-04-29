var id=0;
var estaEditandose=0;
$(function() {

      $('#default').puigrowl();
	buscar();
	
//	registrar();
//	actualizar();
	nuevo();
//	regresar();
	limpiar();
//	initPopups();


});
function nuevo() {
    $("#btnNuevo").click(function() {
        if($("#cmbTabla").val()===""){
              mensajeGrowl('error',"Seleccione la tabla", "") ;
              return;
        }
         $("#grid").jqGrid("resetSelection");
         if(estaEditandose===1){
              mensajeGrowl('error',"Cancele la seleccion anterior", "") ;
               alert(id)
               jQuery('#grid').jqGrid('setSelection',id+1); 
              return;
         }
        estaEditandose=1;
        
       
        parameters = {
            rowID: id,
            initdata: {},
            position: "first",
            useDefValues: true,
            //useFormatter: true,
            addRowParams : {extraparam:{save: true,
            saveicon: "ui-icon-disk",
            cancel: true,
            cancelicon: "ui-icon-cancel"}}
            
        };

        $("#grid").jqGrid("addRow", parameters);
        editar(id);
        id=id-1;
//        jQuery("#grid").jqGrid('editRow',0, 
//{ 
//    keys : true, 
//    oneditfunc: function() {
//        alert ("edited"); 
//    }
//});
    //  jQuery("#grid").editRow(0, true);
    // $("#grid").jqGrid('editRow', 0,true);
//        jQuery("#grid").jqGrid('setRowData',0,{idMaestroColumna:{save: true,
//            saveicon: "ui-icon-disk",
//            cancel: true,
//            cancelicon: "ui-icon-cancel"}}); 
//        parameters2 = {
////   edit: true,
////   editicon: "ui-icon-pencil",
////   add: true,
////   addicon:"ui-icon-plus",
//            save: true,
//            saveicon: "ui-icon-disk",
//            cancel: true,
//            cancelicon: "ui-icon-cancel"
////   addParams : {useFormatter : false},
////   editParams : {}
//        };
//        $("#grid").jqGrid('inlineNav', 0, parameters2);
    });
}
function limpiar() {
	$("#btnLimpiar").click(function() {
		limpiarCampos($("#formBusquedaTablas"));
                $("#gridContenedor").html("");  
                estaEditandose=0;
	});

}
function limpiarCampos(form) {
	form.each(function() {
		this.reset();
	});
}
function buscar() {
       
	$("#cmbTabla").change(
			function() {
                                        $("#gridContenedor").html("");   
				        estaEditandose=0;
					var cod = $("#cmbTabla").val();

					if (cod != null && cod != "") {
						procesarGrid();
					} else {

						mensajeGrowl('warn', 'Seleccione la tabla ',
								'Intente de nuevo');
					}
				

			});
}

//function procesarGrid() {
//	$("#gridContenedor").html("");
//	var grid = $("<table>", {
//		"id" : "grid"
//	});
//	var pager = $("<div>", {
//		"id" : "paginacion"
//	});
//	$("#gridContenedor").append(grid).append(pager);
//	var nombres = [ "Descripcion",  "Activo", "" ];
//	var columnas = [ {
//		name : "descripcion",
//		width : 50,
//		sortable : false,
//		editable: true,
//		align : "center"
//	}, {
//		name : "activo",
//		width : 30,
//		sortable : false,
//		align : "center",
//                editable: true,edittype:"checkbox",editoptions: {value:"SI:NO"}
//	},
//            {name: 'idMaestroColumna', width:80, fixed:true, sortable:false,
//                resize:false, formatter:'actions',
//                
//		formatoptions:{editbutton : true,delbutton : false}}
//       ];
//
//	grid
//	.jqGrid({
//				url : baseURL + "pages/maestroColumnaController/find",
//				datatype : "json",
//				postData : {
//					dominio : $("#cmbTabla").val()
//				},
//				hidegrid : false,
//				rowNum : 10,
//				rownumbers : true,
//				pager : "#paginacion",
//				emptyrecords : "No se encontraron registros para los criterios ingresados",
//				loadtext : "Cargando...",
//				colNames : nombres,
//				colModel : columnas,
//				height : 240,
//				viewrecords : true,
//                                loadonce:true,
//				caption : "Listado de Columnas -Tabla "
//						+ $("#cmbTabla option:selected").text(),
//				autowidth : true,
//				jsonReader : {
//					root : "filas", //la lista de registros a mostrar en el grid
//					page : "pagina", //la pagina actual
//					total : "total", //total de paginas
//					records : "registros", //numero total de registros
//					repeatitems : false,
//					id : "idMaestroColumna"
//				},
//                                editurl : 'pages/maestroColumnaController/edit?dominio='+ $("#cmbTabla").val()
//			});
//              
////              $("#btnNuevo").click(function(){
////	    jQuery("#grid").jqGrid('editGridRow',"new",{height:280,reloadAfterSubmit:false, closeAfterAdd :true});
////});
//                        
//}


function procesarGrid() {
	$("#gridContenedor").html("");
	var grid = $("<table>", {
		"id" : "grid"
	});
	var pager = $("<div>", {
		"id" : "paginacion"
	});
	$("#gridContenedor").append(grid).append(pager);
	var nombres = [ "Descripcion",  "Activo", "" ];
	var columnas = [ {
		name : "descripcion",
		width : 50,
		sortable : false,
		editable: true,
		align : "center"
	}, {
		name : "activo",
		width : 30,
		sortable : false,
		align : "center",
                editable: true,edittype:"checkbox",editoptions: {value:"SI:NO"}
	},
            {   name: 'idMaestroColumna', width:80, fixed:true, sortable:false,
                resize:false //, formatter:'actions',
                
		//formatoptions:{editbutton : true,delbutton : false}
            }
       ];

	grid
	.jqGrid({
				url : baseURL + "pages/maestroColumnaController/find",
				datatype : "json",
				postData : {
					dominio : $("#cmbTabla").val()
				},
				hidegrid : false,
				rowNum : 10,
				rownumbers : true,
				pager : "#paginacion",
				emptyrecords : "No se encontraron registros para los criterios ingresados",
				loadtext : "Cargando...",
				colNames : nombres,
				colModel : columnas,
				height : 240,
				viewrecords : true,
                                loadonce:true,
				caption : "Listado de Columnas -Tabla "
						+ $("#cmbTabla option:selected").text(),
				autowidth : true,
				jsonReader : {
					root : "filas", //la lista de registros a mostrar en el grid
					page : "pagina", //la pagina actual
					total : "total", //total de paginas
					records : "registros", //numero total de registros
					repeatitems : false,
					id : "idMaestroColumna"
				},
//                                editurl : 'pages/maestroColumnaController/edit?dominio='+ $("#cmbTabla").val()
//			});
               gridComplete: function(){
//     alert("ids0");
      var ids =   jQuery("#grid").jqGrid('getDataIDs'); 
      var be;
    //  alert("ids"+ids);
      for(var i=0;i < ids.length;i++){ 
          var cl = ids[i];
          verEditar(cl); } //+se+ce
     },
        editurl:  'pages/maestroColumnaController/edit?dominio='+ $("#cmbTabla").val()
    });

                        
}
function verEditar(cl){
   
       var be="<div style=\"cursor: pointer;\" title=\"Editar\"><span onclick=\"editar('"+cl+"');\" class=\"ui-icon ui-icon-pencil\" /></span></div>"
            
           // be="<img src=\""+baseURL+"images/pencil-16.png\"  onclick=\"editar('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Editar\"/>";
          jQuery("#grid").jqGrid('setRowData',cl,{idMaestroColumna:be});
}

function editar(cl){
     var se,ce;
     estaEditandose=1;
     jQuery('#grid').editRow(cl);
       var se="<div class=\"ui-pg-div ui-inline-save\" style=\"float: left; cursor: pointer;\" title=\"Grabar\"><span onclick=\"guardarEdit('"+cl+"');\" class=\"ui-icon ui-icon-disk\" /></span></div>"
      var ce="<div class=\"ui-pg-div ui-inline-cancel\"  style=\"float: left; cursor: pointer;\" title=\"Cancelar\"><span onclick=\"cancelar('"+cl+"');\" class=\"ui-icon ui-icon-cancel\" /></span></div>"
      
     
//     se="<img src=\""+baseURL+"images/ok-sign-16.png\"  onclick=\"guardarEdit('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Grabar\"/>";
//     ce="<img src=\""+baseURL+"images/minus-sign-16.png\"  onclick=\"cancelar('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Cancelar\"/>";
    jQuery("#grid").jqGrid('setRowData',cl,{idMaestroColumna:se+ce});    
    
}
function cancelar(cl){
    
    estaEditandose=0;
   alert("cancelar:"+cl);
//    jQuery('#grid').jqGrid('setSelection',cl); 
    jQuery('#grid').restoreRow(cl);
    restoreparameters = {
	"afterrestorefunc" : null
}
 
jQuery("#grid").jqGrid('restoreRow',cl,  restoreparameters);
//     alert($('#grid').length);
      verEditar(cl);
//     var be="<img src=\""+baseURL+"images/pencil-16.png\"  onclick=\"editar('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Editar\"/>";
//     jQuery("#grid").jqGrid('setRowData',cl,{idMaestroColumna:be});
         
}
function guardarEdit(cl){
    
    $("#confirmacionRegistro").dialog({
        resizable: false,
        draggable: true,
        autoOpen: true,
        height: 200,
        width: 300,
       
        modal: true,
        buttons: {
            "Aceptar": function(){
                $(this).dialog("close");
            
             jQuery("#grid").jqGrid('saveRow',cl, checksave);
             verEditar(cl);
//                var be="<div><span onclick=\"editar('"+cl+"');\" class=\"ui-icon ui-icon-pencil\" title=\"Editar\"/></span></div>"
//               // var be="<img src=\""+baseURL+"images/pencil-16.png\"  onclick=\"editar('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Editar\"/>";
//               jQuery("#grid").jqGrid('setRowData',cl,{idMaestroColumna:be});
              estaEditandose=0;
                procesarGrid();  
                 
            },
            "Cancelar": function(){
                $(this).dialog("close");
                cancelar(cl);
            }
        }
    });
  
   
}
function checksave(result) {
    
      if(result.resultado == 0){
                      estaEditandose=0;
                        mensajeGrowl('info', 'Se registró ', '');
                            
                    } else{
                 
                        mensajeGrowl('error',"Error en el insertar", result.errores) ;
                    }
    }
    