var mantenimientoDatosTecnicosLocal = ( function(){
	// Private variables / properties
	var path = "pages/unidadSupervisada/moduloDatosTecnicoLocalVenta";
	var cantProductos = 0;
	var datosCargados = false;
	
	
	var productos = new Array();
	
	// Public Methods
	function inicializarValores(){
//		alert('inicializarValores');
		if(!datosCargados){
			$.get(baseURL  + path + "/obtenerProductos", null, function(data) {
				if (data.resultado === 0) {
					cantProductos = data.productos.length;
					for(var x = 0; x < cantProductos; x++){
						var tdProducto = '<td align="center">';
						tdProducto += '<div style="float:left; margin-right:30px;">';
						tdProducto += '<input id="new_chProd'+x+'" type="checkbox" name="productos['+x+'].idProducto" value="'+data.productos[x].idProducto+'">';
						tdProducto += '<label for="new_chProd'+x+'" class="checkbox">'+data.productos[x].nombreCorto+'</label>';
						tdProducto += '</div>';
						tdProducto += '</td>';
						$('#trProductos').append(tdProducto);
						
						productos[data.productos[x].idProducto] = "new_chProd"+x;
					}
					$('#new_txtIdUnidadMedida').val(data.unidadMedida.idUnidadMedida);
					$('#new_txtDescipcionUnidadMedida').val(data.unidadMedida.nombreLargo);
					$('#new_txtDescipcionUnidadMedidaShow').val(data.unidadMedida.nombreLargo);
					datosCargados = true;
					
					/////////////////////////////////////////////////////////////////////////////////////////
					if(modo > 0){
//						alert('cargado productos');
						//cargar productos unidad supervisada
						$.get(baseURL  + path + "/obtenerProductosUnidadSupervidad", null, function(data) {
							if (data.resultado == 0) {
								var cantProductosUnidad = data.productosUnidadSupervisada.length;
								for(var x = 0; x < cantProductosUnidad; x++){
									if(productos[data.productosUnidadSupervisada[x].idProducto] != null){
										var id = productos[data.productosUnidadSupervisada[x].idProducto];
										$('#'+id).attr("checked",'checked');
									}
								}
								if(data.cantidad != undefined){
									$('#new_txtCapacidadTotalITF').val(data.cantidad);
								}
							} else {
								mensajeGrowl("error", "Error", data.mensaje);
							}
						});
					} 
					if(modo == 2){
//						alert('cargado productos - disabled');
						for(var x=0; x<cantProductos; x++){
							$('#new_chProd'+x).attr('disabled','disabled');	
						}
					}
					/////////////////////////////////////////////////////////////////////////////////////////
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});
			
			var numericOptions = {
				allowMinus   : false,
				allowThouSep : false
			};
			
			var alphaNumOptions = {
					allowNumeric  : true,
					allowLatin    : true,
					allowUpper    : true,
					allowLower    : false,
					allowCaseless : true,
					allowOtherCharSets : false,
					allowSpace    : true
//							forceUpper    : true, 
				};
			
			$("#new_txtCapacidadTotalITF").numeric(numericOptions);
			
			
		}
	}
	
	function fieldsetDatosTecnicosLocal(){
		dialogGuardarDatosTecnicos();
	}
	
	function dialogGuardarDatosTecnicos(){
		$("#btnGuardarDatosTecnicos").click(function(){
			var validar = $('#formDatosTecnicosLocal').validateAllForm("#divMensajeValidacionCreacionDatosTecnicosLocal");
			if(validar){
				validar = false;
				for(var x = 0; x < cantProductos; x++){
					validar = $("#new_chProd"+x).is(':checked');
					if(validar){
						break;
					}
				}
				if(!validar){
					mensajeGrowl("error", "Error", "Se debe elegir por lo menos un Producto.");	
				}
			}
			if (validar){
				$("#dialogConfirmacionGuardarDatosTecnicos").dialog("open");	
			}
		});
		var idDialog = "dialogConfirmacionGuardarDatosTecnicos";
		$('#' + idDialog).dialog({
			resizable : false,
			draggable : false,
			autoOpen : false,
			height : "auto",
			width : "auto",
			dialogClass : 'dialogConfirmacion',
			modal : true
		});
		
		$('#' + idDialog + ' .btnConfirmacionSi').click(function() {
			var productos = "";
			for(var x = 0; x < cantProductos; x++){
				productos +="productos["+x+"].idProducto="+$("#new_chProd"+x).val()+"&productos["+x+"].seleccionado="+$("#new_chProd"+x).is(':checked')+"&";	
			}
			if(productos != ""){
				productos = productos.substring(0,productos.length-1);	
			}
			$data = { capacidad 		: $("#new_txtCapacidadTotalITF").val(),
					  idUnidadMedida 	: $("#new_txtIdUnidadMedida").val()
					};
			
			$.get(baseURL  + path + "/guardarProductos?"+productos, $data, function(data) {
				if (data.resultado === 0) {
					$("#" + idDialog).dialog("close");
					mensajeGrowl("info", "Registro ingresado correctamente", "");
				} else {
					$("#" + idDialog).dialog("close");
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});			
		});
		
		$('#' + idDialog + ' .btnConfirmacionNo').click(function() {
			$("#" + idDialog).dialog("close");
		});
	}
	
	// Public API
	return {
		inicializarValores:inicializarValores,
		fieldsetDatosTecnicosLocal:fieldsetDatosTecnicosLocal
	};
})();

	

var moduloCertificadoConformidad = ( function(){
	// Private variables / properties
//	var path = "pages/unidadSupervisada";
	var path = "pages/unidadSupervisada/moduloDatosTecnicoLocalVenta";
	
	var alphaOptions = {
	   allowNumeric  : false,
	   allowLatin    : true,
	   allowUpper    : true,
	   allowLower    : false,
	   allowCaseless : true,
	   allowOtherCharSets : false,
	   allowSpace    : true,
	   allow		  : 'Ññ'
	//   forceUpper    : true, 
	  };   
	
	  var numericOptions = {
		  allowMinus   : false,
	      allowThouSep : false
	  };
	  
	  var numericOnlyOptions = {
			  allowMinus   : false,
		      allowThouSep : false,
		      allowDecSep  : false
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
	function fieldsetCertificados(){
		btnAgregarCertificado();
		procesarGridCertificado();
	}
	function dialogNuevoCertificado(){
		
		$("#new_txtCodigoCertificado").alphanum(codigo);
		$("#new_txtCapacidadTotal").numeric(numericOptions);
		$("#new_aucPlantaEnvasadora").alphanum(alphaOptions);
		$("#new_txtNombreFirmante").alphanum(alphaOptions);
		$("#new_txtDniFirmante").numeric(numericOnlyOptions);
		$("#new_txtDescripcion").alphanum(alphaOptions);
		
		$("#new_txtDniFirmante").attr('maxlength','8');
		$("#new_txtCapacidadTotal").attr('maxlength','8');
		
		calendarInicioFin('new_dtpFechaEmision','new_dtpFechaVencimiento');
		$("#new_aucPlantaEnvasadora").autocomplete({
	      appendTo: "#dialogNuevoCertificado",
	      minLength: 1,
	      delimiter: ",",
	      source: function (request, response) {
          $.getJSON(baseURL + path + "/findPlantasEnvasadoras", request, function(result) {
             response($.map(result, function(item) {
                  return {
                      // following property gets displayed in drop down
                      label: item.razonSocial,
                      // following property gets entered in the textbox
                      value: item.razonSocial,
                      // following property is added for our own use
                      id: item.idPlantaEnvasadora
                  };
              	}));
          	 });
	      },
	    //define select handler
	      select : function(event, ui) {
	    	  if (ui.item) {
	    		  event.preventDefault();
	    		  $("#new_aucIdPlantaEnvasadora").val(ui.item.id);
	    		  $("#new_aucPlantaEnvasadora").val(ui.item.label);
	    		  $data = { idPlantaEnvasadora : ui.item.id };
	    		  $.get(baseURL  + path + "/obtenerMarcar", $data, function(data) {
	  				if (data.resultado === 0) {
	  					$("#new_txtSigno").val(data.marca.signo);
	  					$("#new_txtColor").val(data.marca.color);
	  				} else {
	  					mensajeGrowl("error", "Error", data.mensaje);
	  				}
	  			});	
	            return false;
	          }
	      },
		    
	      change: function(event,ui){
//		    	  $(this).val((ui.item ? ui.item.label : ""));
//		    	  if(ui.item){
//		    		  $("#new_aucIdPlantaEnvasadora").val(ui.item.idPlantaEnvasadora);
//		    	  }else{
//		    		  $("#new_aucIdPlantaEnvasadora").val("");
//		    	  }
	    		}	
	      
	    });
		btnCrearCertificado();
		btnCerrarDlgNuevo();
		dialog('dialogNuevoCertificado', null, false, 'dialogNuevo');
		$('#dialogNuevoCertificado').on("dialogopen", function(event, ui) {
			$("#new_txtCodigoCertificado").val('');
	    	$("#new_dtpFechaEmision").val('');
	    	$("#new_dtpFechaVencimiento").val('');
	    	$("#new_aucPlantaEnvasadora").val('');
	    	$("#new_txtSigno").val('');
	    	$("#new_txtSignoHidden").val('');
	    	$("#new_txtColor").val('');
	    	$("#new_txtColorHidden").val('');
	    	$("#new_txtCapacidadTotal").val('');
	    	$("#new_txtNombreFirmante").val('');
	    	$("#new_txtDniFirmante").val('');
	    	$("#new_txtDescripcion").val('');
	    	$("#new_dtpFechaEmision").datepicker("option","maxDate",null);
	    	$("#new_dtpFechaVencimiento").datepicker("option","minDate",null);
		});
	}
	function dialogConfirmacionNuevoCertificado(){
		btnConfirmacionNuevoSi();
		btnConfirmacionNuevoNo();
		dialog('dialogConfirmacionNuevoCertificado', null, false, 'dialogConfirmacion');
	}
	function dialogVerCertificado(){
		btnCerrarDlgDetalle();
		dialog('dialogVerCertificado', null, false, 'dialogDetalle');
	}
	function dialogEditarCertificado(){
		$("#edt_txtCodigoCertificado").alphanum(codigo);
		$("#edt_txtCapacidadTotal").numeric(numericOptions);
		$("#edt_aucPlantaEnvasadora").alphanum(alphaOptions);
		$("#edt_txtNombreFirmante").alphanum(alphaOptions);
		$("#edt_txtDniFirmante").numeric(numericOnlyOptions);
		$("#edt_txtDescripcion").alphanum(alphaOptions);
		
		$("#edt_txtDniFirmante").attr('maxlength','8');
		$("#edt_txtCapacidadTotal").attr('maxlength','8');
		
		calendarInicioFin('edt_dtpFechaEmision','edt_dtpFechaVencimiento');
		$("#edt_aucPlantaEnvasadora").autocomplete({
	      source: baseURL + path + "/findPlantasEnvasadoras",
	      appendTo: "#dialogEditarCertificado",
	      minLength: 1,
	      delimiter: ",",
	      source: function (request, response) {
          $.getJSON(baseURL + path + "/findPlantasEnvasadoras", request, function(result) {
             response($.map(result, function(item) {
                  return {
                      // following property gets displayed in drop down
                      label: item.razonSocial,
                      // following property gets entered in the textbox
                      value: item.razonSocial,
                      // following property is added for our own use
                      id: item.idPlantaEnvasadora
                  };
              	}));
          	 });
	      },
	    //define select handler
	      select : function(event, ui) {
	    	  if (ui.item) {
	    		  event.preventDefault();
	    		  $("#edt_aucIdPlantaEnvasadora").val(ui.item.id);
	    		  $("#edt_aucPlantaEnvasadora").val(ui.item.label);
	    		  $data = { idPlantaEnvasadora : ui.item.id };
	    		  $.get(baseURL  + path + "/obtenerMarcar", $data, function(data) {
	  				if (data.resultado === 0) {
	  					$("#edt_txtSigno").val(data.marca.signo);
	  					$("#edt_txtColor").val(data.marca.color);
	  				} else {
	  					mensajeGrowl("error", "Error", data.mensaje);
	  				}
	  			});	
	            return false;
	          }
	      }
	    });
		btnEditarCertificado();
		btnCerrarDlgEditar();
		dialog('dialogEditarCertificado', null, false, 'dialogEditar');
	}
	function dialogConfirmacionEditarCertificado(){
		btnConfirmacionEditarSi();
		btnConfirmacionEditarNo();
		dialog('dialogConfirmacionEditarCertificado', null, false, 'dialogConfirmacion');
	}
	function verCertificado(idCertificadoConformidad){
		$.getJSON(baseURL + path + "/findCertificado", {
			idCertificadoConformidad : idCertificadoConformidad,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
				$('#det_txtCodigoCertificado').val(data.certificado.codigoCertificado);
				$('#det_dtpFechaEmision').val(fecha(data.certificado.fechaEmision));
				$('#det_dtpFechaVencimiento').val(fecha(data.certificado.fechaVencimiento));
				$('#det_aucPlantaEnvasadora').val(data.certificado.nombrePlanta);
				$('#det_txtSigno').val(data.certificado.signoPlanta);
				$('#det_txtColor').val(data.certificado.colorPlanta);
				$('#det_txtCapacidadTotal').val(data.certificado.capacidadTotal);
				$('#det_txtNombreFirmante').val(data.certificado.nombreFirmante);
				$('#det_txtDniFirmante').val(data.certificado.dniFirmante);
				$('#det_txtDescripcion').val(data.certificado.descripcion);
				$('#dialogVerCertificado').dialog('open');
			} else {
				mensajeGrowl("error", "Error", "No se pudo Obtener los datos Correctamente");
			}
		});
	}
	function editarCertificado(idCertificadoConformidad){
		$.getJSON(baseURL + path + "/findCertificado", {
			idCertificadoConformidad : idCertificadoConformidad,
			ajax : 'true'
		}, function(data) {
			if (data.resultado === 0) {
//				$('#edt_txtIndexCertificado').val(index);
				$('#edt_txtIdCertificado').val(data.certificado.idCertificadoConformidad);
				$('#edt_txtCodigoCertificado').val(data.certificado.codigoCertificado);
				$('#edt_dtpFechaEmision').datepicker("setDate",fecha(data.certificado.fechaEmision));
				$('#edt_dtpFechaVencimiento').datepicker("setDate",fecha(data.certificado.fechaVencimiento));
				$("#edt_dtpFechaEmision").datepicker("option","maxDate",fecha(data.certificado.fechaVencimiento));
	        	$("#edt_dtpFechaVencimiento").datepicker("option","minDate",fecha(data.certificado.fechaEmision));
	        	$('#edt_txtCapacidadTotal').val(data.certificado.capacidadTotal);
	        	$('#edt_aucPlantaEnvasadora').val(data.certificado.nombrePlanta);
	        	$('#edt_aucIdPlantaEnvasadora').val(data.certificado.idPlanta);
	        	$('#edt_txtSigno').val(data.certificado.signoPlanta);
	        	$('#edt_txtSignoHidden').val(data.certificado.signoPlanta);
	        	$('#edt_txtColor').val(data.certificado.colorPlanta);
	        	$('#edt_txtColorHidden').val(data.certificado.colorPlanta);
				$('#edt_txtNombreFirmante').val(data.certificado.nombreFirmante);
				$('#edt_txtDniFirmante').val(data.certificado.dniFirmante);
				$('#edt_aucEstado').val(data.certificado.estado);
				$('#edt_txtDescripcion').val(data.certificado.descripcion);
				
				$('#dialogEditarCertificado').dialog('open');
			} else {
				//mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}	
	function eliminarCertificado(idCertificadoConformidad){
		$("#dcect_idCertificadoConformidad").val(idCertificadoConformidad);
		$("#dialogConfirmacionEliminarCertificado").dialog("open");
	}
	//eog
	function dialogEliminarCertificado(){
		$('#dialogConfirmacionEliminarCertificado').dialog({
			resizable: false,
	        draggable: false,
	        autoOpen: false,
	        height: "auto",
	        width: "auto",
	        dialogClass: 'dialogConfirmacion',
	        modal: true
	    });
		$('#dialogConfirmacionEliminarCertificado .btnConfirmacionSi').click(function(){			
			$("#dialogConfirmacionEliminarCertificado").dialog("close");			
			$data = {idCertificadoConformidad: $("#dcect_idCertificadoConformidad").val()};
			$.post(baseURL + path + "/eliminarCertificado", $data, function(data) {
				if (data.resultado === 0) {					
					mensajeGrowl("info", "Registro eliminado correctamente", "");
					$("#gridCertificados").trigger("reloadGrid");						
				} else {
					mensajeGrowl("error", "Error", "error");
				}					
			}); 										
		});
		$('#dialogConfirmacionEliminarCertificado .btnConfirmacionNo').click(function(){
			$("#dialogConfirmacionEliminarCertificado").dialog("close");
		});
	}
	// Private Methods
	function btnAgregarCertificado(){
		$('#btnMostrarNuevoCertificado').click(function() {  
	    	$('#dialogNuevoCertificado').dialog('open');
	    });
	}
	function procesarGridCertificado(){
		var colNames = ['ID','Código Certificado','Planta Envasadora','Capacidad Total','Fecha Emisión','Fecha Vencimiento','Activo'];
		var colModel = [ 
		    {name : "idCertificadoConformidad", width : 50, sortable : false, hidden: true, align : "center"},
		    {name : "codigoCertificado", width : 150, sortable : false, hidden: false, align : "center"},
	        {name : "nombrePlanta", width : 150, sortable : false, hidden: false, align : "center"},
	        {name : "capacidadTotal", width : 150, sortable : false, hidden: false, align : "center"},
	        {name : "fechaEmision", width : 150, sortable : false, hidden: false, align : "center", formatter: fecha},
	  	  	{name : "fechaVencimiento", width : 150, sortable : false, hidden: true, align : "center", formatter: fecha},
	  	  	{name : "activo", width : 100, sortable : false, hidden: true, align : "center"}
	  	];
		var url = baseURL + path + "/findCertificados";
		var grid = jqgridRemote("gridCertificados", false, null, colNames, colModel, url, null, "idCertificadoConformidad", "", null);
		grid.jqGrid('setGridParam', 
			{ onRightClickRow: function(rowid, iRow, iCol, e){
	        	$("#linkVerCertificado").attr('onClick', "moduloCertificadoConformidad.verCertificado("+rowid+")");
	        	$('#linkEditarCertificado').attr('onClick', "moduloCertificadoConformidad.editarCertificado("+rowid+")");
	        	$('#linkEliminarCertificado').attr('onClick', "moduloCertificadoConformidad.eliminarCertificado("+rowid+")");
			} } );
		grid.jqGrid('setGridParam',{
			onSelectRow: function(rowid, status) {
					if (!status){
						grid.resetSelection();
		        	}
		        } 
			} 
		);
		$('#contextMenuCertificados').puicontextmenu({  
	 	   target:$('#gridCertificados')  
		});
	}
	function btnCrearCertificado(){
		$('#btnCrearCertificado').click(function() {
			var validar = $("#formNuevoCertificado").validateAllForm("#divNewMensajeValidacionCertificado");
			if(validar){
				if($("#new_aucIdPlantaEnvasadora").val() == ""){
					mensajeGrowl("error", "Error", "Debe escoger una Planta de Envasadora valida");
				}else{
					mostrarDialogConfirmacionDatosTecnicosLocalVenta('dialogConfirmacionNuevoCertificado','¿Esta seguro de guardar el certificado?');	
				}
			}
		});
	}
	function btnCerrarDlgNuevo(){
		$('#btnCerrarNuevoCertificado').click(function() { 
			$('#dialogNuevoCertificado').dialog('close');
	    });
	}
	function btnConfirmacionNuevoSi(){
		$('#btnConfirmacionNuevoCertificadoSi').click(function(){
			$("#dialogConfirmacionNuevoCertificado").dialog("close");
			$.get(baseURL  + path + "/crearCertificado", $("#formNuevoCertificado").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogNuevoCertificado').dialog('close');
					mensajeGrowl("success", "Certificado ingresado correctamente", "");
					$("#gridCertificados").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionNuevoNo(){
		$('#btnConfirmacionNuevoCertificadoNo').click(function(){
			$("#dialogConfirmacionNuevoCertificado").dialog("close");
		});
	}
	function btnCerrarDlgDetalle(){
		$('#btnCerrarVerCertificado').click(function() { 
			$('#dialogVerCertificado').dialog('close');
	    });
	}
	function btnEditarCertificado(){
		$('#btnEditarCertificado').click(function() {
			var validar = $('#formEditarCertificado').validateAllForm("#divEditMensajeValidacionCertificado");
			if(validar){
				if($("#edt_aucIdPlantaEnvasadora").val() == ""){
					mensajeGrowl("error", "Error", "Debe escoger una Planta de Envasadora valida");
				}else{
					$("#dialogConfirmacionEditarCertificado").dialog("open");
					mostrarDialogConfirmacionDatosTecnicosLocalVenta('dialogConfirmacionEditarCertificado','¿Esta seguro de guardar el certificado?');	
				}
			}
		});
	}
	function btnCerrarDlgEditar(){
		$('#btnCerrarEditarCertificado').click(function() { 
			$('#dialogEditarCertificado').dialog('close');
	    });
	}
	function btnConfirmacionEditarSi(){
		$('#btnConfirmacionEditarCertificadoSi').click(function(){
			$("#dialogConfirmacionEditarCertificado").dialog("close");
			$.get(baseURL  + path + "/editarCertificado", $("#formEditarCertificado").serialize(), function(data) {
				if (data.resultado === 0) {
					$('#dialogEditarCertificado').dialog('close');
					mensajeGrowl("success", "Certificado editado correctamente", "");
					$("#gridCertificados").trigger("reloadGrid");
				} else {
					mensajeGrowl("error", "Error", data.mensaje);
				}
			});	
		});
	}
	function btnConfirmacionEditarNo(){
		$('#btnConfirmacionEditarCertificadoNo').click(function(){
			$("#dialogConfirmacionEditarCertificado").dialog("close");
		});
	}
	function validarCertificado(prefijo){
		var codCertificado =$("#"+prefijo+"txtCodigoCertificado").val();
		var fecEmision = $("#"+prefijo+"dtpFechaEmision").datepicker("getDate");
		var fecVencimiento = $("#"+prefijo+"dtpFechaVencimiento").datepicker("getDate");
		var capTotal = $("#"+prefijo+"txtCapacidadTotal").val();
		var nombreFirmante = $("#"+prefijo+"txtNombreFirmante").val();
		var dniFirmante =$("#"+prefijo+"txtDniFirmante").val();
		
		if (codCertificado == ""){
			return "Debe ingresar un código de certificado";
		}
		if (fecEmision == null){
			return "Debe seleccionar una fecha de emisión";
		}
		if (fecVencimiento == null){
			return "Debe seleccionar una fecha de vencimiento";
		}
		if (fecEmision > fecVencimiento){
			return "Fecha de emisión debe ser anterior a fecha de vencimiento";
		}
		if (capTotal == ""){
			return "Debe ingresar la capacidad total";
		}
		if (nombreFirmante == ""){
			return "Debe ingresar un nombre de firmante";
		}
		if (dniFirmante == ""){
			return "Debe ingresar un DNI de firmante";
		}
		return "";
	}
	
	function setValoresDetalle(){
		
	}
	
	// Public API
	return {
		fieldsetCertificados:fieldsetCertificados,
		dialogNuevoCertificado:dialogNuevoCertificado,
		dialogConfirmacionNuevoCertificado:dialogConfirmacionNuevoCertificado,
		dialogVerCertificado:dialogVerCertificado,
		dialogEditarCertificado:dialogEditarCertificado,
		dialogConfirmacionEditarCertificado:dialogConfirmacionEditarCertificado,
		verCertificado:verCertificado,
		editarCertificado:editarCertificado,
		eliminarCertificado:eliminarCertificado,
		dialogEliminarCertificado: dialogEliminarCertificado
	};
})();

$(function(){
//	//Informes Tecnicos
	mantenimientoDatosTecnicosLocal.fieldsetDatosTecnicosLocal();
	
	//Certificados
	moduloCertificadoConformidad.fieldsetCertificados();
	moduloCertificadoConformidad.dialogNuevoCertificado();
	moduloCertificadoConformidad.dialogConfirmacionNuevoCertificado();
	moduloCertificadoConformidad.dialogVerCertificado();
	moduloCertificadoConformidad.dialogEditarCertificado();
	moduloCertificadoConformidad.dialogConfirmacionEditarCertificado();
	moduloCertificadoConformidad.dialogEliminarCertificado();
});

function mostrarDialogConfirmacionDatosTecnicosLocalVenta(idDialog,mensajeDialog){
	$("#"+idDialog+" #mensaje").html(mensajeDialog);
	$("#"+idDialog).dialog("open");
}
