var mantenimientoRHOs = ( function(){
	// Private variables / properties
	var path = "pages/unidadSupervisada/moduloDatosRho";
	
	var alphaOptions = {
	   allowNumeric  : false,
	   allowLatin    : true,
	   allowUpper    : true,
	   allowLower    : true,
	   allowCaseless : true,
	   allowOtherCharSets : false,
	   allowSpace    : true,
	   allow		  : 'Ñ'
	  };   
	
	  var numericOptions = {
		  allowMinus   : false,
	      allowThouSep : false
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
			  
	var listaDocumentosRHO = [];
//	var listaDocumentosRHO = [
//      {id:"1", nombreDocumento:"001 - SOLICITUD - Nro. s/n", tipoDocumento:"06/08/2013"}
//      {id:"2", nombreDocumento:"002 - INFORME DE SUPERVISION RH - Nro. 201300130406", tipoDocumento:"19/08/2013"},
//      {id:"3", nombreDocumento:"003 - RESOLUCION DE REGISTRO HIDROCARBUROS - Nro. s/n", tipoDocumento:"10/10/2013"}
//      {id:"4", nombreDocumento:"Documento 2014-01", tipoDocumento:"10/11/2013"}
//    ];
	// Public Methods
	function fieldsetRHOs(){
//		if(detalle == 1 && actividadConfiguracion.tipoActividad == "LOCAL"){
//			listaDocumentosRHO = [
//			                      {id:"1", nombreDocumento:"002 - SOLICITUD NRO DN", tipoDocumento:"22/04/2014"},
//			                      {id:"2", nombreDocumento:"003 - INFORME DE SUPERVISION RH - NRO 243250-074-2014", tipoDocumento:"24/04/2014"},
//			                      {id:"3", nombreDocumento:"004 - RESOLUCION REGISTRO HIDROCARBUROS - NRO 5531-2014", tipoDocumento:"24/04/2014"}
//			                    ];
//		}
		btnAgregarRHO();
		procesarGridRho();
//		procesarGridSuspensiones(-1);
	}
	function dialogDocumentosRHO(){
		gridDocumentosRHO();
		dialog("dialogDocumentosRHO", null, false, "dialogDetalle");
	}
	function dialogNuevoRho(){
		
		$("#new_txtNroRHO").alphanum(codigo);
		$("#new_txtNroExpediente").numeric(numericOptions);
		
		calendar("new_dtpFechaAprobacionRHO");
		calendar("new_dtpFechaEmisionRHO");
		calendar("new_dtpFechaInicioSuspensionRHO");
		calendar("new_dtpFechaFinSuspensionRHO");
		comboboxMaestroColumna('new_cboEstadoRHO', baseURL + path + "/findEstadosRHO");
		btnCrearRHO();
		btnCerrarDlgNuevo();
		dialog('dialogNuevoRho', null, false, 'dialogNuevo');
		$('#dialogNuevoRho').on("dialogopen", function(event, ui) {
			$('#new_cboEstadoRHO').val('');
			$("#new_txtNroExpediente").val('');
			$("#new_txtNroRHO").val('');
        	$("#new_dtpFechaAprobacionRHO").val('');
        	$("#new_dtpFechaEmisionRHO").val('');
        	$("#new_dtpFechaInicioSuspensionRHO").val('');
        	$("#new_dtpFechaFinSuspensionRHO").val('');
		});
	}
	function dialogConfirmacionNuevoRho(){
		btnConfirmacionNuevoSi();
		btnConfirmacionNuevoNo();
		dialog('dialogConfirmacionNuevoRho', null, false, 'dialogConfirmacion');
	}
	function dialogVerRho(){
		btnCerrarDlgDetalle();
		dialog('dialogVerRho', null, false, 'dialogDetalle');
	}
	function dialogEditarRho(){
		
		$("#edt_txtNroRHO").alphanum(codigo);
		$("#edt_txtNroExpediente").numeric(numericOptions);
		
		calendar("edt_dtpFechaAprobacionRHO");
		calendar("edt_dtpFechaEmisionRHO");
		calendar("edt_dtpFechaInicioSuspensionRHO");
		calendar("edt_dtpFechaFinSuspensionRHO");
		comboboxMaestroColumna('edt_cmbEstadosRHO', baseURL + path + "/findEstadosRHO");
		btnEditarRHO();
		btnCerrarDlgEditar();
		dialog('dialogEditarRho', null, false, 'dialogEditar');
	}
	function dialogConfirmacionEditarRho(){
		btnConfirmacionEditarSi();
		btnConfirmacionEditarNo();
		dialog('dialogConfirmacionEditarRho', null, false, 'dialogConfirmacion');
	}
	function verRho(idRegistroHidrocarburo){
		$.getJSON(baseURL + path + "/findRegistroHidrocarburo", {
			idRegistroHidrocarburo : idRegistroHidrocarburo,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#det_txtNroRHO').val(data.registroHidrocarburo.numeroRegistroHidrocarburo);
				if(data.registroHidrocarburo.fechaAprobacion != null){
					$('#det_dtpFechaAprobacionRHO').val(fecha(data.registroHidrocarburo.fechaAprobacion));	
				}
				if(data.registroHidrocarburo.fechaEmision != null){
					$('#det_dtpFechaEmisionRHO').val(fecha(data.registroHidrocarburo.fechaEmision));	
				}
				$('#det_txtNroExpediente').val(data.registroHidrocarburo.numeroExpediente);
				$('#det_txtDescripcionEstadoRHO').val(data.registroHidrocarburo.estadoProcesoDescripcion);
				$('#det_txtNroExpediente').val(data.registroHidrocarburo.nroExpedienteSiged);
				$('#dialogVerRho').dialog('open');
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	function editarRho(idRegistroHidrocarburo){
		$.getJSON(baseURL + path + "/findRegistroHidrocarburo", {
			idRegistroHidrocarburo : idRegistroHidrocarburo,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#edt_txtIdRegistroHidrocarburo').val(idRegistroHidrocarburo);
				$('#det_txtDescripcionEstadoRHO').val(data.registroHidrocarburo.estadoProcesoDescripcion);
				$('#edt_txtNroRHO').val(data.registroHidrocarburo.numeroRegistroHidrocarburo);
				$('#edt_dtpFechaAprobacionRHO').val(fecha(data.registroHidrocarburo.fechaAprobacion));
				$('#edt_dtpFechaEmisionRHO').val(fecha(data.registroHidrocarburo.fechaEmision));
				$('#edt_txtNroExpediente').val(data.registroHidrocarburo.numeroExpediente);
				$('#edt_dtpFechaInicioSuspensionRHO').val(fecha(data.registroHidrocarburo.fechaInicioSuspencion));
				$('#edt_dtpFechaFinSuspensionRHO').val(fecha(data.registroHidrocarburo.fechaFinSuspencion));
				$('#edt_cmbEstadosRHO').val(data.registroHidrocarburo.idEstadoProceso);
				$('#edt_txtNroExpediente').val(data.registroHidrocarburo.nroExpedienteSiged);
				$('#edt_txtEstado').val(data.registroHidrocarburo.estado);
//				if (data.registroHidrocarburo.estado=='1'){
//					$('#edt_chkRHOActivo').attr("checked",true);
//				}else{
//					$('#edt_chkRHOActivo').attr("checked",false);
//				}
				$('#dialogEditarRho').dialog('open');
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	
	function eliminarRho(idRegistroHidrocarburo){
		$.getJSON(baseURL + path + "/eliminarRegistroHidrocarburo", {
			idRegistroHidrocarburo : idRegistroHidrocarburo,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("info","Registro eliminado correctamente","");
				$("#gridRho").trigger("reloadGrid");
			} else {
				mensajeGrowl("error", "Error", "No se pudo eliminar los datos Correctamente");
			}
		});
	}
	
	function verDocumentosRHO(nroExpediente){
		$.getJSON(baseURL + path + "/serivicioSiged",  
		{
			nroExpediente : nroExpediente,
			ajax : 'true'
		}
		, function(data) {
			if(data.resultado==0){//ok
				listaDocumentosRHO = data.lista;
				if(data.lista.length>0){
					gridRefrescarDocumentosRHO();
					$('#dialogDocumentosRHO').dialog('open');
				}else{
					mensajeGrowl("info", "Sin documentos", "El expediente no tiene documentos asociados");
				}				
			}else{
				mensajeGrowl("error", "Error", data.mensaje);
			}			
		});
	}
	
	function gridDocumentosRHO(){
		var colNames = ['Id','Nombre Documento','Fecha ingreso SIGED','Ver Documento'];
		var colModel = [
	        {name:"idDocumento", width:50, sortable:false, hidden:true, align:"left"},
			{name:"nombreDocumento", width : 200, sortable : false, hidden:false, align:"left"},
			{name:"tipoDocumento", width:200, sortable:false, hidden:false, align:"left"},
			{name:'idDocumento', width:100, fixed:true, sortable:false, resize:false, align:"center", 
        		formatter:function(idDocumento){
        			return "<button type='button' class='btnSimple' title='Descargar' onclick='mantenimientoRHOs.descargar("+idDocumento+")'>" +
        					"<i class='icon-search'></i></button>";}}
		];
		var grid = jqgridLocal("gridDocumentosRHO", true, 5, colNames, colModel, listaDocumentosRHO, null, "");
	}
	
	function descargar(idDoc){			
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloDatosDocumento/descargarArchivo", {
	    	idDocumento : idDoc,
			ajax : 'true'
		}, function(data) {
			if (data.resultado == 0) {	
				if(data.cantidad==1){
					$.download(data.rutaArchivo, {}, "get");
				}else{
					listaArchivosDocumento = data.listaArchivos;
					gridRefrescarArchivosDocumento();
					$('#dialogArchivosDocumento').dialog('open');
				}							
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	
	function gridRefrescarDocumentosRHO(){		
		$("#gridDocumentosRHO").jqGrid('setGridParam',{data: listaDocumentosRHO});
		$("#gridDocumentosRHO").trigger("reloadGrid");
	}
	
	// Private Methods
	function btnAgregarRHO(){
		$('#btnMostrarNuevaRho').click(function() {  
	    	$('#dialogNuevoRho').dialog('open');
	    });
	}
	function dialogIniciarSuspension(){
		calendar("dsrho_dtpFechaInicioSuspensionRHO");
		dialog("dialogIniciarSuspension", null, false, "dialogEditar");			
		$("#dialogIniciarSuspension").on( "dialogopen", function( event, ui ) {			
			$('#dsrho_dtpFechaInicioSuspensionRHO').removeAttr("disabled");
		} );
		$( "#dialogIniciarSuspension" ).on( "dialogclose", function( event, ui ) {
			$('#dsrho_dtpFechaInicioSuspensionRHO').attr("disabled","disabled");
		} );
		$("#btnIniciarSuspension").click(function(){
			$.post(baseURL  + path + "/iniciarSuspension", $("#disFormIniciarSuspension").serialize(), function(data) {
				if (data.resultado === 0) {													
					$("#dialogIniciarSuspension").dialog("close");
					mensajeGrowl("success", "Suspención de Registro de Hidrocarburos ingresado correctamente", "");
					var id = $("#disIdRegistroHidrocarburo").val();
					procesarGridSuspensiones(id);
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});
		});
		$("#btnCancelarInicioSuspension").click(function(){
			$("#dialogIniciarSuspension").dialog("close");
		});
	}
	function dialogFinalizarSuspension(){
		calendar("dsrho_dtpFechaFinSuspensionRHO");
		dialog("dialogFinalizarSuspension", null, false, "dialogEditar");
		$( "#dialogFinalizarSuspension" ).on( "dialogopen", function( event, ui ) {			
			$('#dsrho_dtpFechaFinSuspensionRHO').removeAttr("disabled");
		} );
		$( "#dialogFinalizarSuspension" ).on( "dialogclose", function( event, ui ) {
			$('#dsrho_dtpFechaFinSuspensionRHO').attr("disabled","disabled");
		} );
		$("#btnFinalizarSuspension").click(function(){
			$.post(baseURL  + path + "/finalizarSuspension", $("#disFormFinalizarSuspension").serialize(), function(data) {
				if (data.resultado === 0) {
					$("#dialogFinalizarSuspension").dialog("close");
					mensajeGrowl("success", "Suspención de Registro de Hidrocarburos ingresado correctamente", "");
					var id = $("#dfsIdRegistroHidrocaburo").val();
					procesarGridSuspensiones(id);
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});
		});
		$("#btnCancelarFinSuspension").click(function(){
			$("#dialogFinalizarSuspension").dialog("close");
		});
	}
	function iniciarSuspencion(index){
		$("#dsrho_dtpFechaInicioSuspensionRHO").val("");
		$("#dsrho_comentario").val("");	
		$("#dsrho_comentario").focus();
		$("#dialogIniciarSuspension").dialog("open");				
		//limpiar
		$("#dsrho_dtpFechaInicioSuspensionRHO").val("");
		$("#dsrho_comentario").val("");
//		$("#dsrho_dtpFechaInicioSuspensionRHO").datepicker("hide");	
	}
	function finalizarSuspension(index){
		$("#dsrho_dtpFechaFinSuspensionRHO").val("");
		$("#dsrho_comentario").val("");	
		$("#dsrho_comentario").focus();
		$("#dialogFinalizarSuspension").dialog("open");
		$("#dsrho_dtpFechaFinSuspensionRHO").val("");
		$("#dsrho_comentario2").val("");
	}	
	function procesarGridRho(){
		var colNames = ['ID','Nro Registro de Hidrocarburos','IdEstado','Estado','Fecha Emisión','Fecha Firma','Nro Expediente SIGED','Documento(s) del Expediente SIGED'];
		var colModel = [
		    {name:"idRegistroHidrocarburo", width:50, sortable:false, hidden:true, align:"center"},            
		    {name:"numeroRegistroHidrocarburo", width:150, sortable:false, hidden:false, align:"center"},
		    {name:"idEstadoProceso", width:20, sortable:false, hidden:true, align : "center"},
		 	{name:"estadoProcesoDescripcion", width:90, sortable:false,	 hidden:false, align : "center"},
		 	{name:"fechaEmision", width:80, sortable:false, hidden:false, align:"center", formatter:fecha},
		 	{name:"fechaAprobacion", width:80, sortable:false, hidden:false, align:"center", formatter:fecha},
		    {name:"nroExpedienteSiged", width:90, sortable:false, hidden:false, align:"center"},    
	  	    {name:'idRegistroHidrocarburo', width:200, fixed:true, sortable:false, resize:false, align:"center", 
        		formatter:function(nroExpedienteSiged){
        			return "<button type='button' class='btnSimple' title='Ver' onclick='mantenimientoRHOs.verDocumentosRHO("+nroExpedienteSiged+")'>" +
        					"<i class='icon-search'></i></button>";}}
	  	];
		var url = baseURL + path + "/findRegistrosHidrocarburo";
		var grid = jqgridRemote("gridRho", false, null, colNames, colModel, url, null, "idRegistroHidrocarburo", "", null);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){			
				fila = grid.getRowData(rowid);
//				 	alert(fila.idEstadoProceso);
				 
	        	$("#linkVerRho").attr('onClick', "mantenimientoRHOs.verRho("+rowid+")");
	        	$('#linkEditarRho').attr('onClick', "mantenimientoRHOs.editarRho("+rowid+")");
	        	$('#linkEliminarRho').attr('onClick', "mantenimientoRHOs.eliminarRho("+rowid+")");
	        	$('#linkVerDocumentos').attr('onClick', "mantenimientoRHOs.verDocumentosRHO("+fila.nroExpedienteSiged+")");
	        	
	        	$data = { idRegistroHidrocarburo : rowid };
	        	$.get(baseURL  + path + "/getRegistroSuspencionConfiguracion", $data, function(data) {
					if (data.resultado === 0) {
						var menuInicioSuspencion = false;
						
						if(data.resgistroSuspencion == null){
							menuInicioSuspencion = true;
						}else if(data.resgistroSuspencion.accion == 'FIN SUSPENCION' ){
							menuInicioSuspencion = true;
						}else {
							menuInicioSuspencion = false;
						}
			        	if(menuInicioSuspencion){
			        		$("#disIdRegistroHidrocarburo").val(rowid);
			        		$('#linkSuspencion .ui-menuitem-text').html("Iniciar Suspensión");	        		
			        		$('#linkSuspencion').attr('title', "Iniciar Suspensión");
			        		$('#linkSuspencion').attr('onClick', "mantenimientoRHOs.iniciarSuspencion("+rowid+")");
			        	}else{
			        		$("#dfsIdRegistroHidrocaburo").val(rowid);
			        		$('#linkSuspencion .ui-menuitem-text').html("Finalizar Suspensión");
			        		$('#linkSuspencion').attr('title', "Finalizar Suspensión");
			        		$('#linkSuspencion').attr('onClick', "mantenimientoRHOs.finalizarSuspension("+rowid+")");
			        	}
			        	//////////////////////////////////////////////
//			        	alert(fila.estadoProceso.idMaestroColumna);
			        	if(fila.idEstadoProceso == "226"){// Estado Suspendido
			        		menuInicioSuspencion = true;
			        		$("#linkSuspencion").show();
			        	}else if(fila.idEstadoProceso == "227"){// Estado Cancelado 
			        		$("#linkSuspencion").hide();
			        	}else if(fila.idEstadoProceso == "228"){// Estado Registro Vigente 
			        		$("#linkSuspencion").hide();
			        	}
			        	
					} else {
						mensajeGrowl("error", "Error", data.mensaje);
					}
				});
	        	
	        	       		        	
			} } );
		
		grid.jqGrid('setGridParam', 
		{ 
			onSelectRow : function(rowid, status) {
				procesarGridSuspensiones(rowid);
	        }			
		});	
		$('#contextMenuRho').puicontextmenu({  
	    	   target:$('#gridRho')  
	    });
	}
	
	function procesarGridSuspensiones(idRegistroHidrocarburo){
		$("#containerGridSuspensionesRHO").empty();
		$("#containerGridSuspensionesRHO").append('<span style="font-weight: bold; font-size: 1.1em;">Histórico de Suspensiones</span>');
		$("#containerGridSuspensionesRHO").append("<table id='gridSuspensionesRHO' style='width: 1025px;'></table>");

		var colNames = ['ID','Realizó','Fecha','Comentario'];
		
		var colModel = [
		    		    {name:"idRegistroSuspension", width : 30, sortable : false, hidden:true, align:"center"},
		    			{name:"accion", width : 80, sortable : false, hidden:false, align:"center"},
		    			{name:"fechaRealizacion", width : 60, sortable : false, hidden:false, align:"center", formatter:fecha},
		    			{name:"observacion", width:400, sortable:false, hidden:false, align:"left"}
		    		];
		
		var url = baseURL + path + "/findSuspensiones?idRegistroHidrocarburo="+idRegistroHidrocarburo;
		var gridSuspencion = jqgridRemote("gridSuspensionesRHO", false, null, colNames, colModel, url, null, "idRegistroSuspension", "", mostrarSuspenciones);
		
		$("#gridDocumentosExpediente").trigger("reloadGrid");
	}
	
	function mostrarSuspenciones(data){
		if(data.total==0){
			$("#containerGridSuspensionesRHO").hide();
		}else{
			$("#containerGridSuspensionesRHO").show();
		}
	}
	
	function btnCrearRHO(){
		$('#btnCrearRho').click(function() {
			var validar = $("#formNuevoRho").validateAllForm("#divMensajeValidacionRho");
			if(validar){
				mostrarDialogConfirmacionRegistroHidrocarburos('dialogConfirmacionNuevoRho','¿Esta seguro de guardar el Registro de Hidrocarburos?');
			}
		});
	}
	
	function btnCerrarDlgNuevo(){
		$("#btnCerrarNuevoRho").click(function(){
			$('#dialogNuevoRho').dialog("close");
		});
	}
	
	function btnConfirmacionNuevoSi(){
		$('#btnConfirmacionNuevoRhoSi').click(function(){
			$("#dialogConfirmacionNuevoRho").dialog("close");	
			$.get(baseURL  + path + "/crearRegistroHidrocarburo", $("#formNuevoRho").serialize(), function(data) {
				if (data.resultado === 0) {
					$("#dialogNuevoRho").dialog("close");
					mensajeGrowl("success", "Registro de Hidrocarburos ingresado correctamente", "");
					$("#gridRho").trigger("reloadGrid");
					
					////////////////////////////////////
					$("#containerGridSuspensionesRHO").hide();
//					$("#gridExpedientes").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionNuevoNo(){
		$('#btnConfirmacionNuevoRhoNo').click(function(){
			$("#dialogConfirmacionNuevoRho").dialog("close");
		});
	}
	function btnCerrarDlgDetalle(){
		$("#btnCerrarVerRho").click(function(){
			$('#dialogVerRho').dialog("close");
		});
	}
	function btnEditarRHO(){
		$('#btnEditarRho').click(function() {
			var validar = $("#formEditarRho").validateAllForm("#divEdtMensajeValidacionRho");
			if(validar){
				mostrarDialogConfirmacionRegistroHidrocarburos('dialogConfirmacionEditarRho','¿Esta seguro de guardar el Registro de Hidrocarburos?');
			}
		});
	}
	function btnCerrarDlgEditar(){
		$("#btnCancelatEditarRho").click(function(){
			$('#dialogEditarRho').dialog("close");
		});
	}
	function btnConfirmacionEditarSi(){
		$('#btnConfirmacionEditarRhoSi').click(function(){
			$("#dialogConfirmacionEditarRho").dialog("close");
//			if($("#edt_chkRHOActivo").is(':checked')){
//				$('#edt_txtEstado').val('1');	
//			}else{
//				$('#edt_txtEstado').val('0');
//			}
			$.get(baseURL  + path + "/editarRegistroHidrocarburo", $("#formEditarRho").serialize(), function(data) {
				if (data.resultado === 0) {
					$("#dialogEditarRho").dialog("close");
					mensajeGrowl("success", "Registro de Hidrocarburos ingresado correctamente", "");
					$("#gridRho").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionEditarNo(){
		$('#btnConfirmacionEditarRhoNo').click(function(){
			$("#dialogConfirmacionEditarRho").dialog("close");
		});
	}
	// Public API
	return {
		fieldsetRHOs:fieldsetRHOs,
		dialogDocumentosRHO:dialogDocumentosRHO,
		dialogNuevoRho:dialogNuevoRho,
		dialogConfirmacionNuevoRho:dialogConfirmacionNuevoRho,
		dialogVerRho:dialogVerRho,
		dialogEditarRho:dialogEditarRho,
		dialogConfirmacionEditarRho:dialogConfirmacionEditarRho,
		verRho:verRho,
		editarRho:editarRho,
		eliminarRho:eliminarRho,
		verDocumentosRHO:verDocumentosRHO,
		iniciarSuspencion: iniciarSuspencion,
		finalizarSuspension: finalizarSuspension,
		dialogIniciarSuspension: dialogIniciarSuspension,
		dialogFinalizarSuspension: dialogFinalizarSuspension,
		descargar:descargar
	};
})();

$(function(){
	mantenimientoRHOs.fieldsetRHOs();
	mantenimientoRHOs.dialogDocumentosRHO();
	mantenimientoRHOs.dialogIniciarSuspension();
	mantenimientoRHOs.dialogFinalizarSuspension();
	mantenimientoRHOs.dialogNuevoRho();
	mantenimientoRHOs.dialogConfirmacionNuevoRho();
	mantenimientoRHOs.dialogVerRho();
	mantenimientoRHOs.dialogEditarRho();
	mantenimientoRHOs.dialogConfirmacionEditarRho();
});

function mostrarDialogConfirmacionRegistroHidrocarburos(idDialog,mensajeDialog){
	$("#"+idDialog+" #mensaje").html(mensajeDialog);
	$("#"+idDialog).dialog("open");	
}

