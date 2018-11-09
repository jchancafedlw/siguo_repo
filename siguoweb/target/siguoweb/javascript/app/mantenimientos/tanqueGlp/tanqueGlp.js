/**
 * Resumen
 * Objeto                 : tanquesGLP.js
 * Descripción            : JavaScript que maneja las acciones en el mantenimiento de almacenamientos tanquesGLP.
 * Fecha de Creación      : 15/09/2017.
 * PR de Creación         : REQF-003 - BITMINDS.
 * Autor                  : Bitminds Consultors SAC.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */

var mantenimientoTanqueGlp = {
    gridTanqueGlp: function(gridId) {
        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
        $("link[href*='bootstrap.min.css']").remove();

        var nombres = [
            'idTanqueGlp', 'Tanque Nº', 'Mes - Año de Fabricación',
            'Nº Serie', 'Capacidad Total', 'Estado'
        ];
        var columnas = [
            { name : "idTanqueGlp", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "numero", width : 70, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacionFmtd", width : 170, sortable : false, hidden: false, align : "center" },
            { name : "numeroSerie", width : 100, sortable : false, hidden: false, align : "center" },
            { name : "capacidadTotalFmtd", width : 100, sortable : false, hidden: false, align : "center" },
            { name : "idTipoEstado.descripcion", width : 140, sortable : false, hidden: false, align : "center" }
        ];
        var url = "/siguoweb/pages/tanqueGlp/buscarTanquesGlp";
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
            caption: "Listado de Tanques de GLP",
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
                $('#linkConsultarTanqueGlp').attr('onClick', 'mantenimientoTanqueGlp.abrirDialogMantenimientoTanqueGlp("consultar","'+rowid +'","gridTanqueGlp")');
                $('#linkEditarTanqueGlp').attr('onClick', 'mantenimientoTanqueGlp.abrirDialogMantenimientoTanqueGlp("modificar","'+rowid +'","gridTanqueGlp")');
                $('#linkEliminarTanqueGlp').attr('onClick', 'mantenimientoTanqueGlp.validarEliminarTanqueGlp("' + rowid +'")');
                // BITMINDS - FORZAR SALTAR SEGURIDAD - Inicio
                /*if($('#divEnlaceTagConsultarTanqueGlp input').html()!=null){*/
                $('#contextMenuTanqueGlp li a[value="CO-ALMACENAMIENTO"]').html($('#divEnlaceTagConsultarTanqueGlp').html());
                /*} else {
                     $('#contextMenuTanqueGlp li a[value="CO-ALMACENAMIENTO"]').remove();
                }*/

                /*if($('#divEnlaceTagEditarTanqueGlp input').html()!=null){*/
                $('#contextMenuTanqueGlp li a[value="MO-ALMACENAMIENTO"]').html($('#divEnlaceTagEditarTanqueGlp').html());
                /*} else {
                     $('#contextMenuTanqueGlp li a[value="MO-ALMACENAMIENTO"]').remove();
                }*/

                /*if($('#divEnlaceTagEliminarTanqueGlp input').html()!=null){*/
                $('#contextMenuTanqueGlp li a[value="EL-ALMACENAMIENTO"]').html($('#divEnlaceTagEliminarTanqueGlp').html());
                /*} else {
                     $('#contextMenuTanqueGlp li a[value="EL-ALMACENAMIENTO"]').remove();
                }*/
                // BITMINDS - FORZAR SALTAR SEGURIDAD - Fin
            },
            loadComplete: function(data){
                $('#contextMenuTanqueGlp').parent().css('opacity',1);
                $('#contextMenuTanqueGlp').parent().remove();
                if($('#tipo').val()!='CO'){
                    // BITMINDS - FORZAR SALTAR SEGURIDAD - Inicio
                    /*	                $('#divContextMenuTanqueGlp').html("<ul id='contextMenuTanqueGlp'>"
                                                +"<li> <a value='CO-ALMACENAMIENTO'></a></li>"
                                                +"<li> <a value='MO-ALMACENAMIENTO'></a></li>"
                                                +"<li> <a value='EL-ALMACENAMIENTO'></a></li>"
                                                +"<li> <a value='IN-COMPARTIMIENTO'></a></li>"
                                            + "</ul>");*/
                    $('#divContextMenuTanqueGlp').html("<ul id='contextMenuTanqueGlp'>"
                        +"<li> <a id='linkConsultarTanqueGlp' value='CO-ALMACENAMIENTO'></a></li>"
                        +"<li> <a id='linkEditarTanqueGlp' value='MO-ALMACENAMIENTO'></a></li>"
                        +"<li> <a id='linkEliminarTanqueGlp' value='EL-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                    // BITMINDS - FORZAR SALTAR SEGURIDAD - Fin
                }else{
                    // BITMINDS - FORZAR SALTAR SEGURIDAD - Inicio
                    /*                	$('#divContextMenuAlmacenamiento').html("<ul id='contextMenuAlmacenamiento'>"
                                                +"<li> <a value='CO-ALMACENAMIENTO'></a></li>"
                                                + "</ul>");*/
                    $('#divContextMenuTanqueGlp').html("<ul id='contextMenuTanqueGlp'>"
                        +"<li> <a id='linkConsultarTanqueGlp' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                    // BITMINDS - FORZAR SALTAR SEGURIDAD - Fin
                }
                $('#contextMenuTanqueGlp').puicontextmenu({
                    target: $('#gridTanqueGlp')
                });
                $('#correlativoTanqueGlp').val(data.registros+1);
            }
        });
    },
    abrirDialogMantenimientoTanqueGlp: function(accion, rowId, gridId) {
        var tipoAlmacenamiento = 'Tanque de GLP';
        var titleDialog;
        var row = $('#'+gridId).jqGrid("getRowData",rowId);
        var data = {
            accion : accion,
            idTanqueGlp : row.idTanqueGlp
        };

        switch (accion) {
            case constant.accion.insertar:
                titleDialog = 'Nuevo ' + tipoAlmacenamiento;
                break;
            case constant.accion.consultar:
                titleDialog = 'Consultar ' + tipoAlmacenamiento;
                break;
            case constant.accion.modificar:
                titleDialog = 'Editar' + tipoAlmacenamiento;
                break;
            default:
                titleDialog = '';
                break;
        }

        $.ajax({
            url:baseURL + "pages/tanqueGlp/abrirMantenimientoTanqueGlp",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantenimientoTanqueGlp").html(data);
                $('#dialogMantenimientoTanqueGlp').dialog({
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

                switch (accion) {
                    case constant.accion.insertar:
                        $('#btnEditarTanqueGlp').parent().addClass('d-none');
                        $('#numero').val($('#correlativoTanqueGlp').val());
                        $('#idTipoEstado').attr('disabled', true);
                        break;
                    case constant.accion.consultar:
                        $('#numero').val(row.numero);
                        $('#formMantenimientoTanqueGlp input, #formMantenimientoTanqueGlp select').attr('disabled', true);
                        $('#btnGuardarTanqueGlp, #btnEditarTanqueGlp').parent().addClass('d-none');
                        $('#btnCerrarTanqueGlp').attr('disabled', false);
                        break;
                    case constant.accion.modificar:
                        $('#numero').val(row.numero);
                        $('#btnGuardarTanqueGlp').parent().addClass('d-none');
                        break;
                    default:
                        break;
                }
            },
            error:errorAjax
        });
    },
    validarEliminarTanqueGlp: function (rowid){
        confirmer.open(constant.preguntaConfirmacion.remove,"mantenimientoTanqueGlp.procesarEliminarTanqueGlp('"+rowid+"')");
    },
    procesarEliminarTanqueGlp: function (rowid, eliminarCompartimiento){
        var row = $('#gridTanqueGlp').jqGrid('getRowData', rowid);
        $.ajax({
            url:baseURL + "pages/tanqueGlp/deleteTanqueGlp",
            type:'post',
            async:false,
            dataType:'json',
            data:{
                idTanqueGlp: rowid,
            },
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    mantenimientoTanqueGlp.gridTanqueGlp('TanqueGlp');
                }else {
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
}

$(function(){
    $('#btnNuevoTanqueGLP').click(function(){
        mantenimientoTanqueGlp.abrirDialogMantenimientoTanqueGlp('insertar', '', 'gridTanqueGlp');
    });
    mantenimientoTanqueGlp.gridTanqueGlp('TanqueGlp');
});