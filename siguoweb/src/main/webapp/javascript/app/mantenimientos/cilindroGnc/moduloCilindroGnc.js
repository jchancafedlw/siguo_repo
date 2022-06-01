/**
 * Resumen
 * Objeto                 : moduloCilindroGnc.js
 * Descripción            : JavaScript que maneja inserción de modulos Cilindro GNC.
 * Fecha de Creación      : 5/11/2021.
 * PR de Creación         : REQF-005 - Techera.
 * Autor                  : Techera.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */

var cilindroGncModulo = {
    grid: function (gridId) {
        var colNames = [
            "idModulo", "Nº de Módulo", "Tipo de cilindro ", "Cantidad de Cilindros", "Capacidad Total del Módulo"
        ];
        var colModel = [
            { name : "idModulo", width : 80, sortable : false, hidden: true, align : "center" },
            { name : "numeroFmt", width : 130, sortable : false, hidden: false, align : "center" },
            { name : "idTipoCilindro.descripcion", width : 80, sortable : false, hidden: false, align : "center" },
            { name : "numeroCilindros", width : 120, sortable : false, hidden: false, align : "center" },
            { name : "capacidadTotal", width : 150, sortable : false, hidden: false, align : "center" }
        ];
        var url = baseURL + "pages/cilindroGnc/buscarCilindroGncModulo";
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
            caption: "Listado de Modulos Cilindro de Gnc",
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
                $('#linkEliminarCilindroGncModulo').attr('onClick', 'cilindroGncModulo.validarEliminar("' + rowid +'")');
                $('#contextMenuCilindroGncModulo li a[value="EL-ALMACENAMIENTO"]').html($('#divEnlaceTagEliminarCilindroGncModulo').html());
            },
            loadComplete: function(data){
                $('#contextMenuCilindroGncModulo').parent().css('opacity',1);
                $('#contextMenuCilindroGncModulo').parent().remove();
                if($('#tipo').val()!='CO'){
                    $('#divContextMenuCilindroGnc').html("<ul id='contextMenuCilindroGncModulo'>"
                        +"<li> <a id='linkEliminarCilindroGncModulo' value='EL-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }else{
                    /*
                    $('#divContextMenuCilindroGnc').html("<ul id='contextMenuCilindroGnc'>"
                        +"<li> <a id='linkConsultarCilindroGnc' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                    */
                }
                $('#contextMenuCilindroGncModulo').puicontextmenu({
                    target: $('#gridCilindroGncModulo')
                });

                $('#correlativoCilindroGncModulo').val(data.registros+1);
                $('#numeroModulo').val($('#correlativoCilindroGncModulo').val());
            }
        });
    },
    guardarModulo: function (accion) {
    	
    	var validar = $('#formModuloCilindroGnc').validateAllForm("#validaMsjModuloCilindroGnc");
    	
        if (validar){
        	
        	var data = {
                    accion: accion,
                    "idUnidadSupervisada.idUnidadSupervisada": $("#IdUnidadSupervisada").val(),
                    "idActividad.idActividad": $("#IdActividad").val(),
                    "idTipoCilindro.idMaestroColumna": $("#idTipoCilindroModulo").val(),
                    numero: $('#numeroModulo').val()
            };
        	
        	$.ajax({
                url:baseURL + "pages/cilindroGnc/guardarModuloCilindroGnc",
                type:'post',
                async:false,
                dataType:'json',
                data: data,
                beforeSend:muestraLoading,
                success:function(data){
                    ocultaLoading();
                    if(data.resultado=="SUCCESS"){
                        mensajeGrowl("success", data.mensaje, "");
                        cilindroGncModulo.grid("CilindroGncModulo");
                        $("#idTipoCilindroModulo").val('');
                    }else{
                        mensajeGrowl("error", data.mensaje, "");
                    }
                },
                error:errorAjax
            });
        }
        
    },
    validarEliminar: function (rowid){
        confirmer.open(constant.preguntaConfirmacion.remove,"cilindroGncModulo.procesarEliminar('"+rowid+"')");
    },
    procesarEliminar: function (rowid){
        var row = $('#gridCilindroGncModulo').jqGrid('getRowData', rowid);
        var data = {
            idModulo: row.idModulo,
            "idUnidadSupervisada.idUnidadSupervisada": $("#IdUnidadSupervisada").val()
        };
        $.ajax({
            url:baseURL + "pages/cilindroGnc/deleteCilindroGncModulo",
            type:'post',
            async:false,
            dataType:'json',
            data: data,
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    cilindroGncModulo.grid("CilindroGncModulo");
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
        cilindroGncModulo.guardarModulo(constant.accion.insertar);
    });
    $('#btnCerrarModulo').click(function(){
        $('#dialogModuloCilindroGnc').dialog('destroy');
        cilindroGnc.grid("CilindroGnc");
    });
    
    $("#idTipoCilindroModulo").change(function () {
        var codigo = $('option:selected', this).attr('codigo');
        
        if (codigo != "" && codigo != undefined && codigo != 'undefined'){
        	var data = {
            		codigoTipoCilindro: codigo
            };
            
            $.ajax({
                url: baseURL + "pages/cilindroGnc/getTipoMaterialCilindroLst",
                type: 'POST',
                async: false,
                data: data,
                success:function(data){
                    $("#idTipoMaterialModulo").val(data['tipoMaterialCilindroLst'][0].descripcion);
                    $("#idTipoMaterialModuloSel").val(data['tipoMaterialCilindroLst'][0].idMaestroColumna);
                },
                error:errorAjax
            })
        }else{
        	$("#idTipoMaterialModulo").val('');
            $("#idTipoMaterialModuloSel").val('');
        }
        
        
    });   
    
    cilindroGncModulo.grid("CilindroGncModulo");
    confirmer.start();
});
