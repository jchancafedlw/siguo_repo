var mainTanqueGlpPlantaEnv = {
    gridTanqueGlpPlantaEnv: function(gridId) {
        $("link[href*='bootstrap.min.css']").remove();

        var nombres = [
            'idTanqueGlpPlantaEnv', 'Tanque Nº', 'Mes - A\u00F1o de Fabricaci\u00F3n', 'Nº Serie', 'Capacidad Total', 'Estado del Tanque',
        ];
        var columnas = [
            { name : "idTanqueGlpPlantaEnv", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "numero", width : 70, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 170, sortable : false, hidden: false, align : "center", formatter: mainTanqueGlpPlantaEnv.mesAnioColumnFormatter },
            { name : "numeroSerie", width : 150, sortable : false, hidden: false, align : "center" },
            { name : "capacidadTotal", width : 150, sortable : false, hidden: false, align : "center" },
            { name : "estadoTanque", width : 120, sortable : false, hidden: false, align : "center" },
        ];
        var url = "/siguoweb/pages/tanqueGlpPlantaEnv/buscarTanquesGlpPlantaEnv";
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
            rowNum: 20,
            mtype:'GET',
            pager: "#paginacion"+gridId,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: nombres,
            colModel: columnas,
            height: "auto",
            viewrecords: true,
            caption: "Listado de Tanques de GLP de Plantas Envasadoras",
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
                $('#linkConsultarTanqueGlpPlantaEnv').attr('onClick', 'mainTanqueGlpPlantaEnv.abrirDialogMantenimientoTanqueGlpPlantaEnv("consultar","'+rowid +'","gridTanqueGlpPlantaEnv")');
                $('#linkEditarTanqueGlpPlantaEnv').attr('onClick', 'mainTanqueGlpPlantaEnv.abrirDialogMantenimientoTanqueGlpPlantaEnv("modificar","'+rowid +'","gridTanqueGlpPlantaEnv")');
                $('#linkEliminarTanqueGlpPlantaEnv').attr('onClick', 'mainTanqueGlpPlantaEnv.validarEliminarTanqueGlpPlantaEnv("' + rowid +'")');
                $('#linkAccesorioTanqueGlpPlantaEnv').attr('onClick', 'mainTanqueGlpPlantaEnv.abrirDialogAccesorioTanqueGlpPlantaEnv("' + rowid +'")');
                
                $('#contextMenuTanqueGlpPlantaEnv li a[value="CO-ALMACENAMIENTO"]').html($('#divLinkTagConsultarTanqueGlpPlantaEnv').html());
                $('#contextMenuTanqueGlpPlantaEnv li a[value="MO-ALMACENAMIENTO"]').html($('#divLinkTagEditarTanqueGlpPlantaEnv').html());
                $('#contextMenuTanqueGlpPlantaEnv li a[value="EL-ALMACENAMIENTO"]').html($('#divLinkTagEliminarTanqueGlpPlantaEnv').html());
                $('#contextMenuTanqueGlpPlantaEnv li a[value="CO-ACCESORIO"]').html($('#divLinkTagAccesorioTanqueGlpPlantaEnv').html());
            },
            loadComplete: function(data){
            	var tipoPermiso = document.getElementById("tipoPermiso").value;
            	
                $('#contextMenuTanqueGlpPlantaEnv').parent().css('opacity',1);
                $('#contextMenuTanqueGlpPlantaEnv').parent().remove();
                if ($('#tipo').val() != 'CO') {
                    var html = "<ul id='contextMenuTanqueGlpPlantaEnv'>"
                             + "<li><a id='linkConsultarTanqueGlpPlantaEnv' value='CO-ALMACENAMIENTO'></a></li>";

                    if (tipoPermiso == "W") {
                        html += "<li><a id='linkEditarTanqueGlpPlantaEnv' value='MO-ALMACENAMIENTO'></a></li>"
                             +  "<li><a id='linkEliminarTanqueGlpPlantaEnv' value='EL-ALMACENAMIENTO'></a></li>"
                             +  "<li><a id='linkAccesorioTanqueGlpPlantaEnv' value='CO-ACCESORIO'></a></li>";
                    }

                    html += "</ul>";

                    $('#divContextMenuTanqueGlpPlantaEnv').html(html);
                }else{
                    $('#divContextMenuTanqueGlpPlantaEnv').html("<ul id='contextMenuTanqueGlpPlantaEnv'>"
                        +"<li> <a id='linkConsultarTanqueGlpPlantaEnv' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }
                $('#contextMenuTanqueGlpPlantaEnv').puicontextmenu({
                    target: $('#gridTanqueGlpPlantaEnv')
                });
            }
        });
    },
    
    mesAnioColumnFormatter: function(cellvalue, options, rowObject){
    	var msje= '';
    	if (rowObject.mesFabricacion && rowObject.anioFabricacion){
    		msje += rowObject.mesFabricacion + ' - ' + rowObject.anioFabricacion;
    		
    	}else if(rowObject.mesFabricacion && !rowObject.anioFabricacion){

    		msje += rowObject.mesFabricacion + ' - ';
    	}else if(!rowObject.mesFabricacion && rowObject.anioFabricacion){

    		msje +=  '- ' + rowObject.anioFabricacion;
    	}else {
    		msje= '  -  '
    	}
    	
    	return msje;
    },
    
    abrirDialogMantenimientoTanqueGlpPlantaEnv: function(accion, rowId, gridId) {
        var tipoAlmacenamiento = 'Tanque de GLP de Plantas Envasadoras';
        var titleDialog;
        var row = $('#'+gridId).jqGrid("getRowData",rowId);
        var data = {
            accion : accion,
            idTanqueGlpPlantaEnv : row.idTanqueGlpPlantaEnv,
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
            url:baseURL + "pages/tanqueGlpPlantaEnv/abrirMantenimientoTanqueGlpPlantaEnv",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantTanqueGlpPlantaEnv").html(data);
                $('#dialogMantTanqueGlpPlantaEnv').dialog({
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
                
                $form = $('#formMantTanqueGlpPlantaEnv');

                switch (accion) {
                    case constant.accion.insertar:
                    	$form.find('#btnEditarTanqueGlpPlantaEnv').parent().addClass('d-none');
                        break;
                    case constant.accion.consultar:
                        $('#formMantTanqueGlpPlantaEnv input, #formMantTanqueGlpPlantaEnv select').attr('disabled', true);
                        $form.find('#btnGuardarTanqueGlpPlantaEnv, #btnEditarTanqueGlpPlantaEnv').parent().addClass('d-none');
                        $form.find('#btnCerrarTanqueGlpPlantaEnv').attr('disabled', false);
                        break;
                    case constant.accion.modificar:
                    	$form.find('#btnGuardarTanqueGlpPlantaEnv').parent().addClass('d-none');
                        break;
                    default:
                        break;
                }
            },
            error:errorAjax
        });
    },
    
    validarEliminarTanqueGlpPlantaEnv: function (rowid){
        confirmer.open(constant.preguntaConfirmacion.remove,"mainTanqueGlpPlantaEnv.procesarEliminarTanqueGlpPlantaEnv('"+rowid+"')");
    },
    
    abrirDialogAccesorioTanqueGlpPlantaEnv: function(rowId){
    	var row = $('#gridTanqueGlpPlantaEnv').jqGrid("getRowData", rowId);
        //$("#contextMenuAccesorioTanqueGlpPlantaEnv").remove();
    	 
        $.ajax({
            url:baseURL + "pages/tanqueGlpPlantaEnv/abrirAccesorioTanqueGlpPlantaEnv",
            type:'GET',
            async:false,
            data: {
                idTanqueGlpPlantaEnv : row.idTanqueGlpPlantaEnv,
                idUnidadSupervisada: $('#IdUnidadSupervisada').val()
            },
            beforeSend: loading.open,
            success:function(data){
                loading.close();
                $("#dialogAccesorioTanqueGlpPlantaEnv").html(data);
                $('#dialogAccesorioTanqueGlpPlantaEnv').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "1200px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: 'Accesorios del Tanque de GLP de Plantas Envasadoras',
                    close: function(event, ui) {
                        $("link[href*='bootstrap.min.css']").remove();
                        //$("#contextMenuAccesorioTanqueGlpPlantaEnv").remove();
                        
                    }
                });

            },
            error:errorAjax
        });
    },
    
    procesarEliminarTanqueGlpPlantaEnv: function (rowid, eliminarCompartimiento){
        var row = $('#gridTanqueGlpPlantaEnv').jqGrid('getRowData', rowid);
        $.ajax({
            url:baseURL + "pages/tanqueGlpPlantaEnv/eliminarTanqueGlpPlantaEnv",
            type:'post',
            async:false,
            dataType:'json',
            data:{
                idTanqueGlpPlantaEnv: row.idTanqueGlpPlantaEnv,
            },
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    mainTanqueGlpPlantaEnv.gridTanqueGlpPlantaEnv('TanqueGlpPlantaEnv');
                }else {
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
}

$(function(){
    $('#btnNuevoTanqueGlpPlantaEnv').click(function(){
        mainTanqueGlpPlantaEnv.abrirDialogMantenimientoTanqueGlpPlantaEnv('insertar', '', 'gridTanqueGlpPlantaEnv');
    });
    mainTanqueGlpPlantaEnv.gridTanqueGlpPlantaEnv('TanqueGlpPlantaEnv');
});