
$(function() {

    $('#default').puigrowl();
 
    nuevo();
    procesarGrid();
    initPopups();
//   initPopupsPui();
    regresar();
    guardar();
    $('#txtCodigo').validCampoNumero(numeros_caracteres);

});


function regresar() {
    $('#btnRegresarListado').click(function() {
        window.location = baseURL + 'pages/maestroColumna/inicio?dominio=' + $("#txtDominio").val() + '&descripcion=' + $("#txtDescripcionTabla").val();

    });

    $('#btnRegresar').click(function() {
        window.location = baseURL + "pages/maestroTabla?tipoBusqueda=1";
    });
}
function guardar() {
    $('#btnGuardar').click(function() {
        if ($("#txtDescripcion").val() === "" || $("#txtDescripcionTabla").val() === "")
            mensajeGrowl("error", "Ingrese los campos obligatorios", "");
        else
            $("#dialogConfirmacionRegistro").dialog("open");
    });

}
/*
 function regresar() {
 $('#btnRegresar').puibutton({
 
 icon: 'ui-icon-arrowreturnthick-1-w'
 
 });
 $('#btnRegresar').click(function(){
 window.location=baseURL + "pages/maestroTabla";
 });
 
 //    $("#btnLimpiar").click(function() {
 ////		limpiarCampos($("#formBusquedaTablas"));
 //        $("#cmbTabla").val("");
 //        $("#gridContenedor").html("");
 //        estaEditandose = 0;
 //    });
 
 }*/
function nuevo() {


    $("#btnNuevo").click(function() {
        window.location = baseURL + "pages/maestroColumna/nuevo?dominio=" + $("#txtDominio").val() + "&descripcion=" + $("#txtDescripcion").val();
    });


}
function procesarGrid() {

    $("#gridContenedor").html("");
    var grid = $("<table>", {
        "id": "grid"
    });
    var pager = $("<div>", {
        "id": "paginacion"
    });
    $("#gridContenedor").append(grid).append(pager);
    var nombres = ["Descripcion", "Código", "Activo", "Editar"];
    var columnas = [{
            name: "descripcion",
            width: 50,
            sortable: false,
//		editable: true,
            align: "center"
        },
        {
            name: "codigo",
            width: 50,
            sortable: false,
//		editable: true,
            align: "center"
        }, {
            name: "activo",
            width: 30,
            sortable: false,
            align: "center",
            hidden: true
//                editable: true,edittype:"checkbox",editoptions: {value:"SI:NO"}
        },
        {name: 'idMaestroColumna',
            width: 30, // fixed:true, sortable:false,
            //  resize:false, //, formatter:'actions',
            align: "center",
            hidden: true
                    // formatter: 'accionEdit'
                    //formatoptions:{editbutton : true,delbutton : false}
        }
    ];

    grid
            .jqGrid({
        url: baseURL + "pages/maestroColumna/find",
        datatype: "json",
        //datatype: "local",
        postData: {
            dominio: $("#DominioSel").html()
        },
        hidegrid: false,
        rowNum: 10,
        rownumbers: true,
        pager: "#paginacion",
        emptyrecords: "No se encontraron registros para los criterios ingresados",
        loadtext: "Cargando...",
        colNames: nombres,
        colModel: columnas,
        height: "auto",
        viewrecords: true,
        loadonce: true,
        caption: "",
        toppager: true,
        toppagerOnly: true,
        autowidth: true,
        rowattr: function(rd) {//alert(rd.activo) 
            if (rd.activo === "NO") { // verify that the testing is correct in your case

                return {"class": "disabled-row"};
            }
        },
        onSelectRow: function(rowid, status) {
            grid.resetSelection();
        },
        jsonReader: {
            root: "filas", //la lista de registros a mostrar en el grid
            page: "pagina", //la pagina actual
            total: "total", //total de paginas
            records: "registros", //numero total de registros
            repeatitems: false,
            id: "idMaestroColumna"
        }
        , onRightClickRow: function(rowid, iRow, iCol, e) {
            //  var row = grid.jqGrid ('getRowData', rowid);
            $('#linkVerColumna').attr('href', baseURL + 'pages/maestroColumna/detalle?idMaestroColumna=' + rowid);
            $('#linkEditarColumna').attr('href', baseURL + 'pages/maestroColumna/editar?idMaestroColumna=' + rowid);

        },
        loadComplete: function(data) {
            $('#contextMenu').parent().remove();
            $('#divContextMenu').html("<ul id='contextMenu'>"
                    + "<li> <a id='linkVerColumna' data-icon='ui-icon-search' title='Ver Detalle'>Consultar</a> </li>"
                    + "<li> <a id='linkEditarColumna' data-icon='ui-icon-pencil' title='Editar'>Editar</a></li>"

                    + "</ul>");
            $('#contextMenu').puicontextmenu({
                target: $('#grid')
            });
        }
    });
    /*
     if(dominio=="ASEGURADORA")   {
     for(var i=0;i<=mydata.length;i++)
     jQuery("#grid").jqGrid('addRowData',i+1,mydata[i]);   
     } 
     else{ if(dominio=="TIPO_PRODUCTO")
     for(var i=0;i<=mydata2.length;i++)
     jQuery("#grid").jqGrid('addRowData',i+1,mydata2[i]);    
     }
     $("#sp_1_paginacion").html("1");
     */
}

//function accionEdit(id) {
//	var eliminar="<img src=\""+baseURL+"/images/eliminar.gif\" onclick=\"eliminarPoliza("+id+");\" style=\"cursor: pointer;\" alt=\"eliminar\"/>";
// var editar = "<img src=\"images/editar.gif\" onclick=\"abrirPopup(" + id + ");\" style=\"cursor: pointer;\" alt=\"editar\"/>";
//return editar;
//}
/*
 jQuery.extend($.fn.fmatter , {
 accionEdit : function(cellvalue, options, rowdata) {
 var  sel="<img src=\"images/edit.png\"  onclick=\"abrirPopup("+rowdata.idMaestroColumna+",'"+rowdata.descripcion+"'"+",'"+rowdata.activo+"');\"  style=\"cursor: pointer;\" alt=\"editar\"/>";
 return sel;
 }
 });*/
/*
 function abrirPopup(id, descripcion, activo ) {
 
 var titulo;
 if (id == 0) {
 titulo = "Registrar Columna";
 accion = "add";
 $('#trActivo').hide();
 $("#txtDescripcion").val("")
 } else {
 $('#trActivo').show();
 titulo = "Actualizar Columna";
 accion = "edit";
 if(activo=="SI")
 { $('#txtActivo').puicheckbox('check');    
 //$('#txtActivo').attr('checked',true);
 }else
 $('#txtActivo').puicheckbox('option','checked',true);  
 //$('#txtActivo').attr('checked',false);
 $("#idMaestroColumna").val(id)		;				 
 // $("#txtActivo").val(activo)					  
 $("#txtDescripcion").val(descripcion)
 
 }
 
 
 
 //   $.post(baseURL + "/pages/maestroColumna/abrirPopup", {idMaestroColumna: id, dominio: $("#cmbTabla").val()}, function(html) {
 
 //$("#dialogMaestro").html(html);
 //alert($("#cmbTabla option:selected").text());
 
 $("#txtDominio").val(dominio);
 
 //iniciarFechas(); 
 //alert($("#spanSelected").length)
 $("#spanSelected").html(tabla);
 //setTimeout('$("#spanSelected").html($("#cmbTabla option:selected").text());', 2000);
 $("#dialogMaestro").dialog({title: titulo});
 $("#dialogMaestro").dialog("open");
 //  $('input').puiinputtext();  
 //  $('input[type="checkbox"]').puicheckbox();  
 
 //        $("#dialogMaestro").puidialog({title: titulo});
 //        $("#dialogMaestro").puidialog("show");
 //    });
 
 
 
 }
 */
function initPopups() {
    $("#dialogConfirmacionRegistro").dialog({
        resizable: false,
        draggable: false,
        autoOpen: false,
        height: "auto",
        minHeight: 20,
        maxWidth: 500,
        dialogClass: 'dialog',
        modal: true


    });
    $('#btnConfirmacionSi').click(function() {
        $("#dialogConfirmacionRegistro").dialog("close");

        $.get(baseURL + "pages/maestroColumna/edit", $("#formEditarColumna").serialize(), function(data) {
            if (data.resultado === 0) {
                mensajeGrowl("info", "Registro modificado correctamente", "");

            } else {
                mensajeGrowl("error", "Error", data.mensaje);
            }

        });
    });
    $('#btnConfirmacionNo').click(function() {
        $("#dialogConfirmacionRegistro").dialog("close");
    });
    /* $("#dialogMaestro").dialog({
     resizable: false,
     draggable: false,
     autoOpen: false,
     height: "auto",
     width: 450,
     modal: true,
     dialogClass: 'dialog' ,
     buttons: {
     "Aceptar": function() {
     //  $(this).dialog("close");
     if(   $("#txtDescripcion").val()=="")
     mensajeGrowl("error","Ingrese los campos obligatorios","");
     else
     $("#confirmacionRegistro").dialog("open");
     //$("#txtAseguradora").val($("#cboAseguradora option:selected").text())
     //                $.get(baseURL + accion, $("#formBusquedaTablas").serialize(), function(data) {
     //                    if (data.resultado == 0) {
     //                        mensajeGrowl("success", "Registro ingresado correctamente", "");
     //                        procesarGrid();
     //
     //                    } else {
     //                        mensajeGrowl("error", "Error", "");
     //                    }
     //                });
     },
     "Cancelar": function() {
     $(this).dialog("close");
     }
     },
     open: function() {
     $('.ui-dialog-buttonpane').find('button:contains("Aceptar")').button({
     icons: {
     primary: 'ui-icon-disk'
     }
     })
     $('.ui-dialog-buttonpane').find('button:contains("Cancelar")').button({
     icons: {
     primary: 'ui-icon-close'
     }
     })
     }
     
     });*/
}
/*
 function initPopupsPui() {
 $("#dialogMaestro").puidialog({
 //        resizable: false,
 //        draggable: false,
 //        autoOpen: false,
 height: "auto",
 width: 450,
 modal: true,
 buttons: [{
 text: 'Aceptar',  
 icon: 'ui-icon-disk',  
 click: function()
 //"Aceptar": function() 
 {
 $(this).puidialog("hide");
 //$("#txtAseguradora").val($("#cboAseguradora option:selected").text())
 $.get(baseURL + accion, $("#formBusquedaTablas").serialize(), function(data) {
 if (data.resultado == 0) {
 mensajeGrowl("success", "Registro ingresado correctamente", "");
 procesarGrid();
 
 } else {
 mensajeGrowl("error", "Error", "");
 }
 });
 } }, {
 text: 'Cancelar',  
 icon: 'ui-icon-close',  
 click: function()   
 //            "Cancelar": function()
 {
 $(this).puidialog("hide");
 }
 } ]  
 });
 }*/

