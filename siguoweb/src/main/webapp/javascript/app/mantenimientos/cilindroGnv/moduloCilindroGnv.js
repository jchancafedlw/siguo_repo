/**
 * Resumen
 * Objeto                 : moduloCilindroGnv.js
 * Descripción            : JavaScript que maneja inserción de modulos Cilindro GNV.
 * Fecha de Creación      : 23/10/2017.
 * PR de Creación         : REQF-005 - BITMINDS.
 * Autor                  : BITMINDS CONSULTORS SAC.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */

var cilindroGnvModulo = {
    grid: function (gridId) {
        var colNames = [
            "idModulo", "Nº de Módulo", "Cantidad de Cilindros", "Capacidad Total del Módulo"
        ];
        var colModel = [
            { name : "idModulo", width : 80, sortable : false, hidden: true, align : "center" },
            { name : "numeroFmt", width : 130, sortable : false, hidden: false, align : "center" },
            { name : "numeroCilindros", width : 140, sortable : false, hidden: false, align : "center" },
            { name : "capacidadTotal", width : 160, sortable : false, hidden: false, align : "center" }
        ];
        var url = baseURL + "pages/cilindroGnv/buscarCilindroGnvModulo";
        var postData = {
          idUnidadSupervisada: $("#IdUnidadSupervisada").val()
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
            caption: "Listado de Modulos Cilindro de GNV",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "id" + gridId
            },
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkEliminarCilindroGnvModulo').attr('onClick', 'cilindroGnvModulo.validarEliminar("' + rowid +'")');
                $('#contextMenuCilindroGnvModulo li a[value="EL-ALMACENAMIENTO"]').html($('#divEnlaceTagEliminarCilindroGnvModulo').html());
            },
            loadComplete: function(data){
                $('#contextMenuCilindroGnvModulo').parent().css('opacity',1);
                $('#contextMenuCilindroGnvModulo').parent().remove();
                if($('#tipo').val()!='CO'){
                    $('#divContextMenuCilindroGnv').html("<ul id='contextMenuCilindroGnvModulo'>"
                        +"<li> <a id='linkEliminarCilindroGnvModulo' value='EL-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }else{
                    /*
                    $('#divContextMenuCilindroGnv').html("<ul id='contextMenuCilindroGnv'>"
                        +"<li> <a id='linkConsultarCilindroGnv' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                    */
                }
                $('#contextMenuCilindroGnvModulo').puicontextmenu({
                    target: $('#gridCilindroGnvModulo')
                });

                $('#correlativoCilindroGnvModulo').val(data.registros+1);
                $('#numeroModulo').val($('#correlativoCilindroGnvModulo').val());
            }
        });
    },
    guardarModulo: function (accion) {
        var data = {
            accion: accion,
            "idUnidadSupervisada.idUnidadSupervisada": $("#IdUnidadSupervisada").val(),
            "idActividad.idActividad": $("#IdActividad").val(),
            // idTipoCilindro: $("#idTipoCilindro").val(),
            "idTipoCilindro.idMaestroColumna": "1204"
        };

        $.ajax({
            url:baseURL + "pages/cilindroGnv/guardarModuloCilindroGnv",
            type:'post',
            async:false,
            dataType:'json',
            data: data,
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    cilindroGnvModulo.grid("CilindroGnvModulo");
                }else{
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    },
    validarEliminar: function (rowid){
        confirmer.open(constant.preguntaConfirmacion.remove,"cilindroGnvModulo.procesarEliminar('"+rowid+"')");
    },
    procesarEliminar: function (rowid){
        var row = $('#gridCilindroGnvModulo').jqGrid('getRowData', rowid);
        var data = {
            idModulo: row.idModulo,
            "idUnidadSupervisada.idUnidadSupervisada": $("#IdUnidadSupervisada").val()
        };
        $.ajax({
            url:baseURL + "pages/cilindroGnv/deleteCilindroGnvModulo",
            type:'post',
            async:false,
            dataType:'json',
            data: data,
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    cilindroGnvModulo.grid("CilindroGnvModulo");
                }else {
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
}
$(function(){
    $('#btnGuardarModulo').click(function(){
        cilindroGnvModulo.guardarModulo(constant.accion.insertar);
    });
    $('#btnCerrarModulo').click(function(){
        $('#dialogModuloCilindroGnv').dialog('destroy');
        cilindroGnv.grid("CilindroGnv");
    });
    cilindroGnvModulo.grid("CilindroGnvModulo");
    confirmer.start();
});
