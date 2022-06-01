/**
 * Resumen Objeto : islas.js Descripción : JavaScript que maneja las acciones  en
 * el mantenimiento de islas. Fecha de Creación : 08/08/2016. PR de Creación :
 * OSINE_SFS-598. Autor : Cristian Gonzalez.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones Motivo Fecha Nombre Descripción
 * ---------------------------------------------------------------------------------------------------
 */
var lado1,lado2;
var mantenimientoIsla = {
	validarRadioLado : function(){
		$("#idTipoRadioGiro").attr('validate',"[O]");
		if ($('input:radio[name="ladoisla"]').eq(0).is(':checked')) {
			$("#contenedor_lado2").hide();
			$("#idTipoRadioGiro2").attr('validate',"");
		} else {
			$("#idTipoRadioGiro2").attr('validate',"[O]");
			$("#contenedor_lado2").show();
		}
	},
	procesarGridIslas : function(nombreGrid) {
		var nombres = [ 'Id', 'Isla N°', 'Atiende Por',
				'Cantidad de Surtidores', 'Cantidad de Dispensadores',
				'Mangueras', 'radioGiroLado1.id', 'radioGiroLado1',
				'idUnidadMedidaRadLad1', 'radioGiroLado2.id', 'radioGiroLado2',
				'idUnidadMedidaRadLad2', 'estado', 'idUnidadSupervisada' ];
		var columnas = [ {
			name : "idIsla",
			width : 50,
			sortable : false,
			hidden : true,
			align : "center"
		}, {
			name : "numeroIsla",
			width : 50,
			sortable : false,
			hidden : false,
			align : "center"
		}, {
			name : "atiende",
			width : 100,
			sortable : false,
			hidden : false,
			align : "center"
		}, {
			name : "nroSurtidores",
			width : 145,
			sortable : false,
			hidden : false,
			align : "center"
		}, {
			name : "nroDispensadores",
			width : 155,
			sortable : false,
			hidden : false,
			align : "center"
		}, {
			name : "nroMangueras",
			width : 70,
			sortable : false,
			hidden : false,
			align : "center"
		}, {
			name : "radioGiroLado1.idMaestroColumna",
			width : 100,
			sortable : false,
			hidden : true,
			align : "center"
		}, {
			name : "radioGiroLado1.descripcion",
			width : 100,
			sortable : false,
			hidden : true,
			align : "center"
		}, {
			name : "idUnidadMedidaRadLad1.idUnidadMedida",
			width : 100,
			sortable : false,
			hidden : true,
			align : "center"
		}, {
			name : "radioGiroLado2.idMaestroColumna",
			width : 100,
			sortable : false,
			hidden : true,
			align : "center"
		}, {
			name : "radioGiroLado2.descripcion",
			width : 100,
			sortable : false,
			hidden : true,
			align : "center"
		}, {
			name : "idUnidadMedidaRadLad2.idUnidadMedida",
			width : 100,
			sortable : false,
			hidden : true,
			align : "center"
		}, {
			name : "estado",
			width : 50,
			sortable : false,
			hidden : true,
			align : "center"
		}, {
			name : "idUnidadSupervisada.idUnidadSupervisada",
			width : 150,
			sortable : false,
			hidden : true,
			align : "center"
		} ];

		var url = "/siguoweb/pages/isla/findIslas";
		$("#gridContenedor" + nombreGrid).html("");
		var grid = $("<table>", {
			"id" : "grid" + nombreGrid
		});
		var pager = $("<div>", {
			"id" : "paginacion" + nombreGrid
		});
		$("#gridContenedor" + nombreGrid).append(grid).append(pager);
		grid.jqGrid({
			url : url,
			datatype : "json",
			postData : {
				idUnidadSupervisada : $('#idUnidadSupervisada').val()
			},
			hidegrid : false,
			rowNum : 5,
			mtype : 'GET',
			pager : "#paginacion" + nombreGrid,
			emptyrecords : "No se encontraron resultados",
			recordtext : "{0} - {1}",
			loadtext : "Cargando",
			colNames : nombres,
			colModel : columnas,
			height : "auto",
			viewrecords : true,
			caption : "Listado de Islas",
			jsonReader : {
				root : "filas",
				page : "pagina",
				total : "total",
				records : "registros",
				repeatitems : false,
				id : "idIsla"
			},
			onSelectRow : function(rowid, status) {
				grid.resetSelection();
			},
			onRightClickRow : function(rowid, iRow, iCol, e) {
				$('#linkVerIsla').attr('onClick','mantenimientoIsla.abrirMantenimientoIslas("consultar","'+ rowid + '","gridIslas")');
				$('#linkEditarIsla').attr('onClick','mantenimientoIsla.abrirMantenimientoIslas("modificar","'+ rowid + '","gridIslas")');
				$('#linkEliminarIsla').attr('onClick','mantenimientoIsla.validarEliminarIsla("' + rowid+ '","gridIslas")');
				$('#linkAgregarTipoDespacho').attr('onClick','mantenimientoIsla.agregarTipoDespacho("agregartipodespacho","'+ rowid + '","gridIslas")');
				if ($('#divEnlaceTagVerIsla input').html() != null) {
					$('#contextMenuIslas li a[value="CO-ISLA"]').html($('#divEnlaceTagVerIsla').html());
				} else {
					$('#contextMenuIslas li a[value="CO-ISLA"]').remove();
				}
				if ($('#divEnlaceTagEditarIsla input').html() != null) {
					$('#contextMenuIslas li a[value="MO-ISLA"]').html($('#divEnlaceTagEditarIsla').html());
				} else {
					$('#contextMenuIslas li a[value="MO-ISLA"]').remove();
				}
				if ($('#divEnlaceTagEliminarIsla input').html() != null) {
					$('#contextMenuIslas li a[value="EL-ISLA"]').html($('#divEnlaceTagEliminarIsla').html());
				} else {
					$('#contextMenuIslas li a[value="EL-ISLA"]').remove();
				}
				if ($('#divEnlaceTagAgregarTipoDespacho input').html() != null) {
					$('#contextMenuIslas li a[value="IN-ISLA"]').html($('#divEnlaceTagAgregarTipoDespacho').html());
				} else {
					$('#contextMenuIslas li a[value="IN-ISLA"]').remove();
				}
			},
			loadComplete : function(data) {
				$('#contextMenuIslas').parent().css('opacity', 1);
				$('#contextMenuIslas').parent().remove();
                if($('#tipo').val()!='CO'){                           
					$('#divContextMenuIslas')
							.html(
									"<ul id='contextMenuIslas'>"
											+ "<li> <a value='CO-ISLA' data-icon='ui-icon-search' title='Consultar'></a></li>"
											+ "<li> <a value='MO-ISLA' data-icon='ui-icon-pencil' title='Editar'></a></li>"
											+ "<li> <a value='EL-ISLA' data-icon='ui-icon-trash' title='Eliminar'></a></li>"
											+ "<li> <a value='IN-ISLA' data-icon='ui-icon-zoomout' title='Agregar Tipo de Despacho'></a></li>"
											+ "</ul>");
                } else{
                	$('#divContextMenuIslas')
					.html(
							"<ul id='contextMenuIslas'>"
									+ "<li> <a value='CO-ISLA' data-icon='ui-icon-search' title='Consultar'></a></li>"
									+ "</ul>");
                }
				$('#contextMenuIslas').puicontextmenu({target : $('#gridIslas')});
			}
		});
	},
	abrirNuevoIslas : function(accion, rowid, idGrid) {
		$("#idIsla").val("");
		switch (accion) {
		case 'insertar':
			title = "Nuevo Isla";
			break;
		default:
			title = "";
			break;
		}
		var row = $('#' + idGrid).jqGrid("getRowData", rowid);
		$.ajax({
			url : baseURL + "pages/isla/mantenimientoIsla",
			type : 'POST',
			async : false,
			data : {
				accion : accion,
				numeroIsla:$("#gridIslas").jqGrid('getGridParam', 'records')+1
			},
			beforeSend : loading.open,
			success : function(data) {
				loading.close();
				$("#dialogMantenimientoIslas").html("");
				$("#dialogMantenimientoIslas").html(data);
				$("#dialogMantenimientoIslas").dialog({
					resizable : false,
					draggable : true,
					autoOpen : true,
					height : "auto",
					width : "auto",
					modal : true,
					dialogClass: "dialogModal",
					title : title,
					closeText : "Cerrar"
				});
				if (accion == 'ver') {
					$('#formularioIsla input , #formularioIsla select').attr(
							'disabled', true);
					$('#botonBomba div').attr('style', 'display:none');
					$('#formularioIsla input ,#formularioIsla select').attr(
							'disabled', true);
					$('#btnGuardarIsla div').attr('style', 'display:none');
				} else if (accion == 'editar') {
				}
			},
			error : errorAjax
		});

	},
	validarEliminarIsla : function(rowid, idGrid) {
		confirmer.open("¿Ud. est&aacute; seguro de eliminar la isla seleccionada?","mantenimientoIsla.procesarEliminarIsla('" + rowid + "','"+ idGrid + "','"+false+"')");
	},
	procesarEliminarIsla : function(rowid, idGrid, eliminarDetalle) {
		$.ajax({
			url : baseURL + "pages/isla/eliminarIsla",
			type : 'post',
			async : false,
			data : {
				idIsla : rowid,
				eliminarDetalle: eliminarDetalle
			},
			beforeSend : muestraLoading,
			success : function(data) {
				ocultaLoading();
				if (data.resultado == "SUCCESS") {
					mantenimientoIsla.procesarGridIslas('Islas');
					mensajeGrowl("success", data.mensaje, "");
				} else if(data.resultado == "RESTRICT"){
					confirmer.open(data.mensaje,"mantenimientoIsla.procesarEliminarIsla('" + rowid + "','"+ idGrid + "','"+true+"')");
				}else{
					mensajeGrowl("error", data.mensaje, "");
				}
			},
			error : errorAjax
		});
	},
	abrirMantenimientoIslas : function(accion, rowid, idGrid) {
		switch (accion) {
		case 'modificar':
			title = "Editar Isla";
			break;
		case 'consultar':
			$('#formularioIsla input , #formularioIsla select').attr(
					'disabled', true);
			title = "Consultar Isla";
			break;
		default:
			title = "";
			break;
		}
		var row = $('#' + idGrid).jqGrid("getRowData", rowid);
		$("#idIsla").val(row.idIsla);
		$("#atiendeIsla").val(row.atiende.toUpperCase().trim());
		$.ajax({
			url : baseURL + "pages/isla/mantenimientoIsla",
			type : 'POST',
			async : false,
			data : {
				accion : accion,
				idIsla: row.idIsla,
				numeroIsla: row.numeroIsla,
				nroSurtidores:row.nroSurtidores,
				nroDispensadores:row.nroDispensadores,
				estado:row.estado,
				nroMangueras:row.nroMangueras,
				atiende:row.atiende,
			    'radioGiroLado1.idMaestroColumna': row['radioGiroLado1.idMaestroColumna'],
			    'radioGiroLado2.idMaestroColumna': row['radioGiroLado2.idMaestroColumna'],
			    'idUnidadMedidaRadLad1.idUnidadMedida' : row['idUnidadMedidaRadLad1.idUnidadMedida'],
			    'idUnidadMedidaRadLad2.idUnidadMedida' : row['idUnidadMedidaRadLad2.idUnidadMedida'],
			    'idUnidadSupervisada.idUnidadSupervisada' : row['idUnidadSupervisada.idUnidadSupervisada']
			},
			beforeSend : loading.open,
			success : function(data) {
				loading.close();
				$("#dialogMantenimientoIslas").html("");
				$("#dialogMantenimientoIslas").html(data);
				$("#dialogMantenimientoIslas").dialog({
					resizable : false,
					draggable : true,
					autoOpen : true,
					height : "auto",
					width : "auto",
					position: ['center', 'top+60'],
					modal : true,
					dialogClass : 'dialogModal',
					title : title,
					closeText : "Cerrar"
				});
				if (accion == 'consultar') {
					$('#formularioIsla input , #formularioIsla select').attr(
							'disabled', true);
					$('#botonIsla div').attr('style', 'display:none');
				}
			},
			error : errorAjax
		});
	},
	agregarTipoDespacho : function(accion, rowid, idGrid) {
		switch (accion) {
		case 'agregartipodespacho':
			title = "Agregar Tipo Despacho";
			break;
		default:
			title = "";
			break;
		}
		var row = $('#' + idGrid).jqGrid("getRowData", rowid);
		$("#idIsla").val(row.idIsla);
		$("#atiendeIsla").val(row.atiende.toUpperCase().trim());
		$.ajax({
			url : baseURL + "pages/isladetalle/abrirDetalleIsla",
			type : 'POST',
			async : false,
			data : {
				accion : accion,
				'idIsla.idIsla': row.idIsla,
				numeroIsla: row.numeroIsla,
				atiende: $("#atiendeIsla").val()
			},
			beforeSend : loading.open,
			success : function(data) {
				loading.close();
				$("#dialogMantenimientoDetalleIsla").html("");
				$("#dialogMantenimientoDetalleIsla").html(data);
				$("#dialogMantenimientoDetalleIsla").dialog({
					resizable : false,
					draggable : true,
					autoOpen : true,
					height : "auto",
					width : "auto",
					position: ['center', 'top+60'],
					modal : true,
					dialogClass : 'dialogModal',
					title : title,
					closeText : "Cerrar",
					close: function(event, ui) {
					       $(this).empty();
					}
				});
			},
			error : errorAjax
		});
		
	},
	validarGuardarIsla: function() { 
		var accion = '';
		accion=$("#accionIsla").val();
		if (accion=='insertar'){
			accion="guardar";
			var validar = $('#formMantIslas_mantenimientoIslas').validateAllForm("divMensajeValidaFormMantIslasNuevo");
			if(validar){
				confirmer.open("¿Ud. est&aacute; seguro de registrar estos datos?","mantenimientoIsla.guardarIsla()");
			}
		}else if(accion=="modificar"){
			accion="modificar";
			var validar = $('#formMantIslas_mantenimientoEditarIslas').validateAllForm("divMensajeValidaFormMantIslasEditar");
			if(validar){
				confirmer.open("¿Ud. est&aacute; seguro de registrar estos cambios?","mantenimientoIsla.guardarIsla('false')");
			}
		}
	},
	//contiene el guardarIslasNuevo y el EditarIslas
	guardarIsla:function(auxiliar) { 
		var nombreLado = "", tipoRadioGiro1 = "", tipoRadioGiro2 = "";
		nombreLado = $('input[name=ladoisla]:checked').val();
		tipoRadioGiro1 = $("#idTipoRadioGiro").val();
		tipoRadioGiro2 = "";
		if ($('input:radio[name="ladoisla"]').eq(1).is(':checked')) {
			tipoRadioGiro2 = $("#idTipoRadioGiro2").val();
		} else {
			tipoRadioGiro2 = "";
		}
		$.ajax({
			url : baseURL + "pages/isla/guardarIsla",
			type : 'POST',
			async : false,
			data : {
				accion : $('#accionIsla').val(),
				idIsla:  $("#idIsla").val(),
				'idUnidadSupervisada.idUnidadSupervisada' : $('#idUnidadSupervisada').val(),
				atiende : nombreLado,
				'radioGiroLado1.idMaestroColumna' : tipoRadioGiro1,
				'radioGiroLado2.idMaestroColumna' : tipoRadioGiro2,
				auxiliarTipoDespacho : auxiliar
			},
			beforeSend : muestraLoading,
			success : function(data) {
				ocultaLoading();
				if (data.resultado == "SUCCESS") {
					$("#idIsla").val(data.Isla.idIsla);
					$("#accionIsla").val("");
					mantenimientoIsla.procesarGridIslas('Islas');
					$("#dialogMantenimientoIslas").dialog("close");
					mensajeGrowl("success", data.mensaje, "");
				} else if(data.resultado == "RESTRICT"){
					confirmer.open(data.mensaje,"mantenimientoIsla.guardarIsla('true')");
				}else {
					$("#idIsla").val("");
					$("#accionIsla").val("");
					mensajeGrowl("error", data.mensaje, "");
				}
			},
			error : errorAjax
		});
	}
};

var mantenimientoDetalleIsla ={
		cargarDetalleIsla: function(nombreGrid,accion){
			var aux="";
			aux="_"+accion;
			var nombres = [
			                'N°',
			                'id Detalle', 
			                'idTipoDespacho',
			                'Tipo de Despacho',
			                'Marca',
			                'Modelo',
			                'Serie',
			                'Total de Mangueras Lado 1',
			                'Total de Mangueras Lado 2',
			                'Eléctrico',
			                'Mecánico',
			                'estado',
			                'idIsla'];
			var columnas = [ {
				name : "numero",
				width : 20,
				sortable : false,
				hidden : false,
				align : "center"
			},{
				name : "idDetalleIsla",
				width : 50,
				sortable : false,
				hidden : true,
				align : "center"
			}, {
				name : "tipoDespacho.idMaestroColumna",
				width : 80,
				sortable : false,
				hidden : true,
				align : "center"
			},{
				name : "tipoDespacho.descripcion",
				width : 100,
				sortable : false,
				hidden : false,
				align : "center"
			},{
				name : "marca",
				width : 130,
				sortable : false,
				hidden : false,
				align : "center"
			},{
				name : "modelo",
				width : 130,
				sortable : false,
				hidden : false,
				align : "center"
			},{
				name : "serie",
				width : 130,
				sortable : false,
				hidden : false,
				align : "center"
			},{
				name : "nroManguerasLado1",
				width : 80,
				sortable : false,
				hidden : false,
				align : "center"
			}, {
				name : "nroManguerasLado2",
				width : 80,
				sortable : false,
				hidden : false,
				align : "center"
			}, {
				name : "estadoElectrico",
				width : 50,
				sortable : false,
				hidden : false,
				align : "center"
			}, {
				name : "estadoMecanico",
				width : 50,
				sortable : false,
				hidden : false,
				align : "center"
			}, {
				name : "estado",
				width : 50,
				sortable : false,
				hidden : true,
				align : "center"
			},{
				name : "idIsla.idIsla",
				width : 50,
				sortable : false,
				hidden : true,
				align : "center"
			} ];
			var url = "/siguoweb/pages/isla/findDetalleIslasConsulta";
			nombreGrid=nombreGrid+"_"+accion;
			
			$("#gridContenedor" + nombreGrid).html("");
			var grid = $("<table>", {
				"id" : "grid" + nombreGrid
			});
			var pager = $("<div>", {
				"id" : "paginacion" + nombreGrid
			});
			$("#gridContenedor" + nombreGrid).append(grid).append(pager);
			
			grid.jqGrid({
				url : url,
				datatype : "json",
				postData : {
					idIsla: $("#idIsla").val()
				},
				hidegrid : false,
				rowNum : 5,
				mtype : 'GET',
				pager : "#paginacion" + nombreGrid,
				emptyrecords : "No se encontraron resultados",
				recordtext : "{0} - {1}",
				loadtext : "Cargando",
				colNames : nombres,
				colModel : columnas,
				height : "auto",
				viewrecords : true,
				caption : "Listado de Tipo de Despachos",
				jsonReader : {
					root : "filas",
					page : "pagina",
					total : "total",
					records : "registros",
					repeatitems : false,
					id : "idDetalleIsla"
				},
				onSelectRow : function(rowid, status) {
					$("#idDetalleIsla").val(rowid);
					if(accion=='consultar'){
						mantenimientoProductoDetalleIsla.cargarProductosAsociadosPorIdDetalle("ProductosDetalleIslas","consultar");
					}
				},
				loadComplete : function(data) {
					if(accion=='editar'){
						$('#contextMenuDetalleIslas'+aux).parent().css('opacity', 1);
						$('#contextMenuDetalleIslas'+aux).parent().remove();
		                if($('#tipo').val()!='CO'){                           
							$('#divContextMenuDetalleIslas'+aux)
									.html(
											"<ul id='contextMenuDetalleIslas"+aux+"'>"
													+ "<li> <a value='MO-DETALLEISLA'></a></li>"
													+ "<li> <a value='EL-DETALLEISLA'></a></li>"
													+ "</ul>");
		                }
						$('#contextMenuDetalleIslas'+aux).puicontextmenu({target : $('#gridContenedorDetalleIslas'+aux)});
						}else if(accion=='nuevo'){
							$('#contextMenuDetalleIslas'+aux).parent().css('opacity', 1);
							$('#contextMenuDetalleIslas'+aux).parent().remove();
							if($('#tipo').val()!='CO'){   
								$('#divContextMenuDetalleIslas'+aux)
								.html(
										"<ul id='contextMenuDetalleIslas"+aux+"'>"
												+ "<li> <a value='IN-PRODUCTO'></a></li>"
												+ "<li> <a value='MO-DETALLEISLA'></a></li>"
												+ "<li> <a value='EL-DETALLEISLA'></a></li>"
												+ "</ul>");
							}else{

							}
							$('#contextMenuDetalleIslas'+aux).puicontextmenu({target : $('#gridContenedorDetalleIslas'+aux)});
						}else if(accion=="consultar"){
							mantenimientoProductoDetalleIsla.cargarProductoDetalleIsla("ProductosDetalleIslas","consultar");
						}else{
							$('#contextMenuDetalleIslas'+aux).parent().css('opacity', 1);
							$('#contextMenuDetalleIslas'+aux).parent().remove();
						}
				},
				onRightClickRow : function(rowid, iRow, iCol, e) {
					var row = $('#' + "gridContenedorDetalleIslas"+aux).jqGrid("getRowData", rowid);
					if(accion=='editar'){
						$('#linkEditarDetalleIsla'+aux).attr('onClick','mantenimientoDetalleIsla.abrirMantenimientoDetalleIslas("modificar","'+ rowid + '","gridDetalleIslas_editar")');
						$('#linkEliminarDetalleIsla'+aux).attr('onClick','mantenimientoDetalleIsla.validarEliminarDetalleIsla("' + rowid+ '","gridDetalleIslas_editar","editar")');
						if ($('#divEnlaceTagEditarDetalleIsla'+aux+' input').html() != null) {
							$('#contextMenuDetalleIslas'+aux+' li a[value="MO-DETALLEISLA"]').html($('#divEnlaceTagEditarDetalleIsla'+aux).html());
						} else {
							$('#contextMenuDetalleIslas'+aux+' li a[value="MO-DETALLEISLA"]').remove();
						}
						if ($('#divEnlaceTagEliminarDetalleIsla'+aux+' input').html() != null) {
							$('#contextMenuDetalleIslas'+aux+' li a[value="EL-DETALLEISLA"]').html($('#divEnlaceTagEliminarDetalleIsla'+aux).html());
						} else {
							$('#contextMenuDetalleIslas'+aux+' li a[value="EL-DETALLEISLA"]').remove();
						}
					}
					//opciones de agregarTipoDespacho para el detalleIslas
					else if(accion=='nuevo'){ 
						$('#linkAgregarProducto'+aux).attr('onClick','mantenimientoDetalleIsla.agregarProducto("agregarProducto","'+ rowid + '","gridDetalleIslas_nuevo")');
						$('#linkEditarDetalleIsla'+aux).attr('onClick','mantenimientoDetalleIsla.abrirMantenimientoDetalleIslas("modificar","'+ rowid + '","gridDetalleIslas_nuevo")');
						$('#linkEliminarDetalleIsla'+aux).attr('onClick','mantenimientoDetalleIsla.validarEliminarDetalleIsla("' + rowid+ '","gridDetalleIslas_nuevo","nuevo")');
						if ($('#divEnlaceTagAgregarProducto'+aux+' input').html() != null) {
							$('#contextMenuDetalleIslas'+aux+' li a[value="IN-PRODUCTO"]').html($('#divEnlaceTagAgregarProducto'+aux).html());
						} else {
							$('#contextMenuDetalleIslas'+aux+' li a[value="IN-PRODUCTO"]').remove();
						}
						if ($('#divEnlaceTagEditarDetalleIsla'+aux+' input').html() != null) {
							$('#contextMenuDetalleIslas'+aux+' li a[value="MO-DETALLEISLA"]').html($('#divEnlaceTagEditarDetalleIsla'+aux).html());
						} else {
							$('#contextMenuDetalleIslas'+aux+' li a[value="MO-DETALLEISLA"]').remove();
						}
						if ($('#divEnlaceTagEliminarDetalleIsla'+aux+' input').html() != null) {
							$('#contextMenuDetalleIslas'+aux+' li a[value="EL-DETALLEISLA"]').html($('#divEnlaceTagEliminarDetalleIsla'+aux).html());
						} else {
							$('#contextMenuDetalleIslas'+aux+' li a[value="EL-DETALLEISLA"]').remove();
						}
					}
				}
			});
		},
		validarGuardarDetalleIsla:function(accion){ 
			var validar = $('#formMantDetalleIslas').validateAllForm("divMensajeValidaFormMantDetalleIslas");
			var mensaje="";
			if (validar) {
				if(accion=='agregardetalleisla'){
					mensaje="guardar"
					confirmer.open("¿Ud. est&aacute; seguro de registrar estos datos?","mantenimientoDetalleIsla.guardarDetalleIsla('"+accion+"')");
				}
			}
		},
		guardarDetalleIsla:function(accion) {
			$.ajax({
				url : baseURL + "pages/isladetalle/guardarDetalleIsla",
				type : 'POST',
				async : false,
				data : {
					accion : accion,
					idDetalleIsla:"",
					'idIsla.idIsla':$("#idIsla").val(),
					'tipoDespacho.idMaestroColumna' : $("#idTipoDespacho").val(),
					estadoElectrico:$("#idElectrico").val(),
					estadoMecanico:$("#idMecanico").val(),
					nroManguerasLado1:$("#idTotalMangueraLado1").val(),
					nroManguerasLado2:$("#idTotalMangueraLado2").val(),
					marca:$("#marcaDetalleIsla").val(),
					modelo:$("#modeloDetalleIsla").val(),
					serie:$("#serieDetalleIsla").val()
				},
				beforeSend : muestraLoading,
				success : function(data) {
					ocultaLoading();
					if (data.resultado == "SUCCESS") {
							$("#idDetalleIsla").val(data.detalleIsla.idDetalleIsla);
							mantenimientoDetalleIsla.cargarDetalleIsla("DetalleIslas","nuevo");
							mantenimientoIsla.procesarGridIslas('Islas');
							$("#formMantDetalleIslas").trigger("reset");
							mensajeGrowl("success", data.mensaje, "");
					} else {
						$("#idDetalleIsla").val("");
						$("#dialogMantenimientoDetalleIsla").dialog("close");
						mensajeGrowl("error", data.mensaje, "");
					}
				},
				error : errorAjax
			});
		},
		validarModificarDetalleIsla:function(){
			var validar = $('#formMantEditarDetalleIslas').validateAllForm("divMensajeValidaFormMantEditarDetalleIslas");
			var validarLado1=false;
			var validarLado2=false;
			var validaTotal=false;
			var manguera;
			if (validar) {
				if($("#atiendeIsla").val()=='DOS LADOS'){
					if(lado1<=$('#idTotalMangueraLado1_upd').val())
						validarLado1=true;
					
					if(lado2<=$('#idTotalMangueraLado2_upd').val())
						validarLado2=true;
					
					if(validarLado1 && validarLado2){
						validaTotal=true;
					}else if(!validarLado1 && !validarLado2){
						manguera= "1 y 2 ";
					}else if(validarLado1){
						manguera= "2 ";
					}else if(validarLado2){
						manguera= "1 ";
					}
					
				}else{
					if(lado1<=$('#idTotalMangueraLado1_upd').val()){
						validaTotal=true;
					}else{
						manguera="1 ";
					}
					
				}
				if(validaTotal){
					confirmer.open("¿Ud. est&aacute; seguro de registrar estos cambios?","mantenimientoDetalleIsla.modificarDetalleIsla()");
				}else{
					mensajeGrowl("warn", "El número ingresado de mangueras del Lado "+manguera+"no debe ser menor al Total mangueras Lado "+manguera+"actual.", "");
				}
				
			}
		},
		modificarDetalleIsla:function() {
			$.ajax({
				url : baseURL + "pages/isladetalle/guardarDetalleIsla",
				type : 'POST',
				async : false,
				data : {
					accion : 'modificar',
					idDetalleIsla:$("#idDetalleIsla").val(),
					'tipoDespacho.idMaestroColumna' : $("#idTipoDespacho_upd").val(),
					estadoElectrico:$("#idElectrico_upd").val(),
					estadoMecanico:$("#idMecanico_upd").val(),
					nroManguerasLado1:$("#idTotalMangueraLado1_upd").val(),
					nroManguerasLado2:$("#idTotalMangueraLado2_upd").val(),
					marca:$("#marcaDetalleIsla_upd").val(),
					modelo:$("#modeloDetalleIsla_upd").val(),
					serie:$("#serieDetalleIsla_upd").val()
				},
				beforeSend : muestraLoading,
				success : function(data) {
					ocultaLoading();
					var accion =  $('#accionMantDetalleIsla_upd').val();
					if (data.resultado == "SUCCESS") {
						if(accion=='modificar_en_editarisla'){
							mantenimientoDetalleIsla.cargarDetalleIsla("DetalleIslas","editar");
							$("#dialogMantenimientoEditarDetalleIsla").dialog("close");
							mantenimientoIsla.procesarGridIslas('Islas');
							mensajeGrowl("success", data.mensaje, "");
						}else if(accion=='modificar_en_agregarisla'){
							mantenimientoDetalleIsla.cargarDetalleIsla("DetalleIslas","nuevo");
							$("#dialogMantenimientoEditarDetalleIsla").dialog("close");
							mantenimientoIsla.procesarGridIslas('Islas');
							mensajeGrowl("success", data.mensaje, "");
						}
					} else {
						$("#dialogMantenimientoDetalleIsla").dialog("close");
						mensajeGrowl("error", data.mensaje, "");
					}
				},
				error : errorAjax
			});
		},
		abrirMantenimientoDetalleIslas : function(accion, rowid, idGrid) {
			switch (accion) {
			case 'modificar':
				title = "Editar Tipo Despacho";
				break;
			default:
				title = "";
				break;
			}
			var row = $('#' + idGrid).jqGrid("getRowData", rowid);
			$("#idDetalleIsla").val(row.idDetalleIsla);
			if(idGrid=="gridDetalleIslas_editar"){
				$("#accionMantDetalleIsla_upd").val("modificar_en_editarisla");
			}else if(idGrid=="gridDetalleIslas_nuevo"){
				$("#accionMantDetalleIsla_upd").val("modificar_en_agregarisla");
			}
			$.ajax({
				url : baseURL + "pages/isladetalle/mantenimientoDetalleIsla",
				type : 'POST',
				async : false,
				data : {
					accion : 'modificar',
					numero: row.numero,
					idDetalleIsla:row.idDetalleIsla,
					'tipoDespacho.idMaestroColumna':row['tipoDespacho.idMaestroColumna'],
					'tipoDespacho.descripcion':row['tipoDespacho.descripcion'],
					nroManguerasLado1:row.nroManguerasLado1,
					nroManguerasLado2:row.nroManguerasLado2,
					estadoElectrico:row.estadoElectrico,
					estadoMecanico:row.estadoMecanico,
					estado:row.estado,
					'idIsla.numeroIsla':$("#idNumeroIsla").val(),
					'idIsla.idIsla':row['idIsla.idIsla'],
					atiende: $("#atiendeIsla").val(),
					marca:row.marca,
					modelo:row.modelo,
					serie:row.serie
				},
				beforeSend : loading.open,
				success : function(data) {
					loading.close();
					$("#dialogMantenimientoEditarDetalleIsla").html("");
					$("#dialogMantenimientoEditarDetalleIsla").html(data);
					$("#dialogMantenimientoEditarDetalleIsla").dialog({
						resizable : false,
						draggable : true,
						autoOpen : true,
						height : "auto",
						width : "auto",
						modal : true,
						dialogClass : 'dialogModal',
						title : title,
						closeText : "Cerrar",
						close: function(event, ui) {
						       $(this).empty();
						}
					});
				},
				error : errorAjax
			});
		},
		validarEliminarDetalleIsla : function(rowid, idGrid,pantalla) {
			confirmer.open("¿Ud. est&aacute; seguro de eliminar el tipo de despacho seleccionada?","mantenimientoDetalleIsla.procesarEliminarDetalleIsla('" + rowid + "','"+ idGrid + "','"+pantalla+"','"+false+"')");
		},
		procesarEliminarDetalleIsla : function(rowid, idGrid, pantalla, eliminarProducto) {
			$.ajax({
				url : baseURL + "pages/isladetalle/eliminarDetalleIsla",
				type : 'post',
				async : false,
				data : {
					idDetalleIsla : rowid,
					eliminarProducto : eliminarProducto,
				},
				beforeSend : muestraLoading,
				success : function(data) {
					ocultaLoading();
					if (data.resultado == "SUCCESS") {
						mantenimientoIsla.procesarGridIslas('Islas');
						mantenimientoDetalleIsla.cargarDetalleIsla("DetalleIslas",pantalla);
						mensajeGrowl("success", data.mensaje, "");
					} else if(data.resultado == "RESTRICT"){
						confirmer.open(data.mensaje,"mantenimientoDetalleIsla.procesarEliminarDetalleIsla('" + rowid + "','"+ idGrid + "','"+pantalla+"','"+true+"')");
					}else {
						mensajeGrowl("error", data.mensaje, "");
					}
				},
				error : errorAjax
			});
		},
		agregarProducto : function(accion, rowid, idGrid) {
			switch (accion) {
			case 'agregarProducto':
				title = "Agregar Producto";
				break;
			default:
				title = "";
				break;
			}
			var row = $('#' + idGrid).jqGrid("getRowData", rowid);
			$("#idDetalleIsla").val(row.idDetalleIsla);
			$("#nroManguerasLado1").val(row.nroManguerasLado1);
			$("#nroManguerasLado2").val(row.nroManguerasLado2);
			$.ajax({
				url : baseURL + "pages/isladetalleproducto/abrirDetalleIslaProducto",
				type : 'POST',
				async : false,
				data : {
					accion : 'agregarProducto',
					numero: row.numero,
					idDetalleIsla:row.idDetalleIsla,
					'tipoDespacho.idMaestroColumna':row['tipoDespacho.idMaestroColumna'],
					'tipoDespacho.descripcion':row['tipoDespacho.descripcion'],
					nroManguerasLado1:row.nroManguerasLado1,
					nroManguerasLado2:row.nroManguerasLado2,
					estadoElectrico:row.estadoElectrico,
					estadoMecanico:row.estadoMecanico,
					estado:row.estado,
					'idIsla.numeroIsla':$("#idNumeroIsla").val(),
					'idIsla.idIsla':row['idIsla.idIsla'],
					atiende: $("#atiendeIsla").val()
				},
				beforeSend : loading.open,
				success : function(data) {
					loading.close();
					$("#dialogMantenimientoEditarDetalleIslaProducto").html("");
					$("#dialogMantenimientoEditarDetalleIslaProducto").html(data);
					$("#dialogMantenimientoEditarDetalleIslaProducto").dialog({
						resizable : false,
						draggable : true,
						autoOpen : true,
						height : "auto",
						width : "auto",
						position: ['center', 'top+80'],
						modal : true,
						dialogClass : 'dialogModal',
						title : title,
						closeText : "Cerrar",
						close: function(event, ui) {
						       $(this).empty();
						}
					});
				},
				error : errorAjax
			});
		},
}

var mantenimientoProductoDetalleIsla = {
		cargarProductoDetalleIsla: function(nombreGrid,accion){
			var aux="";
			aux="_"+accion;
			var nombres = [
			               	'Id Producto Detalle Isla',
			               	'Id Detalle Isla',
			               	'Tipo de Despacho N°',
			                'Manguera N°',
			                '',
			                'Lado',
			                'Nombre Corto',
			                'Nombre Largo'
			               ];
			var columnas = [{
				name : "idDetalleIslaXProducto",
				width : 100,
				sortable : false,
				hidden : true,
				align : "center"
			},{
				name : "idDetalleIsla.idDetalleIsla",
				width : 100,
				sortable : false,
				hidden : true,
				align : "center"
			},{
				name : "idtipodespacho.numero",
				width : 100,
				sortable : false,
				hidden : false,
				align : "center"
			},
			 {
				name : "numero",
				width : 100,
				sortable : false,
				hidden : false,
				align : "center"
			},
			 {
				name : "productoDTO.codigo",
				width : 100,
				sortable : false,
				hidden : true,
				align : "center"
			},
			 {
				name : "lado.descripcion",
				width : 100,
				sortable : false,
				hidden : false,
				align : "center"
			},
			 {
				name : "productoDTO.nombreCorto",
				width : 100,
				sortable : false,
				hidden : false,
				align : "center"
			},
			 {
				name : "productoDTO.nombreLargo",
				width : 100,
				sortable : false,
				hidden : false,
				align : "center"
			}
			];
			var url = "/siguoweb/pages/isladetalleproducto/findProductoDetalleIslasConsultaXIsla";
			nombreGrid=nombreGrid+"_"+accion;
			$("#gridContenedor" + nombreGrid).html("");
			var grid = $("<table>", {
				"id" : "grid" + nombreGrid
			});
			var pager = $("<div>", {
				"id" : "paginacion" + nombreGrid
			});
			$("#gridContenedor" + nombreGrid).append(grid).append(pager);
			
			grid.jqGrid({
				url : url,
				datatype : "json",
				postData : {
					'idIsla.idIsla': $("#idIsla").val()
				},
				hidegrid : false,
				rowNum : 5,
				mtype : 'GET',
				pager : "#paginacion" + nombreGrid,
				emptyrecords : "No se encontraron resultados",
				recordtext : "{0} - {1}",
				loadtext : "Cargando",
				colNames : nombres,
				colModel : columnas,
				height : "auto",
				viewrecords : true,
				caption : "Listado de Productos",
				jsonReader : {
					root : "filas",
					page : "pagina",
					total : "total",
					records : "registros",
					repeatitems : false,
					id : "idProductoDetalleIsla"
				},
				onSelectRow : function(rowid, status) {
					grid.resetSelection();
				},
				loadComplete : function(data) {
					var rowsDetalle = $("#gridDetalleIslas_consultar").getDataIDs();
					var rowsProductosDetalle = $("#gridProductosDetalleIslas_consultar").getDataIDs();
					for(var i=0;i<rowsDetalle.length;i++){
						rowDetalle=$("#gridDetalleIslas_consultar").getRowData(rowsDetalle[i]);
						capturaIdDetalle=rowDetalle.idDetalleIsla;
						nroTipoDespacho=rowDetalle.numero;
						for(var j=0;j<rowsProductosDetalle.length;j++){
							rowProductoDetalle= $("#gridProductosDetalleIslas_consultar").getRowData(rowsProductosDetalle[j]);
							if(capturaIdDetalle==rowProductoDetalle["idDetalleIsla.idDetalleIsla"]){
								rowProductoDetalle["idtipodespacho.numero"]=nroTipoDespacho;
								$('#gridProductosDetalleIslas_consultar').jqGrid('setRowData', rowsProductosDetalle[j],rowProductoDetalle );
							}
						}
					}
				}
			});
		},
		abrirBuscarProducto : function(){
			$("#idProductoSeleccionado").val("");
			$.ajax({ 
	       	 	url:baseURL + "pages/isladetalleproducto/abrirBuscarProducto",
	            type:'POST',
	            async:false,
	            beforeSend:loading.open,
	            data:{
	            	accion:$('#accionMantenimientoDetalleIsla').val(),
	            	numeroLados : $('#atiendeIsla').val()
	        	},
	           beforeSend:loading.open,
	            success:function(data){
	           	 loading.close();
	           	 $("#dialogBuscarProducto").html(data);
	           	 $("#dialogBuscarProducto").dialog({
	                    resizable: false,
	                    draggable: true,
	                    autoOpen: true,
	                    height:"auto",
	                    width: "auto",
	                    modal: true,
	                    dialogClass: 'dialogModal',
	                    title: title,
	                    closeText: "Cerrar",
	                    close: function(event, ui) {
	                        $(this).empty();
	                    }
	                });
	              }
	           });
		},
		cargarProductosAsociadosPorIdDetalle: function(nombreGrid, accion){
			var aux="";
			aux="_"+accion;
			var nombres = [
			               	'Id Producto Detalle Isla',
			               	'Id Detalle Isla',
			               	'Tipo de Despacho N°',
			                'Manguera N°',
			                '',
			                'Lado',
			                'Nombre Corto',
			                'Nombre Largo',
			                'Componente de almacenamiento',
			                'Valor actual del totalizador de ventas'
			               ];
			var columnas = [{
				name : "idDetalleIslaXProducto",
				width : 100,
				sortable : false,
				hidden : true,
				align : "center"
			},{
				name : "detalleIslaDTO.idDetalleIsla",
				width : 100,
				sortable : false,
				hidden : true,
				align : "center"
			},{
				name : "iddetalleisla.numero",
				width : 100,
				sortable : false,
				hidden : true,
				align : "center"
			},
			 {
				name : "numero",
				width : 80,
				sortable : false,
				hidden : false,
				align : "center"
			},
			 {
				name : "productoDTO.codigo",
				width : 80,
				sortable : false,
				hidden : true,
				align : "center"
			},
			 {
				name : "lado.descripcion",
				width : 70,
				sortable : false,
				hidden : false,
				align : "center"
			},
			 {
				name : "productoDTO.nombreCorto",
				width : 100,
				sortable : false,
				hidden : false,
				align : "center"
			},
			 {
				name : "productoDTO.nombreLargo",
				width : 120,
				sortable : false,
				hidden : false,
				align : "center"
			},
			 {
				name : "componenteAlmacenamientoManguera",
				width : 150,
				sortable : false,
				hidden : false,
				align : "center"
			},
			 {
				name : "valorActualTotalizadorVentasCadena",
				width : 100,
				sortable : false,
				hidden : false,
				align : "center"
			}
			];
			var url = "/siguoweb/pages/isladetalleproducto/findProductoDetalleIslasConsultaXDetalle";
			nombreGrid=nombreGrid+"_"+accion;
			$("#gridContenedor" + nombreGrid).html("");
			var grid = $("<table>", {
				"id" : "grid" + nombreGrid
			});
			var pager = $("<div>", {
				"id" : "paginacion" + nombreGrid
			});
			$("#gridContenedor" + nombreGrid).append(grid).append(pager);
			
			grid.jqGrid({
				url : url,
				datatype : "json",
				postData : {
					'idDetalleIsla': $('#idDetalleIsla').val()
				},
				hidegrid : false,
				rowNum : 5,
				mtype : 'GET',
				pager : "#paginacion" + nombreGrid,
				emptyrecords : "No se encontraron resultados",
				recordtext : "{0} - {1}",
				loadtext : "Cargando",
				colNames : nombres,
				colModel : columnas,
				height : "auto",
				viewrecords : true,
				caption : "Listado de Productos Asociados",
				jsonReader : {
					root : "filas",
					page : "pagina",
					total : "total",
					records : "registros",
					repeatitems : false,
					id :"idDetalleIslaXProducto"
				},
				onSelectRow : function(rowid, status) {
					grid.resetSelection();
				},
				loadComplete : function(data) {
					//ESTA ES LA GRILLA DESPUES DE AGREGAR UN PRODUCTO
					if(accion=="editar"){ 
						$('#ContextMenuProductosAsociadosEnDetalle'+aux).parent().css('opacity', 1);
						$('#ContextMenuProductosAsociadosEnDetalle'+aux).parent().remove();
						if($('#tipo').val()!='CO'){                           
							$('#divContextMenuProductosAsociadosEnDetalle'+aux)
									.html("<ul id='ContextMenuProductosAsociadosEnDetalle"+aux+"'>"
													+ "<li> <a value='EL-PRODUCTO' data-icon='ui-icon-trash' title='Eliminar'></a></li>"
											+ "</ul>");
						} else{

						}
						$('#ContextMenuProductosAsociadosEnDetalle'+aux).puicontextmenu({target : $('#gridProductosAsociadosEnDetalle_editar')});
					}else if(accion=="editar_TipoDespacho"){
						$('#ContextMenuProductosAsociadosEnDetalleEditarTipoDespacho'+aux).parent().css('opacity', 1);
						$('#ContextMenuProductosAsociadosEnDetalleEditarTipoDespacho'+aux).parent().remove();
						if($('#tipo').val()!='CO'){         
							$('#divContextMenuProductosAsociadosEnDetalleEditarTipoDespacho'+aux)
									.html("<ul id='ContextMenuProductosAsociadosEnDetalleEditarTipoDespacho"+aux+"'>"
											+ "<li> <a value='EL-PRODUCTO'></a></li>"
											+ "</ul>");
						} else{
						}
						$('#ContextMenuProductosAsociadosEnDetalleEditarTipoDespacho'+aux).puicontextmenu({target : $('#gridProductosAsociadosEnDetalleEditarTipoDespacho_editar_TipoDespacho')});
					}else if(accion=="consultar"){
						$('#ContextMenuProductoDetalleIslas'+aux).puicontextmenu({target : $('#gridProductosDetalleIslas_consultar')});
					}else{
						
					}
					lado1=data.lado1;
					lado2=data.lado2;
				},
				onRightClickRow : function(rowid, iRow, iCol, e) {
					if(accion=='editar'){
						$('#linkEliminarProductoDetalleIsla'+aux).attr('onClick','mantenimientoProductoDetalleIsla.validarEliminarProductoAsociado("' + rowid+ '","gridProductosAsociadosEnDetalle_editar","editar")');
						if ($('#divTagEnlacesProductosAsociadosEnDetalle'+aux+' input').html() != null) {
							$('#ContextMenuProductosAsociadosEnDetalle'+aux+' li a[value="EL-PRODUCTO"]').html($('#divTagEnlacesProductosAsociadosEnDetalle'+aux).html());
						} else {
							$('#ContextMenuProductosAsociadosEnDetalle'+aux+' li a[value="EL-PRODUCTO"]').remove();
						}						
						if($("#ContextMenuProductosAsociadosEnDetalle_editar a").length==0){
		            		$('#ContextMenuProductosAsociadosEnDetalle_editar').parent().css('opacity',0);
		            	}	
					}else if(accion=='editar_TipoDespacho'){
						$('#linkEliminarProductoDetalleIslaTipoDespacho'+aux).attr('onClick','mantenimientoProductoDetalleIsla.validarEliminarProductoAsociado("' + rowid+ '","gridProductosAsociadosEnDetalleEditarTipoDespacho_editar_TipoDespacho","editar_TipoDespacho")');
						if ($('#divEnlaceTagEliminarProducto'+aux+' input').html() != null) {
							$('#ContextMenuProductosAsociadosEnDetalleEditarTipoDespacho'+aux+' li a[value="EL-PRODUCTO"]').html($('#divEnlaceTagEliminarProducto'+aux).html());
						} else {
							$('#ContextMenuProductosAsociadosEnDetalleEditarTipoDespacho'+aux+' li a[value="EL-PRODUCTO"]').remove();
						}
						if($("#ContextMenuProductosAsociadosEnDetalleEditarTipoDespacho_editar_TipoDespacho a").length==0){
		            		$('#ContextMenuProductosAsociadosEnDetalleEditarTipoDespacho_editar_TipoDespacho').parent().css('opacity',0);
		            	}
					}				
				}
			});
		},
		validarEliminarProductoAsociado : function(rowid, idGrid,accion) {
			confirmer.open("¿Ud. est&aacute; seguro de eliminar el producto asociado seleccionada?","mantenimientoProductoDetalleIsla.procesarDesasociarProducto('" + rowid + "',"+ idGrid + ",'"+accion+"')");
		},
		procesarGridProductosBusqueda : function(nombreGrid){
			var nombres = ['IdProducto','Código', 'Nombre Corto', 'Nombre Largo'];
			var columnas = [{name : "idProducto",width : 150,sortable : false,hidden: true,align : "center"},
			                {name : "codigo",width : 150,sortable : false,hidden: false,align : "center"},
			                {name : "nombreCorto",width : 150,sortable : false,hidden: false,align : "center"},
			                {name : "nombreLargo", width : 240,sortable : false,hidden: false,align : "center"}
			                ];
			var url = "/siguoweb/pages/isladetalleproducto/buscarProducto";
			$('#gridContenedor'+nombreGrid).html("");
			var grid = $("<table>",{
				"id" : "grid" + nombreGrid
			});
			var pager = $("<div>",{
				"id" : "paginacion" + nombreGrid
			});
			$('#gridContenedor' + nombreGrid).append(grid).append(pager);
			grid.jqGrid({
				url : url,
				datatype: "json",
	            postData: {  
	            	 nombreLargo : $('#idNombreLargo').val(),
	            	 nombreCorto : $('#idNombreCorto').val(),
	            	 idUnidadSupervisada : $("#IdUnidadSupervisada").val()
	            },
	            hidegrid: false,
	            rowNum: 5,
	            mtype:'POST',
	            pager: "#paginacion"+nombreGrid,
	            emptyrecords: "No se encontraron resultados",
	            recordtext: "{0} - {1}",
	            loadtext: "Cargando",
	            colNames: nombres,
	            colModel: columnas,
	            height: "auto",
	            viewrecords: true,
	            caption: "Listado de Búsqueda de Productos",
	            jsonReader: {
	                root: "filas",
	                page: "pagina",
	                total: "total",
	                records: "registros",
	                repeatitems: false,
	                id: "idProducto"
	            },
	            onSelectRow: function(rowid, status) {
	            	$("#idProductoSeleccionado").val(rowid);
	            	mantenimientoProductoDetalleIsla.cargarComboComponenteAlmacenamientoManguera(rowid);
	            },
	            loadComplete: function(data){
	            }
			});
		},
		asociarProducto : function(){
			var	productoId= $("#idProductoSeleccionado").val();
			var idDetalleIsla = $('#idDetalleIsla').val();
			var lado = $('#idLado').val();
			var idIsla = $('#idIsla').val();
			var idCompartimientoManguera = $("#idCompartimientoManguera").val();
			$('#idCompartimientoManguera').removeClass("error");
			$('#valorActualTotalizadorVentas').removeClass("error");
			
			if(idCompartimientoManguera == ''){
				idCompartimientoManguera = null;
				$('#idCompartimientoManguera').addClass("error");
			}
			var valorActualTotalizadorVentas = $("#valorActualTotalizadorVentas").val();
			if(valorActualTotalizadorVentas == ''){
				valorActualTotalizadorVentas = null;
				$('#valorActualTotalizadorVentas').addClass("error");
			}
			
			var url =  "pages/isladetalleproducto/guardarProducto";
			
			if(productoId == ""){
				mensajeGrowl("warn", "Debe seleccionar un producto","");
			}else{
				if(valorActualTotalizadorVentas != null && idCompartimientoManguera != null){
					$.ajax({
						url : baseURL + url ,
						type : 'post',
						async: false,
						data:{
							lado : lado,
							idProducto : productoId,
							idDetalleIsla : idDetalleIsla,
							idIsla : idIsla,
							idCompartimientoManguera : idCompartimientoManguera,
							valorActualTotalizadorVentas : valorActualTotalizadorVentas
						},
						 //beforeSend:muestraLoading,
						success:function(data){
							//ocultaLoading();
							var GrillaActualizarProductos =$("#gridPantallaProductosAsociados").val(); 
							if(GrillaActualizarProductos=='editar_TipoDespacho'){
								if(data.resultado=="SUCCESS"){
									mensajeGrowl("success","Se agregó un nuevo Producto al registro" ,"");
									mantenimientoProductoDetalleIsla.cargarProductosAsociadosPorIdDetalle("ProductosAsociadosEnDetalleEditarTipoDespacho","editar_TipoDespacho");
									$("#dialogBuscarProducto").dialog("close");
								}else if(data.resultado=="RESTRICT"){
									mensajeGrowl("warn",data.mensaje ,"");
								}else{
									 mensajeGrowl("Error", data.mensaje,"");
								}
							}else if(GrillaActualizarProductos=='agregar_TipoDespacho'){
								if(data.resultado=="SUCCESS"){
									mensajeGrowl("success","Se agregó un nuevo Producto al registro" ,"");
									mantenimientoProductoDetalleIsla.cargarProductosAsociadosPorIdDetalle("ProductosAsociadosEnDetalle","editar");
									$("#dialogBuscarProducto").dialog("close");
								}else if(data.resultado=="RESTRICT"){
									mensajeGrowl("warn",data.mensaje ,"");
								}else{
									 mensajeGrowl("Error", data.mensaje,"");
								}
							}else{
								
							}
						},
						error:errorAjax
					});
				}
			}
		},
		procesarDesasociarProducto : function(rowid, idGrid, accion) {
			$.ajax({
				url : baseURL + "pages/isladetalleproducto/eliminarProducto",
				type : 'post',
				async : false,
				data : {
					idDetalleIslaXProducto : rowid
				},
				beforeSend : muestraLoading,
				success : function(data) {
					ocultaLoading();
					if(accion=="editar"){
						if (data.resultado == "SUCCESS") {
							mantenimientoProductoDetalleIsla.cargarProductosAsociadosPorIdDetalle("ProductosAsociadosEnDetalle","editar");
							mensajeGrowl("success", data.mensaje, "");
						} else {
							mensajeGrowl("error", data.mensaje, "");
						}
					}else if(accion="editar_TipoDespacho"){
						if (data.resultado == "SUCCESS") {
							mantenimientoProductoDetalleIsla.cargarProductosAsociadosPorIdDetalle("ProductosAsociadosEnDetalleEditarTipoDespacho","editar_TipoDespacho");
							mensajeGrowl("success", data.mensaje, "");
						} else {
							mensajeGrowl("error", data.mensaje, "");
						}
					}					
				},
				error : errorAjax
			});
	},
	cargarComboComponenteAlmacenamientoManguera : function(idProducto){
		var idUnidadSupervisada = $("#IdUnidadSupervisada").val();
		
		$.ajax({
			url : baseURL + "pages/isladetalleproducto/listarCompartimientosUnidadSupervisadaProductoManguera",
			type : 'post',
			async : false,
			data : {
				idProducto :idProducto,
				idUnidadSupervisada :idUnidadSupervisada
			},
			beforeSend : muestraLoading,
			success : function(data) {
				ocultaLoading();
				if (data.resultado == "SUCCESS") {
					procesarComboComponenteAlmacenamiento(data)
				}
			},
			error : errorAjax
		});
	},
	validarComponenteAlmacenamientoValorActualTotalizadorVentas: function (){
		
	}
}

$(function() {
	confirmer.start();
	boton.closeDialog();
	$('#btnNuevaIsla').on('click', function () {
		mantenimientoIsla.abrirNuevoIslas('insertar', "", 'gridIsla');
		$("#accionIsla").val("insertar");
    });
	mantenimientoIsla.procesarGridIslas('Islas');
});


function procesarComboComponenteAlmacenamiento(data){
	cargarSelect(data);
}

function cargarSelect(data){
	var dato = null;
	var options = '';
	options = optionVacia('--SELECCIONE--');
	var lista = data.lista;
	if(lista != null && lista.length && lista.length > 0){
		arrayData = new Array();
        for(var i=0; i<lista.length; i++){
        	dato = { label: null, value: null, valueCode: null };
        	dato.label = lista[i].label;
        	dato.value = lista[i].value;
        	dato.valueCode = nvl(lista[i].valueCode,'');
        	arrayData[i] = dato;
        	options += '<option value="'+lista[i].value+'" codigo="'+nvl(lista[i].valueCode,'')+'">'+lista[i].label+"</option>";
        }
	}
	$('#idCompartimientoManguera').html(options);
}

function nvl(value1, value2){
	if(value1 == null || value1 == undefined || value1 == 'null'){
		return value2;
	}else{
		return value1;
	}
}

function optionVacia(defaultText){
	return '<option selected value="">' + defaultText + '</option>';
}
