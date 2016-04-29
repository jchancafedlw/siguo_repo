var mantenimientoExpedientes = ( function(){
	// Private variables / properties
	var listaArchivosDocumento = [];
	var listaDocumentosExpediente = [];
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
	// Public Methods
	function fieldsetExpedientes(){
		$("#new_txtNumeroExpediente").alphanum(codigo);
		$("#edt_txtNumeroExpediente").alphanum(codigo);
		btnAgregarExpediente();
		procesarGridExpediente();
	}
	function dialogDocumentosExpediente(){		
		gridDocumentosExpediente();
		dialog("dialogDocumentosExpediente", null, false, "dialogDetalle");
	}
	function dialogArchivosDocumento(){
		gridArchivosExpediente();
		dialog("dialogArchivosDocumento", null, false, "dialogDetalle");
	}
	function dialogNuevoExpediente(){
		aucProcesoExpediente('new_aucProcesoExpediente','dialogNuevoExpediente','new');
		calendar('new_dtpFechaIngresoExpediente');
		btnCrearExpediente();
		btnCerrarDlgNuevo();
		dialog('dialogNuevoExpediente', null, false, 'dialogNuevo');
		$('#dialogNuevoExpediente').on("dialogopen", function(event, ui) {
			$("#new_txtProcesoDescripcion").val('');
        	$("#new_txtNumeroExpediente").val('');
        	$("#new_cmbProcesos").val('');
        	$("#new_dtpFechaIngresoExpediente").val('');
		});
	}
	function dialogConfirmacionNuevoExpediente(){
		btnConfirmacionNuevoSi();
		btnConfirmacionNuevoNo();
		dialog('dialogConfirmacionNuevoExpediente', null, false, 'dialogConfirmacion');
	}
	function dialogVerExpediente(){
		btnCerrarDlgDetalle();
		dialog('dialogVerExpediente', null, false, 'dialogDetalle');
	}
	function dialogEditarExpediente(){
//		comboboxMaestroColumna('edt_cmbProcesos', baseURL + "/pages/unidadSupervisada/findProcesosExpediente");
		aucProcesoExpediente('edt_aucProcesoExpediente','dialogEditarExpediente','edt');
		calendar('edt_dtpFechaIngresoExpediente');
		btnEditarExpediente();
		btnCerrarDlgEditar();
		dialog('dialogEditarExpediente', null, false, 'dialogEditar');
	}
	function dialogConfirmacionEditarExpediente(){
		btnConfirmacionEditarSi();
		btnConfirmacionEditarNo();
		dialog('dialogConfirmacionEditarExpediente', null, false, 'dialogConfirmacion');
	}
	function verExpediente(index){		
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloDatosDocumento/findExpediente", {
			index : index,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#det_txtNumeroExpediente').val(data.expediente.numero);							
				if(data.expediente.proceso != null)
					$('#det_txtProcesoDescripcion').val(data.expediente.proceso.descripcion);
				else
					$('#det_txtProcesoDescripcion').val("");
				$('#det_dtpFechaIngresoExpediente').val(fecha(data.expediente.fechaIngreso));				
				$('#dialogVerExpediente').dialog('open');
			} else {
//				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	function editarExpediente(index){
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloDatosDocumento/findExpediente", {
			index : index,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#edt_txtIdExpediente').val(data.expediente.idDocuUnidadSup);
				$('#edt_txtIndexExpediente').val(index);
				$('#edt_txtNumeroExpediente').val(data.expediente.numero);							
				if(data.expediente.proceso != null){
					$('#edt_aucProcesoExpediente').val(data.expediente.proceso.descripcion);
					$("#edt_aucProcesoExpedienteId").val(data.expediente.proceso.idMaestroColumna);
				}else{
					$('#edt_aucProcesoExpediente').val("");
					$("#edt_aucProcesoExpedienteId").val("");
				}
				$('#edt_dtpFechaIngresoExpediente').val(fecha(data.expediente.fechaIngreso));			
				$('#dialogEditarExpediente').dialog('open');
//				mensajeGrowl("success", "Poliza ingresada correctamente", "");
			} else {
//				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	
	function eliminarExpediente(index){
		$("#dcee_idExpediente").val(index);
		$('#dialogConfirmacionEliminarExpediente').dialog('open');
	}
	function verDocumentosExpediente(index){	
		$("#mddde_index_expediente").val(index);
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloDatosDocumento/serivicioSiged",  
		{
	    	index : index,
			ajax : 'true'
		}
		, function(data) {
			if(data.resultado==0){//ok
				listaDocumentosExpediente = data.lista;
				if(data.lista.length>0){
					gridRefrescarDocumentosExpediente();
					$('#dialogDocumentosExpediente').dialog('open');
				}else{
					mensajeGrowl("info", "Sin documentos", "El expediente no tiene documentos asociados");
				}				
			}else{
				mensajeGrowl("error", "Error", data.mensaje);
			}			
		});
	}
	// Private Methods
	function aucProcesoExpediente(idInputText,idDialog, prefix){		
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloDatosDocumento/findProcesosExpediente", null, function(data) {
			var source = [];			
			if (data.resultado == 0) {
				source = data.lista;
				$("#"+idInputText).autocomplete({
				    source: source,
				    appendTo: "#"+idDialog,
				    minLength: 1,
				    select: function( event, ui ) {
					    	  if(ui.item){
					    		  $("#"+prefix+"_aucProcesoExpedienteId").val(ui.item.idMaestroColumna);					    		  				    		 
					    	  }
						    },
				    change: function(event,ui){
					    	  $(this).val((ui.item ? ui.item.label : ""));
					    	  if(ui.item){
					    		  $("#"+prefix+"_aucProcesoExpedienteId").val(ui.item.idMaestroColumna);
					    	  }else{
					    		  $("#"+prefix+"_aucProcesoExpedienteId").val("");
					    	  }
				    		}	
				}).data("ui-autocomplete")._renderItem = function( ul, item ) {					
					return $( "<li>" )
					.append( "<a>" + item.label + "</a>" )
					.appendTo( ul );
				};	
			}else{
				alert("error al carga fuente aucProcesoExpediente");
			}
		});
		
	}
	function btnAgregarExpediente(){
		$('#btnMostrarNuevaExpediente').click(function() {
			$("#new_txtNumeroExpediente").val("");
			$("#new_dtpFechaIngresoExpediente").val("");
			$("#new_aucProcesoExpedienteId").val("");
			$("#new_aucProcesoExpediente").val("");
	    	$('#dialogNuevoExpediente').dialog('open');
	    });
	}
	function procesarGridExpediente(){
		var colNames = ['index','Nro Expediente SIGED','Fecha Registro SIGED ','Proceso','Documento(s) del Expediente SIGED'];
		var colModel = [
		    {name:"index", width:130, sortable:false, hidden:true, align:"center"},            
            {name:"numero", width:130, sortable:false, hidden:false, align:"center"},
	        {name:"fechaIngreso", width:90, sortable:false, hidden:false, align:"center", formatter:fecha},
	        {name:"proceso.descripcion", width:150, sortable:false, hidden:false, align:"center"},
//	  	  	{name:"activo", width:100, sortable:false, hidden:true, align:"center"},
	  	  	{name:'idDocuUnidadSup', width:250, fixed:true, sortable:false, resize:false, align:"center", 
        		formatter:function(id, options, row){
        			return "<button type='button' class='btnSimple' title='Ver' onclick='mantenimientoExpedientes.verDocumentosExpediente("+row.index+")'>" +
        					"<i class='icon-search'></i></button>";}}
	  	];
		var url = baseURL + "pages/unidadSupervisada/moduloDatosDocumento/findExpedientes";
		var grid = jqgridRemote("gridExpedientes", false, null, colNames, colModel, url, null, "index", "", null);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){ 
				var page = grid.getGridParam('page');
	        	var rows = grid.getGridParam('rowNum');
	        	var index = ((page-1)*rows) + iRow - 1;
	        	$("#linkVerExpediente").attr('onClick', "mantenimientoExpedientes.verExpediente("+index+")");
	        	$('#linkEditarExpediente').attr('onClick', "mantenimientoExpedientes.editarExpediente("+index+")");
	        	$('#linkEliminarExpediente').attr('onClick', "mantenimientoExpedientes.eliminarExpediente("+index+")");
	        	$('#linkVerDocumentosExpediente').attr('onClick', "mantenimientoExpedientes.verDocumentosExpediente("+index+")"); 
			} } );
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}
		        } 
			} 
		);
		$('#contextMenuExpedientes').puicontextmenu({  
	    	   target:$('#gridExpedientes')  
	    });
	}
	function gridDocumentosExpediente(){		
		var colNames = ['Id','Nombre Documento','Fecha ingreso SIGED','Ver Documento'];
		var colModel = [
	        {name:"idDocumento", width:50, sortable:false, hidden:true, align:"left"},
			{name:"descripcionVisualDocumento", width : 300, sortable : false, hidden:false, align:"left"},
			{name:"fechaCrecion", width:200, sortable:false, hidden:false, align:"center", formatter:fecha},
			{name:'idDocumento', width:100, fixed:true, sortable:false, resize:false, align:"center", 
        		formatter:function(id){
        			return "<button type='button' class='btnSimple' title='Descargar' onclick='mantenimientoExpedientes.descargar("+id+")'>" +
        					"<i class='icon-search'></i></button>";}}
		];
		var grid = jqgridLocal("gridDocumentosExpediente", true, 5, colNames, colModel, listaDocumentosExpediente, null, "");
	}	
	function gridArchivosExpediente(){
		var colNames = ['Id','Nombre Archivo','Fecha creación','Ver Archivo'];
		var colModel = [
	        {name:"idArchivo", width:50, sortable:false, hidden:true, align:"left"},
			{name:"nombre", width : 300, sortable : false, hidden:false, align:"left"},
			{name:"fechaCreacion", width:200, sortable:false, hidden:false, align:"center", formatter:fecha},
			{name:'idArchivo', width:100, fixed:true, sortable:false, resize:false, align:"center", 
        		formatter:function(id, options, row){        			
        			return "<button type='button' class='btnSimple' title='Descargar' onclick='mantenimientoExpedientes.descargarSimple(\""+row.rutaDescarga+"\")'>" +
        					"<i class='icon-search'></i></button>";}}
		];
		var grid = jqgridLocal("gridArchivosDocumento", true, 5, colNames, colModel, listaDocumentosExpediente, "idArchivo", "");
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
	
	function descargarSimple(rutaDescarga){
		$.download(rutaDescarga, {}, "get");
	}
	
	function gridRefrescarDocumentosExpediente(){		
		$("#gridDocumentosExpediente").jqGrid('setGridParam',{data: listaDocumentosExpediente});
		$("#gridDocumentosExpediente").trigger("reloadGrid");
	}
	function gridRefrescarArchivosDocumento(){		
		$("#gridArchivosDocumento").jqGrid('setGridParam',{data: listaArchivosDocumento});
		$("#gridArchivosDocumento").trigger("reloadGrid");
	}
	function btnCrearExpediente(){
		$('#btnCrearExpediente').click(function() {			
			var validar = $('#formNuevoExpediente').validateAllForm("#divMensajeValidacionExpediente");
			if (validar){
				//validamos numero de expediente
//				var rutaValidar = $("#formNuevoExpediente .rutaNuevoExpediente").val()+$("#new_txtNumeroExpediente").val();
//				alert("rutaValidar: "+rutaValidar);
//				$.get(rutaValidar, function(data) {
//					alert(data);
//				}).fail(function() {
//					alert("error");
//				});
				mostrarDialogConfirmacionDocumentos('dialogConfirmacionNuevoExpediente','¿Esta seguro de guardar el expediente?');
				
			}
		});
	}
	function btnCerrarDlgNuevo(){
		$('#btnCerrarNuevoExpediente').click(function() { 
			$('#dialogNuevoExpediente').dialog('close');
	    });
	}
	function btnConfirmacionNuevoSi(){
		$('#btnConfirmacionNuevoExpedienteSi').click(function(){
			$("#dialogConfirmacionNuevoExpediente").dialog("close");
//			$("#new_txtProcesoDescripcion").val($("#new_cmbProcesos :selected").text());
			$.get(baseURL  + "pages/unidadSupervisada/moduloDatosDocumento/crearExpediente", $("#formNuevoExpediente").serialize(), function(data) {
				if (data.resultado == 0) {
					$('#dialogNuevoExpediente').dialog('close');
					mensajeGrowl("success", "Expediente ingresado correctamente", "");
					$("#gridExpedientes").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionNuevoNo(){
		$('#btnConfirmacionNuevoExpedienteNo').click(function(){
			$("#dialogConfirmacionNuevoExpediente").dialog("close");
		});
	}
	function btnCerrarDlgDetalle(){
		$('#btnCerrarVerExpediente').click(function() { 
			$('#dialogVerExpediente').dialog('close');
	    });
	}
	function btnEditarExpediente(){
		$('#btnEditarExpediente').click(function() {
			var validar = $('#formEditarExpediente').validateAllForm("#divMensajeValidacionExpedienteEditar");
			if (validar){
				mostrarDialogConfirmacionDocumentos('dialogConfirmacionEditarExpediente','¿Esta seguro de guardar el expediente?');
			}
		});
	}
	function btnCerrarDlgEditar(){
		$('#btnCerrarEditarExpediente').click(function() { 
			$('#dialogEditarExpediente').dialog('close');
	    });
	}
	function btnConfirmacionEditarSi(){
		$('#btnConfirmacionEditarExpedienteSi').click(function(){
			$("#dialogConfirmacionEditarExpediente").dialog("close");
			$("#edt_txtProcesoDescripcion").val($("#edt_cmbProcesos :selected").text());
			$.get(baseURL  + "pages/unidadSupervisada/moduloDatosDocumento/editarExpediente", $("#formEditarExpediente").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogEditarExpediente').dialog('close');
					mensajeGrowl("success", "Expediente editado correctamente", "");
					$("#gridExpedientes").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionEditarNo(){
		$('#btnConfirmacionEditarExpedienteNo').click(function(){
			$("#dialogConfirmacionEditarExpediente").dialog("close");
		});
	}
	function validarExpediente(prefijo){
		var nroExpediente =$("#"+prefijo+"txtNumeroExpediente").val();
		var idProcesoExpediente = $("#"+prefijo+"cmbProcesos").val();
		var fecIngresoExpediente = $("#"+prefijo+"dtpFechaIngresoExpediente").datepicker("getDate");
		
		if (nroExpediente == ""){
			return "Debe ingresar un numero de expediente";
		}
		if (idProcesoExpediente == ""){
			return "Debe seleccionar un proceso";
		}
		if (fecIngresoExpediente == null){
			return "Debe seleccionar una fecha de ingreso";
		}
		return "";
	}
	
	function dialogEliminarExpediente(){
		$('#dialogConfirmacionEliminarExpediente').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
		$('#dialogConfirmacionEliminarExpediente .btnConfirmacionSi').click(function(){			
			$("#dialogConfirmacionEliminarExpediente").dialog("close");			
			$data = {indice: $("#dialogConfirmacionEliminarExpediente #dcee_idExpediente").val()};
			$.post(baseURL + "pages/unidadSupervisada/moduloDatosDocumento/eliminarExpediente", $data, function(data) {
				if (data.resultado == 0) {
					mensajeGrowl("info", "Registro eliminado correctamente", "");
					$("#gridExpedientes").trigger("reloadGrid");					
				} else {
					mensajeGrowl("error", "Error", "error");
				}				
			}); 										
		});
		$('#dialogConfirmacionEliminarExpediente .btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionEliminarExpediente").dialog("close");
		});
	}
	// Public API
	return {
		fieldsetExpedientes:fieldsetExpedientes,
		dialogDocumentosExpediente:dialogDocumentosExpediente,
		dialogArchivosDocumento:dialogArchivosDocumento,
		dialogNuevoExpediente: dialogNuevoExpediente,
		dialogConfirmacionNuevoExpediente: dialogConfirmacionNuevoExpediente,
		dialogVerExpediente:dialogVerExpediente,
		dialogEditarExpediente:dialogEditarExpediente,
		dialogConfirmacionEditarExpediente:dialogConfirmacionEditarExpediente,
		verExpediente:verExpediente,
		editarExpediente:editarExpediente,
		eliminarExpediente: eliminarExpediente,
		dialogEliminarExpediente: dialogEliminarExpediente,
		verDocumentosExpediente:verDocumentosExpediente,
		descargar:descargar,
		descargarSimple:descargarSimple
	};
})();

$(function(){
	//Expedientes
	mantenimientoExpedientes.fieldsetExpedientes();
	mantenimientoExpedientes.dialogDocumentosExpediente();
	mantenimientoExpedientes.dialogArchivosDocumento();
	mantenimientoExpedientes.dialogNuevoExpediente();
	mantenimientoExpedientes.dialogConfirmacionNuevoExpediente();
	mantenimientoExpedientes.dialogVerExpediente();
	mantenimientoExpedientes.dialogEditarExpediente();
	mantenimientoExpedientes.dialogConfirmacionEditarExpediente();
	mantenimientoExpedientes.dialogEliminarExpediente();
});

function mostrarDialogConfirmacionDocumentos(idDialog,mensajeDialog){
	$("#"+idDialog+" #mensaje").html(mensajeDialog);
	$("#"+idDialog).dialog("open");
}
