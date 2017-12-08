/**
 * Resumen
 * Objeto                 : mantenimientoCilindroCl.js
 * Descripción            : JavaScript que maneja inserción y modificación de los mantenimientos Cilindro CL.
 * Fecha de Creación      : 23/10/2017.
 * PR de Creación         : REQF-006 - BITMINDS.
 * Autor                  : BITMINDS CONSULTORS SAC.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */

var mantenimientoCilindroCl = {
    validaGuardarMantenimiento: function(accion, validarIdProductoSel) {
        var validar = $('#formMantenimientoCilindroCl').validateAllForm("#validaMsjMantenimientoCilindroCl");
        var pregunta = "";
        validarIdProductoSel.hide();
        validarIdProductoSel.html("");
        switch (accion) {
            case constant.accion.insertar:
                pregunta = constant.preguntaConfirmacion.save;
                break;
            case constant.accion.modificar:
                pregunta = constant.preguntaConfirmacion.edit;
                break;
        }
        if (validar) {
            if (!$("#idProductoSel").val() == "") {
                validarIdProductoSel.hide();
                validarIdProductoSel.html("");
                confirmer.open(pregunta,"mantenimientoCilindroCl.guardarMantenimiento('"+accion+"')");
            } else {
                validarIdProductoSel.show();
                validarIdProductoSel.focus();
                validarIdProductoSel.html("* No se ha seleccionado un producto.");
            }
        }
    },
    guardarMantenimiento: function (accion) {
        var data = {
            accion: accion,
            idCilindroCl: $("#idCilindroClSel").val(),
            'idUnidadSupervisada.idUnidadSupervisada': $("#IdUnidadSupervisada").val(),
            capacidad: $("#capacidad").val(),
            'idProducto.idProducto': $("#idProductoSel").val(),
            'idTipoEstado.idMaestroColumna': $("#idTipoEstado").val(),
        }

        $.ajax({
            url:baseURL + "pages/cilindroCl/guardarMantenimientoCilindroCl",
            type:'post',
            async:false,
            dataType:'json',
            data: data,
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    $("#dialogMantenimientoCilindroCl").dialog("destroy");
                    cilindroCl.grid("CilindroCl");
                }else{
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
};
var producto = {
    grid: function (accion, gridId) {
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
            idProducto : $("#idProductoSel").val(),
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
            mtype: 'GET',
            pager: "#paginacion" + gridId,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: colNames,
            colModel: colModel,
            height: "auto",
            viewrecords: true,
            caption: "Listado de Productos",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idProducto"
            },
            onSelectRow: function (rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function (rowid, iRow, iCol, e) {
            },
            loadComplete: function (data) {
            }
        });
    },
    abrirBuscarProducto: function() {
        var data = {};
        $.ajax({
            url:baseURL + "pages/cilindroCl/abrirBuscarProducto",
            type:'post',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogBuscarProducto").html(data);
                $("#dialogBuscarProducto").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "500px",
                    position: ['center', 'top+55'],
                    modal: true,
                    dialogClass: 'dialog',
                    title: "Buscar Producto"
                });
            },
            error:errorAjax
        });
    }
};
$(function(){
    var validarIdProductoSel = $('#validaMsjMantenimientoCilindroCl');
    $("#btnAbrirBuscarProducto").click(function () {
        validarIdProductoSel.hide();
        validarIdProductoSel.html("");
        producto.abrirBuscarProducto();
    });
    $('#btnGuardarMantenimiento').click(function(){
        mantenimientoCilindroCl.validaGuardarMantenimiento(constant.accion.insertar, validarIdProductoSel);
    });
    $('#btnEditarMantenimiento').click(function(){
        mantenimientoCilindroCl.validaGuardarMantenimiento(constant.accion.modificar, validarIdProductoSel);
    });
    $('#btnCerrarMantenimiento').click(function(){
        $('#dialogMantenimientoCilindroCl').dialog('destroy');
        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
        $("link[href*='bootstrap.min.css']").remove();
    });
    var capacidadMaximaCilindroCL = {
        allowNumeric  		: true,
        max					: 55,
        min					: 1,
        allowMinus: false,
    };
    $('#capacidad').numeric(capacidadMaximaCilindroCL);
    producto.grid(constant.accion.insertar,"Producto");
    confirmer.start();
});