var mantenimientoPolizas = ( function(){
	// Private variables / properties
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
//						forceUpper    : true, 
			};
				
		 var numericOptions = {
			allowMinus   : false,
			allowThouSep : false,
			allow		  : '.'
		 }
	// Public Methods
	function fieldsetPolizas(){
		
		$("#txtNroPoliza").alphanum(codigo);
		$("#txtCertificadoPoliza").alphanum(codigo);
	    $("#txtMontoUIT").numeric(numericOptions);
		$("#txtObservaciones").alphanum(alphaOptions);
		$("#txtMonto").numeric(numericOptions);
		
		$("#edt_txtNroPoliza").alphanum(codigo);
		$("#edt_txtCertificadoPoliza").alphanum(codigo);
	    $("#edt_txtMontoUIT").numeric(numericOptions);
		$("#edt_txtObservaciones").alphanum(alphaOptions);
		$("#edt_txtMonto").numeric(numericOptions);
		
		btnAgregarPoliza();
		procesarGridPoliza();
	}
	function dialogNuevaPoliza(){
		comboboxMaestroColumna('cmbAseguradoras', baseURL + "/pages/unidadSupervisada/moduloDatosPoliza/findAseguradoras");
		comboboxMaestroColumna('cmbTiposPoliza', baseURL + "/pages/unidadSupervisada/moduloDatosPoliza/findTiposPoliza");
		comboboxMaestroColumna('cmbTiposMoneda', baseURL + "/pages/unidadSupervisada/moduloDatosPoliza/findTiposMoneda");
		calendarInicioFin('dtpFechaInicio','dtpFechaFin');
		btnCrearPoliza();
		btnCerrarDlgNuevo();
		dialog('dialogNuevaPoliza', null, false, 'dialogNuevo');
		$('#dialogNuevaPoliza').on("dialogopen", function(event, ui) {
			$("#txtAseguradoraDescripcion").val('');
			$("#txtTipoPolizaDescripcion").val('');
			$("#txtTipoMonedaDescripcion").val('');
			$("#txtNroPoliza").val('');
			$("#txtCertificadoPoliza").val('');
        	$("#cmbTiposPoliza").val('');
        	$("#cmbAseguradoras").val('');
        	$("#dtpFechaInicio").val('');
        	$("#dtpFechaFin").val('');
        	$("#cmbTiposMoneda").val('');
        	$("#txtMonto").val('');
        	$("#cmbTiposMoneda").val('');
        	$("#txtMontoUIT").val('');
        	$("#txtObservaciones").val('');
        	$("#dtpFechaInicio").datepicker("option","maxDate",null);
        	$("#dtpFechaFin").datepicker("option","minDate",null);
		});
	}
	function dialogConfirmacionNuevaPoliza(){
		btnConfirmacionNuevoSi();
		btnConfirmacionNuevoNo();
		dialog('dialogConfirmacionPoliza', null, false, 'dialogConfirmacion');
	}
	function dialogVerPoliza(){
		btnCerrarDlgDetalle();
		dialog('dialogVerPoliza', null, false, 'dialogDetalle');
	}
	function dialogEditarPoliza(){
		comboboxMaestroColumna('edt_cmbAseguradoras',  baseURL + "/pages/unidadSupervisada/moduloDatosPoliza/findAseguradoras");
		comboboxMaestroColumna('edt_cmbTiposPoliza',  baseURL + "/pages/unidadSupervisada/moduloDatosPoliza/findTiposPoliza");
		comboboxMaestroColumna('edt_cmbTiposMoneda', baseURL + "/pages/unidadSupervisada/moduloDatosPoliza/findTiposMoneda");
		calendarInicioFin('edt_dtpFechaInicio','edt_dtpFechaFin');
		btnEditarPoliza();
		btnCerrarDlgEditar();
		dialog('dialogEditarPoliza', null, false, 'dialogEditar');
	}
	function dialogConfirmacionEditarPoliza(){
		btnConfirmacionEditarSi();
		btnConfirmacionEditarNo();
		dialog('dialogConfirmacionEditarPoliza', null, false, 'dialogConfirmacion');
	}
	function verPoliza(index){
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloDatosPoliza/findPoliza", {
			index : index,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#det_txtNroPoliza').val(data.poliza.numeroPoliza);
				$('#det_txtCertificadoPoliza').val(data.poliza.certificadoPoliza);
				$('#det_txtAseguradora').val(data.poliza.aseguradora.descripcion);
				$('#det_dtpFechaInicio').val(fecha(data.poliza.fechaInicio));
				$('#det_dtpFechaFin').val(fecha(data.poliza.fechaFin));
				$('#det_txtTipoPoliza').val(data.poliza.tipoPoliza.descripcion);
				$('#det_txtTipoMoneda').val(data.poliza.moneda.descripcion);
				$('#det_txtMonto').val(data.poliza.montoCobertura);
				$('#det_txtMontoUIT').val(data.poliza.valorUit);				
				$('#det_txtObservaciones').val(data.poliza.observaciones);
				$('#dialogVerPoliza').dialog('open');
			} else {
				//mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	function eliminarPoliza(index){
		$("#dialogConfirmacionDialogEliminarPoliza #dcepol_IndexPoliza").val(index);
		$('#dialogConfirmacionDialogEliminarPoliza').dialog('open');
	}
	function editarPoliza(index){
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloDatosPoliza/findPoliza", {
			index : index,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#edt_txtIndex').val(index);
				$('#edt_txtIdPoliza').val(data.poliza.idPoliza);
				$('#edt_txtAseguradoraDescripcion').val(data.poliza.aseguradora.descripcion);
				$('#edt_txtTipoPolizaDescripcion').val(data.poliza.tipoPoliza.descripcion);
				$('#edt_txtTipoMonedaDescripcion').val(data.poliza.moneda.descripcion);
				$('#edt_txtNroPoliza').val(data.poliza.numeroPoliza);
				$('#edt_txtCertificadoPoliza').val(data.poliza.certificadoPoliza);
				$('#edt_cmbAseguradoras').val(data.poliza.aseguradora.idMaestroColumna);
				$('#edt_dtpFechaInicio').datepicker("setDate",fecha(data.poliza.fechaInicio));
				$('#edt_dtpFechaFin').datepicker("setDate",fecha(data.poliza.fechaFin));
				$("#edt_dtpFechaInicio").datepicker("option","maxDate",fecha(data.poliza.fechaFin));
	        	$("#edt_dtpFechaFin").datepicker("option","minDate",fecha(data.poliza.fechaIncio));
				$('#edt_cmbTiposPoliza').val(data.poliza.tipoPoliza.idMaestroColumna);
				$('#edt_cmbTiposMoneda').val(data.poliza.moneda.idMaestroColumna);
				$('#edt_txtMonto').val(data.poliza.montoCobertura);
				$('#edt_txtMontoUIT').val(data.poliza.valorUit);				
				$('#edt_txtObservaciones').val(data.poliza.observaciones);
				$('#dialogEditarPoliza').dialog('open');
			} else {
				//mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	// Private Methods
	function btnAgregarPoliza(){
		$('#btnMostrarNuevaPoliza').click(function() {  
	    	$('#dialogNuevaPoliza').dialog('open');
	    });
	}
	function procesarGridPoliza(){
		var colNames = ['index','idPoliza','Nro. Póliza','Tipo Póliza','Aseguradora', 'Monto Cobertura', 'Cert. Póliza','Fecha Inicio','Fecha Fin','Activo'];
		var colModel = [
		    {name:"index", width:150, sortable:false, hidden:true,	align:"center"},
		    {name:"idPoliza", width:150, sortable:false, hidden:true,	align:"center"},
		    {name:"numeroPoliza", width:150, sortable:false, hidden:false,	align:"center"},
		    {name:"tipoPoliza.descripcion", width:150, sortable:false, hidden:false, align:"center"},
		    {name:"aseguradora.descripcion", width:150, sortable:false, hidden:false, align:"center"},
		    {name:"montoAsString", width:150, sortable:false, hidden:false,	align:"center"},
		    {name:"certificadoPoliza", width:150, sortable:false, hidden:true,	align:"center"},
	        {name:"fechaInicio", width:150, sortable:false, hidden:false, align:"center", formatter:fecha},
	  	  	{name:"fechaFin", width:150, sortable:false, hidden:false, align:"center", formatter:fecha},
	  	  	{name:"estado", width:100, sortable:false, hidden:true, align:"center"} 
	  	];
		var url = baseURL + "pages/unidadSupervisada/moduloDatosPoliza/findPolizas";
		var grid = jqgridRemote("gridPolizas", false, null, colNames, colModel, url, null, "index", "", null);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){ 
				var page = grid.getGridParam('page');
	        	var rows = grid.getGridParam('rowNum');
	        	var index = ((page-1)*rows) + iRow - 1;
	        	$("#linkVerPoliza").attr('onClick', "mantenimientoPolizas.verPoliza("+index+")");
	        	$('#linkEditarPoliza').attr('onClick', "mantenimientoPolizas.editarPoliza("+index+")");
	        	$('#linkEliminarPoliza').attr('onClick', "mantenimientoPolizas.eliminarPoliza("+index+")");
			} } );
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}
		        } 
			} 
		);
		$('#contextMenuPolizas').puicontextmenu({  
	    	   target:$('#gridPolizas')  
	    });
	}
	function dialogEliminarPoliza(){
		$('#dialogConfirmacionDialogEliminarPoliza').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
		$('#dialogConfirmacionDialogEliminarPoliza .btnConfirmacionSi').click(function(){			
			$("#dialogConfirmacionDialogEliminarPoliza").dialog("close");			
			$data = {indice: $("#dialogConfirmacionDialogEliminarPoliza #dcepol_IndexPoliza").val()};			
			$.post(baseURL  + "pages/unidadSupervisada/moduloDatosPoliza/eliminarPoliza", $data, function(data) {
				if (data.resultado == 0) {
					mensajeGrowl("info", "Registro eliminado correctamente", "");
					$("#gridPolizas").trigger("reloadGrid");					
				} else {
					mensajeGrowl("error", "Error", "error");
				}				
			}); 										
		});
		$('#dialogConfirmacionDialogEliminarPoliza .btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionDialogEliminarPoliza").dialog("close");
		});
	}
	function btnCrearPoliza(){
		$('#btnCrearPoliza').click(function() {
			var validar = $('#formPoliza').validateAllForm("#divMensajeValidacionCreacionPoliza");
			if (validar){
				mostrarDialogConfirmacionDocumentos('dialogConfirmacionPoliza','¿Esta seguro de guardar la poliza?');
			}
		});
	}
	function btnCerrarDlgNuevo(){
		$('#btnCerrarNuevaPoliza').click(function() { 
			$('#dialogNuevaPoliza').dialog('close');
	    });
	}
	function btnConfirmacionNuevoSi(){
		$('#btnConfirmacionPolizaSi').click(function(){
			$("#dialogConfirmacionPoliza").dialog("close");
			$("#txtAseguradoraDescripcion").val($("#cmbAseguradoras :selected").text());
			$("#txtTipoPolizaDescripcion").val($("#cmbTiposPoliza :selected").text());
			$("#txtTipoMonedaDescripcion").val($("#cmbTiposMoneda :selected").text());
			$.get(baseURL  + "pages/unidadSupervisada/moduloDatosPoliza/crearPoliza", $("#formPoliza").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogNuevaPoliza').dialog('close');
					mensajeGrowl("success", "Poliza ingresada correctamente", "");
					$("#gridPolizas").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionNuevoNo(){
		$('#btnConfirmacionPolizaNo').click(function(){
			$("#dialogConfirmacionPoliza").dialog("close");
		});
	}
	function btnCerrarDlgDetalle(){
		$('#btnCerrarVerPoliza').click(function() { 
			$('#dialogVerPoliza').dialog('close');
	    });
	}
	function btnEditarPoliza(){
		$('#btnEditarPoliza').click(function() {
			var validar = $('#formEditarPoliza').validateAllForm("#divMensajeValidacionEdicionPoliza");
			if (validar){
				mostrarDialogConfirmacionDocumentos('dialogConfirmacionEditarPoliza','¿Esta seguro de guardar la poliza?');
			}
		});
	}
	function btnCerrarDlgEditar(){
		$('#btnCerrarEditarPoliza').click(function() { 
			$('#dialogEditarPoliza').dialog('close');
	    });
	}
	function btnConfirmacionEditarSi(){
		$('#btnConfirmacionEditarPolizaSi').click(function(){
			$("#dialogConfirmacionEditarPoliza").dialog("close");
			$("#edt_txtAseguradoraDescripcion").val($("#edt_cmbAseguradoras :selected").text());
			$("#edt_txtTipoPolizaDescripcion").val($("#edt_cmbTiposPoliza :selected").text());
			$("#edt_txtTipoMonedaDescripcion").val($("#edt_cmbTiposMoneda :selected").text());
			$.get(baseURL  + "pages/unidadSupervisada/moduloDatosPoliza/editarPoliza", $("#formEditarPoliza").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogEditarPoliza').dialog('close');
					mensajeGrowl("success", "Poliza editada correctamente", "");
					$("#gridPolizas").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionEditarNo(){
		$('#btnConfirmacionEditarPolizaNo').click(function(){
			$("#dialogConfirmacionEditarPoliza").dialog("close");
		});
	}
	function validarPoliza(prefijo){
		var nroPoliza =$("#"+prefijo+"txtNroPoliza").val();
		var idAseguradora =$("#"+prefijo+"cmbAseguradoras").val();
		var fecInicio = $("#"+prefijo+"dtpFechaInicio").datepicker("getDate");
		var fecFin = $("#"+prefijo+"dtpFechaFin").datepicker("getDate");
		var idTipoPoliza = $("#"+prefijo+"cmbTiposPoliza").val();
		var idTipoMoneda = $("#"+prefijo+"cmbTiposMoneda").val();
		var monto =$("#"+prefijo+"txtMonto").val();
		var montoUIT =$("#"+prefijo+"txtMontoUIT").val();
		
		if (nroPoliza == ""){
			return "Debe ingresar un numero de poliza";
		}
		if (idAseguradora == ""){
			return "Debe seleccionar una aseguradora";
		}
		if (fecInicio == null){
			return "Debe seleccionar una fecha de inicio";
		}
		if (fecFin == null){
			return "Debe seleccionar una fecha de fin";
		}
		if (fecInicio > fecFin){
			return "Fecha de inicio debe ser anterior a fecha de fin";
		}
		if (idTipoPoliza == ""){
			return "Debe seleccionar un tipo de poliza";
		}
		if (idTipoMoneda == ""){
			return "Debe seleccionar una moneda";
		}
		if (monto == ""){
			return "Debe ingresar un monto";
		}
		if (montoUIT == ""){
			return "Debe ingresar un monto UIT";
		}
		return "";
	}
	// Public API
	return {
		fieldsetPolizas:fieldsetPolizas,
		dialogNuevaPoliza: dialogNuevaPoliza,
		dialogConfirmacionNuevaPoliza: dialogConfirmacionNuevaPoliza,
		dialogVerPoliza:dialogVerPoliza,
		dialogEditarPoliza:dialogEditarPoliza,
		dialogConfirmacionEditarPoliza:dialogConfirmacionEditarPoliza,
		verPoliza:verPoliza,
		editarPoliza:editarPoliza,
		eliminarPoliza:eliminarPoliza,
		dialogEliminarPoliza: dialogEliminarPoliza
	};
})();


$(function(){
	//Polizas
	mantenimientoPolizas.fieldsetPolizas();
	mantenimientoPolizas.dialogNuevaPoliza();
	mantenimientoPolizas.dialogConfirmacionNuevaPoliza();
	mantenimientoPolizas.dialogVerPoliza();
	mantenimientoPolizas.dialogEditarPoliza();
	mantenimientoPolizas.dialogConfirmacionEditarPoliza();
	mantenimientoPolizas.dialogEliminarPoliza();
});
