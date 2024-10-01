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

var cantidadAniosSumarFechaProximaReprueba = null;

var mantenimientoCilindroGnv = {
    tipoMaterial: function(codigo) {
        var data = {
            codigoTipoCilindro: codigo
        };
        $.ajax({
            url: baseURL + "pages/cilindroGnv/getTipoMaterialCilindroLst",
            type: 'POST',
            async: false,
            data: data,
            success:function(data){
                $("#idTipoMaterial").val(data['tipoMaterialCilindroLst'][0].descripcion);
            },
            error:errorAjax
        })
    },
    validaGuardarMantenimiento: function(accion) {
        var validar = $('#formMantenimientoCilindroGnv').validateAllForm("#validaMsjMantenimientoCilindroGnv");
        var pregunta = "";
        
        
        const fechaInstalacion = document.getElementById('fechaInstalacion').value;
        const fechaCertificacionFabricacion = document.getElementById('fechaCertificacionFabricacion').value;
        const fechaReprueba = document.getElementById('fechaReprueba').value;
        const fechaProximaReprueba = document.getElementById('fechaProximaReprueba').value;

        if (!validarFecha(fechaInstalacion)||fechaInstalacion == null) {
            alert('Por favor, ingrese una Fecha de Instalación válida en el formato dd/MM/yyyy.');
            return; 
        }
        
        if (!validarFecha(fechaCertificacionFabricacion)||fechaCertificacionFabricacion == null) {
            alert('Por favor, ingrese una Fecha de certificación de fabricación válida en el formato dd/MM/yyyy.');
            return; 
        }
        
        if(fechaReprueba !=''){
        	 if (!validarFecha(fechaReprueba)) {
                 alert('Por favor, ingrese una Fecha de proxima reprueba válida en el formato dd/MM/yyyy.');
                 return; 
             }
        }
       
        if(fechaInstalacion != ''){
	        if (!validarFecha(fechaProximaReprueba)) {
	            alert('Por favor, ingrese una Fecha de reprueba válida en el formato dd/MM/yyyy.');
	            return; 
	        }
        }
        
        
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
                numero: $("#numeroCilindro").val(),
                numeroSerie: $("#numeroSerie").val(),
                'idTipoEstado.idMaestroColumna': $("#idTipoEstado").val(),
                'idPaisFabricacion.idMaestroColumna': $("#idPaisFabricacion").val(),
                'idTipoCilindro.idMaestroColumna': $("#idTipoCilindro").val(),
                'idTipoMaterial.idMaestroColumna': $("#idTipoMaterialSel").val(),
                capacidad: $("#capacidad").val(),
                empresaCertificadora: $("#empresaCertificadora").val(),
                normaDisenio: $("#normaDisenio").val(),
                empresaCertificadoraReprueba: $("#empresaCertificadoraReprueba").val(),
                presionReprueba: $("#presionReprueba").val(),
                'idTipoResultado.idMaestroColumna': $("#idTipoResultado").val(),
                idUnidadPresionReprueba : $("#idUMPresionReprueba").val(),
                presionTrabajo: $("#presionTrabajo").val(),
                idUnidadPresionTrabajo : $("#idUMPresionTrabajo").val(),
                nroExpedienteIngreso : $("#nroExpedienteIngreso").val(),
            };
        if ($('#fechaInstalacion').val() !== "") {
            data.fechaInstalacion = reverseDate($('#fechaInstalacion').val());
        }
        if ($("#fechaReprueba").val() !== "") {
            data.fechaReprueba = reverseDate($("#fechaReprueba").val());
        }
        if ($("#fechaCertificacionFabricacion").val() !== "") {
            data.fechaCertificacionFabricacion = reverseDate($("#fechaCertificacionFabricacion").val());
        }
        if ($("#fechaProximaReprueba").val() !== "") {
            data.fechaProximaReprueba = reverseDate($("#fechaProximaReprueba").val());
        }
        if ($("#nombreFabricante").val() !== "") {
            data.nombreFabricante = $("#nombreFabricante").val();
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
    },
    establecerFechaProximaReprueba: function(fechaReprueba, fechaCertificacionFabricacion){
    	if(fechaReprueba == '' || fechaReprueba == null){
    		fechaReprueba = $("#fechaReprueba").val();
    	}
    	if(fechaCertificacionFabricacion == '' || fechaCertificacionFabricacion == null){
    		fechaCertificacionFabricacion = $("#fechaCertificacionFabricacion").val();
    	}
    	if(cantidadAniosSumarFechaProximaReprueba != null && cantidadAniosSumarFechaProximaReprueba != ''){
    		var fechaProximaReprueba = null;
    		if(fechaReprueba != '' && fechaReprueba != null){
    			fechaProximaReprueba =  fechaReprueba.substring(0, 6) + (new Number(fechaReprueba.substring(6, 10)) + new Number(cantidadAniosSumarFechaProximaReprueba));
    		}else if(fechaCertificacionFabricacion != '' && fechaCertificacionFabricacion != null){
    			fechaProximaReprueba =  fechaCertificacionFabricacion.substring(0, 6) + (new Number(fechaCertificacionFabricacion.substring(6, 10)) + new Number(cantidadAniosSumarFechaProximaReprueba));
    		}
    		$("#fechaProximaReprueba").val(fechaProximaReprueba);
    	}else{
    		mensajeGrowl("error", "No se pudo obtener la cantidad de años a sumar para establecer la fecha de próxima reprueba", "");
    	}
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
    $('#fechaCertificacionFabricacion').datepicker();
    $('#fechaInstalacion').datepicker();
    $('#fechaReprueba').datepicker();
    $('#fechaProximaReprueba').datepicker();
    $('#numeroSerie').alphanum(constant.valida.alphanum.alfanumerico);
    //$('#anioFabricacion').alphanum(constant.valida.alphanum.numeros);
    $('#capacidad').numeric(constant.valida.alphanum.decimalTanques);
    $('#presionReprueba').numeric(constant.valida.alphanum.decimalTanques);
    $('#presionTrabajo').numeric(constant.valida.alphanum.decimalTanques);

    $("#idTipoCilindro").change(function () {
        var codigo = $('option:selected', this).attr('codigo');
        var data = {
            codigoTipoCilindro: codigo
        };
        mantenimientoCilindroGnv.tipoMaterial(codigo);
        $.ajax({
            url: baseURL + "pages/cilindroGnv/getTipoMaterialCilindroLst",
            type: 'POST',
            async: false,
            data: data,
            success:function(data){
                $("#idTipoMaterial").val(data['tipoMaterialCilindroLst'][0].descripcion);
                $("#idTipoMaterialSel").val(data['tipoMaterialCilindroLst'][0].idMaestroColumna);
            },
            error:errorAjax
        })
    });
    
    $("#idModulo").change(function () {
    	var codigo = '';
    	var valor = $(this).val();
    	if(valor != ''){
    		codigo = $('option:selected', this).attr('idTipoCilindro');
    		$("#idTipoCilindro").val(codigo);
    		$( "#idTipoCilindro" ).change();
    	}else{
    		$("#idTipoCilindro").val('');
    		$("#idTipoMaterial").val('');
    	}
    });
    
    
    $("#presionTrabajo").change(function () {
    	var presionTrabajo = $("#presionTrabajo").val();
    	if( presionTrabajo != '' ){
    		var presionReprueba = parseFloat(presionTrabajo) * 1.5;
    		$('#presionReprueba').val(presionReprueba);
    	}
    });
    
    if ($("#idTipoCilindro").val() != "") {
        var codigo = $('option:selected', $("#idTipoCilindro")).attr('codigo');
        mantenimientoCilindroGnv.tipoMaterial(codigo);
    }
    
    cantidadAniosSumarFechaProximaReprueba = null;
	$.ajax({
	      url: baseURL + "pages/cilindroGnv/obtenerNumeroAniosSumarFechaProximaReprueba",
	      type: 'POST',
	      async: false,
	      success: function (data) {
	    	  if(data != null && data != ''){
	    		  cantidadAniosSumarFechaProximaReprueba = data;
	    	  }else{
	    		  mensajeGrowl("error", "No se pudo obtener la cantidad de años a sumar para establecer la fecha de próxima reprueba", "");
	    	  }
	      },
	      error:function (data){
	    	  mensajeGrowl("error", "su sesi&#243;n ha expirado", "");
	      }
	}); 
	
    twoDigits();
    confirmer.start();
});

function validarFecha(fecha) {
    const regex = /^(0[1-9]|[12][0-9]|3[01])\/(0[1-9]|1[0-2])\/(\d{4})$/;
    return regex.test(fecha);
}
