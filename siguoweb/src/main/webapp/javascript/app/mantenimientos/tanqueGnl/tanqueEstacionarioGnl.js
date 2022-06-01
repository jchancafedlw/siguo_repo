var TIPO_TANQUE_ESTACIONARIO = 'EST';

var mainTanqueEstacionarioGnl = {
    gridTanqueGnl: function(gridId) {
        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
        $("link[href*='bootstrap.min.css']").remove();

        var nombres = [
            'idTanqueGnl', 'Tanque Nº', 'Mes - A\u00F1o de Fabricaci\u00F3n', 'Nº Serie', 'Tipo Tanque', 'Volumen Nominal (m3 de agua)',
        ];
        var columnas = [
            { name : "idTanqueGnl", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "numero", width : 70, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 170, sortable : false, hidden: false, align : "center", formatter: mainTanqueEstacionarioGnl.mesAnioColumnFormatter },
            { name : "numeroSerie", width : 150, sortable : false, hidden: false, align : "center" },
            { name : "subtipoTanque", width : 150, sortable : false, hidden: false, align : "center" },
            { name : "volumenNominal", width : 120, sortable : false, hidden: false, align : "center" },
        ];
        var url = "/siguoweb/pages/tanqueGnl/buscarTanquesGnl";
        $("#gridContenedor"+gridId).html("");
        var grid = $("<table>", {
            "id": "grid"+gridId
        });
        var pager = $("<div>", {
            "id": "paginacion"+gridId
        });
        $("#gridContenedor"+gridId).append(grid).append(pager);

        grid.jqGrid({
            url: url,
            datatype: "json",
            postData: {
                idUnidadSupervisada: $('#IdUnidadSupervisada').val(),
                tipoTanque: TIPO_TANQUE_ESTACIONARIO
            },
            hidegrid: false,
            rowNum: 5,
            mtype:'GET',
            pager: "#paginacion"+gridId,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: nombres,
            colModel: columnas,
            height: "auto",
            viewrecords: true,
            caption: "Listado de Tanques Estacionarios de GNL",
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
                $('#linkConsultarTanqueEstacionarioGnl').attr('onClick', 'mainTanqueEstacionarioGnl.abrirDialogMantenimientoTanqueGnl("consultar","'+rowid +'","gridTanqueGnl")');
                $('#linkEditarTanqueEstacionarioGnl').attr('onClick', 'mainTanqueEstacionarioGnl.abrirDialogMantenimientoTanqueGnl("modificar","'+rowid +'","gridTanqueGnl")');
                $('#linkEliminarTanqueEstacionarioGnl').attr('onClick', 'mainTanqueEstacionarioGnl.validarEliminarTanqueGnl("' + rowid +'")');
                $('#contextMenuTanqueEstacionarioGnl li a[value="CO-ALMACENAMIENTO"]').html($('#divLinkTagConsultarTanqueEstacionarioGnl').html());
                $('#contextMenuTanqueEstacionarioGnl li a[value="MO-ALMACENAMIENTO"]').html($('#divLinkTagEditarTanqueEstacionarioGnl').html());
                $('#contextMenuTanqueEstacionarioGnl li a[value="EL-ALMACENAMIENTO"]').html($('#divLinkTagEliminarTanqueEstacionarioGnl').html());
            },
            loadComplete: function(data){
                $('#contextMenuTanqueEstacionarioGnl').parent().css('opacity',1);
                $('#contextMenuTanqueEstacionarioGnl').parent().remove();
                if($('#tipo').val()!='CO'){
                    $('#divContextMenuTanqueGnl').html("<ul id='contextMenuTanqueEstacionarioGnl'>"
                        +"<li> <a id='linkConsultarTanqueEstacionarioGnl' value='CO-ALMACENAMIENTO'></a></li>"
                        +"<li> <a id='linkEditarTanqueEstacionarioGnl' value='MO-ALMACENAMIENTO'></a></li>"
                        +"<li> <a id='linkEliminarTanqueEstacionarioGnl' value='EL-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }else{
                    $('#divContextMenuTanqueGnl').html("<ul id='contextMenuTanqueEstacionarioGnl'>"
                        +"<li> <a id='linkConsultarTanqueEstacionarioGnl' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }
                $('#contextMenuTanqueEstacionarioGnl').puicontextmenu({
                    target: $('#gridTanqueGnl')
                });
            }
        });
    },
    
    mesAnioColumnFormatter: function(cellvalue, options, rowObject){
    	return rowObject.mesFabricacion + ' - ' + rowObject.anioFabricacion;
    },
    
    abrirDialogMantenimientoTanqueGnl: function(accion, rowId, gridId) {
        var tipoAlmacenamiento = 'Tanque Estacionario de GNL';
        var titleDialog;
        var row = $('#'+gridId).jqGrid("getRowData",rowId);
        var data = {
            accion : accion,
            idTanqueGnl : row.idTanqueGnl,
            idUnidadSupervisada: $('#IdUnidadSupervisada').val()
        };

        switch (accion) {
            case constant.accion.insertar:
                titleDialog = 'Nuevo ' + tipoAlmacenamiento;
                break;
            case constant.accion.consultar:
                titleDialog = 'Consultar ' + tipoAlmacenamiento;
                break;
            case constant.accion.modificar:
                titleDialog = 'Editar ' + tipoAlmacenamiento;
                break;
            default:
                titleDialog = '';
                break;
        }

        $.ajax({
            url:baseURL + "pages/tanqueGnl/abrirMantenimientoTanqueEstacionarioGnl",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantTanqueEstacionarioGnl").html(data);
                $('#dialogMantTanqueEstacionarioGnl').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "800px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: titleDialog,
                    close: function(event, ui) {
                        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
                        $("link[href*='bootstrap.min.css']").remove();
                    }
                });
                
                $form = $('#formMantTanqueEstacionarioGnl');

                switch (accion) {
                    case constant.accion.insertar:
                    	$form.find('#btnEditarTanqueGnl').parent().addClass('d-none');
                        break;
                    case constant.accion.consultar:
                        $('#formMantTanqueEstacionarioGnl input, #formMantTanqueEstacionarioGnl select').attr('disabled', true);
                        $form.find('#btnGuardarTanqueGnl, #btnEditarTanqueGnl').parent().addClass('d-none');
                        $form.find('#btnCerrarTanqueGnl').attr('disabled', false);
                        break;
                    case constant.accion.modificar:
                    	$form.find('#btnGuardarTanqueGnl').parent().addClass('d-none');
                        break;
                    default:
                        break;
                }
            },
            error:errorAjax
        });
    },
    validarEliminarTanqueGnl: function (rowid){
        confirmer.open(constant.preguntaConfirmacion.remove,"mainTanqueEstacionarioGnl.procesarEliminarTanqueGnl('"+rowid+"')");
    },
    procesarEliminarTanqueGnl: function (rowid, eliminarCompartimiento){
        var row = $('#gridTanqueGnl').jqGrid('getRowData', rowid);
        $.ajax({
            url:baseURL + "pages/tanqueGnl/deleteTanqueGnl",
            type:'post',
            async:false,
            dataType:'json',
            data:{
                idTanqueGnl: rowid,
            },
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    mainTanqueEstacionarioGnl.gridTanqueGnl('TanqueGnl');
                }else {
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
}

$(function(){
    $('#btnNuevoTanqueEstacionarioGnl').click(function(){
        mainTanqueEstacionarioGnl.abrirDialogMantenimientoTanqueGnl('insertar', '', 'gridTanqueGnl');
    });
    mainTanqueEstacionarioGnl.gridTanqueGnl('TanqueGnl');
});