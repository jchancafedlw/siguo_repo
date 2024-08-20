var mainAccesorioTanqueGlpUnidadTran = {
		
	init: function(){
	    boton.closeDialog();
	    
	    $form = $('#formAccesorioTanqueGlpUnidadTran');

	    $form.find('#accesorioIdEquipamiento').change(function() {
	    	mainAccesorioTanqueGlpUnidadTran.onchange_equipamiento();
	    });

	    $form.find('#btnCerrarAccesorioTanqueGlpUnidadTran').click(function() {
	        $('#dialogAccesorioTanqueGlpUnidadTran').dialog('destroy');
	        $("link[href*='bootstrap.min.css']").remove();
	    });
	    
	    $form.find('#btnNuevoAccesorioTanqueGlpUnidadTran').click(function(){
	    	mainAccesorioTanqueGlpUnidadTran.ejecutarAccionAccesorio(constant.accion.insertar);
	    }); 
	    
	    confirmer.start();
	    
	    mainAccesorioTanqueGlpUnidadTran.gridAccesoriosTanqueGlpUnidadTran();
	},
	
	onchange_equipamiento: function(){
		$form = $('#formAccesorioTanqueGlpUnidadTran');
		
		if( $form.find("#accesorioIdEquipamiento").val() == '' ){
			$form.find("#btnNuevoAccesorioTanqueGlpUnidadTran").hide();
			return;
		}
		
		$form.find("#btnNuevoAccesorioTanqueGlpUnidadTran").show();
	},

	ejecutarAccionAccesorio: function(accion, rowid){
		if( accion == constant.accion.insertar ){
			mainAccesorioTanqueGlpUnidadTran.permiteAgregarAccesorio();
		}else if( accion == constant.accion.modificar ){
			var row = $('#gridAccesoriosTanqueGlpUnidadTran').jqGrid('getRowData', rowid);
			var idTanqueEquipamiento = row.idTanqueEquipamiento;
			mantAccesorioTanqueGlpUnidadTran.abrirDialogAccesorioTanqueGlpUnidadTran(constant.accion.modificar, idTanqueEquipamiento);
		}else if( accion == constant.accion.eliminar ){
			var row = $('#gridAccesoriosTanqueGlpUnidadTran').jqGrid('getRowData', rowid);
			var idTanqueEquipamiento = row.idTanqueEquipamiento;
			mantAccesorioTanqueGlpUnidadTran.abrirDialogAccesorioTanqueGlpUnidadTran(constant.accion.eliminar, idTanqueEquipamiento);
			
			$('#formMantAccesorioTanqueGlpUnidadTran input[type=text], #formMantAccesorioTanqueGlpUnidadTran select').attr('disabled', true);
		}
	},
	
	permiteAgregarAccesorio: function(){
		$form = $('#formAccesorioTanqueGlpUnidadTran');
		
        $.ajax({
            url:baseURL + "pages/tanqueGlpUnidadTran/permiteAgregarAccesorio",
            type:'GET',
            async:false,
            data: {
                idTanqueGlpUnidadTran: $form.find("#accesorioIdTanqueGlpUnidadTran").val(),
                idTipoEquipamiento: $form.find("#accesorioIdEquipamiento").val()
            },
            beforeSend: loading.open,
            success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	            	if( data.permitido == true ){
	            		mantAccesorioTanqueGlpUnidadTran.abrirDialogAccesorioTanqueGlpUnidadTran(constant.accion.insertar, '');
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

    gridAccesoriosTanqueGlpUnidadTran: function() {
        var nombres = [
            'idTanqueEquipamiento', 'Servicio', 'Accesorio', 'Marca', 'Modelo',/* 'Nº Serie', */'Mes - A\u00F1o de Fabricaci\u00F3n', ' ',
        ];
        var columnas = [
            { name : "idTanqueEquipamiento", width : 50, sortable : false, hidden: true, align : "center" },
            { name : "tanqueEquipamiento.equipamiento", width : 150, sortable : false, hidden: false, align : "center", formatter: mainAccesorioTanqueGlpUnidadTran.accesorioColumnFormatter},
            { name : "accesorio", width : 140, sortable : false, hidden: false, align : "center" },
            { name : "marca", width : 120, sortable : false, hidden: false, align : "center" },
            { name : "modelo", width : 120, sortable : false, hidden: false, align : "center" },
           // { name : "numeroSerie", width : 80, sortable : false, hidden: false, align : "center" },
            { name : "mesAnioFabricacion", width : 100, sortable : false, hidden: false, align : "center", formatter: mainAccesorioTanqueGlpUnidadTran.mesAnioColumnFormatter},
            { name : "descargar", width : 20, sortable : false, hidden: false, align : "center", formatter: mainAccesorioTanqueGlpUnidadTran.descargarAdjuntoFormatter},
        ];
        
        $("#gridContenedorAccesoriosTanqueGlpUnidadTran").html("");
        
        var grid = $("<table>", {
            "id": "gridAccesoriosTanqueGlpUnidadTran"
        });
        var pager = $("<div>", {
            "id": "paginacionAccesoriosTanqueGlpUnidadTran"
        });
        $("#gridContenedorAccesoriosTanqueGlpUnidadTran").append(grid).append(pager);

        grid.jqGrid({
            url: "/siguoweb/pages/tanqueGlpUnidadTran/buscarAccesoriosTanquesGlpUnidadTran",
            datatype: "json",
            postData: {
            	idTanqueGlpUnidadTran: $('#accesorioIdTanqueGlpUnidadTran').val()
            },
            hidegrid: false,
            rowNum: 10,
            mtype:'GET',
            pager: "#paginacionAccesoriosTanqueGlpUnidadTran",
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
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkEditarAccesorioTanqueGlpUnidadTran').attr('onClick', 'mainAccesorioTanqueGlpUnidadTran.ejecutarAccionAccesorio("modificar","'+rowid +'")');
                $('#linkEliminarAccesorioTanqueGlpUnidadTran').attr('onClick', 'mainAccesorioTanqueGlpUnidadTran.ejecutarAccionAccesorio("eliminar","' + rowid +'")');
 
                $('#contextMenuAccesorioTanqueGlpUnidadTran li a[value="MO-ALMACENAMIENTO"]').html($('#divLinkTagEditarAccesorioTanqueGlpUnidadTran').html());
                $('#contextMenuAccesorioTanqueGlpUnidadTran li a[value="EL-ALMACENAMIENTO"]').html($('#divLinkTagEliminarAccesorioTanqueGlpUnidadTran').html());
            },
            loadComplete: function(data){
                $('#contextMenuAccesorioTanqueGlpUnidadTran').parent().css('opacity',1);
                $('#contextMenuAccesorioTanqueGlpUnidadTran').parent().remove();
                if($('#tipo').val()!='CO'){
                    $('#divContextMenuAccesorioTanqueGlpUnidadTran').html("<ul id='contextMenuAccesorioTanqueGlpUnidadTran'>"
                        +"<li> <a id='linkEditarAccesorioTanqueGlpUnidadTran' value='MO-ALMACENAMIENTO'></a></li>"
                        +"<li> <a id='linkEliminarAccesorioTanqueGlpUnidadTran' value='EL-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }else{
                    $('#divContextMenuAccesorioTanqueGlpUnidadTran').html("<ul id='contextMenuAccesorioTanqueGlpUnidadTran'>"
                        +"<li> <a id='linkConsultarAccesorioTanqueGlpUnidadTran' value='CO-ALMACENAMIENTO'></a></li>"
                        + "</ul>");
                }
                $('#contextMenuAccesorioTanqueGlpUnidadTran').puicontextmenu({
                    target: $('#gridAccesoriosTanqueGlpUnidadTran')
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
    	
		var href = baseURL + 'pages/tanqueGlpUnidadTran/descargarDocumentoAdjunto?idDocumentoAdjunto=' + rowObject.documentoAdjunto.idDocumentoAdjunto + '&nombreDocumento=' + rowObject.documentoAdjunto.nombreDocumento;
		var output =
			"<a href='" + href + "' class='options' title='Descargar'>" +
			"	<span class='ui-icon ui-icon-circle-arrow-s icons'></span>" +
			"</a>";
    	return output;
    }  
};

var mantAccesorioTanqueGlpUnidadTran = {
		
	init: function(){
		$form = $('#formMantAccesorioTanqueGlpUnidadTran');
	    
	    $form.find('#accesorioCombinacionValvula').change(function() {
	    	mantAccesorioTanqueGlpUnidadTran.onchange_combinacion_valvula();
	    });
		$form.find('#btnGuardarAccesorioTanqueGlpUnidadTran').click(function() {
			mantAccesorioTanqueGlpUnidadTran.validarGuardarAccesorios();
	    });
		$form.find('#btnEliminarAccesorioTanqueGlpUnidadTran').click(function() {
			mantAccesorioTanqueGlpUnidadTran.ejecutarAccionEliminarAccesorio();
	    });
		$form.find('#btnCrearAccesorioTanqueGlpUnidadTran').click(function() {
			mantAccesorioTanqueGlpUnidadTran.ejecutarAccionMantAccesorio();
	    });
		$form.find('#btnCerrarDialogAccesorioTanqueGlpUnidadTran').click(function() {
			$('#dialogMantAccesorioTanqueGlpUnidadTran').dialog('destroy');
	    });
	},
	
	init_mantSubaccesorios: function(){
		$form = $('#formMantSubaccesorioTanqueGlpUnidadTran');
		$form.find('.accesorioNumeroSerie').alphanum(constant.valida.alphanum.numeroSerieTanque);
		$form.find('.accesorioAnioFabricacion').alphanum(constant.valida.alphanum.numeros);
	},
	
	onchange_combinacion_valvula: function(){
		var idTipoEquipamiento = $('#formMantAccesorioTanqueGlpUnidadTran').find('#idTipoEquipamiento').val();
		var idCombinacion = $('#formMantAccesorioTanqueGlpUnidadTran').find('#accesorioCombinacionValvula').val();
		if( idCombinacion == ''  ){
			$("#formMantSubaccesoriosTanqueGlpUnidadTran").html('');
			return;
		}
		
		mantAccesorioTanqueGlpUnidadTran.load_subaccesorios(idTipoEquipamiento, idCombinacion);
	},

    abrirDialogAccesorioTanqueGlpUnidadTran: function(accion, idTanqueEquipamiento){
    	$form = $('#formAccesorioTanqueGlpUnidadTran');

        $.ajax({
            url:baseURL + "pages/tanqueGlpUnidadTran/abrirMantenimientoEquipamientoTanqueGlpUnidadTran",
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
                $("#dialogMantAccesorioTanqueGlpUnidadTran").html(data);
                $('#dialogMantAccesorioTanqueGlpUnidadTran').dialog({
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

            	mantAccesorioTanqueGlpUnidadTran.init();
            },
            error:errorAjax
        });
    },
	
	validarGuardarAccesorios: function(){
		$form = $('#formMantSubaccesorioTanqueGlpUnidadTran');
		var accion = $('#formMantAccesorioTanqueGlpUnidadTran').find('#accion').val();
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
	    	confirmer.open(constant.preguntaConfirmacion.edit, "mantAccesorioTanqueGlpUnidadTran.guardarAccesorios('" + constant.accion.modificar + "')");
	    }else{
	    	confirmer.open(constant.preguntaConfirmacion.save, "mantAccesorioTanqueGlpUnidadTran.guardarAccesorios('" + constant.accion.insertar + "')");
	    }
	},
	
	getData: function(){
		$form = $('#formMantSubaccesorioTanqueGlpUnidadTran');	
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
		
		var combinacionValvula = $('#formMantAccesorioTanqueGlpUnidadTran').find("#accesorioCombinacionValvula").val();
		combinacionValvula = combinacionValvula == undefined ? '': combinacionValvula;
		
		var data = {
			idTanqueEquipamiento: $('#formMantAccesorioTanqueGlpUnidadTran').find("#accesorioIdTanqueEquipamiento").val(),
			idTanqueGlpUnidadTransporte: $('#formAccesorioTanqueGlpUnidadTran').find("#accesorioIdTanqueGlpUnidadTran").val(),
			idEquipamiento: $('#formMantAccesorioTanqueGlpUnidadTran').find("#idTipoEquipamiento").val(),
			combinacionValvula: combinacionValvula,
			accesorios: accesorios
		};
		
		return data;
	},
	
	guardarAccesorios: function(accion){
		$form = $('#formMantAccesorioTanqueGlpUnidadTran');
	    $.ajax({
	        url:baseURL + "pages/tanqueGlpUnidadTran/guardarAccesoriosTanqueGlpUnidadTran",
	        type:'post',
	        async:true,
	        dataType:'json',
	        data: {accion: accion, json: JSON.stringify(mantAccesorioTanqueGlpUnidadTran.getData())},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	                mensajeGrowl("success", data.mensaje, "");
	                mainAccesorioTanqueGlpUnidadTran.gridAccesoriosTanqueGlpUnidadTran();
	                $('#dialogMantAccesorioTanqueGlpUnidadTran').dialog('destroy');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},

	eliminarAccesorio: function(){
		$form = $('#formMantAccesorioTanqueGlpUnidadTran');
		
	    $.ajax({
	        url:baseURL + "pages/tanqueGlpUnidadTran/eliminarAccesorioTanqueGlpUnidadTran",
	        type:'post',
	        async:true,
	        dataType:'json',
	        data: {idTanqueEquipamiento: $form.find('#accesorioIdTanqueEquipamiento').val()},
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado == "SUCCESS"){
	            	mensajeGrowl("success", data.mensaje, "");
	            	mainAccesorioTanqueGlpUnidadTran.gridAccesoriosTanqueGlpUnidadTran();
	            	$('#dialogMantAccesorioTanqueGlpUnidadTran').dialog('destroy');
	            }else{
	                mensajeGrowl("error", data.mensaje, "");
	            }
	        },
	        error:errorAjax
	    });
	},
	
	ejecutarAccionEliminarAccesorio: function(){
		$form = $('#formMantAccesorioTanqueGlpUnidadTran');
		var tipoEquipamiento = $form.find("#tipoEquipamiento").val();
		confirmer.open('\u00bfDesea eliminar los accesorios?', "mantAccesorioTanqueGlpUnidadTran.eliminarAccesorio()");
	},
	
	ejecutarAccionMantAccesorio: function(){
		$form = $('#formMantAccesorioTanqueGlpUnidadTran');
		var tipoEquipamiento = $form.find("#tipoEquipamiento").val();
		confirmer.open('\u00bfDesea crear un nuevo Servicio de ' + tipoEquipamiento + '?', "mantAccesorioTanqueGlpUnidadTran.crearAccesorio()");
	},

	load_subaccesorios: function(idTipoEquipamiento, combinacionValvula){
		$form = $('#formMantAccesorioTanqueGlpUnidadTran');
	
        $.ajax({
            url:baseURL + "pages/tanqueGlpUnidadTran/abrirMantenimientoAccesorioTanqueGlpUnidadTran",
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
                $("#formMantSubaccesoriosTanqueGlpUnidadTran").html(data);
                mantAccesorioTanqueGlpUnidadTran.init_mantSubaccesorios();
            },
            error:errorAjax
        });
	},
	
	onchange_upload_documento_adjunto: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpUnidadTran');
		
		var filename = $form.find(".accesorioUploadDocumentoAdjunto[data-index='" + index + "']").val();
		if( !siguo_util.validateFileTypeImage(filename) && !siguo_util.validateFileTypePdf(filename) && !siguo_util.validateFileTypeZip(filename) ){
			mensajeGrowl("error", 'Sol\u00F3 puede adjuntar archivos en formato JPG, PNG, PDF, ZIP o RAR.', "");
			$form.find(".accesorioUploadDocumentoAdjunto[data-index='" + index + "']").val('');
			return;
		}
		
		mantAccesorioTanqueGlpUnidadTran.subir_documento(index);
	},

	subir_documento: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpUnidadTran');
		
	    var formData = $(".accesorioFormUploadDocumentoAdjunto[data-index='" + index + "']")[0];
	    var data = new FormData(formData);

	    $.ajax({
          url:baseURL + "pages/tanqueGlpUnidadTran/subirDocumentoAdjunto",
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
	        	  
	        	  mantAccesorioTanqueGlpUnidadTran.agregar_descargar_documento(index, data.archivo.idDocumentoAdjunto, data.archivo.nombreDocumento, data.archivo.nombreTemporalDocumento);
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
		$form = $('#formMantSubaccesorioTanqueGlpUnidadTran');
		$form.find(".accesorioIdDocumentoAdjunto[data-index='" + index + "']").val('');
		$form.find(".accesorioNombreDocumento[data-index='" + index + "']").val('');
		$form.find(".accesorioNombreTemporalDocumento[data-index='" + index + "']").val('');
		
		mantAccesorioTanqueGlpUnidadTran.agregar_subir_documento(index);
		return false;
	},
	
	agregar_subir_documento: function(index){
		$form = $('#formMantSubaccesorioTanqueGlpUnidadTran');
	    var html = 
	    	"<div class='osi-file-select'>" +
    		"   <input type='file' name='accesorioUploadDocumentoAdjunto' title='Las im&aacute;genes de los accesorios deben mostrar, de modo legible, la informaci&oacute;n grabada en el accesorio (marca, modelo y/o fecha de fabricaci&oacute;n); seg&uacute;n corresponda.' class='accesorioUploadDocumentoAdjunto form-control optionTooltip' data-index='" + index + "' onchange='return mantAccesorioTanqueGlpUnidadTran.onchange_upload_documento_adjunto(" + index + ");'/>" +
		    "</div>";
	    
	    $form.find(".accesorioFormUploadDocumentoAdjuntoContainer[data-index='" + index + "']").html(html);
	},
	
	agregar_descargar_documento: function(accion, index, idDocumentoAdjunto, nombreDocumento, nombreTemporalDocumento){
		$form = $('#formMantSubaccesorioTanqueGlpUnidadTran');
		idDocumentoAdjunto = idDocumentoAdjunto == null ? '': idDocumentoAdjunto;
		nombreDocumento = nombreDocumento == null ? '': nombreDocumento;
		nombreTemporalDocumento = nombreTemporalDocumento == null ? '': nombreTemporalDocumento;
		var href = baseURL + 'pages/tanqueGlpUnidadTran/descargarDocumentoAdjunto?idDocumentoAdjunto=' + idDocumentoAdjunto + '&nombreDocumento=' + nombreDocumento + '&nombreTemporalDocumento=' + nombreTemporalDocumento;
		var html =
			"<a href='" + href + "' data-index='" + index + "' class='options optionTooltip' title='Descargar'>" +
			"	<span class='ui-icon ui-icon-circle-arrow-s icons'></span>" +
			"</a>";
		if( accion == constant.accion.insertar || accion == constant.accion.modificar ){
			html +=
				"<a href='#' data-index='" + index + "' class='options optionTooltip eliminarDocumentoAccesorio' title='Eliminar' onclick='return mantAccesorioTanqueGlpUnidadTran.eliminar_documento(" + index + ");'> " + 
				"	<span class='ui-icon ui-icon-trash icons'></span>" +
				"</a>";
		}
		$form.find(".accesorioFormUploadDocumentoAdjuntoContainer[data-index='" + index + "']").html(html);
	},
	
}

$(function() {
	mainAccesorioTanqueGlpUnidadTran.init();
});
