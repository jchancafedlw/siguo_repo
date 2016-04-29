var mantenimientoAlmacenamiento = ( function(){
	// Private variables / properties
	var mensajeValoresNoEncontrados = "No se ha registrado cambios";
	var path = "pages/unidadSupervisada/moduloAlmacenamiento";
	
	var observerGrid = new ObserverObject();
	
	function filtrarCampos(){
		var numericOptions = {
			allowMinus   : false,
		    allowThouSep : false,
		    allowSpace    : false
		};
		var alphaOptions = {
				   allowNumeric  : false,
				   allowLatin    : true,
				   allowUpper    : true,
				   allowLower    : false,
				   allowCaseless : true,
				   allowOtherCharSets : false,
				   allowSpace    : true,
				   allow		  : 'Ñ'
				//   forceUpper    : true, 
				  };
		$("#new_txtNumeroSerie").numeric(numericOptions);
		$("#dtpFechaFabricacion").numeric(numericOptions);
		$("#new_txtObservacion").alphanum(alphaOptions);
		$("#new_comp_txtCapacidad").numeric(numericOptions);
		
		$("#edt_txtNumeroSerie").numeric(numericOptions);
		$("#edt_txtAnioFabricacion").numeric(numericOptions);
		$("#edt_txtObservacion").alphanum(alphaOptions);
		$("#edt_com_txtCapacidad").numeric(numericOptions);
		
	}
	
	// Public Methods
	function fieldsetAlmacenamientos(){
//		calendar('dtpFechaFabricacion');
		filtrarCampos();
		btnAgregarAlmacenamiento();
		procesarGridAlmacenamientos();
		dialogEliminarAlmacenamiento();
	}
//	function fieldsetCompartimientos(){
//		btnAgregarCompartimiento();
//		dialogEliminarCompartimiento();
////		procesarGridCompartimientos();
//	}
	function cargaDatosGeneralesAlmacenamiento(){		
		$.getJSON(baseURL + path + "/cargaDatosGenerales", null, function(data) {
				if (data.resultado == 0) {
					$("#new_txtIdTipoAlmacenamiento").val(data.tipo.idMaestroColumna);
					$("#new_txtDescTipoAlmacenamiento").val(data.tipo.descripcion);
					$("#new_txtDescTipoAlmacenamiento2").val(data.tipo.descripcion);
					$("#new_txtIdUndAlmacenamiento").val(data.um.idUnidadMedida);
					$("#new_txtDescUndAlmacenamiento").val(data.um.nombreLargo);
					$("#new_txtDescUndAlmacenamiento2").val(data.um.nombreLargo);
				} 
//				else {
//					do nothing
//				}
			  }
		);
	}
	function dialogNuevoAlmacenamiento(){		
		btnGuardarAlmacenamiento();
		btnCerrarDlgNuevo();
		cargaDatosGeneralesAlmacenamiento();
		$('#dialogNuevoAlmacenamiento').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			dialogClass: 'dialogNuevo',
	        modal: true,
	        width: "auto",
	        open: function( event, ui ) {
	        	//$("#new_txtNroAlmacenamiento").val('');
	        	$("#dtpFechaFabricacion").val('');
	        	$("#new_txtNumeroSerie").val('');
	        	$("#new_txtObservacion").val('');
//	        	$("#new_listProductosxActividad input[type='checkbox']").attr("checked",false);
	        } 
	    });
	}
	function dialogNuevoCompartimiento(){		
		btnGuardarCompartimiento();
		btnCerrarDlgNuevoCompartimiento();
		$('#dialogNuevoCompartimiento').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			dialogClass: 'dialogNuevo',
	        modal: true,
	        width: "auto",
	        open: function( event, ui ) {
	        	$("#new_txtCapacidad").val('');
	        	$("#new_chkCompartimientoExclusivo").attr("checked",false);
	        	$("#new_chkSrv").attr("checked",false);
	        } 
	    });		 
	}
	function dialogConfirmacionNuevoAlmacenamiento(){
		btnConfirmacionNuevoSi();
		btnConfirmacionNuevoNo();
		$("#dialogConfirmacionDialogNuevoAlmacenamiento").dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion' ,
	        modal: true
	    });
	}
	function dialogConfirmacionNuevoCompartimiento(){
		btnConfirmacionNuevoCompartimientoSi();		
		btnConfirmacionNuevoCompartimientoNo();
		$("#dialogConfirmacionDialogNuevoCompartimiento").dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion' ,
	        modal: true
	    });
	}
	function dialogVerAlmacenamiento(){
		btnCerrarDlgDetalle();
		$('#dialogVerAlmacenamiento').dialog({ 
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
	function dialogVerCompartimientoDetalle(){
		btnCerrarDlgDetalleCompartimiento();
		$('#dialogVerCompartimientoDetalle').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			width: "500px",
			dialogClass: 'dialogDetalle',
	        modal: true,
	        open: function( event, ui ) {
	        } 
	    });
	}
	function dialogEditarAlmacenamiento(){
		calendar('edt_fecFechaRegistro');
		btnEditarAlmacenamiento();
		btnCerrarDlgEditar();
		$('#dialogEditarAlmacenamiento').dialog({ 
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
	function dialogEditarCompartimientoDetalle(){
//		calendar('edt_fecFechaRegistro');
		btnEditarCompartimientoDetalle();
		btnCerrarDlgEditarCompartimientoDetalle();
		$('#edt_productos').puipicklist();		
		$('#dialogEditarCompartimientoDetalle').dialog({ 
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
	function dialogEditarCompartimiento(){
//		calendar('edt_fecFechaRegistro');
//		btnEditarAlmacenamiento();
//		btnCerrarDlgEditar();
		$('#dialogEditarCompartimiento').dialog({ 
			resizable: false,
			draggable: false,
			autoOpen: false,
			height: "auto",
			dialogClass: 'dialogEditar',
	        modal: true,
	        width: "auto",
	        position: { my: "center bottom", at: "center center", of: window },
	        open: function( event, ui ) {
	        } 
	    });
	}
	function dialogConfirmacionEditarAlmacenamiento(){
		btnConfirmacionEditarSi();
		btnConfirmacionEditarNo();
		$("#dialogConfirmacionDialogEditarAlmacenamiento").dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion' ,
	        modal: true
	    });
	}
	function dialogConfirmacionEditarCompartimientoDetalle(){
		btnConfirmacionEditarCompartimientoDetalleSi();
		btnConfirmacionEditarCompartimientoDetalleNo();
		$("#dialogConfirmacionDialogEditarCompartimientoDetalle").dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion' ,
	        modal: true
	    });
	}
	function verAlmacenamiento(index){			
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloAlmacenamiento/findAlmacenamiento", {
			index : index,
			ajax : 'true'
			}, function(data) {
				if (data.resultado === 0) {									
					$("#det_txtTipoAlmacenamiento").val(data.almacenamiento.tipo.descripcion);
					$("#det_txtCapAlmacenamiento").val(data.almacenamiento.capacidadTotal);					
					$("#det_txtUndAlmacenamiento").val(data.almacenamiento.unidadMedida.nombreLargo);
					$("#det_txtAnioFabricacion").val(data.almacenamiento.anioFabricacion);
					$("#det_txtNumeroSerie").val(data.almacenamiento.numeroSerie);
					$("#det_txtObservacion").val(data.almacenamiento.observacion);									
					$('#dialogVerAlmacenamiento').dialog('open');
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			  }
		);
	}	
	function eliminarAlmacenamiento(index){
		$("#dialogConfirmacionDialogEliminarAlmacenamiento #dcep_IndexAlmacenamiento").val(index);
		$('#dialogConfirmacionDialogEliminarAlmacenamiento').dialog('open');
	}
	function dialogEliminarAlmacenamiento(){
		$('#dialogConfirmacionDialogEliminarAlmacenamiento').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
		$('#dialogConfirmacionDialogEliminarAlmacenamiento .btnConfirmacionSi').click(function(){			
			$("#dialogConfirmacionDialogEliminarAlmacenamiento").dialog("close");			
			$data = {indice: $("#dialogConfirmacionDialogEliminarAlmacenamiento #dcep_IndexAlmacenamiento").val()};			
			$.post(baseURL  + "pages/unidadSupervisada/moduloAlmacenamiento/eliminarAlmacenamiento", $data, function(data) {
				if (data.resultado == 0) {
					mensajeGrowl("info", "Registro eliminado correctamente", "");
					$("#gridAlmacenamientos").trigger("reloadGrid");					
				} else {
					mensajeGrowl("error", "Error", "error");
				}				
			}); 										
		});
		$('#dialogConfirmacionDialogEliminarAlmacenamiento .btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionDialogEliminarAlmacenamiento").dialog("close");
		});
	}
	function dialogEliminarCompartimiento(){
		$('#dialogConfirmacionEliminarCompartimiento').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
		$('#dialogConfirmacionEliminarCompartimiento .btnConfirmacionSi').click(function(){			
			$("#dialogConfirmacionEliminarCompartimiento").dialog("close");			
			$data = {indiceAlm: $("#dialogConfirmacionEliminarCompartimiento #dcec_IndexAlmacenamiento").val(),
					 indiceCom: $("#dialogConfirmacionEliminarCompartimiento #dcec_IndexCompartimiento").val()};			
			$.post(baseURL  + "pages/unidadSupervisada/moduloAlmacenamiento/eliminarCompartimiento", $data, function(data) {
				if (data.resultado == 0) {
					mensajeGrowl("info", "Registro eliminado correctamente", "");
					$("#gridAlmacenamientos").trigger("reloadGrid");					
				} else {
					mensajeGrowl("error", "Error", "error");
				}				
			}); 										
		});
		$('#dialogConfirmacionEliminarCompartimiento .btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionEliminarCompartimiento").dialog("close");
		});
	}
	function verCompartimientoDetalle(indexCompartimiento, indexAlmacenamiento){		
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloAlmacenamiento/findCompartimiento", {
			indexAlmacenamiento : indexAlmacenamiento,
			indexCompartimiento : indexCompartimiento,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {									
				$("#det_com_txtUnidadMedida").val(data.um.nombreLargo);
				$('#det_com_txtCapacidad').val(data.compartimiento.capacidad);				
				if("1"==data.compartimiento.exclusivo){
					$("#det_com_chkCompartimientoExclusivo").attr("checked", "checked");
					//$("#det_com_chkCompartimientoExclusivo").prop("checked",true);
				}else{
					$('#det_com_chkCompartimientoExclusivo').removeAttr('checked');
					//$("#det_com_chkCompartimientoExclusivo").prop("checked",false);
				}
				if("1"==data.compartimiento.srv){
					$("det_com_chkSrv").attr("checked", "checked");
					//$("#det_com_chkSrv").prop("checked",true);
				}else{
					$('#det_com_chkSrv').removeAttr('checked');
					//$("#det_com_chkSrv").prop("checked",false);
				}				
				//data.lpd								
				$('#dialogVerCompartimientoDetalle').dialog('open');
				procesarGridDetalleProductos(data.lpd);
			}else{
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});				
	}
	function editarAlmacenamiento(index){
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloAlmacenamiento/findAlmacenamiento", {
			index : index,
			ajax : 'true'
			}, function(data) {
				if (data.resultado === 0) {	
					$("#edt_txtIndexAlmacenamiento").val(data.almacenamiento.index);
					$("#edt_txtIdAlmacenamiento").val(data.almacenamiento.idAlmacenamiento);					
					$("#edt_txtIdTipoAlmacenamiento").val(data.almacenamiento.tipo.idMaestroColumna);
					$("#edt_txtDescTipoAlmacenamiento").val(data.almacenamiento.tipo.descripcion);
					$("#edt_txtDescTipoAlmacenamiento2").val(data.almacenamiento.tipo.descripcion);
					$("#edt_txtIdUndAlmacenamiento").val(data.almacenamiento.unidadMedida.idUnidadMedida);
					$("#edt_txtDescUndAlmacenamiento").val(data.almacenamiento.unidadMedida.nombreLargo);
					$("#edt_txtDescUndAlmacenamiento2").val(data.almacenamiento.unidadMedida.nombreLargo);
					$("#edt_txtAnioFabricacion").val(data.almacenamiento.anioFabricacion);
					$("#edt_txtNumeroSerie").val(data.almacenamiento.numeroSerie);
					$("#edt_txtObservacion").val(data.almacenamiento.observacion);					
					$('#dialogEditarAlmacenamiento').dialog('open');
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			  }
		);			
	}
	function nuevoCompartimiento(index){
//		$('#dialogEditarCompartimientoDetalle').dialog('open');
		$("#new_compIndexAlmacenamiento").val(index);		
		$data = {};
		$.post(baseURL  + "pages/unidadSupervisada/moduloAlmacenamiento/cargarDatosCompartimiento", null, function(data) {
			if (data.resultado == 0) {
				$("#new_comp_txtUnidadMedida").val(data.um.nombreLargo);
				var content = "<legend>Productos</legend>";
				content += "<div id=\"productos\" style=\"width: 360px; margin: auto;\">";  
				content += 		"<select id=\"source\" >"; 
				$.each(data.lp, function( index, value ) {				  
				  content += 		"<option value=\""+value.idProducto+"\">"+value.nombreCorto+"</option>";
				});
			    var content2 = "</select>";
				content2+= 	   "<select id=\"target\">";
				content2+= 	   "</select>";
				content2+= "</div>";
				$("#fs_new_com_productos").empty();
				$("#fs_new_com_productos").html(content+content2);
				
				$('#productos').puipicklist({						
						dragdrop : false,
						add: true,
						addAll: true,
						remove: true,
						removeAll: true							
					}					
				);								
				
				//$('#productos').puipicklist('option', 'add', false);
//				 var newOptions = [{value: '1', label: 'Volkswagen'},  
//				                   {value: '2', label: 'Ford'},  
//				                   {value: '3', label: 'Mercedes'},  
//				                   {value: '4', label: 'Audi'},  
//				                   {value: '5', label: 'BMW'},  
//				                   {value: '6', label: 'Honda'},  
//				                   {value: '7', label: 'Porsche'},  
//				                   {value: '8', label: 'Chevrolet'},  
//				                   {value: '9', label: 'Jaguar'}  
//				               ];  				         
//               $('#productos').puipicklist('option', 'sourceData', newOptions);  
//               $('#productos').puipicklist('option', 'targetData', []);  
//				$("fs_new_com_productos").html("<legend>Productos</legend>");				
			}
//			else {
//				mensajeGrowl("error", "Error", "error");
//			}				
		}); 
		$("#new_comp_txtCapacidad").val("");
		$('#new_comp_chkCompartimientoExclusivo').removeAttr('checked');
		$('#new_comp_chkSrv').removeAttr('checked');
		$('#dialogNuevoCompartimiento').dialog('open');
	}
	function editarCompartimientoDetalle(indexCompartimiento, indexAlmacenamiento){		
		$.getJSON(baseURL + "pages/unidadSupervisada/moduloAlmacenamiento/findCompartimiento", {
			indexAlmacenamiento : indexAlmacenamiento,
			indexCompartimiento : indexCompartimiento,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#edt_comp_index_almacenamiento').val(indexAlmacenamiento);
				$('#edt_comp_index_compartimiento').val(indexCompartimiento);								
				$("#edt_comp_txtUnidadMedida").val(data.um.nombreLargo);
				$('#edt_com_txtCapacidad').val(data.compartimiento.capacidad);
				
				if("1"==data.compartimiento.exclusivo){
					$("#edt_com_chkCompartimientoExclusivo").prop("checked",true);
				}else{
					$("#edt_com_chkCompartimientoExclusivo").prop("checked",false);
				}
				if("1"==data.compartimiento.srv){
					$("#edt_com_chkSrv").prop("checked",true);
				}else{
					$("#edt_com_chkSrv").prop("checked",false);
				}				
				var content = "<legend>Productos</legend>";
				content += "<div id=\"edt_productos\" style=\"width: 360px; margin: auto;\">";  
				content += 		"<select id=\"edt_source\" >"; 
				$.each(data.lpi, function( index, value ) {				  
				  content += 		"<option value=\""+value.idProducto+"\">"+value.nombreCorto+"</option>";
				});
			    var content2 = "</select>";
				content2+= 	   "<select id=\"edt_target\">";
				$.each(data.lpd, function( index, value ) {				  
				  content2 += 		"<option value=\""+value.idProducto+"\">"+value.nombreCorto+"</option>";
				});
				content2+= 	   "</select>";
				content2+= "</div>";
				$("#fs_edt_com_productos").empty();
				$("#fs_edt_com_productos").html(content+content2);
				
				$('#edt_productos').puipicklist({						
						dragdrop : false,
						add: true,
						addAll: true,
						remove: true,
						removeAll: true							
					}					
				);
				
				$('#dialogEditarCompartimientoDetalle').dialog('open');
			}else{
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
		
	}
	function eliminarCompartimientoDetalle(indexCompartimiento, indexAlmacenamiento){		
		$('#dcec_IndexAlmacenamiento').val(indexAlmacenamiento);
		$('#dcec_IndexCompartimiento').val(indexCompartimiento);
		$('#dialogConfirmacionEliminarCompartimiento').dialog('open');
	}
//	function editarCompartimiento(index){
//		alert('editarCompartimiento');
////		$('#edt_txtTipoAlmacenamiento').val("Almacenamiento CAMION TANQUE / SEMIREMOLQUE");
////		$('#edt_NroAlmacenamientoAlmacenamiento').val("ABS-545A-AS");
////		$('#edt_fecFechaRegistro').val("23/07/1989");				
////		$('#edt_chkAlmacenamientoActivo').prop("checked",true);
////		procesarGridCompartimientos();
//		$('#dialogEditarCompartimiento').dialog('open');		
//	}
	// Private Methods
	function btnAgregarAlmacenamiento(){		
		$('#btnMostrarNuevaAlmacenamiento').click(function() {			
	    	$('#dialogNuevoAlmacenamiento').dialog('open');	    	
	    });
	}
	// Private Methods
//	function btnAgregarCompartimiento(){
//		$('#btnMostrarNuevaCompartimiento').click(function() {  					
//	    	$('#dialogNuevoCompartimiento').dialog('open');
//	    });
//	}
	function procesarGridDetalleProductos(listaProductos){
		$("#gridContenedorProductos").html("");
		var grid = $("<table>", {
	        "id" : "gridProductosDetalle"
	    });
	    var pager = $("<div>", {
	        "id" : "paginacionProductosDetalle"
	    });
	    $("#gridContenedorProductos").append(grid).append(pager);
	    var nombres = ['Código','Descripción'];
	    var columnas = [ 
		    { name : "codigo", width : 150, sortable : false, hidden: false, align : "center" },
		    { name : "nombreCorto", width : 150, sortable : false, hidden: false, align : "center", formatter: fecha }
	  	];
	    
	    grid.jqGrid({	        
	    	datatype: "local",
	    	data: listaProductos,
			rownumbers : true,
	        hidegrid : false,
	        rowNum : 5,
	        pager : "#paginacionProductosDetalle",
	        emptyrecords : "",
	        loadtext : "Cargando",
	        colNames : nombres,
	        colModel : columnas,
	        height : 'auto',//5*26+1
	        scrollOffset: 0,
	        viewrecords : true,
	        caption : "Listado de Productos",
	        autowidth: true,
	        rowattr: function (row) {
	        },
	        jsonReader : {
	            root : "filas", //la lista de registros a mostrar en el grid
	            page : "pagina", //la pagina actual
	            total : "total", //total de paginas
	            records : "registros", //numero total de registros
	            repeatitems : false,
	            id : "idDetalleUnidadSupervisada"
	        }      
	    });	
	}

	function procesarGridAlmacenamientos(){
		var colNames = ['Id','index', "# tanque",'# compartimentos','Tipo Almacenamiento','Capacidad Total','Unidad de Medida'];
		                //,'tieneCompartimientos'];
	    var colModel = [ 
	        { name : "idAlmacenamiento", width : 50, sortable : false, hidden: true, align : "center"},
	        { name : "index", width : 60, sortable : false, hidden: true, align : "center"},
	        { name : "numTanque", width : 60, sortable : false, hidden: false, align : "center"},
	        { name : "numeroCompartimientos", width : 90, sortable : false, hidden: false, align : "center"},
	        { name : "tipo.descripcion", width : 150, sortable : false, hidden: false, align : "center"},
	        { name : "descripcionCapacidadTotal", width : 150, sortable : false, hidden: false, align : "center"},
	        { name : "unidadMedida.nombreLargo", width : 150, sortable : false, hidden: true, align : "center"}
//	        { name : "numCompartimiento", width : 150, sortable : false, hidden: false, align : "center" }
	  	];	    
		var url = baseURL + path + "/findAlmacenamientos";
		var postData = {loadonce:false, subGrid:true, rownumbers:false};
		var grid = jqgridRemote("gridAlmacenamientos", true, null, colNames, colModel, url, postData, "index", "", null,"numCompartimiento");
		
		grid.jqGrid('setGridParam',{ 
			onRightClickRow: function(rowid, iRow, iCol, e){
				fila = grid.getRowData(rowid);				
	        	$("#linkVerAlmacenamiento").attr('onClick', "mantenimientoAlmacenamiento.verAlmacenamiento("+fila.index+")");
	        	$('#linkEditarAlmacenamiento').attr('onClick', "mantenimientoAlmacenamiento.editarAlmacenamiento("+fila.index+")");
	        	$('#linkEliminarAlmacenamiento').attr('onClick', "mantenimientoAlmacenamiento.eliminarAlmacenamiento("+fila.index+")");
	        	$('#linkNuevoCompartimiento').attr('onClick', "mantenimientoAlmacenamiento.nuevoCompartimiento("+fila.index+")");
	        }
		} );
		grid.jqGrid('setGridParam',{ 
			subGridBeforeExpand: function(pID, id){
//				alert("subGridBeforeExpand");
				grid.resetSelection();
				$("#gridAlmacenamientos .ui-state-hover").removeClass("ui-state-hover");
	        }
		} );
		grid.jqGrid('setGridParam',{ 
			subGridRowExpanded: function(subgrid_id, row_id){
				var url = baseURL + path + "/findCompartimientos";
				var postData = {loadonce:true,indexAlmacenamiento:row_id};
				
				var subgrid_table_id;
				subgrid_table_id = subgrid_id+"_t";
				var resultadoBusqueda;
				var urlCountCompartimientos = baseURL + path +"/countCompartimientos";
				var parametros = { "indexAlmacenamiento" : row_id };
				resultadoBusqueda = consultaAjax(urlCountCompartimientos, parametros, "json", false);
				
				var colNamesCompartimiento = ['Id Compartimiento','index','indexAlm','#','Productos autorizados','Capacidad del compartimento','Unidad de Medida','Exclusivo','Sistema Recuperacion Vapor'];//['Id Compartimiento','Compartimiento','Productos autorizados','Capacidad del compartimento','Unidad de Medida','Exclusivo','Sistema Recuperacion Vapor'];
			    var colModelCompartimiento = [ 
			        { name : "idCompartimiento", width : 20, sortable : false, hidden: true, align : "center"},
			        { name : "index", width : 60, sortable : false, hidden: true, align : "center"},
			        { name : "indexAlmacenamiento", width : 60, sortable : false, hidden: true, align : "center"},
			        { name : "numCompartimiento", width : 30, sortable : false, hidden: false, align : "center"},
			        { name : "productos", width : 140, sortable : false, hidden: false, align : "center"},
			        { name : "descripcionCapacidad", width : 120, sortable : false, hidden: false, align : "center"},
				    { name : "unidadMedida.nombreLargo", width : 20, sortable : false, hidden: true, align : "center"},
			        { name : "exclusivo", width : 60, sortable : false, hidden: false, align : "center", formatter: ftmBoolean},
			  	  	{ name : "srv", width : 100, sortable : false, hidden: false, align : "center", formatter: ftmBoolean} 
			  	  ];
			  	  	
				if(resultadoBusqueda.total > 0){
					$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table>");
					var subGrid = $("#"+subgrid_table_id).jqGrid({
						url:url,
						datatype: "json",
						postData: postData,
						rownumbers : false,
						caption : "Compartimientos",
						colNames : colNamesCompartimiento,
				        colModel : colModelCompartimiento,
					   	rowNum:1000,
//					   	pager: pager_id,
					   	sortname: 'num',
					    sortorder: "asc",
					    height: '100%',
					    autowidth: true,
						jsonReader : {
				            root : "filas", //la lista de registros a mostrar en el grid
				            page : "pagina", //la pagina actual
				            total : "total", //total de paginas
				            records : "registros", //numero total de registros
				            repeatitems : false,
				            id : "index"
				        },
				        onRightClickRow: function(rowid, iRow, iCol, e){
				        	fila = subGrid.getRowData(rowid);				        	
				        	$(".linkVerCompartimientoDetalle").attr('onClick', "mantenimientoAlmacenamiento.verCompartimientoDetalle("+fila.index+","+fila.indexAlmacenamiento+")");
				        	$('.linkEditarCompartimientoDetalle').attr('onClick', "mantenimientoAlmacenamiento.editarCompartimientoDetalle("+fila.index+","+fila.indexAlmacenamiento+")");
				        	$('.linkEliminarCompartimientoDetalle').attr('onClick', "mantenimientoAlmacenamiento.eliminarCompartimientoDetalle("+fila.index+","+fila.indexAlmacenamiento+")");				        	
				        },
				        loadComplete: function(data){
							$('#contextMenuCompartimientos'+subgrid_table_id).parent().remove();
				        	$("#"+subgrid_id).parent().append("<div id='divContextMenuCompartimientos"+subgrid_table_id+"'>" +
				        			"<ul id='contextMenuCompartimientos"+subgrid_table_id+"'>" +
									"<li> <a id='linkVerCompartimientoDetalle' class='linkVerCompartimientoDetalle' data-icon='ui-icon-search' title='Ver Compartimiento'>Ver Compartimiento</a> </li>"+
				        			"<li> <a id='linkEditarCompartimientoDetalle' class='linkEditarCompartimientoDetalle' data-icon='ui-icon-pencil' title='Editar Compartimiento'>Editar Compartimiento</a></li>"+
				        			"<li> <a id='linkEliminarCompartimientoDetalle' class='linkEliminarCompartimientoDetalle' data-icon='ui-icon-trash' title='Eliminar'>Eliminar</a></li>"+
				        			"</ul></div>");
				        	$('#contextMenuCompartimientos'+subgrid_table_id).puicontextmenu({  
						    	   target:$('#'+subgrid_table_id)  
						    });
						},
					});
					subGrid.jqGrid('setGridParam',{
						onSelectRow: function(rowid, status) {
								if (!status){
									subGrid.resetSelection();
					        	}else{
					        		observerGrid.notify(this.id);
					        	}
					        } 
						} 
					);
					observerGrid.register(subgrid_table_id,subGrid,"resetSelection");
				}else{
					$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll' width='100%'><tr><td align='center'>"+mensajeValoresNoEncontrados+"</td></tr></table>");
				}			  
//				alert("subGridRowExpanded");								
//				var subgrid_table_id;
//				subgrid_table_id = subgrid_id+"_t";
//				var resultadoBusqueda;
//				var urlCountCompartimientos = baseURL + path +"/countCompartimientos";										
//				var parametros = { "indexAlmacenamiento" : row_id };
//				resultadoBusqueda = consultaAjax(urlCountCompartimientos, parametros, "json", false);				
//			    //alert(subgrid_table_id);				
//				if(resultadoBusqueda.total > 0){
//					//añadimos el grid al div
//					$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table>");		
//					callsubgrid(subgrid_id, subgrid_table_id, row_id);					
//				}else{
//					$("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll' width='100%'><tr><td align='center'>"+mensajeValoresNoEncontrados+"</td></tr></table>");
//				}								
			}
//			subGridRowColapsed: function(subgrid_id, row_id){
////				alert("colapsed");
//			}
		} );
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}else{
		        		observerGrid.notify(this.id);
		        	}
		        } 
			} 
		);
		observerGrid.register("gridAlmacenamientos",grid,"resetSelection");
		
		$('#contextMenuAlmacenamientos').parent().remove();
		$('#divContextMenuAlmacenamientos').html("<ul id='contextMenuAlmacenamientos'>"
				+"<li> <a id='linkVerAlmacenamiento' data-icon='ui-icon-search' title='Ver Almancenamiento'>Ver Almacenamiento</a> </li>"
    			+"<li> <a id='linkEditarAlmacenamiento' data-icon='ui-icon-pencil' title='Editar Almacenamiento'>Editar Almacenamiento</a></li>"
    			+"<li> <a id='linkEliminarAlmacenamiento' data-icon='ui-icon-trash' title='Eliminar Almacenamiento'>Eliminar </a></li>"
//    			+"<li> <a id='linkEditarCompartimiento' data-icon='ui-icon-pencil' title='Editar Compartimientos'>Editar Compartimientos</a></li>"
    			+"<li> <a id='linkNuevoCompartimiento' data-icon='ui-icon-pencil' title='Nuevo Compartimientos'>Nuevo Compartimientos</a></li>"
    		+"</ul>");
		$('#contextMenuAlmacenamientos').puicontextmenu({  
	    	   target:$('#gridAlmacenamientos')  
	    });
	}
	
//	function callsubgrid(subgrid_id, subgrid_table_id, row_id){
//		
//		var url = baseURL + path + "/findCompartimientos";
//		var postData = {loadonce:true,indexAlmacenamiento:row_id};
//		
//		var colNamesCompartimiento = ['Id Compartimiento','index','Compartimiento','Productos autorizados','Capacidad del compartimento','Unidad de Medida','Exclusivo','Sistema Recuperacion Vapor'];
//	    var colModelCompartimiento = [ 
//	        { name : "idCompartimiento", width : 20, sortable : false, hidden: false, align : "center"},
//	        { name : "index", width : 60, sortable : false, hidden: false, align : "center"},
//	        { name : "numCompartimiento", width : 60, sortable : false, hidden: false, align : "center"},
//	        { name : "productos", width : 140, sortable : false, hidden: false, align : "center"},
//	        { name : "descripcionCapacidad", width : 120, sortable : false, hidden: false, align : "center"},
//		    { name : "unidadMedida.nombreLargo", width : 20, sortable : false, hidden: true, align : "center"},
//	        { name : "exclusivo", width : 70, sortable : false, hidden: false, align : "center", formatter: ftmBoolean},
//	  	  	{ name : "srv", width : 150, sortable : false, hidden: false, align : "center", formatter: ftmBoolean}  	  
//	  	];		
//		
//		var subGrid = $("#"+subgrid_table_id).jqGrid({
//			url:url,
//			datatype: "json",
//			postData: postData,
//			rownumbers : false,
//			caption : "Compartimientos",
//			colNames : colNamesCompartimiento,
//	        colModel : colModelCompartimiento,
//		   	rowNum:1000,
////		   	pager: pager_id,
//		   	sortname: 'num',
//		    sortorder: "asc",
//		    height: '100%',
//		    autowidth: true,
//			jsonReader : {
//	            root : "filas", //la lista de registros a mostrar en el grid
//	            page : "pagina", //la pagina actual
//	            total : "total", //total de paginas
//	            records : "registros", //numero total de registros
//	            repeatitems : false,
//	            id : "index"
//	        },
//	        onRightClickRow: function(rowid, iRow, iCol, e){
//	        	var page = grid.getGridParam('page');
//	        	var rows = grid.getGridParam('rowNum');
//	        	var index = ((page-1)*rows) + iRow - 1;
//	        	$("#linkVerCompartimientoDetalle").attr('onClick', "mantenimientoAlmacenamiento.verCompartimientoDetalle("+index+")");
//	        	$('#linkEditarCompartimientoDetalle').attr('onClick', "mantenimientoAlmacenamiento.editarCompartimientoDetalle("+index+")");
////	        	$('#linkEditarProductosDetalle').attr('onClick', "mantenimientoAlmacenamiento.editarProductosDetalle("+index+")");
//	        },
//	        loadComplete: function(data){
//				$('#contextMenuCompartimientos'+subgrid_table_id).parent().remove();
//	        	$("#"+subgrid_id).parent().append("<div id='divContextMenuCompartimientos"+subgrid_table_id+"'>" +
//	        			"<ul id='contextMenuCompartimientos"+subgrid_table_id+"'>" +
//						"<li> <a id='linkVerCompartimientoDetalle' data-icon='ui-icon-search' title='Ver Compartimiento'>Ver Compartimiento</a> </li>"+
//	        			"<li> <a id='linkEditarCompartimientoDetalle' data-icon='ui-icon-pencil' title='Editar Compartimiento'>Editar Compartimiento</a></li>"+
////	        			+"<li> <a id='linkEditarProductosDetalle' data-icon='ui-icon-pencil' title='Editar Productos'>Editar Productos</a></li>"
//	        			"</ul></div>");
//	        	$('#contextMenuCompartimientos'+subgrid_table_id).puicontextmenu({  
//			    	   target:$('#'+subgrid_table_id)  
//			    });
//			},
//		});
//		subGrid.jqGrid('setGridParam',{
//			onSelectRow: function(rowid, status) {
//					if (!status){
//						subGrid.resetSelection();
//		        	}else{
//		        		observerGrid.notify(this.id);
//		        	}
//		        } 
//			} 
//		);
//		observerGrid.register(subgrid_table_id,subGrid,"resetSelection");
//	}
	
	function btnGuardarCompartimiento(){
		$('#new_btnCrearCompartimiento').click(function() {
			 var validar = $('#formCreacionCompartimiento').validateAllForm("#divMensajeValidacionNewCompartimiento");
	         if (validar) {
	        	 //validar picklist
	        	 itemsSelected = $("#target option").length;
	        	 exlusivo = $("#new_comp_chkCompartimientoExclusivo").is(':checked');
	        	 if(exlusivo){
        			 if(itemsSelected>1){
        				 mensajeGrowl("error", "Error", "Debe seleccionar solo un producto de la lista");
        			 }else{
        				 if(itemsSelected==0){
        					 mensajeGrowl("error", "Error", "Debe seleccionar un producto de la lista");
        				 }else{
        					 $("#dialogConfirmacionDialogNuevoCompartimiento #mensaje").html("¿Esta seguro de guardar el Compartimiento?");
        		 			 $("#dialogConfirmacionDialogNuevoCompartimiento").dialog("open");
        				 }        				 	        				 
        			 }
        		 }else{
        			 if(itemsSelected==0){
        				 mensajeGrowl("error", "Error", "Debe seleccionar por lo menos un producto");
        			 }else{
        				 $("#dialogConfirmacionDialogNuevoCompartimiento #mensaje").html("¿Esta seguro de guardar el Compartimiento?");
    		 			 $("#dialogConfirmacionDialogNuevoCompartimiento").dialog("open");
        			 }
        		 }	        	 	        	        	
	         }						
	    });
	}
	
	function btnGuardarAlmacenamiento(){
		$('#new_btnCrearAlmacenamiento').click(function() {
			var validar = $("#formCreacionAlmacenamiento").validateAllForm("#divMensajeValidacionCreacionAlmacanamiento");
			if(validar){
				$("#dialogConfirmacionDialogNuevoAlmacenamiento #mensaje").html("Esta seguro de guardar el Almacenamiento?");
				$("#dialogConfirmacionDialogNuevoAlmacenamiento").dialog("open");
			}						
	    });
	}
	function btnCerrarDlgNuevo(){
		$('#new_btnCerrarNuevoAlmacenamiento').click(function() { 
			$('#dialogNuevoAlmacenamiento').dialog('close');
	    });
	}
	function btnCerrarDlgNuevoCompartimiento(){
		$('#new_btnCerrarNuevoCompartimiento').click(function() { 
			$('#dialogNuevoCompartimiento').dialog('close');
	    });
	}
	function btnConfirmacionNuevoSi(){
		$('#btnConfirmacionNuevoAlmacenamientoSi').click(function(){
			
			$("#dialogConfirmacionDialogNuevoAlmacenamiento").dialog("close");
//			$('#dialogNuevoAlmacenamiento').dialog('close');
			$.get(baseURL  + "pages/unidadSupervisada/moduloAlmacenamiento/addAlmacenamiento", $("#formCreacionAlmacenamiento").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogNuevoAlmacenamiento').dialog('close');
					mensajeGrowl("success", "Almacenamiento ingresado correctamente", "");
					$("#gridAlmacenamientos").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionNuevoCompartimientoSi(){
		$('#btnConfirmacionNuevoCompartimientoSi').click(function(){
			$("#dialogConfirmacionDialogNuevoCompartimiento").dialog("close");
			var prodIds = "";
			var prodLabels = "";
			$("#target option").each(function( index ) {
				prodIds +=$(this).val()+",";
				prodLabels +=$(this).html()+",";
			});
			if(prodIds != ""){
				prodIds = prodIds.substring(0, prodIds.length-1);
				prodLabels = prodLabels.substring(0, prodLabels.length-1);
				$("#newComp_prodIds").val(prodIds);
				$("#newComp_prodLabels").val(prodLabels);
			}else{
				$("#newComp_prodIds").val("");
				$("#newComp_prodLabels").val("");
			}												
			$.get(baseURL  + "pages/unidadSupervisada/moduloAlmacenamiento/addCompartimiento", $("#formCreacionCompartimiento").serialize(), function(data) {
				if (data.resultado == 0) {
					$('#dialogNuevoCompartimiento').dialog('close');
					mensajeGrowl("success", "Compartimiento ingresado correctamente", "");
					$("#gridAlmacenamientos").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});
			
//			mensajeGrowl("success", "Compartimiento ingresado correctamente", "");
//			procesarGridCompartimientos();
		});
	}
	function btnConfirmacionNuevoNo(){
		$('#btnConfirmacionNuevoAlmacenamientoNo').click(function(){
			$("#dialogConfirmacionDialogNuevoAlmacenamiento").dialog("close");
		});
	}
	function btnConfirmacionNuevoCompartimientoNo(){
		$('#btnConfirmacionNuevoCompartimientoNo').click(function(){
			$("#dialogConfirmacionDialogNuevoCompartimiento").dialog("close");
		});
	}
	function btnCerrarDlgDetalle(){
		$('#det_btnCerrarVerAlmacenamiento').click(function() { 
			$('#dialogVerAlmacenamiento').dialog('close');
	    });
	}
	function btnCerrarDlgDetalleCompartimiento(){
		$('#det_btnCerrarVerCompartimientoDetalle').click(function() { 
			$('#dialogVerCompartimientoDetalle').dialog('close');
	    });
	}
	function btnEditarAlmacenamiento(){
		$('#edt_btnEditarAlmacenamiento').click(function() {
			var validar = $("#formEditarAlmacenamiento").validateAllForm("#divMensajeValidacionEditarAlmacanamiento");
			if(validar){	
				$("#dialogConfirmacionDialogEditarAlmacenamiento #mensaje").html("¿Está seguro de guardar el almacenamiento?");
				$("#dialogConfirmacionDialogEditarAlmacenamiento").dialog("open");
			}			
	    });
	}
	function btnEditarCompartimientoDetalle(){
		$('#edt_btnEditarCompartimientoDetalle').click(function() {
			
			var validar = $("#formEditarCompartimiento").validateAllForm("#divMensajeValidacionEditarCompartimiento");
			if(validar){	
				
				 itemsSelected = $("#edt_target option").length;
	        	 exlusivo = $("#edt_com_chkCompartimientoExclusivo").is(':checked');
	        	 if(exlusivo){
	       			 if(itemsSelected>1){
	       				 mensajeGrowl("error", "Error", "Debe seleccionar solo un producto de la lista");
	       			 }else{
	       				 if(itemsSelected==0){
	       					 mensajeGrowl("error", "Error", "Debe seleccionar un producto de la lista");
	       				 }else{
	       					 $("#dialogEditarCompartimientoDetalle #mensaje").html("Esta seguro de guardar el Compartimiento?");
	       		 			 $("#dialogEditarCompartimientoDetalle").dialog("open");
	       				 }        				 	        				 
	       			 }
	       		 }else{
	       			 if(itemsSelected==0){
	       				 mensajeGrowl("error", "Error", "Debe seleccionar por lo menos un producto");
	       			 }else{
	       				 $("#dialogEditarCompartimientoDetalle #mensaje").html("Esta seguro de guardar el Compartimiento?");
	   		 			 $("#dialogEditarCompartimientoDetalle").dialog("open");
	       			 }
	       		 }	
	        	 //alert("anbtes");
				$("#dialogConfirmacionDialogEditarCompartimientoDetalle #mensaje").html("¿Está seguro de guardar el compartimiento?");
				$("#dialogConfirmacionDialogEditarCompartimientoDetalle").dialog("open");
			}
			
	    });
	}
	function btnCerrarDlgEditar(){
		$('#edt_btnCerrarEditarAlmacenamiento').click(function() { 
			$('#dialogEditarAlmacenamiento').dialog('close');
	    });
	}
	function btnCerrarDlgEditarCompartimientoDetalle(){
		$('#edt_btnCerrarEditarCompartimientoDetalle').click(function() { 
			$('#dialogEditarCompartimientoDetalle').dialog('close');
	    });
	}
	function btnConfirmacionEditarSi(){
		$('#btnConfirmacionEditarAlmacenamientoSi').click(function(){
			$("#dialogConfirmacionDialogEditarAlmacenamiento").dialog("close");
			
			$.get(baseURL  + "pages/unidadSupervisada/moduloAlmacenamiento/editarAlmacenamiento", $("#formEditarAlmacenamiento").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogEditarAlmacenamiento').dialog('close');
					mensajeGrowl("success", "Almacenamiento ingresado correctamente", "");
					$("#gridAlmacenamientos").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
			
			
			
			//procesarGridAlmacenamientos();
		});
	}
	function btnConfirmacionEditarCompartimientoDetalleSi(){
		$('#btnConfirmacionEditarCompartimientoDetalleSi').click(function(){
			$("#dialogConfirmacionDialogEditarCompartimientoDetalle").dialog("close");			
			var prodIds = "";
			var prodLabels = "";
			$("#edt_target option").each(function( index ) {
				prodIds +=$(this).val()+",";
				prodLabels +=$(this).html()+",";
			});
			if(prodIds != ""){
				prodIds = prodIds.substring(0, prodIds.length-1);
				prodLabels = prodLabels.substring(0, prodLabels.length-1);
				$("#edt_comp_prodIds").val(prodIds);
				$("#edt_comp_prodLabels").val(prodLabels);
			}else{
				$("#edt_comp_prodIds").val("");
				$("#edt_comp_prodLabels").val("");
			}												
			$.get(baseURL  + "pages/unidadSupervisada/moduloAlmacenamiento/editarCompartimiento", $("#formEditarCompartimiento").serialize(), function(data) {
				if (data.resultado == 0) {
					$('#dialogEditarCompartimientoDetalle').dialog('close');
					mensajeGrowl("success", "Compartimiento ingresado correctamente", "");
					$("#gridAlmacenamientos").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});			
			//procesarGridAlmacenamientos();
		});
	}
	function btnConfirmacionEditarNo(){
		$('#btnConfirmacionEditarAlmacenamientoNo').click(function(){
			$("#dialogConfirmacionDialogEditarAlmacenamiento").dialog("close");
		});
	}
	function btnConfirmacionEditarCompartimientoDetalleNo(){
		$('#btnConfirmacionEditarCompartimientoDetalleNo').click(function(){
			$("#dialogConfirmacionDialogEditarCompartimientoDetalle").dialog("close");
		});
	}
	// Public API
	return {
		fieldsetAlmacenamientos:fieldsetAlmacenamientos,
//		fieldsetCompartimientos: fieldsetCompartimientos,
		dialogNuevoAlmacenamiento: dialogNuevoAlmacenamiento,
		dialogNuevoCompartimiento: dialogNuevoCompartimiento,
		dialogConfirmacionNuevoAlmacenamiento:dialogConfirmacionNuevoAlmacenamiento,
		dialogConfirmacionNuevoCompartimiento: dialogConfirmacionNuevoCompartimiento,
		dialogVerAlmacenamiento:dialogVerAlmacenamiento,		
		dialogVerCompartimientoDetalle:dialogVerCompartimientoDetalle,
		dialogEditarAlmacenamiento:dialogEditarAlmacenamiento,
		dialogEditarCompartimientoDetalle: dialogEditarCompartimientoDetalle,
		dialogEditarCompartimiento:dialogEditarCompartimiento,
		dialogConfirmacionEditarAlmacenamiento:dialogConfirmacionEditarAlmacenamiento,
		dialogConfirmacionEditarCompartimientoDetalle: dialogConfirmacionEditarCompartimientoDetalle,
		verAlmacenamiento:verAlmacenamiento,
		editarAlmacenamiento:editarAlmacenamiento,
		eliminarAlmacenamiento:eliminarAlmacenamiento,
		verCompartimientoDetalle: verCompartimientoDetalle,		
		nuevoCompartimiento:nuevoCompartimiento,
//		editarCompartimiento:editarCompartimiento,
		editarCompartimientoDetalle:editarCompartimientoDetalle,
		eliminarCompartimientoDetalle:eliminarCompartimientoDetalle,
		dialogEliminarCompartimiento:dialogEliminarCompartimiento
	};
})();

$(function(){
	//Almacenamientos
	
	mantenimientoAlmacenamiento.fieldsetAlmacenamientos();
	mantenimientoAlmacenamiento.dialogNuevoAlmacenamiento();
	//mantenimientoAlmacenamiento.fieldsetCompartimientos();	
	mantenimientoAlmacenamiento.dialogNuevoCompartimiento();
	mantenimientoAlmacenamiento.dialogConfirmacionNuevoAlmacenamiento();
	mantenimientoAlmacenamiento.dialogConfirmacionNuevoCompartimiento();
	mantenimientoAlmacenamiento.dialogVerAlmacenamiento();
	mantenimientoAlmacenamiento.dialogVerCompartimientoDetalle();
	mantenimientoAlmacenamiento.dialogEditarAlmacenamiento();
	mantenimientoAlmacenamiento.dialogEliminarCompartimiento();	
	mantenimientoAlmacenamiento.dialogConfirmacionEditarCompartimientoDetalle();
	mantenimientoAlmacenamiento.dialogEditarCompartimientoDetalle();
	mantenimientoAlmacenamiento.dialogEditarCompartimiento();
	mantenimientoAlmacenamiento.dialogConfirmacionEditarAlmacenamiento();	
});













/////////////////////////////////////antiguo////////////////////////////////////////////////


//$(function()
//	$('#btnAgregarAlmacenamiento').puibutton({  
//        icon: 'ui-icon-plusthick'  
//    });
//	$('#btnAgregarCompartimiento').puibutton({  
//	    icon: 'ui-icon-plusthick'  
//	});
//	        
//	agregarAlmacenamiento();
//	procesarGridAlmacenamiento();
//	initPopupsCompartimiento();
//	agregarCompartimiento();
//	
////	noSirveEOG();
//	
////	$('#pickProductos').puipicklist({  	  
////	    sourceCaption: 'Disponibles',  
////	    targetCaption: 'Seleccionados'	      
////	}); 		
//	cargaCombos();
//	//inicializa picklist
//	$("#pickProductos").pickList({
//		sourceListLabel: "Disponibles",
//	    targetListLabel: "Seleccionados",
//	});
//	
//});
//
//
////function noSirveEOG(){
////	$("#noSirveEOG").click(function(){
////		$("#pickProductos").pickList({
////			sourceListLabel: "Disponibles",
////		    targetListLabel: "Seleccionados",
////		});
////		return false;
////	});
////	
////	$("#noSirveEOG3").click(function(){
////		$("#dialogProducto").dialog("open");
////		return false;
////	});
////}
//
//function limpiarPickListProductos(){
//	$("#pickSourceProductos").empty();
//	$("#pickTargetProductos").empty();
//}
//
//function cargaCombos(){
//	//var parameters = "_=p";	    	   
//    //parameters += "&nombrePlantilla="+$("#nombrePlantilla").val();
//	/*var parameters = "";
//	parameters += "nombrePlantilla="+$("#nombrePlantilla").val();*/    
//	/*if (validarPlantillaForm()) {
//		$.blockUI({ 
//			message: '<h1>Procesando Plantilla...</h1>'
//		});	*/	
//	$seleccioneItem = "<option value=''>--SELECCIONE--</option>";
//	$.ajax({				
//		url : baseURL + "/pages/unidadSupervisada/listTiposAlmacenamieto",
//		type : "post",
//		//data : parameters,
//		success : function(response) {
//					//$.unblockUI();
//					if (!response.error) {
//		                  /*redir('/respro/pages/sfh/plantilla/edit/'+ response.id+'?msg=1');
//						  mensajeInfo(plantillaMensajes.informacionGrabadoOk);*/
//						  $combo = $("#cboTipoAlmacenamiento");
//						  $combo.empty();						  
//						  if(response.listaTiposAlmacenamiento){	
//							  $items = $seleccioneItem;
//							  $.each(response.listaTiposAlmacenamiento, function( index, value ) {
//								  $item = "<option value='"+value.idMaestroColumna+"'>"+value.descripcion+"</option>";
//								  $items += $item;								  
//							  });
//							  $("#cboTipoAlmacenamiento").html($items);
//						  }else{
//							  $("#cboTipoAlmacenamiento").html($seleccioneItem);
//						  }
//					} else {						
//						/*var msgError = "";
//						$.each(response, function(key,
//								value) {
//							msgError += " Error: "
//									+ value + "<br />";
//						});
//						mensaje(msgError);*/
//					}
//				},
//		error:  function(){
//			 		//$.unblockUI();
//			 		//mensaje("error al procesar petición");		    	 		
//		        }
//	});
//	//}
//	
//	
//	
//	$.ajax({				
//		url :  baseURL +"/pages/unidadSupervisada/listUnidadesMedida",
//		type : "get",
//		success : function(response) {
//					if (!response.error) {		                  
//						  $combo = $("#cboUnidadMedida");
//						  $combo.empty();						  
//						  if(response.listaUnidadesMedida){	
//							  $items = $seleccioneItem;
//							  $.each(response.listaUnidadesMedida, function( index, value ) {
//								  $item = "<option value='"+value.id+"'>"+value.nombreLargo+"</option>";
//								  $items += $item;								  
//							  });
//							  $("#cboUnidadMedida").html($items);
//						  }else{
//							  $("#cboUnidadMedida").html($seleccioneItem);
//						  }
//					} else {												
//					}
//				},
//		error:  function(){			 				    	 	
//		        }
//	});
//}
//
//function agregarCompartimiento(){
//    $("#btnAgregarCompartimiento").click(function(){
////         if($("#txtAlmacenamiento").val()===""||$("#cboTiposAlmacenamiento").val()===""){
////             alert("ingrese ...");
////             return;
////         }
//
////        $("#txtUnidadMedida").val($("#cboUnidadMedida option:selected").text());
//    	$data = $("#formCompartimiento").serialize();
//    	$exclusivo = $("#chkExclusivo").is(':checked')?"SI":"NO";
//    	$data += "&exclusivo="+ $exclusivo;
//        $.ajax({
//	        url: baseURL + 'pages/unidadSupervisada/addCompartimiento',
//	        type: "get",
//	        async:false,
//	        data: $data,
////	        $("#formCompartimiento").serialize(),
////        data: {
////           idTipo : $("#cboTiposAlmacenamiento").val()	,
////           nombreTipo :$("#cboTiposAlmacenamiento option:selected").text(),
////           nroAlmacenamiento: $("#txtAlmacenamiento").val()
////                        
////        },
//						
//	        success:
//        
//	        function(data){
//	                  
//	            if(data.resultado === 0){
//	              //  alert("ss");
//	//                 if(data.esPrincipal!==null){
//	//                     if(data.esPrincipal===1)
//	//                  $("#cboTiposAlmacenamiento option[value=" + 1 + "]").attr('disabled','disabled');
//	//                 }
//	//                 $("#cboTiposAlmacenamiento").val("");
//	//                 $("#txtAlmacenamiento").val("");
//	                 procesarGridCompartimiento();  
//	                 
//	              
//	            } else{
//	               
//	            }
//	        }});
//        
//        
//     
//    });
//}
//
//function agregarAlmacenamiento(){
//    $("#btnAgregarAlmacenamiento").click(function(){
////         if($("#txtAlmacenamiento").val()===""||$("#cboTiposAlmacenamiento").val()===""){
////             alert("ingrese ...");
////             return;
////         }
////            $.post(baseURL+ "pages/consultaController/addAlmacenamiento",
////            {
////	       idTipo : $("#cboTiposAlmacenamiento").val()	,
////             nombreTipo :$("#cboTiposAlmacenamiento option:selected").text(),
////             nroAlmacenamiento: $("#txtAlmacenamiento").val()
////            }, 
//        $("#txtUnidadMedida").val($("#cboUnidadMedida option:selected").text());
//        $("#txtTipoAlmacenamiento").val($("#cboTipoAlmacenamiento option:selected").text());
//        $.ajax({
//	        url: baseURL + 'pages/unidadSupervisada/addAlmacenamiento',
//	        type: "get",
//	        async: false,
//	        data: $("#formAlmacenamiento").serialize(),
//			//        data: {
//			//           idTipo : $("#cboTiposAlmacenamiento").val()	,
//			//           nombreTipo :$("#cboTiposAlmacenamiento option:selected").text(),
//			//           nroAlmacenamiento: $("#txtAlmacenamiento").val()
//			//                        
//			//        },					
//	        success: function(data){                  
//			            if(data.resultado === 0){
//			              //  alert("ss");
//			//                 if(data.esPrincipal!==null){
//			//                     if(data.esPrincipal===1)
//			//                  $("#cboTiposAlmacenamiento option[value=" + 1 + "]").attr('disabled','disabled');
//			//                 }
//			                 procesarGridAlmacenamiento();  			                 			              
//			            } else{
//			               
//		            	}
//	        		}
//        });
//        
//        
//     
//    });
//}
//
//function procesarGridAlmacenamiento(){
//  
//  $("#gridTablaAlmacenamiento").html("<table id='gridAlmacenamiento'></table>");
//// $("#gridAlmacenamientos").html("");
//// $("#paginacion").html("");
////    var grid = $("<table>", {
////        "id" : "grid"
////    });
////    var pager = $("<div>", {
////        "id" : "paginacion"
////    });
//   // $("#gridAlmacenamientos").append(grid).append(pager);
////    alert("paso");
//    var nombres = ["Unidad de Medida", "Tipo", "Capacidad",  "Activo", "Editar", "Compartm", "Elim"];
//    var columnas = [
//        {
//            name: "descripcionUnidadMedida",
//            width: 150,
//            sortable: false,
//            align: "center",
//            index: 'descripcionUnidadMedida'
//        },
//       {
//            name: "tipo.descripcion",
//            width: 150,
//            sortable: false,
//            align: "center",
//            index: 'tipo.descripcion'
////            	,
////            editable: true,edittype:"select",editoptions:{value:"Tanque:Tanque;Envase:Envase;Contenedor:Contenedor"}
//        },
//        {
//            name: "capacidad",
//            width: 100,
//            sortable: false,
//            align: "center",
//            editable: true,
//            index: 'capacidad'
//
//        },
//       
//        {index: 'activo',
//            name: "activo",
//            width: 50,
//            sortable: false,
//            align: "center"
////            	,
////            editable: true,
////            edittype: "checkbox",
////            editoptions: {value: "Si:No"}
//        },
//        {
//            index: 'numero',
//            name: "numero",
//            width: 100,
//            sortable: false,
//            align: "center"
//                    //  formatter: accion
//        }
//         , {
//            index: 'numero',
//            name: "numero",
//            width: 50,
//            sortable: false,
//            align: "center",
//            formatter: accionCompartimiento
//        }
//        , {
//            index: 'numero',
//            name: "numero",
//            width: 50,
//            sortable: false,
//            align: "center",
//            formatter: accionAlmacenamiento
//        }
//    ];
////    alert("1");
//    jQuery("#gridAlmacenamiento").jqGrid({
//        url: baseURL + "pages/unidadSupervisada/findAlmacenamiento",
//        datatype: "json",
//        mtype   : "GET", 
////        hidegrid : false,
//        //rowNum : 10,
//        rownumbers:true,
//        loadonce:true,
//        ajaxGridOptions:  {async:false}, 
//      //  pager : "#paginacion",
////        emptyrecords : "No se encontraron registros para los criterios ingresados",
////        loadtext : "Cargando...",
//        colNames : nombres,
////        sortname: 'tipoAlmacenamiento.id',
////        sortorder: "desc",
//        colModel : columnas,
//       // height:240,
//        height: 255,
//       // autoheight:true,
//        viewrecords : true,
//      // autowidth : true,
//        caption : "",
//        jsonReader : {
//            root : "filas", //la lista de registros a mostrar en el grid
//            page : "pagina", //la pagina actual  
//            total : "total", //total de paginas
//            records : "registros", //numero total de registros
//            repeatitems : false,
//            id : "nro"
//        },
//        gridComplete: function(){
////     alert("ids0");
//			        	var ids =   jQuery("#gridAlmacenamiento").jqGrid('getDataIDs'); 
//			        	var be,ce;
////      alert("ids"+ids);
//			        	for(var i=0;i < ids.length;i++){ 
//				          var cl = ids[i];
//				          be="<img src=\""+baseURL+"images/pencil-16.png\"  onclick=\"editarAlmacenamiento('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Editar\"/>";
//          //be = "<input style='height:22px;width:20px;' type='button' value='E' onclick=\"jQuery('#rowed2').editRow('"+cl+"');\" />";
//         
////se = "<input style='height:22px;width:20px;' type='button' value='S' onclick=\"jQuery('#rowed2').saveRow('"+cl+"');\" />"; 
//         // ce = "<input style='height:22px;width:20px;' type='button' value='C' onclick=\"jQuery('#rowed2').restoreRow('"+cl+"');\" />";
//				          jQuery("#gridAlmacenamiento").jqGrid('setRowData',ids[i],{nro:be}); 
//			        	} //+se+ce
//        			},
//        editurl:  baseURL + "pages/unidadSupervisada/editAlmacenamiento"
//    });
////  jQuery("#gridAlmacenamientos").jqGrid('navGrid',"#paginacion",{edit:false,add:false,del:false});
//}
//function procesarGridCompartimiento(){
//  
//  $("#gridTablaCompartimiento").html("<table id='gridCompartimiento'></table>");
//// $("#gridAlmacenamientos").html("");
//// $("#paginacion").html("");
////    var grid = $("<table>", {
////        "id" : "grid"
////    });
////    var pager = $("<div>", {
////        "id" : "paginacion"
////    });
//   // $("#gridAlmacenamientos").append(grid).append(pager);
////    alert("paso");
//    var nombres = ["Exclusivo",  "Capacidad",  "Activo", "Editar", "Productos", "Elim"];
//    var columnas = [
//        {
//            name: "exclusivo",
//            width: 200,
//            sortable: false,
//            align: "center",
//            index: 'exclusivo'
//
//        },
//      
//        {
//            name: "capacidad",
//            width: 100,
//            sortable: false,
//            align: "center",
//            editable: true,
//            index: 'capacidad'
//
//        },
//        
//        {index: 'activo',
//            name: "activo",
//            width: 100,
//            sortable: false,
//            align: "center",
//            editable: true,
//            edittype: "checkbox",
//            editoptions: {value: "Si:No"}
//        },
//        {
//            index: 'numero',
//            name: "numero",
//            width: 50,
//            sortable: false,
//            align: "center"
//                    //  formatter: accion
//        }
//         , {
//            index: 'numero',
//            name: "numero",
//            width: 50,
//            sortable: false,
//            align: "center",
//            formatter: accionProducto
//        }
//        , {
//            index: 'numero',
//            name: "numero",
//            width: 50,
//            sortable: false,
//            align: "center",
//            formatter: accionElimCompartamiento
//        }
//    ];
////    alert("1");
//    jQuery("#gridCompartimiento").jqGrid({
//        url: baseURL + "pages/unidadSupervisada/findCompartimiento?numeroAlmacenamiento="+$("#nroAlmacenamiento").val(),        
//        datatype: "json",
//        mtype   : "GET", 
////        hidegrid : false,
//        //rowNum : 10,
//        rownumbers:true,
//       loadonce:true,
//        ajaxGridOptions:  {async:false}, 
//      //  pager : "#paginacion",
////        emptyrecords : "No se encontraron registros para los criterios ingresados",
////        loadtext : "Cargando...",
//        colNames : nombres,
////        sortname: 'tipoAlmacenamiento.id',
////        sortorder: "desc",
//        colModel : columnas,
//       // height:240,
//        height: 200,
//       // autoheight:true,
//        viewrecords : true,
//      // autowidth : true,
//        caption : "",
//        jsonReader : {
//            root : "filas", //la lista de registros a mostrar en el grid
//            page : "pagina", //la pagina actual  
//            total : "total", //total de paginas
//            records : "registros", //numero total de registros
//            repeatitems : false,
//            id : "nro"
//        },
//        gridComplete: function(){
//					      var ids =   jQuery("#gridCompartimiento").jqGrid('getDataIDs'); 
//					      var be,ce;
//					      for(var i=0;i < ids.length;i++){ 
//					          var cl = ids[i];
//					          be="<img src=\""+baseURL+"images/pencil-16.png\"  onclick=\"editarCompartimiento('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Editar\"/>";
//					          //be = "<input style='height:22px;width:20px;' type='button' value='E' onclick=\"jQuery('#rowed2').editRow('"+cl+"');\" />";
//					         
//					//se = "<input style='height:22px;width:20px;' type='button' value='S' onclick=\"jQuery('#rowed2').saveRow('"+cl+"');\" />"; 
//					         // ce = "<input style='height:22px;width:20px;' type='button' value='C' onclick=\"jQuery('#rowed2').restoreRow('"+cl+"');\" />";
//					          jQuery("#gridCompartimiento").jqGrid('setRowData',ids[i],{nro:be}); 
//					      } //+se+ce
//        			   },
//        editurl:  baseURL + "pages/unidadSupervisada/editAlmacenamiento"
//    });
//}
//
//
//
//function editarAlmacenamiento(cl){
//     var se,ce;
//     jQuery('#gridAlmacenamiento').editRow(cl);
//     se="<img src=\""+baseURL+"images/ok-sign-16.png\"  onclick=\"guardarEditAlmacenamiento('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Grabar\"/>";
//     ce="<img src=\""+baseURL+"images/minus-sign-16.png\"  onclick=\"cancelarAlmacenamiento('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Cancelar\"/>";
//    jQuery("#gridAlmacenamiento").jqGrid('setRowData',cl,{nro:se+ce});    
//    
//}
//function cancelarAlmacenamiento(cl){
//     jQuery('#gridAlmacenamiento').restoreRow(cl);
//     var be="<img src=\""+baseURL+"images/pencil-16.png\"  onclick=\"editarAlmacenamiento('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Editar\"/>";
//     jQuery("#gridAlmacenamiento").jqGrid('setRowData',cl,{nro:be});
//         
//}
//function guardarEditAlmacenamiento(cl){
//    //jQuery('#gridAlmacenamientos').saveRow(cl);
//    jQuery("#gridAlmacenamiento").jqGrid('saveRow',cl, checksaveAlmacenamiento);
//      var be="<img src=\""+baseURL+"images/pencil-16.png\"  onclick=\"editarAlmacenamiento('"+cl+"');\"  style=\"cursor: pointer;\" title=\"Editar\"/>";
//     jQuery("#gridAlmacenamiento").jqGrid('setRowData',cl,{nro:be});
//}
//function checksaveAlmacenamiento(result) { 
////    if (result.responseText=="")
////    { 
////        //alert("Update is missing!"); 
////        return false;} 
////    return true; 
////    if(result.resultado===1)
////{ alert(result.mensaje);
////    return false;
////}
////    if(result.esPrincipal!==null){
////                     if(result.esPrincipal===1)
////                       //  alert("s");
////                  $("#cboTiposAlmacenamiento option[value=" + 1 + "]").removeAttr('disabled');
////                 }
//                 return true;
//    }
//function accionAlmacenamiento(id){
//    var consulta="";
//    
//        consulta="<img src=\""+baseURL+"images/delete_16.png\"  onclick=\"eliminarAlmacenamiento2(" + id
//				+ ")\"  style=\"cursor: pointer;\" title=\"Eliminar\"/>";
//      
//      
//    return consulta;
//}
//function accionCompartimiento(id){
//    var consulta="";
//    
//        consulta="<img src=\""+baseURL+"images/file.gif\"  onclick=\"verCompartimientos(" + id
//				+ ")\"  style=\"cursor: pointer;\" title=\"Eliminar\"/>";
//      
//      
//    return consulta;
//}
//function accionElimCompartamiento(nro){
//    var consulta="";
//    consulta="<img src=\""+baseURL+"images/delete_16.png\"  onclick=\"eliminarCompartimiento(" + nro
//				+ ")\"  style=\"cursor: pointer;\" title=\"Eliminar\"/>";           
//    return consulta;
//}
//function accionProducto(id){
//    var consulta="";    
//    consulta="<img src=\""+baseURL+"images/file.gif\"  onclick=\"verProductos(" + id
//			+ ")\"  style=\"cursor: pointer;\" title=\"Eliminar\"/>";           
//    return consulta;
//}
//
//function eliminarCompartimiento(nroComp){
//	$data = "numero="+nroComp;
//	$data += "&almacenamiento.numero="+$("#nroAlmacenamiento").val();
//	$.ajax({
//        url: baseURL + 'pages/unidadSupervisada/eliminarCompartimiento',
//        type: "get",
//        async: false,
//        data: $data,					
//        success: function(data){                  
//		            if(data.resultado === 0){
//		              //  alert("ss");
//		//                 if(data.esPrincipal!==null){
//		//                     if(data.esPrincipal===1)
//		//                  $("#cboTiposAlmacenamiento option[value=" + 1 + "]").attr('disabled','disabled');
//		//                 }
//		            	procesarGridCompartimiento();  			                 			              
//		            } else{
//		            	alert("error al eliminar");
//	            	}
//        		}
// });
//}
//function eliminarAlmacenamiento2(nroAlm) {		
//	 $.ajax({
//	        url: baseURL + 'pages/unidadSupervisada/eliminarAlmacenamiento',
//	        type: "get",
//	        async: false,
//	        data: { numero: nroAlm},
//			//        data: {
//			//           idTipo : $("#cboTiposAlmacenamiento").val()	,
//			//           nombreTipo :$("#cboTiposAlmacenamiento option:selected").text(),
//			//           nroAlmacenamiento: $("#txtAlmacenamiento").val()
//			//                        
//			//        },					
//	        success: function(data){                  
//			            if(data.resultado === 0){
//			//                 alert("ss");
//			//                 if(data.esPrincipal!==null){
//			//                     if(data.esPrincipal===1)
//			//                  $("#cboTiposAlmacenamiento option[value=" + 1 + "]").attr('disabled','disabled');
//			//                 }
//			                 procesarGridAlmacenamiento();  			                 			              
//			            } else{
//			            	alert("error al eliminar");
//		            	}
//	        		}
//     });
//}
//
//function verCompartimientos(nro){	
//    $("#dialogCompartimiento").dialog("open");
//    $("#nroAlmacenamiento").val(nro);    
//    procesarGridCompartimiento();
//}
//
//var $itemsProductos = [];
//function verProductos(nroCompartimiento){
//	nroAlmacenamiento = $("#nroAlmacenamiento").val();
//	$parameters="numeroAlmacenamiento="+nroAlmacenamiento+"&numeroCompartimiento="+nroCompartimiento;	
//	var pickList=	"<select id='pickProductos' class='pickProductos' name='pickProductos' multiple='multiple'>"+
//					"</select>";
//	$("#dialogProductoContent").html(pickList);			
//	$itemsProductos = [];
//	
////	$.ajax({url : baseURL + "pages/unidadSupervisada/findProductosPorCompartimiento",
////			type : "get",
////			data : $parameters,
////			success : function(response) {							
////						if (!response.error) {
////						      if(response.listaProductoIzquierda){			    	  
////						    	  $.each(response.listaProductoIzquierda, function( index, fila ) {
////						    		    $item = {
////						    			   value:    fila.id,
////						    			   label:    fila.nombreLargo,
////						    			   selected: false
////						    			};
////						    		    $itemsProductos.push($item);
////						    	  });		                	  
////						      }
////						      if(response.listaProductoDerecha){			    	  
////						    	  $.each(response.listaProductoDerecha, function( index, fila ) {
////						    		  	$item = {
////						    			   value:    fila.id,
////						    			   label:    fila.nombreLargo,
////						    			   selected: true
////						    			};
////						    		  	$itemsProductos.push($item);
////						    	  });			    	  
////						      }	
////						      
////						      $("#pickProductos").pickList({
////							  		sourceListLabel: "Disponibles",
////							  	    targetListLabel: "Seleccionados",
////							  });	    
////						      
////						      $.each($itemsProductos, function( index, item ) {
////						      	$("#pickProductos").pickList("insert",
////						      			item
////						  		);
////						      });    							      							      							      							     
////						      $("#dialogProducto").dialog("open");
////						} 
//////							else {									
//////							}
////					},
////			error:  function(xhr, ajaxOptions, thrownError) {
////				        alert(xhr.status);
////				        alert(thrownError);
////				    }			
////	});
//	
//	
//	$.ajax({url : baseURL + "pages/unidadSupervisada/findProductosPorCompartimiento",
//		type : "get",
//		data : $parameters,
//		success : function(response) {							
//					if (!response.error) {
//						  $pickList =   "<div id='pickProductos'>"+  
//									    "<select id='pickSourceProductos' name='source'>"+  						    
//					    			    "</select>"+  
//					    			    "<select id='pickTargetProductos' name='target'>"+  
//					    			    "</select>"+  
//									    "</div>"; 
//						  $itemsIzquierda = "";
//						  $itemsDerecha = "";
//					      if(response.listaProductoIzquierda){			    	  
//					    	  $.each(response.listaProductoIzquierda, function( index, fila ) {					    		    
//					    		  $itemsIzquierda += "<option value='"+fila.id+"'>"+fila.nombreLargo+"</option>";					    		    
//					    	  });		                	  
//					      }
//					      if(response.listaProductoDerecha){			    	  
//					    	  $.each(response.listaProductoDerecha, function( index, fila ) {
//					    		  $itemsDerecha += "<option value='"+fila.id+"'>"+fila.nombreLargo+"</option>";	
//					    	  });			    	  
//					      }	
//					      $("#dialogProductoContent").html($pickList);
//					      $("#pickSourceProductos").html($itemsIzquierda);
//					      $("#pickTargetProductos").html($itemsDerecha);
//
//					  	  $('#pickProductos').puipicklist({  	  
//						      sourceCaption: 'Disponibles',  
//						      targetCaption: 'Seleccionados'	      
//						  }); 						      					       
//					      					        							      							      							      							   
//					      $("#dialogProducto").dialog("open");
//					} 
////						else {									
////						}
//				},
//		error:  function(xhr, ajaxOptions, thrownError) {
//			        alert(xhr.status);
//			        alert(thrownError);
//			    }			
//	});
//	
//	
//	
//	
//	
//
//    
//}
//
//function initPopupsCompartimiento(){
//    $("#dialogCompartimiento").dialog({
//		resizable: false,
//		draggable: false,
//		autoOpen: false,
//		height:400,
//		width: 700,
//                title:"Compartimiento",
//		modal: true,
//		buttons: {
//			"Aceptar": function(){
//				$(this).dialog("close");
//                                $("#txtAseguradora").val($("#cboAseguradora option:selected").text());
//				$.get(baseURL+ accion,$("#formPoliza").serialize(),function(data) {
//					if(data.resultado == 0){
//						alert("Registro ingresado correctamente");
//						procesarGridPolizas();
//                                                 $('#btnAgregarPoliza').puibutton({  
//                                                    icon: 'ui-icon-plusthick'  
//                                                  });
//					} else{
//						alert("No se pudo registrar.");
//					}
//				});
//			},
//			"Cancelar": function(){
//				$(this).dialog("close");
//			}
//		}
//	});
//    $("#dialogProducto").dialog({
//		resizable: false,
//		draggable: false,
//		autoOpen: false,
//		height:400,
//		width: 400,
//        title: "Productos",
//		modal: true,
//		buttons: {
//					"Aceptar": 	function(){
//									$(this).dialog("close");
//									nroAlmacenamiento = $("#nroAlmacenamiento").val();
//									$parameters="numeroAlmacenamiento="+nroAlmacenamiento+"&numero="+nroCompartimiento;
//									$("#pickTargetProductos option").each(function( index ) {
////										  console.log( index + ": " + $( this ).text() );
//										$parameters+= "&productos[" + index + "].idProducto="+$(this).val();
//										$parameters+= "&productos[" + index + "].descripcionProducto="+$(this).text();										
//									});
////									$parameters+= "&listaCamposPlantilla[" + count + "].idPlantilla=" + idPlantilla;
//									$.ajax({url : baseURL + "pages/unidadSupervisada/guardarProductos",
//										type : "get",
//										data : $parameters,
//										success : function(response) {	
//														if(response.resultado == 0){
//															alert("Registro ingresado correctamente");
//															procesarGridCompartimiento();	
//															$(this).dialog("close");
//														} else{
//															alert("No se pudo registrar.");
//														}
//														
////													if (!response.error) {
////														  $pickList =   "<div id='pickProductos'>"+  
////																	    "<select id='pickSourceProductos' name='source'>"+  						    
////													    			    "</select>"+  
////													    			    "<select id='pickTargetProductos' name='target'>"+  
////													    			    "</select>"+  
////																	    "</div>"; 
////														  $itemsIzquierda = "";
////														  $itemsDerecha = "";
////													      if(response.listaProductoIzquierda){			    	  
////													    	  $.each(response.listaProductoIzquierda, function( index, fila ) {					    		    
////													    		  $itemsIzquierda += "<option value='"+fila.id+"'>"+fila.nombreLargo+"</option>";					    		    
////													    	  });		                	  
////													      }
////													      if(response.listaProductoDerecha){			    	  
////													    	  $.each(response.listaProductoDerecha, function( index, fila ) {
////													    		  $itemsDerecha += "<option value='"+fila.id+"'>"+fila.nombreLargo+"</option>";	
////													    	  });			    	  
////													      }	
////													      $("#dialogProductoContent").html($pickList);
////													      $("#pickSourceProductos").html($itemsIzquierda);
////													      $("#pickTargetProductos").html($itemsDerecha);
////
////													  	  $('#pickProductos').puipicklist({  	  
////														      sourceCaption: 'Disponibles',  
////														      targetCaption: 'Seleccionados'	      
////														  }); 						      					       
////													      					        							      							      							      							   
////													      $("#dialogProducto").dialog("open");
////													} 
//////														else {									
//////														}
//												},
//										error:  function(xhr, ajaxOptions, thrownError) {
//											        alert(xhr.status);
//											        alert(thrownError);
//											    }			
//									});
////					                                $("#txtAseguradora").val($("#cboAseguradora option:selected").text());
////									$.get(baseURL+ accion,$("#formPoliza").serialize(),function(data) {
////										if(data.resultado == 0){
////											alert("Registro ingresado correctamente");
////											procesarGridPolizas();
////					                                                 $('#btnAgregarPoliza').puibutton({  
////					                                                    icon: 'ui-icon-plusthick'  
////					                                                  });
////										} else{
////											alert("No se pudo registrar.");
////										}
////									});
//								},
//					"Cancelar": function(){
//									$(this).dialog("close");
//								}
//				}
//	});
//}
