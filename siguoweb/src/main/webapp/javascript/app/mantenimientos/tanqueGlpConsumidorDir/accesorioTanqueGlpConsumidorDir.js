var mainAccesorioTanqueGlpConsumidorDir = {
		
	init: function(){
	    boton.closeDialog();
	    
	    $form = $('#formAccesorioTanqueGlpConsumidorDir');

	    $form.find('#accesorioIdEquipamiento').change(function() {
	    	mainAccesorioTanqueGlpConsumidorDir.onchange_equipamiento();
	    });

	    $form.find('#btnCerrarAccesorioTanqueGlpConsumidorDir').click(function() {
	        $('#dialogAccesorioTanqueGlpConsumidorDir').dialog('destroy');
	        $("link[href*='bootstrap.min.css']").remove();
	    });
	    
	    $form.find('#btnNuevoAccesorioTanqueGlpConsumidorDir').click(function(){
	    	mainAccesorioTanqueGlpConsumidorDir.ejecutarAccionAccesorio(constant.accion.insertar);
	    }); 
	    
	    confirmer.start();
	    
	    mainAccesorioTanqueGlpConsumidorDir.gridAccesoriosTanqueGlpConsumidorDir();
	},
	
	onchange_equipamiento: function(){
		$form = $('#formAccesorioTanqueGlpConsumidorDir');
		
		if( $form.find("#accesorioIdEquipamiento").val() == '' ){
			$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").hide();
			return;
		}
		
		$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").show();
	},

	ejecutarAccionAccesorio: function(accion, rowid){
		if( accion == constant.accion.insertar ){
			mainAccesorioTanqueGlpConsumidorDir.permiteAgregarAccesorio();
		}else if( accion == constant.accion.modificar ){
			var row = $('#gridAccesoriosTanqueGlpConsumidorDir').jqGrid('getRowData', rowid);
			var idTanqueEquipamiento = row.idTanqueEquipamiento;
			mantAccesorioTanqueGlpConsumidorDir.abrirDialogAccesorioTanqueGlpConsumidorDir(constant.accion.modificar, idTanqueEquipamiento);
		}else if( accion == constant.accion.eliminar ){
			var row = $('#gridAccesoriosTanqueGlpConsumidorDir').jqGrid('getRowData', rowid);
			var idTanqueEquipamiento = row.idTanqueEquipamiento;
			mantAccesorioTanqueGlpConsumidorDir.abrirDialogAccesorioTanqueGlpConsumidorDir(constant.accion.eliminar, idTanqueEquipamiento);
			
			$('#formMantAccesorioTanqueGlpConsumidorDir input[type=text], #formMantAccesorioTanqueGlpConsumidorDir select').attr('disabled', true);
		}
	},
	
	permiteAgregarAccesorio: function(){
		$form = $('#formAccesorioTanqueGlpConsumidorDir');
		
        $.ajax({
            url:baseURL + "pages/tanqueGlpConsumidorDir/permiteAgregarAccesorio",
            type:'GET',
            async:false,
            data: {
                idTanqueGlpConsumidorDir: $form.find("#accesorioIdTanqueGlpConsumidorDir").val(),
                idTipoEquipamiento: $form.find("#accesorioIdEquipamiento").val()
            },
            beforeSend: loading.open,
            success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	            	if( data.permitido == true ){
	            		mantAccesorioTanqueGlpConsumidorDir.abrirDialogAccesorioTanqueGlpConsumidorDir(constant.accion.insertar, '');
	            	}else{
	            		tipoEquipamiento = $form.find("#accesorioIdEquipamiento option:selected" ).text();
	            		mensajeGrowl("error", "No es posible registrar m\u00e1s accesorios de tipo " + tipoEquipamiento, "");
	            	}
	            }else{
	            	mensajeGrowl("error", data.mensaje, "");
	            }
            },
            error:errorAjax
        });
	},

    gridAccesoriosTanqueGlpConsumidorDir: function() {
        var nombres = [
            'idTanqueEquipamiento', 'Servicio', 'Accesorio', 'Marca', 'Modelo', /*'Nº Serie',*/ 'Mes - A\u00F1o de Fabricaci\u00F3n', ' ',
        ];
        var columnas = [
            { name : "idTanqueEquipamiento", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "tanqueEquipamiento.equipamiento", width : 150, sortable : false, hidden: false, align : "center", formatter: mainAccesorioTanqueGlpConsumidorDir.accesorioColumnFormatter},
            { name : "accesorio", width : 150, sortable : false, hidden: false, align : "center"},
            { name : "marca", width : 120, sortable : false, hidden: false, align : "center" },
            { name : "modelo", width : 120, sortable : false, hidden: false, align : "center" },
           // { name : "numeroSerie", width : 80, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 100, sortable : false, hidden: false, align : "center", formatter: mainAccesorioTanqueGlpConsumidorDir.mesAnioColumnFormatter},
            { name : "descargar", width : 20, sortable : false, hidden: false, align : "center", formatter: mainAccesorioTanqueGlpConsumidorDir.descargarAdjuntoFormatter},
        ];
        
        $("#gridContenedorAccesoriosTanqueGlpConsumidorDir").html("");
        
        var grid = $("<table>", {
            "id": "gridAccesoriosTanqueGlpConsumidorDir"
        });
        var pager = $("<div>", {
            "id": "paginacionAccesoriosTanqueGlpConsumidorDir"
        });
        $("#gridContenedorAccesoriosTanqueGlpConsumidorDir").append(grid).append(pager);

        grid.jqGrid({
            url: "/siguoweb/pages/tanqueGlpConsumidorDir/buscarAccesoriosTanquesGlpConsumidorDir",
            datatype: "json",
            postData: {
            	idTanqueGlpConsumidorDir: $('#accesorioIdTanqueGlpConsumidorDir').val()
            },
            hidegrid: false,
            rowNum: 10,
            mtype:'GET',
            pager: "#paginacionAccesoriosTanqueGlpConsumidorDir",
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
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkEditarAccesorioTanqueGlpConsumidorDir').attr('onClick', 'mainAccesorioTanqueGlpConsumidorDir.ejecutarAccionAccesorio("modificar","'+rowid +'")');
                $('#linkEliminarAccesorioTanqueGlpConsumidorDir').attr('onClick', 'mainAccesorioTanqueGlpConsumidorDir.ejecutarAccionAccesorio("eliminar","' + rowid +'")');
 
                $('#contextMenuAccesorioTanqueGlpConsumidorDir li a[value="MO-ALMACENAMIENTO"]').html($('#divLinkTagEditarAccesorioTanqueGlpConsumidorDir').html());
                $('#contextMenuAccesorioTanqueGlpConsumidorDir li a[value="EL-ALMACENAMIENTO"]').html($('#divLinkTagEliminarAccesorioTanqueGlpConsumidorDir').html());
            },
            loadComplete: function(data){
                $('#contextMenuAccesorioTanqueGlpConsumidorDir').parent().css('opacity',1);
                $('#contextMenuAccesorioTanqueGlpConsumidorDir').parent().remove();
                if($('#tipo').val()!='CO'){
                    $('#divContextMenuAccesorioTanqueGlpConsumidorDir').html("<ul id='contextMenuAccesorioTanqueGlpConsumidorDir'>"
                        +"<li> <a id='linkEditarAccesorioTanqueGlpConsumidorDir' value='MO-ALMACENAMIENTO'></a></li>"
                        +"<li> <a id='linkEliminarAccesorioTanqueGlpConsumidorDir' value='EL-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }else{
                    $('#divContextMenuAccesorioTanqueGlpConsumidorDir').html("<ul id='contextMenuAccesorioTanqueGlpConsumidorDir'>"
                        +"<li> <a id='linkConsultarAccesorioTanqueGlpConsumidorDir' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }
                $('#contextMenuAccesorioTanqueGlpConsumidorDir').puicontextmenu({
                    target: $('#gridAccesoriosTanqueGlpConsumidorDir')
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
    	
		var href = baseURL + 'pages/tanqueGlpConsumidorDir/descargarDocumentoAdjunto?idDocumentoAdjunto=' + rowObject.documentoAdjunto.idDocumentoAdjunto + '&nombreDocumento=' + rowObject.documentoAdjunto.nombreDocumento;
		var output =
			"<a href='" + href + "' class='options' title='Descargar'>" +
			"	<span class='ui-icon ui-icon-circle-arrow-s icons'></span>" +
			"</a>";
    	return output;
    }  
};

var mantAccesorioTanqueGlpConsumidorDir = {
		
	init: function(){
		$form = $('#formMantAccesorioTanqueGlpConsumidorDir');
	    
	    $form.find('#accesorioCombinacionValvula').change(function() {
	    	mantAccesorioTanqueGlpConsumidorDir.onchange_combinacion_valvula();
	    });
		$form.find('#btnGuardarAccesorioTanqueGlpConsumidorDir').click(function() {
			mantAccesorioTanqueGlpConsumidorDir.validarGuardarAccesorios();
	    });
		$form.find('#btnEliminarAccesorioTanqueGlpConsumidorDir').click(function() {
			mantAccesorioTanqueGlpConsumidorDir.ejecutarAccionEliminarAccesorio();
	    });
		$form.find('#btnCrearAccesorioTanqueGlpConsumidorDir').click(function() {
			mantAccesorioTanqueGlpConsumidorDir.ejecutarAccionMantAccesorio();
	    });
		$form.find('#btnCerrarDialogAccesorioTanqueGlpConsumidorDir').click(function() {
			$('#dialogMantAccesorioTanqueGlpConsumidorDir').dialog('destroy');
	    });
	},
	
	init_mantSubaccesorios: function(){
		$form = $('#formMantSubaccesorioTanqueGlpConsumidorDir');
		$form.find('.accesorioNumeroSerie').alphanum(constant.valida.alphanum.numeroSerieTanque);
		$form.find('.accesorioAnioFabricacion').alphanum(constant.valida.alphanum.numeros);
	},
	
	onchange_combinacion_valvula: function(){
		var idTipoEquipamiento = $('#formMantAccesorioTanqueGlpConsumidorDir').find('#idTipoEquipamiento').val();
		var idCombinacion = $('#formMantAccesorioTanqueGlpConsumidorDir').find('#accesorioCombinacionValvula').val();
		if( idCombinacion == ''  ){
			$("#formMantSubaccesoriosTanqueGlpConsumidorDir").html('');
			return;
		}
		
		mantAccesorioTanqueGlpConsumidorDir.load_subaccesorios(idTipoEquipamiento, idCombinacion);
	},

    abrirDialogAccesorioTanqueGlpConsumidorDir: function(accion, idTanqueEquipamiento){
    	$form = $('#formAccesorioTanqueGlpConsumidorDir');

        $.ajax({
            url:baseURL + "pages/tanqueGlpConsumidorDir/abrirMantenimientoEquipamientoTanqueGlpConsumidorDir",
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
                $("#dialogMantAccesorioTanqueGlpConsumidorDir").html(data);
                $('#dialogMantAccesorioTanqueGlpConsumidorDir').dialog({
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

            	mantAccesorioTanqueGlpConsumidorDir.init();
            },
            error:errorAjax
        });
    },
	
	validarGuardarAccesorios: function(){
		$form = $('#formMantSubaccesorioTanqueGlpConsumidorDir');
		var accion = $('#formMantAccesorioTanqueGlpConsumidorDir').find('#accion').val();
		var accesoriosValidos = true;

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
			if( $(this).find(".accesorioAnioFabricacion").val() != undefined ) {
				
				
				if( $(this).find(".accesorioAnioFabricacion").val().trim() == ''){
			    	alert('El año ingresado no es v\u00E1lido.');
			    	$(this).find(".accesorioModelo").focus();
			    	accesoriosValidos = false;
			    	return false;
		    }	
				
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
		});
		
		if( !accesoriosValidos ){
			return;
		}

	    if( accion == 'modificar' ){
	    	confirmer.open(constant.preguntaConfirmacion.edit, "mantAccesorioTanqueGlpConsumidorDir.guardarAccesorios('" + constant.accion.modificar + "')");
	    }else{
	    	confirmer.open(constant.preguntaConfirmacion.save, "mantAccesorioTanqueGlpConsumidorDir.guardarAccesorios('" + constant.accion.insertar + "')");
	    }
	},
	
	getData: function(){
		$form = $('#formMantSubaccesorioTanqueGlpConsumidorDir');	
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

		var combinacionValvula = $('#formMantAccesorioTanqueGlpConsumidorDir').find("#accesorioCombinacionValvula").val();
		combinacionValvula = combinacionValvula == undefined ? '': combinacionValvula;
		
		
		var data = {
			idTanqueEquipamiento: $('#formMantAccesorioTanqueGlpConsumidorDir').find("#accesorioIdTanqueEquipamiento").val(),
			idTanqueGlpConsumidorDirecto: $('#formAccesorioTanqueGlpConsumidorDir').find("#accesorioIdTanqueGlpConsumidorDir").val(),
			idEquipamiento: $('#formMantAccesorioTanqueGlpConsumidorDir').find("#idTipoEquipamiento").val(),
			combinacionValvula: combinacionValvula,
			accesorios: accesorios
		};
		
		return data;
	},
	
	guardarAccesorios: function(accion){
		$form = $('#formMantAccesorioTanqueGlpConsumidorDir');
	    $.ajax({
	        url:baseURL + "pages/tanqueGlpConsumidorDir/guardarAccesoriosTanqueGlpConsumidorDir",
	        type:'post',
	        async:true,
	        dataType:'json',
	        data: {accion: accion, json: JSON.stringify(mantAccesorioTanqueGlpConsumidorDir.getData())},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                mainAccesorioTanqueGlpConsumidorDir.gridAccesoriosTanqueGlpConsumidorDir();
	                $('#dialogMantAccesorioTanqueGlpConsumidorDir').dialog('destroy');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},

	eliminarAccesorio: function(){
		$form = $('#formMantAccesorioTanqueGlpConsumidorDir');
		
	    $.ajax({
	        url:baseURL + "pages/tanqueGlpConsumidorDir/eliminarAccesorioTanqueGlpConsumidorDir",
	        type:'post',
	        async:true,
	        dataType:'json',
	        data: {idTanqueEquipamiento: $form.find('#accesorioIdTanqueEquipamiento').val()},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	            	mensajeGrowl("success", data.mensaje, "");
	            	mainAccesorioTanqueGlpConsumidorDir.gridAccesoriosTanqueGlpConsumidorDir();
	            	$('#dialogMantAccesorioTanqueGlpConsumidorDir').dialog('destroy');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	
	ejecutarAccionEliminarAccesorio: function(){
		$form = $('#formMantAccesorioTanqueGlpConsumidorDir');
		var tipoEquipamiento = $form.find("#tipoEquipamiento").val();
		confirmer.open('\u00bfDesea eliminar los accesorios?', "mantAccesorioTanqueGlpConsumidorDir.eliminarAccesorio()");
	},
	
	ejecutarAccionMantAccesorio: function(){
		$form = $('#formMantAccesorioTanqueGlpConsumidorDir');
		var tipoEquipamiento = $form.find("#tipoEquipamiento").val();
		confirmer.open('\u00bfDesea crear un nuevo Servicio de ' + tipoEquipamiento + '?', "mantAccesorioTanqueGlpConsumidorDir.crearAccesorio()");
	},

	load_subaccesorios: function(idTipoEquipamiento, combinacionValvula){
		$form = $('#formMantAccesorioTanqueGlpConsumidorDir');
	
        $.ajax({
            url:baseURL + "pages/tanqueGlpConsumidorDir/abrirMantenimientoAccesorioTanqueGlpConsumidorDir",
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
                $("#formMantSubaccesoriosTanqueGlpConsumidorDir").html(data);
                mantAccesorioTanqueGlpConsumidorDir.init_mantSubaccesorios();
            },
            error:errorAjax
        });
	},
	
	onchange_upload_documento_adjunto: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpConsumidorDir');
		
		var filename = $form.find(".accesorioUploadDocumentoAdjunto[data-index='" + index + "']").val();
		if( !siguo_util.validateFileTypeImage(filename) && !siguo_util.validateFileTypePdf(filename) && !siguo_util.validateFileTypeZip(filename) ){
			mensajeGrowl("error", 'Sol\u00F3 puede adjuntar archivos en formato JPG, PNG, PDF, ZIP o RAR.', "");
			$form.find(".accesorioUploadDocumentoAdjunto[data-index='" + index + "']").val('');
			return;
		}
		
		mantAccesorioTanqueGlpConsumidorDir.subir_documento(index);
	},

	subir_documento: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpConsumidorDir');
		
	    var formData = $(".accesorioFormUploadDocumentoAdjunto[data-index='" + index + "']")[0];
	    var data = new FormData(formData);

	    $.ajax({
          url:baseURL + "pages/tanqueGlpConsumidorDir/subirDocumentoAdjunto",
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
	        	  
	        	  mantAccesorioTanqueGlpConsumidorDir.agregar_descargar_documento(index, data.archivo.idDocumentoAdjunto, data.archivo.nombreDocumento, data.archivo.nombreTemporalDocumento);
	          }else{
	        	  mensajeGrowl("error", 'Ocurri\u00F3 un error inesperado al subir el archivo', "");
	          }
	      },
          beforeSend: function(){
        	  var html = "<div class='osi-progressbar' data-index='" + index + "'><div class='osi-progressbar-progress'></div></div>";
        	  $form.find(".accesorioFormUploadDocumentoAdjuntoContainer[data-index='" + index + "']").html(html);
          },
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
		$form = $('#formMantSubaccesorioTanqueGlpConsumidorDir');
		$form.find(".accesorioIdDocumentoAdjunto[data-index='" + index + "']").val('');
		$form.find(".accesorioNombreDocumento[data-index='" + index + "']").val('');
		$form.find(".accesorioNombreTemporalDocumento[data-index='" + index + "']").val('');
		
		mantAccesorioTanqueGlpConsumidorDir.agregar_subir_documento(index);
		return false;
	},
	
	agregar_subir_documento: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpConsumidorDir');
	    var html = 
	    	"<div class='osi-file-select'>" +
    		"   <input type='file' name='accesorioUploadDocumentoAdjunto' title='Las im&aacute;genes de los accesorios deben mostrar, de modo legible, la informaci&oacute;n grabada en el accesorio (marca, modelo y/o fecha de fabricaci&oacute;n); seg&uacute;n corresponda.' class='accesorioUploadDocumentoAdjunto form-control optionTooltip' data-index='" + index + "' onchange='return mantAccesorioTanqueGlpConsumidorDir.onchange_upload_documento_adjunto(" + index + ");'/>" +
		    "</div>";
	    
	    $form.find(".accesorioFormUploadDocumentoAdjuntoContainer[data-index='" + index + "']").html(html);
	},
	
	agregar_descargar_documento: function(accion, index, idDocumentoAdjunto, nombreDocumento, nombreTemporalDocumento){
		$form = $('#formMantSubaccesorioTanqueGlpConsumidorDir');
		idDocumentoAdjunto = idDocumentoAdjunto == null ? '': idDocumentoAdjunto;
		nombreDocumento = nombreDocumento == null ? '': nombreDocumento;
		nombreTemporalDocumento = nombreTemporalDocumento == null ? '': nombreTemporalDocumento;
		var href = baseURL + 'pages/tanqueGlpConsumidorDir/descargarDocumentoAdjunto?idDocumentoAdjunto=' + idDocumentoAdjunto + '&nombreDocumento=' + nombreDocumento + '&nombreTemporalDocumento=' + nombreTemporalDocumento;
		var html =
			"<a href='" + href + "' data-index='" + index + "' class='options optionTooltip' title='Descargar'>" +
			"	<span class='ui-icon ui-icon-circle-arrow-s icons'></span>" +
			"</a>";
		if( accion == constant.accion.insertar || accion == constant.accion.modificar ){
			html +=
				"<a href='#' data-index='" + index + "' class='options optionTooltip eliminarDocumentoAccesorio' title='Eliminar' onclick='return mantAccesorioTanqueGlpConsumidorDir.eliminar_documento(" + index + ");'> " + 
				"	<span class='ui-icon ui-icon-trash icons'></span>" +
				"</a>";
		}
		$form.find(".accesorioFormUploadDocumentoAdjuntoContainer[data-index='" + index + "']").html(html);
	},
	
}

$(function() {
	mainAccesorioTanqueGlpConsumidorDir.init();
});
