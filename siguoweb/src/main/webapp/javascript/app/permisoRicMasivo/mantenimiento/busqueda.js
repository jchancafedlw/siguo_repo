var busquedaPermisoRicMasivo = ( function(){ 
	
	var alphaOptions = {
		allowNumeric  : false,
		allowLatin    : true,
		allowUpper    : true,
		allowLower    : false,
		allowCaseless : true,
		allowOtherCharSets : false,
		allowSpace    : true,
		allow		  : 'Ñ'
	 };   
	
	var codigo = {
			allowNumeric  : true,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : false,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : false,
			allow		  : '-'
		 };
	
	var alphaNumOptions = {
			allowNumeric  : true,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : false,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : true
		};
			
	 var numericOptions = {
		allowMinus   : false,
		allowThouSep : false
	 };
	 
	 
	 function gridPermisoRicMasivo(){
		var razonSocial=$("#txtRazonSocialPropietario").val();
		var idUnidadSupervisada=$("#HidIdUnidadSupervisada").val();
		var estado=$("#cmbEstado").val();
			
		var data = {
				razonSocial:razonSocial,
				idUnidadSupervisada:idUnidadSupervisada,
				estado:estado
			};
			
		var nombres = ['Id', 'C&Oacute;DIGO OSINERGMIN','UNIDAD SUPERVISADA', 'JUSTIFICACI&Oacute;N DE REGISTRO', 'FECHA DE INICIO','JUSTIFICACI&Oacute;N DE ANULACI&Oacute;N', 'FECHA DE FIN', '', 'ESTADO', ''];
		var columnas = [
		        { name : "idPermisoRicMasivo", sortable : false, hidden:true, align : "center" },
				{ name : "idUnidadSupervisada.codigoOsinergmin", width : 120, sortable : false, align : "center" },
				{ name : "idUnidadSupervisada.nombreUnidad", width : 280, sortable : false, align : "left" },
				{ name : "justificacionRegistro", width : 280, sortable : false, align : "left" },
				{ name : "fechaInicio", width : 80, sortable : false, align : "center", formatter: fecha},
				{ name : "justificacionAnulacion", width : 280, sortable : false, align : "left" },
				{ name : "fechaFin", width : 80, sortable : false, align : "center", formatter: fecha},
				{ name : "estado", sortable : false, align : "center", hidden:true},
				{ name : "formatearEstado", width : 100, sortable : false, align : "center", formatter: "formatearEstado"},
				{ name : "formatearInactivarPermiso", width : 50, sortable : false, align : "center", formatter: "formatearInactivarPermiso"}
		    ];
		    
		var nombreGrid="PermisoGridMasivo";
		var url = baseURL + "pages/permisoRicMasivo/findPermisoRicMasivo";
		$("#gridContenedor"+nombreGrid).html("");
	        var grid = $("<table>", {
	            "id": "grid"+nombreGrid
	    });
	    var pager = $("<div>", {
	            "id": "paginacion"+nombreGrid
	       });
	    $("#gridContenedor"+nombreGrid).append(grid).append(pager);
	        
	    grid.jqGrid({
	            url: url,
	            datatype: "json",
	            postData: data,
	            hidegrid: false,
	            rowNum: 10,
	            mtype:'POST',
	            pager: "#paginacion"+nombreGrid,
	            emptyrecords: "No se encontraron resultados",
	            recordtext: "{0} - {1}",
	            loadtext: "Cargando",
	            colNames: nombres,
	            colModel: columnas,
	            width: "100%",
	            height: "auto",
	            viewrecords: true,
	            caption: "LISTADO DE PERMISOS BRINDADOS AL EVP",
	            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "idPermisoRicMasivo" },
	            onSelectRow: function(rowid, status) {
	            },
	            onRightClickRow: function(rowid, iRow, iCol, e) {
	            	fila = grid.getRowData(rowid);
	            },
	            loadComplete: function(data){
	            	if ($('#jqGridButtonDiv').length === 0) {
	                    $('.ui-jqgrid-title').after('<div id="jqGridButtonDiv"><button id="btnExportResExcel" type="button" class="titlebutton ui-button ui-widget ui-state-default ui-corner-all '+
	                        'ui-button-text-only" role="button">Exportar Resultado a Excel</button></div>');
	                    $("#btnExportResExcel").click(function(){
	                    	busquedaPermisoRicMasivo.descargarExcel();
	                    });
					}
	            }
	        });
	 }
	 
	 function fcnInactivarPermiso (rowid){
		 abrirDialogoInactivar(rowid);
	 }
	 
	 function findGridPermisoRicMasivo(){
		var idUnidadSupervisada=$("#hidIdUnidadSupervisada").val();
		var estado=$("#cmbEstado").val();
		if(estado != null && estado == 'T'){
				estado = '';
		}
		var sUrl = baseURL + "pages/permisoRicMasivo/findPermisoRicMasivo";
		$('#gridPermisoGridMasivo').jqGrid('setGridParam', {
			url: sUrl ,
			postData: {
				idUnidadSupervisada:idUnidadSupervisada,
					 estado:estado
			},
				 page: 1
		 }).trigger('reloadGrid');
	 }
	 
	 function limpiarSimple(){
		$("#busquedaSimpleUnidadSuperisada input[type=text]").each(function( index ) {
				  $(this).val("");
		});
		$("#busquedaSimpleUnidadSuperisada select").each(function( index ) {
				  $(this).val("");
				  $(this).trigger("change");
		});
		$("#txtRazonSocial-shadow").val('');
		$("#hidIdUnidadSupervisada").val('');
	}
	
	function abrirDialogoInactivar(idPermisoRicMasivo) {
        var titleDialog = "INACTIVAR PERMISO"
        var data = {
        		idPermisoRicMasivo : idPermisoRicMasivo,
        		metodo : 'I'
        		};
        $.ajax({
            url: baseURL + "pages/permisoRicMasivo/abrirDialogJustificacion",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogJustificacionPermiso").html(data);
                $('#dialogJustificacionPermiso').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "400px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: titleDialog
                });
            },
            error:errorAjax
        });
	}

    function abrirDialogoNuevoPermiso() {
        var titleDialog = "Busqueda Unidad Supervisada"
        var data = {};
        $.ajax({
            url: baseURL + "pages/permisoRicMasivo/abrirDialogoNuevoPermiso",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogNuevoPermisoEvp").html(data);
                $('#dialogNuevoPermisoEvp').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "730px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: titleDialog
                });
            },
            error:errorAjax
        });
	}
    
    function descargarExcel() {
    	var url = baseURL + "pages/permisoRicMasivo/busquedaExportarExcel";
    	var idUnidadSupervisada = $("#hidIdUnidadSupervisada").val();
    	var estado = $("#cmbEstado").val();
    	
        window.location.href = url + "?idUnidadSupervisada=" + idUnidadSupervisada + "&estado=" + estado;
        
    }
    
    function validarValorEnBlanco (){
    	if ($("#txtRazonSocial").val() == '' || $("#txtRazonSocial").val() == null){
    		$("#txtRazonSocial-shadow").val('');
    		$("#hidIdUnidadSupervisada").val('');
    	}
    }
    
    function inicializarObjetos (){
    	
    	$("#btnNuevo").click(function(){
    		busquedaPermisoRicMasivo.abrirDialogoNuevoPermiso();
    	}); 
    	
    	$("#btnLimpiar").click(function(){
    		limpiarSimple();
    	});
    	
    	$("#btnBusquedaNormal").click(function(){
			findGridPermisoRicMasivo();
		});
    	
    	$("#txtRazonSocial").blur(function(){
    		validarValorEnBlanco();
    	});
    	
    	$('#txtRazonSocial').autocomplete({
    		source: function(request, response){
    			$('#hidIdUnidadSupervisada').val('');
    			$.ajax({
    				url: baseURL + 'pages/permisoRicMasivo/unidadSupervisadaJSON?term=' + encodeURIComponent(request.term),
    				dataType: "json",
    				success: function(data){
    					$('#txtRazonSocial').removeClass('ui-autocomplete-loading');
    					if(data && data.length && data.length > 0){
    						response($.map(data, function(item){
    							return {
    								label: item.label,
    								value: $('<div>').html(item.value).text(),
        							option: $('<div>').html(item.label).text()
    							};
    						}));
    					}else{
    						$('#txtRazonSocial').autocomplete('close');
    					}
    				}
    			});
    		},
    		minLength: 3,
    		focus: function(event, ui){
    			event.preventDefault();
    			$('#txtRazonSocial').val(ui.item.option);
    		},
    		select: function(event, ui){
    			event.preventDefault();
    			$('#hidIdUnidadSupervisada').val(ui.item.value);
    			$('#txtRazonSocial').val(ui.item.option);
    			$('#txtRazonSocial-shadow').val(ui.item.option);
    		},
    		open: function(){
    			$(this).removeClass('ui-corner-all').addClass('ui-corner-top');
    		},
    		close: function(){
    			$(this).removeClass('ui-corner-top').addClass('ui-corner-all');
    		}
    	}).data('ui-autocomplete')._renderItem = function(ul, item){
    		return $('<li></li>')
    			.data('ui-autocomplete-item', item)
    			.append('<a>' + item.label + '</a>')
    			.appendTo(ul);
    	};
    	
    }
    
	function mensajeValidaciones(divMsje,id,mensaje){ 
		$("#"+divMsje).show();
		$("#"+divMsje).html(mensaje);
		$("#"+divMsje).addClass("divAlert");
		$('#'+id).focus();	  
		
	}
	
	function clearDiv(div){
		$("#"+div).show();
		$("#"+div).html("");
		$("#"+div).removeClass("divAlert");
	}
	
	return {
		gridPermisoRicMasivo: gridPermisoRicMasivo,
		fcnInactivarPermiso : fcnInactivarPermiso,
		findGridPermisoRicMasivo: findGridPermisoRicMasivo,
		abrirDialogoNuevoPermiso:abrirDialogoNuevoPermiso,
        descargarExcel : descargarExcel,
        inicializarObjetos : inicializarObjetos
	};		
})();

jQuery.extend($.fn.fmatter, {
	formatearInactivarPermiso: function(cellvalue, options, rowdata) {
		var html = '';
		var estado = rowdata.estado;
		if(estado != null && estado != '' && estado != undefined && estado == '1'){
			html = '<div class="ilb cp" title="Inactivar Permiso" onclick="busquedaPermisoRicMasivo.fcnInactivarPermiso(\''+options.rowId+'\');"><img class="vam" width="17" height="18" src="'+baseURL+'images/edit.png"></div>';
		}
        return html;
    },
    formatearEstado: function(cellvalue, options, rowdata) {
		var html = '';
		var estado = rowdata.estado;
		if(estado != null && estado != '' && estado != undefined){
			if(estado == '1'){
				html = 'VIGENTE'; 
			}else{
				html = 'NO VIGENTE';
			}
		}
        return html;
    }
}); 

$(function(){
	$("#cmbEstado").val('1');
	busquedaPermisoRicMasivo.inicializarObjetos();
	busquedaPermisoRicMasivo.gridPermisoRicMasivo();

});
