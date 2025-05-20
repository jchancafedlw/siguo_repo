var mantTanqueGlpPlantaEnv = {
		
	init: function(){
	    boton.closeDialog();
	    
	    $form = $('#formMantTanqueGlpPlantaEnv');
	    $form.find('#btnGuardarTanqueGlpPlantaEnv').click(function() {
	    	mantTanqueGlpPlantaEnv.validaGuardarTanque(constant.accion.insertar);
	    });
	    $form.find('#btnEditarTanqueGlpPlantaEnv').click(function() {
	    	mantTanqueGlpPlantaEnv.validaGuardarTanque(constant.accion.modificar);
	    });
	    $form.find('#btnCerrarTanqueGlpPlantaEnv').click(function() {
	        $('#dialogMantTanqueGlpPlantaEnv').dialog('destroy');
	        $("link[href*='bootstrap.min.css']").remove();
	    });

	   // $form.find('#fechaInstalacion').datepicker();
	    
	    $form.find("#fechaInstalacion").datepicker({
	    	    dateFormat: 'dd/mm/yy',
	    	    changeMonth: true,
	    	    changeYear: true,
	    	    maxDate: new Date(), 
	    	    yearRange: '1950:' + new Date().getFullYear() 
	    	});
	     
	    $form.find('#fechaCertificacion').datepicker();

	    confirmer.start();

	    $form.find('#numeroSerie').alphanum(constant.valida.alphanum.numeroSerieTanque);
	    $form.find('#anioFabricacion').alphanum(constant.valida.alphanum.numeros);
	    $form.find('#capacidadTotal').numeric(constant.valida.alphanum.numeros);
	    $form.find('#areaSuperficieExternaTanque').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#longitudTotal').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#diametroExterior').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#espesorNominalCuerpo').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#espesorNominalCabezal').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#presionDiseno').numeric(constant.valida.alphanum.decimalTanques);
	    $form.find('#certificadoConformidad').alphanum(constant.valida.alphanum.alfanumerico);
	},
		
	guardarTanque: function(accion){
		$form = $('#formMantTanqueGlpPlantaEnv');

		var data = {
			idTanqueGlpPlantaEnv: $form.find("#idTanqueGlpPlantaEnv").val(),
			idUnidadSupervisada: $("#IdUnidadSupervisada").val(),
			numero: $form.find("#numero").val(),
			numeroSerie: $form.find("#numeroSerie").val(),
			idEstadoTanque: $form.find("#idEstadoTanque").val(),
			fechaInstalacion: $form.find("#fechaInstalacion").val(),
			capacidadTotal: $form.find("#capacidadTotal").val(),
			idMesFabricacion: $form.find("#idMesFabricacion").val(),
			anioFabricacion: $form.find("#anioFabricacion").val(),
			nombreFabricante: $form.find("#nombreFabricante").val(),
			idTipoTanque: $form.find("#idTipoTanque").val(),
			areaSuperficieExternaTanque: $form.find("#areaSuperficieExternaTanque").val(),
			idTipoCabezal: $form.find("#idTipoCabezal").val(),
			longitudTotal: $form.find("#longitudTotal").val(),
			diametroExterior: $form.find("#diametroExterior").val(),
			materialCuerpo: $form.find("#materialCuerpo").val(),
			materialCabezal: $form.find("#materialCabezal").val(),
			espesorNominalCuerpo: $form.find("#espesorNominalCuerpo").val(),
			espesorNominalCabezal: $form.find("#espesorNominalCabezal").val(),
			idFormaMontaje: $form.find("#idFormaMontaje").val(),
			idNormaDisenoFabricacion: $form.find("#idNormaDisenoFabricacion").val(),
			idRadiagrafiadoLongitudinal: $form.find("#idRadiagrafiadoLongitudinal").val(),
			idRadiagrafiadoCircunferencial: $form.find("#idRadiagrafiadoCircunferencial").val(),
			presionDiseno: $form.find("#presionDiseno").val(),
			fechaCertificacion: $form.find("#fechaCertificacion").val(),
			idCertificadoPor: $form.find("#idCertificadoPor").val(),
			nombreInspector: $form.find("#nombreInspector").val(),
			nombreOrganismoAcreditadoInacal: $form.find("#nombreOrganismoAcreditadoInacal").val(),
			certificadoConformidad: $form.find("#certificadoConformidad").val(),
			idUMAreaSuperficieExterna: $("#idUMAreaSuperficieExterna").val(),
			idTtipoDiametroExterior: $("#tipoDiametroExterior").val(),
		    diametroCuerpo: $("#diametroCuerpo").val(),
		    idTipoDiametroCuerpo: $("#idDiametroCuerpoTipo").val(),
		};
	    
	    $.ajax({
	        url:baseURL + "pages/tanqueGlpPlantaEnv/guardarMantenimientoTanqueGlpPlantaEnv",
	        type:'post',
	        async:false,
	        dataType:'json',
	        data: {accion: accion, json:JSON.stringify(data)},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                $("#dialogMantTanqueGlpPlantaEnv").dialog("close");
	                mainTanqueGlpPlantaEnv.gridTanqueGlpPlantaEnv('TanqueGlpPlantaEnv');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	
	validaGuardarTanque: function(accion){
		$form = $('#formMantTanqueGlpPlantaEnv');
		
	    var valido = $form.validateAllForm("#divMensajeValidaFormMantTanqueGlpPlantaEnv");
	    var pregunta;

	    if(accion=='modificar'){
	        pregunta=constant.preguntaConfirmacion.edit;
	    }else if(accion=='insertar'){
	        pregunta=constant.preguntaConfirmacion.save;
	    }

	    if( valido && mantTanqueGlpPlantaEnv.validaFechaFabricacion() ){
	        confirmer.open(pregunta,"mantTanqueGlpPlantaEnv.guardarTanque('" + accion + "')");
	    }
	},
	
	validaFechaFabricacion: function() {
		$form = $('#formMantTanqueGlpPlantaEnv');
		
	    var fechaInstalacion = $form.find("#fechaInstalacion").val();
	    var fechaCertificacion = $form.find("#fechaCertificacion").val();
	    var anioFabricacion = $form.find("#anioFabricacion").val();
 	   	var mesFabricacion = $form.find("#idMesFabricacion").val();
	    var capacidadTotal = $form.find('#capacidadTotal').val();
	    var presionDiseno = $form.find('#presionDiseno').val();
	    
	    
//	    if (esDecimal(presionDiseno)) {
//	    	 alert('Presion de dise\u00F1o ingresada no es v\u00E1lido.');
//	 		 $form.find("#presionDiseno").focus();
//	 		 return false;
//	    }
 	   	
	    if( presionDiseno.trim() == '' ){
	    	alert('La presi\u00F3n de dise\u00F1o ingresado no es v\u00E1lido.');
	    	$form.find("#presionDiseno").focus();
	    	return false;
	    }
	    
 	   if($.trim(capacidadTotal)=='0'){
 		  alert('La capacidad de galones ingresada no es v\u00E1lido.');
 		   $form.find("#capacidadTotal").focus();
 		  return false;
		}
	    
 	   if($.trim(capacidadTotal)<80){
 		  alert('La capacidad del tanque debe ser mayor o igual a 80 galones.');
 		   $form.find("#capacidadTotal").focus();
 		  return false;
		}
 	   
// 	   	if( anioFabricacion == '' && mesFabricacion != '' ){
//	    	alert('El A\u00F1o de Fabricaci\u00F3n no es v\u00E1lido.');
//	    	$form.find("#anioFabricacion").focus();
//	    	return false;
// 	   	}else if( anioFabricacion != '' && mesFabricacion == '' ){
//	    	alert('El Mes de Fabricaci\u00F3n no es v\u00E1lido.');
//	    	$form.find("#idMesFabricacion").focus();
//	    	return false;
//	    }
 	   	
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

	
    gridConsultaAccesoriosTanqueGlpPlantaEnv: function() {
        var nombres = [
            'idTanqueEquipamiento', 'Servicio', 'Accesorio', 'Marca', 'Modelo', /*'Nº Serie',*/ 'Mes - A\u00F1o de Fabricaci\u00F3n', '',
        ];
        var columnas = [
            { name : "idTanqueEquipamiento", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "tanqueEquipamiento.equipamiento", width : 150, sortable : false, hidden: false, align : "center", formatter: mantTanqueGlpPlantaEnv.accesorioColumnFormatter},
            { name : "accesorio", width : 150, sortable : false, hidden: false, align : "center" },
            { name : "marca", width : 120, sortable : false, hidden: false, align : "center" },
            { name : "modelo", width : 120, sortable : false, hidden: false, align : "center" },
            //{ name : "numeroSerie", width : 80, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 120, sortable : false, hidden: false, align : "center", formatter: mantTanqueGlpPlantaEnv.mesAnioColumnFormatter},
            { name : "descargar", width : 30, sortable : false, hidden: false, align : "center", formatter: mantTanqueGlpPlantaEnv.descargarAdjuntoFormatter},
        ];
        
        $("#gridContenedorConsultaAccesoriosTanqueGlpPlantaEnv").html("");
        
        var grid = $("<table>", {
            "id": "gridConsultaAccesoriosTanqueGlpPlantaEnv"
        });
        var pager = $("<div>", {
            "id": "paginacionConsultaAccesoriosTanqueGlpPlantaEnv"
        });
        $("#gridContenedorConsultaAccesoriosTanqueGlpPlantaEnv").append(grid).append(pager);

        grid.jqGrid({
            url: "/siguoweb/pages/tanqueGlpPlantaEnv/buscarAccesoriosTanquesGlpPlantaEnv",
            datatype: "json",
            postData: {
            	idTanqueGlpPlantaEnv: $('#idTanqueGlpPlantaEnv').val()
            },
            hidegrid: false,
            rowNum: 5,
            mtype:'GET',
            pager: "#paginacionConsultaAccesoriosTanqueGlpPlantaEnv",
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
                id: "idAccesoriosTanqueGlpPlantaEnv"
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

    accesorioColumnFormatter: function(cellvalue, options, rowObject){
    	var output = '';
    	if( rowObject.tanqueEquipamiento.equipamiento != null ){
    		output = rowObject.tanqueEquipamiento.equipamiento;
    	}
    	if( rowObject.accesorio == null && rowObject.tanqueEquipamiento.numeroEquipamiento != null ){
    		output = output + ' ' + rowObject.tanqueEquipamiento.numeroEquipamiento;
    	}
    	if( rowObject.accesorio != null && rowObject.tanqueEquipamiento.numeroEquipamiento != null ){
    		output = output + ' ' + rowObject.tanqueEquipamiento.numeroEquipamiento;
    	}
    	return output;
    },
    
    descargarAdjuntoFormatter: function(cellvalue, options, rowObject){
    	
    	if( rowObject.documentoAdjunto == null){
    		return '';
    	}
    	if( rowObject.documentoAdjunto.idDocumentoAdjunto == null || rowObject.documentoAdjunto.idDocumentoAdjunto == '' ){
    		return '';
    	}
    	
		var href = baseURL + 'pages/tanqueGlpPlantaEnv/descargarDocumentoAdjunto?idDocumentoAdjunto=' + rowObject.documentoAdjunto.idDocumentoAdjunto + '&nombreDocumento=' + rowObject.documentoAdjunto.nombreDocumento;
		var output =
			"<a href='" + href + "' class='options' title='Descargar'>" +
			"	<span class='ui-icon ui-icon-search icons'></span>" +
			"</a>";
    	return output;
    	}
};

function esDecimal(cadena) {
    // Expresión regular para verificar si la cadena es un número decimal
    var expresionRegular = /^\d*\.?\d+$/;
    return expresionRegular.test(cadena);
}

$(function() {
	mantTanqueGlpPlantaEnv.init();
});
