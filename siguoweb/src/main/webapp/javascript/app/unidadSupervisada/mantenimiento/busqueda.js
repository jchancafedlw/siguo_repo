var busquedaUnidadSupervisada = ( function(){ 
	var path="pages/unidadSupervisada";
	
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
//					forceUpper    : true, 
		};
			
	 var numericOptions = {
		allowMinus   : false,
		allowThouSep : false
	 };
	 
	 function filtrarCampos(){
			$("#txtCodigoOsinerg").numeric(numericOptions);
			$("#txtRuc").alphanum(constant.valida.alphanum.numeros);
			$("#txtRho").alphanum(codigo);
			$("#txtPlaca").alphanum(codigo);
			$("#txtRazonSocialPropietario").alphanum(constant.valida.alphanum.descrip);
			$("#txtFullDireccion").alphanum(constant.valida.alphanum.descrip);
		}
	 
	 function filtrarCamposBusquedaAvanzada(){
			$("#baTxtCodigoOsinerg").numeric(numericOptions);
			$("#baTxtNroITF").numeric(numericOptions);
			$("#baTxtNroExpediente").numeric(numericOptions);
			$("#baTxtNroRho").alphanum(codigo);
			
			$("#baTxtPlaca").alphanum(codigo);
			$("#baTxtNumeroDocumento").numeric(numericOptions);
			$("#baTxtRazonSocialPropietario").alphanum(constant.valida.alphanum.nombre);
			$("#baTxtRazonSocial").alphanum(constant.valida.alphanum.nombre);
			$("#baTxtFullDireccion").alphanum(constant.valida.alphanum.nombre);
			
		}
			  
	function  crearNuevaUnidadSupervisada(){	
		$("#btnNuevaUnidad").click(function(){
			var URL = baseURL +path+"/nuevaUnidadSupervisada";
			$.get(URL,{ index: 0 },function(data){
			    $("#createContainer").html(data);
			});
		});		
	}		
	function limpiarSimple(){
		$("#busquedaSimpleUnidadSuperisada input[type=text]").each(function( index ) {
			  $(this).val("");
		});
		$("#busquedaSimpleUnidadSuperisada select").each(function( index ) {
			  $(this).val("");
			  $(this).trigger("change");
		});
		// REQ-007 - BITMINDS - Inicios
		$("#idProductoSel").val("");
        // REQ-007 - BITMINDS - Fin
		busquedaUnidadSupervisada.gridUnidadesSupervisadas();
		
	}	
	function limpiarAvanzado(){
		$("#busquedaAvanzadaUnidadSuperisada input[type=text]").each(function( index ) {
			  $(this).val("");
		});
		$("#busquedaAvanzadaUnidadSuperisada select").each(function( index ) {
			  $(this).val("-1");
		});
	}	
	
	
	function botonesLimpiar(){
		$("#btnLimpiar").click(function(){
			limpiarSimple();
		}); 
		$("#btnBusquedaAvanzadaLimpiar").click(function(){
			limpiarAvanzado();			
		});
	}	
	
		function dialogBusquedaAvanzada(){		
		dialog('dlgBusquedaAvanzada', null, false, 'dialogBusqueda');		
		$("#btnMostrarDlgBusqAvanzada").click(function(){
			limpiarAvanzado();	
			$('#dlgBusquedaAvanzada').dialog("open");
		});		
		$("#btnBusquedaRegresar").click(function(){
			$('#dlgBusquedaAvanzada').dialog("close");
		});					
		//carga el dialog para busqueda actividad en arbol
		$("#baTxtActividad").click(function(){
			var URL = baseURL +path+"/busquedaSeleccionActividad";
			$.get(URL,{ index: 0 },function(data){
			    $("#createContainer").html(data);
			});
		});
		/*
		$("#baTxtFullDireccion").autocomplete({
	      source: baseURL +path+"/findDireccionesUnidadAutocomplete",
		  appendTo: "#dlgBusquedaAvanzada",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });		
		$("#baTxtRazonSocialPropietario").autocomplete({
	      source: baseURL +path+"/findRazonSocialPropietario",
		  appendTo: "#dlgBusquedaAvanzada",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });
	    */
		
		$("#btnBusquedaAvanzadaFind").click(function(){
			actualizarGridUnidadesSupervisadasAvanzada();
			
		});
	}	
	
	
	// Private Methods
	function comboDepartamentos(){
		$('#cmbDepartamento').change(
			function() { 
				$.getJSON(baseURL+path+"/findProvincias", {
					idDepartamento : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idProvincia + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#cmbProvincia').html(html);
					html = '<option value="">--Seleccione--</option>';
					$('#cmbDistrito').html(html);
				});
		});
	}
	
	function comboProvincias(){
		$('#cmbProvincia').change(
			function() { 
				$.getJSON(baseURL +path+"/findDistritos", {
					idDepartamento : $("#cmbDepartamento").val(),
					idProvincia : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idDistrito + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#cmbDistrito').html(html);
				});
		});
	}
	
	
	function bacomboDepartamentos(){
		$('#baCmbDepartamento').change(
			function() { 
				$.getJSON(baseURL +path+"/findProvincias", {
					idDepartamento : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idProvincia + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#baCmbProvincia').html(html);
					html = '<option value="">--Seleccione--</option>';
					$('#baCmbDistrito').html(html);
				});
		});
	}
	

	function bacomboProvincias(){
		$('#baCmbProvincia').change(
			function() { 
				$.getJSON(baseURL +path+"/findDistritos", {
					idDepartamento : $("#baCmbDepartamento").val(),
					idProvincia : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idDistrito + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#baCmbDistrito').html(html);
				});
		});
	}

	// REQF-007 - BITMINDS - Inicio
	function cmbSubSector() {
		$("#cmbSector").change(function () {
            if ($("#cmbSector").val() !== "") {
                $.ajax({
                    url: baseURL + path + "/findActividad",
                    type:'post',
                    async:false,
                    data:{
                        idActividadPadre:$('#cmbSector').val()
                    },
                    beforeSend:muestraLoading,
                    success:function(data){
                        ocultaLoading();
                        fill.combo(data,'idActividad','nombre','#cmbSubSector');
                    },
                    error:errorAjax
                });
            } else {
                fill.clean("#cmbSubSector");
                fill.clean("#cmbActividad");
                fill.clean("#cmbAgenteInstalacion");
            }
        });
	}

	function cmbActividad() {
		$("#cmbSubSector").change(function () {
            if ($("#cmbSubSector").val() !== "") {
                $.ajax({
                    url: baseURL + path + "/findActividad",
                    type:'post',
                    async:false,
                    data:{
                        idActividadPadre:$('#cmbSubSector').val()
                    },
                    beforeSend:muestraLoading,
                    success:function(data){
                        ocultaLoading();
                        fill.combo(data,'idActividad','nombre','#cmbActividad');
                    },
                    error:errorAjax
                });
            } else {
                fill.clean("#cmbActividad");
                fill.clean("#cmbAgenteInstalacion");
            }
        });
	}

	function cmbAgenteInstalacion() {
		$("#cmbActividad").change(function () {
            if ($("#cmbActividad").val() !== "") {
                $.ajax({
                    url: baseURL + path + "/findActividad",
                    type:'post',
                    async:false,
                    data:{
                        idActividadPadre:$('#cmbActividad').val()
                    },
                    beforeSend:muestraLoading,
                    success:function(data){
                        ocultaLoading();
                        fill.combo(data,'idActividad','nombre','#cmbAgenteInstalacion');
                    },
                    error:errorAjax
                });
            } else {
                fill.clean("#cmbAgenteInstalacion");
            }
        });
    }

	function caProducto() {
		$('#txtProducto').autocomplete({
			source: function (request, response) {
                $.ajax({
                    url: baseURL + path + "/findProductos",
                    type: 'POST',
                    async: false,
                    data: {
                        nombreLargo: request.term
                    },
                    success: function (data) {
						response($.map(data, function(pn){
							return {
								value: pn.nombreLargo,
								label: pn.nombreLargo,
								id: pn.idProducto
							}
						}));
                    }
                });
            },
			minLength: 2,
			select: function (event, ui) {
				$("#idProductoSel").val(ui.item.id);
			}
		});

    }

    function abrirDialogExportarExcel() {
        var titleDialog = "Exportar"
        var data = {};
        $.ajax({
            url: baseURL + path + "/abrirDialogExportarExcel",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogExportarExcel").html(data);
                $('#dialogExportarExcel').dialog({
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
    // REQF-007 - BITMINDS - Fin

	function botonesBuscar(){
				
		$("#btnBusquedaNormal").click(function(){
			actualizarGridUnidadesSupervisadas();
		});
		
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
	
	function actualizarGridUnidadesSupervisadasAvanzada(){
		var codigoOsinerg=$("#baTxtCodigoOsinerg").val();
		var nroPlaca=$("#baTxtPlaca").val();		
		var registroHidrocarburos=$("#baTxtNroRho").val();
		var razonSocial=$("#baTxtRazonSocialPropietario").val();
		var direccionOperativa=$("#baTxtFullDireccion").val();
		var idDepartamento=$("#baCmbDepartamento").val();
		var idProvincia=$("#bacmbProvincia").val();
		var idDistrito=$("#bacmbDistrito").val();
		var expediente=$("#baTxtNroExpediente").val();
		var nroITF=$("#baTxtNroITF").val();
		var nombreUnidad=$("#baTxtRazonSocial").val();
	    var estadoHidrocarburo=$("#baCmbEstadoRHO").val();
	    var codigoActividad=$("#baTxtCodigoActividad").val();
	    var tipoDoc=$("#baCmbTipoDocumento").val();
	    var nroDoc=$("#baTxtNumeroDocumento").val();

	    if(nroDoc!=""){
	    	if(tipoDoc=="-1"){
	    		mensajeValidaciones("mensajeAlerta","baCmbTipoDocumento","Seleccionar Tipo Documento");
	    		
	    	}
	    	else { $('#dlgBusquedaAvanzada').dialog("close");
	    		clearDiv("mensajeAlerta");
	    	}  
	    }else
	    	{
	    	$('#dlgBusquedaAvanzada').dialog("close");
	    	}
		
//		$("#gridUnidadesSupervisadas").jqGrid('setGridParam',{ postData: { codigoOsinerg: codigoOsinerg,nroPlaca:nroPlaca,registroHidrocarburos:registroHidrocarburos,razonSocial:razonSocial,direccionOperativa:direccionOperativa,idDepartamento:idDepartamento,idProvincia:idProvincia,idDistrito:idDistrito
//			,expediente:expediente,nroITF:nroITF, nombreUnidad:nombreUnidad, estadoHidrocarburo:estadoHidrocarburo, actividad:codigoActividad,tipoDoc:tipoDoc,nroDoc:nroDoc} });
//		$("#gridUnidadesSupervisadas").trigger("reloadGrid");
		
		//////////////////////////////////////////////////////////////
		$data = { codigoOsinerg: codigoOsinerg,
				   nroPlaca:nroPlaca,
				   registroHidrocarburos:registroHidrocarburos,
				   razonSocial:razonSocial,
				   direccionOperativa:direccionOperativa,
				   idDepartamento:idDepartamento,
				   idProvincia:idProvincia,
				   idDistrito:idDistrito,
				   expediente:expediente,
				   nroITF:nroITF, 
				   nombreUnidad:nombreUnidad, 
				   estadoHidrocarburo:estadoHidrocarburo, 
				   actividad:codigoActividad,
				   tipoDoc:tipoDoc,
				   nroDoc:nroDoc};
		///////////////////////////////////////////////////////////////
		$.post(baseURL  + path + "/findUnidadSupervisada", $data, function(data) {
			if (data.resultado === 0) {
				$("#gridUnidadesSupervisadas").trigger("reloadGrid");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});		
		
	}
	
	function actualizarGridUnidadesSupervisadas(){
		/* OSINE_SFS-598 - RSIS 04 - Inicio */
		busquedaUnidadSupervisada.gridUnidadesSupervisadas();
		
	   /* $(window).bind('resize', function() {
		   $("#gridUnidadesSupervisadas").setGridWidth($(window).width()-40);
		}).trigger('resize');*/
//		var codigoOsinerg=$("#txtCodigoOsinerg").val();
//		var nroPlaca=$("#txtPlaca").val();
//		var registroHidrocarburos=$("#txtRho").val();
//		var razonSocial=$("#txtRazonSocialPropietario").val();
//		var direccionOperativa=$("#txtFullDireccion").val();
//		var idDepartamento=$("#cmbDepartamento").val();
//		var idProvincia=$("#cmbProvincia").val();
//		var idDistrito=$("#cmbDistrito").val();
//		var expediente="";
//		var nroITF="";
//		var nombreUnidad="";
//	    var estadoHidrocarburo="";
//	    var codigoActividad="";
//	    var tipoDoc="";
//	    var nroDoc="";
//
//	    //////////////////////////////////////////////////////////////
//		$data = { codigoOsinerg: codigoOsinerg,
//				   nroPlaca:nroPlaca,
//				   registroHidrocarburos:registroHidrocarburos,
//				   /* OSINE_SFS-598 - RSIS 04 - Inicio */
//				   //razonSocial:razonSocial,
//				   /* OSINE_SFS-598 - RSIS 04 - Fin */
//				   direccionOperativa:direccionOperativa,
//				   idDepartamento:idDepartamento,
//				   idProvincia:idProvincia,
//				   idDistrito:idDistrito,
//				   expediente:expediente,
//				   nroITF:nroITF, 
//				   /* OSINE_SFS-598 - RSIS 04 - Inicio */
//				   //nombreUnidad:nombreUnidad,
//				   nombreUnidad:razonSocial, 
//				   /* OSINE_SFS-598 - RSIS 04 - Fin */
//				   estadoHidrocarburo:estadoHidrocarburo, 
//				   actividad:codigoActividad,
//				   tipoDoc:tipoDoc,
//				   nroDoc:nroDoc};
//		
//		$.post(baseURL  + path + "/findUnidadSupervisada", $data, function(data) {
//			if (data.resultado === 0) {
//				$("#gridUnidadesSupervisadas").trigger("reloadGrid");
//			} else {
//				mensajeGrowl("error", "Error", data.mensaje);
//			}
//		});	

//		$("#gridUnidadesSupervisadas").jqGrid('setGridParam',{ postData: { codigoOsinerg: codigoOsinerg,nroPlaca:nroPlaca,registroHidrocarburos:registroHidrocarburos,razonSocial:razonSocial,direccionOperativa:direccionOperativa,idDepartamento:idDepartamento,idProvincia:idProvincia,idDistrito:idDistrito
//			,expediente:expediente,nroITF:nroITF, nombreUnidad:nombreUnidad, estadoHidrocarburo:estadoHidrocarburo, actividad:codigoActividad,tipoDoc:tipoDoc,nroDoc:nroDoc} });
//		$("#gridUnidadesSupervisadas").trigger("reloadGrid");
		/* OSINE_SFS-598 - RSIS 04 - Fin */
	}	
	

	
	function gridUnidadesSupervisadas(){	
		/* OSINE_SFS-598 - RSIS 06 - Inicio */		
		var codigoOsinerg=$("#txtCodigoOsinerg").val();
		var nroPlaca=$("#txtPlaca").val();
		var registroHidrocarburos=$("#txtRho").val();
		var razonSocial=$("#txtRazonSocialPropietario").val();
		var direccionOperativa=$("#txtFullDireccion").val();
		var idDepartamento=$("#cmbDepartamento").val();
		var idProvincia=$("#cmbProvincia").val();
		var idDistrito=$("#cmbDistrito").val();
		var ruc=$("#txtRuc").val();
        // REQF-007 - BITMINDS - Inicio
		var idSector = $("#cmbSector").val();
		var idSubSector = $("#cmbSubSector").val();
        var idActividad = $("#cmbActividad").val();
        var idAgenteInstalacion = $("#cmbAgenteInstalacion").val();
        var idComponenteAlmacenamiento = $("#cmbComponenteAlmacenamiento").val();
        var numeroSerie = $("#txtNumSerie").val();
        var idProducto = $("#idProductoSel").val();
        // REQF-007 - BITMINDS - Fin
		
		var data = {
			codigoOsinerg: codigoOsinerg,
			nroPlaca:nroPlaca,
			registroHidrocarburos:registroHidrocarburos,
			direccionOperativa:direccionOperativa,
			idDepartamento:idDepartamento,
			idProvincia:idProvincia,
			idDistrito:idDistrito,
			nombreUnidad:razonSocial,
			ruc:ruc,
			// REQF-007 - BITMINDS - Inicio
			idSector:idSector,
			idSubSector:idSubSector,
			idActividad:idActividad,
            idAgenteInstalacion:idAgenteInstalacion,
            idComponenteAlmacenamiento:idComponenteAlmacenamiento,
            numeroSerie:numeroSerie,
            idProducto:idProducto
            // REQF-007 - BITMINDS - Fin
			};
		// REQF-001 - BITMINDS - Inicio
		var nombres = ['Id', 'C&Oacute;DIGO OSINERGMIN','REGISTRO DE HIDROCARBURO', 'PLACA', 'ACTIVIDAD', 'AGENTE Y/O INSTALACI&Oacute;N', 'R.U.C.', 'RAZ&Oacute;N SOCIAL','DIRECCI&Oacute;N OPERATIVA', 'UBIGEO'];
	    var columnas = [
	        { name : "idUnidadSupervisada", sortable : false, hidden:true, align : "center" },
			{ name : "codigoOsinergmin", width : 90, sortable : false, align : "center" },
			{ name : "nroRegistroHidrocarburo", width : 110, sortable : false, align : "center" },
			{ name : "nroPlaca", hidden:true, sortable : false, align : "left" },
			{ name : "actividadPadre", width : 190, sortable : false, align : "left" },
			{ name : "actividad", width : 190, sortable : false, align : "left" },
			{ name : "ruc", width : 80, sortable : false, align : "center" },
			{ name : "nombreUnidad", width : 260, sortable : false, align : "left" },
			{ name : "direccion", width : 280, sortable : false, align : "left" },
			{ name : "Ubigeo", width : 220, sortable : false, align : "center", formatter:"concatenarUbigeo" }
	    ];
	    // REQF-001 - BITMINDS - Fin
	    var nombreGrid="UnidadesSupervisadas";
	    var url = baseURL +path+"/findUnidadSupervisada";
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
            caption: "LISTADO DE UNIDADES OPERATIVAS",
            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "idUnidadSupervisada" },
            onSelectRow: function(rowid, status) {
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
            	fila = grid.getRowData(rowid);
            	$("#linkGenerarDocumento").attr("href", baseURL + 'pages/unidadSupervisada/descargarDocumento?idUnidadSupervisada=' + fila.idUnidadSupervisada + '&tipo=MO');
				$("#linkVerUnidadSupervisada").attr('onClick', "busquedaUnidadSupervisada.verUnidadSupervisada("+fila.idUnidadSupervisada+")");
	        	$("#linkEditarUnidadSupervisada").attr('onClick', "busquedaUnidadSupervisada.editarUnidadSupervisada("+fila.idUnidadSupervisada+")");
	                        
                if($('#divEnlaceTagConsultarUnidadSupervisada input').html()!=null){
                    $('#contextMenuUnidadSupervisada li a[value="CO-UNIDADOPERATIVA"]').html($('#divEnlaceTagConsultarUnidadSupervisada').html());
                } else {  
                    $('#contextMenuUnidadSupervisada li a[value="CO-UNIDADOPERATIVA"]').remove();
                }
                
                if($('#divEnlaceTagEditarUnidadSupervisada input').html()!=null){
                    $('#contextMenuUnidadSupervisada li a[value="MO-UNIDADOPERATIVA"]').html($('#divEnlaceTagEditarUnidadSupervisada').html());
                } else {  
                    $('#contextMenuUnidadSupervisada li a[value="MO-UNIDADOPERATIVA"]').remove();
                }
                if($("#contextMenuUnidadSupervisada a").length==0){
            		$('#contextMenuUnidadSupervisada').parent().css('opacity',0);
            	}
            },
            loadComplete: function(data){
            	$('#contextMenuUnidadSupervisada').parent().css('opacity',1);
            	$('#contextMenuUnidadSupervisada').parent().remove();
                $('#divContextMenuUnidadSupervisada').html("<ul id='contextMenuUnidadSupervisada'>"
                		+"<li><a id='linkVerUnidadSupervisada' value='CO-UNIDADOPERATIVA' data-icon='ui-icon-search' title='Consultar Unidad Operativa'>Consultar</a></li>"
            			+"<li><a id='linkEditarUnidadSupervisada' value='MO-UNIDADOPERATIVA' data-icon='ui-icon-pencil' title='Editar Unidad Operativa'>Editar</a></li>"
            			+ "<li><a id='linkGenerarDocumento'  target='_blank' data-icon='ui-icon-search' title='Descargar'>Ficha T&eacutecnica</a></li>"
                    + "</ul>");
                $('#contextMenuUnidadSupervisada').puicontextmenu({
                    target: $('#grid'+nombreGrid)
                });
                
                $(window).bind('resize', function() {
             	   $("#gridUnidadesSupervisadas").setGridWidth($(window).width()-40);             	   
             	}).trigger('resize');
                
                // REQF-007 - BITMINDS - Inicio
				if ($('#jqGridButtonDiv').length === 0) {
                    $('.ui-jqgrid-title').after('<div id="jqGridButtonDiv"><button id="btnExportResExcel" type="button" class="titlebutton ui-button ui-widget ui-state-default ui-corner-all '+
                        'ui-button-text-only" role="button">Exportar Resultado a Excel</button></div>');
                    $("#btnExportResExcel").click(function(){
                        busquedaUnidadSupervisada.abrirDialogExportarExcel();
                    });
				}
                // REQF-007 - BITMINDS - Fin
            }
        });
	}	

	function verUnidadSupervisada(idUnidadSupervisada){
		/* OSINE_SFS-598 - RSIS 04 - Inicio */
		$.redirect(baseURL+'pages/unidadSupervisada/componente', {idUnidad:idUnidadSupervisada, tipo:'CO'});
		//redir(baseURL+"pages/unidadSupervisada/detalle?unidadSupervisada="+idUnidadSupervisada);
		/* OSINE_SFS-598 - RSIS 04 - Fin */
	}	
	function editarUnidadSupervisada(idUnidadSupervisada){
		/* OSINE_SFS-598 - RSIS 04 - Inicio */
		$.redirect(baseURL+'pages/unidadSupervisada/componente', {idUnidad:idUnidadSupervisada, tipo:'MO'});
		//redir(baseURL+"pages/unidadSupervisada/editar?unidadSupervisada="+idUnidadSupervisada);
		/* OSINE_SFS-598 - RSIS 04 - Fin */		
	}
	
	function formularioBusqueda(){
		/*$("#txtFullDireccion").autocomplete({
	      source: baseURL +"pages/unidadSupervisada//findDireccionesUnidadAutocomplete",
//	      appendTo: "#dialogNuevoCertificado",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });
		$("#txtRazonSocialPropietario").autocomplete({
	      source: baseURL +"pages/unidadSupervisada//findRazonSocialPropietario",
//		      appendTo: "#dialogNuevoCertificado",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });*/
	}	
	function trazabilidad(){
		$("#btnTrazabilidad").click(function(){
			if(idUnidadSupervisada == -1){
				mensajeGrowl("error", "Error", "Debe seleccionar una Unidad Supervisada");
			}else{
				redir(baseURL+"pages/unidadSupervisada/trazabilidad?unidadSupervisada="+idUnidadSupervisada);
			}
		});		
	}	
	
	function obtenerUnidadSupervisada(rowd_id){
		idUnidadSupervisada = rowd_id;
	}
        	
	return {
		gridUnidadesSupervisadas: gridUnidadesSupervisadas,
		botonesLimpiar: botonesLimpiar,
		dialogBusquedaAvanzada: dialogBusquedaAvanzada,
		botonesBuscar: botonesBuscar,
		crearNuevaUnidadSupervisada : crearNuevaUnidadSupervisada,
		verUnidadSupervisada: verUnidadSupervisada,
		editarUnidadSupervisada: editarUnidadSupervisada,
		formularioBusqueda: formularioBusqueda,
		comboDepartamentos:comboDepartamentos,
		bacomboDepartamentos:bacomboDepartamentos,
		comboProvincias:comboProvincias,
		bacomboProvincias:bacomboProvincias,
		formularioBusqueda: formularioBusqueda,	
		trazabilidad:trazabilidad,
		obtenerUnidadSupervisada:obtenerUnidadSupervisada,
		filtrarCampos:filtrarCampos,
		filtrarCamposBusquedaAvanzada:filtrarCamposBusquedaAvanzada,
		// REQF-007 - BITMINDS - Inicio
        cmbSubSector:cmbSubSector,
        cmbActividad:cmbActividad,
        cmbAgenteInstalacion:cmbAgenteInstalacion,
        caProducto:caProducto,
        abrirDialogExportarExcel:abrirDialogExportarExcel
        // REQF-007 - BITMINDS - Fin
	};		
})();

/* OSINE_SFS-598 - RSIS 06 - Inicio */
jQuery.extend($.fn.fmatter, { 
	concatenarUbigeo: function(cellvalue, options, rowdata) {    	
		var html ="";
		if(rowdata.direccionUnidadsupervisada!=null){
			var departamento=rowdata.direccionUnidadsupervisada.departamento.nombre;
			var provincia=rowdata.direccionUnidadsupervisada.provincia.nombre;
			var distrito=rowdata.direccionUnidadsupervisada.distrito.nombre;
			if(departamento!=null){
				html=departamento;
				if(provincia!=null){
					html+=" - " + provincia;
					if(distrito!=null){
						html+=" - " + distrito;
					}
				}
			}
		}
		return html; 
    }
}); 
/* OSINE_SFS-598 - RSIS 06 - Fin */

$(function(){		
	busquedaUnidadSupervisada.gridUnidadesSupervisadas();
	busquedaUnidadSupervisada.botonesLimpiar();
	busquedaUnidadSupervisada.dialogBusquedaAvanzada();
	busquedaUnidadSupervisada.botonesBuscar();
	busquedaUnidadSupervisada.crearNuevaUnidadSupervisada(); 
	busquedaUnidadSupervisada.formularioBusqueda();		
	busquedaUnidadSupervisada.comboDepartamentos();
	busquedaUnidadSupervisada.bacomboDepartamentos();
	busquedaUnidadSupervisada.comboProvincias();
	busquedaUnidadSupervisada.bacomboProvincias();
	busquedaUnidadSupervisada.filtrarCampos();
	busquedaUnidadSupervisada.filtrarCamposBusquedaAvanzada();
    busquedaUnidadSupervisada.trazabilidad();
    // REQF-007 - BITMINDS - Inicio
    busquedaUnidadSupervisada.cmbSubSector(),
	busquedaUnidadSupervisada.cmbActividad(),
	busquedaUnidadSupervisada.cmbAgenteInstalacion(),
	busquedaUnidadSupervisada.caProducto();
    // REQF-007 - BITMINDS - Fin
});