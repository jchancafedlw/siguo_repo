/**
 * Resumen
 * Objeto                 : dialogExportarExcel.js
 * Descripción            : JavaScript que maneja las opciones del dialog exportar excel.
 * Fecha de Creación      : 05/11/2017.
 * PR de Creación         : REQF-007 - BITMINDS.
 * Autor                  : BITMINDS CONSULTORS SAC.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */

var exportarExcel = {
    tipo: function () {
        var datosGenerales = $('#datosGenerales').is(":checked") ? 1 : 0;
        var componentesAlmacenamiento = $('#componentesAlmacenamiento').is(":checked") ? 1 : 0;

        if (datosGenerales === 1 && componentesAlmacenamiento === 1) {
            exportarExcel.busqueda(3);
        } else if (datosGenerales === 0 && componentesAlmacenamiento === 1) {
            exportarExcel.busqueda(2);
        } else if (datosGenerales === 1 && componentesAlmacenamiento === 0) {
            exportarExcel.busqueda(1);
        }
    },
    busqueda: function (tipo) {
        var path="pages/unidadSupervisada";

        var codigoOsinerg=$("#txtCodigoOsinerg").val();
        var nroPlaca=$("#txtPlaca").val();
        var registroHidrocarburos=$("#txtRho").val();
        var razonSocial=$("#txtRazonSocialPropietario").val();
        var direccionOperativa=$("#txtFullDireccion").val();
        var idDepartamento=$("#cmbDepartamento").val();
        var idProvincia=$("#cmbProvincia").val();
        var idDistrito=$("#cmbDistrito").val();
        var ruc=$("#txtRuc").val();
        var idSector = $("#cmbSector").val();
        var idSubSector = $("#cmbSubSector").val();
        var idActividad = $("#cmbActividad").val();
        var idAgenteInstalacion = $("#cmbAgenteInstalacion").val();
        var idComponenteAlmacenamiento = $("#cmbComponenteAlmacenamiento").val();
        var numeroSerie = $("#txtNumSerie").val();
        var idProducto = $("#idProductoSel").val();

        var url = baseURL + path + "/busquedaExportarExcel";
        window.location.href=
            url + "?exportarExcel=" + tipo + "&codigoOsinerg=" + codigoOsinerg + "&nroPlaca=" + nroPlaca +
            "&registroHidrocarburos=" + registroHidrocarburos + "&direccionOperativa=" + direccionOperativa +
            "&idDepartamento=" + idDepartamento + "&idProvincia=" + idProvincia + "&idDistrito=" + idDistrito +
            "&nombreUnidad=" + razonSocial + "&ruc=" + ruc + "&idSector=" + idSector + "&idSubSector=" + idSubSector +
            "&idActividad=" + idActividad + "&idAgenteInstalacion=" + idAgenteInstalacion + "&idComponenteAlmacenamiento=" + idComponenteAlmacenamiento +
            "&numeroSerie=" + numeroSerie + "&idProducto=" + idProducto;
        $("#dialogExportarExcel").dialog('close');

        /*
        var data = {
            exportarExcel: tipo,
            codigoOsinerg: codigoOsinerg,
            nroPlaca:nroPlaca,
            registroHidrocarburos:registroHidrocarburos,
            direccionOperativa:direccionOperativa,
            idDepartamento:idDepartamento,
            idProvincia:idProvincia,
            idDistrito:idDistrito,
            nombreUnidad:razonSocial,
            ruc:ruc,
            idSector:idSector,
            idSubSector:idSubSector,
            idActividad:idActividad,
            idAgenteInstalacion:idAgenteInstalacion,
            idComponenteAlmacenamiento:idComponenteAlmacenamiento,
            numeroSerie:numeroSerie,
            idProducto:idProducto
        };
        */
        /*
        $.ajax({
            url: url,
            type: 'POST',
            async: false,
            data: data,
            beforeSend:muestraLoading,
            success: function (data) {
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    $("#dialogExportarExcel").dialog("close");
                }else{
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
        */
    }
}
$(function(){
    $("#datosGenerales,#componentesAlmacenamiento").change(function () {
        if ($('#datosGenerales').is(":checked") || $('#componentesAlmacenamiento').is(":checked")) {
            $("#btnExportarExcel").prop("disabled", false);
            $("#btnExportarExcel").removeClass("btn_disable");
        } else {
            $("#btnExportarExcel").prop("disabled", true);
            $("#btnExportarExcel").addClass("btn_disable");
        }
    });
    $("#btnExportarExcel").click(function(){
        exportarExcel.tipo();
    });
    $("#btnCancelarExportarExcel").click(function(){
        $("#dialogExportarExcel").dialog('close');
    });
});