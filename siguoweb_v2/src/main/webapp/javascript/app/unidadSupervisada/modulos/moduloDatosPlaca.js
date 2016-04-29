var mantenimientoPlacas = ( function(){
	// Private variables / properties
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
	function fieldsetPlacas(){
		$("#new_txtNroPlaca").alphanum(codigo);
		$("#edt_NroPlacaPlaca").alphanum(codigo);
		btnAgregarPlaca();
		procesarGridPlacas();
		comboTipoPlacaChange();
	}
	function comboTipoPlacaChange(){
		$("#new_txtTipoPlaca").change(function(){
			var selectedTipoPlaca = $("#new_txtTipoPlaca option:selected").text().trim();
			$("#new_placadescripcionTipoPlaca").val(selectedTipoPlaca);
		});
		$("#edt_txtTipoPlaca").change(function(){
			var selectedTipoPlaca = $("#edt_txtTipoPlaca option:selected").text().trim();
			$("#edt_txtTipoPlacaDescripcion").val(selectedTipoPlaca);
		});
	}
	function dialogNuevoPlaca(){		
		comboboxMaestroColumna('new_txtTipoPlaca', baseURL + "/pages/unidadSupervisada/moduloDatosPlaca/findTiposPlaca");
		btnGuardarPlaca();
		btnCerrarDlgNuevo();
		calendar('new_fecRegistroPlaca');
		$('#dialogNuevoPlaca').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			dialogClass: 'dialogNuevo',
	        modal: true,
	        width: "auto",
	        open: function( event, ui ) {
	        	$("#new_txtNroPlaca").val('');
	        	$("#new_dtpFechaPlaca").val('');
	        	$("#new_txtCapacidadTotalPlaca").val('');
	        	$("#new_listProductosxActividad input[type='checkbox']").attr("checked",false);
	        } 
	    });
	}
	function dialogConfirmacionNuevoPlaca(){
		btnConfirmacionNuevoSi();
		btnConfirmacionNuevoNo();
		$("#dialogConfirmacionDialogNuevoPlaca").dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion' ,
	        modal: true
	    });
	}
	function dialogVerPlaca(){
		btnCerrarDlgDetalle();
		$('#dialogVerPlaca').dialog({ 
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
	function dialogEditarPlaca(){
		calendar('edt_fecRegistroPlaca');
		comboboxMaestroColumna('edt_txtTipoPlaca', baseURL + "/pages/unidadSupervisada/moduloDatosPlaca/findTiposPlaca");
		btnEditarPlaca();
		btnCerrarDlgEditar();
		$('#dialogEditarPlaca').dialog({ 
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
	}
	function dialogConfirmacionEditarPlaca(){
		btnConfirmacionEditarSi();
		btnConfirmacionEditarNo();
		$("#dialogConfirmacionDialogEditarPlaca").dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion' ,
	        modal: true
	    });
	}
	function verPlaca(index){
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloDatosPlaca/findPlaca", {
			index : index,
			ajax : 'true'
			}, function(data) {
				if (data.resultado === 0) {
					$('#det_txtTipoPlaca').val(data.placa.tipoPlaca.descripcion);
					$('#det_txtNroPlaca').val(data.placa.numeroPlaca);
					$('#det_fecRegistroPlaca').val(data.placa.fechaRegistroAsString);					
					if("1"==data.placa.principal){						
//						$("#det_placa_principal").prop('checked', true);
						$("#det_placa_principal").attr("checked", "checked");
					}else{						
						$('#det_placa_principal').removeAttr('checked');
					}
					$('#dialogVerPlaca').dialog('open');
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			  }
		);
	}
	
	
	
	function editarPlaca(index){
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloDatosPlaca/findPlaca", {
			index : index,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#edt_txtTipoPlacaDescripcion').val(data.placa.tipoPlaca.descripcion);
				$('#edt_txtTipoPlaca').val(data.placa.tipoPlaca.idMaestroColumna);
				$('#edt_txtIndexPlaca').val(data.placa.index);
				$('#edt_txtIdPlaca').val(data.placa.idPlaca);
				$("#edt_NroPlacaPlaca").val(data.placa.numeroPlaca);
				$('#edt_fecRegistroPlaca').val(fecha(data.placa.fechaRegistro));
				if("1"==data.placa.principal){
					$("#edt_placa_principal").prop('checked', true);					
				}else{
					$('#edt_placa_principal').removeAttr('checked');
				}
				$('#dialogEditarPlaca').dialog('open');
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	// Private Methods
	function btnAgregarPlaca(){
		$('#btnMostrarNuevaPlaca').click(function() {  
			$("#new_placadescripcionTipoPlaca").val("");
			$("#new_txtTipoPlaca").val("");
			$("#new_txtNroPlaca").val("");		
			$("#new_fecRegistroPlaca").val("");
			$('#new_placa_principal').removeAttr('checked');
	    	$('#dialogNuevoPlaca').dialog('open');
	    });
	}
	function procesarGridPlacas(){
		var colNames = ['Tipo de Placa','Número de Placa','Fecha Registro'];		
		var colModel = [ 
		    		    {
		    		    	name : "tipoPlaca.descripcion",
		    		    	width : 150,
		    		    	sortable : false,
		    		    	hidden: false,
		    		    	align : "center"
		    		    },
		    		    {
		    	        	name : "numeroPlaca",
		    	        	width : 150,
		    	        	sortable : false,
		    	        	hidden: false,
		    	        	align : "center"
		    	  	  	},
		    	        {
		    				name : "fechaRegistro",
		    				width : 150,
		    				sortable : false,
		    				hidden: false,
		    				align : "center",
		    				formatter:fecha
		    	        }		    	        
		    	  	];
		var url = baseURL + "pages/unidadSupervisada/moduloDatosPlaca/findPlacas";
		var grid = jqgridRemote("gridPlacas", false, null, colNames, colModel, url, null, "idPlaca", "", null);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){ 
				var page = grid.getGridParam('page');
	        	var rows = grid.getGridParam('rowNum');
	        	var index = ((page-1)*rows) + iRow - 1;
	        	$("#linkVerPlaca").attr('onClick', "mantenimientoPlacas.verPlaca("+index+")");
	        	$('#linkEditarPlaca').attr('onClick', "mantenimientoPlacas.editarPlaca("+index+")");
	        	$('#linkEliminarPlaca').attr('onClick', "mantenimientoPlacas.eliminarPlaca("+index+")");
			} } );
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}
		        } 
			} 
		);
		$('#divContextMenuPlacas').puicontextmenu({  
	    	   target:$('#gridPlacas')  
	    });
	}
	
	function btnGuardarPlaca(){
		$('#new_btnCrearPlaca').click(function() {
			var validar = $('#formCreacionPlaca').validateAllForm("#divMensajeValidacionCreacionPlaca");			
			if (validar){
				mostrarDialogConfirmacionDocumentos('dialogConfirmacionDialogNuevoPlaca','¿Esta seguro de guardar la placa?');
			}
		});
	}	
	
	function btnCerrarDlgNuevo(){
		$('#new_btnCerrarNuevoPlaca').click(function() { 
			$('#dialogNuevoPlaca').dialog('close');
	    });
	}
	function btnConfirmacionNuevoSi(){
		$('#btnConfirmacionNuevoPlacaSi').click(function(){
			$("#dialogConfirmacionDialogNuevoPlaca").dialog("close");
			$.get(baseURL  + "pages/unidadSupervisada/moduloDatosPlaca/crearPlaca", $("#formCreacionPlaca").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogNuevoPlaca').dialog('close');
					mensajeGrowl("success", "Placa ingresada correctamente", "");
					//procesarGridPlacas();
					$("#gridPlacas").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	
	function btnConfirmacionNuevoNo(){
		$('#btnConfirmacionNuevoPlacaNo').click(function(){
			$("#dialogConfirmacionDialogNuevoPlaca").dialog("close");
		});
	}
	function btnCerrarDlgDetalle(){
		$('#det_btnCerrarVerPlaca').click(function() { 
			$('#dialogVerPlaca').dialog('close');
	    });
	}
	function btnEditarPlaca(){
		$('#edt_btnEditarPlaca').click(function() {
			var validar = $('#formEditarPlaca').validateAllForm("#divMensajeValidacionEdicionPlaca");
			if (validar){
				$("#dialogConfirmacionDialogEditarPlaca #mensaje").html("Esta seguro de guardar los cambios sobre la placa?");
				$("#dialogConfirmacionDialogEditarPlaca").dialog("open");
			}
	    });
	}
	function btnCerrarDlgEditar(){
		$('#edt_btnCerrarEditarPlaca').click(function() { 
			$('#dialogEditarPlaca').dialog('close');
	    });
	}
	function btnConfirmacionEditarSi(){
		$('#btnConfirmacionEditarPlacaSi').click(function(){
			$("#dialogConfirmacionDialogEditarPlaca").dialog("close");
			$.get(baseURL  + "pages/unidadSupervisada/moduloDatosPlaca/editarPlaca", $("#formEditarPlaca").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogEditarPlaca').dialog('close');
					mensajeGrowl("success", "Placa ingresada correctamente", "");
					$("#gridPlacas").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionEditarNo(){
		$('#btnConfirmacionEditarPlacaNo').click(function(){
			$("#dialogConfirmacionDialogEditarPlaca").dialog("close");
		});
	}
	function dialogEliminarPlaca(){
		$('#dialogConfirmacionDialogEliminarPlaca').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
		$('#dialogConfirmacionDialogEliminarPlaca .btnConfirmacionSi').click(function(){			
			$("#dialogConfirmacionDialogEliminarPlaca").dialog("close");			
			$data = {indice: $("#dialogConfirmacionDialogEliminarPlaca #dcep_IndexPlaca").val()};			
			$.post(baseURL  + "pages/unidadSupervisada/moduloDatosPlaca/eliminarPlaca", $data, function(data) {
				if (data.resultado == 0) {
					mensajeGrowl("info", "Registro eliminado correctamente", "");
					$("#gridPlacas").trigger("reloadGrid");					
				} else {
					mensajeGrowl("error", "Error", "error");
				}				
			}); 										
		});
		$('#dialogConfirmacionDialogEliminarPlaca .btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionDialogEliminarPlaca").dialog("close");
		});
	}
	function eliminarPlaca(index){		
		$("#dialogConfirmacionDialogEliminarPlaca #dcep_IndexPlaca").val(index);
		$('#dialogConfirmacionDialogEliminarPlaca').dialog('open');
	}
	// Public API
	return {
		fieldsetPlacas:fieldsetPlacas,
		dialogNuevoPlaca: dialogNuevoPlaca,
		dialogConfirmacionNuevoPlaca:dialogConfirmacionNuevoPlaca,
		dialogVerPlaca:dialogVerPlaca,
		dialogEditarPlaca:dialogEditarPlaca,
		dialogConfirmacionEditarPlaca:dialogConfirmacionEditarPlaca,
		verPlaca:verPlaca,
		editarPlaca:editarPlaca,
		eliminarPlaca: eliminarPlaca,
		dialogEliminarPlaca: dialogEliminarPlaca
	};
})();

$(function(){
	//Placas
	mantenimientoPlacas.fieldsetPlacas();
	mantenimientoPlacas.dialogNuevoPlaca();
	mantenimientoPlacas.dialogConfirmacionNuevoPlaca();
	mantenimientoPlacas.dialogVerPlaca();
	mantenimientoPlacas.dialogEditarPlaca();
	mantenimientoPlacas.dialogConfirmacionEditarPlaca();	
	mantenimientoPlacas.dialogEliminarPlaca();
});

