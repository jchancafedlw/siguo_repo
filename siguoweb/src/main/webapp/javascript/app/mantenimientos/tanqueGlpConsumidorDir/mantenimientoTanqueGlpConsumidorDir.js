var mantTanqueGlpConsumidorDir = {
		
	init: function(){
	    boton.closeDialog();
	    
	    $form = $('#formMantTanqueGlpConsumidorDir');
	    $form.find('#btnGuardarTanqueGlpConsumidorDir').click(function() {
	    	mantTanqueGlpConsumidorDir.validaGuardarTanque(constant.accion.insertar);
	    });
	    $form.find('#btnEditarTanqueGlpConsumidorDir').click(function() {
	    	mantTanqueGlpConsumidorDir.validaGuardarTanque(constant.accion.modificar);
	    });
	    $form.find('#btnCerrarTanqueGlpConsumidorDir').click(function() {
	        $('#dialogMantTanqueGlpConsumidorDir').dialog('destroy');
	        $("link[href*='bootstrap.min.css']").remove();
	    });

	    $form.find('#fechaInstalacion').datepicker();
	    $form.find('#fechaCertificacion').datepicker();
	    $form.find('#fechaInspeccionReporteDatos').datepicker();
	    
	    $form.find('#fechaCertificacionCI').datepicker();
	    $form.find('#fechaInspeccionExternaCI').datepicker();
	    $form.find('#fechaInspeccionInternaCI').datepicker();
	    
	    confirmer.start();

	    $form.find('#numeroSerie').alphanum(constant.valida.alphanum.numeroSerieTanque);
	    $form.find('#anioFabricacion').alphanum(constant.valida.alphanum.numeros);
	    $form.find('#codigoFabricacion').alphanum(constant.valida.alphanum.alfanumerico);
	    $form.find('#capacidadTanque').numeric(constant.valida.alphanum.numeros);//AFC
	    $form.find('#espesorNominalCabezal').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#longitudTotalCuerpo').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#espesorCuerpo').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#presionDisenoCuerpo').numeric(constant.valida.alphanum.numeros);
	    $form.find('#presionPruebaHidrostatica').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#certificadorConformidad').alphanum(constant.valida.alphanum.alfanumerico);
	    $form.find('#certificadorAutorizacionReporteDatos').alphanum(constant.valida.alphanum.alfanumerico);
	    $form.find("#diametroExterior").numeric(constant.valida.alphanum.decimalTanques);//afc
	    $form.find('#vidaRemaneteCI').numeric(constant.valida.alphanum.decimalTanques);

	},
		
	guardarTanque: function(accion){
		$form = $('#formMantTanqueGlpConsumidorDir');

		var flag = "";
		
		if ($('input[id=pSi]').is(':checked')) {
		    	flag ="S";	    
		 		  
		  } 
		
		if ($('input[id=pNo]').is(':checked')) {
		    	flag ="N";	         	      
		  } 
		
		
		
		var data = {
			idTanqueGlpConsumidorDir: $form.find("#idTanqueGlpConsumidorDir").val(),
			idUnidadSupervisada: $("#IdUnidadSupervisada").val(),
			numero: $form.find("#numero").val(),
			numeroSerie: $form.find("#numeroSerie").val(),
			idEstadoTanque: $form.find("#idEstadoTanque").val(),
			idMesFabricacion: $form.find("#idMesFabricacion").val(),
			anioFabricacion: $form.find("#anioFabricacion").val(),
			nombreFabricante: $form.find("#nombreFabricante").val(),	
			fechaInstalacion: $form.find("#fechaInstalacion").val(),
			idFormaMontaje: $form.find("#idFormaMontaje").val(),
		    codigoFabricacion: $form.find("#codigoFabricacion").val(),
		    capacidadTanque: $form.find("#capacidadTanque").val(),
		    idTipoTanque: $form.find("#idTipoTanque").val(),
		    idTipoCabezal: $form.find("#idTipoCabezal").val(),
		    materialCabezal: $form.find("#materialCabezal").val(),
		    espesorNominalCabezal: $form.find("#espesorNominalCabezal").val(),
		    longitudTotalCuerpo: $form.find("#longitudTotalCuerpo").val(),
		    materialCuerpo: $form.find("#materialCuerpo").val(),
		    espesorCuerpo: $form.find("#espesorCuerpo").val(),
		    presionDisenoCuerpo: $form.find("#presionDisenoCuerpo").val(),
		    presionPruebaHidrostatica: $form.find("#presionPruebaHidrostatica").val(),
		    flagDistanciaSeg: flag,
			idPropTanque: $("#propetarioTanque").val(),
		    
		    certificadoConformidad: $form.find("#certificadoConformidad").val(),
		    empresaCertificacion: $form.find("#empresaCertificacion").val(),
		    fechaCertificacion: $form.find("#fechaCertificacion").val(),
		    certificadorAutorizacionReporteDatos: $form.find("#certificadorAutorizacionReporteDatos").val(),
		    nombreFabricanteReporteDatos: $form.find("#nombreFabricanteReporteDatos").val(),
		    agenciaAutorizadaNbReporteDatos: $form.find("#agenciaAutorizadaNbReporteDatos").val(),
		    inspectorAuotorizadoReporteDatos: $form.find("#inspectorAuotorizadoReporteDatos").val(),
		    fechaInspeccionReporteDatos: $form.find("#fechaInspeccionReporteDatos").val(),
		    diametroExterior: $form.find("#diametroExterior").val(),//afc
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
	        url:baseURL + "pages/tanqueGlpConsumidorDir/guardarMantenimientoTanqueGlpConsumidorDir",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data: {accion: accion, json:JSON.stringify(data)},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                $("#dialogMantTanqueGlpConsumidorDir").dialog("close");
	                mainTanqueGlpConsumidorDir.gridTanqueGlpConsumidorDir('TanqueGlpConsumidorDir');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	
	validaGuardarTanque: function(accion){
		$form = $('#formMantTanqueGlpConsumidorDir');
		
	    var valido = $form.validateAllForm("#divMensajeValidaFormMantTanqueGlpConsumidorDir");
	    var pregunta;

	    const checkboxes = document.querySelectorAll('input[name="checkboxOp"]');
	    const labels = document.querySelectorAll('label[for="pSi"], label[for="pNo"]');
	    var flagActivo = true;
	    if (checkboxes.length === 0 || labels.length === 0) {
	    	flagActivo= false; 
	    }
	    
	    if(flagActivo){
	    	checkboxes.forEach(input => input.classList.remove('error'));
		    labels.forEach(label => label.classList.remove('error'));

		    // Verifica si hay al menos un checkbox marcado
        if (!document.querySelector('input[name="checkboxOp"]:checked')) {
		        checkboxes.forEach(input => input.classList.add('error'));
		        labels.forEach(label => label.classList.add('error'));

            alert('Por favor, seleccione una opción.');
	        return;
		    }	
	    }

	    
	    if(accion=='modificar'){
	        pregunta=constant.preguntaConfirmacion.edit;
	    }else if(accion=='insertar'){
	        pregunta=constant.preguntaConfirmacion.save;
	    }

	    if( valido && mantTanqueGlpConsumidorDir.validaFechaFabricacion() ){
	        confirmer.open(pregunta,"mantTanqueGlpConsumidorDir.guardarTanque('" + accion + "')");
	    }
	},
	
	validaFechaFabricacion: function() {
		$form = $('#formMantTanqueGlpConsumidorDir');
		
	    var fechaInstalacion = $form.find("#fechaInstalacion").val();
	    var fechaCertificacion = $form.find("#fechaCertificacion").val();
	    var anioFabricacion = $form.find("#anioFabricacion").val();
 	   	var mesFabricacion = $form.find("#idMesFabricacion").val();
 	    var presionPruebaHidrostatica = $form.find('#presionPruebaHidrostatica').val();
 	    var diametroExterior = $form.find('#diametroExterior').val();
 	    var presionDisenoCuerpo = $form.find('#presionDisenoCuerpo').val();
 	    var capacidadTanque = $form.find('#capacidadTanque').val();
 	   
 	if(diametroExterior != ''){
 	    if (!esPositivo(diametroExterior)) {
	    	 alert('El Di\u00E1metro exterior ingresado no es v\u00E1lido.');
	 		 $form.find("#diametroExterior").focus();
	 		 return false;
 	     }
 	}
 	if(capacidadTanque != ''){
 	   if (!esPositivo(capacidadTanque)) {
	    	 alert('Capacidad de tanque ingresado no es v\u00E1lido.');
	 		 $form.find("#capacidadTanque").focus();
	 		 return false;
	     }
	    }
 	 
// 	   	if( anioFabricacion == '' && mesFabricacion != '' ){
//	    	alert('El A\u00F1o de Fabricaci\u00F3n no es v\u00E1lido.');
//	    	$form.find("#anioFabricacion").focus();
//	 		 return false;
// 	   	}else if( anioFabricacion != '' && mesFabricacion == '' ){
//	    	alert('El Mes de Fabricaci\u00F3n no es v\u00E1lido.');
//	    	$form.find("#idMesFabricacion").focus();
//	 		 return false;
//	    }
// 	   	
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
	    
//	    if( fechaInstalacion == '' ){
//	   		   alert('El A\u00F1o de instalaci\u00F3n ingresado no es v\u00E1lido');
//	 		   $form.find("#fechaInstalacion").focus();
//	 		   return false;
//		 	}
		 	   
	    if( fechaInstalacion != '' ){
		    var aoDate = fechaInstalacion.split("/");
		    if( aoDate != null ){
		 	   var anioInstalacion = aoDate[2];
		 	   if( parseInt(anioInstalacion) < parseInt(anioFabricacion) ){
		 		   alert('El A\u00F1o de Fabricaci\u00F3n no puede ser posterior al A\u00F1o de Instalaci\u00F3n');
		 		   $form.find("#anioFabricacion").focus();
		 		   return false;
		 	   }
		 	   
		 	   var numeroMesFabricacion = getNumeroMes(mesFabricacion);
		 	   if( numeroMesFabricacion != '' ){
			 	   var fechaFabricacion = '01/' + getNumeroMes(mesFabricacion) + '/' + anioFabricacion;
			 	   if( compareDates(fechaFabricacion, fechaInstalacion) == 1 ){
			 		   alert('La Fecha de Fabricaci\u00F3n no puede ser posterior a la de Instalaci\u00F3n');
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

    gridConsultaAccesoriosTanqueGlpConsumidorDir: function() {
        var nombres = [
            'idTanqueEquipamiento', 'Accesorio', 'Marca', 'Modelo',/* 'Nº Serie',*/ 'Mes - A\u00F1o de Fabricaci\u00F3n',' '
        ];
        var columnas = [
            { name : "idTanqueEquipamiento", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "tanqueEquipamiento.equipamiento", width : 150, sortable : false, hidden: false, align : "center", formatter: mantTanqueGlpConsumidorDir.accesorioColumnFormatter},            
            { name : "marca", width : 120, sortable : false, hidden: false, align : "center" },
            { name : "modelo", width : 120, sortable : false, hidden: false, align : "center" },
            //{ name : "numeroSerie", width : 80, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 120, sortable : false, hidden: false, align : "center", formatter: mantTanqueGlpConsumidorDir.mesAnioColumnFormatter},
            { name : "descargar", width : 20, sortable : false, hidden: false, align : "center", formatter: mantTanqueGlpConsumidorDir.descargarAdjuntoFormatter},

        ];
        
        $("#gridContenedorConsultaAccesoriosTanqueGlpConsumidorDir").html("");
        
        var grid = $("<table>", {
            "id": "gridConsultaAccesoriosTanqueGlpConsumidorDir"
        });
        var pager = $("<div>", {
            "id": "paginacionConsultaAccesoriosTanqueGlpConsumidorDir"
        });
        $("#gridContenedorConsultaAccesoriosTanqueGlpConsumidorDir").append(grid).append(pager);

        grid.jqGrid({
            url: "/siguoweb/pages/tanqueGlpConsumidorDir/buscarAccesoriosTanquesGlpConsumidorDir",
            datatype: "json",
            postData: {
            	idTanqueGlpConsumidorDir: $('#idTanqueGlpConsumidorDir').val()
            },
            hidegrid: false,
            rowNum: 5,
            mtype:'GET',
            pager: "#paginacionConsultaAccesoriosTanqueGlpConsumidorDir",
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
                id: "idAccesoriosTanqueGlpConsumidorDir"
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
    	
		var href = baseURL + 'pages/tanqueGlpConsumidorDir/descargarDocumentoAdjunto?idDocumentoAdjunto=' + rowObject.documentoAdjunto.idDocumentoAdjunto + '&nombreDocumento=' + rowObject.documentoAdjunto.nombreDocumento;
		var output =
			"<a href='" + href + "' class='options' title='Descargar'>" +
			"	<span class='ui-icon ui-icon-circle-arrow-s icons'></span>" +
			"</a>";
    	return output;
    } ,
    
    accesorioColumnFormatter: function(cellvalue, options, rowObject){
    
    	var output = '';
    	if( rowObject.tanqueEquipamiento.equipamiento != null ){
    		output = '<span class="equipamientoPadre">' + rowObject.tanqueEquipamiento.equipamiento +  '</span> - ' + rowObject.tanqueEquipamiento.numeroEquipamiento; 
    	}
    	if( rowObject.tanqueEquipamiento.accesorio != null ){
    		output = '<span class="equipamientoPadre">' + rowObject.tanqueEquipamiento.equipamiento  + '</span> - ' + rowObject.tanqueEquipamiento.accesorio; 
    	}
    	return output;
    },
};

//function esDecimal(cadena) {
//    // Expresión regular para verificar si la cadena es un número decimal
//	var expresionRegular = /^\d+(\.\d+)?$/;
//		 if (expresionRegular.test(cadena)) {
//			 return true;
//         } else {
//        	 return false;
//         }
//}

function esPositivo(cadena) {
    // Expresión regular para verificar si la cadena es un número decimal
    //var expresionRegular = /^\d*\.?\d+$/;
	 var expresionRegular = /^\d+(\.\d+)?$/;
    // Verificar si la cadena cumple con el formato de número decimal y si es mayor o igual a cero
    return expresionRegular.test(cadena) && parseFloat(cadena) >= 0;
}

$(function() {
	mantTanqueGlpConsumidorDir.init();
});
