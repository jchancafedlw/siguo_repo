var mainTanqueGlpUnidadTran = {
    gridTanqueGlpUnidadTran: function(gridId) {
        $("link[href*='bootstrap.min.css']").remove();

        var nombres = [
            'idTanqueGlpUnidadTran', 'Tanque Nº', 'Mes - A\u00F1o de Fabricaci\u00F3n', 'Nº Serie', 'Capacidad Tanque', 'Estado del Tanque',
        ];
        var columnas = [
            { name : "idTanqueGlpUnidadTran", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "numero", width : 70, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 170, sortable : false, hidden: false, align : "center", formatter: mainTanqueGlpUnidadTran.mesAnioColumnFormatter },
            { name : "numeroSerie", width : 150, sortable : false, hidden: false, align : "center" },
            { name : "capacidadTanque", width : 150, sortable : false, hidden: false, align : "center" },
            { name : "estadoTanque", width : 120, sortable : false, hidden: false, align : "center" },
        ];
        var url = "/siguoweb/pages/tanqueGlpUnidadTran/buscarTanquesGlpUnidadTran";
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
                idUnidadSupervisada: $('#IdUnidadSupervisada').val()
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
            caption: "Listado de Tanques de GLP de Unidades de Transporte",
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
                $('#linkConsultarTanqueGlpUnidadTran').attr('onClick', 'mainTanqueGlpUnidadTran.abrirDialogMantenimientoTanqueGlpUnidadTran("consultar","'+rowid +'","gridTanqueGlpUnidadTran")');
                $('#linkEditarTanqueGlpUnidadTran').attr('onClick', 'mainTanqueGlpUnidadTran.abrirDialogMantenimientoTanqueGlpUnidadTran("modificar","'+rowid +'","gridTanqueGlpUnidadTran")');
                $('#linkEliminarTanqueGlpUnidadTran').attr('onClick', 'mainTanqueGlpUnidadTran.validarEliminarTanqueGlpUnidadTran("' + rowid +'")');
                $('#linkAccesorioTanqueGlpUnidadTran').attr('onClick', 'mainTanqueGlpUnidadTran.abrirDialogAccesorioTanqueGlpUnidadTran("' + rowid +'")');
                
                $('#contextMenuTanqueGlpUnidadTran li a[value="CO-ALMACENAMIENTO"]').html($('#divLinkTagConsultarTanqueGlpUnidadTran').html());
                $('#contextMenuTanqueGlpUnidadTran li a[value="MO-ALMACENAMIENTO"]').html($('#divLinkTagEditarTanqueGlpUnidadTran').html());
                $('#contextMenuTanqueGlpUnidadTran li a[value="EL-ALMACENAMIENTO"]').html($('#divLinkTagEliminarTanqueGlpUnidadTran').html());
                $('#contextMenuTanqueGlpUnidadTran li a[value="CO-ACCESORIO"]').html($('#divLinkTagAccesorioTanqueGlpUnidadTran').html());
            },
            loadComplete: function(data){
            	var tipoPermiso = document.getElementById("tipoPermiso").value;

                $('#contextMenuTanqueGlpUnidadTran').parent().css('opacity',1);
                $('#contextMenuTanqueGlpUnidadTran').parent().remove();
                if ($('#tipo').val() != 'CO') {
                    var html = "<ul id='contextMenuTanqueGlpUnidadTran'>"
                             + "<li><a id='linkConsultarTanqueGlpUnidadTran' value='CO-ALMACENAMIENTO'></a></li>";

                    if (tipoPermiso === 'W') {
                        html += "<li><a id='linkEditarTanqueGlpUnidadTran' value='MO-ALMACENAMIENTO'></a></li>"
                             +  "<li><a id='linkEliminarTanqueGlpUnidadTran' value='EL-ALMACENAMIENTO'></a></li>"
                             +  "<li><a id='linkAccesorioTanqueGlpUnidadTran' value='CO-ACCESORIO'></a></li>";
                    }

                    html += "</ul>";

                    $('#divContextMenuTanqueGlpUnidadTran').html(html);
                }else{
                    $('#divContextMenuTanqueGlpUnidadTran').html("<ul id='contextMenuTanqueGlpUnidadTran'>"
                        +"<li> <a id='linkConsultarTanqueGlpUnidadTran' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }
                $('#contextMenuTanqueGlpUnidadTran').puicontextmenu({
                    target: $('#gridTanqueGlpUnidadTran')
                });
            }
        });
    },
    
    mesAnioColumnFormatter: function(cellvalue, options, rowObject){
    	return rowObject.mesFabricacion + ' - ' + rowObject.anioFabricacion;
    },
    
    abrirDialogMantenimientoTanqueGlpUnidadTran: function(accion, rowId, gridId) {
        var tipoAlmacenamiento = 'Tanque de GLP de Unidades de Transporte';
        var titleDialog;
        var row = $('#'+gridId).jqGrid("getRowData",rowId);
        var data = {
            accion : accion,
            idTanqueGlpUnidadTran : row.idTanqueGlpUnidadTran,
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
            url:baseURL + "pages/tanqueGlpUnidadTran/abrirMantenimientoTanqueGlpUnidadTran",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantTanqueGlpUnidadTran").html(data);
                $('#dialogMantTanqueGlpUnidadTran').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "800px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: titleDialog,
                    close: function(event, ui) {
                        $("link[href*='bootstrap.min.css']").remove();
                    }
                });
                
                $form = $('#formMantTanqueGlpUnidadTran');

                switch (accion) {
                    case constant.accion.insertar:
                    	$form.find('#btnEditarTanqueGlpUnidadTran').parent().addClass('d-none');
                        break;
                    case constant.accion.consultar:
                        $('#formMantTanqueGlpUnidadTran input, #formMantTanqueGlpUnidadTran select').attr('disabled', true);
                        $form.find('#btnGuardarTanqueGlpUnidadTran, #btnEditarTanqueGlpUnidadTran').parent().addClass('d-none');
                        $form.find('#btnCerrarTanqueGlpUnidadTran').attr('disabled', false);
                        break;
                    case constant.accion.modificar:
                    	$form.find('#btnGuardarTanqueGlpUnidadTran').parent().addClass('d-none');
                        break;
                    default:
                        break;
                }
            },
            error:errorAjax
        });
    },
    
    validarEliminarTanqueGlpUnidadTran: function (rowid){
        confirmer.open(constant.preguntaConfirmacion.remove,"mainTanqueGlpUnidadTran.procesarEliminarTanqueGlpUnidadTran('"+rowid+"')");
    },
    
    abrirDialogAccesorioTanqueGlpUnidadTran: function(rowId){
    	var row = $('#gridTanqueGlpUnidadTran').jqGrid("getRowData", rowId);
        //$("#contextMenuAccesorioTanqueGlpUnidadTran").remove();
    	 
        $.ajax({
            url:baseURL + "pages/tanqueGlpUnidadTran/abrirAccesorioTanqueGlpUnidadTran",
            type:'GET',
            async:false,
            data: data = {
                idTanqueGlpUnidadTran : row.idTanqueGlpUnidadTran,
                idUnidadSupervisada: $('#IdUnidadSupervisada').val()
            },
            beforeSend: loading.open,
            success:function(data){
                loading.close();
                $("#dialogAccesorioTanqueGlpUnidadTran").html(data);
                $('#dialogAccesorioTanqueGlpUnidadTran').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "1200px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: 'Accesorios del Tanque de GLP de Unidades de Transporte',
                    close: function(event, ui) {
                        $("link[href*='bootstrap.min.css']").remove();
                        //$("#contextMenuAccesorioTanqueGlpUnidadTran").remove();
                        
                    }
                });

            },
            error:errorAjax
        });
    },
    
    procesarEliminarTanqueGlpUnidadTran: function (rowid, eliminarCompartimiento){
        var row = $('#gridTanqueGlpUnidadTran').jqGrid('getRowData', rowid);
        $.ajax({
            url:baseURL + "pages/tanqueGlpUnidadTran/eliminarTanqueGlpUnidadTran",
            type:'post',
            async:false,
            dataType:'json',
            data:{
                idTanqueGlpUnidadTran: row.idTanqueGlpUnidadTran,
            },
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    mainTanqueGlpUnidadTran.gridTanqueGlpUnidadTran('TanqueGlpUnidadTran');
                }else {
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
}

$(function(){
    $('#btnNuevoTanqueGlpUnidadTran').click(function(){
        mainTanqueGlpUnidadTran.abrirDialogMantenimientoTanqueGlpUnidadTran('insertar', '', 'gridTanqueGlpUnidadTran');
    });
    mainTanqueGlpUnidadTran.gridTanqueGlpUnidadTran('TanqueGlpUnidadTran');
});