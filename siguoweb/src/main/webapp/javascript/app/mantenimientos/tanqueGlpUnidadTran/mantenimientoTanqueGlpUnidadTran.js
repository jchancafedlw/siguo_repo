var mantTanqueGlpUnidadTran = {
		
	init: function(){
	    boton.closeDialog();
	    
	    $form = $('#formMantTanqueGlpUnidadTran');
	    $form.find('#btnGuardarTanqueGlpUnidadTran').click(function() {
	    	mantTanqueGlpUnidadTran.validaGuardarTanque(constant.accion.insertar);
	    });
	    $form.find('#btnEditarTanqueGlpUnidadTran').click(function() {
	    	mantTanqueGlpUnidadTran.validaGuardarTanque(constant.accion.modificar);
	    });
	    $form.find('#btnCerrarTanqueGlpUnidadTran').click(function() {
	        $('#dialogMantTanqueGlpUnidadTran').dialog('destroy');
	        $("link[href*='bootstrap.min.css']").remove();
	    });

	    $form.find('#fechaMontaje').datepicker();
	    $form.find('#fechaCertificacion').datepicker();
	    $form.find('#fechaUltimaCertificacionCuerpo').datepicker();
	    $form.find('#fechaInspeccionReporteDatos').datepicker();

	    $form.find('#fechaCertificacionCI').datepicker();
	    $form.find('#fechaInspeccionExternaCI').datepicker();
	    $form.find('#fechaInspeccionInternaCI').datepicker();
	    
	    confirmer.start();

	    $form.find('#numeroSerie').alphanum(constant.valida.alphanum.numeroSerieTanque);
	    $form.find('#anioFabricacion').alphanum(constant.valida.alphanum.numeros);
	    $form.find('#codigoFabricacion').alphanum(constant.valida.alphanum.alfanumerico);
	    $form.find('#capacidadTanque').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#espesorNominalCabezal').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#longitudTotalCuerpo').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#espesorCuerpo').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#certificadorConformidad').alphanum(constant.valida.alphanum.alfanumerico);
	    $form.find('#certificadorAutorizacionReporteDatos').alphanum(constant.valida.alphanum.alfanumerico);
	    $form.find("#diametroExterior").numeric(constant.valida.alphanum.decimalTanques);//afc
	    $form.find('#vidaRemaneteCI').numeric(constant.valida.alphanum.decimalTanques);

	},
		
	guardarTanque: function(accion){
		$form = $('#formMantTanqueGlpUnidadTran');

		var data = {
			idTanqueGlpUnidadTran: $form.find("#idTanqueGlpUnidadTran").val(),
			idUnidadSupervisada: $("#IdUnidadSupervisada").val(),
			numero: $form.find("#numero").val(),
			numeroSerie: $form.find("#numeroSerie").val(),
			idEstadoTanque: $form.find("#idEstadoTanque").val(),
			idMesFabricacion: $form.find("#idMesFabricacion").val(),
			anioFabricacion: $form.find("#anioFabricacion").val(),
			nombreFabricante: $form.find("#nombreFabricante").val(),	
		    fechaMontaje: $form.find("#fechaMontaje").val(),
		    codigoFabricacion: $form.find("#codigoFabricacion").val(),
		    capacidadTanque: $form.find("#capacidadTanque").val(),
		    idTipoTanque: $form.find("#idTipoTanque").val(),
		    idTipoCabezal: $form.find("#idTipoCabezal").val(),
		    materialCabezal: $form.find("#materialCabezal").val(),
		    espesorNominalCabezal: $form.find("#espesorNominalCabezal").val(),
		    longitudTotalCuerpo: $form.find("#longitudTotalCuerpo").val(),
		    materialCuerpo: $form.find("#materialCuerpo").val(),
		    espesorCuerpo: $form.find("#espesorCuerpo").val(),
		    idUbicacionMonholeCuerpo: $form.find("#idUbicacionMonholeCuerpo").val(),
		    fechaUltimaCertificacionCuerpo: $form.find("#fechaUltimaCertificacionCuerpo").val(),
		    
		    certificadoConformidad: $form.find("#certificadoConformidad").val(),
		    empresaCertificacion: $form.find("#empresaCertificacion").val(),
		    fechaCertificacion: $form.find("#fechaCertificacion").val(),
		    certificadorAutorizacionReporteDatos: $form.find("#certificadorAutorizacionReporteDatos").val(),
		    nombreFabricanteReporteDatos: $form.find("#nombreFabricanteReporteDatos").val(),
		    agenciaAutorizadaNbReporteDatos: $form.find("#agenciaAutorizadaNbReporteDatos").val(),
		    inspectorAuotorizadoReporteDatos: $form.find("#inspectorAuotorizadoReporteDatos").val(),
		    fechaInspeccionReporteDatos: $form.find("#fechaInspeccionReporteDatos").val(),
		    diametroExterior: $form.find("#diametroExterior").val(),//afc
		    idFormaMontaje: $form.find("#idFormaMontaje").val(),//afc
		    //cambios
			numeroCertificadoCI: $("#numeroCertificadoCI").val(),
			organismoInsperccionCI: $("#organismoInsperccionCI").val(),
			codigoInsperccionCI: $("#codigoInsperccionCI").val(),
			fechaCertificacionCI: $("#fechaCertificacionCI").val(),
			anioCertificacionCI: $("#anioCertificacionCI").val(),
			fabricacionCI: $("#fabricacionCI").val(),
			vidaRemaneteCI: $("#vidaRemaneteCI").val(),
			fechaInspeccionExternaCI: $("#fechaInspeccionExternaCI").val(),
			fechaInspeccionInternaCI: $("#fechaInspeccionInternaCI").val(),

		};
	    
	    $.ajax({
	        url:baseURL + "pages/tanqueGlpUnidadTran/guardarMantenimientoTanqueGlpUnidadTran",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data: {accion: accion, json:JSON.stringify(data)},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                $("#dialogMantTanqueGlpUnidadTran").dialog("close");
	                mainTanqueGlpUnidadTran.gridTanqueGlpUnidadTran('TanqueGlpUnidadTran');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	
	validaGuardarTanque: function(accion){
		$form = $('#formMantTanqueGlpUnidadTran');
		
	    var valido = $form.validateAllForm("#divMensajeValidaFormMantTanqueGlpUnidadTran");
	    var pregunta;

	    if(accion=='modificar'){
	        pregunta=constant.preguntaConfirmacion.edit;
	    }else if(accion=='insertar'){
	        pregunta=constant.preguntaConfirmacion.save;
	    }

	    if( valido && mantTanqueGlpUnidadTran.validaFechaFabricacion() ){
	        confirmer.open(pregunta,"mantTanqueGlpUnidadTran.guardarTanque('" + accion + "')");
	    }
	},
	
	validaFechaFabricacion: function() {
		$form = $('#formMantTanqueGlpUnidadTran');
		
	    var fechaMontaje = $form.find("#fechaMontaje").val();
	    var fechaCertificacion = $form.find("#fechaCertificacion").val();
	    var anioFabricacion = $form.find("#anioFabricacion").val();
 	   	var mesFabricacion = $form.find("#idMesFabricacion").val();
 	   var diametroExterior = $form.find('#diametroExterior').val();
 	   	

 	 	if(diametroExterior != ''){
 	   if (!esPositivo(diametroExterior)) {
	    	 alert('El Di\u00E1metro exterior ingresado no es v\u00E1lido.');
	 		 $form.find("#diametroExterior").focus();
	 		 return false;
	     }
 	 	}
 	   	
// 	   	if( anioFabricacion == '' && mesFabricacion != '' ){
//	    	alert('El A\u00F1o de Fabricaci\u00F3n no es v\u00E1lido.');
//	    	$form.find("#anioFabricacion").focus();
//	    	return false;
// 	   	}else if( anioFabricacion != '' && mesFabricacion == '' ){
//	    	alert('El Mes de Fabricaci\u00F3n no es v\u00E1lido.');
//	    	$form.find("#idMesFabricacion").focus();
//	    	return false;
// 	   	}
 	   	
 	// Verificar si el valor ingresado es una fecha válida o un año válido
  	   if (fechaMontaje.match(/^\d{4}$/)) {  // Si es un año (4 dígitos)
  	       var anio = parseInt(fechaMontaje, 10);
  	       if (!esAnioValido(anio)) {
  	           alert("El año debe ser mayor a 1950 y menor o igual al año actual.");
 		    	return false;

  	       }  
  	   }
  	   
  	   
	    if( anioFabricacion != '' ){
		    if( anioFabricacion.trim().length != 4 ){
		    	alert('El A\u00F1o de Fabricaci\u00F3n no es v\u00E1lido.');
		    	$form.find("#anioFabricacion").focus();
		    	return false;
		    }
		    if( parseInt(anioFabricacion) < 1900 ){
		    	alert('El A\u00F1o de Fabricaci\u00F3n no es v\u00E1lido.');
		    	$form.find("#anioFabricacion").focus();
		    	return false;
		    }
		    if( parseInt(anioFabricacion) > new Date().getFullYear() ){
		    	alert('El A\u00F1o de Fabricaci\u00F3n no debe ser posterior al a\u00F1o actual.');
		    	$form.find("#anioFabricacion").focus();
		    	return false;
		    }
	    }
	    
	    if( fechaMontaje != '' ){
		    var aoDate = fechaMontaje.split("/");
		    if( aoDate != null ){
		 	   var anioMontaje = aoDate[2];
		 	   if( parseInt(anioMontaje) < parseInt(anioFabricacion) ){
		 		   alert('El A\u00F1o de Fabricaci\u00F3n no puede ser posterior al A\u00F1o de Montaje');
		 		   $form.find("#anioFabricacion").focus();
		 		   return false;
		 	   }
		 	   
		 	   var numeroMesFabricacion = getNumeroMes(mesFabricacion);
		 	   if( numeroMesFabricacion != '' ){
			 	   var fechaFabricacion = '01/' + getNumeroMes(mesFabricacion) + '/' + anioFabricacion;
			 	   if( compareDates(fechaFabricacion, fechaMontaje) == 1 ){
			 		   alert('La Fecha de Fabricaci\u00F3n no puede ser posterior a la de Montaje');
			 		   $form.find("#anioFabricacion").focus();
			 		   return false;
			 	   }  
		 	   }
		    }	
	    }
	    
	    if( fechaCertificacion != '' ){
		    var aoDate = fechaCertificacion.split("/");
		    if( aoDate != null ){
		 	   var anioCertificacion = aoDate[2];
		 	   if( parseInt(anioCertificacion) < parseInt(anioFabricacion) ){
		 		   alert('El A\u00F1o de Fabricaci\u00F3n no puede ser posterior al A\u00F1o de Certificaci\u00F3n');
		 		   $form.find("#anioFabricacion").focus();
		 		   return false;
		 	   }
		 	   
		 	   var numeroMesFabricacion = getNumeroMes(mesFabricacion);
		 	   if( numeroMesFabricacion != '' ){
			 	   var fechaFabricacion = '01/' + getNumeroMes(mesFabricacion) + '/' + anioFabricacion;
			 	   if( compareDates(fechaFabricacion, fechaCertificacion) == 1 ){
			 		   alert('La Fecha de Fabricaci\u00F3n no puede ser posterior a la de Certificaci\u00F3n');
			 		   $form.find("#anioFabricacion").focus();
			 		   return false;
			 	   }  
		 	   }
		    }	
	    }
	    

	    return true;
	},

    gridConsultaAccesoriosTanqueGlpUnidadTran: function() {
        var nombres = [
            'idTanqueEquipamiento', 'Accesorio', 'Marca', 'Modelo', /*'Nº Serie',*/ 'Mes - A\u00F1o de Fabricaci\u00F3n',' ',
        ];
        var columnas = [
            { name : "idTanqueEquipamiento", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "tanqueEquipamiento.equipamiento", width : 150, sortable : false, hidden: false, align : "center", formatter: mantTanqueGlpUnidadTran.accesorioColumnFormatter},
            { name : "marca", width : 120, sortable : false, hidden: false, align : "center" },
            { name : "modelo", width : 120, sortable : false, hidden: false, align : "center" },
           // { name : "numeroSerie", width : 80, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 120, sortable : false, hidden: false, align : "center", formatter: mantTanqueGlpUnidadTran.mesAnioColumnFormatter},
            { name : "descargar", width : 30, sortable : false, hidden: false, align : "center", formatter: mantTanqueGlpUnidadTran.descargarAdjuntoFormatter},

        ];
        
        $("#gridContenedorConsultaAccesoriosTanqueGlpUnidadTran").html("");
        
        var grid = $("<table>", {
            "id": "gridConsultaAccesoriosTanqueGlpUnidadTran"
        });
        var pager = $("<div>", {
            "id": "paginacionConsultaAccesoriosTanqueGlpUnidadTran"
        });
        $("#gridContenedorConsultaAccesoriosTanqueGlpUnidadTran").append(grid).append(pager);

        grid.jqGrid({
            url: "/siguoweb/pages/tanqueGlpUnidadTran/buscarAccesoriosTanquesGlpUnidadTran",
            datatype: "json",
            postData: {
            	idTanqueGlpUnidadTran: $('#idTanqueGlpUnidadTran').val()
            },
            hidegrid: false,
            rowNum: 5,
            mtype:'GET',
            pager: "#paginacionConsultaAccesoriosTanqueGlpUnidadTran",
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: nombres,
            colModel: columnas,
            height: "auto",
            viewrecords: true,
            caption: "Listado de Accesorios",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idAccesoriosTanqueGlpUnidadTran"
            },
        });
        
        grid.jqGrid('setGridWidth', '740');
    },
    
    mesAnioColumnFormatter: function(cellvalue, options, rowObject){
    	var output = '';
    	if( rowObject.mesFabricacion != null ){
    		output += rowObject.mesFabricacion; 
    	}
    	
    	if( rowObject.anioFabricacion != null ){
    		output += ' - ' + rowObject.anioFabricacion; 
    	}
    	return output;
    },
    descargarAdjuntoFormatter: function(cellvalue, options, rowObject){
    	if( rowObject.documentoAdjunto == null || rowObject.documentoAdjunto.idDocumentoAdjunto == null || rowObject.documentoAdjunto.idDocumentoAdjunto == '' ){
    		return '';
    	}
    
		var href = baseURL + 'pages/tanqueGlpUnidadTran/descargarDocumentoAdjunto?idDocumentoAdjunto=' + rowObject.documentoAdjunto.idDocumentoAdjunto + '&nombreDocumento=' + rowObject.documentoAdjunto.nombreDocumento;
		var output =
			"<a href='" + href + "' class='options' title='Descargar'>" +
			"	<span class='ui-icon ui-icon-circle-arrow-s icons'></span>" +
			"</a>";
    	return output;
    } ,
    accesorioColumnFormatter: function(cellvalue, options, rowObject){
    	console.log(rowObject)
    	var output = '';
    	if( rowObject.tanqueEquipamiento.equipamiento != null ){
    		output = '<span class="equipamientoPadre">' + rowObject.tanqueEquipamiento.equipamiento + '</span> - ' + rowObject.tanqueEquipamiento.numeroEquipamiento; 
    	}
    	if( rowObject.tanqueEquipamiento.accesorio != null ){
    		output = '<span class="equipamientoPadre">' + rowObject.tanqueEquipamiento.equipamiento  + '</span> - ' + rowObject.tanqueEquipamiento.accesorio; 
    	}
    	return output;
    },
};

//Función para validar si el valor es una fecha válida
function esFechaValida(fecha) {
    var regexFecha = /^(\d{2})\/(\d{2})\/(\d{4})$/; // Expresión regular para formato dd/mm/yyyy
    var resultado = fecha.match(regexFecha);
    
    if (resultado) {
        var dia = parseInt(resultado[1], 10);
        var mes = parseInt(resultado[2], 10) - 1; // Los meses en JavaScript van de 0 a 11
        var anio = parseInt(resultado[3], 10);
        
        // Crear un objeto Date con la fecha proporcionada
        var fechaObjeto = new Date(anio, mes, dia);
        
        // Verificar si la fecha es válida
        return fechaObjeto.getDate() === dia && fechaObjeto.getMonth() === mes && fechaObjeto.getFullYear() === anio;
    }
    return false;
}

// Función para validar el año
function esAnioValido(anio) {
    var anioActual = new Date().getFullYear();
    return anio > 1950 && anio <= anioActual;
}

function esPositivo(cadena) {
	 var expresionRegular = /^\d+(\.\d+)?$/;
    return expresionRegular.test(cadena) && parseFloat(cadena) >= 0;
}

$(function() {
	mantTanqueGlpUnidadTran.init();
});
