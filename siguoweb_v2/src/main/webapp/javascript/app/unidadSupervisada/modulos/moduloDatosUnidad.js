var mantenimientoUnidad = (function() {
	// Private variables / properties
	// var path = "pages/unidadSupervisada";
	var path = "pages/moduloDatosUnidadSupervisada";
	
	var alphaOptions = {
			   allowNumeric  : false,
			   allowLatin    : true,
			   allowUpper    : true,
			   allowLower    : false,
			   allowCaseless : true,
			   allowOtherCharSets : false,
			   allowSpace    : true,
			   allow		  : 'Ñ.-'
			//   forceUpper    : true, 
			  };   
	
	// Public Methods
	function fieldsetUnidad() {
		$("#du_observaciones").alphanum(alphaOptions);
		$("#du_nombreComercial").alphanum(alphaOptions);
		
		if (actividadConfiguracion.tieneDireccion == 'true') {
			$("#lblDireccion").html(actividadConfiguracion.nameTipoDireccion);
			btnNuevaDireccionUnidad();
			procesarGridDireccionesUnidad();
			dialogEliminarDireccionUnidad();
		} else {
			$("#btnNuevaDireccionUnidad").hide();
			$("#gridDireccionesUnidad").hide();
			$("#contextMenuDireccionesUnidad").hide();
		}
		guardarDatosUnidad();
		if (modo == 1) {
			$("#du_observaciones").prop("disabled", true);
		}
	}
	function verDireccionUnidad(idDireccionUnidadSupervisada) {
		var URL = baseURL + path + "/openDialogDetalleDireccionUnidad";
		$.get(URL, {
			idDireccionUnidadSupervisada : idDireccionUnidadSupervisada, tipoActividad: actividadConfiguracion.tipoActividad
		}, function(data) {
			$("#containerDlgCreacionDetalleEdicionDireccion").html(data);
		});
	}
	function editarDireccionUnidad(idDireccionUnidadSupervisada) {
		var URL = baseURL + path + "/openDialogEdicionDireccionUnidad";
		$.get(URL, {idDireccionUnidadSupervisada : idDireccionUnidadSupervisada, tipoActividad: actividadConfiguracion.tipoActividad}, function(data) {
			$("#containerDlgCreacionDetalleEdicionDireccion").html(data);
		});
	}
	function eliminarDireccionUnidad(index) {
		$(".hidden_idDireccionUnidad").val(index);
		$("#dialogConfirmacionEliminarDireccionUnidad").dialog("open");
	}

	function nuevaCoordenadaUnidad(idDireccionUnidadSupervisada){		
		var URL = baseURL + path + "/openDialogNuevaCoordenadaUnidad";		
		$.get(URL,{ idDireccionUnidadSupervisada: idDireccionUnidadSupervisada },function(data){			
		    $("#containerDlgCreacionDetalleEdicionCoordenadaUnidad").html(data);
		});
	}
	
	/* dmedrano */
	function editarCoordenadaUnidad(idDireccionUnidadSupervisada) {
		var URL = baseURL + path + "/openDialogEdicionCoordenadaUnidad";
		$.get(URL, { idDireccionUnidadSupervisada : idDireccionUnidadSupervisada },	function(data) {
			$("#containerDlgCreacionDetalleEdicionCoordenadaUnidad").html(data);
		});
	}
	function verCoordenada(idDireccionUnidadSupervisada) {
		var URL = baseURL + path + "/openDialogDetalleCoordenadaUnidad";
		$.get(URL, {
			idDireccionUnidadSupervisada : idDireccionUnidadSupervisada
		},
				function(data) {
					$("#containerDlgCreacionDetalleEdicionCoordenadaUnidad").empty();
					$("#containerDlgCreacionDetalleEdicionCoordenadaUnidad").html(data);
				});
	}
	// dmedrano;

	function listenerDlgNuevaDireccionUnidad() {
		$data = { idUnidadSupervisada : $("#du_idUnidadSupervisada").val() };
		$.get(baseURL + path + "/crearDireccionUnidad", $data, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success",	"Dirección ingresada correctamente", "");
				$("#gridDireccionesUnidad").trigger("reloadGrid");
				$("#containerDlgCreacionDetalleEdicionCoordenadaUnidad").empty();
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	
	function listenerDlgNuevaCoordenadaDireccionUnidad(){
		$data = { idUnidadSupervisada : $("#du_idUnidadSupervisada").val() };
		$.get(baseURL + path + "/crearCoordenadaDireccionUnidad", $data, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success", "Coordenada ingresada correctamente", "");
				$("#gridDireccionesUnidad").trigger("reloadGrid");
				$("#containerDlgCreacionDetalleEdicionCoordenadaUnidad").empty();
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	
	function listenerDlgEdicionCoordenadaDireccionUnidad(){
		$data = { idUnidadSupervisada : $("#du_idUnidadSupervisada").val() };
		$.get(baseURL + path + "/editarCoordenadasDireccionUnidad", $data, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success", "Coordenada ingresada correctamente", "");
				$("#gridDireccionesUnidad").trigger("reloadGrid");
				$("#containerDlgCreacionDetalleEdicionCoordenadaUnidad").empty();
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}

	function listenerDlgEdicionDireccionUnidad() {
		$data = { idUnidadSupervisada : $("#du_idUnidadSupervisada").val() };
		$.get(baseURL + path + "/editarDireccionUnidad", $data, function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("success","Dirección ingresada correctamente", "");
				$("#gridDireccionesUnidad").trigger("reloadGrid");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});
	}
	
	// Private Methods
	function dialogEliminarDireccionUnidad() {
		$('#dialogConfirmacionEliminarDireccionUnidad').dialog({
			resizable : false,
			draggable : false,
			autoOpen : false,
			height : "auto",
			width : "auto",
			dialogClass : 'dialogConfirmacion',
			modal : true
		});
		$('#dialogConfirmacionEliminarDireccionUnidad .btnConfirmacionSi').click(
			function() {
				$("#dialogConfirmacionEliminarDireccionUnidad").dialog("close");
				$data = { idDireccionUnidadSupervisada : $(".hidden_idDireccionUnidad").val() };
				$.post(baseURL + path + "/eliminarDireccionUnidad",	$data,	
					function(data) {
						if (data.resultado === 0) {
							if ($("#du_codOsinergmin").val() !== "") {
								mensajeGrowl("info","Registro eliminado correctamente","");
							}
							$("#gridDireccionesUnidad").trigger("reloadGrid");
						} else {
							mensajeGrowl("error","Error", "error");
						}
					});
			});
		$('#dialogConfirmacionEliminarDireccionUnidad .btnConfirmacionNo').click(
			function() {
				$("#dialogConfirmacionEliminarDireccionUnidad").dialog("close");
			});
	}

	function btnNuevaDireccionUnidad() {
		$("#btnNuevaDireccionUnidad").click(function() {
			var URL = baseURL + path + "/openDialogNuevaDireccionUnidad?tipoActividad="+actividadConfiguracion.tipoActividad;
			$.get(URL, function(data) {
				$("#containerDlgCreacionDetalleEdicionDireccion").html(data);
			});
		});
	}

	function coordenadaFormat(coordenada, options, rowObject) {
		gridEOG = $("#gridDireccionesUnidad");
		// var index = rowObject['indice'];
		var index = rowObject['idDireccion'];
		var tieneCoordenada = rowObject['tieneCoordenada'];
		// var page = gridEOG.getGridParam('page');
		// var rows = gridEOG.getGridParam('rowNum');
		// var sel_id = gridEOG.getGridParam('selrow');
		// var iRow = gridEOG.jqGrid('getInd',sel_id);
		// var index = ((page-1)*rows) + iRow - 1;
		// alert("page: "+page+", rows: "+rows+", iRow: "+iRow+", index:
		// "+index);
		// alert("index: "+index);
		var link;
		if (tieneCoordenada) {
			// link = "<a href='#'
			// onclick='mantenimientoUnidad.verCoordenada("+index+"); return
			// false;'>"+coordenada+"</a>";
			link = "<a href='#' onclick='mantenimientoUnidad.verCoordenada(" + index + "); return false;'><img src='"+baseURL+"images/mapa.png' height='16' width='16'></a>";
		} else {
			link = coordenada;
		}
		// return "<a href='#'
		// onclick='moduloDatosEmpresa.verCoordenada("+index+"); return
		// false;'>"+coordenada+"</a>";
		return link;
	}

	function procesarGridDireccionesUnidad() {
		var colNames = [ 'id', 'Tipo Dirección', actividadConfiguracion.nameTipoDireccion, 'Departamento', 'Provincia', 'Distrito', 'Ubicación geográfica', 'Tiene Coordenada','Activo' ];
		var colModel = [ { name : "idDireccion", width : 50, sortable : false, hidden : true, align : "center" }, 
		                 { name : "tipoDireccion.descripcion", width : 100, sortable : false, hidden : false, align : "rigth" }, 
		                 { name : "direccionCompleta", width : 300, sortable : false, hidden : false, align : "rigth" }, 
		                 { name : "departamento.nombre", width : 90, sortable : false, hidden : false, align : "rigth" }, 
		                 { name : "provincia.nombre", width : 90, sortable : false, hidden : false, align : "rigth" }, 
		                 { name : "distrito.nombre", width : 120, sortable : false, hidden : false, align : "rigth" }, 
		                 { name : "coordenadaTexto", width : 150, sortable : false, hidden : false, align : "center", formatter : coordenadaFormat },
		                 // { name : "coordenadaTexto",width : 150,sortable : false,hidden : // false,align : "left"},
		                 { name:  "tieneCoordenada", width:50, sortable:false, hidden:true, align:"rigth"},
		                 { name : "estado",	width : 50, sortable : false, hidden : true, align : "center"}
		               ];
		var url = baseURL + path + "/findDireccionesUnidad";
		var grid = jqgridRemote("gridDireccionesUnidad", false, null, colNames,colModel, url, null, "idDireccion", "", null);
		grid.jqGrid('setGridParam', {
			onRightClickRow : function(rowid, iRow, iCol, e) {
				// var page = grid.getGridParam('page');
				// var rows = grid.getGridParam('rowNum');
				// var index = ((page - 1) * rows) + iRow - 1;
				///
				fila = grid.getRowData(rowid);
				if("false"==fila.tieneCoordenada){					
					$("#linkEditarCoordenadaDireccionUnidad .ui-menuitem-text").html("Agregar Coordenada");
					$('#linkEditarCoordenadaDireccionUnidad').attr('title', "Agregar Coordenada");
	        		$('#linkEditarCoordenadaDireccionUnidad').attr('onClick', "mantenimientoUnidad.nuevaCoordenadaUnidad("+rowid+")");
				}else{
					$("#linkEditarCoordenadaDireccionUnidad .ui-menuitem-text").html("Editar Coordenada");
					$('#linkEditarCoordenadaDireccionUnidad').attr('title', "Editar Coordenada");
	        		$('#linkEditarCoordenadaDireccionUnidad').attr('onClick', "mantenimientoUnidad.editarCoordenadaUnidad("+rowid+")");
				}
				///
				$('#linkEditarDireccionUnidad').attr('onClick',"mantenimientoUnidad.editarDireccionUnidad(" + rowid + ")");
				$('#linkEliminarDireccionUnidad').attr('onClick',"mantenimientoUnidad.eliminarDireccionUnidad(" + rowid + ")");
				$("#linkVerDireccionUnidad").attr('onClick',"mantenimientoUnidad.verDireccionUnidad("+ rowid + ")");
			}
		});
		grid.jqGrid('setGridParam', {
			onSelectRow : function(rowid, status) {
				if (!status) {
					grid.resetSelection();
				}
			}
		});
		$('#contextMenuDireccionesUnidad').puicontextmenu({
			target : $('#gridDireccionesUnidad')
		});
	}

	/**
	 * guarda los datos de la unidad supervisada
	 */
	function guardarDatosUnidad() {
		$("#btnGuardarDatosUnidad").click(function() {
			var idDialog = "dialogConfirmacionGuardarDatosUnidad";
			$('#' + idDialog).dialog("open");
		});
		dialogGuardarDatosUnidad();
	}
	function dialogGuardarDatosUnidad() {
		var idDialog = "dialogConfirmacionGuardarDatosUnidad";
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
			guardarUnidadSupervisada();
		});
		$('#' + idDialog + ' .btnConfirmacionNo').click(function() {
			$("#" + idDialog).dialog("close");
		});
	}
	function guardarUnidadSupervisada() {
		var url = baseURL + path + "/guardarDatosUnidad"; 
		$.get(url, $("#formDatosUnidadSupervisada").serialize(), function(data) {
			if (data.resultado === 0) {
				mensajeGrowl("info", "Registro ingresado correctamente", "");
				// if (codOsinerming === "") {
				$("#du_codOsinergmin").val(data.codigoOsinergmin);
				$("#du_codigoOsinergmin").val(data.codigoOsinergmin);
				$("#du_idUnidadSupervisada").val(data.idUnidadSupervisada);
				$("#gridDireccionesUnidad").trigger("reloadGrid");
				// }
				// eog
				cdeUnidadSupervisada.isUnidadValida();
			} else {
				mensajeGrowl("error", "Error", data.error);
			}
		});
		$("#dialogConfirmacionGuardarDatosUnidad").dialog("close");
	}
	
	function recargarDatosUnidadSupervisada(){
		$("#gridDireccionesUnidad").trigger("reloadGrid");
	}
	
	// Public API
	return {
		fieldsetUnidad : fieldsetUnidad,
		verDireccionUnidad : verDireccionUnidad,
		editarDireccionUnidad : editarDireccionUnidad,
		eliminarDireccionUnidad : eliminarDireccionUnidad,
		listenerDlgNuevaDireccionUnidad : listenerDlgNuevaDireccionUnidad,
		listenerDlgEdicionDireccionUnidad : listenerDlgEdicionDireccionUnidad,
		nuevaCoordenadaUnidad:nuevaCoordenadaUnidad,
		editarCoordenadaUnidad : editarCoordenadaUnidad,
		verCoordenada : verCoordenada,
		listenerDlgNuevaCoordenadaDireccionUnidad:listenerDlgNuevaCoordenadaDireccionUnidad,
		listenerDlgEdicionCoordenadaDireccionUnidad:listenerDlgEdicionCoordenadaDireccionUnidad,
		recargarDatosUnidadSupervisada:recargarDatosUnidadSupervisada
	};
})();

$(function() {
	$("#fotoPrincipal").colorbox({
		rel : 'fotoPrincipal'
	});
	mantenimientoUnidad.fieldsetUnidad();
});
