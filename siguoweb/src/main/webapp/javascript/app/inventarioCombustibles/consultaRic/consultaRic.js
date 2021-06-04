var contextPath = $('#contextPath').val();
var codigoSi = $('#codigoSi').val();
var codigoNo = $('#codigoNo').val();
var codigoEstadoActivo = $('#codigoEstadoActivo').val();
var codigoEstadoInactivo = $('#codigoEstadoInactivo').val();
var codigoTipoReporteRicConsultaRegistrosDiarios = $('#codigoTipoReporteRicConsultaRegistrosDiarios').val();
var codigoTipoReporteRicRegistrosHoraCorteFueraRango = $('#codigoTipoReporteRicRegistrosHoraCorteFueraRango').val();
var codigoTipoReporteRicRankingModificacionesRic = $('#codigoTipoReporteRicRankingModificacionesRic').val();
var codigoTipoReporteRicRankingMensajesConfirmacionHoraCorteRic = $('#codigoTipoReporteRicRankingMensajesConfirmacionHoraCorteRic').val();
var codigoTipoReporteRicModificacionesCapacidadCompraScop = $('#codigoTipoReporteRicModificacionesCapacidadCompraScop').val();
var urlTiposReporteRic = contextPath + '/pages/consultaRic/listarTiposReporteRicBean/';
var urlCompartimientosByUnidadSupervisada = contextPath + '/pages/consultaRic/listarCompartimientosUnidadSupervisadaProductoBean/';
var urlTiposCanalRic = contextPath + '/pages/consultaRic/listarTiposCanalRicBean/';
var urlTiposOperacionRic = contextPath + '/pages/consultaRic/listarTiposOperacionRicBean/';
var urlTiposOperacionModificacionCapacidadCompraScop = contextPath + '/pages/consultaRic/listarTiposOperacionModificacionCapacidadCompraScopBean';
var urlEstadosOperacionModificacionCapacidadCompraScop = contextPath + '/pages/consultaRic/listarEstadosOperacionModificacionCapacidadCompraScopBean';
var urlEstadosCausalBloqueoCapacidadCompraScop = contextPath + '/pages/consultaRic/listarEstadosCausalBloqueoCapacidadCompraScopBean';

$(document).ready(function() {
	//asociación de eventos a controles
	$('#buscar-boton').click(function() {
		if($('#idTipoReporteRicMaestro').val() != ''){
			var codigoTipoReporteRic = $('#idTipoReporteRicMaestro option:selected').attr('codigo');
			if(codigoTipoReporteRic == codigoTipoReporteRicConsultaRegistrosDiarios){
				buscarRegistrosDiarios();
			}else if(codigoTipoReporteRic == codigoTipoReporteRicRegistrosHoraCorteFueraRango){
				buscarRegistrosHoraCorteFueraRango();
			}else if(codigoTipoReporteRic == codigoTipoReporteRicRankingModificacionesRic){
				buscarRankingModificacionesRic();
			}else if(codigoTipoReporteRic == codigoTipoReporteRicRankingMensajesConfirmacionHoraCorteRic){
				buscarRankingMensajesConfirmacionHoraCorteRic();
			}else if(codigoTipoReporteRic == codigoTipoReporteRicModificacionesCapacidadCompraScop){
				buscarModificacionesCapacidadCompraScop();
			}else{
				mensajeGrowl("error", "No est&aacute; habilitado el tipo de consulta seleccionado", "");
			}
		}else{
			mensajeGrowl("error", "Primero debe seleccionar un tipo de consulta", "");
		}
    });
	
	$('#limpiar-boton').click(function() {
		limpiarFiltrosBusqueda();
    });
	
	$('#idTipoReporteRicMaestro').change(function() {
		mostrarFiltrosBusqueda(this.value);
    });
	
	$('#idProducto-consultaRegistrosDiarios').change(function() {
		cargarCompartimientosConsultaRegistrosDiarios(this.value,'');
	});
	
	$('#nombreProducto-consultaRegistrosDiarios').change(function() {
		if(this.value == ''){
			var options = Osinergmin.ui.utils.optionVacia('--Todos--');
			$('#idCompartimiento-consultaRegistrosDiarios').html(options);
		}
	});
	
	$('#idProducto-modificacionesCapacidadCompraScop').change(function() {
		cargarCompartimientosModificacionesCapacidadCompraScop(this.value,'');
	});
	
	$('#nombreProducto-modificacionesCapacidadCompraScop').change(function() {
		if(this.value == ''){
			var options = Osinergmin.ui.utils.optionVacia('--Todos--');
			$('#idCompartimiento-modificacionesCapacidadCompraScop').html(options);
		}
	});
	
	//para generar el autocomplete de productos (registros diarios)
  	$('#nombreProducto-consultaRegistrosDiarios').autocomplete({
			source: function(request, response){
				$('#idProducto-consultaRegistrosDiarios').val('');
				$.ajax({
					url: contextPath + '/pages/consultaRic/productosJSON?idUnidadSupervisada=' + $('#idUnidadSupervisada-consultaRegistrosDiarios').val() + '&estadoProducto=1&term=' + encodeURIComponent(request.term),
					dataType: "json",
					success: function(data){
						$('#nombreProducto-consultaRegistrosDiarios').removeClass('ui-autocomplete-loading');
						if(data && data.length && data.length > 0){
  						response($.map(data, function(item){
  							return {
  								label: item.label.replace(
										new RegExp(
											'(?![^&;]+;)(?!<[^<>]*)(' +
											$.ui.autocomplete.escapeRegex(request.term) +
											')(?![^<>]*>)(?![^&;]+;)', 'gi'
										), '<strong>$1</strong>' ),
									value: $('<div>').html(item.value).text(),
	    							option: $('<div>').html(item.label).text()
  							};
  						}));
						}else{
							$('#nombreProducto-consultaRegistrosDiarios').autocomplete('close');
						}
					}
				});
			},
			minLength: 3,
			focus: function(event, ui){
				event.preventDefault();
				$('#nombreProducto-consultaRegistrosDiarios').val(ui.item.option);
			},
			select: function(event, ui){
				event.preventDefault();
				$('#idProducto-consultaRegistrosDiarios').val(ui.item.value);
				$('#nombreProducto-consultaRegistrosDiarios').val(ui.item.option);
				$('#nombreProducto-shadow-consultaRegistrosDiarios').val(ui.item.option);
				cargarCompartimientosConsultaRegistrosDiarios(ui.item.value, $('#idUnidadSupervisada-consultaRegistrosDiarios').val());
			},
			open: function(){
				$(this).removeClass('ui-corner-all').addClass('ui-corner-top');
			},
			close: function(){
				$(this).removeClass('ui-corner-top').addClass('ui-corner-all');
			}
		}).data('ui-autocomplete')._renderItem = function(ul, item){
			return $('<li></li>')
				.data('ui-autocomplete-item', item)
				.append('<a>' + item.label + '</a>')
				.appendTo(ul);
	};
	
	//para generar el autocomplete de productos (registros hora corte fuera rango)
  	$('#nombreProducto-registrosHoraCorteFueraRango').autocomplete({
			source: function(request, response){
				$('#idProducto-registrosHoraCorteFueraRango').val('');
				$.ajax({
					url: contextPath + '/pages/consultaRic/productosJSON?idUnidadSupervisada=' + $('#idUnidadSupervisada-registrosHoraCorteFueraRango').val() + '&estadoProducto=1&term=' + encodeURIComponent(request.term),
					dataType: "json",
					success: function(data){
						$('#nombreProducto-registrosHoraCorteFueraRango').removeClass('ui-autocomplete-loading');
						if(data && data.length && data.length > 0){
  						response($.map(data, function(item){
  							return {
  								label: item.label.replace(
										new RegExp(
											'(?![^&;]+;)(?!<[^<>]*)(' +
											$.ui.autocomplete.escapeRegex(request.term) +
											')(?![^<>]*>)(?![^&;]+;)', 'gi'
										), '<strong>$1</strong>' ),
									value: $('<div>').html(item.value).text(),
	    							option: $('<div>').html(item.label).text()
  							};
  						}));
						}else{
							$('#nombreProducto-registrosHoraCorteFueraRango').autocomplete('close');
						}
					}
				});
			},
			minLength: 3,
			focus: function(event, ui){
				event.preventDefault();
				$('#nombreProducto-registrosHoraCorteFueraRango').val(ui.item.option);
			},
			select: function(event, ui){
				event.preventDefault();
				$('#idProducto-registrosHoraCorteFueraRango').val(ui.item.value);
				$('#nombreProducto-registrosHoraCorteFueraRango').val(ui.item.option);
				$('#nombreProducto-shadow-registrosHoraCorteFueraRango').val(ui.item.option);
				cargarCompartimientosConsultaRegistrosDiarios(ui.item.value, $('#idUnidadSupervisada-registrosHoraCorteFueraRango').val());
			},
			open: function(){
				$(this).removeClass('ui-corner-all').addClass('ui-corner-top');
			},
			close: function(){
				$(this).removeClass('ui-corner-top').addClass('ui-corner-all');
			}
		}).data('ui-autocomplete')._renderItem = function(ul, item){
			return $('<li></li>')
				.data('ui-autocomplete-item', item)
				.append('<a>' + item.label + '</a>')
				.appendTo(ul);
	};
	
	//para generar el autocomplete de productos (ranking de modificaciones)
  	$('#nombreProducto-rankingModificacionesRic').autocomplete({
			source: function(request, response){
				$('#idProducto-rankingModificacionesRic').val('');
				$.ajax({
					url: contextPath + '/pages/consultaRic/productosJSON?idUnidadSupervisada=' + $('#idUnidadSupervisada-rankingModificacionesRic').val() + '&estadoProducto=1&term=' + encodeURIComponent(request.term),
					dataType: "json",
					success: function(data){
						$('#nombreProducto-rankingModificacionesRic').removeClass('ui-autocomplete-loading');
						if(data && data.length && data.length > 0){
  						response($.map(data, function(item){
  							return {
  								label: item.label.replace(
										new RegExp(
											'(?![^&;]+;)(?!<[^<>]*)(' +
											$.ui.autocomplete.escapeRegex(request.term) +
											')(?![^<>]*>)(?![^&;]+;)', 'gi'
										), '<strong>$1</strong>' ),
									value: $('<div>').html(item.value).text(),
	    							option: $('<div>').html(item.label).text()
  							};
  						}));
						}else{
							$('#nombreProducto-rankingModificacionesRic').autocomplete('close');
						}
					}
				});
			},
			minLength: 3,
			focus: function(event, ui){
				event.preventDefault();
				$('#nombreProducto-rankingModificacionesRic').val(ui.item.option);
			},
			select: function(event, ui){
				event.preventDefault();
				$('#idProducto-rankingModificacionesRic').val(ui.item.value);
				$('#nombreProducto-rankingModificacionesRic').val(ui.item.option);
				$('#nombreProducto-shadow-rankingModificacionesRic').val(ui.item.option);
				cargarCompartimientosConsultaRegistrosDiarios(ui.item.value, $('#idUnidadSupervisada-rankingModificacionesRic').val());
			},
			open: function(){
				$(this).removeClass('ui-corner-all').addClass('ui-corner-top');
			},
			close: function(){
				$(this).removeClass('ui-corner-top').addClass('ui-corner-all');
			}
		}).data('ui-autocomplete')._renderItem = function(ul, item){
			return $('<li></li>')
				.data('ui-autocomplete-item', item)
				.append('<a>' + item.label + '</a>')
				.appendTo(ul);
	};
	
	$('#filtrarPorProducto-rankingModificacionesRic').change(function() {
		$('#rankingModificacionesRic-grid').jqGrid('clearGridData');
		if(this.value == codigoNo){
			$('#idProducto-rankingModificacionesRic-tr').hide();
			configurarGrillaRankingModificaciones(1);
		}else{
			$('#idProducto-rankingModificacionesRic-tr').show();
			var idUnidadSupervisada = $('#idUnidadSupervisada-rankingModificacionesRic').val();
			if($('#idUnidadSupervisada-rankingModificacionesRic').val() != ''){
				Osinergmin.ui.utils.cargarCombo(urlProductosByUnidadSupervisada + idUnidadSupervisada + '/'+ 'true', $('#idProducto-rankingModificacionesRic'), '--Todos--', null, null, null, null, true, null, null, null);
			}	
			configurarGrillaRankingModificaciones(2);
		}
	});
	
	//para generar el autocomplete de productos (modificaciones de capacidad de compra en el SCOP)
  	$('#nombreProducto-modificacionesCapacidadCompraScop').autocomplete({
			source: function(request, response){
				$('#idProducto-modificacionesCapacidadCompraScop').val('');
				$.ajax({
					url: contextPath + '/pages/consultaRic/productosJSON?idUnidadSupervisada=' + $('#idUnidadSupervisada-modificacionesCapacidadCompraScop').val() + '&estadoProducto=1&term=' + encodeURIComponent(request.term),
					dataType: "json",
					success: function(data){
						$('#nombreProducto-modificacionesCapacidadCompraScop').removeClass('ui-autocomplete-loading');
						if(data && data.length && data.length > 0){
  						response($.map(data, function(item){
  							return {
  								label: item.label.replace(
										new RegExp(
											'(?![^&;]+;)(?!<[^<>]*)(' +
											$.ui.autocomplete.escapeRegex(request.term) +
											')(?![^<>]*>)(?![^&;]+;)', 'gi'
										), '<strong>$1</strong>' ),
									value: $('<div>').html(item.value).text(),
	    							option: $('<div>').html(item.label).text()
  							};
  						}));
						}else{
							$('#nombreProducto-modificacionesCapacidadCompraScop').autocomplete('close');
						}
					}
				});
			},
			minLength: 3,
			focus: function(event, ui){
				event.preventDefault();
				$('#nombreProducto-modificacionesCapacidadCompraScop').val(ui.item.option);
			},
			select: function(event, ui){
				event.preventDefault();
				$('#idProducto-modificacionesCapacidadCompraScop').val(ui.item.value);
				$('#nombreProducto-modificacionesCapacidadCompraScop').val(ui.item.option);
				$('#nombreProducto-shadow-modificacionesCapacidadCompraScop').val(ui.item.option);
				cargarCompartimientosModificacionesCapacidadCompraScop(ui.item.value, $('#idUnidadSupervisada-modificacionesCapacidadCompraScop').val());
			},
			open: function(){
				$(this).removeClass('ui-corner-all').addClass('ui-corner-top');
			},
			close: function(){
				$(this).removeClass('ui-corner-top').addClass('ui-corner-all');
			}
		}).data('ui-autocomplete')._renderItem = function(ul, item){
			return $('<li></li>')
				.data('ui-autocomplete-item', item)
				.append('<a>' + item.label + '</a>')
				.appendTo(ul);
	};

    //para inicializar los datepickers
	Osinergmin.ui.utils.setSimpleMonthPicker($('#periodoRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios'));
	Osinergmin.ui.utils.setSimpleMonthPicker($('#periodoRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaRegistroRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaRegistroRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios'));
	Osinergmin.ui.utils.setSimpleMonthPicker($('#periodoRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango'));
	Osinergmin.ui.utils.setSimpleMonthPicker($('#periodoRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaRegistroRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaRegistroRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango'));
	Osinergmin.ui.utils.setSimpleMonthPicker($('#periodoRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic'));
	Osinergmin.ui.utils.setSimpleMonthPicker($('#periodoRegistroDiarioInventarioCombustiblesHasta-rankingModificacionesRic'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-rankingModificacionesRic'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-modificacionesCapacidadCompraScop'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-modificacionesCapacidadCompraScop'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaOperacionModificacionCapacidadCompraScopDesde-modificacionesCapacidadCompraScop'));
	Osinergmin.ui.utils.setSimpleDatePicker($('#fechaOperacionModificacionCapacidadCompraScopHasta-modificacionesCapacidadCompraScop'));
	
	//para cargar los combos
    Osinergmin.ui.utils.cargarCombo(urlTiposReporteRic + 'true', $('#idTipoReporteRicMaestro'), '--Seleccione--', null, null, null, null, true, mostrarFiltrosBusqueda, null, null);
    Osinergmin.ui.utils.cargarCombo(urlTiposCanalRic + 'true', $('#idTipoCanalMaestro-consultaRegistrosDiarios'), '--Todos--', null, null, null, null, true, null, null, null);
    Osinergmin.ui.utils.cargarCombo(urlTiposOperacionRic + 'true', $('#idTipoOperacionMaestro-consultaRegistrosDiarios'), '--Todos--', null, null, null, null, true, null, null, null);
    Osinergmin.ui.utils.cargarCombo(urlTiposOperacionModificacionCapacidadCompraScop, $('#tipoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop'), '--Todos--', null, null, null, null, true, null, null, null);
    Osinergmin.ui.utils.cargarCombo(urlEstadosOperacionModificacionCapacidadCompraScop, $('#estadoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop'), '--Todos--', null, null, null, null, true, null, null, null);
    Osinergmin.ui.utils.cargarCombo(urlEstadosCausalBloqueoCapacidadCompraScop, $('#estadoCausalBloqueoCapacidadCompraScop-modificacionesCapacidadCompraScop'), '--Todos--', null, null, null, null, true, null, null, null);
    
    //grilla de consulta de registros diarios
    $('#consultaRegistrosDiarios-grid').jqGrid({
        datatype: 'json',
        autowidth: false,
        shrinkToFit: false,
        height: "auto",
        width: "auto",
        colNames: [
			'Codigo del historial',
            'EVP',
			'Producto', 
            'Componente de almacenamiento',
            'Periodo',
            'Canal de registro',
            'Tipo de operaci&oacute;n',
            'Fecha y hora de corte',
            'Fecha y hora de registro',
            'Usuario que realiz&oacute; el registro',
            'Existencias seg&uacute;n inventario f&iacute;sico anterior (E)',
            'Ingresos por compras (C)',
            'Salidas por ventas (V)',
            'Nueva existencia te&oacute;rica (ET = E + C - V)',
            'Nueva existencia f&iacute;sica seg&uacute;n medici&oacute;n (EF)',
            'Diferencia entre existencia te&oacute;rica y f&iacute;sica (DI = ET - EF)',
            'Devoluciones (D)',
            'Observaciones',
            'N&uacute;mero de correciones',
            'N&uacute;mero de RHO',
            'Vigente',
            'Estado'
        ],
        colModel: [  
			{
                name: 'idHistorialRegistroDiarioInventarioCombustibles', index: 'idHistorialRegistroDiarioInventarioCombustibles',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'evp', index: 'evp',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'nombreProducto', index: 'nombreProducto',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'nombreComponenteAlmacenamiento', index: 'nombreComponenteAlmacenamiento',
                width: 300, align: 'left', sortable: false
            },
            {
                name: 'periodoRegistroDiarioInventarioCombustibles', index: 'periodoRegistroDiarioInventarioCombustibles',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'nombreTipoCanalMaestro', index: 'nombreTipoCanalMaestro',
                width: 120, align: 'left', sortable: false
            },
            {
                name: 'nombreTipoOperacionMaestro', index: 'nombreTipoOperacionMaestro',
                width: 120, align: 'left', sortable: false
            },
            {
                name: 'fechaCorteRegistroDiarioInventarioCombustibles', index: 'fechaCorteRegistroDiarioInventarioCombustibles',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'fechaRegistroDiarioInventarioCombustibles', index: 'fechaRegistroDiarioInventarioCombustibles',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'usuarioRegistroDiarioInventarioCombustibles', index: 'usuarioRegistroDiarioInventarioCombustibles',
                width: 100, align: 'left', sortable: false
            },
            {
                name: 'existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles', index: 'existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'comprasRegistroDiarioInventarioCombustibles', index: 'comprasRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'ventasRegistroDiarioInventarioCombustibles', index: 'ventasRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'existenciaTeoricaActualRegistroDiarioInventarioCombustibles', index: 'existenciaTeoricaActualRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'existenciaFisicaActualRegistroDiarioInventarioCombustibles', index: 'existenciaFisicaActualRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'diferenciaExistenciasRegistroDiarioInventarioCombustibles', index: 'diferenciaExistenciasRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'devolucionesRegistroDiarioInventarioCombustibles', index: 'devolucionesRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'observacionesHistorialRegistroDiarioInventarioCombustibles', index: 'observacionesHistorialRegistroDiarioInventarioCombustibles',
                width: 300, align: 'left', sortable: false
            },
            {
                name: 'numeroCorreccionesRegistroDiarioInventarioCombustibles', index: 'numeroCorreccionesRegistroDiarioInventarioCombustibles',
                width: 80, align: 'right', sortable: false
            },
            {
                name: 'numeroRho', index: 'numeroRho',
                width: 150, align: 'center', sortable: false
            },
            {
                name: 'nombreVigenteHistorialRegistroDiarioInventarioCombustibles', index: 'nombreVigenteHistorialRegistroDiarioInventarioCombustibles',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'nombreEstadoHistorialRegistroDiarioInventarioCombustibles', index: 'nombreEstadoHistorialRegistroDiarioInventarioCombustibles',
                width: 100, align: 'center', sortable: false
            }
        ],
        sortname: 'idHistorialRegistroDiarioInventarioCombustibles',
        sortorder: 'desc',
        autoencode: true,
        rowNum: 10,
        rowList: [10, 20, 30],
        rownumbers: true,
        mtype: 'GET',
        pager: '#consultaRegistrosDiarios-pager',
        pgbuttons: true,
        pgtext: true,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        loadtext: 'Cargando...',
        emptyrecords: 'No se encontr&oacute; resultados',
        caption: 'Consulta de Registros Diarios',
		beforeRequest: function(){
			return false;
		}
    });
    
    $('#consultaRegistrosDiarios-grid').jqGrid('navGrid', '#consultaRegistrosDiarios-pager', {
        edit:		false,
        add:		false,
        del:		false,
        search:		false,
        view:		false,
        refresh:	false
    }).navButtonAdd('#consultaRegistrosDiarios-pager', { caption: 'Exportar a Excel&nbsp;&nbsp;', buttonicon: 'ui-icon-arrowthickstop-1-s', onClickButton: exportarRegistrosDiarios, title: 'Exportar a Excel'});
    
    $('#consultaRegistrosDiarios-grid').jqGrid('setGridParam', {
        beforeRequest: function() {
            return true;
        }
    });
    
    //grilla de registros con hora de corte fuera de rango
    $('#registrosHoraCorteFueraRango-grid').jqGrid({
        datatype: 'json',
        autowidth: false,
        shrinkToFit: false,
        height: "auto",
        width: "auto",
        colNames: [
			'Codigo del registro',
            'EVP',
			'Producto', 
            'Componente de almacenamiento',
            'Periodo',
            'Canal de registro',
            'Fecha y hora de corte',
            'Fecha y hora de registro',
            'Usuario que realiz&oacute; el registro',
            'Existencias seg&uacute;n inventario f&iacute;sico anterior (E)',
            'Ingresos por compras (C)',
            'Salidas por ventas (V)',
            'Nueva existencia te&oacute;rica (ET = E + C - V)',
            'Nueva existencia f&iacute;sica seg&uacute;n medici&oacute;n (EF)',
            'Diferencia entre existencia te&oacute;rica y f&iacute;sica (DI = ET - EF)',
            'Devoluciones (D)',
            'Observaciones',
            'N&uacute;mero de correciones',
            'N&uacute;mero de RHO'
        ],
        colModel: [  
			{
                name: 'idRegistroDiarioInventarioCombustibles', index: 'idRegistroDiarioInventarioCombustibles',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'evp', index: 'evp',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'nombreProducto', index: 'nombreProducto',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'nombreComponenteAlmacenamiento', index: 'nombreComponenteAlmacenamiento',
                width: 300, align: 'left', sortable: false
            },
            {
                name: 'periodoRegistroDiarioInventarioCombustibles', index: 'periodoRegistroDiarioInventarioCombustibles',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'nombreTipoCanalMaestro', index: 'nombreTipoCanalMaestro',
                width: 120, align: 'left', sortable: false
            },
            {
                name: 'fechaCorteRegistroDiarioInventarioCombustibles', index: 'fechaCorteRegistroDiarioInventarioCombustibles',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'fechaRegistroDiarioInventarioCombustibles', index: 'fechaRegistroDiarioInventarioCombustibles',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'usuarioRegistroDiarioInventarioCombustibles', index: 'usuarioRegistroDiarioInventarioCombustibles',
                width: 100, align: 'left', sortable: false
            },
            {
                name: 'existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles', index: 'existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'comprasRegistroDiarioInventarioCombustibles', index: 'comprasRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'ventasRegistroDiarioInventarioCombustibles', index: 'ventasRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'existenciaTeoricaActualRegistroDiarioInventarioCombustibles', index: 'existenciaTeoricaActualRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'existenciaFisicaActualRegistroDiarioInventarioCombustibles', index: 'existenciaFisicaActualRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'diferenciaExistenciasRegistroDiarioInventarioCombustibles', index: 'diferenciaExistenciasRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'devolucionesRegistroDiarioInventarioCombustibles', index: 'devolucionesRegistroDiarioInventarioCombustibles',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'observacionesHistorialRegistroDiarioInventarioCombustibles', index: 'observacionesHistorialRegistroDiarioInventarioCombustibles',
                width: 300, align: 'left', sortable: false
            },
            {
                name: 'numeroCorreccionesRegistroDiarioInventarioCombustibles', index: 'numeroCorreccionesRegistroDiarioInventarioCombustibles',
                width: 80, align: 'right', sortable: false
            },
            {
                name: 'numeroRho', index: 'numeroRho',
                width: 150, align: 'center', sortable: false
            }
        ],
        sortname: 'idRegistroDiarioInventarioCombustibles',
        sortorder: 'desc',
        autoencode: true,
        rowNum: 10,
        rowList: [10, 20, 30],
        rownumbers: true,
        mtype: 'GET',
        pager: '#registrosHoraCorteFueraRango-pager',
        pgbuttons: true,
        pgtext: true,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        loadtext: 'Cargando...',
        emptyrecords: 'No se encontr&oacute; resultados',
        caption: 'Registros realizados con hora de corte fuera de rango',
		beforeRequest: function(){
			return false;
		}
    });
    
    $('#registrosHoraCorteFueraRango-grid').jqGrid('navGrid', '#registrosHoraCorteFueraRango-pager', {
        edit:		false,
        add:		false,
        del:		false,
        search:		false,
        view:		false,
        refresh:	false
    }).navButtonAdd('#registrosHoraCorteFueraRango-pager', { caption: 'Exportar a Excel&nbsp;&nbsp;', buttonicon: 'ui-icon-arrowthickstop-1-s', onClickButton: exportarRegistrosHoraCorteFueraRango, title: 'Exportar a Excel'});
    
    $('#registrosHoraCorteFueraRango-grid').jqGrid('setGridParam', {
        beforeRequest: function() {
            return true;
        }
    });
    
    //grilla de ranking de modificaciones en el RIC
    $('#rankingModificacionesRic-grid').jqGrid({
        datatype: 'json',
        height: 300,
        colNames: [
            '', 
            'EVP', 
            '',
            'Producto',
            'N&uacute;mero de modificaciones',
            ''
        ],
        colModel: [  
            {
                name: 'idUnidadSupervisada', index: 'idUnidadSupervisada',
                hidden: true
            },
            {
                name: 'evp', index: 'evp',
                width: 400, align: 'left', sortable: false
            },
            {
                name: 'idProducto', index: 'idProducto',
                hidden: true
            },
            {
                name: 'nombreProducto', index: 'nombreProducto',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'numeroModificacionesRegistroDiarioInventarioCombustibles', index: 'numeroModificacionesRegistroDiarioInventarioCombustibles',
                width: 120, align: 'right', sortable: false
            },
            {
            	name: 'btnVerDetalle', 
            	width: 20, align: 'center', sortable: false, formatter: buttonViewDetailFormatter, viewable: false
            }
        ],
        autoencode: true,
        rowNum: 10,
        rowList: [10, 20, 30],
        rownumbers: true,
        mtype: 'GET',
        pager: '#rankingModificacionesRic-pager',
        pgbuttons: true,
        pgtext: true,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        loadtext: 'Cargando...',
        emptyrecords: 'No se encontr&oacute; resultados',
        caption: 'Ranking de modificaciones del RIC',
		beforeRequest: function(){
			return false;
		}
    });
    
    $('#rankingModificacionesRic-grid').jqGrid('navGrid', '#rankingModificacionesRic-pager', {
        edit:		false,
        add:		false,
        del:		false,
        search:		false,
        view:		false,
        refresh:	false
    }).navButtonAdd('#rankingModificacionesRic-pager', { caption: 'Exportar a Excel&nbsp;&nbsp;', buttonicon: 'ui-icon-arrowthickstop-1-s', onClickButton: exportarRankingModificacionesRic, title: 'Exportar a Excel'});
    
    $('#rankingModificacionesRic-grid').jqGrid('setGridParam', {
        beforeRequest: function() {
            return true;
        }
    });
    
    configurarGrillaRankingModificaciones(1);
    
    //grilla de ranking de mensajes de confirmación de hora de corte en el RIC
    $('#rankingMensajesConfirmacionHoraCorteRic-grid').jqGrid({
        datatype: 'json',
        autowidth: false,
        shrinkToFit: false,
        height: 300,
        width: 770,
        colNames: [
			'Codigo de la confirmaci&oacute;n',
            'EVP',
			'N&uacute;mero actual de confirmaciones', 
            'N&uacute;mero acumulado de confirmaciones'
        ],
        colModel: [  
            {
                name: 'idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada', index: 'idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'evp', index: 'evp',
                width: 400, align: 'left', sortable: false
            },
            {
                name: 'numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada', index: 'numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada',
                width: 120, align: 'right', sortable: false
            },
            {
                name: 'numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada', index: 'numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada',
                width: 120, align: 'right', sortable: false
            }
        ],
        sortname: 'numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada',
        sortorder: 'desc',
        autoencode: true,
        rowNum: 10,
        rowList: [10, 20, 30],
        rownumbers: true,
        mtype: 'GET',
        pager: '#rankingMensajesConfirmacionHoraCorteRic-pager',
        pgbuttons: true,
        pgtext: true,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        loadtext: 'Cargando...',
        emptyrecords: 'No se encontr&oacute; resultados',
        caption: 'Ranking de mensajes de confirmaci&oacute;n por hora de corte en el RIC',
		beforeRequest: function(){
			return false;
		}
    });
    
    $('#rankingMensajesConfirmacionHoraCorteRic-grid').jqGrid('navGrid', '#rankingMensajesConfirmacionHoraCorteRic-pager', {
        edit:		false,
        add:		false,
        del:		false,
        search:		false,
        view:		false,
        refresh:	false
    }).navButtonAdd('#rankingMensajesConfirmacionHoraCorteRic-pager', { caption: 'Exportar a Excel&nbsp;&nbsp;', buttonicon: 'ui-icon-arrowthickstop-1-s', onClickButton: exportarRankingMensajesConfirmacionHoraCorteRic, title: 'Exportar a Excel'});
    
    $('#rankingMensajesConfirmacionHoraCorteRic-grid').jqGrid('setGridParam', {
        beforeRequest: function() {
            return true;
        }
    });
    
    //definición del popup de detalle de ranking de modificaciones del Ric
    $('#rankingMensajesConfirmacionHoraCorteRic-ric-dialog-form').dialog({
    	autoOpen: false,
		width: 1400,
		modal: true,
		resizable: false,
		open: function(){
		},
		close: function(){
			$('#rankingModificacionesRic-ric-grid').jqGrid('clearGridData');
		}
	});
    
    //grilla de registros diarios
    $('#rankingModificacionesRic-ric-grid').jqGrid({
        datatype: 'json',
        autowidth: false,
        height: "auto",
        width: "auto",       
        colNames: [
                   'Codigo del historial',
                   '',
       			   'Producto', 
                   'Componente de almacenamiento',
                   'Periodo',
                   'Canal de registro',
                   'Tipo de operaci&oacute;n',
                   'Fecha y hora de corte',
                   'Fecha y hora de registro',
                   'Usuario que realiz&oacute; el registro',
                   'Existencias seg&uacute;n inventario f&iacute;sico anterior (E)',
                   'Ingresos por compras (C)',
                   'Salidas por ventas (V)',
                   'Nueva existencia te&oacute;rica (ET = E + C - V)',
                   'Nueva existencia f&iacute;sica seg&uacute;n medici&oacute;n (EF)',
                   'Diferencia entre existencia te&oacute;rica y f&iacute;sica (DI = ET - EF)',
                   'Devoluciones (D)',
                   'Observaciones',
                   'N&uacute;mero de correciones',
                   'N&uacute;mero de RHO',
                   'Vigente',
                   'Estado'
               ],
               colModel: [
                   {
                       name: 'idHistorialRegistroDiarioInventarioCombustibles', index: 'idHistorialRegistroDiarioInventarioCombustibles',
                       width: 80, align: 'center', sortable: false
                   },
                   {
                       name: 'evp', index: 'evp',
                       hidden: true
                   },
                   {
                       name: 'nombreProducto', index: 'nombreProducto',
                       width: 200, align: 'left', sortable: false
                   },
                   {
                       name: 'nombreComponenteAlmacenamiento', index: 'nombreComponenteAlmacenamiento',
                       width: 300, align: 'left', sortable: false
                   },
                   {
                       name: 'periodoRegistroDiarioInventarioCombustibles', index: 'periodoRegistroDiarioInventarioCombustibles',
                       width: 80, align: 'center', sortable: false
                   },
                   {
                       name: 'nombreTipoCanalMaestro', index: 'nombreTipoCanalMaestro',
                       width: 120, align: 'left', sortable: false
                   },
                   {
                       name: 'nombreTipoOperacionMaestro', index: 'nombreTipoOperacionMaestro',
                       hidden: true
                   },
                   {
                       name: 'fechaCorteRegistroDiarioInventarioCombustibles', index: 'fechaCorteRegistroDiarioInventarioCombustibles',
                       width: 80, align: 'center', sortable: false
                   },
                   {
                       name: 'fechaRegistroDiarioInventarioCombustibles', index: 'fechaRegistroDiarioInventarioCombustibles',
                       width: 80, align: 'center', sortable: false
                   },
                   {
                       name: 'usuarioRegistroDiarioInventarioCombustibles', index: 'usuarioRegistroDiarioInventarioCombustibles',
                       width: 100, align: 'left', sortable: false
                   },
                   {
                       name: 'existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles', index: 'existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles',
                       width: 100, align: 'right', sortable: false
                   },
                   {
                       name: 'comprasRegistroDiarioInventarioCombustibles', index: 'comprasRegistroDiarioInventarioCombustibles',
                       width: 100, align: 'right', sortable: false
                   },
                   {
                       name: 'ventasRegistroDiarioInventarioCombustibles', index: 'ventasRegistroDiarioInventarioCombustibles',
                       width: 100, align: 'right', sortable: false
                   },
                   {
                       name: 'existenciaTeoricaActualRegistroDiarioInventarioCombustibles', index: 'existenciaTeoricaActualRegistroDiarioInventarioCombustibles',
                       width: 100, align: 'right', sortable: false
                   },
                   {
                       name: 'existenciaFisicaActualRegistroDiarioInventarioCombustibles', index: 'existenciaFisicaActualRegistroDiarioInventarioCombustibles',
                       width: 100, align: 'right', sortable: false
                   },
                   {
                       name: 'diferenciaExistenciasRegistroDiarioInventarioCombustibles', index: 'diferenciaExistenciasRegistroDiarioInventarioCombustibles',
                       width: 100, align: 'right', sortable: false
                   },
                   {
                       name: 'devolucionesRegistroDiarioInventarioCombustibles', index: 'devolucionesRegistroDiarioInventarioCombustibles',
                       width: 100, align: 'right', sortable: false
                   },
                   {
                       name: 'observacionesHistorialRegistroDiarioInventarioCombustibles', index: 'observacionesHistorialRegistroDiarioInventarioCombustibles',
                       width: 300, align: 'left', sortable: false
                   },
                   {
                       name: 'numeroCorreccionesRegistroDiarioInventarioCombustibles', index: 'numeroCorreccionesRegistroDiarioInventarioCombustibles',
                       hidden: true
                   },
                   {
                       name: 'numeroRho', index: 'numeroRho',
                       width: 150, align: 'center', sortable: false
                   },
                   {
                       name: 'nombreVigenteHistorialRegistroDiarioInventarioCombustibles', index: 'nombreVigenteHistorialRegistroDiarioInventarioCombustibles',
                       width: 80, align: 'center', sortable: false
                   },
                   {
                       name: 'nombreEstadoHistorialRegistroDiarioInventarioCombustibles', index: 'nombreEstadoHistorialRegistroDiarioInventarioCombustibles',
                       width: 100, align: 'center', sortable: false
                   }
               ],
        sortname: 'fechaCorteRegistroDiarioInventarioCombustibles',
        sortorder: 'asc',
        autoencode: true,
        rowNum: 10,
        rowList: [10, 20, 30],
        rownumbers: true,
        mtype: 'GET',
        pager: '#rankingModificacionesRic-ric-pager',
        pgbuttons: true,
        pgtext: true,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        loadtext: 'Cargando...',
        recordtext: 'Mostrando {2} registro(s)',
        emptyrecords: 'No se encontr\u00f3 resultados',
        caption: 'Inventario diario',
		beforeRequest: function(){
			return false;
		}
    });
    
    $('#rankingModificacionesRic-ric-grid').jqGrid('navGrid', '#ric-pager', {
    	edit:   	false,
        add:    	false,
        del:    	false,
        search: 	false,
        view:   	false,
        refresh:	false
    }).navButtonAdd('#ric-pager', { caption: 'Exportar a Excel&nbsp;&nbsp;', buttonicon: 'ui-icon-arrowthickstop-1-s', onClickButton: exportarRic, title: 'Exportar a Excel'});
    
    $('#rankingModificacionesRic-ric-grid').jqGrid('setGridParam', {
        beforeRequest: function() {
            return true;
        }
    });
    
    //grilla de modificaciones de capacidad de compra en el SCOP
    $('#modificacionesCapacidadCompraScop-grid').jqGrid({
        datatype: 'json',
        autowidth: false,
        shrinkToFit: false,
        height: 300,
        width: 1420,
        colNames: [
			'Codigo de la causal',
            'EVP',
			'Producto', 
            'Componente de almacenamiento',
            'Fecha y hora de corte',
            'Tipo de operaci&oacute;n',
            'Fecha y hora de operaci&oacute;n',
            'Capacidad de compra implicada',
            'Estado de causal',
            'Estado de operaci&oacute;n'
        ],
        colModel: [  
			{
                name: 'idCausalBloqueoCapacidadCompraScop', index: 'idCausalBloqueoCapacidadCompraScop',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'evp', index: 'evp',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'nombreProducto', index: 'nombreProducto',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'nombreComponenteAlmacenamiento', index: 'nombreComponenteAlmacenamiento',
                width: 300, align: 'left', sortable: false
            },
            {
                name: 'fechaCorteRegistroDiarioInventarioCombustiblesString', index: 'fechaCorteRegistroDiarioInventarioCombustiblesString',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'tipoOperacionModificacionCapacidadCompraScop', index: 'tipoOperacionModificacionCapacidadCompraScop',
                width: 100, align: 'center', sortable: false
            },
            {
                name: 'fechaOperacionModificacionCapacidadCompraScopString', index: 'fechaOperacionModificacionCapacidadCompraScopString',
                width: 80, align: 'center', sortable: false
            },
            {
                name: 'capacidadImplicadaOperacionModificacionCapacidadCompraScopString', index: 'capacidadImplicadaOperacionModificacionCapacidadCompraScopString',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'estadoCausalBloqueoCapacidadCompraScop', index: 'estadoCausalBloqueoCapacidadCompraScop',
                width: 100, align: 'center', sortable: false
            },
            {
                name: 'estadoOperacionModificacionCapacidadCompraScop', index: 'estadoOperacionModificacionCapacidadCompraScop',
                width: 100, align: 'center', sortable: false
            }
        ],
        sortname: 'idCausalBloqueoCapacidadCompraScop',
        sortorder: 'desc',
        autoencode: true,
        rowNum: 10,
        rowList: [10, 20, 30],
        rownumbers: true,
        mtype: 'GET',
        pager: '#modificacionesCapacidadCompraScop-pager',
        pgbuttons: true,
        pgtext: true,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        loadtext: 'Cargando...',
        emptyrecords: 'No se encontr&oacute; resultados',
        caption: 'Aumento/disminuci&oacute;n de capacidad de compra en el SCOP',
		beforeRequest: function(){
			return false;
		}
    });
    
    $('#modificacionesCapacidadCompraScop-grid').jqGrid('navGrid', '#modificacionesCapacidadCompraScop-pager', {
        edit:		false,
        add:		false,
        del:		false,
        search:		false,
        view:		false,
        refresh:	false
    }).navButtonAdd('#modificacionesCapacidadCompraScop-pager', { caption: 'Exportar a Excel&nbsp;&nbsp;', buttonicon: 'ui-icon-arrowthickstop-1-s', onClickButton: exportarModificacionesCapacidadCompraScop, title: 'Exportar a Excel'});
    
    $('#modificacionesCapacidadCompraScop-grid').jqGrid('setGridParam', {
        beforeRequest: function() {
            return true;
        }
    });
    
});
  	
function eliminarValidacion(p){
	$(p).removeClass("error");
}

function buttonViewDetailFormatter(cellvalue, options, rowObject){
	var idProducto = rowObject[2];
	var evp = rowObject[1];
	var nombreProducto = rowObject[3];
	return '<a href="javascript:verDetalleRankingModificacionesRic(' + options.rowId + ',' + '\'' + idProducto + '\'' + ',' + '\'' + evp + '\'' + ',' + '\'' + nombreProducto + '\');"><img src="' + contextPath + '/images/icon_search.png" title="Ver detalle" border="0" /></a>';
}

function limpiarFiltrosBusqueda(){
	var options = Osinergmin.ui.utils.optionVacia('--Todos--');
	//limpieza de filtros de consulta de registros diarios
	$('#idUnidadSupervisada-consultaRegistrosDiarios').val('');
	$('#codigoOsinergminUnidadSupervisada-consultaRegistrosDiarios').val('');
	$('#idProducto-consultaRegistrosDiarios').val('');
	$('#nombreProducto-consultaRegistrosDiarios').val('');
	$('#nombreProducto-shadow-consultaRegistrosDiarios').val('');
	$('#idCompartimiento-consultaRegistrosDiarios').html(options);
	$('#periodoRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios').val('');
	$('#periodoRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios').val('');
	$('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios').val('');
	$('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios').val('');
	$('#fechaRegistroRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios').val('');
	$('#fechaRegistroRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios').val('');
	$('#usuarioRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val('');
	$('#idTipoCanalMaestro-consultaRegistrosDiarios').val('');
	$('#idTipoOperacionMaestro-consultaRegistrosDiarios').val('');
	$('#vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val('');
	$('#consultaRegistrosDiarios-grid').jqGrid('clearGridData');
	//limpieza de filtros de registros realizados con hora de corte fuera de rango
	$('#idUnidadSupervisada-registrosHoraCorteFueraRango').val('');
	$('#codigoOsinergminUnidadSupervisada-registrosHoraCorteFueraRango').val('');
	$('#idProducto-registrosHoraCorteFueraRango').val('');
	$('#nombreProducto-registrosHoraCorteFueraRango').val('');
	$('#nombreProducto-shadow-registrosHoraCorteFueraRango').val('');
	$('#periodoRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango').val('');
	$('#periodoRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango').val('');
	$('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango').val('');
	$('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango').val('');
	$('#fechaRegistroRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango').val('');
	$('#fechaRegistroRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango').val('');
	$('#registrosHoraCorteFueraRango-grid').jqGrid('clearGridData');
	//limpieza de filtros de ranking de modificaciones
	$('#idUnidadSupervisada-rankingModificacionesRic').val('');
	$('#codigoOsinergminUnidadSupervisada-rankingModificacionesRic').val('');
	$('#idProducto-rankingModificacionesRic').val('');
	$('#nombreProducto-rankingModificacionesRic').val('');
	$('#nombreProducto-shadow-rankingModificacionesRic').val('');
	$('#periodoRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic').val('');
	$('#periodoRegistroDiarioInventarioCombustiblesHasta-rankingModificacionesRic').val('');
	$('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic').val('');
	$('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-rankingModificacionesRic').val('');
	$('#rankingModificacionesRic-grid').jqGrid('clearGridData');
	//limpieza de filtros de ranking de mensajes de confirmación de hora de corte
	$('#idUnidadSupervisada-rankingMensajesConfirmacionHoraCorteRic').val('');
	$('#codigoOsinergminUnidadSupervisada-rankingMensajesConfirmacionHoraCorteRic').val('');
	$('#rankingMensajesConfirmacionHoraCorteRic-grid').jqGrid('clearGridData');
	//limpieza de filtros de modificaciones de capacidad de compra en el SCOP
	$('#idUnidadSupervisada-modificacionesCapacidadCompraScop').val('');
	$('#codigoOsinergminUnidadSupervisada-modificacionesCapacidadCompraScop').val('');
	$('#idProducto-modificacionesCapacidadCompraScop').val('');
	$('#nombreProducto-modificacionesCapacidadCompraScop').val('');
	$('#nombreProducto-shadow-modificacionesCapacidadCompraScop').val('');
	$('#idCompartimiento-modificacionesCapacidadCompraScop').html(options);
	$('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-modificacionesCapacidadCompraScop').val('');
	$('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-modificacionesCapacidadCompraScop').val('');
	$('#fechaOperacionModificacionCapacidadCompraScopDesde-modificacionesCapacidadCompraScop').val('');
	$('#tipoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop').val('');
	$('#fechaOperacionModificacionCapacidadCompraScopHasta-modificacionesCapacidadCompraScop').val('');
	$('#estadoCausalBloqueoCapacidadCompraScop-modificacionesCapacidadCompraScop').val('');
	$('#estadoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop').val('');
	$('#modificacionesCapacidadCompraScop-grid').jqGrid('clearGridData');
}

function configurarGrillaRankingModificaciones(modo){
	var grid = $('#rankingModificacionesRic-grid');
	if(modo == 1){
		grid.jqGrid('hideCol', ['nombreProducto']);
	}else if(modo == 2){
		grid.jqGrid('showCol', ['nombreProducto']);
	}
}

function mostrarFiltrosBusqueda(idTipoReporteRic){
	var codigoTipoReporteRic = $('#idTipoReporteRicMaestro option[value=' + idTipoReporteRic + ']').attr('codigo');
	limpiarFiltrosBusqueda();
	if(codigoTipoReporteRic == codigoTipoReporteRicConsultaRegistrosDiarios){
		$('#consultaRegistrosDiarios-table').show();
		$('#registrosHoraCorteFueraRango-table').hide();
		$('#rankingModificacionesRic-table').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-table').hide();
		$('#modificacionesCapacidadCompraScop-table').hide();
		$('#vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val(codigoSi);
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRegistrosHoraCorteFueraRango){
		$('#consultaRegistrosDiarios-table').hide();
		$('#registrosHoraCorteFueraRango-table').show();
		$('#rankingModificacionesRic-table').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-table').hide();
		$('#modificacionesCapacidadCompraScop-table').hide();
		$('#vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val('');
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRankingModificacionesRic){
		$('#consultaRegistrosDiarios-table').hide();
		$('#registrosHoraCorteFueraRango-table').hide();
		$('#rankingModificacionesRic-table').show();
		$('#rankingMensajesConfirmacionHoraCorteRic-table').hide();
		$('#modificacionesCapacidadCompraScop-table').hide();
		$('#vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val('');
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRankingMensajesConfirmacionHoraCorteRic){
		$('#consultaRegistrosDiarios-table').hide();
		$('#registrosHoraCorteFueraRango-table').hide();
		$('#rankingModificacionesRic-table').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-table').show();
		$('#modificacionesCapacidadCompraScop-table').hide();
		$('#vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val('');
	}else if(codigoTipoReporteRic == codigoTipoReporteRicModificacionesCapacidadCompraScop){
		$('#consultaRegistrosDiarios-table').hide();
		$('#registrosHoraCorteFueraRango-table').hide();
		$('#rankingModificacionesRic-table').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-table').hide();
		$('#modificacionesCapacidadCompraScop-table').show();
		$('#vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val('');
	}else{
		$('#consultaRegistrosDiarios-table').hide();
		$('#registrosHoraCorteFueraRango-table').hide();
		$('#rankingModificacionesRic-table').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-table').hide();
		$('#modificacionesCapacidadCompraScop-table').hide();
		$('#vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val('');
	}
	mostrarGridConsulta(codigoTipoReporteRic);
}

function mostrarGridConsulta(codigoTipoReporteRic){
	if(codigoTipoReporteRic == codigoTipoReporteRicConsultaRegistrosDiarios){
		$('#sinRegistrosConsulta-table').hide();
		$('#consultaRegistrosDiarios-grid-div').show();
		$('#registrosHoraCorteFueraRango-grid-div').hide();
		$('#rankingModificacionesRic-grid-div').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-grid-div').hide();
		$('#modificacionesCapacidadCompraScop-grid-div').hide();
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRegistrosHoraCorteFueraRango){
		$('#sinRegistrosConsulta-table').hide();
		$('#consultaRegistrosDiarios-grid-div').hide();
		$('#registrosHoraCorteFueraRango-grid-div').show();
		$('#rankingModificacionesRic-grid-div').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-grid-div').hide();
		$('#modificacionesCapacidadCompraScop-grid-div').hide();
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRankingModificacionesRic){
		$('#sinRegistrosConsulta-table').hide();
		$('#consultaRegistrosDiarios-grid-div').hide();
		$('#registrosHoraCorteFueraRango-grid-div').hide();
		$('#rankingModificacionesRic-grid-div').show();
		$('#rankingMensajesConfirmacionHoraCorteRic-grid-div').hide();
		$('#modificacionesCapacidadCompraScop-grid-div').hide();
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRankingMensajesConfirmacionHoraCorteRic){
		$('#sinRegistrosConsulta-table').hide();
		$('#consultaRegistrosDiarios-grid-div').hide();
		$('#registrosHoraCorteFueraRango-grid-div').hide();
		$('#rankingModificacionesRic-grid-div').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-grid-div').show();
		$('#modificacionesCapacidadCompraScop-grid-div').hide();
	}else if(codigoTipoReporteRic == codigoTipoReporteRicModificacionesCapacidadCompraScop){
		$('#sinRegistrosConsulta-table').hide();
		$('#consultaRegistrosDiarios-grid-div').hide();
		$('#registrosHoraCorteFueraRango-grid-div').hide();
		$('#rankingModificacionesRic-grid-div').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-grid-div').hide();
		$('#modificacionesCapacidadCompraScop-grid-div').show();
	}else{
		$('#sinRegistrosConsulta-table').show();
		$('#consultaRegistrosDiarios-grid-div').hide();
		$('#registrosHoraCorteFueraRango-grid-div').hide();
		$('#rankingModificacionesRic-grid-div').hide();
		$('#rankingMensajesConfirmacionHoraCorteRic-grid-div').hide();
		$('#modificacionesCapacidadCompraScop-grid-div').hide();
	}
}

function cargarProductosPorUnidadSupervisada(codigoOsinergminUnidadSupervisada, tipoReporte){
	$('#idProducto-' + tipoReporte).val('');
	$('#nombreProducto-' + tipoReporte).val('');
	$('#nombreProducto-shadow-' + tipoReporte).val('');
	var options = Osinergmin.ui.utils.optionVacia('--Todos--');
	$('#idCompartimiento-consultaRegistrosDiarios').html(options);
	if(codigoOsinergminUnidadSupervisada != ''){
		var d = new Date().getTime();
		$('#overlay_loading').css('display','');
		$.getJSON(contextPath  + '/pages/consultaRic/obtenerIdUnidadSupervisada/' + codigoOsinergminUnidadSupervisada + '?d=' + d, null, function(data,status){
			$('#overlay_loading').css('display','none');
			if(status == "success"){
				if(data.idUnidadSupervisada != '' && data.idUnidadSupervisada != null){
					$('#idUnidadSupervisada-' + tipoReporte).val(data.idUnidadSupervisada);
				}
			}else{
				mensajeGrowl("error", "No se pudo obtener los datos de la Unidad Supervisada", "");
			}
	    });
	}
}

function cargarCompartimientosConsultaRegistrosDiarios(idProducto, idUnidadSupervisada){
    //para limpiar el combo de compartimientos
	var options = Osinergmin.ui.utils.optionVacia('--Todos--');
	$('#idCompartimiento-consultaRegistrosDiarios').html(options);
	if(idUnidadSupervisada == ''){
		idUnidadSupervisada = $('#idUnidadSupervisada-consultaRegistrosDiarios').val();
	}
	if(idProducto == ''){
		idProducto = $('#idProducto-consultaRegistrosDiarios').val();
	}
	//para llenar el combo de compartimientos
	if(idUnidadSupervisada != null && idUnidadSupervisada != '' && idProducto != null && idProducto != ''){
		Osinergmin.ui.utils.cargarCombo(urlCompartimientosByUnidadSupervisada + idUnidadSupervisada + '/' + idProducto +'/true', $('#idCompartimiento-consultaRegistrosDiarios'), "--Todos--", null, null, null, null, true, null, null, null);
	}	
}

function cargarCompartimientosModificacionesCapacidadCompraScop(idProducto, idUnidadSupervisada){
    //para limpiar el combo de compartimientos
	var options = Osinergmin.ui.utils.optionVacia('--Todos--');
	$('#idCompartimiento-modificacionesCapacidadCompraScop').html(options);
	if(idUnidadSupervisada == ''){
		idUnidadSupervisada = $('#idUnidadSupervisada-modificacionesCapacidadCompraScop').val();
	}
	if(idProducto == ''){
		idProducto = $('#idProducto-modificacionesCapacidadCompraScop').val();
	}
	//para llenar el combo de compartimientos
	if(idUnidadSupervisada != null && idUnidadSupervisada != '' && idProducto != null && idProducto != ''){
		Osinergmin.ui.utils.cargarCombo(urlCompartimientosByUnidadSupervisada + idUnidadSupervisada + '/' + idProducto +'/true', $('#idCompartimiento-modificacionesCapacidadCompraScop'), "--Todos--", null, null, null, null, true, null, null, null);
	}	
}

function verDetalleRankingModificacionesRic(idUnidadSupervisada, idProducto, evp, nombreProducto){
	var grid = $('#rankingModificacionesRic-ric-grid');
	$('#nombreUnidadSupervisada-rankingModificacionesRic-ric-td').html(evp);
	if(nombreProducto != null && nombreProducto != '' && nombreProducto != 'null'){
		grid.jqGrid('hideCol', ['nombreProducto']);
		$('#producto-rankingModificacionesRic-ric-td').html(nombreProducto);
		$('#producto-rankingModificacionesRic-ric-tr').show();
	}else{
		grid.jqGrid('showCol', ['nombreProducto']);
		$('#producto-rankingModificacionesRic-ric-tr').hide();
	}
	
	$('#tipoOperacion-rankingModificacionesRic-ric-td').html('MODIFICACIÓN DEL REGISTRO');
	$('#rankingMensajesConfirmacionHoraCorteRic-ric-dialog-form').dialog('open');
	grid.jqGrid('setGridParam', {
        url: contextPath + '/pages/consultaRic/listarHistorialRegistrosDiarios?' + 'idUnidadSupervisada=' + encodeURIComponent(idUnidadSupervisada) + '&idProducto=' + encodeURIComponent(idProducto),
        page: 1
    }).trigger('reloadGrid');
}

function exportarRegistrosDiarios(){
	exportar('consultaRegistrosDiarios-grid');
}

function exportarRegistrosHoraCorteFueraRango(){
	exportar('registrosHoraCorteFueraRango-grid');
}

function exportarRankingModificacionesRic(){
	exportar('rankingModificacionesRic-grid');
}

function exportarRankingMensajesConfirmacionHoraCorteRic(){
	exportar('rankingMensajesConfirmacionHoraCorteRic-grid');
}

function exportarModificacionesCapacidadCompraScop(){
	exportar('modificacionesCapacidadCompraScop-grid');
}

function exportar(grid){
	var gridData = $('#' + grid).jqGrid('getRowData');
	if(gridData.length > 0){
		var d = new Date().getTime();
		window.location = contextPath + '/pages/consultaRic/exportar?d=' + d;
	}else{
		mensajeGrowl("error", "No hay datos para exportar", "");
	}
}

function exportarRic(){
	var gridData = $('rankingModificacionesRic-ric-grid').jqGrid('getRowData');
	if(gridData.length > 0){
		var d = new Date().getTime();
		window.location = contextPath + '/pages/consultaRic/exportar?d=' + d;
	}else{
		mensajeGrowl("error", "No hay datos para exportar", "");
	}
}

function buscarRegistrosDiarios(){
	var codigoTipoReporteRic = $('#idTipoReporteRicMaestro option:selected').attr('codigo');
	
	if(validarProductoSeleccionado(codigoTipoReporteRic)){
	    $('#consultaRegistrosDiarios-grid').jqGrid('setGridParam', {
	        url: contextPath + '/pages/consultaRic/buscar?' + serializarCamposBusqueda(codigoTipoReporteRic),
	        page: 1
	    }).trigger('reloadGrid');
	}
}

function buscarRegistrosHoraCorteFueraRango(){
	var codigoTipoReporteRic = $('#idTipoReporteRicMaestro option:selected').attr('codigo');
	
	if(validarProductoSeleccionado(codigoTipoReporteRic)){
	    $('#registrosHoraCorteFueraRango-grid').jqGrid('setGridParam', {
	        url: contextPath + '/pages/consultaRic/buscar?' + serializarCamposBusqueda(codigoTipoReporteRic),
	        page: 1
	    }).trigger('reloadGrid');
	}
}

function buscarRankingMensajesConfirmacionHoraCorteRic(){
	var codigoTipoReporteRic = $('#idTipoReporteRicMaestro option:selected').attr('codigo');
	
    $('#rankingMensajesConfirmacionHoraCorteRic-grid').jqGrid('setGridParam', {
        url: contextPath + '/pages/consultaRic/buscar?' + serializarCamposBusqueda(codigoTipoReporteRic),
        page: 1
    }).trigger('reloadGrid');
}

function buscarRankingModificacionesRic(){
	var codigoTipoReporteRic = $('#idTipoReporteRicMaestro option:selected').attr('codigo');
		
	if(validarProductoSeleccionado(codigoTipoReporteRic)){
	    $('#rankingModificacionesRic-grid').jqGrid('setGridParam', {
	        url: contextPath + '/pages/consultaRic/buscar?' + serializarCamposBusqueda(codigoTipoReporteRic),
	        page: 1
	    }).trigger('reloadGrid');
	}
}

function buscarModificacionesCapacidadCompraScop(){
	var codigoTipoReporteRic = $('#idTipoReporteRicMaestro option:selected').attr('codigo');
		
	if(validarProductoSeleccionado(codigoTipoReporteRic)){
	    $('#modificacionesCapacidadCompraScop-grid').jqGrid('setGridParam', {
	        url: contextPath + '/pages/consultaRic/buscar?' + serializarCamposBusqueda(codigoTipoReporteRic),
	        page: 1
	    }).trigger('reloadGrid');
	}
}

function validarProductoSeleccionado(codigoTipoReporteRic){
	var tipoReporte = null;
	if(codigoTipoReporteRic == codigoTipoReporteRicConsultaRegistrosDiarios){
		tipoReporte = 'consultaRegistrosDiarios';
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRegistrosHoraCorteFueraRango){
		tipoReporte = 'registrosHoraCorteFueraRango';
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRankingModificacionesRic){
		tipoReporte = 'rankingModificacionesRic';
	}else if(codigoTipoReporteRic == codigoTipoReporteRicModificacionesCapacidadCompraScop){
		tipoReporte = 'modificacionesCapacidadCompraScop';
	}
	
	var idProducto_text				= $('#idProducto-' + tipoReporte),
		nombreProducto_text			= $('#nombreProducto-' + tipoReporte),
		nombreProducto_shadow_text	= $('#nombreProducto-shadow-' + tipoReporte);

	var nombreProducto				= nombreProducto_text.val(),
		nombreProducto_shadow		= nombreProducto_shadow_text.val();
	
	if(nombreProducto != nombreProducto_shadow){
		if(nombreProducto == ''){
			idProducto_text.val('');
			nombreProducto_text.val('');
			nombreProducto_shadow_text.val('');
			return false;
		}else{
			mensajeGrowl("warn", "La selecci\u00f3n del Producto no ha sido realizada correctamente, vuelva a realizar la selecci\u00f3n", "");
			idProducto_text.val('');
			nombreProducto_shadow_text.val('');
			nombreProducto_text.focus();
			return false;
		}
    }
	return true;
}	

function serializarCamposBusqueda(codigoTipoReporteRic){
	var serialized = '';
	var periodoRegistroDiarioInventarioCombustiblesDesde = '';
	var periodoRegistroDiarioInventarioCombustiblesHasta = '';
	var periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte = '';
	var periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte = '';
	
	if(codigoTipoReporteRic == codigoTipoReporteRicConsultaRegistrosDiarios){
		periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte = $('#periodoRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios').val();
		if(periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte != '' && periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte != null){
			periodoRegistroDiarioInventarioCombustiblesDesde = periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte.substring(3, 7) + periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte.substring(0, 2);
		}
		periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte = $('#periodoRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios').val();
		if(periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte != '' && periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte != null){
			periodoRegistroDiarioInventarioCombustiblesHasta = periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte.substring(3, 7) + periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte.substring(0, 2);
		}
		serialized = 'idTipoReporteRicMaestro=' + encodeURIComponent($('#idTipoReporteRicMaestro').val())
			+ '&idUnidadSupervisada=' + encodeURIComponent($('#idUnidadSupervisada-consultaRegistrosDiarios').val())
			+ '&codigoOsinergminUnidadSupervisada=' + encodeURIComponent($('#codigoOsinergminUnidadSupervisada-consultaRegistrosDiarios').val())
			+ '&idProducto=' + encodeURIComponent($('#idProducto-consultaRegistrosDiarios').val())
	 		+ '&idCompartimiento=' + encodeURIComponent($('#idCompartimiento-consultaRegistrosDiarios').val())
			+ '&periodoRegistroDiarioInventarioCombustiblesDesde=' + encodeURIComponent(periodoRegistroDiarioInventarioCombustiblesDesde)
	 		+ '&periodoRegistroDiarioInventarioCombustiblesHasta=' + encodeURIComponent(periodoRegistroDiarioInventarioCombustiblesHasta)
	 		+ '&fechaCorteRegistroDiarioInventarioCombustiblesDesde=' + encodeURIComponent($('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios').val())
	 		+ '&fechaCorteRegistroDiarioInventarioCombustiblesHasta=' + encodeURIComponent($('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios').val())
			+ '&fechaRegistroRegistroDiarioInventarioCombustiblesDesde=' + encodeURIComponent($('#fechaRegistroRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios').val())
	 		+ '&fechaRegistroRegistroDiarioInventarioCombustiblesHasta=' + encodeURIComponent($('#fechaRegistroRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios').val())
	 		+ '&usuarioRegistroDiarioInventarioCombustibles=' + encodeURIComponent($('#usuarioRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val())
	 		+ '&idTipoCanalMaestro=' + encodeURIComponent($('#idTipoCanalMaestro-consultaRegistrosDiarios').val())
			+ '&idTipoOperacionMaestro=' + encodeURIComponent($('#idTipoOperacionMaestro-consultaRegistrosDiarios').val())
			+ '&vigenteHistorialRegistroDiarioInventarioCombustibles=' + encodeURIComponent($('#vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios').val());
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRegistrosHoraCorteFueraRango){
		periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte = $('#periodoRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango').val();
		if(periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte != '' && periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte != null){
			periodoRegistroDiarioInventarioCombustiblesDesde = periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte.substring(3, 7) + periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte.substring(0, 2);
		}
		periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte = $('#periodoRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango').val();
		if(periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte != '' && periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte != null){
			periodoRegistroDiarioInventarioCombustiblesHasta = periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte.substring(3, 7) + periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte.substring(0, 2);
		}
		serialized = 'idTipoReporteRicMaestro=' + encodeURIComponent($('#idTipoReporteRicMaestro').val())
			+ '&idUnidadSupervisada=' + encodeURIComponent($('#idUnidadSupervisada-registrosHoraCorteFueraRango').val())
			+ '&codigoOsinergminUnidadSupervisada=' + encodeURIComponent($('#codigoOsinergminUnidadSupervisada-registrosHoraCorteFueraRango').val())
			+ '&idProducto=' + encodeURIComponent($('#idProducto-registrosHoraCorteFueraRango').val())
	 		+ '&periodoRegistroDiarioInventarioCombustiblesDesde=' + encodeURIComponent(periodoRegistroDiarioInventarioCombustiblesDesde)
	 		+ '&periodoRegistroDiarioInventarioCombustiblesHasta=' + encodeURIComponent(periodoRegistroDiarioInventarioCombustiblesHasta)
	 		+ '&fechaCorteRegistroDiarioInventarioCombustiblesDesde=' + encodeURIComponent($('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango').val())
	 		+ '&fechaCorteRegistroDiarioInventarioCombustiblesHasta=' + encodeURIComponent($('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango').val())
			+ '&fechaRegistroRegistroDiarioInventarioCombustiblesDesde=' + encodeURIComponent($('#fechaRegistroRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango').val())
	 		+ '&fechaRegistroRegistroDiarioInventarioCombustiblesHasta=' + encodeURIComponent($('#fechaRegistroRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango').val());
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRankingModificacionesRic){
		periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte = $('#periodoRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic').val();
		if(periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte != '' && periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte != null){
			periodoRegistroDiarioInventarioCombustiblesDesde = periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte.substring(3, 7) + periodoRegistroDiarioInventarioCombustiblesDesde_tipoReporte.substring(0, 2);
		}
		periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte = $('#periodoRegistroDiarioInventarioCombustiblesHasta-rankingModificacionesRic').val();
		if(periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte != '' && periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte != null){
			periodoRegistroDiarioInventarioCombustiblesHasta = periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte.substring(3, 7) + periodoRegistroDiarioInventarioCombustiblesHasta_tipoReporte.substring(0, 2);
		}
		serialized = 'idTipoReporteRicMaestro=' + encodeURIComponent($('#idTipoReporteRicMaestro').val())
			+ '&idUnidadSupervisada=' + encodeURIComponent($('#idUnidadSupervisada-rankingModificacionesRic').val())
			+ '&codigoOsinergminUnidadSupervisada=' + encodeURIComponent($('#codigoOsinergminUnidadSupervisada-rankingModificacionesRic').val())
			+ '&idProducto=' + encodeURIComponent($('#idProducto-rankingModificacionesRic').val())
			+ '&periodoRegistroDiarioInventarioCombustiblesDesde=' + encodeURIComponent(periodoRegistroDiarioInventarioCombustiblesDesde)
			+ '&periodoRegistroDiarioInventarioCombustiblesHasta=' + encodeURIComponent(periodoRegistroDiarioInventarioCombustiblesHasta)
			+ '&fechaCorteRegistroDiarioInventarioCombustiblesDesde=' + encodeURIComponent($('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic').val())
			+ '&fechaCorteRegistroDiarioInventarioCombustiblesHasta=' + encodeURIComponent($('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-rankingModificacionesRic').val())
			+ '&filtrarPorProductoRankingModificacionesRic=' + encodeURIComponent($('#filtrarPorProducto-rankingModificacionesRic').val());
	}else if(codigoTipoReporteRic == codigoTipoReporteRicRankingMensajesConfirmacionHoraCorteRic){
		serialized = 'idTipoReporteRicMaestro=' + encodeURIComponent($('#idTipoReporteRicMaestro').val())
			+ '&idUnidadSupervisada=' + encodeURIComponent($('#idUnidadSupervisada-rankingMensajesConfirmacionHoraCorteRic').val())
			+ '&codigoOsinergminUnidadSupervisada=' + encodeURIComponent($('#codigoOsinergminUnidadSupervisada-rankingMensajesConfirmacionHoraCorteRic').val());
	}else if(codigoTipoReporteRic == codigoTipoReporteRicModificacionesCapacidadCompraScop){
		serialized = 'idTipoReporteRicMaestro=' + encodeURIComponent($('#idTipoReporteRicMaestro').val())
			+ '&idUnidadSupervisada=' + encodeURIComponent($('#idUnidadSupervisada-modificacionesCapacidadCompraScop').val())
			+ '&codigoOsinergminUnidadSupervisada=' + encodeURIComponent($('#codigoOsinergminUnidadSupervisada-modificacionesCapacidadCompraScop').val())
			+ '&idProducto=' + encodeURIComponent($('#idProducto-modificacionesCapacidadCompraScop').val())
	 		+ '&idCompartimiento=' + encodeURIComponent($('#idCompartimiento-modificacionesCapacidadCompraScop').val())
			+ '&fechaCorteRegistroDiarioInventarioCombustiblesDesde=' + encodeURIComponent($('#fechaCorteRegistroDiarioInventarioCombustiblesDesde-modificacionesCapacidadCompraScop').val())
	 		+ '&fechaCorteRegistroDiarioInventarioCombustiblesHasta=' + encodeURIComponent($('#fechaCorteRegistroDiarioInventarioCombustiblesHasta-modificacionesCapacidadCompraScop').val())
			+ '&fechaOperacionModificacionCapacidadCompraScopDesde=' + encodeURIComponent($('#fechaOperacionModificacionCapacidadCompraScopDesde-modificacionesCapacidadCompraScop').val())
	 		+ '&tipoOperacionModificacionCapacidadCompraScop=' + encodeURIComponent($('#tipoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop').val())
	 		+ '&fechaOperacionModificacionCapacidadCompraScopHasta=' + encodeURIComponent($('#fechaOperacionModificacionCapacidadCompraScopHasta-modificacionesCapacidadCompraScop').val())
	 		+ '&estadoCausalBloqueoCapacidadCompraScop=' + encodeURIComponent($('#estadoCausalBloqueoCapacidadCompraScop-modificacionesCapacidadCompraScop').val())
			+ '&estadoOperacionModificacionCapacidadCompraScop=' + encodeURIComponent($('#estadoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop').val());
	}
	return serialized;
}
