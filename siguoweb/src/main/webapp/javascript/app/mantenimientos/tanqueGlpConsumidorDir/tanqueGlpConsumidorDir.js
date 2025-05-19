var mainTanqueGlpConsumidorDir = {
    gridTanqueGlpConsumidorDir: function(gridId) {
        $("link[href*='bootstrap.min.css']").remove();

        var nombres = [
            'idTanqueGlpConsumidorDir', 'Tanque Nº', 'Mes - A\u00F1o de Fabricaci\u00F3n', 'Nº Serie', 'Capacidad Tanque', 'Estado del Tanque',
        ];
        var columnas = [
            { name : "idTanqueGlpConsumidorDir", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "numero", width : 70, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 170, sortable : false, hidden: false, align : "center", formatter: mainTanqueGlpConsumidorDir.mesAnioColumnFormatter },
            { name : "numeroSerie", width : 150, sortable : false, hidden: false, align : "center" },
            { name : "capacidadTanque", width : 150, sortable : false, hidden: false, align : "center" },
            { name : "estadoTanque", width : 120, sortable : false, hidden: false, align : "center" },
        ];
        var url = "/siguoweb/pages/tanqueGlpConsumidorDir/buscarTanquesGlpConsumidorDir";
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
            caption: "Listado de Tanques de GLP",//AFC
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
                $('#linkConsultarTanqueGlpConsumidorDir').attr('onClick', 'mainTanqueGlpConsumidorDir.abrirDialogMantenimientoTanqueGlpConsumidorDir("consultar","'+rowid +'","gridTanqueGlpConsumidorDir")');
                $('#linkEditarTanqueGlpConsumidorDir').attr('onClick', 'mainTanqueGlpConsumidorDir.abrirDialogMantenimientoTanqueGlpConsumidorDir("modificar","'+rowid +'","gridTanqueGlpConsumidorDir")');
                $('#linkEliminarTanqueGlpConsumidorDir').attr('onClick', 'mainTanqueGlpConsumidorDir.validarEliminarTanqueGlpConsumidorDir("' + rowid +'")');
                $('#linkAccesorioTanqueGlpConsumidorDir').attr('onClick', 'mainTanqueGlpConsumidorDir.abrirDialogAccesorioTanqueGlpConsumidorDir("' + rowid +'")');
                
                $('#contextMenuTanqueGlpConsumidorDir li a[value="CO-ALMACENAMIENTO"]').html($('#divLinkTagConsultarTanqueGlpConsumidorDir').html());
                $('#contextMenuTanqueGlpConsumidorDir li a[value="MO-ALMACENAMIENTO"]').html($('#divLinkTagEditarTanqueGlpConsumidorDir').html());
                $('#contextMenuTanqueGlpConsumidorDir li a[value="EL-ALMACENAMIENTO"]').html($('#divLinkTagEliminarTanqueGlpConsumidorDir').html());
                $('#contextMenuTanqueGlpConsumidorDir li a[value="CO-ACCESORIO"]').html($('#divLinkTagAccesorioTanqueGlpConsumidorDir').html());
            },
            loadComplete: function(data){
            	var tipoPermiso = document.getElementById("tipoPermiso").value;

                $('#contextMenuTanqueGlpConsumidorDir').parent().css('opacity',1);
                $('#contextMenuTanqueGlpConsumidorDir').parent().remove();
                if ($('#tipo').val() != 'CO') {
                    var html = "<ul id='contextMenuTanqueGlpConsumidorDir'>"
                             + "<li><a id='linkConsultarTanqueGlpConsumidorDir' value='CO-ALMACENAMIENTO'></a></li>";

                    if (tipoPermiso == "W") {
                        html += "<li><a id='linkEditarTanqueGlpConsumidorDir' value='MO-ALMACENAMIENTO'></a></li>"
                             +  "<li><a id='linkEliminarTanqueGlpConsumidorDir' value='EL-ALMACENAMIENTO'></a></li>"
                             +  "<li><a id='linkAccesorioTanqueGlpConsumidorDir' value='CO-ACCESORIO'></a></li>";
                    }

                    html += "</ul>";

                    $('#divContextMenuTanqueGlpConsumidorDir').html(html);
                }else{
                    $('#divContextMenuTanqueGlpConsumidorDir').html("<ul id='contextMenuTanqueGlpConsumidorDir'>"
                        +"<li> <a id='linkConsultarTanqueGlpConsumidorDir' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }
                $('#contextMenuTanqueGlpConsumidorDir').puicontextmenu({
                    target: $('#gridTanqueGlpConsumidorDir')
                });
            }
        });
    },
    
    mesAnioColumnFormatter: function(cellvalue, options, rowObject){
    	return rowObject.mesFabricacion + ' - ' + rowObject.anioFabricacion;
    },
    
    abrirDialogMantenimientoTanqueGlpConsumidorDir: function(accion, rowId, gridId) {
        var tipoAlmacenamiento = 'Tanque de GLP';//AFC
        var titleDialog;
        var row = $('#'+gridId).jqGrid("getRowData",rowId);
        var data = {
            accion : accion,
            idTanqueGlpConsumidorDir : row.idTanqueGlpConsumidorDir,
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
            url:baseURL + "pages/tanqueGlpConsumidorDir/abrirMantenimientoTanqueGlpConsumidorDir",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantTanqueGlpConsumidorDir").html(data);
                $('#dialogMantTanqueGlpConsumidorDir').dialog({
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
                
                $form = $('#formMantTanqueGlpConsumidorDir');

                switch (accion) {
                    case constant.accion.insertar:
                    	$form.find('#btnEditarTanqueGlpConsumidorDir').parent().addClass('d-none');
                        break;
                    case constant.accion.consultar:
                        $('#formMantTanqueGlpConsumidorDir input, #formMantTanqueGlpConsumidorDir select').attr('disabled', true);
                        $form.find('#btnGuardarTanqueGlpConsumidorDir, #btnEditarTanqueGlpConsumidorDir').parent().addClass('d-none');
                        $form.find('#btnCerrarTanqueGlpConsumidorDir').attr('disabled', false);
                        break;
                    case constant.accion.modificar:
                    	$form.find('#btnGuardarTanqueGlpConsumidorDir').parent().addClass('d-none');
                        break;
                    default:
                        break;
                }
            },
            error:errorAjax
        });
    },
    
    validarEliminarTanqueGlpConsumidorDir: function (rowid){
        confirmer.open(constant.preguntaConfirmacion.remove,"mainTanqueGlpConsumidorDir.procesarEliminarTanqueGlpConsumidorDir('"+rowid+"')");
    },
    
    abrirDialogAccesorioTanqueGlpConsumidorDir: function(rowId){
    	var row = $('#gridTanqueGlpConsumidorDir').jqGrid("getRowData", rowId);
        //$("#contextMenuAccesorioTanqueGlpConsumidorDir").remove();
    	 
        $.ajax({
            url:baseURL + "pages/tanqueGlpConsumidorDir/abrirAccesorioTanqueGlpConsumidorDir",
            type:'GET',
            async:false,
            data: data = {
                idTanqueGlpConsumidorDir : row.idTanqueGlpConsumidorDir,
                idUnidadSupervisada: $('#IdUnidadSupervisada').val()
            },
            beforeSend: loading.open,
            success:function(data){
                loading.close();
                $("#dialogAccesorioTanqueGlpConsumidorDir").html(data);
                $('#dialogAccesorioTanqueGlpConsumidorDir').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "1200px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: 'Accesorios del Tanque de GLP de Consumidores Directos',
                    close: function(event, ui) {
                        $("link[href*='bootstrap.min.css']").remove();
                        //$("#contextMenuAccesorioTanqueGlpConsumidorDir").remove();
                        
                    }
                });

            },
            error:errorAjax
        });
    },
    
    procesarEliminarTanqueGlpConsumidorDir: function (rowid, eliminarCompartimiento){
        var row = $('#gridTanqueGlpConsumidorDir').jqGrid('getRowData', rowid);
        $.ajax({
            url:baseURL + "pages/tanqueGlpConsumidorDir/eliminarTanqueGlpConsumidorDir",
            type:'post',
            async:false,
            dataType:'json',
            data:{
                idTanqueGlpConsumidorDir: row.idTanqueGlpConsumidorDir,
            },
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    mainTanqueGlpConsumidorDir.gridTanqueGlpConsumidorDir('TanqueGlpConsumidorDir');
                }else {
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
}

$(function(){
    $('#btnNuevoTanqueGlpConsumidorDir').click(function(){
        mainTanqueGlpConsumidorDir.abrirDialogMantenimientoTanqueGlpConsumidorDir('insertar', '', 'gridTanqueGlpConsumidorDir');
    });
    mainTanqueGlpConsumidorDir.gridTanqueGlpConsumidorDir('TanqueGlpConsumidorDir');
});