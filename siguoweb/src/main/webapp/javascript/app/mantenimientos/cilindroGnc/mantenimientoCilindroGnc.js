/**
 * Resumen
 * Objeto                 : mantenimientoCilindroGnc.js
 * Descripción            : JavaScript que maneja inserción y modificación de los mantenimientos Cilindro GNC.
 * Fecha de Creación      : 02/11/2021.
 * PR de Creación         : REQF-001 - Techera.
 * Autor                  : Techera.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones
 * Motivo                Fecha              Nombre              Descripción
 * ---------------------------------------------------------------------------------------------------
 *
 */
var cantidadAniosSumarFechaProximaReprueba = null;
var cantidadAniosAntiguedad = 1;
var fechaCertificacionFabri = null;
var diferenciaAniosCertificacion = 0;
var mantenimientoCilindroGnc = {
    tipoMaterial: function(codigo) {
        var data = {
            codigoTipoCilindro: codigo
        };
        $.ajax({
            url: baseURL + "pages/cilindroGnc/getTipoMaterialCilindroLst",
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
        var validar = $('#formMantenimientoCilindroGnc').validateAllForm("#validaMsjMantenimientoCilindroGnc");
        var pregunta = "";
        var q = false;

        
        var fechaActual = new Date();
        if(fechaCertificacionFabri!=null){
        	

            var fechaCertificacionFabricacionDate = new Date(convertirFecha(fechaCertificacionFabri));
            diferenciaAniosCertificacion = calcularDiferenciaAnios(fechaCertificacionFabricacionDate, fechaActual);

        	const select = document.getElementById('idTipoCilindro');
        	const opcionSeleccionada = select.options[select.selectedIndex];
        	const descripcion = opcionSeleccionada.text;
        	
        	if(descripcion == 'Tipo 1' && diferenciaAniosCertificacion>=5){
        		if($.trim($('#fechaReprueba').val())==''){
        			 $('#fechaReprueba').addClass("error");
        			 q=true;
        		}
        		if($.trim($('#fechaProximaReprueba').val())==''){
        			$('#fechaProximaReprueba').addClass("error");
       			 q=true;
        		}
        		if($.trim($('#idTipoResultado').val())==''){
        			$('#idTipoResultado').addClass("error");
       			 q=true;
        		}
        		if($.trim($('#presionReprueba').val())==''){
        			$('#presionReprueba').addClass("error");
       			 q=true;
        		}
        	}
        	
        	if(descripcion == 'Tipo 2' && diferenciaAniosCertificacion>=4){
        		if($.trim($('#fechaReprueba').val())==''){
        			 $('#fechaReprueba').addClass("error");
        			 q=true;
        		}
        		if($.trim($('#fechaProximaReprueba').val())==''){
        			$('#fechaProximaReprueba').addClass("error");
       			 q=true;
        		}
        		if($.trim($('#idTipoResultado').val())==''){
        			$('#idTipoResultado').addClass("error");
       			 q=true;
        		}
        		if($.trim($('#presionReprueba').val())==''){
        			$('#presionReprueba').addClass("error");
       			 q=true;
        		}
        	}
        	if(descripcion == 'Tipo 4' && diferenciaAniosCertificacion>=4){
        		if($.trim($('#fechaReprueba').val())==''){
        			 $('#fechaReprueba').addClass("error");
        			 q=true;
        		}
        		if($.trim($('#fechaProximaReprueba').val())==''){
        			$('#fechaProximaReprueba').addClass("error");
       			 q=true;
        		}
        		if($.trim($('#idTipoResultado').val())==''){
        			$('#idTipoResultado').addClass("error");
       			 q=true;
        		}
        		if($.trim($('#presionReprueba').val())==''){
        			$('#presionReprueba').addClass("error");
       			 q=true;
        		}
        	}
        	if(descripcion == 'Tipo 3'  && diferenciaAniosCertificacion>=4){
        		if($.trim($('#fechaReprueba').val())==''){
        			 $('#fechaReprueba').addClass("error");
        			 q=true;
        		}
        		if($.trim($('#fechaProximaReprueba').val())==''){
        			$('#fechaProximaReprueba').addClass("error");
       			 q=true;
        		}
        		if($.trim($('#idTipoResultado').val())==''){
        			$('#idTipoResultado').addClass("error");
       			 q=true;
        		}
        		if($.trim($('#presionReprueba').val())==''){
        			$('#presionReprueba').addClass("error");
       			 q=true;
        		}
        	}
        	
        	if (q) return;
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
            confirmer.open(pregunta,"mantenimientoCilindroGnc.guardarMantenimiento('"+accion+"')");
        }
    },
    guardarMantenimiento: function(accion) {
        function reverseDate(date) {
            var dateArr = date.split(/\//);
            return [ dateArr[1], dateArr[0], dateArr[2] ].join('/');
        };
        var data = {
                accion: accion,
                idCilindroGnc: $("#idCilindroGncSel").val(),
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
            url:baseURL + "pages/cilindroGnc/guardarMantenimientoCilindroGnc",
            type:'post',
            async:false,
            dataType:'json',
            data: data,
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    $("#dialogMantenimientoCilindroGnc").dialog("destroy");
                    cilindroGnc.grid('CilindroGnc');
                }else{
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    },
    
	establecerFechaProximaReprueba: function(fechaCertificacionFabricacion ,fechaReprueba){
		var fechaActual = new Date();
		
		const select = document.getElementById('idTipoCilindro');
		const opcionSeleccionada = select.options[select.selectedIndex];
		const descripcion = opcionSeleccionada.text;
    
    	if(fechaCertificacionFabricacion == '' || fechaCertificacionFabricacion == null){
    		fechaReprueba = $("#fechaReprueba").val();
    		cantidadAniosAntiguedad = 1;

    	}
    	
    	if(fechaReprueba == '' || fechaReprueba == null){
    		fechaCertificacionFabricacion = $("#fechaCertificacionFabricacion").val();
            var fechaCertificacionFabricacionDate = new Date(convertirFecha(fechaCertificacionFabricacion));
            
            if (isNaN(fechaCertificacionFabricacionDate.getTime())) {
                console.log("Fecha de certificación de fabricación no válida");
                return;
            }
            
	  	 	if (descripcion == 'Tipo 1') {
		  	 	
	  	 		var	diferenciaAniosCertificacion = calcularDiferenciaAnios(fechaCertificacionFabricacionDate, fechaActual);
	 	 		
	         
			         if (diferenciaAniosCertificacion >= 5) {
			            cantidadAniosAntiguedad = 0;
			         } else {
			         	cantidadAniosAntiguedad = 1;
			         }
	  	 	} else if (descripcion == 'Tipo 2' || descripcion == 'Tipo 3' || descripcion == 'Tipo 4') {
			 		diferenciaAniosCertificacion = calcularDiferenciaAnios(fechaCertificacionFabricacionDate, fechaActual);

			         if (diferenciaAniosCertificacion >= 4) {
			            cantidadAniosAntiguedad = 0;
			         } else {
			         	cantidadAniosAntiguedad = 1;
			         }
	  	 	}

    	}

    	if (descripcion == 'Tipo 1') {
    		cantidadAniosSumarFechaProximaReprueba = 5; 
    	} else if (descripcion == 'Tipo 2' || descripcion == 'Tipo 3' || descripcion == 'Tipo 4') {
    		cantidadAniosSumarFechaProximaReprueba = 4; 
    	}
    	if(cantidadAniosSumarFechaProximaReprueba != null && cantidadAniosSumarFechaProximaReprueba != ''){
    		var fechaProximaReprueba = null;
    		if(fechaReprueba != '' && fechaReprueba != null){
    			fechaProximaReprueba =  fechaReprueba.substring(0, 6) + (new Number(fechaReprueba.substring(6, 10)) + new Number(cantidadAniosSumarFechaProximaReprueba));
        		$("#fechaProximaReprueba").val(fechaProximaReprueba);

    		}else if(fechaCertificacionFabricacion != '' && fechaCertificacionFabricacion != null){
    			if(cantidadAniosAntiguedad == 1){
    			fechaProximaReprueba =  fechaCertificacionFabricacion.substring(0, 6) + (new Number(fechaCertificacionFabricacion.substring(6, 10)) + new Number(cantidadAniosSumarFechaProximaReprueba));
        		$("#fechaProximaReprueba").val(fechaProximaReprueba);
    			}else{
    			$("#fechaProximaReprueba").val('');	
    			}
    		}
    	}else{
    		mensajeGrowl("error", "No se pudo obtener la cantidad de años a sumar para establecer la fecha de próxima reprueba", "");
    	}
    }
}

//reglas de fecha reprueba prox
$('#fechaCertificacionFabricacion').change(function() {
	 	
	fechaCertificacionFabricacion = ($(this).val());
 	fechaCertificacionFabri = ($(this).val());

	if($.trim($('#idModulo').val())==''){
		alert("Debe seleccionar un módulo");
		$('#fechaCertificacionFabricacion').val('');
		return;
	}
	if(cantidadAniosAntiguedad == 1){
		mantenimientoCilindroGnc.establecerFechaProximaReprueba(fechaCertificacionFabricacion,null);
	}
});
$('#fechaReprueba').change(function() {
	
	fechaReprueba = ($(this).val());
	
	if($.trim($('#idModulo').val())==''){
		alert("Debe seleccionar un módulo");
		$('#fechaReprueba').val('');
		return;
	}
	if(cantidadAniosAntiguedad == 0){
		mantenimientoCilindroGnc.establecerFechaProximaReprueba(null,fechaReprueba);
	}
	
});

function calcularDiferenciaAnios(fechaInicio, fechaFin) {
    var diferenciaAnios = fechaFin.getFullYear() - fechaInicio.getFullYear();
    
    if (
        fechaFin.getMonth() < fechaInicio.getMonth() || 
        (fechaFin.getMonth() == fechaInicio.getMonth() && fechaFin.getDate() < fechaInicio.getDate())
    ) {
        diferenciaAnios--;
    }
    return diferenciaAnios;
}

$(function(){
    $('#btnGuardarMantenimiento').click(function(){
        mantenimientoCilindroGnc.validaGuardarMantenimiento(constant.accion.insertar);
    });
    $('#btnEditarMantenimiento').click(function(){
        mantenimientoCilindroGnc.validaGuardarMantenimiento(constant.accion.modificar);
    });
    $('#btnCerrarMantenimiento').click(function(){
        $('#dialogMantenimientoCilindroGnc').dialog('destroy');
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
        mantenimientoCilindroGnc.tipoMaterial(codigo);
        $.ajax({
            url: baseURL + "pages/cilindroGnc/getTipoMaterialCilindroLst",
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
        mantenimientoCilindroGnc.tipoMaterial(codigo);
    }
    
    cantidadAniosSumarFechaProximaReprueba = null;
	$.ajax({
	      url: baseURL + "pages/cilindroGnc/obtenerNumeroAniosSumarFechaProximaReprueba",
	      type: 'POST',
	      data: {idActividad: $("#IdActividad").val()},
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
function convertirFecha(fecha) {
    var partes = fecha.split('/'); 
    return partes[2] + '-' + partes[1] + '-' + partes[0]; 
}