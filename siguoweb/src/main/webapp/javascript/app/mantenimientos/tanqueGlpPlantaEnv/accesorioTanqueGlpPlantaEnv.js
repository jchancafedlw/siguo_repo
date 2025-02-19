var mainAccesorioTanqueGlpPlantaEnv = {
		
	init: function(){
	    boton.closeDialog();
	    
	    $form = $('#formAccesorioTanqueGlpPlantaEnv');

	    $form.find('#accesorioIdEquipamiento').change(function() {
	    	mainAccesorioTanqueGlpPlantaEnv.onchange_equipamiento();
	    });

	    $form.find('#btnCerrarAccesorioTanqueGlpPlantaEnv').click(function() {
	        $('#dialogAccesorioTanqueGlpPlantaEnv').dialog('destroy');
	        $("link[href*='bootstrap.min.css']").remove();
	    });
	    
	    $form.find('#btnNuevoAccesorioTanqueGlpPlantaEnv').click(function(){
	    	mainAccesorioTanqueGlpPlantaEnv.ejecutarAccionAccesorio(constant.accion.insertar);
	    }); 
	    
	    confirmer.start();
	    
	    mainAccesorioTanqueGlpPlantaEnv.gridAccesoriosTanqueGlpPlantaEnv();
	},
	
	onchange_equipamiento: function(){
		$form = $('#formAccesorioTanqueGlpPlantaEnv');
		
		if( $form.find("#accesorioIdEquipamiento").val() == '' ){
			$form.find("#btnNuevoAccesorioTanqueGlpPlantaEnv").hide();
			return;
		}
		
		$form.find("#btnNuevoAccesorioTanqueGlpPlantaEnv").show();
	},

	ejecutarAccionAccesorio: function(accion, rowid){
		if( accion == constant.accion.insertar ){
			mainAccesorioTanqueGlpPlantaEnv.permiteAgregarAccesorio();
		}else if( accion == constant.accion.modificar ){
			var row = $('#gridAccesoriosTanqueGlpPlantaEnv').jqGrid('getRowData', rowid);
			var idTanqueEquipamiento = row.idTanqueEquipamiento;
			mantAccesorioTanqueGlpPlantaEnv.abrirDialogAccesorioTanqueGlpPlantaEnv(constant.accion.modificar, idTanqueEquipamiento);
		}else if( accion == constant.accion.eliminar ){
			var row = $('#gridAccesoriosTanqueGlpPlantaEnv').jqGrid('getRowData', rowid);
			var idTanqueEquipamiento = row.idTanqueEquipamiento;
			mantAccesorioTanqueGlpPlantaEnv.abrirDialogAccesorioTanqueGlpPlantaEnv(constant.accion.eliminar, idTanqueEquipamiento);
			
			$('#formMantAccesorioTanqueGlpPlantaEnv input[type=text], #formMantAccesorioTanqueGlpPlantaEnv select').attr('disabled', true);
		}
	},
	
	permiteAgregarAccesorio: function(){
		$form = $('#formAccesorioTanqueGlpPlantaEnv');
		
        $.ajax({
            url:baseURL + "pages/tanqueGlpPlantaEnv/permiteAgregarAccesorio",
            type:'GET',
            async:false,
            data: {
                idTanqueGlpPlantaEnv: $form.find("#accesorioIdTanqueGlpPlantaEnv").val(),
                idTipoEquipamiento: $form.find("#accesorioIdEquipamiento").val()
            },
            beforeSend: loading.open,
            success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	            	//if( data.permitido == true ){
	            		mantAccesorioTanqueGlpPlantaEnv.abrirDialogAccesorioTanqueGlpPlantaEnv(constant.accion.insertar, '');
	            	//}else{
	            	//	tipoEquipamiento = $form.find("#accesorioIdEquipamiento option:selected" ).text();
	            	//	mensajeGrowl("error", "No es posible registrar m\u00e1s accesorios de tipo " + tipoEquipamiento, "");
	            	//}
	            }else{
	            	mensajeGrowl("error", data.mensaje, "");
	            }
            },
            error:errorAjax
        });
	},

    gridAccesoriosTanqueGlpPlantaEnv: function() {
        var nombres = [
            'idTanqueEquipamiento', 'Servicio', 'Accesorio', 'Marca', 'Modelo', /*'N� Serie',*/ 'Mes - A\u00F1o de Fabricaci\u00F3n', '',
        ];
        var columnas = [
            { name : "idTanqueEquipamiento", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "tanqueEquipamiento.equipamiento", width : 150, sortable : false, hidden: false, align : "center", formatter: mainAccesorioTanqueGlpPlantaEnv.accesorioColumnFormatter},
            { name : "accesorio", width : 140, sortable : false, hidden: false, align : "center" },
            { name : "marca", width : 120, sortable : false, hidden: false, align : "center" },
            { name : "modelo", width : 120, sortable : false, hidden: false, align : "center" },
            //{ name : "numeroSerie", width : 80, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 100, sortable : false, hidden: false, align : "center", formatter: mainAccesorioTanqueGlpPlantaEnv.mesAnioColumnFormatter},
            { name : "descargar", width : 20, sortable : false, hidden: false, align : "center", formatter: mainAccesorioTanqueGlpPlantaEnv.descargarAdjuntoFormatter},
        ];
        
        $("#gridContenedorAccesoriosTanqueGlpPlantaEnv").html("");
        
        var grid = $("<table>", {
            "id": "gridAccesoriosTanqueGlpPlantaEnv"
        });
        var pager = $("<div>", {
            "id": "paginacionAccesoriosTanqueGlpPlantaEnv"
        });
        $("#gridContenedorAccesoriosTanqueGlpPlantaEnv").append(grid).append(pager);

        grid.jqGrid({
            url: "/siguoweb/pages/tanqueGlpPlantaEnv/buscarAccesoriosTanquesGlpPlantaEnv",
            datatype: "json",
            postData: {
            	idTanqueGlpPlantaEnv: $('#accesorioIdTanqueGlpPlantaEnv').val()
            },
            hidegrid: false,
            rowNum: 10,
            mtype:'GET',
            pager: "#paginacionAccesoriosTanqueGlpPlantaEnv",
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
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkEditarAccesorioTanqueGlpPlantaEnv').attr('onClick', 'mainAccesorioTanqueGlpPlantaEnv.ejecutarAccionAccesorio("modificar","'+rowid +'")');
                $('#linkEliminarAccesorioTanqueGlpPlantaEnv').attr('onClick', 'mainAccesorioTanqueGlpPlantaEnv.ejecutarAccionAccesorio("eliminar","' + rowid +'")');
 
                $('#contextMenuAccesorioTanqueGlpPlantaEnv li a[value="MO-ALMACENAMIENTO"]').html($('#divLinkTagEditarAccesorioTanqueGlpPlantaEnv').html());
                $('#contextMenuAccesorioTanqueGlpPlantaEnv li a[value="EL-ALMACENAMIENTO"]').html($('#divLinkTagEliminarAccesorioTanqueGlpPlantaEnv').html());
            },
            loadComplete: function(data){
                $('#contextMenuAccesorioTanqueGlpPlantaEnv').parent().css('opacity',1);
                $('#contextMenuAccesorioTanqueGlpPlantaEnv').parent().remove();
                if($('#tipo').val()!='CO'){
                    $('#divContextMenuAccesorioTanqueGlpPlantaEnv').html("<ul id='contextMenuAccesorioTanqueGlpPlantaEnv'>"
                        +"<li> <a id='linkEditarAccesorioTanqueGlpPlantaEnv' value='MO-ALMACENAMIENTO'></a></li>"
                        +"<li> <a id='linkEliminarAccesorioTanqueGlpPlantaEnv' value='EL-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }else{
                    $('#divContextMenuAccesorioTanqueGlpPlantaEnv').html("<ul id='contextMenuAccesorioTanqueGlpPlantaEnv'>"
                        +"<li> <a id='linkConsultarAccesorioTanqueGlpPlantaEnv' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }
                $('#contextMenuAccesorioTanqueGlpPlantaEnv').puicontextmenu({
                    target: $('#gridAccesoriosTanqueGlpPlantaEnv')
                });
            }
        });
        
        grid.jqGrid('setGridWidth', '1145');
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
    	if( rowObject.documentoAdjunto == null || rowObject.documentoAdjunto.idDocumentoAdjunto == null || rowObject.documentoAdjunto.idDocumentoAdjunto == '' ){
    		return '';
    	}
    	
		var href = baseURL + 'pages/tanqueGlpPlantaEnv/descargarDocumentoAdjunto?idDocumentoAdjunto=' + rowObject.documentoAdjunto.idDocumentoAdjunto + '&nombreDocumento=' + rowObject.documentoAdjunto.nombreDocumento;
		var output =
			"<a href='" + href + "' class='options' title='Descargar'>" +
			"	<span class='ui-icon ui-icon-circle-arrow-s icons'></span>" +
			"</a>";
    	return output;
    }  
};

var mantAccesorioTanqueGlpPlantaEnv = {
		
	init: function(){
		$form = $('#formMantAccesorioTanqueGlpPlantaEnv');
	    
	    $form.find('#accesorioCombinacionValvula').change(function() {
	    	mantAccesorioTanqueGlpPlantaEnv.onchange_combinacion_valvula();
	    });
		$form.find('#btnGuardarAccesorioTanqueGlpPlantaEnv').click(function() {
			mantAccesorioTanqueGlpPlantaEnv.validarGuardarAccesorios();
	    });
		$form.find('#btnEliminarAccesorioTanqueGlpPlantaEnv').click(function() {
			mantAccesorioTanqueGlpPlantaEnv.ejecutarAccionEliminarAccesorio();
	    });
		$form.find('#btnCrearAccesorioTanqueGlpPlantaEnv').click(function() {
			mantAccesorioTanqueGlpPlantaEnv.ejecutarAccionMantAccesorio();
	    });
		$form.find('#btnCerrarDialogAccesorioTanqueGlpPlantaEnv').click(function() {
			$('#dialogMantAccesorioTanqueGlpPlantaEnv').dialog('destroy');
	    });
	},
	    
	init_mantSubaccesorios: function(){
		$form = $('#formMantSubaccesorioTanqueGlpPlantaEnv');
		$form.find('.accesorioNumeroSerie').alphanum(constant.valida.alphanum.numeroSerieTanque);
		$form.find('.accesorioAnioFabricacion').alphanum(constant.valida.alphanum.numeros);
	},
	
	onchange_combinacion_valvula: function(){
		var idTipoEquipamiento = $('#formMantAccesorioTanqueGlpPlantaEnv').find('#idTipoEquipamiento').val();
		var idCombinacion = $('#formMantAccesorioTanqueGlpPlantaEnv').find('#accesorioCombinacionValvula').val();
		if( idCombinacion == ''  ){
			$("#formMantSubaccesoriosTanqueGlpPlantaEnv").html('');
			return;
		}
		
		mantAccesorioTanqueGlpPlantaEnv.load_subaccesorios(idTipoEquipamiento, idCombinacion);
	},

    abrirDialogAccesorioTanqueGlpPlantaEnv: function(accion, idTanqueEquipamiento){
    	$form = $('#formAccesorioTanqueGlpPlantaEnv');

        $.ajax({
            url:baseURL + "pages/tanqueGlpPlantaEnv/abrirMantenimientoEquipamientoTanqueGlpPlantaEnv",
            type:'GET',
            async:false,
            data: {
            	accion: accion,
            	idTanqueEquipamiento: idTanqueEquipamiento,
                idTipoEquipamiento: $form.find("#accesorioIdEquipamiento").val()
            },
            beforeSend: loading.open,
            success:function(data){
                loading.close();
                $("#dialogMantAccesorioTanqueGlpPlantaEnv").html(data);
                $('#dialogMantAccesorioTanqueGlpPlantaEnv').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "1200px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: 'Accesorios',
                    close: function(event, ui) { 
                    }
                });

            	mantAccesorioTanqueGlpPlantaEnv.init();
            },
            error:errorAjax
        });
    },
	
	validarGuardarAccesorios: function(){
		$form = $('#formMantSubaccesorioTanqueGlpPlantaEnv');
		var accion = $('#formMantAccesorioTanqueGlpPlantaEnv').find('#accion').val();
		var accesoriosValidos = true;
		var descripcionSeleccionada = $("#idTipoEquipamiento option:selected").text();
		$form.find('tr.rowAccesorio').each(function () {
			var marca = $(this).find(".accesorioMarca").val();
			var modelo = $(this).find(".accesorioModelo").val();
			
			if( $(this).find(".accesorioMarca").val().trim() == '' ){
		    	alert('La marca del Accesorio no es v\u00E1lida.');
		    	$(this).find(".accesorioMarca").focus();
		    	accesoriosValidos = false;
		    	return false;
		    }
			if( $(this).find(".accesorioModelo").val().trim() == '' ){
		    	alert('El modelo del Accesorio no es v\u00E1lido.');
		    	$(this).find(".accesorioModelo").focus();
		    	accesoriosValidos = false;
		    	return false;
		    }	
			
			if(descripcionSeleccionada == 'VÁLVULA DE SEGURIDAD'){
				if( $(this).find(".accesorioIdMesFabricacion").val().trim() == '' ){
			    	alert('No ha seleccionado un mes v\u00E1lido.'); 
			    	$(this).find(".accesorioIdMesFabricacion").focus();
			    	accesoriosValidos = false;
			    	return false;
			    }
				if( $(this).find(".accesorioAnioFabricacion").val().trim() == '' ){
			    	alert('Debe ingresar un año v\u00E1lido.');
			    	$(this).find(".accesorioModelo").focus();
			    	accesoriosValidos = false;
			    	return false;
			    }	
				
			}
			
				if( $(this).find(".accesorioAnioFabricacion").val() != undefined ) {
				
					if( $(this).find(".accesorioAnioFabricacion").val() != ''){
				if( $(this).find(".accesorioAnioFabricacion").val().trim().length != 4 ) {
					alert('El año ingresado no es v\u00E1lido.');
			    	$(this).find(".accesorioAnioFabricacion").focus();
			    	accesoriosValidos = false;
			    	return false;
				}
				
				var anioActual = new Date().getFullYear();
	            var anioIngresado = parseInt($(this).find(".accesorioAnioFabricacion").val().trim());
	            if (anioIngresado < 1000 || anioIngresado > anioActual) {
	            
	            	alert('Por favor, ingrese un año válido.');
	            	$(this).find(".accesorioAnioFabricacion").focus();
	            	accesoriosValidos = false;
			    	return false;
	            }
		}

		}
		        var contenedorDocumento = $(this).find('.accesorioFormUploadDocumentoAdjuntoContainer');
		        console.log(contenedorDocumento);
		        if (contenedorDocumento.length > 0) { 
		            var tieneDocumentoAdjunto = contenedorDocumento.find('span').length > 0;
		            if (!tieneDocumentoAdjunto) {
					alert('No se ha seleccionado ningún archivo.');
	            	$(this).find(".accesorioUploadDocumentoAdjunto").focus();
	            	accesoriosValidos = false;
			    	return false;
				}
		        }
				    
		});
		
		if( !accesoriosValidos ){
			return;
	    }

	    if( accion == 'modificar' ){
	    	confirmer.open(constant.preguntaConfirmacion.edit, "mantAccesorioTanqueGlpPlantaEnv.guardarAccesorios('" + constant.accion.modificar + "')");
	    }else{
	    	confirmer.open(constant.preguntaConfirmacion.save, "mantAccesorioTanqueGlpPlantaEnv.guardarAccesorios('" + constant.accion.insertar + "')");
	    }
	},
	
	getData: function(){
		$form = $('#formMantSubaccesorioTanqueGlpPlantaEnv');	
		var accesorios = [];
		$form.find('tr.rowAccesorio').each(function () {
			var numeroSerie = $(this).find(".accesorioNumeroSerie").val();
			numeroSerie = numeroSerie == undefined ? '': numeroSerie;
			
			var mesFabricacion = $(this).find(".accesorioIdMesFabricacion").val();
			mesFabricacion = mesFabricacion == undefined ? '': mesFabricacion;
			
			var anioFabricacion = $(this).find(".accesorioAnioFabricacion").val();
			anioFabricacion = anioFabricacion == undefined ? '': anioFabricacion;
				
			accesorio = {
				idTanqueAccesorio: $(this).find(".accesorioIdTanqueAccesorio").val(),
				idAccesorio: $(this).find(".accesorioId").val(),
				marca: $(this).find(".accesorioMarca").val(),
				modelo: $(this).find(".accesorioModelo").val(),
				numeroSerie: numeroSerie,
				idMesFabricacion: mesFabricacion,
				anioFabricacion: anioFabricacion,
				documentoAdjunto:{
					idDocumentoAdjunto: $(this).find(".accesorioIdDocumentoAdjunto").val(),
					nombreDocumento: $(this).find(".accesorioNombreDocumento").val(),
					nombreTemporalDocumento: $(this).find(".accesorioNombreTemporalDocumento").val(),	
				}
			};
			accesorios.push(accesorio);
		});
		
		var combinacionValvula = $('#formMantAccesorioTanqueGlpPlantaEnv').find("#accesorioCombinacionValvula").val();
		combinacionValvula = combinacionValvula == undefined ? '': combinacionValvula;
		
		var data = {
			idTanqueEquipamiento: $('#formMantAccesorioTanqueGlpPlantaEnv').find("#accesorioIdTanqueEquipamiento").val(),
				idTanqueGlpPlantaEnvasadora: $('#formAccesorioTanqueGlpPlantaEnv').find("#accesorioIdTanqueGlpPlantaEnv").val(),
			idEquipamiento: $('#formMantAccesorioTanqueGlpPlantaEnv').find("#idTipoEquipamiento").val(),
			combinacionValvula: combinacionValvula,
			accesorios: accesorios
			};
		
		return data;
	},
	
	guardarAccesorios: function(accion){
		$form = $('#formMantAccesorioTanqueGlpPlantaEnv');
	    $.ajax({
	        url:baseURL + "pages/tanqueGlpPlantaEnv/guardarAccesoriosTanqueGlpPlantaEnv",
	        type:'post',
	        async:true,
	        dataType:'json',
	        data: {accion: accion, json: JSON.stringify(mantAccesorioTanqueGlpPlantaEnv.getData())},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                mainAccesorioTanqueGlpPlantaEnv.gridAccesoriosTanqueGlpPlantaEnv();
	                $('#dialogMantAccesorioTanqueGlpPlantaEnv').dialog('destroy');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},

	eliminarAccesorio: function(){
		$form = $('#formMantAccesorioTanqueGlpPlantaEnv');
		
	    $.ajax({
	        url:baseURL + "pages/tanqueGlpPlantaEnv/eliminarAccesorioTanqueGlpPlantaEnv",
	        type:'post',
	        async:true,
	        dataType:'json',
	        data: {idTanqueEquipamiento: $form.find('#accesorioIdTanqueEquipamiento').val()},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	            	mensajeGrowl("success", data.mensaje, "");
	            	mainAccesorioTanqueGlpPlantaEnv.gridAccesoriosTanqueGlpPlantaEnv();
	            	$('#dialogMantAccesorioTanqueGlpPlantaEnv').dialog('destroy');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	
	ejecutarAccionEliminarAccesorio: function(){
		$form = $('#formMantAccesorioTanqueGlpPlantaEnv');
		var tipoEquipamiento = $form.find("#tipoEquipamiento").val();
		confirmer.open('\u00bfDesea eliminar los accesorios?', "mantAccesorioTanqueGlpPlantaEnv.eliminarAccesorio()");
	},
	
	ejecutarAccionMantAccesorio: function(){
		$form = $('#formMantAccesorioTanqueGlpPlantaEnv');
		var tipoEquipamiento = $form.find("#tipoEquipamiento").val();
		confirmer.open('\u00bfDesea crear un nuevo Servicio de ' + tipoEquipamiento + '?', "mantAccesorioTanqueGlpPlantaEnv.crearAccesorio()");
	},

	load_subaccesorios: function(idTipoEquipamiento, combinacionValvula){
		$form = $('#formMantAccesorioTanqueGlpPlantaEnv');
	
        $.ajax({
            url:baseURL + "pages/tanqueGlpPlantaEnv/abrirMantenimientoAccesorioTanqueGlpPlantaEnv",
            type:'GET',
            async:false,
            data: {
            	accion: $form.find("#accion").val(),
            	idTanqueEquipamiento: $form.find("#accesorioIdTanqueEquipamiento").val(),
            	idTipoEquipamiento: idTipoEquipamiento,
            	combinacionValvula: combinacionValvula,
            },
            beforeSend:loading.open,
            success:function(data){
            	loading.close();
                $("#formMantSubaccesoriosTanqueGlpPlantaEnv").html(data);
                mantAccesorioTanqueGlpPlantaEnv.init_mantSubaccesorios();
            },
            error:errorAjax
        });
	},
	
	onchange_upload_documento_adjunto: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpPlantaEnv');
		
		var filename = $form.find(".accesorioUploadDocumentoAdjunto[data-index='" + index + "']").val();
		if( !siguo_util.validateFileTypeImage(filename) && !siguo_util.validateFileTypePdf(filename) && !siguo_util.validateFileTypeZip(filename) ){
			mensajeGrowl("error", 'Sol\u00F3 puede adjuntar archivos en formato JPG, PNG, PDF, ZIP o RAR.', "");
			$form.find(".accesorioUploadDocumentoAdjunto[data-index='" + index + "']").val('');
			return;
		}
		
			mantAccesorioTanqueGlpPlantaEnv.subir_documento(index);
	},

	subir_documento: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpPlantaEnv');
		
	    var formData = $(".accesorioFormUploadDocumentoAdjunto[data-index='" + index + "']")[0];
	    var data = new FormData(formData);

	    $.ajax({
          url:baseURL + "pages/tanqueGlpPlantaEnv/subirDocumentoAdjunto",
	      enctype: 'multipart/form-data',
          type:'post',
		  processData: false,
	      contentType: false, 
          cache: false,
          data: data,
	      beforeSend: muestraLoading,
	      success:function(data){
	          ocultaLoading();
	          if( data.resultado == "SUCCESS" ){
	        	  $form.find(".accesorioIdDocumentoAdjunto[data-index='" + index + "']").val(data.archivo.idDocumentoAdjunto);
	        	  $form.find(".accesorioNombreDocumento[data-index='" + index + "']").val(data.archivo.nombreDocumento);
	        	  $form.find(".accesorioNombreTemporalDocumento[data-index='" + index + "']").val(data.archivo.nombreTemporalDocumento);
	        	  
	        	  mantAccesorioTanqueGlpPlantaEnv.agregar_descargar_documento('insertar',index, data.archivo.idDocumentoAdjunto, data.archivo.nombreDocumento, data.archivo.nombreTemporalDocumento);
	          }else{
	        	  mensajeGrowl("error", 'Ocurri\u00F3 un error inesperado al subir el archivo', "");
	          }
	      },
//          beforeSend: function(){
//        	  var html = "<div class='osi-progressbar' data-index='" + index + "'><div class='osi-progressbar-progress'></div></div>";
//        	  $form.find(".accesorioFormUploadDocumentoAdjuntoContainer[data-index='" + index + "']").html(html);
//          },
          xhr: function () {
              var xhr = new window.XMLHttpRequest();
              xhr.upload.addEventListener("progress", function(evt) {
            	  if (evt.lengthComputable) {
            		  var percentage = evt.loaded / evt.total;
            		  percentage = parseInt(percentage * 100);
            		  $form.find(".osi-progressbar[data-index='" + index + "'] .osi-progressbar-progress").animate({width: percentage + '%'});
              	  }
              }, false);
              
              return xhr;
          },
	      error:errorAjax
	    });
	},
	
	eliminar_documento: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpPlantaEnv');
		$form.find(".accesorioIdDocumentoAdjunto[data-index='" + index + "']").val('');
		$form.find(".accesorioNombreDocumento[data-index='" + index + "']").val('');
		$form.find(".accesorioNombreTemporalDocumento[data-index='" + index + "']").val('');
		
		mantAccesorioTanqueGlpPlantaEnv.agregar_subir_documento(index);
		return false;
	},
	
	agregar_subir_documento: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpPlantaEnv');
	    var html = 
	    	"<div class='osi-file-select'>" +
    		"   <input type='file' name='accesorioUploadDocumentoAdjunto' title='Las im&aacute;genes de los accesorios deben mostrar, de modo legible, la informaci&oacute;n grabada en el accesorio (marca, modelo y/o fecha de fabricaci&oacute;n); seg&uacute;n corresponda.' class='accesorioUploadDocumentoAdjunto form-control optionTooltip' data-index='" + index + "' onchange='return mantAccesorioTanqueGlpPlantaEnv.onchange_upload_documento_adjunto(" + index + ");'/>" +
		    "</div>";
	    
	    $form.find(".accesorioFormUploadDocumentoAdjuntoContainer[data-index='" + index + "']").html(html);
	},
	
	agregar_descargar_documento: function(accion, index, idDocumentoAdjunto, nombreDocumento, nombreTemporalDocumento){
		$form = $('#formMantSubaccesorioTanqueGlpPlantaEnv');
		idDocumentoAdjunto = idDocumentoAdjunto == null ? '': idDocumentoAdjunto;
		nombreDocumento = nombreDocumento == null ? '': nombreDocumento;
		nombreTemporalDocumento = nombreTemporalDocumento == null ? '': nombreTemporalDocumento;
		var href = baseURL + 'pages/tanqueGlpPlantaEnv/descargarDocumentoAdjunto?idDocumentoAdjunto=' + idDocumentoAdjunto + '&nombreDocumento=' + nombreDocumento + '&nombreTemporalDocumento=' + nombreTemporalDocumento;
		var html =
			"<a href='" + href + "' data-index='" + index + "' class='options optionTooltip' title='Descargar'>" +
			"	<span class='ui-icon ui-icon-circle-arrow-s icons'></span>" +
			"</a>";
		if( accion == constant.accion.insertar || accion == constant.accion.modificar ){
			html +=
				"<a href='#' data-index='" + index + "' class='options optionTooltip eliminarDocumentoAccesorio' title='Eliminar' onclick='return mantAccesorioTanqueGlpPlantaEnv.eliminar_documento(" + index + ");'> " + 
			"	<span class='ui-icon ui-icon-trash icons'></span>" +
			"</a>";
		}
		$form.find(".accesorioFormUploadDocumentoAdjuntoContainer[data-index='" + index + "']").html(html);
	},
	
}

$(function() {
	mainAccesorioTanqueGlpPlantaEnv.init();
});
