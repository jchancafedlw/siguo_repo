/**
 * Resumen
 * Objeto                 : mantenimientoCilindroGnv.js
 * Descripción            : JavaScript que maneja inserción y modificación de los mantenimientos Cilindro GNV.
 * Fecha de Creación      : 23/10/2017.
 * PR de Creación         : REQF-005 - BITMINDS.
 * Autor                  : BITMINDS CONSULTORS SAC.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */

var mantenimientoCilindroGnv = {
    tipoMaterial: function(val) {
        switch (val) {
            case constant.cilindroGnv.idTipoCilindro01:
                $("#idTipoMaterial").val(constant.cilindroGnv.tipoMaterial01);
                $("#idTipoMaterialSel").val(constant.cilindroGnv.idTipoMaterial01);
                break;
            case constant.cilindroGnv.idTipoCilindro02:
                $("#idTipoMaterial").val(constant.cilindroGnv.tipoMaterial02);
                $("#idTipoMaterialSel").val(constant.cilindroGnv.idTipoMaterial02);
                break;
            case constant.cilindroGnv.idTipoCilindro03:
                $("#idTipoMaterial").val(constant.cilindroGnv.tipoMaterial03);
                $("#idTipoMaterialSel").val(constant.cilindroGnv.idTipoMaterial03);
                break;
            case constant.cilindroGnv.idTipoCilindro04:
                $("#idTipoMaterial").val(constant.cilindroGnv.tipoMaterial04);
                $("#idTipoMaterialSel").val(constant.cilindroGnv.idTipoMaterial04);
                break;
            default:
                $("#idTipoMaterial").val("");
                $("#idTipoMaterialSel").val("");
                break;
        }
    },
    validaGuardarMantenimiento: function(accion) {
        var validar = $('#formMantenimientoCilindroGnv').validateAllForm("#validaMsjMantenimientoCilindroGnv");
        var pregunta = "";

        switch (accion) {
            case constant.accion.insertar:
                pregunta = constant.preguntaConfirmacion.save;
                break;
            case constant.accion.modificar:
                pregunta = constant.preguntaConfirmacion.edit;
                break;
        }
        if (validar) {
            confirmer.open(pregunta,"mantenimientoCilindroGnv.guardarMantenimiento('"+accion+"')");
        }
    },
    guardarMantenimiento: function(accion) {
        function reverseDate(date) {
            var dateArr = date.split(/\//);
            return [ dateArr[1], dateArr[0], dateArr[2] ].join('/');
        };
        var data = {
                accion: accion,
                idCilindroGnv: $("#idCilindroGnvSel").val(),
                'idModulo.idModulo': $("#idModulo").val(),
                'idUnidadSupervisada.idUnidadSupervisada': $("#IdUnidadSupervisada").val(),
                numeroSerie: $("#numeroSerie").val(),
                'idTipoEstado.idMaestroColumna': $("#idTipoEstado").val(),
                'idMesFabricacion.idMaestroColumna': $("#idMesFabricacion").val(),
                anioFabricacion: $("#anioFabricacion").val(),
                'idPaisFabricacion.idMaestroColumna': $("#idPaisFabricacion").val(),
                'idTipoCilindro.idMaestroColumna': $("#idTipoCilindro").val(),
                'idTipoMaterial.idMaestroColumna': $("#idTipoMaterialSel").val(),
                capacidad: $("#capacidad").val(),
                empresaCertificadora: $("#empresaCertificadora").val(),
                normaDisenio: $("#normaDisenio").val(),
                empresaCertificadoraReprueba: $("#empresaCertificadoraReprueba").val(),
                presionReprueba: $("#presionReprueba").val(),
                'idTipoResultado.idMaestroColumna': $("#idTipoResultado").val(),
                fechaProximaReprueba: reverseDate($("#fechaProximaReprueba").val())
            };
        if ($('#fechaInstalacion').val() !== "") {
            data.fechaInstalacion = reverseDate($('#fechaInstalacion').val());
        }
        if ($("#fechaReprueba").val() !== "") {
            data.fechaReprueba = reverseDate($("#fechaReprueba").val());
        }
        $.ajax({
            url:baseURL + "pages/cilindroGnv/guardarMantenimientoCilindroGnv",
            type:'post',
            async:false,
            dataType:'json',
            data: data,
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    $("#dialogMantenimientoCilindroGnv").dialog("destroy");
                    cilindroGnv.grid('CilindroGnv');
                }else{
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
}
$(function(){
    $('#btnGuardarMantenimiento').click(function(){
        mantenimientoCilindroGnv.validaGuardarMantenimiento(constant.accion.insertar);
    });
    $('#btnEditarMantenimiento').click(function(){
        mantenimientoCilindroGnv.validaGuardarMantenimiento(constant.accion.modificar);
    });
    $('#btnCerrarMantenimiento').click(function(){
        $('#dialogMantenimientoCilindroGnv').dialog('destroy');
        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
        $("link[href*='bootstrap.min.css']").remove();
    });
    $('#fechaInstalacion').datepicker();
    $('#fechaReprueba').datepicker();
    $('#fechaProximaReprueba').datepicker();
    $('#numeroSerie').alphanum(constant.valida.alphanum.alfanumerico);
    $('#anioFabricacion').alphanum(constant.valida.alphanum.numeros);
    $('#capacidad').numeric(constant.valida.alphanum.decimalTanques);
    $('#presionReprueba').numeric(constant.valida.alphanum.decimalTanques);
    $("#idTipoCilindro").change(function () {
        var val = $(this).val();
        mantenimientoCilindroGnv.tipoMaterial(val);
    });
    mantenimientoCilindroGnv.tipoMaterial($("#idTipoMaterialSel").val());
    twoDigits();
    confirmer.start();
});
