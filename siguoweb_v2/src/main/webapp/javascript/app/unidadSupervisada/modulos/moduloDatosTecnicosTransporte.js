//var listaDatosTecnicos =  
//[  
// { numeroInformeTecnico: 103344, fechaInformeTecnico: "16/08/2013", tipoTransporte: "CAMION TANQUE", descripcionCapacidadUnidadMedida: "", capacidad: 2000, nombreLargoUnidadMedida: "GALONES" }
//];
var mantenimientoInformeTecnico = ( function(){
	// Private variables / properties
//	var mensajeValoresNoEncontrados = "No se ha registrado cambios";
	var path = "pages/unidadSupervisada/moduloDatosTecnicosTransporte";
	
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
	
	// Public Methods
	function fieldsetInformesTecnicos(){
		btnAgregarITF();
		procesarGridInformesTecnicos();
	}
	function dialogNuevoInformeTecnico(){
		calendar('new_dtpFechaITF');
		btnGuardarITF();
		btnCerrarDlgNuevo();
		$('#dialogNuevoITF').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			dialogClass: 'dialogNuevo',
	        modal: true,
	        width: "auto",
	        open: function( event, ui ) {
	        	$("#new_txtNroITF").val('');
	        	$("#new_dtpFechaITF").val('');
	        	$("#new_txtCapacidadTotalITF").val('');
	        	$("#new_listProductosxActividad input[type='checkbox']").attr("checked",false);
	        } 
	    });
		
		$("#new_txtCapacidadTotalITF").numeric(numericOptions);
		$("#new_txtNroITF").alphanum(codigo);
		
		$("#edt_txtCapacidadTotalITF").numeric(numericOptions);
		$("#edt_txtNroITF").alphanum(codigo);
	}
	function dialogConfirmacionNuevoITF(){
		btnConfirmacionNuevoSi();
		btnConfirmacionNuevoNo();
		$("#dialogConfirmacionDialogNuevoITF").dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion' ,
	        modal: true
	    });
	}
	function dialogVerInformeTecnico(){
		calendar('det_dtpFechaITF');
		btnCerrarDlgDetalle();
		$('#dialogVerITF').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			width: "auto",
			dialogClass: 'dialogDetalle',
	        modal: true,
	        open: function( event, ui ) {
	        } 
	    });
	}
	function dialogEditarInformeTecnico(){
		calendar('edt_dtpFechaITF');
		btnEditarITF();
		btnCerrarDlgEditar();
		$('#dialogEditarITF').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			dialogClass: 'dialogEditar',
	        modal: true,
	        width: "auto",
	        open: function( event, ui ) {
	        } 
	    });
		
		$("#edt_txtCapacidadTotalITF").numeric(numericOptions);
	}
	function dialogConfirmacionEditarITF(){
		btnConfirmacionEditarSi();
		btnConfirmacionEditarNo();
		$("#dialogConfirmacionDialogEditarITF").dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion' ,
	        modal: true
	    });
	}
	function dialogConfirmacionEliminarITF(){
		btnConfirmacionEliminarSi();
		btnConfirmacionEliminarNo();
		$("#dialogConfirmacionDialogEliminarITF").dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion' ,
	        modal: true
	    });
	}
	function verInformeTecnico(idInformeTecnicoTransporte){
		$.getJSON(baseURL + path + "/getInformeTecnicoTransporte", {
			idInformeTecnicoTransporte : idInformeTecnicoTransporte,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#det_dtpFechaITF').datepicker("setDate",fecha(data.informeTecnicoTransporte.fechaInformeTecnico));
				$('#det_txtNroITF').val(data.informeTecnicoTransporte.numeroInformeTecnico);
				$('#det_txtCapacidadTotalITF').val(data.informeTecnicoTransporte.capacidad);
				$('#det_txtDescipcionUnidadMedida').val(data.informeTecnicoTransporte.nombreUnidadMedida);
				$('#det_cboTipoTransporte').val(data.informeTecnicoTransporte.tipoTransporte);
				
				$('#dialogVerITF').dialog('open');
			} else {
				mensajeGrowl("error", "Error", "No se pudo Obtener los datos Correctamente");
			}
		});
	}
	
	function editarInformeTecnico(idInformeTecnicoTransporte){
		
		$.getJSON(baseURL + path + "/getInformeTecnicoTransporte", {
			idInformeTecnicoTransporte : idInformeTecnicoTransporte,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#edt_txtIdInformeTecnico').val(data.informeTecnicoTransporte.idDetalleUnidadSupervisada);
				$('#edt_txtNroITF').val(data.informeTecnicoTransporte.numeroInformeTecnico);
				$('#edt_dtpFechaITF').datepicker("setDate",fecha(data.informeTecnicoTransporte.fechaInformeTecnico));
				$('#edt_txtCapacidadTotalITF').val(data.informeTecnicoTransporte.capacidad);
				$('#edt_txtIdUnidadMedida').val(data.informeTecnicoTransporte.idUnidadMedida);
				$('#edt_txtDescipcionUnidadMedida').val(data.informeTecnicoTransporte.nombreUnidadMedida);
				$('#edt_txtComboTipoTransporte').val(data.informeTecnicoTransporte.tipoTransporte);
				$('#edt_txtITFActivo').val(data.informeTecnicoTransporte.estado);
				$('#dialogEditarITF').dialog('open');
			} else {
				mensajeGrowl("error", "Error", "No se pudo Obtener los datos Correctamente");
			}
		});
	}
	
	function eliminarInformeTecnico(idInformeTecnicoTransporte){
		$("#dlt_txtIdInformeTecnico").val(idInformeTecnicoTransporte);
		$("#dialogConfirmacionDialogEliminarITF #mensaje").html("¿Esta seguro de eliminar el informe técnico?");
		$("#dialogConfirmacionDialogEliminarITF").dialog("open");
//		$.getJSON(baseURL + path + "/eliminarInformeTecnicoTransporte", {
//			idDetalleUnidadSupervisada : idInformeTecnicoTransporte,
//			ajax : 'true'
//		}, function(data) {
//			if (data.resultado === 0) {
//				mensajeGrowl("info","Registro eliminado correctamente","");
//				$("#gridInformesTecnicos").trigger("reloadGrid");
//			} else {
//				mensajeGrowl("error", "Error", "No se pudo eliminar los datos Correctamente");
//			}
//		});
	}
	
	// Private Methods
	function btnAgregarITF(){
		$('#btnMostrarNuevaInformeTecnico').click(function() { 
			$('#new_cboTipoTransporte').val("");
			$.get(baseURL  + path + "/obtenerUnidadMedida", null, function(data) {
				if (data.resultado === 0) {
					$('#new_txtIdUnidadMedida').val(data.unidadMedida.idUnidadMedida);
					$('#new_txtDescipcionUnidadMedida').val(data.unidadMedida.nombreLargo);
					$('#dialogNuevoITF').dialog('open');
				} else {
					$("#" + idDialog).dialog("close");
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
	    });
	}
	function procesarGridInformesTecnicos(){
	    var colNames = ['Id','Nro Informe Técnico','Fecha Informe Técnico','Capacidad Total'];
	    var colModel = [ 
	        { name : "idDetalleUnidadSupervisada", width : 50, sortable : false, hidden: true, align : "center" },
		    { name : "numeroInformeTecnico", width : 150, sortable : false, hidden: false, align : "center" },
		    { name : "fechaInformeTecnico", width : 150, sortable : false, hidden: false, align : "center", formatter: fecha },
		    { name : "descripcionCapacidadUnidadMedida", width : 150, sortable : false, hidden: false, align : "center" }
	  	];
	    var url = baseURL + path + "/findInformeTecnicoTransporte";
	    var postData = {rownumbers:true};
	    var grid = jqgridRemote("gridInformesTecnicos", true, null, colNames, colModel, url, postData, "idDetalleUnidadSupervisada", "", null);
	    grid.jqGrid('setGridParam',{ 
	    	onRightClickRow: function(rowid, iRow, iCol, e){
	        	$("#linkVerInformeTecnico").attr('onClick', "mantenimientoInformeTecnico.verInformeTecnico("+rowid+")");
	        	$('#linkEditarInformeTecnico').attr('onClick', "mantenimientoInformeTecnico.editarInformeTecnico("+rowid+")");
	        	$('#linkEliminarInformeTecnico').attr('onClick', "mantenimientoInformeTecnico.eliminarInformeTecnico("+rowid+")");
	        }
		} );
	    grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}
		        } 
			} 
		);
	    
	    $('#contextMenuInformesTecnicos').parent().remove();
		$('#divContextMenuInformesTecnicos').html("<ul id='contextMenuInformesTecnicos'>"
				+"<li> <a id='linkVerInformeTecnico' data-icon='ui-icon-search' title='Ver Informe Técnico'>Ver ITF</a> </li>"
    			+"<li> <a id='linkEditarInformeTecnico' data-icon='ui-icon-pencil' title='Editar Informe Técnico'>Editar ITF</a></li>"
    			+"<li> <a id='linkEliminarInformeTecnico' data-icon='ui-icon-trash' title='Eliminar Informe Técnico'>Eliminar ITF</a></li>"
    		+"</ul>");
		$('#contextMenuInformesTecnicos').puicontextmenu({  
	    	   target:$('#gridInformesTecnicos')  
	    });
		
	}
	function btnGuardarITF(){
		$('#new_btnCrearInformeTecnico').click(function() {
			var validar = $("#formCreacionITF").validateAllForm("#divNewMensajeValidacionITF");
			if(validar){
				$("#dialogConfirmacionDialogNuevoITF #mensaje").html("¿Esta seguro de guardar el informe técnico?");
				$("#dialogConfirmacionDialogNuevoITF").dialog("open");
			}
	    });
	}
	function btnCerrarDlgNuevo(){
		$('#new_btnCerrarNuevoInformeTecnico').click(function() { 
			$('#dialogNuevoITF').dialog('close');
	    });
	}
	function btnConfirmacionNuevoSi(){
		$('#btnConfirmacionNuevoITFSi').click(function(){
			$("#dialogConfirmacionDialogNuevoITF").dialog("close");
			$.get(baseURL  +  path + "/addInformeTecnicoTransporte", $("#formCreacionITF").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogNuevoITF').dialog('close');
					mensajeGrowl("success", "Informe Técnico ingresado correctamente", "");
					$("#gridInformesTecnicos").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionNuevoNo(){
		$('#btnConfirmacionNuevoITFNo').click(function(){
			$("#dialogConfirmacionDialogNuevoITF").dialog("close");
		});
	}
	function btnCerrarDlgDetalle(){
		$('#det_btnCerrarVerInformeTecnico').click(function() { 
			$('#dialogVerITF').dialog('close');
	    });
	}
	function btnEditarITF(){
		$('#edt_btnEditarInformeTecnico').click(function() {
			var validar = $("#formEditarITF").validateAllForm("#divEdtMensajeValidacionITF");
			if(validar){
				$("#dialogConfirmacionDialogEditarITF #mensaje").html("¿Esta seguro de guardar el informe técnico?");
				$("#dialogConfirmacionDialogEditarITF").dialog("open");
			}
	    });
	}
	function btnCerrarDlgEditar(){
		$('#edt_btnCerrarEditarInformeTecnico').click(function() { 
			$('#dialogEditarITF').dialog('close');
	    });
	}
	function btnConfirmacionEditarSi(){
		$('#btnConfirmacionEditarITFSi').click(function(){
			$("#dialogConfirmacionDialogEditarITF").dialog("close");
			$.get(baseURL  + path + "/updateInformeTecnicoTransporte", $("#formEditarITF").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogEditarITF').dialog('close');
					mensajeGrowl("success", "Informe Técnico ingresado correctamente", "");
					$("#gridInformesTecnicos").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionEditarNo(){
		$('#btnConfirmacionEditarITFNo').click(function(){
			$("#dialogConfirmacionDialogEditarITF").dialog("close");
		});
	}
	
	function btnConfirmacionEliminarSi(){
		$('#btnConfirmacionEliminarITFSi').click(function(){
			$("#dialogConfirmacionDialogEliminarITF").dialog("close");
			$.getJSON(baseURL + path + "/eliminarInformeTecnicoTransporte", {
				idDetalleUnidadSupervisada : $('#dlt_txtIdInformeTecnico').val(),
				ajax : 'true'
			}, function(data) {
				if (data.resultado === 0) {
					mensajeGrowl("info","Registro eliminado correctamente","");
					$("#gridInformesTecnicos").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", "No se pudo eliminar los datos Correctamente");
				}
			});
		});
	}
	function btnConfirmacionEliminarNo(){
		$('#btnConfirmacionEliminarITFNo').click(function(){
			$("#dialogConfirmacionDialogEliminarITF").dialog("close");
		});
	}
	// Public API
	return {
		fieldsetInformesTecnicos:fieldsetInformesTecnicos,
		dialogNuevoInformeTecnico: dialogNuevoInformeTecnico,
		dialogConfirmacionNuevoITF:dialogConfirmacionNuevoITF,
		dialogVerInformeTecnico:dialogVerInformeTecnico,
		dialogEditarInformeTecnico:dialogEditarInformeTecnico,
		dialogConfirmacionEditarITF:dialogConfirmacionEditarITF,
		dialogConfirmacionEliminarITF:dialogConfirmacionEliminarITF,
		verInformeTecnico:verInformeTecnico,
		editarInformeTecnico:editarInformeTecnico,
		eliminarInformeTecnico:eliminarInformeTecnico
	};
})();

$(function(){
	//Informes Tecnicos
	mantenimientoInformeTecnico.fieldsetInformesTecnicos();
	mantenimientoInformeTecnico.dialogNuevoInformeTecnico();
	mantenimientoInformeTecnico.dialogConfirmacionNuevoITF();
	mantenimientoInformeTecnico.dialogVerInformeTecnico();
	mantenimientoInformeTecnico.dialogEditarInformeTecnico();
	mantenimientoInformeTecnico.dialogConfirmacionEliminarITF();
	mantenimientoInformeTecnico.dialogConfirmacionEditarITF();
	
});

/******************************************************Informes Tecnicos - DetalleUnidadSupervisada(Actividad:Local Venta)******************************************************/


function mostrarDialogConfirmacionDatosTecnicosLocalVenta(idDialog,mensajeDialog){
	$("#"+idDialog+" #mensaje").html(mensajeDialog);
	$("#"+idDialog).dialog("open");
}