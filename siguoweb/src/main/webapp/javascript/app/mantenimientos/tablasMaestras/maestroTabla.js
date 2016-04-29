

$(function() {



    initPopups();
    init();

});


/*
 function queryString( name ){
 var regexS = "[\\?&]"+name+"=([^&#]*)";
 var regex = new RegExp ( regexS );
 var tmpURL = window.location.href;
 var results = regex.exec( tmpURL );
 if( results == null )
 return "";
 else
 return results[1];
 }*/
function init() {
    $('#txtDominio').validCampoNumero(numeros_caracteres);

    $('#btnNuevo').click(function() {
        window.location = baseURL + "pages/maestroTabla/nuevo";
    });

   
    $('#btnBuscarTabla').click(function() {
        procesarGridTablas();
    });
    $('#btnCancelar').click(function() {
        window.location = baseURL + "pages/maestroTabla?tipoBusqueda=1";
    
    });
    $('#btnGuardar').click(function() {
        $("#dialogConfirmacionRegistro").dialog("open");
    });

    if ($("#txtTipoBusqueda").val() !== "" && $("#txtTipoBusqueda").val() === "R") {
        procesarGridTablas();

    }
}

function procesarGridTablas() {
    $("#fieldsetBusqueda").show();
    $("#gridContenedorTablas").html("");
    var grid = $("<table>", {
        "id": "grid"
    });
    var pager = $("<div>", {
        "id": "paginacion"
    });
    $("#gridContenedorTablas").append(grid).append(pager);
    var nombres = ["Dominio", "Nombre"];
    var columnas = [{
            name: "dominio",
            width: 30,
            sortable: false,
            align: "center"

        },
        {
            name: "descripcion",
            width: 50,
            sortable: false,
            align: "center"
        }
    ];

    grid
            .jqGrid({
        url: baseURL + "pages/maestroTabla/find?" + $("#formBusquedaTabla").serialize(),
        datatype: "json",
        mtype: "GET",
        hidegrid: false,
        rowNum: 10,
        pager: "#paginacion",
        emptyrecords: "No se encontraron resultados",
        loadtext: "Cargando",
        colNames: nombres,
        colModel: columnas,
        toppager: true,
        toppagerOnly: true,
        viewrecords: true,
        caption: "",
        height: "auto",
        autowidth: true,
        jsonReader: {
            root: "filas", //la lista de registros a mostrar en el grid
            page: "pagina", //la pagina actual
            total: "total", //total de paginas
            records: "registros", //numero total de registros
            repeatitems: false,
            id: "dominio"
        },
        onRightClickRow: function(rowid, iRow, iCol, e) {
            var row = grid.jqGrid('getRowData', rowid);
            $('#linkVerTabla').attr('href', baseURL + 'pages/maestroTabla/detalle?dominio=' + rowid + '&descripcion=' + row.descripcion);
            $('#linkEditarTabla').attr('href', baseURL + 'pages/maestroTabla/editar?dominio=' + rowid + '&descripcion=' + row.descripcion);
            $('#linkVerColumnas').attr('href', baseURL + 'pages/maestroColumna/inicio?dominio=' + rowid + '&descripcion=' + row.descripcion);
        },
        loadComplete: function(data) {
            $('#contextMenu').parent().remove();
            $('#divContextMenu').html("<ul id='contextMenu'>"
                    + "<li> <a id='linkVerTabla' data-icon='ui-icon-search' title='Ver Detalle'>Consultar</a> </li>"
                    + "<li> <a id='linkEditarTabla' data-icon='ui-icon-pencil' title='Editar'>Editar</a></li>"
                    + "<li> <a id='linkVerColumnas' data-icon='ui-icon-document' title='Ver columnas'>Columnas</a></li>"
                    + "</ul>");
            $('#contextMenu').puicontextmenu({
                target: $('#grid')
            });
        }
    });
    // $("#grid").parents('div.ui-jqgrid-bdiv').css("height","auto");
    /*for(var i=0;i<=mydata.length;i++)
     jQuery("#grid").jqGrid('addRowData',i+1,mydata[i]);   
     
     $("#sp_1_paginacion").html("1");*/

}
/*
 jQuery.extend($.fn.fmatter , {
 accionVer : function(cellvalue, options, rowdata) {
 
 var  sel="<img src=\""+baseURL+"images/edit.png\"  onclick=\"abrirPopup('"+rowdata.descripcion+"','"+rowdata.dominio+"');\"  style=\"cursor: pointer;\" title=\"editar\"/>";
 // var  ver="<img src=\""+baseURL+"images/search.png\"  onclick=\"nuevaColumna('"+rowdata.descripcion+"','"+rowdata.dominio+"');\"  style=\"cursor: pointer;\" title=\"Ver Columnas\"/>";
 
 
 return sel;
 }
 });
 jQuery.extend($.fn.fmatter , {
 accionColumna : function(cellvalue, options, rowdata) {
 var  ver="<img src=\""+baseURL+"images/file_doc.png\"  onclick=\"nuevaColumna('"+rowdata.descripcion+"','"+rowdata.dominio+"');\"  style=\"cursor: pointer;\" title=\"Ver Columnas\"/>";
 
 
 return ver;
 }
 });
 *//*
  function abrirPopup(descripcion, dominio){
  
  $("#dialogMaestroTabla").dialog({title:"Editar Tabla"});
  $("#txtDominio").val(dominio);
  $("#txtDescripcion").val(descripcion);
  $("#txtDominio").prop( "disabled", true );
  $("#dialogMaestroTabla").dialog("open");
  
  
  }
  *//*
   function nuevaColumna(descripcion, dominio){
   
   window.location=baseURL + "pages/maestroColumna/inicio?tabla="+descripcion+"&dominio="+dominio;
   
   
   }*/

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

        $.get(baseURL + "pages/maestroTabla/edit", $("#formEditarTabla").serialize(), function(data) {
            if (data.resultado === 0) {
                mensajeGrowl("info", "Registro actualizado correctamente", "");

            } else {
                mensajeGrowl("error", "Error", data.mensaje);
            }

        });
    });
    $('#btnConfirmacionNo').click(function() {
        $("#dialogConfirmacionRegistro").dialog("close");
    });
    /*
     $("#dialogMaestroTabla").dialog({
     resizable: false,
     draggable: false,
     autoOpen: false,
     height: "auto",
     width: 450,
     modal: true,
     dialogClass: 'dialog'/* ,
     buttons: {
     "Aceptar": function() {
     if(   $("#txtDominio1").val()==""||   $("#txtDescripcion1").val()=="")
     mensajeGrowl("error","Ingrese los campos obligatorios","");
     else
     $("#confirmacionRegistro").dialog("open");
     
     },
     "Cancelar": function() {
     $(this).dialog("close");
     }
     },
     
     });*/
}