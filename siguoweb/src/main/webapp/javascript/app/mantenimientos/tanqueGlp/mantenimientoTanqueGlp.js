/**
 * Resumen
 * Objeto                 : mantenimientoTanquesGLP.js
 * Descripción            : JavaScript que maneja inserción y modificación de almacenamientos.
 * Fecha de Creación      : 25/09/2017.
 * PR de Creación         : REQF-004 - BITMINDS.
 * Autor                  : BitMinds Consultors SAC.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */

$(function() {
    boton.closeDialog();
    $('#btnGuardarTanqueGlp').click(function() {
        validaGuardarTanqueGlp(constant.accion.insertar);
    });
    $('#btnEditarTanqueGlp').click(function() {
        validaGuardarTanqueGlp(constant.accion.modificar);
    });
    $('#btnCerrarTanqueGlp').click(function() {
        $('#dialogMantenimientoTanqueGlp').dialog('destroy');
        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
        $("link[href*='bootstrap.min.css']").remove();
    });

    $('#fechaInstalacion').datepicker();
    $('#fechaCertificacion').datepicker();
    confirmer.start();

    $('#numeroSerie').alphanum(constant.valida.alphanum.alfanumerico);
    $('#anioFabricacion').alphanum(constant.valida.alphanum.numeros);
    $('#numeroCertificado').alphanum(constant.valida.alphanum.alfanumerico);

    $('#longitud').numeric(constant.valida.alphanum.decimalTanques);
    $('#diametroExterior').numeric(constant.valida.alphanum.decimalTanques);
    $('#espesor').numeric(constant.valida.alphanum.decimalTanques);
    $('#espesorCabezal').numeric(constant.valida.alphanum.decimalTanques);
    $('#porcentajeRadiografiado').numeric(constant.valida.alphanum.decimalTanques);
    $('#presionPruebaHidrostat').numeric(constant.valida.alphanum.decimalTanques);
    $('#maxPresionTrabajoAdmisible').numeric(constant.valida.alphanum.decimalTanques);
    
    var codigo = $("#idTipoCertificador option:selected").attr('codigo');
    if(codigo == constant.tipoCertificador.empresaCertificacion){
    	$('#idRowBlank').hide();
    	$('#idRowOrganismoAcreditadoInacal').show();
    	$('#idRowNombreCertificador').hide();
    }else if(codigo == constant.tipoCertificador.inspectorAsme){
    	$('#idRowBlank').hide();
    	$('#idRowOrganismoAcreditadoInacal').hide();
    	$('#idRowNombreCertificador').show();
    }else if (codigo == ""){
    	$('#idRowBlank').show();
    	$('#idRowNombreCertificador').hide();
    	$('#idRowNombreCertificador').hide();
    }
    $('#idTipoCertificador').change(function() {
    	codigo = $('option:selected', this).attr('codigo');
    	if(codigo == constant.tipoCertificador.empresaCertificacion ){
    		$('#idRowBlank').hide();
    		$('#idRowOrganismoAcreditadoInacal').show();
        	$('#idRowNombreCertificador').hide();
        	$('#nombreCertificador').val('');
    	}else if(codigo == constant.tipoCertificador.inspectorAsme){
    		$('#idRowBlank').hide();
    		$('#idRowOrganismoAcreditadoInacal').hide();
        	$('#idRowNombreCertificador').show();
        	$('#idOrganismoInspeccionAcreditadoInacal').val('');
    	}else if(codigo == ""){
    		$('#idRowBlank').show();
    		$('#idRowOrganismoAcreditadoInacal').hide();
    		$('#idRowNombreCertificador').hide();
    		$('#idOrganismoInspeccionAcreditadoInacal').val('');
        	$('#nombreCertificador').val('');
    	}
    });
    twoDigits();
});

function guardarTanqueGlp(accion) {
    var data = {
        accion: accion,
        idTanqueGlp: $('#idTanqueGlp').val(),
        idUnidadSupervisada: $('#IdUnidadSupervisada').val(),
        numeroSerie: $('#numeroSerie').val(),
        'idTipoEstado.idMaestroColumna': $('#idTipoEstado').val(),
        capacidadTotal: $('#capacidadTotal').val(),
        'idUmCapacidadTotal.idUnidadMedida': $('#idUmCapacidadTotal').val(),
        'idMesFabricacion.idMaestroColumna': $('#idMesFabricacion').val(),
        anioFabricacion: $('#anioFabricacion').val(),
        nombreFabricante: $('#nombreFabricante').val(),
        idTipoTanque: $('#idTipoTanque').val(),
        longitud: $('#longitud').val(),
        idUmLongitud: $('#idUmLongitud').val(),
        diametroExterior: $('#diametroExterior').val(),
        idUmDiametroExterior: $('#idUmDiametroExterior').val(),
        idTipoAcero: $('#idTipoAcero').val(),
        espesor: $('#espesor').val(),
        idUmEspesor: $('#idUmEspesor').val(),
        espesorCabezal: $('#espesorCabezal').val(),
        idUmEspesorCabezal: $('#idUmEspesorCabezal').val(),
        idTipoInstalacion: $('#idTipoInstalacion').val(),
        idNormaDisenioFabricacion: $('#idNormaDisenioFabricacion').val(),
        porcentajeRadiografiado: $('#porcentajeRadiografiado').val(),
        presionPruebaHidrostat: $('#presionPruebaHidrostat').val(),
        maxPresionTrabajoAdmisible: $('#maxPresionTrabajoAdmisible').val(),
        fechaCertificacion: reverseDate($('#fechaCertificacion').val()),
        idTipoCertificador: $('#idTipoCertificador').val(),
        nombreCertificador: $('#nombreCertificador').val(),
        numeroCertificado: $('#numeroCertificado').val(),
        equipamentoTanque01: $('#equipamentoTanque01').is(":checked") ? '1' : '0',
        equipamentoTanque02: $('#equipamentoTanque02').is(":checked") ? '1' : '0',
        equipamentoTanque03: $('#equipamentoTanque03').is(":checked") ? '1' : '0',
        equipamentoTanque04: $('#equipamentoTanque04').is(":checked") ? '1' : '0',
        equipamentoTanque05: $('#equipamentoTanque05').is(":checked") ? '1' : '0',
        equipamentoTanque06: $('#equipamentoTanque06').is(":checked") ? '1' : '0',
        idOrganismoInspeccionAcreditadoInacal: $('#idOrganismoInspeccionAcreditadoInacal').val()
    };
    if ($('#fechaInstalacion').val() !== "") {
        data.fechaInstalacion = reverseDate($('#fechaInstalacion').val());
    }
    $.ajax({
        url:baseURL + "pages/tanqueGlp/guardarMantenimientoTanqueGlp",
        type:'post',
        async:false,
        dataType:'json',
        data: data,
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
                mensajeGrowl("success", data.mensaje, "");
                $("#dialogMantenimientoTanqueGlp").dialog("close");
                mantenimientoTanqueGlp.gridTanqueGlp('TanqueGlp');
            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}

function validaGuardarTanqueGlp(accion){
    var validar = $('#formMantenimientoTanqueGlp').validateAllForm("#divMensajeValidaFormMantTanqueGlp");

    //var validarFechaFabricacion = $('#divMensajeValidaFormMantAlmacenamiento');
    //validarFechaFabricacion.hide();
    //validarFechaFabricacion.html("");
    var fechaFabricacion=$('#anioFabricacion').val();

    var pregunta;

    if(accion=='modificar'){
        pregunta=constant.preguntaConfirmacion.edit;
    }else if(accion=='insertar'){
        pregunta=constant.preguntaConfirmacion.save;
    }

    if(validar){
        if(validaFechaFabricacion(fechaFabricacion)){
            //validarFechaFabricacion.hide();
            //validarFechaFabricacion.html("");
            confirmer.open(pregunta,"guardarTanqueGlp('"+accion+"')");
        }else{
            //validarFechaFabricacion.show();
            //validarFechaFabricacion.focus();
            //validarFechaFabricacion.html("* Ingrese un año de fabricación válido.");
        }
    }
}

function validaFechaFabricacion(year) {
    if(year!="" || year.length!=0){
        var text = /^[0-9]+$/;
        if (year != 0) {
            if ((!text.test(year))) {
                return false;
            }
            var current_year=new Date().getFullYear();
            if((year < 1920) || (year > current_year)){
                return false;
            }
            return true;
        }
    }else{
        return true;
    }
}

function reverseDate(date) {
    var dateArr = date.split(/\//);
    return [ dateArr[1], dateArr[0], dateArr[2] ].join('/');
}
