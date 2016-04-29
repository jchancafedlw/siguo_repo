//var baseURL = "/siguoweb/";

$(function() {
    panelBusqueda();
    botonCrear();
     if($("#txtTipoBusqueda").val()!==""&& $("#txtTipoBusqueda").val()==="R"){
             procesarGrid(); 
       
    }
});

function botonCrear() {
    
         $('#btnNuevo').click(function(){
		     window.location=baseURL + "pages/mantenimientos/modulos/nuevo";
       });
}

function panelBusqueda() {
    
      $('#btnBusquedaNormal').click(function(){
                   
		     procesarGrid();
                     
       });
     
   
}

function procesarGrid() {
     $("#fieldsetBusqueda").show();
    $("#gridContenedor").html("");
    var grid = $("<table>", {
        "id": "grid"
    });
    var pager = $("<div>", {
        "id": "paginacion"
    });
    $("#gridContenedor").append(grid).append(pager);
    var nombres = [  'NOMBRE','RUTA', 'ACTIVO', ' '];
    var columnas = [
       
      
        {   index:'descripcion',
            name: "descripcion",
            width: 200,
            sortable: false,
            align: "center"
        },
          { index:'ruta',
            name: "ruta",
            width: 200,
            sortable: false,
            align: "center"
        },
        {   index:'activo',
            name: "activo",
            width: 100,
            sortable: false,
            align: "center",
            hidden: true
          //  formatter: estadoActivo
        },
        {   index:'idModulo',
            name: "idModulo",
            width: 20,
             hidden: true,
            sortable: false,
            align: "center"
           // formatter: accion
        }

    ];
    grid.jqGrid({
        url: baseURL + "pages/mantenimientos/modulos/find?" + $("#formBusqueda").serialize(),
        datatype: "json",
        mtype: "GET",
        /*postData: {
         ruta: $("#txtRuta").val(),
         descripcion: $("#txtDescripcion").val()
         },*/
        rownumbers: true,
        hidegrid: false,
        rowNum: 10,
        pager: "#paginacion",
        emptyrecords: "No se encontraron resultados",
        loadtext: "Cargando",
        colNames: nombres,
        colModel: columnas,
        height: "auto",
        viewrecords: true,
        caption: "",
        autowidth: true,
        toppager: true,
        toppagerOnly: true,
//        sortname: 'descripcion',
//        sortorder: "desc",
        jsonReader: {
            root: "filas", //la lista de registros a mostrar en el grid
            page: "pagina", //la pagina actual
            total: "total", //total de paginas
            records: "registros", //numero total de registros
            repeatitems: false,
            id: "idModulo"
        },
        rowattr: function(rd) {//alert(rd.activo) 
            if (rd.activo === "NO") { // verify that the testing is correct in your case

                return {"class": "disabled-row"};
            }
        },
        onRightClickRow: function(rowid, iRow, iCol, e) {
                     
            $('#linkVerModulo').attr('href', baseURL + 'pages/mantenimientos/modulos/detalle?idModulo=' + rowid );
            $('#linkEditarModulo').attr('href', baseURL + 'pages/mantenimientos/modulos/editar?idModulo=' + rowid );

        },
        loadComplete: function(data) {
            $('#contextMenu').parent().remove();
            $('#divContextMenu').html("<ul id='contextMenu'>"
                    + "<li> <a id='linkVerModulo' data-icon='ui-icon-search' title='Ver Detalle'>Consultar</a> </li>"
                    + "<li> <a id='linkEditarModulo' data-icon='ui-icon-pencil' title='Editar'>Editar</a></li>"

                    + "</ul>");
            $('#contextMenu').puicontextmenu({
                target: $('#grid')
            });
        }
    });
}
/*
function estadoActivo(activo) {
    return activo;
}

function accion(id) {
    var detalle = "<img src=\"" + baseURL + "images/buscar.gif\" onclick=\"detalle(" + id + ");\" style=\"cursor: pointer;\" alt=\"detalle\"/>";
    var editar = "<img src=\"" + baseURL + "images/editar.gif\" onclick=\"editar(" + id + ");\" style=\"cursor: pointer;\" alt=\"editar\"/>";
    return editar + detalle;
}


jQuery.extend($.fn.fmatter, {
    currencyFmatterVer: function(cellvalue, options, rowdata) {
        var consulta;

        consulta = "<img src=\"" + baseURL + "images/buscar.gif\"  onclick=\"window.location.assign('/unidadOperativa/pages/consultaController/verDetalle?idUnidadOperativa=" + rowdata.unidadOperativa + "')\"  style=\"cursor: pointer;\" title=\"Ver detalles\"/>";

        return consulta;
    }
});
*/
/*

function detalle(id) {
    var URL = baseURL + "pages/mantenimientos/modulos/detalle/" + id;
    $.get(URL, function(data) {
        $('#dialogDetalleModulo').html(data);
        $("#dialogDetalleModulo").dialog({
            title: "Detalle Modulo",
            resizable: false,
            closable: false,
            draggable: true,
            autoOpen: true,
            width: 'auto',
            modal: true,
            buttons:
                    {
                        "Salir": function() {
                            $(this).dialog("close");
                        }
                    }
        });
    });
}*/
/*
function editar(id) {
    var URL = baseURL + "pages/mantenimientos/modulos/editar/" + id;
    $.get(URL, function(data) {
        $('#dialogDetalleModulo').html(data);
        $("#dialogDetalleModulo").dialog({
            title: "Editar Modulo",
            resizable: false,
            draggable: true,
            autoOpen: true,
            width: 'auto',
            modal: true,
            buttons:
                    {
                        "Aceptar": function() {
                            $(this).dialog("close");
                        },
                        "Cancelar": function() {
                            $(this).dialog("close");
                        }
                    }
        });
    });
}*/
/*
function crear() {
    var URL = baseURL + "pages/mantenimientos/modulos/crear";
    $.get(URL, function(data) {
        $('#dialogDetalleModulo').html(data);
        $("#dialogDetalleModulo").dialog({
            title: "Nuevo Modulo",
            resizable: false,
            draggable: true,
            autoOpen: true,
            width: 'auto',
            modal: true,
            buttons:
                    {
                        "Aceptar": function() {
                            $.post(baseURL + "pages/mantenimientos/modulos/create", $("#frmNuevoModulo").serialize(), function(data) {
                                if (data.resultado == 0) {
                                    mensajeGrowl("info", "Registro ingresado correctamente", "");
                                    //procesarGrid();
                                    // $("#dialogMaestro").dialog("close");

                                } else {
                                    mensajeGrowl("error", "Error", "");
                                }
                            });


                            $(this).dialog("close");
                        },
                        "Cancelar": function() {
                            $(this).dialog("close");
                        }
                    }
        });
    });
}

*/