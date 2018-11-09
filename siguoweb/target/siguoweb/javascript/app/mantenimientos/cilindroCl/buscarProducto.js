/**
 * Resumen
 * Objeto                 : buscarProdcuto.js
 * Descripción            : .
 * Fecha de Creación      : 30/10/2017.
 * PR de Creación         : REQF-007 - BITMINDS.
 * Autor                  : BITMINDS CONSULTORS SAC.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */
var buscarProducto = {
    grid: function (gridId) {
        var colNames = [
            "idProducto", "Código", "Nombre Corto", "Nombre Largo"
        ];
        var colModel = [
            { name : "idProducto", width : 80, sortable : false, hidden: true, align : "center" },
            { name : "codigo", width : 130, sortable : false, hidden: false, align : "center" },
            { name : "nombreCorto", width : 140, sortable : false, hidden: false, align : "center" },
            { name : "nombreLargo", width : 160, sortable : false, hidden: false, align : "center" }
        ];
        var url = baseURL + "pages/cilindroCl/buscarProducto";
        var postData = {
            nombreLargo : $("#nombreLargo").val(),
            nombreCorto : $("#nombreCorto").val()
        };
        var grid = $("<table>", {
            "id": "grid"+gridId
        });
        var pager = $("<div>", {
            "id": "paginacion"+gridId
        });
        $("#gridContainer"+gridId).html("");
        $("#gridContainer"+gridId).append(grid).append(pager);
        grid.jqGrid({
            url: url,
            datatype: "json",
            postData: postData,
            hidegrid: false,
            rowNum: 5,
            mtype:'GET',
            pager: "#paginacion"+gridId,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: colNames,
            colModel: colModel,
            height: "auto",
            viewrecords: true,
            caption: "Búsqueda de Productos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idProducto"
            },
            onSelectRow: function(rowid, status) {
                $('#idProductoSel').val(rowid);
                if ($("#btnSeleccionar").prop('disabled')) {
                    $("#btnSeleccionar").prop("disabled", false);
                    $("#btnSeleccionar").removeClass("btn_disable");
                }
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
            },
            loadComplete: function(data){
            }
        });
    }
};
$(function(){
    $("#btnBuscarProducto").click(function () {
        buscarProducto.grid("BuscarProducto");
    });
    $("#btnSeleccionar").click(function () {
        producto.grid("","Producto");
        $('#dialogBuscarProducto').dialog('destroy');
    })
    $("#btnCerrarBuscarProducto").click(function () {
        $('#dialogBuscarProducto').dialog('destroy');
    })
    $("#btnSeleccionar").prop("disabled", true);
    $("#btnSeleccionar").addClass("btn_disable");
    buscarProducto.grid("BuscarProducto");
});