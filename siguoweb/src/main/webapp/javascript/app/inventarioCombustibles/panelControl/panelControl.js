var contextPath = $('#contextPath').val();
var codigoSi = $('#codigoSi').val();
var codigoNo = $('#codigoNo').val();
var codigoEstadoActivo = $('#codigoEstadoActivo').val();
var codigoEstadoInactivo = $('#codigoEstadoInactivo').val();
var nombreEstadoActivo = $('#nombreEstadoActivo').val();
var nombreEstadoInactivo = $('#nombreEstadoInactivo').val();
var codigoTipoNivelExistenciaCombustiblePorDepartamento = $('#codigoTipoNivelExistenciaCombustiblePorDepartamento').val();
var codigoTipoNivelExistenciaCombustiblePorProvincia = $('#codigoTipoNivelExistenciaCombustiblePorProvincia').val();
var codigoTipoNivelExistenciaCombustiblePorDistrito = $('#codigoTipoNivelExistenciaCombustiblePorDistrito').val();
var codigoTipoNivelExistenciaCombustiblePorZonaGeografica = $('#codigoTipoNivelExistenciaCombustiblePorZonaGeografica').val();
var codigoTipoNivelExistenciaCombustiblePorEvp = $('#codigoTipoNivelExistenciaCombustiblePorEvp').val();
var codigoTipoNivelExistenciaCombustiblePorCompartimiento = $('#codigoTipoNivelExistenciaCombustiblePorCompartimiento').val();
var codigoRiesgoNivelExistenciaCombustibleAlto = $('#codigoRiesgoNivelExistenciaCombustibleAlto').val();
var codigoRiesgoNivelExistenciaCombustibleMedio = $('#codigoRiesgoNivelExistenciaCombustibleMedio').val();
var codigoRiesgoNivelExistenciaCombustibleBajo = $('#codigoRiesgoNivelExistenciaCombustibleBajo').val();
var codigoNivelExistenciaCombustibleAdecuado = $('#codigoNivelExistenciaCombustibleAdecuado').val();
var codigoTipoUmbralAlertasNivelExistenciaCombustibleNumero = $('#codigoTipoUmbralAlertasNivelExistenciaCombustibleNumero').val();
var codigoTipoUmbralAlertasNivelExistenciaCombustiblePorcentaje = $('#codigoTipoUmbralAlertasNivelExistenciaCombustiblePorcentaje').val();
var urlTiposNivelExistenciaCombustible = contextPath + '/pages/panelControlInventarioCombustibles/listarTiposNivelExistenciaCombustibleBean/';
var urlDepartamentos = contextPath + '/pages/panelControlInventarioCombustibles/listarDepartamentosBean/';
var urlProvincias = contextPath + '/pages/panelControlInventarioCombustibles/listarProvinciasBean/';
var urlDistritos = contextPath + '/pages/panelControlInventarioCombustibles/listarDistritosBean/';
var urlZonasGeograficas = contextPath + '/pages/panelControlInventarioCombustibles/listarZonasGeograficasBean/';
var urlProductos = contextPath + '/pages/panelControlInventarioCombustibles/listarProductosBean/';
var urlProductosByUnidadSupervisada = contextPath + '/pages/panelControlInventarioCombustibles/listarProductosByUnidadSupervisadaBean/';
var urlCompartimientosByUnidadSupervisada = contextPath + '/pages/panelControlInventarioCombustibles/listarCompartimientosUnidadSupervisadaProductoBean/';
var urlTiposUmbralAlertasNivelExistenciaCombustible = contextPath + '/pages/panelControlInventarioCombustibles/listarTiposUmbralAlertasNivelExistenciaCombustibleBean/';
var urlFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustible = contextPath + '/pages/panelControlInventarioCombustibles/listarFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustibleBean/';
var urlRiesgosNivelExistenciaCombustible = contextPath + '/pages/panelControlInventarioCombustibles/listarRiesgosNivelExistenciaCombustibleBean/';
var tipoTransaccionModificacion = false;
var colorPorDefectoProducto = null;
var nivelesExistencia = null;

$(document).ready(function() {
	//para mostrar los divs de títulos
	$('#configuracionNivelesExistencia').accordion({ 
		collapsible: true, 
		active: false,
		heightStyle: 'content'
	});
	
	$('#seguimientoExistencias').accordion({ 
		collapsible: false, 
		heightStyle: 'content'
	});
	
	//para inicializar los tabs
	$('#tabsRiesgos').tabs();
	
	//asociación de eventos a controles de configuración
	$('#nuevo-configuracion-boton').click(function() {
		$('#mantenimientoNivelExistencia-dialog-form').dialog('option', 'title', 'Nueva configuración de Nivel de existencia');
    	$('#mantenimientoNivelExistencia-dialog-form').dialog('open');
    	cargarIdsRiesgoNivelExistenciaCombustibleMaestroConfiguracion();
    	configurarModalRegistroNivelExistenciaCombustible(1);
    });
	
	$('#grabal-nivelExistencia-boton').click(function() {
    	validarNivelExistenciaCombustible();
    });
	
	$('#regresar-nivelExistencia-boton').click(function() {
    	$('#mantenimientoNivelExistencia-dialog-form').dialog('close');
    });
	
	$('#idTipoNivelExistenciaCombustibleMaestro').change();
			
	$('#idTipoNivelExistenciaCombustibleMaestro').change(function() {
		mostrarCamposConfiguracion(this.value);
    });
	
	$('#idDepartamento').change(function() {
    	cargarProvinciasConfiguracion(this.value);
    });
	
	$('#aplicaParaTodosDepartamentos-chk').change(function() {
    	if($(this).is(':checked')){
    		$('#idDepartamento').val('');
    		$('#idDepartamento').attr('disabled', true);
    	}else{
    		$('#idDepartamento').attr('disabled', false);
    	}
    	$('#idDepartamento').removeClass("error");
    });
    
    $('#idProvincia').change(function() {
    	cargarDistritosConfiguracion(this.value);
    });
    
    $('#aplicaParaTodasProvincias-chk').change(function() {
    	if($(this).is(':checked')){
    		$('#idProvincia').val('');
    		$('#idProvincia').attr('disabled', true);
    	}else{
    		$('#idProvincia').attr('disabled', false);
    	}
    	$('#idProvincia').removeClass("error");
    	
    });
    
    $('#aplicaParaTodosDistritos-chk').change(function() {
    	if($(this).is(':checked')){
    		$('#idDistrito').val('');
    		$('#idDistrito').attr('disabled', true);
    	}else{
    		$('#idDistrito').attr('disabled', false);
    	}
    	$('#idDistrito').removeClass("error");
    });
    
    $('#aplicaParaTodasUnidadesSupervisadas-chk').change(function() {
    	if($(this).is(':checked')){
    		$('#codigoOsinergminUnidadSupervisada').val('');
    		$('#idProducto').val('');
    		$('#nombreProducto').val('');
    		$('#nombreProducto-shadow').val('');
    		$('#aplicaParaTodosProductos-chk').prop('checked', true);
    		$('#codigoOsinergminUnidadSupervisada').attr('disabled', true);
    		$('#nombreProducto').attr('disabled', true);
    		$('#aplicaParaTodosProductos-chk').attr('disabled', true);
    	}else{
    		$('#aplicaParaTodosProductos-chk').prop('checked', false);
    		$('#codigoOsinergminUnidadSupervisada').attr('disabled', false);
    		$('#nombreProducto').attr('disabled', false);
    		$('#aplicaParaTodosProductos-chk').attr('disabled', false);
    	}
    	$('#codigoOsinergminUnidadSupervisada').removeClass("error");
    });
    
    $('#aplicaParaTodosProductos-chk').change(function() {
    	var options = Osinergmin.ui.utils.optionVacia('--Seleccionar--');
    	$('#idCompartimiento').html(options);
    	if($(this).is(':checked')){
    		$('#idProducto').val('');
    		$('#nombreProducto').val('');
    		$('#nombreProducto-shadow').val('');
    		$('#idCompartimiento').val('');
    		$('#aplicaParaTodosCompartimientos-chk').prop('checked', true);
    		$('#nombreProducto').attr('disabled', true);
    		$('#idCompartimiento').attr('disabled', true);
    		$('#aplicaParaTodosCompartimientos-chk').attr('disabled', true);
    	}else{
    		$('#aplicaParaTodosCompartimientos-chk').prop('checked', false);
    		$('#nombreProducto').attr('disabled', false);
    		$('#idCompartimiento').attr('disabled', false);
    		$('#aplicaParaTodosCompartimientos-chk').attr('disabled', false);
    	}
    	$('#idProducto').removeClass("error");
    });
    
    $('#aplicaParaTodosCompartimientos-chk').change(function() {
    	if($(this).is(':checked')){
    		$('#idCompartimiento').val('');
    		$('#idCompartimiento').attr('disabled', true);
    	}else{
    		$('#idCompartimiento').attr('disabled', false);
    	}
    	$('#idCompartimiento').removeClass("error");
    });
    
    $('#idTipoUmbralAlertasNivelExistenciaCombustibleMaestro').change(function() {
    	var codigoTipoUmbralAlertasNivelExistenciaCombustible = $('#idTipoUmbralAlertasNivelExistenciaCombustibleMaestro option:selected').attr('codigo');
    	if(codigoTipoUmbralAlertasNivelExistenciaCombustible == codigoTipoUmbralAlertasNivelExistenciaCombustibleNumero){
    		$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto-porcentaje').hide();
    		$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio-porcentaje').hide();
    		$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo-porcentaje').hide();
    	}else if(codigoTipoUmbralAlertasNivelExistenciaCombustible == codigoTipoUmbralAlertasNivelExistenciaCombustiblePorcentaje){
    		$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto-porcentaje').show();
    		$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio-porcentaje').show();
    		$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo-porcentaje').show();
    	}else{
    		$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto-porcentaje').hide();
    		$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio-porcentaje').hide();
    		$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo-porcentaje').hide();
    	}
    });
    
    $('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto').keypress(function(event) {
    	Osinergmin.ui.validations.validateDecimal(event);
    });
    
    $('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio').keypress(function(event) {
    	Osinergmin.ui.validations.validateDecimal(event);
    });
    
    $('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo').keypress(function(event) {
    	Osinergmin.ui.validations.validateDecimal(event);
    });
    
    $('.informativo').click(function(event) {
    	$('#informativoAsuntoAlertas-dialog-form').dialog("open");
    });
    
    $('#regresar-informativoAsuntoAlertas-boton').click(function() {
    	$('#informativoAsuntoAlertas-dialog-form').dialog('close');
    });
    
	//asociación de eventos a controles de seguimiento
    $('#buscar-consulta-boton').click(function() {
    	buscarExistencias();
    });
    
	$('#limpiar-consulta-boton').click(function() {
		var codigoTipoNivelExistenciaCombustible = $('#idTipoNivelExistenciaCombustibleMaestro-consulta option:selected').attr('codigo');
		limpiarCamposSeguimiento(codigoTipoNivelExistenciaCombustible);
		$('#seguimientoExistencias-graficos-div').html('');
    });
	
	$('#idTipoNivelExistenciaCombustibleMaestro-consulta').change(function() {
		mostrarCamposSeguimiento(this.value);
		$('#seguimientoExistencias-graficos-div').html('')
    });
	
	$('#visualizarGraficoNivelExistencias-chk-consulta').prop('checked', true);
	
	$('#visualizarGraficoNivelExistencias-chk-consulta').change(function() {
    	if($(this).is(':checked')){
    		if(nivelesExistencia != '' && nivelesExistencia.length > 0){
    			cargarGraficoExistenciasProducto(nivelesExistencia);
    		}
		}else{
			$('#seguimientoExistencias-graficos-div').html('');
    	}
    });
	
	$('#idDepartamento-consulta').change(function() {
    	cargarProvinciasConsulta(this.value);
    });
    
    $('#idProvincia-consulta').change(function() {
    	cargarDistritosConsulta(this.value);
    });
    
    //para obtener el color por defecto de los productos
    var d = new Date().getTime();
	$.getJSON(contextPath  + '/pages/panelControlInventarioCombustibles/obtenerColorPorDefectoProducto?d=' + d, null, function(data,status){
		if(status == "success"){
			if(data.colorPorDefectoProducto != '' && data.colorPorDefectoProducto != null){
				colorPorDefectoProducto = data.colorPorDefectoProducto;
			}else{
				colorPorDefectoProducto = '#FFFFFF';
			}
		}
    });
	
	//para cargar los combos
    Osinergmin.ui.utils.cargarCombo(urlTiposNivelExistenciaCombustible + 'true', $('#idTipoNivelExistenciaCombustibleMaestro'), '--Seleccione--', null, null, null, null, true, mostrarCamposConfiguracion, null, null);
    Osinergmin.ui.utils.cargarCombo(urlDepartamentos + 'true', $('#idDepartamento'), '--Seleccione--', null, null, null, null, true, cargarProvinciasConfiguracion, null, null);
    Osinergmin.ui.utils.cargarCombo(urlTiposUmbralAlertasNivelExistenciaCombustible + 'true', $('#idTipoUmbralAlertasNivelExistenciaCombustibleMaestro'), '--Seleccione--', null, null, null, null, true, null, null, null);
    Osinergmin.ui.utils.cargarCombo(urlFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustible + 'true', $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoAlto'), '--Seleccione--', null, null, null, null, true, null, null, null);
    Osinergmin.ui.utils.cargarCombo(urlFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustible + 'true', $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoMedio'), '--Seleccione--', null, null, null, null, true, null, null, null);
    Osinergmin.ui.utils.cargarCombo(urlFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustible + 'true', $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoBajo'), '--Seleccione--', null, null, null, null, true, null, null, null);
    Osinergmin.ui.utils.cargarCombo(urlTiposNivelExistenciaCombustible + 'true', $('#idTipoNivelExistenciaCombustibleMaestro-consulta'), '--Seleccione--', null, null, null, null, true, mostrarCamposSeguimiento, null, null);
    Osinergmin.ui.utils.cargarCombo(urlDepartamentos + 'true', $('#idDepartamento-consulta'), '--Todos--', null, null, null, null, true, cargarProvinciasConsulta, null, null);
    Osinergmin.ui.utils.cargarCombo(urlZonasGeograficas + 'true', $('#idZonaGeografica-consulta'), '--Todos--', null, null, null, null, true, null, null, null);
	
    //para generar el autocomplete de zonas geográficas
  	$('#nombreZonaGeografica').autocomplete({
			source: function(request, response){
				$('#idZonaGeografica').val('');
				$.ajax({
					url: contextPath + '/pages/panelControlInventarioCombustibles/zonasGeograficasJSON?estadoZonaGeografica=' + '1' + '&term=' + encodeURIComponent(request.term),
					dataType: "json",
					success: function(data){
						$('#nombreZonaGeografica').removeClass('ui-autocomplete-loading');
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
							$('#nombreZonaGeografica').autocomplete('close');
						}
					}
				});
			},
			minLength: 3,
			focus: function(event, ui){
				event.preventDefault();
				$('#nombreZonaGeografica').val(ui.item.option);
			},
			select: function(event, ui){
				event.preventDefault();
				$('#idZonaGeografica').val(ui.item.value);
				$('#nombreZonaGeografica').val(ui.item.option);
				$('#nombreZonaGeografica-shadow').val(ui.item.option);
				obtenerDatosZonaGeografica(ui.item.value);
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
	
	//para generar el autocomplete de productos(configuración)
  	$('#nombreProducto').autocomplete({
			source: function(request, response){
				$('#idProducto').val('');
				$.ajax({
					url: contextPath + '/pages/panelControlInventarioCombustibles/productosJSON?idUnidadSupervisada=' + $('#idUnidadSupervisada').val() + '&estadoProducto=1&term=' + encodeURIComponent(request.term),
					dataType: "json",
					success: function(data){
						$('#nombreProducto').removeClass('ui-autocomplete-loading');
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
							$('#nombreProducto').autocomplete('close');
						}
					}
				});
			},
			minLength: 3,
			focus: function(event, ui){
				event.preventDefault();
				$('#nombreProducto').val(ui.item.option);
			},
			select: function(event, ui){
				event.preventDefault();
				$('#idProducto').val(ui.item.value);
				$('#nombreProducto').val(ui.item.option);
				$('#nombreProducto-shadow').val(ui.item.option);
				cargarCompartimientosConfiguracion('', ui.item.value, '', '');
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
	
	//para generar el autocomplete de productos(seguimiento)
  	$('#nombreProducto-consulta').autocomplete({
			source: function(request, response){
				$('#idProducto-consulta').val('');
				$.ajax({
					url: contextPath + '/pages/panelControlInventarioCombustibles/productosJSON?idUnidadSupervisada=' + $('#idUnidadSupervisada-consulta').val() + '&estadoProducto=1&term=' + encodeURIComponent(request.term),
					dataType: "json",
					success: function(data){
						$('#nombreProducto-consulta').removeClass('ui-autocomplete-loading');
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
	    							option: $('<div>').html(item.label).text(),
	    							color: $('<div>').html(item.valueCode).text()
  							};
  						}));
						}else{
							$('#nombreProducto-consulta').autocomplete('close');
						}
					}
				});
			},
			minLength: 3,
			focus: function(event, ui){
				event.preventDefault();
				$('#nombreProducto-consulta').val(ui.item.option);
			},
			select: function(event, ui){
				event.preventDefault();
				$('#idProducto-consulta').val(ui.item.value);
				$('#nombreProducto-consulta').val(ui.item.option);
				$('#nombreProducto-shadow-consulta').val(ui.item.option);
				$('#colorProducto-consulta').val(ui.item.color);
				cargarCompartimientosConsulta(ui.item.value);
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
    
    //definición del popup de niveles de existencia
	var autoCompleteNombreZonaGeografica = $('#nombreZonaGeografica').autocomplete('widget');
	var autoCompleteNombreProducto = $('#nombreProducto').autocomplete('widget');
    $('#mantenimientoNivelExistencia-dialog-form').dialog({
		autoOpen: false,
		width: 1050,
		modal: true,
		resizable: false,
		open: function(){
			$('#tabsRiesgos').tabs('option', 'active', 0);
		},
		close: function(){
			$('#idTipoNivelExistenciaCombustibleMaestro').val('');
			$('#idTipoNivelExistenciaCombustibleMaestro').change();
			mostrarCamposConfiguracion(null);
			removerClaseErrorCampos();
		}
	});
    autoCompleteNombreZonaGeografica.insertAfter($('#mantenimientoNivelExistencia-dialog-form').parent());
    autoCompleteNombreProducto.insertAfter($('#mantenimientoNivelExistencia-dialog-form').parent());
	
    //popud de información sobre el formato del cuerpo de las alertas
    $('#informativoAsuntoAlertas-dialog-form').dialog({
		autoOpen: false,
		width: 320,
		modal: true,
		resizable: false,
		open: function(){
		}
	});
    
    //grilla de configuración
    $('#nivelesExistencia-grid').jqGrid({
        datatype: 'json',
        height: 300,
        colNames: [
			'',
			'Tipo de alerta',
			'Departamento / Provincia / Distrito / Zona geogr&aacute;fica / EVP', 
            'Producto',
            'Componente de almacenamiento',
            '',
            'Estado',
            '', ''
        ],
        colModel: [  
			{
			    name: 'idNivelExistencia', index: 'idNivelExistencia',
			    hidden: true
			},
			{
                name: 'tipoNivelExistenciaCombustibleMaestro', index: 'tipoNivelExistenciaCombustibleMaestro',
                width: 150, align: 'center', sortable: false, stype:"select", searchoptions: { value: ":--Todos--"} ,
            },
            {
                name: 'entidad', index: 'entidad',
                width: 250, align: 'left', sortable: false
            },
            {
                name: 'producto', index: 'producto',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'compartimiento', index: 'compartimiento',
                width: 300, align: 'left', sortable: false, stype:"select", searchoptions: { value: ":--Todos--"} ,
            },
            {
                name: 'codigoEstado', index: 'codigoEstado',
                hidden: true
            },
            {
                name: 'estadoNivelExistenciaCombustible', index: 'estadoNivelExistenciaCombustible',
                width: 100, align: 'center', sortable: false, stype:"select", searchoptions: { value: ":--Todos--;" + codigoEstadoActivo + ":" + nombreEstadoActivo  + ";" + codigoEstadoInactivo + ":" + nombreEstadoInactivo},
            },
            {
            	name: 'btnModificar', 
            	width: 20, align: 'center', search: false, sortable: false, formatter: buttonEditFormatter, viewable: false
            },
            {
            	name: 'btnEliminar', 
            	width: 20, align: 'center', search: false, sortable: false, formatter: buttonDeleteFormatter, viewable: false
            }
        ],
        sortname: 'idNivelExistencia',
        sortorder: 'asc',
        autoencode: true,
        rowNum: 10,
        rowList: [10, 20, 30],
        rownumbers: true,
        mtype: 'GET',
        pager: '#nivelesExistencia-pager',
        pgbuttons: true,
        pgtext: true,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        ignoreCase: true,
        loadtext: 'Cargando...',
        emptyrecords: 'No se encontr&oacute; resultados',
        caption: 'Listado de niveles de existencia',
		beforeRequest: function(){
			return false;
		}
    });
   
    $('#nivelesExistencia-grid').jqGrid('filterToolbar',{
    	autosearch:    	 false,
    	stringResult:    false,
    	searchOnEnter:   true,
    	defaultSearch:   "cn"
    })
    
    $('#nivelesExistencia-grid').jqGrid('navGrid', '#nivelesExistencia-pager', {
        edit:		false,
        add:		false,
        del:		false,
        search: 	false,
        view:		false,
        refresh:	false,
    }).navButtonAdd('#nivelesExistencia-pager', { caption: "Mostrar / Ocultar Filtros", buttonicon: 'ui-icon-search', title: "Mostrar Filtros",
    	onClickButton: function () {
    		$('#nivelesExistencia-grid')[0].toggleToolbar();
    	}
    });
    
    $("#nivelesExistencia-grid").jqGrid('navButtonAdd',"#nivelesExistencia-pager", {caption: "Limpiar Filtros", buttonicon :'ui-icon-arrowreturnthick-1-e', title: "Limpiar Filtros",
        onClickButton:function(){
        	limpiarFiltrosBusquedaNivelesExistenciaCombustibles();
        	listarNivelesExistenciaCombustible();
        }
	});
    
    $('#nivelesExistencia-grid')[0].toggleToolbar();
    
    $("#nivelesExistencia-grid").jqGrid('navButtonAdd',"#nivelesExistencia-pager", {caption: 'Exportar a Excel', buttonicon :'ui-icon-arrowthickstop-1-s', title: 'Exportar a Excel',
        onClickButton:function(){
        	exportarNivelesExistencia();
        }
	});

    $('#nivelesExistencia-grid').jqGrid('setGridParam', {
        beforeRequest: function() {
            return true;
        }
    });
    
    $('#gs_entidad').removeAttr("style");
    $('#gs_producto').removeAttr("style");
    
    Osinergmin.ui.utils.cargarCombo(urlTiposNivelExistenciaCombustible + 'true', $('#gs_tipoNivelExistenciaCombustibleMaestro'), '--Todos--', null, null, null, null, true, null, null, null);
    Osinergmin.ui.utils.cargarCombo(urlProductos + 'true', $('#gs_producto'), '--Todos--', null, null, null, null, true, cargarCompartimientosConfiguracionConsulta, null, null);
   
    //grilla de ubigeos de zona geográfica
    var editParamsUbigeosZonaGeografica = {
        	keys: true,
        	url: 'clientArray',
        	aftersavefunc: function(rowId){
        		$('#' + rowId).removeClass('jqgrid-new-row');
        	}
        };
    
    $('#ubigeosZonaGeografica-grid').jqGrid({
        datatype : 'clientSide',
        height :150,
        colNames : [
            '', '',
            '',
            'Departamento',
            '',
            'Provincia',
            '',
            'Distrito',
            '',
        ],
        colModel : [
            {
                name: 'idUbigeoZonaGeografica', index: 'idUbigeoZonaGeografica',
                hidden: true
            },
            {
                name: 'idZonaGeografica', index: 'idZonaGeografica',
                hidden: true
            },
            {
                name: 'idDepartamento', index: 'idDepartamento',
                hidden: true
            },
            {
                name: 'nombreDepartamento', index: 'nombreDepartamento',
                width: 200, align: 'left', sortable: false, 
                editable: true, edittype: 'select', 
                editrules: {
                	custom: true,
                	custom_func: function(value, colName){
                		var resultado = true;
                		var mensaje = '';
                		if(value == '0'){
                			resultado = false;
                			mensaje = 'Debe seleccionar el departamento';
                		}
                		if(!resultado){
                			mensajeGrowl("error", mensaje, "");
                		}
                		return [resultado, mensaje];
                	}
                }, 
                editoptions: {
                	value: new Array(),
                	maxlength: 1,
                	dataInit : function (elem) {
                		var rowId = $(elem).attr('id');
                		rowId = rowId.split('_')[0];
                		var idDepartamento = $('#ubigeosZonaGeografica-grid').jqGrid('getCell', rowId, 'idDepartamento');
                		Osinergmin.ui.utils.cargarCombo(urlDepartamentos + 'true', $(elem) , '--Seleccionar--', idDepartamento, null, null, null, true, null, null, null);
                		$(elem).change();
                	},
                	dataEvents: 
    					[
							{
								type: 'change',
								fn: function(e) {
									var grid = $('#ubigeosZonaGeografica-grid');
									var row = $(e.target).closest('tr.jqgrow');
									var rowId = row.attr('id');
				                    var idDepartamento = $('#' + rowId + '_nombreDepartamento').val();
				                    if(idDepartamento != '0'){
				                    	grid.jqGrid('setCell', rowId, 'idDepartamento', idDepartamento);
				                    }else{
				                    	grid.jqGrid('setCell', rowId, 'idDepartamento', null);
				                    }
				                    Osinergmin.ui.utils.cargarCombo(urlProvincias + idDepartamento + '/true', $('#' + rowId + '_nombreProvincia'), '--Seleccionar--', null, null, null, null, true, null, null, null);
								}
							}
						]
                }
            },
            {
                name: 'idProvincia', index: 'idProvincia',
                hidden: true
            },
            {
                name: 'nombreProvincia', index: 'nombreProvincia',
                width: 200, align: 'left', sortable: false, 
                editable: true, edittype: 'select', 
                editoptions: {
                	value: new Array(),
                	maxlength: 1,
                	dataInit : function (elem) {
        				var rowId = $(elem).attr('id');
        				rowId = rowId.split('_')[0];
        				if(rowId.length == 2){
        					rowId = rowId + '0000'
        				}
        				var idProvincia = $('#ubigeosZonaGeografica-grid').jqGrid('getCell', rowId, 'idProvincia');
        			},
                	dataEvents: 
    					[
							{
								type: 'change',
								fn: function(e) {
									var grid = $('#ubigeosZonaGeografica-grid');
									var row = $(e.target).closest('tr.jqgrow');
									var rowId = row.attr('id');
				                    var idProvincia = $('#' + rowId + '_nombreProvincia').val();
				                    if(idProvincia != '0'){
				                    	grid.jqGrid('setCell', rowId, 'idProvincia', idProvincia);
				                    }else{
				                    	grid.jqGrid('setCell', rowId, 'idProvincia', null);
				                    }
				                    Osinergmin.ui.utils.cargarCombo(urlDistritos + idProvincia + '/true', $('#' + rowId + '_nombreDistrito'), '--Seleccionar--', null, null, null, null, true, null, null, null);
								}
							}
						]
                }
            },
            {
                name: 'idDistrito', index: 'idDistrito',
                hidden: true
            },
            {
                name: 'nombreDistrito', index: 'nombreDistrito',
                width: 200, align: 'left', sortable: false, 
                editable: true, edittype: 'select', 
                editoptions: {
                	value: new Array(),
                	maxlength: 1,
                	dataEvents: 
    					[
							{
								type: 'change',
								fn: function(e) {
									var grid = $('#ubigeosZonaGeografica-grid');
									var row = $(e.target).closest('tr.jqgrow');
									var rowId = row.attr('id');
				                    var idDistrito = $('#' + rowId + '_nombreDistrito').val();
				                    if(idDistrito != '0'){
				                    	grid.jqGrid('setCell', rowId, 'idDistrito', idDistrito);
				                    }else{
				                    	grid.jqGrid('setCell', rowId, 'idDistrito', null);
				                    }
								}
							}
						]
                }
            },
            {
                name: 'estadoUbigeoZonaGeografica', index: 'estadoUbigeoZonaGeografica',
                hidden: true
            }
        ],
        autoencode: true,
        rownumbers: true,
        toppager: true,
        pgbuttons: false,
        pgtext: false,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        recordtext: 'Mostrando {2} registro(s)',
        caption: 'Listado de ubigeos de la zona geogr&aacute;fica',
        onSelectRow: function(rowId){
        	configurarBotonesGrillaUbigeosZonaGeografica('3');
			//Si existe una fila en edición no habilitamos el adicionar una fila editable
			if($('#ubigeosZonaGeografica-grid tr[editable="1"]').length > 0){
				$('#ubigeosZonaGeografica-grid_iladd').addClass('ui-state-disabled');
			}
        },
        ondblClickRow: function(rowId){
        	$("#ubigeosZonaGeografica-grid").jqGrid('editRow', rowId, editParamsUbigeosZonaGeografica);
			$('#ubigeosZonaGeografica-grid_iladd').addClass('ui-state-disabled');
        }
    });
    
    $('#ubigeosZonaGeografica-grid').jqGrid('navGrid', '#ubigeosZonaGeografica-grid_toppager', {
    	search: false,
        refresh: false,
        add: false,
        edit: false,
        del: true,
        delfunc: function(rowId){
        	$("#ubigeosZonaGeografica-grid").jqGrid('delRowData', rowId);
        	configurarBotonesGrillaUbigeosZonaGeografica('2');
        }
    });
    
    $("#ubigeosZonaGeografica-grid").jqGrid('inlineNav', '#ubigeosZonaGeografica-grid_toppager', {
    	add: true,
    	edit: false,
    	save: false,
    	cancel: false,
    	addParams: {
    		addRowParams: editParamsUbigeosZonaGeografica
    	}
	});
    
    configurarBotonesGrillaUbigeosZonaGeografica('2');
    
    //grilla de destinatarios de alertas de riesgo alto
    var editParamsDestinatariosEmailsRiesgoAlto = {
        	keys: true,
        	url: 'clientArray',
        	aftersavefunc: function(rowId){
        		$('#destinatariosEmails-riesgoAlto-grid').jqGrid('setCell', rowId, 'emailDestinatarioAlertaNivelExistenciaCombustible', Osinergmin.ui.utils.trimString($('#destinatariosEmails-riesgoAlto-grid').jqGrid('getCell', rowId, 'emailDestinatarioAlertaNivelExistenciaCombustible')));
        		$('#' + rowId).removeClass('jqgrid-new-row');
        	}
        };
    
    $('#destinatariosEmails-riesgoAlto-grid').jqGrid({
        datatype : 'clientSide',
        height :150,
        colNames : [
            '', '', 
            'Direcci&oacute;n de correo electr&oacute;nico',
            '',
        ],
        colModel : [
            {
                name: 'idDestinatarioAlertaNivelExistenciaCombustible', index: 'idDestinatarioAlertaNivelExistenciaCombustible',
                hidden: true
            },
            {
                name: 'idAlertaNivelExistenciaCombustible', index: 'idAlertaNivelExistenciaCombustible',
                hidden: true
            },
            {
                name: 'emailDestinatarioAlertaNivelExistenciaCombustible', index: 'emailDestinatarioAlertaNivelExistenciaCombustible',
                width: 400, align: 'left', sortable: false,
                editable: true,
                editrules: {
                	custom: true,
                	custom_func: function(value, colName){
                		var resultado = true;
                		var mensaje = '';
                		if(Osinergmin.ui.utils.trimString(value) == ''){
                			resultado = false;
                			mensaje = 'Debe ingresar la dirección de correo electrónico del destinatario';
                		}
                		if(!resultado){
                			mensajeGrowl("error", mensaje, "");
                		}
                		return [resultado, mensaje];
                	}
                },
                editoptions: {
                	maxlength: 100,
                	dataEvents: 
    					[
							{
								type: 'blur',
								fn: function(e) {
									var row = $(e.target).closest('tr.jqgrow');
									var inputText = $('#' + row.attr('id') + '_emailDestinatarioAlertaNivelExistenciaCombustible');
									inputText.val(Osinergmin.ui.utils.trimString(inputText.val()));
								}
							}
						]
                }
            },
            {
                name: 'estadoDestinatarioAlertaNivelExistenciaCombustible', index: 'estadoDestinatarioAlertaNivelExistenciaCombustible',
                hidden: true
            }
        ],
        autoencode: true,
        rownumbers: true,
        toppager: true,
        pgbuttons: false,
        pgtext: false,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        recordtext: 'Mostrando {2} registro(s)',
        caption: 'Listado de destinatarios',
        onSelectRow: function(rowId){
        	configurarBotonesGrillaDestinatariosEmailsRiesgoAlto('3');
			//Si existe una fila en edición no habilitamos el adicionar una fila editable
			if($('#destinatariosEmails-riesgoAlto-grid tr[editable="1"]').length > 0){
				$('#destinatariosEmails-riesgoAlto-grid_iladd').addClass('ui-state-disabled');
			}
        },
        ondblClickRow: function(rowId){
        	$("#destinatariosEmails-riesgoAlto-grid").jqGrid('editRow', rowId, editParamsDestinatariosEmailsRiesgoAlto);
			$('#destinatariosEmails-riesgoAlto-grid_iladd').addClass('ui-state-disabled');
        }
    });
    
    $('#destinatariosEmails-riesgoAlto-grid').jqGrid('navGrid', '#destinatariosEmails-riesgoAlto-grid_toppager', {
    	search: false,
        refresh: false,
        add: false,
        edit: false,
        del: true,
        delfunc: function(rowId){
        	$("#destinatariosEmails-riesgoAlto-grid").jqGrid('delRowData', rowId);
        	configurarBotonesGrillaDestinatariosEmailsRiesgoAlto('2');
        }
    });
    
    $("#destinatariosEmails-riesgoAlto-grid").jqGrid('inlineNav', '#destinatariosEmails-riesgoAlto-grid_toppager', {
    	add: true,
    	edit: false,
    	save: false,
    	cancel: false,
    	addParams: {
    		addRowParams: editParamsDestinatariosEmailsRiesgoAlto
    	}
	});
    
    configurarBotonesGrillaDestinatariosEmailsRiesgoAlto('2');
    
	//grilla de destinatarios de alertas de riesgo medio
    var editParamsDestinatariosEmailsRiesgoMedio = {
        	keys: true,
        	url: 'clientArray',
        	aftersavefunc: function(rowId){
        		$('#destinatariosEmails-riesgoMedio-grid').jqGrid('setCell', rowId, 'emailDestinatarioAlertaNivelExistenciaCombustible', Osinergmin.ui.utils.trimString($('#destinatariosEmails-riesgoMedio-grid').jqGrid('getCell', rowId, 'emailDestinatarioAlertaNivelExistenciaCombustible')));
        		$('#' + rowId).removeClass('jqgrid-new-row');
        	}
        };
    
    $('#destinatariosEmails-riesgoMedio-grid').jqGrid({
        datatype : 'clientSide',
        height :150,
        colNames : [
            '', '', 
            'Direcci&oacute;n de correo electr&oacute;nico',
            '',
        ],
        colModel : [
            {
                name: 'idDestinatarioAlertaNivelExistenciaCombustible', index: 'idDestinatarioAlertaNivelExistenciaCombustible',
                hidden: true
            },
            {
                name: 'idAlertaNivelExistenciaCombustible', index: 'idAlertaNivelExistenciaCombustible',
                hidden: true
            },
            {
                name: 'emailDestinatarioAlertaNivelExistenciaCombustible', index: 'emailDestinatarioAlertaNivelExistenciaCombustible',
                width: 400, align: 'left', sortable: false,
                editable: true,
                editrules: {
                	custom: true,
                	custom_func: function(value, colName){
                		var resultado = true;
                		var mensaje = '';
                		if(Osinergmin.ui.utils.trimString(value) == ''){
                			resultado = false;
                			mensaje = 'Debe ingresar la dirección de correo electrónico del destinatario';
                		}
                		if(!resultado){
                			mensajeGrowl("error", mensaje, "");
                		}
                		return [resultado, mensaje];
                	}
                }, 
                editoptions: {
                	maxlength: 100,
                	dataEvents: 
    					[
							{
								type: 'blur',
								fn: function(e) {
									var row = $(e.target).closest('tr.jqgrow');
									var inputText = $('#' + row.attr('id') + '_emailDestinatarioAlertaNivelExistenciaCombustible');
									inputText.val(Osinergmin.ui.utils.trimString(inputText.val()));
								}
							}
						]
                }
            },
            {
                name: 'estadoDestinatarioAlertaNivelExistenciaCombustible', index: 'estadoDestinatarioAlertaNivelExistenciaCombustible',
                hidden: true
            }
        ],
        autoencode: true,
        rownumbers: true,
        toppager: true,
        pgbuttons: false,
        pgtext: false,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        recordtext: 'Mostrando {2} registro(s)',
        caption: 'Listado de destinatarios',
        onSelectRow: function(rowId){
        	configurarBotonesGrillaDestinatariosEmailsRiesgoMedio('3');
			//Si existe una fila en edición no habilitamos el adicionar una fila editable
			if($('#destinatariosEmails-riesgoMedio-grid tr[editable="1"]').length > 0){
				$('#destinatariosEmails-riesgoMedio-grid_iladd').addClass('ui-state-disabled');
			}
        },
        ondblClickRow: function(rowId){
        	$("#destinatariosEmails-riesgoMedio-grid").jqGrid('editRow', rowId, editParamsDestinatariosEmailsRiesgoMedio);
			$('#destinatariosEmails-riesgoMedio-grid_iladd').addClass('ui-state-disabled');
        }
    });
    
    $('#destinatariosEmails-riesgoMedio-grid').jqGrid('navGrid', '#destinatariosEmails-riesgoMedio-grid_toppager', {
    	search: false,
        refresh: false,
        add: false,
        edit: false,
        del: true,
        delfunc: function(rowId){
        	$("#destinatariosEmails-riesgoMedio-grid").jqGrid('delRowData', rowId);
        	configurarBotonesGrillaDestinatariosEmailsRiesgoMedio('2');
        }
    });
    
    $("#destinatariosEmails-riesgoMedio-grid").jqGrid('inlineNav', '#destinatariosEmails-riesgoMedio-grid_toppager', {
    	add: true,
    	edit: false,
    	save: false,
    	cancel: false,
    	addParams: {
    		addRowParams: editParamsDestinatariosEmailsRiesgoMedio
    	}
	});
    
    configurarBotonesGrillaDestinatariosEmailsRiesgoMedio('2');
    
    //grilla de destinatarios de alertas de riesgo bajo
    var editParamsDestinatariosEmailsRiesgoBajo = {
        	keys: true,
        	url: 'clientArray',
        	aftersavefunc: function(rowId){
        		$('#destinatariosEmails-riesgoBajo-grid').jqGrid('setCell', rowId, 'emailDestinatarioAlertaNivelExistenciaCombustible', Osinergmin.ui.utils.trimString($('#destinatariosEmails-riesgoBajo-grid').jqGrid('getCell', rowId, 'emailDestinatarioAlertaNivelExistenciaCombustible')));
        		$('#' + rowId).removeClass('jqgrid-new-row');
        	}
        };
    
    $('#destinatariosEmails-riesgoBajo-grid').jqGrid({
        datatype : 'clientSide',
        height :150,
        colNames : [
            '', '', 
            'Direcci&oacute;n de correo electr&oacute;nico',
            '',
        ],
        colModel : [
            {
                name: 'idDestinatarioAlertaNivelExistenciaCombustible', index: 'idDestinatarioAlertaNivelExistenciaCombustible',
                hidden: true
            },
            {
                name: 'idAlertaNivelExistenciaCombustible', index: 'idAlertaNivelExistenciaCombustible',
                hidden: true
            },
            {
                name: 'emailDestinatarioAlertaNivelExistenciaCombustible', index: 'emailDestinatarioAlertaNivelExistenciaCombustible',
                width: 400, align: 'left', sortable: false,
                editable: true,
                editrules: {
                	custom: true,
                	custom_func: function(value, colName){
                		var resultado = true;
                		var mensaje = '';
                		if(Osinergmin.ui.utils.trimString(value) == ''){
                			resultado = false;
                			mensaje = 'Debe ingresar la dirección de correo electrónico del destinatario';
                		}
                		if(!resultado){
                			mensajeGrowl("error", mensaje, "");
                		}
                		return [resultado, mensaje];
                	}
                }, 
                editoptions: {
                	maxlength: 100,
                	dataEvents: 
    					[
							{
								type: 'blur',
								fn: function(e) {
									var row = $(e.target).closest('tr.jqgrow');
									var inputText = $('#' + row.attr('id') + '_emailDestinatarioAlertaNivelExistenciaCombustible');
									inputText.val(Osinergmin.ui.utils.trimString(inputText.val()));
								}
							}
						]
                }
            },
            {
                name: 'estadoDestinatarioAlertaNivelExistenciaCombustible', index: 'estadoDestinatarioAlertaNivelExistenciaCombustible',
                hidden: true
            }
        ],
        autoencode: true,
        rownumbers: true,
        toppager: true,
        pgbuttons: false,
        pgtext: false,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        recordtext: 'Mostrando {2} registro(s)',
        caption: 'Listado de destinatarios',
        onSelectRow: function(rowId){
        	configurarBotonesGrillaDestinatariosEmailsRiesgoBajo('3');
			//Si existe una fila en edición no habilitamos el adicionar una fila editable
			if($('#destinatariosEmails-riesgoBajo-grid tr[editable="1"]').length > 0){
				$('#destinatariosEmails-riesgoBajo-grid_iladd').addClass('ui-state-disabled');
			}
        },
        ondblClickRow: function(rowId){
        	$("#destinatariosEmails-riesgoBajo-grid").jqGrid('editRow', rowId, editParamsDestinatariosEmailsRiesgoBajo);
			$('#destinatariosEmails-riesgoBajo-grid_iladd').addClass('ui-state-disabled');
        }
    });
    
    $('#destinatariosEmails-riesgoBajo-grid').jqGrid('navGrid', '#destinatariosEmails-riesgoBajo-grid_toppager', {
    	search: false,
        refresh: false,
        add: false,
        edit: false,
        del: true,
        delfunc: function(rowId){
        	$("#destinatariosEmails-riesgoBajo-grid").jqGrid('delRowData', rowId);
        	configurarBotonesGrillaDestinatariosEmailsRiesgoBajo('2');
        }
    });
    
    $("#destinatariosEmails-riesgoBajo-grid").jqGrid('inlineNav', '#destinatariosEmails-riesgoBajo-grid_toppager', {
    	add: true,
    	edit: false,
    	save: false,
    	cancel: false,
    	addParams: {
    		addRowParams: editParamsDestinatariosEmailsRiesgoBajo
    	}
	});
    
    configurarBotonesGrillaDestinatariosEmailsRiesgoBajo('2');
    
    //grilla de seguimiento
    $('#seguimientoExistencias-grid').jqGrid({
        datatype: 'json',
        height: 300,
        colNames: [
			'Departamento',
			'Provincia', 
            'Distrito',
            'Zona geogr&aacute;fica',
            'EVP',
            'Producto',
            'Componente de almacenamiento',
            'Capacidad total',
            '',
            'Capacidad ocupada',
            '',
            'Capacidad disponible',
            '',
            '',
            '',
            ''
        ],
        colModel: [  
			{
			    name: 'departamento', index: 'departamento',
			    width: 200, align: 'left', sortable: false
			},
			{
                name: 'provincia', index: 'provincia',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'distrito', index: 'distrito',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'zonaGeografica', index: 'zonaGeografica',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'evp', index: 'evp',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'producto', index: 'producto',
                width: 200, align: 'left', sortable: false
            },
            {
                name: 'componenteAlmacenamiento', index: 'componenteAlmacenamiento',
                width: 300, align: 'left', sortable: false
            },
            {
                name: 'capacidadTotalString', index: 'capacidadTotalString',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'capacidadTotal', index: 'capacidadTotal',
                hidden: true
            },
            {
                name: 'capacidadOcupadaString', index: 'capacidadOcupadaString',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'capacidadOcupada', index: 'capacidadOcupada',
                hidden: true
            },
            {
                name: 'capacidadDisponibleString', index: 'capacidadDisponibleString',
                width: 100, align: 'right', sortable: false
            },
            {
                name: 'capacidadDisponible', index: 'capacidadDisponible',
                hidden: true
            },
            {
                name: 'codigoRiesgoNivelExistencia', index: 'codigoRiesgoNivelExistencia',
                hidden: true
            },
            {
                name: 'nombreRiesgoNivelExistencia', index: 'nombreRiesgoNivelExistencia',
                hidden: true
            },
            {
            	name: 'semaforo', 
            	width: 20, align: 'center', sortable: false, formatter: semaforoFormatter, viewable: false
            }
        ],
        autoencode: true,
        rowNum: 10,
        rowList: [5,10, 20, 30],
        rownumbers: true,
        mtype: 'GET',
        pager: '#seguimientoExistencias-pager',
        pgbuttons: true,
        pgtext: true,
        pginput: false,
        viewrecords: true,
        hidegrid: false,
        loadtext: 'Cargando...',
        emptyrecords: 'No se encontr&oacute; resultados',
        caption: 'Reporte de seguimiento de existencias',
		beforeRequest: function(){
			return false;
		},
		loadComplete: function(data){
			nivelesExistencia = $('#seguimientoExistencias-grid').getRowData();;
			if(data.records > 0 && $('#visualizarGraficoNivelExistencias-chk-consulta').is(':checked')){
				$('#seguimientoExistencias-graficos-div').css('display','block');
				cargarGraficoExistenciasProducto(nivelesExistencia);
			}else{
				$('#seguimientoExistencias-graficos-div').html('');
			}
        }
    });
    
    $('#seguimientoExistencias-grid').jqGrid('navGrid', '#seguimientoExistencias-pager', {
        edit:		false,
        add:		false,
        del:		false,
        search:		false,
        view:		false,
        refresh:	false
    }).navButtonAdd('#seguimientoExistencias-pager', { caption: 'Exportar a Excel&nbsp;&nbsp;', buttonicon: 'ui-icon-arrowthickstop-1-s', onClickButton: exportarReporteSeguimientoExistencias, title: 'Exportar a Excel'});
    
    $('#seguimientoExistencias-grid').jqGrid('setGridParam', {
        beforeRequest: function() {
            return true;
        }
    });
    document.getElementById("gs_entidad").disabled = true;
    $('#gs_tipoNivelExistenciaCombustibleMaestro').change(function() {
    	var options = Osinergmin.ui.utils.optionVacia('--Todos--');
    	$('#idEntidad').val('');
    	$('#gs_entidad').val('');
    	$('#nombreEntidad-shadow').val('');
    	$('#gs_producto').val('');
    	$('#gs_compartimiento').html(options);
    	$('#gs_compartimiento').val('');
    	$('#gs_estadoNivelExistenciaCombustible').val('');
    	listarNivelesExistenciaCombustible();
    	var codigoTipoNivelExistenciaCombustible = $('#gs_tipoNivelExistenciaCombustibleMaestro option[value=' + this.value + ']').attr('codigo');
    		document.getElementById("gs_entidad").disabled = false;
	    	if(codigoTipoNivelExistenciaCombustible != undefined){
		    	//para generar el autocomplete de entidades
		      	$('#gs_entidad').autocomplete({
		    			source: function(request, response){
		    				$('#idEntidad').val('');
		    				$.ajax({
		    					url: contextPath + '/pages/panelControlInventarioCombustibles/entidadesJSON?tipoNivelExistencia=' + codigoTipoNivelExistenciaCombustible + '&estadoEntidad=1&term=' + encodeURIComponent(request.term),
		    					dataType: "json",
		    					success: function(data){
		    						$('#gs_entidad').removeClass('ui-autocomplete-loading');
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
		    							$('#gs_entidad').autocomplete('close');
		    						}
		    					}
		    				});
		    			},
		    			minLength: 3,
		    			focus: function(event, ui){
		    				event.preventDefault();
		    				$('#idEntidad').val(ui.item.option);
		    			},
		    			select: function(event, ui){
		    				event.preventDefault();
		    				$('#idEntidad').val(ui.item.value);
		    				$('#gs_entidad').val(ui.item.option);
		    				$('#nombreEntidad-shadow').val(ui.item.option);
		    				cargarCompartimientosConfiguracionConsulta($('#idProducto-configuracionConsulta').val())
		    		    	listarNivelesExistenciaCombustible();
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
    	}else{
    		$('#gs_entidad').val('');
    		document.getElementById("gs_entidad").disabled = true;
    	}
    });
    
    $('#gs_entidad').blur(function() {
    	if(this.value == ''){
    		listarNivelesExistenciaCombustible();
    	}
    	$('#gs_entidad').removeClass("error");
    });
    
    $('#gs_producto').change(function() {
    	if(this.value == ''){
    		var options = Osinergmin.ui.utils.optionVacia('--Todos--');
  			$('#gs_compartimiento').html(options);
  			$('#gs_compartimiento').val('');
    	}
    	listarNivelesExistenciaCombustible();
    });
    
    //para generar el autocomplete de productos(configuración)
  	$('#gs_producto').autocomplete({
			source: function(request, response){
				$('#idProducto-configuracionConsulta').val('');
				var options = Osinergmin.ui.utils.optionVacia('--Todos--');
	  			$('#gs_compartimiento').html(options);
	  			$('#gs_compartimiento').val('');
				var codigoTipoNivelExistenciaCombustible = $('#gs_tipoNivelExistenciaCombustibleMaestro option[value=' + $('#gs_tipoNivelExistenciaCombustibleMaestro').val() + ']').attr('codigo');
				var idUnidadSupervisada = '';
				if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp || codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorCompartimiento){
					idUnidadSupervisada = $('#idEntidad').val();
				}
				$.ajax({
					url: contextPath + '/pages/panelControlInventarioCombustibles/productosJSON?idUnidadSupervisada=' + idUnidadSupervisada + '&estadoProducto=1&term=' + encodeURIComponent(request.term),
					dataType: "json",
					success: function(data){
						$('#gs_producto').removeClass('ui-autocomplete-loading');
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
							$('#gs_producto').autocomplete('close');
						}
					}
				});
			},
			minLength: 3,
			focus: function(event, ui){
				event.preventDefault();
				$('#gs_producto').val(ui.item.option);
			},
			select: function(event, ui){
				event.preventDefault();
				$('#idProducto-configuracionConsulta').val(ui.item.value);
				$('#gs_producto').val(ui.item.option);
				$('#nombreProducto-shadow-configuracionConsulta').val(ui.item.option);
				cargarCompartimientosConfiguracionConsulta(ui.item.value);
				listarNivelesExistenciaCombustible();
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
    
    $('#gs_compartimiento').change(function() {
    	listarNivelesExistenciaCombustible();
    });
    
    $('#gs_estadoNivelExistenciaCombustible').change(function() {
    	listarNivelesExistenciaCombustible();
    });
    
    listarNivelesExistenciaCombustible();
    
    confirmer.start();
    
});

$(document).on('focus', '#info_dialog', function(){
    //para evitar que se pueda visualizar las ventanas modales del jqGrid
    $('#closedialog').click();
});

function eliminarValidacion(p){
	$(p).removeClass("error");
}

function limpiarFiltrosBusquedaNivelesExistenciaCombustibles(){
	var options = Osinergmin.ui.utils.optionVacia('--Todos--');
	$('#gs_tipoNivelExistenciaCombustibleMaestro').val('');
	$('#idEntidad').val('');
	$('#gs_entidad').val('');
	$('#nombreEntidad-shadow').val('');
	$('#gs_producto').val('');
	$('#gs_compartimiento').html(options);
	$('#gs_compartimiento').val('');
	$('#gs_estadoNivelExistenciaCombustible').val('');
	document.getElementById("gs_entidad").disabled = true;
}

function limpiarCamposConfiguracion(){
	var options = Osinergmin.ui.utils.optionVacia('--Seleccione--');
	$('#idNivelExistenciaCombustible').val('');
	$('#idDepartamento').val('');
	$('#aplicaParaTodosDepartamentos-chk').prop('checked', false);
	$('#aplicaParaTodosDepartamentos-chk').change();
	$('#idProvincia').html(options);
	$('#aplicaParaTodasProvincias-chk').prop('checked', false);
	$('#aplicaParaTodasProvincias-chk').change();
	$('#idDistrito').html(options);
	$('#aplicaParaTodosDistritos-chk').prop('checked', false);
	$('#aplicaParaTodosDistritos-chk').change();
	$('#idZonaGeografica').val('');
	$('#nombreZonaGeografica').val('');
	$('#nombreZonaGeografica-shadow').val('');
	$('#ubigeosZonaGeografica-grid').jqGrid('clearGridData');
	$('#codigoOsinergminUnidadSupervisada').val('');
	$('#idUnidadSupervisada').val('')
	$('#aplicaParaTodasUnidadesSupervisadas-chk').prop('checked', false);
	$('#aplicaParaTodasUnidadesSupervisadas-chk').change();
	$('#idProducto').val('');
	$('#nombreProducto').val('');
	$('#nombreProducto-shadow').val('');
	$('#aplicaParaTodosProductos-chk').prop('checked', false);
	$('#aplicaParaTodosProductos-chk').change();
	$('#idCompartimiento').html(options);
	$('#aplicaParaTodosCompartimientos-chk').prop('checked', false);
	$('#aplicaParaTodosCompartimientos-chk').change();
	$('#idTipoUmbralAlertasNivelExistenciaCombustibleMaestro').val('');
	$('#estadoNivelExistenciaCombustible').val('');
	$('#idAlertaNivelExistencia-riesgoAlto').val('');
	$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto-porcentaje').hide();
	$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio-porcentaje').hide();
	$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo-porcentaje').hide();
	$('#envioActivoEmails-riesgoAlto-chk').prop('checked', false);
	$('#umbralInferiorAlertaNivelExistenciaCombustible-riesgoAlto').val('');
	$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto').val('');
	$('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoAlto').val('');
	$('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoAlto').val('');
	$('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoAlto').val('');
	$('#destinatariosEmails-riesgoAlto-grid').jqGrid('clearGridData');
	$('#envioActivoEmails-riesgoMedio-chk').prop('checked', false);
	$('#idAlertaNivelExistencia-riesgoMedio').val('');
	$('#umbralInferiorAlertaNivelExistenciaCombustible-riesgoMedio').val('');
	$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio').val('');
	$('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoMedio').val('');
	$('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoMedio').val('');
	$('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoMedio').val('');
	$('#destinatariosEmails-riesgoMedio-grid').jqGrid('clearGridData');
	$('#envioActivoEmails-riesgoBajo-chk').prop('checked', false);
	$('#idAlertaNivelExistencia-riesgoBajo').val('');
	$('#umbralInferiorAlertaNivelExistenciaCombustible-riesgoMedio').val('');
	$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo').val('');
	$('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoBajo').val('');
	$('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoBajo').val('');
	$('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoBajo').val('');
	$('#destinatariosEmails-riesgoBajo-grid').jqGrid('clearGridData');
}

function removerClaseErrorCampos(){
	$('#idNivelExistenciaCombustible').removeClass("error"),
	$('#idTipoNivelExistenciaCombustibleMaestro').removeClass("error"),
	$('#idDepartamento').removeClass("error"),
	$('#idProvincia').removeClass("error"),
	$('#idDistrito').removeClass("error"),
	$('#idZonaGeografica').removeClass("error"),
	$('#nombreZonaGeografica').removeClass("error"),
	$('#nombreZonaGeografica-shadow').removeClass("error"),
	$('#codigoOsinergminUnidadSupervisada').removeClass("error"),
	$('#idProducto').removeClass("error"),
	$('#idCompartimiento').removeClass("error"),
	$('#idTipoUmbralAlertasNivelExistenciaCombustibleMaestro').removeClass("error"),
	$('#estadoNivelExistenciaCombustible').removeClass("error"),
	$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto').removeClass("error"),
	$('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoAlto').removeClass("error"),
	$('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoAlto').removeClass("error"),
	$('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoAlto').removeClass("error"),
	$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio').removeClass("error"),
	$('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoMedio').removeClass("error"),
	$('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoMedio').removeClass("error"),
	$('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoMedio').removeClass("error"),
	$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo').removeClass("error"),
	$('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoBajo').removeClass("error")
	$('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoBajo').removeClass("error"),
	$('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoBajo').removeClass("error")
}

function configurarModalRegistroNivelExistenciaCombustible(modo){
	if(modo == '1'){
		document.getElementById("idTipoNivelExistenciaCombustibleMaestro").disabled = false;
	}else if(modo == '2'){
		document.getElementById("idTipoNivelExistenciaCombustibleMaestro").disabled = true;
	}
}

function limpiarCamposSeguimiento(codigoTipoNivelExistenciaCombustible){
	var options = Osinergmin.ui.utils.optionVacia('--Todos--');
	$('#idDepartamento-consulta').val('');
	$('#idDepartamento-consulta').removeClass('error');
	$('#idProvincia-consulta').html(options);
	$('#idProvincia-consulta').removeClass('error');
	$('#idDistrito-consulta').html(options);
	$('#idDistrito-consulta').removeClass('error');
	$('#idZonaGeografica-consulta').val('');
	$('#idZonaGeografica-consulta').removeClass('error');
	$('#codigoOsinergminUnidadSupervisada-consulta').val('');
	$('#codigoOsinergminUnidadSupervisada-consulta').removeClass('error');
	$('#idUnidadSupervisada-consulta').val('');
	$('#idProducto-consulta').val('');
	$('#nombreProducto-consulta').val('');
	$('#nombreProducto-shadow-consulta').val('');
	$('#idProducto-consulta').removeClass('error');
	$('#idCompartimiento-consulta').html(options);
	$('#idCompartimiento-consulta').removeClass('error');
	$('#codigoRiesgoNivelExistenciaCombustibleMaestro-consulta').val('');
	$('#codigoRiesgoNivelExistenciaCombustibleMaestro-consulta').removeClass('error');
	if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorProvincia){
		$('#idDepartamento-consulta option:first').text('--Seleccione--');
		$('#idProvincia-consulta option:first').text('--Todos--');
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDistrito){
		$('#idDepartamento-consulta option:first').text('--Seleccione--');
		$('#idProvincia-consulta option:first').text('--Seleccione--');
		$('#idDistrito-consulta option:first').text('--Todos--');
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp){
		$('#idDepartamento-consulta option:first').text('--Seleccione--');
		$('#idProvincia-consulta option:first').text('--Seleccione--');
		$('#idDistrito-consulta option:first').text('--Seleccione--');
	}
	$('#seguimientoExistencias-grid').jqGrid('clearGridData');
}

function mostrarCamposConfiguracion(idTipoNivelExistenciaCombustible){
	var codigoTipoNivelExistenciaCombustible = $('#idTipoNivelExistenciaCombustibleMaestro option[value=' + idTipoNivelExistenciaCombustible + ']').attr('codigo');
	limpiarCamposConfiguracion();
	if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDepartamento){
		$('#departamento-tr').show();
		$('#aplicaParaTodosDepartamentos-chk').show();
		$('#aplicaParaTodosDepartamentos-label').show();
		$('#provincia-tr').hide();
		$('#aplicaParaTodasProvincias-chk').hide();
		$('#aplicaParaTodasProvincias-label').hide();
		$('#distrito-tr').hide();
		$('#aplicaParaTodosDistritos-chk').hide();
		$('#aplicaParaTodosDistritos-label').hide();
		$('#zonaGeografica-tr').hide();
		$('#zonaGeografica-tr2').hide();
		$('#unidadSupervisada-tr').hide();
		$('#compartimiento-tr').hide();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorProvincia){
		$('#departamento-tr').show();
		$('#aplicaParaTodosDepartamentos-chk').hide();
		$('#aplicaParaTodosDepartamentos-label').hide();
		$('#provincia-tr').show();
		$('#aplicaParaTodasProvincias-chk').show();
		$('#aplicaParaTodasProvincias-label').show();
		$('#distrito-tr').hide();
		$('#aplicaParaTodosDistritos-chk').hide();
		$('#aplicaParaTodosDistritos-label').hide();
		$('#zonaGeografica-tr').hide();
		$('#zonaGeografica-tr2').hide();
		$('#unidadSupervisada-tr').hide();
		$('#compartimiento-tr').hide();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDistrito){
		$('#departamento-tr').show();
		$('#aplicaParaTodosDepartamentos-chk').hide();
		$('#aplicaParaTodosDepartamentos-label').hide();
		$('#provincia-tr').show();
		$('#aplicaParaTodasProvincias-chk').hide();
		$('#aplicaParaTodasProvincias-label').hide();
		$('#distrito-tr').show();
		$('#aplicaParaTodosDistritos-chk').show();
		$('#aplicaParaTodosDistritos-label').show();
		$('#zonaGeografica-tr').hide();
		$('#zonaGeografica-tr2').hide();
		$('#unidadSupervisada-tr').hide();
		$('#compartimiento-tr').hide();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorZonaGeografica){
		$('#departamento-tr').hide();
		$('#aplicaParaTodosDepartamentos-chk').hide();
		$('#aplicaParaTodosDepartamentos-label').hide();
		$('#provincia-tr').hide();
		$('#aplicaParaTodasProvincias-chk').hide();
		$('#aplicaParaTodasProvincias-label').hide();
		$('#distrito-tr').hide();
		$('#aplicaParaTodosDistritos-chk').hide();
		$('#aplicaParaTodosDistritos-label').hide();
		$('#zonaGeografica-tr').show();
		$('#zonaGeografica-tr2').show();
		$('#unidadSupervisada-tr').hide();
		$('#compartimiento-tr').hide();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp){
		$('#departamento-tr').hide();
		$('#aplicaParaTodosDepartamentos-chk').hide();
		$('#aplicaParaTodosDepartamentos-label').hide();
		$('#provincia-tr').hide();
		$('#aplicaParaTodasProvincias-chk').hide();
		$('#aplicaParaTodasProvincias-label').hide();
		$('#distrito-tr').hide();
		$('#aplicaParaTodosDistritos-chk').hide();
		$('#aplicaParaTodosDistritos-label').hide();
		$('#aplicaParaTodasUnidadesSupervisadas-chk').show();
		$('#aplicaParaTodasUnidadesSupervisadas-label').show();
		$('#zonaGeografica-tr').hide();
		$('#zonaGeografica-tr2').hide();
		$('#unidadSupervisada-tr').show();
		$('#compartimiento-tr').hide();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorCompartimiento){
		$('#departamento-tr').hide();
		$('#aplicaParaTodosDepartamentos-chk').hide();
		$('#aplicaParaTodosDepartamentos-label').hide();
		$('#provincia-tr').hide();
		$('#aplicaParaTodasProvincias-chk').hide();
		$('#aplicaParaTodasProvincias-label').hide();
		$('#distrito-tr').hide();
		$('#aplicaParaTodasUnidadesSupervisadas-chk').hide();
		$('#aplicaParaTodasUnidadesSupervisadas-label').hide();
		$('#aplicaParaTodosDistritos-chk').hide();
		$('#aplicaParaTodosDistritos-label').hide();
		$('#zonaGeografica-tr').hide();
		$('#zonaGeografica-tr2').hide();
		$('#unidadSupervisada-tr').show();
		$('#compartimiento-tr').show();
	}else{
		$('#departamento-tr').hide();
		$('#aplicaParaTodosDepartamentos-chk').hide();
		$('#aplicaParaTodosDepartamentos-label').hide();
		$('#provincia-tr').hide();
		$('#aplicaParaTodasProvincias-chk').hide();
		$('#aplicaParaTodasProvincias-label').hide();
		$('#distrito-tr').hide();
		$('#aplicaParaTodosDistritos-chk').hide();
		$('#aplicaParaTodosDistritos-label').hide();
		$('#zonaGeografica-tr').hide();
		$('#zonaGeografica-tr2').hide();
		$('#unidadSupervisada-tr').hide();
		$('#compartimiento-tr').hide();
	}
	removerClaseErrorCampos();
}

function mostrarCamposSeguimiento(idTipoNivelExistenciaCombustible){
	$('#idTipoNivelExistenciaCombustibleMaestro-consulta').removeClass('error');
	$('#idDepartamento-consulta').removeClass('error');
	$('#idProvincia-consulta').removeClass('error');
	$('#idDistrito-consulta').removeClass('error');
	$('#idZonaGeografica-consulta').removeClass('error');
	$('#codigoOsinergminUnidadSupervisada-consulta').removeClass('error');
	$('#nombreProducto-consulta').removeClass('error');
	$('#idCompartimiento-consulta').removeClass('error');
	$('#codigoRiesgoNivelExistenciaCombustibleMaestro-consulta').removeClass('error');
	var codigoTipoNivelExistenciaCombustible = $('#idTipoNivelExistenciaCombustibleMaestro-consulta option[value=' + idTipoNivelExistenciaCombustible + ']').attr('codigo');
	limpiarCamposSeguimiento(codigoTipoNivelExistenciaCombustible);
	if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDepartamento){
		$('#departamento-consulta-tr').show();
		$('#provincia-consulta-tr').hide();
		$('#distrito-consulta-tr').hide();
		$('#zonaGeografica-consulta-tr').hide();
		$('#unidadSupervisada-consulta-tr').hide();
		$('#producto-consulta-tr').show();
		$('#componenteAlmacenamiento-consulta-tr').hide();
		$('#riesgoNivelExistenciaCombustible-consulta-tr').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorProvincia){
		$('#departamento-consulta-tr').show();
		$('#provincia-consulta-tr').show();
		$('#distrito-consulta-tr').hide();
		$('#zonaGeografica-consulta-tr').hide();
		$('#unidadSupervisada-consulta-tr').hide();
		$('#producto-consulta-tr').show();
		$('#componenteAlmacenamiento-consulta-tr').hide();
		$('#riesgoNivelExistenciaCombustible-consulta-tr').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDistrito){
		$('#departamento-consulta-tr').show();
		$('#provincia-consulta-tr').show();
		$('#distrito-consulta-tr').show();
		$('#zonaGeografica-consulta-tr').hide();
		$('#unidadSupervisada-consulta-tr').hide();
		$('#producto-consulta-tr').show();
		$('#componenteAlmacenamiento-consulta-tr').hide();
		$('#riesgoNivelExistenciaCombustible-consulta-tr').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorZonaGeografica){
		$('#departamento-consulta-tr').hide();
		$('#provincia-consulta-tr').hide();
		$('#distrito-consulta-tr').hide();
		$('#zonaGeografica-consulta-tr').show();
		$('#unidadSupervisada-consulta-tr').hide();
		$('#producto-consulta-tr').show();
		$('#componenteAlmacenamiento-consulta-tr').hide();
		$('#riesgoNivelExistenciaCombustible-consulta-tr').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp){
		$('#departamento-consulta-tr').show();
		$('#provincia-consulta-tr').show();
		$('#distrito-consulta-tr').show();
		$('#zonaGeografica-consulta-tr').hide();
		$('#unidadSupervisada-consulta-tr').show();
		$('#producto-consulta-tr').show();
		$('#componenteAlmacenamiento-consulta-tr').hide();
		$('#riesgoNivelExistenciaCombustible-consulta-tr').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorCompartimiento){
		$('#departamento-consulta-tr').hide();
		$('#provincia-consulta-tr').hide();
		$('#distrito-consulta-tr').hide();
		$('#zonaGeografica-consulta-tr').hide();
		$('#unidadSupervisada-consulta-tr').show();
		$('#producto-consulta-tr').show();
		$('#componenteAlmacenamiento-consulta-tr').show();
		$('#riesgoNivelExistenciaCombustible-consulta-tr').show();
	}else{
		$('#departamento-consulta-tr').hide();
		$('#provincia-consulta-tr').hide();
		$('#distrito-consulta-tr').hide();
		$('#zonaGeografica-consulta-tr').hide();
		$('#unidadSupervisada-consulta-tr').hide();
		$('#producto-consulta-tr').hide();
		$('#componenteAlmacenamiento-consulta-tr').hide();
		$('#riesgoNivelExistenciaCombustible-consulta-tr').hide();
	}
	mostrarGridSeguimiento(codigoTipoNivelExistenciaCombustible);
}

function mostrarGridSeguimiento(codigoTipoNivelExistenciaCombustible){
	if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDepartamento){
		$('#seguimientoExistencias-grid').jqGrid('showCol', ['departamento']);
		$('#seguimientoExistencias-grid').jqGrid('hideCol', ['provincia', 'distrito', 'zonaGeografica', 'evp', 'componenteAlmacenamiento']);
		$('#sinRegistrosSeguimiento-table').hide();
		$('#seguimientoExistencias-grid-div').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorProvincia){
		$('#seguimientoExistencias-grid').jqGrid('showCol', ['departamento', 'provincia']);
		$('#seguimientoExistencias-grid').jqGrid('hideCol', ['distrito', 'zonaGeografica', 'evp', 'componenteAlmacenamiento']);
		$('#sinRegistrosSeguimiento-table').hide();
		$('#seguimientoExistencias-grid-div').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDistrito){
		$('#seguimientoExistencias-grid').jqGrid('showCol', ['departamento', 'provincia', 'distrito']);
		$('#seguimientoExistencias-grid').jqGrid('hideCol', ['zonaGeografica', 'evp', 'componenteAlmacenamiento']);
		$('#sinRegistrosSeguimiento-table').hide();
		$('#seguimientoExistencias-grid-div').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorZonaGeografica){
		$('#seguimientoExistencias-grid').jqGrid('showCol', ['zonaGeografica']);
		$('#seguimientoExistencias-grid').jqGrid('hideCol', ['departamento', 'provincia', 'distrito', 'evp', 'componenteAlmacenamiento']);
		$('#sinRegistrosSeguimiento-table').hide();
		$('#seguimientoExistencias-grid-div').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp){
		$('#seguimientoExistencias-grid').jqGrid('showCol', ['departamento', 'provincia', 'distrito', 'evp']);
		$('#seguimientoExistencias-grid').jqGrid('hideCol', ['zonaGeografica', 'componenteAlmacenamiento']);
		$('#sinRegistrosSeguimiento-table').hide();
		$('#seguimientoExistencias-grid-div').show();
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorCompartimiento){
		$('#seguimientoExistencias-grid').jqGrid('showCol', ['departamento', 'provincia', 'distrito', 'evp', 'componenteAlmacenamiento']);
		$('#seguimientoExistencias-grid').jqGrid('hideCol', ['zonaGeografica']);
		$('#sinRegistrosSeguimiento-table').hide();
		$('#seguimientoExistencias-grid-div').show();
	}else{
		$('#sinRegistrosSeguimiento-table').show();
		$('#seguimientoExistencias-grid-div').hide();
	}
}

function cargarProvinciasConfiguracion(codigoDepartamentoUbigeo, idProvincia){
	//para limpiar el combo de provincias
	var options = Osinergmin.ui.utils.optionVacia('--Seleccione--');
	$('#idProvincia').html(options);
	$('#idDistrito').html(options);
	//para llenar el combo de provincias
	if(codigoDepartamentoUbigeo != null && codigoDepartamentoUbigeo != ''){
		if(idProvincia == ''){
			Osinergmin.ui.utils.cargarCombo(urlProvincias + codigoDepartamentoUbigeo + '/true', $('#idProvincia'), '--Seleccione--', null, null, null, null, true, cargarDistritosConfiguracion, null, null);
		}else{
			Osinergmin.ui.utils.cargarCombo(urlProvincias + codigoDepartamentoUbigeo + '/true', $('#idProvincia'), '--Seleccione--', idProvincia, null, null, null, true, null, null, null);
		}
	}
}

function cargarCompartimientosConfiguracionConsulta(idProducto){
    //para limpiar el combo de compartimientos
	var options = Osinergmin.ui.utils.optionVacia('--Todos--');
	$('#gs_compartimiento').html(options);
	var idUnidadSupervisada = $('#idEntidad').val();
	//para llenar el combo de compartimientos
	if(idUnidadSupervisada != null && idUnidadSupervisada != '' && idProducto != null && idProducto != ''){
		Osinergmin.ui.utils.cargarCombo(urlCompartimientosByUnidadSupervisada + idUnidadSupervisada + '/' + idProducto +'/true', $('#gs_compartimiento'), '--Todos--', null, null, null, null, true, null, null, null);
	}	
}

function borrarCompartimientosCargadosConfiguracion(nombreProducto){
	if(nombreProducto == '' || $('#idProducto').val() == ''){
		var options = Osinergmin.ui.utils.optionVacia('--Seleccionar--');
		$('#idCompartimiento').html(options);
	}
}

function cargarCompartimientosConfiguracion(idUnidadSupervisada, idProducto, idCompartimiento, nombreComponente){
    //para limpiar el combo de compartimientos
	var options = Osinergmin.ui.utils.optionVacia('--Seleccionar--');
	$('#idCompartimiento').html(options);
	if(idUnidadSupervisada == ''){
		idUnidadSupervisada = $('#idUnidadSupervisada').val();
	}
	if(idProducto == ''){
		idProducto = $('#idProducto').val();
	}
	//para llenar el combo de compartimientos
	if(idUnidadSupervisada != null && idUnidadSupervisada != '' && idProducto != null && idProducto != ''){
		Osinergmin.ui.utils.cargarCombo(urlCompartimientosByUnidadSupervisada + idUnidadSupervisada + '/' + idProducto +'/true', $('#idCompartimiento'), "--Seleccionar--", idCompartimiento!=''?idCompartimiento:null, nombreComponente!=''?nombreComponente:null, null, null, true, null, null, null);
	}	
}

function cargarDatosUnidadSupervisadaConfiguracion(codigoOsinergminUnidadSupervisada){
	$('#idUnidadSupervisada').val('');
	$('#idProducto').val('');
	$('#nombreProducto').val('');
	$('#nombreProducto-shadow').val('');
	var options = Osinergmin.ui.utils.optionVacia('--Seleccione--');
	$('#idCompartimiento').html(options);
	$('#idCompartimiento').val('');
	if(codigoOsinergminUnidadSupervisada != ''){
		var d = new Date().getTime();
		$('#overlay_loading').css('display','');
		$.getJSON(contextPath  + '/pages/panelControlInventarioCombustibles/obtenerIdUnidadSupervisada/' + codigoOsinergminUnidadSupervisada + '?d=' + d, null, function(data,status){
			$('#overlay_loading').css('display','none');
			if(status == "success"){
				if(data.idUnidadSupervisada != '' && data.idUnidadSupervisada != null){
					$('#idUnidadSupervisada').val(data.idUnidadSupervisada);
				}else{
					mensajeGrowl("error", "No se pudo obtener los datos de la Unidad Supervisada, ingrese un C\u00f3digo Osinergmin v\u00e1lido", "");
					$('#codigoOsinergminUnidadSupervisada').addClass("error");
					$('#codigoOsinergminUnidadSupervisada').focus();
				}
			}else{
				mensajeGrowl("error", "No se pudo obtener los datos de la Unidad Supervisada", "");
				$('#codigoOsinergminUnidadSupervisada').addClass("error");
				$('#codigoOsinergminUnidadSupervisada').focus();
			}
	    });
	}
}

function cargarIdsRiesgoNivelExistenciaCombustibleMaestroConfiguracion(){
	var d = new Date().getTime();
	$('#overlay_loading').css('display','');
	$.getJSON(contextPath  + '/pages/panelControlInventarioCombustibles/listarRiesgosNivelExistenciaCombustibleBean/' + 'true' + '?d=' + d, null, function(data,status){
		$('#overlay_loading').css('display','none');
		if(status == "success"){
			$.each(data, function(idx, riesgo) {
				if(riesgo.valueCode == codigoRiesgoNivelExistenciaCombustibleAlto){
					$('#idRiesgoNivelExistencia-riesgoAlto').val(riesgo.value);
				}else if(riesgo.valueCode == codigoRiesgoNivelExistenciaCombustibleMedio){
					$('#idRiesgoNivelExistencia-riesgoMedio').val(riesgo.value);
				}else if(riesgo.valueCode == codigoRiesgoNivelExistenciaCombustibleBajo){
					$('#idRiesgoNivelExistencia-riesgoBajo').val(riesgo.value);
				}
			});
		}else{
			mensajeGrowl("error", "No se pudo obtener los tipos de Riesgos", "");
		}
    });
}

function borrarCompartimientosCargadosConsulta(nombreProducto){
	if(nombreProducto == '' || $('#idProducto-consulta').val() == ''){
		var options = Osinergmin.ui.utils.optionVacia('--Seleccionar--');
		$('#idCompartimiento-consulta').html(options);
	}
}

function cargarCompartimientosConsulta(idProducto){
    //para limpiar el combo de compartimientos
	var options = Osinergmin.ui.utils.optionVacia('--Todos--');
	$('#idCompartimiento-consulta').html(options);
	var idUnidadSupervisada = $('#idUnidadSupervisada-consulta').val();
	if(idProducto == undefined){
		idProducto = $('#idProducto-consulta').val();
	}
	//para llenar el combo de compartimientos
	if(idUnidadSupervisada != null && idUnidadSupervisada != '' && idProducto != null && idProducto != ''){
		Osinergmin.ui.utils.cargarCombo(urlCompartimientosByUnidadSupervisada + idUnidadSupervisada + '/' + idProducto +'/true', $('#idCompartimiento-consulta'), '--Todos--', null, null, null, null, true, null, null, null);
	}	
}

function cargarProvinciasConsulta(codigoDepartamentoUbigeo){
	//para determinar el texto de las opciones vacías
	var codigoTipoNivelExistenciaCombustible = $('#idTipoNivelExistenciaCombustibleMaestro-consulta option:selected').attr('codigo');
	var opcionVaciaProvincia = '';
	var opcionVaciaDistrito = '';
	if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorProvincia){
		opcionVaciaProvincia = '--Todos--';
		opcionVaciaDistrito = '--Todos--';
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDistrito){
		opcionVaciaProvincia = '--Seleccione--';
		opcionVaciaDistrito = '--Todos--';
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp){
		opcionVaciaProvincia = '--Seleccione--';
		opcionVaciaDistrito = '--Seleccione--';
	}
    //para limpiar el combo de provincias
	var optionsProvincia = Osinergmin.ui.utils.optionVacia(opcionVaciaProvincia);
	var optionsDistrito = Osinergmin.ui.utils.optionVacia(opcionVaciaDistrito);
	$('#idProvincia-consulta').html(optionsProvincia);
	$('#idDistrito-consulta').html(optionsDistrito);
	//para llenar el combo de provincias
	if(codigoDepartamentoUbigeo != null && codigoDepartamentoUbigeo != ''){
		Osinergmin.ui.utils.cargarCombo(urlProvincias + codigoDepartamentoUbigeo + '/true', $('#idProvincia-consulta'), opcionVaciaProvincia, null, null, null, null, true, cargarDistritosConsulta, null, null);
	}
}

function cargarDistritosConfiguracion(codigoProvinciaUbigeo, idDistrito){
	//para limpiar el combo de distritos
	var options = Osinergmin.ui.utils.optionVacia('--Seleccione--');
	$('#idDistrito').html(options);
	//para llenar el combo de distritos
	if(codigoProvinciaUbigeo != null && codigoProvinciaUbigeo != ''){
		Osinergmin.ui.utils.cargarCombo(urlDistritos + codigoProvinciaUbigeo + '/true', $('#idDistrito'), '--Seleccione--', idDistrito, null, null, null, true, null, null, null);
	}
}

function cargarDistritosConsulta(codigoProvinciaUbigeo){
	//para determinar el texto de las opciones vacías
	var codigoTipoNivelExistenciaCombustible = $('#idTipoNivelExistenciaCombustibleMaestro-consulta option:selected').attr('codigo');
	var opcionVaciaDistrito = '';
	if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDistrito){
		opcionVaciaDistrito = '--Todos--';
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp){
		opcionVaciaDistrito = '--Seleccione--';
	}
	//para limpiar el combo de distritos
	var options = Osinergmin.ui.utils.optionVacia(opcionVaciaDistrito);
	$('#idDistrito-consulta').html(options);
	//para llenar el combo de distritos
	if(codigoProvinciaUbigeo != null && codigoProvinciaUbigeo != ''){
		Osinergmin.ui.utils.cargarCombo(urlDistritos + codigoProvinciaUbigeo + '/true', $('#idDistrito-consulta'), opcionVaciaDistrito, null, null, null, null, true, null, null, null);
	}
}

function cambiarIdZonaGeografica(){
	$('#idZonaGeografica').val('');
	$('#ubigeosZonaGeografica-grid').jqGrid("clearGridData")
}

function buttonEditFormatter(cellvalue, options, rowObject){
	return '<a href="javascript:modificarNivelExistencia(' + options.rowId + ');"><img src="' + contextPath + '/images/icon_edit.png" title="Modificar nivel de existencia" border="0" /></a>';
	tipoTransaccionModificacion = true;
}

function buttonDeleteFormatter(cellvalue, options, rowObject){
	var estadoNivelExistencia = rowObject[5];
	if(estadoNivelExistencia == codigoEstadoActivo){
		return '<a href="javascript:confirmarAnulacionNivelExistencia(' + options.rowId + ');"><img src="' + contextPath + '/images/icon_delete.png" title="Anular nivel de existencia" border="0" /></a>';
	}else{
		return '&nbsp;';
	}
}

function semaforoFormatter(cellvalue, options, rowObject){
	var codigoRiesgoNivelExistencia = rowObject[13];
	var nombreRiesgoNivelExistencia = rowObject[14];
	var imagenSemaforo = '';
	if(codigoRiesgoNivelExistencia == codigoRiesgoNivelExistenciaCombustibleAlto){
		imagenSemaforo = '<span class="semaforoRojo" title="' + nombreRiesgoNivelExistencia + '"></span>';
	}else if(codigoRiesgoNivelExistencia == codigoRiesgoNivelExistenciaCombustibleMedio){
		imagenSemaforo = '<span class="semaforoNaranja" title="' + nombreRiesgoNivelExistencia + '"></span>';
	}else if(codigoRiesgoNivelExistencia == codigoRiesgoNivelExistenciaCombustibleBajo){
		imagenSemaforo = '<span class="semaforoAmbar" title="' + nombreRiesgoNivelExistencia + '"></span>';
	}else if(codigoRiesgoNivelExistencia == codigoNivelExistenciaCombustibleAdecuado){
		imagenSemaforo = '<span class="semaforoVerde" title="' + nombreRiesgoNivelExistencia + '"></span>';
	}
	return imagenSemaforo;
}

function configurarBotonesGrillaUbigeosZonaGeografica(modo){
	if(modo == '1'){ //modo consulta
		$('#del_ubigeosZonaGeografica-grid_top').addClass('ui-state-disabled');
        $('#ubigeosZonaGeografica-grid_iladd').addClass('ui-state-disabled');
	}else if(modo == '2'){ //modo de sólo adición pues no hay seleccionada ninguna fila
		$('#del_ubigeosZonaGeografica-grid_top').addClass('ui-state-disabled');
        $('#ubigeosZonaGeografica-grid_iladd').removeClass('ui-state-disabled');
	}else if(modo == '3'){ // modo de edición
		$('#del_ubigeosZonaGeografica-grid_top').removeClass('ui-state-disabled');
        $('#ubigeosZonaGeografica-grid_iladd').removeClass('ui-state-disabled');
	}else{
		$('#del_ubigeosZonaGeografica-grid_top').addClass('ui-state-disabled');
        $('#ubigeosZonaGeografica-grid_iladd').addClass('ui-state-disabled');
	}
}

function configurarBotonesGrillaDestinatariosEmailsRiesgoAlto(modo){
	if(modo == '1'){ //modo consulta
		$('#del_destinatariosEmails-riesgoAlto-grid_top').addClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoAlto-grid_iladd').addClass('ui-state-disabled');
	}else if(modo == '2'){ //modo de sólo adición pues no hay seleccionada ninguna fila
		$('#del_destinatariosEmails-riesgoAlto-grid_top').addClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoAlto-grid_iladd').removeClass('ui-state-disabled');
	}else if(modo == '3'){ // modo de edición
		$('#del_destinatariosEmails-riesgoAlto-grid_top').removeClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoAlto-grid_iladd').removeClass('ui-state-disabled');
	}else{
		$('#del_destinatariosEmails-riesgoAlto-grid_top').addClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoAlto-grid_iladd').addClass('ui-state-disabled');
	}
}

function configurarBotonesGrillaDestinatariosEmailsRiesgoMedio(modo){
	if(modo == '1'){ //modo consulta
		$('#del_destinatariosEmails-riesgoMedio-grid_top').addClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoMedio-grid_iladd').addClass('ui-state-disabled');
	}else if(modo == '2'){ //modo de sólo adición pues no hay seleccionada ninguna fila
		$('#del_destinatariosEmails-riesgoMedio-grid_top').addClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoMedio-grid_iladd').removeClass('ui-state-disabled');
	}else if(modo == '3'){ // modo de edición
		$('#del_destinatariosEmails-riesgoMedio-grid_top').removeClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoMedio-grid_iladd').removeClass('ui-state-disabled');
	}else{
		$('#del_destinatariosEmails-riesgoMedio-grid_top').addClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoMedio-grid_iladd').addClass('ui-state-disabled');
	}
}

function configurarBotonesGrillaDestinatariosEmailsRiesgoBajo(modo){
	if(modo == '1'){ //modo consulta
		$('#del_destinatariosEmails-riesgoBajo-grid_top').addClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoBajo-grid_iladd').addClass('ui-state-disabled');
	}else if(modo == '2'){ //modo de sólo adición pues no hay seleccionada ninguna fila
		$('#del_destinatariosEmails-riesgoBajo-grid_top').addClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoBajo-grid_iladd').removeClass('ui-state-disabled');
	}else if(modo == '3'){ // modo de edición
		$('#del_destinatariosEmails-riesgoBajo-grid_top').removeClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoBajo-grid_iladd').removeClass('ui-state-disabled');
	}else{
		$('#del_destinatariosEmails-riesgoBajo-grid_top').addClass('ui-state-disabled');
        $('#destinatariosEmails-riesgoBajo-grid_iladd').addClass('ui-state-disabled');
	}
}

function listarNivelesExistenciaCombustible(){
	//para validar que la búsqueda con el autocomplete sea correcta
	var idEntidad_text				= $('#idEntidad'),
		nombreEntidad_text			= $('#gs_entidad'),
		nombreEntidad_shadow_text	= $('#nombreEntidad-shadow'),
		idProducto_text				= $('#idProducto-configuracionConsulta'),
		nombreProducto_text			= $('#gs_producto'),
		nombreProducto_shadow_text	= $('#nombreProducto-shadow-configuracionConsulta');
    
    var nombreEntidad			= nombreEntidad_text.val(),
    	nombreEntidad_shadow	= nombreEntidad_shadow_text.val(),
    	nombreProducto			= nombreProducto_text.val(),
    	nombreProducto_shadow	= nombreProducto_shadow_text.val();
    
    if(nombreEntidad != nombreEntidad_shadow){
		if(nombreEntidad == ''){
			idEntidad_text.val('');
			nombreEntidad_text.val('');
			nombreEntidad_shadow_text.val('');
		}else{
			mensajeGrowl("warn", "La selecci\u00f3n de la Entidad no ha sido realizada correctamente, vuelva a realizar la selecci\u00f3n", "");
			idEntidad_text.val('');
			nombreEntidad_shadow_text.val('');
			nombreEntidad_text.focus();
			return;
		}
    }
    if(nombreProducto != nombreProducto_shadow){
		if(nombreProducto == ''){
			idProducto_text.val('');
			nombreProducto_text.val('');
			nombreProducto_shadow_text.val('');
		}else{
			mensajeGrowl("warn", "La selecci\u00f3n del Producto no ha sido realizada correctamente, vuelva a realizar la selecci\u00f3n", "");
			idProducto_text.val('');
			nombreProducto_shadow_text.val('');
			nombreProducto_text.focus();
			return;
		}
    }
	//para realizar la búsqueda
	$('#nivelesExistencia-grid').jqGrid('setGridParam', {
		url: contextPath + '/pages/panelControlInventarioCombustibles/listarNivelesExistenciaCombustible?' + serializarCamposBusquedaNivelesExistenciaCombustibles(),
        page: 1
    }).trigger('reloadGrid');
}

function serializarCamposBusquedaNivelesExistenciaCombustibles(){
	var idTipoNivelExistenciaCombustible = $('#gs_tipoNivelExistenciaCombustibleMaestro').val();
	var codigoTipoNivelExistenciaCombustible = $('#gs_tipoNivelExistenciaCombustibleMaestro option[value=' + idTipoNivelExistenciaCombustible + ']').attr('codigo');
	var idEntidad = $('#idEntidad').val();
	var idDepartamento = '';
	var idProvincia = '';
	var idDistrito = '';
	var idZonaGeografica = '';
	var idUnidadSupervisada = '';
	if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDepartamento){
		idDepartamento = idEntidad.substring(0, 2);
		idProvincia = '00';
		idDistrito = '00';
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorProvincia){
		idDepartamento = idEntidad.substring(0, 2);
		idProvincia = idEntidad.substring(2, 4) ;
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDistrito){
		idDepartamento = idEntidad.substring(0, 2);
		idProvincia = idEntidad.substring(2, 4) ;
		idDistrito = idEntidad.substring(4, 6) ;
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorZonaGeografica){
		idZonaGeografica = idEntidad;
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp){
		idUnidadSupervisada = idEntidad;
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorCompartimiento){
		idUnidadSupervisada = idEntidad;
	}
	var serialized = 'idTipoNivelExistenciaCombustibleMaestro=' + encodeURIComponent(idTipoNivelExistenciaCombustible)
		+ '&idDepartamento=' + encodeURIComponent(idDepartamento)
		+ '&idProvincia=' + encodeURIComponent(idProvincia)
		+ '&idDistrito=' + encodeURIComponent(idDistrito)
		+ '&idZonaGeografica=' + encodeURIComponent(idZonaGeografica)
		+ '&idUnidadSupervisada=' + encodeURIComponent(idUnidadSupervisada)
		+ '&idProducto=' + encodeURIComponent($('#idProducto-configuracionConsulta').val())
		+ '&idCompartimiento=' + encodeURIComponent($('#gs_compartimiento').val())
		+ '&estadoNivelExistenciaCombustible=' + encodeURIComponent($('#gs_estadoNivelExistenciaCombustible').val())
	return serialized;
}

function cargarGrillaUbigeosZonaGeografica(ubigeos){
	$('#ubigeosZonaGeografica-grid').jqGrid("clearGridData")
	var i = 0;
	var filaJSON = null;
    $.each(ubigeos, function(idx, ubigeo) {
    	filaJSON = {
    			idUbigeoZonaGeografica: ubigeo.idUbigeoZonaGeografica,
    			idZonaGeografica: ubigeo.idZonaGeografica,
    			idDepartamento: ubigeo.idDepartamento + '0000',
    			nombreDepartamento: ubigeo.nombreDepartamento,
    			idProvincia: ubigeo.idDepartamento + ubigeo.idProvincia + '00',
    			nombreProvincia: ubigeo.nombreProvincia,
    			idDistrito: ubigeo.idDepartamento + ubigeo.idProvincia + ubigeo.idDistrito,
    			nombreDistrito: ubigeo.nombreDistrito,
    			estadoUbigeoZonaGeografica: ubigeo.estadoUbigeoZonaGeografica
    			};
        $('#ubigeosZonaGeografica-grid').addRowData(i++, filaJSON);
    });
}

function cargarGrillaDestinatariosEmails(destinatarios, riesgo){
	var i = 0;
	var filaJSON = null;
	var grillaDestinatarios = $('#destinatariosEmails-' + riesgo + '-grid');
    $.each(destinatarios, function(idx, destinatario) {
    	filaJSON = {
    			idDestinatarioAlertaNivelExistenciaCombustible: destinatario.idDestinatarioAlertaNivelExistenciaCombustible,
    			emailDestinatarioAlertaNivelExistenciaCombustible: destinatario.emailDestinatarioAlertaNivelExistenciaCombustible,
    			idAlertaNivelExistenciaCombustible: destinatario.idAlertaNivelExistenciaCombustible,
    			estadoDestinatarioAlertaNivelExistenciaCombustible: destinatario.estadoDestinatarioAlertaNivelExistenciaCombustible
    			};
    	grillaDestinatarios.addRowData(i++, filaJSON);
    });
}

function validarGrillaUbigeosZonaGeografica(){
	var mensaje = '';
	if($('#ubigeosZonaGeografica-grid tr[editable="1"]').length > 0){
		mensaje = 'Hay filas del Listado de Ubigeos de la Zona Geogr\u00e1fica que se encuentran en modo de edici\u00f3n, s\u00edrvase primero a confirmar sus cambios o a deshacerlos para poder realizar la grabaci\u00f3n';
		return mensaje;
	}
	
	var gridData = $('#ubigeosZonaGeografica-grid').jqGrid('getRowData');
	if(gridData.length == 0){
		mensaje = 'Debe ingresar por lo menos un Ubigeo para la Zona Geogr\u00e1fica';
		return mensaje;
	}
	for (var j = 0; j < gridData.length; j++) {
    	for (var k = 0; k < gridData.length; k++){
    		if(j != k && gridData[j].idDepartamento == gridData[k].idDepartamento && gridData[j].idProvincia == gridData[k].idProvincia && gridData[j].idDistrito == gridData[k].idDistrito){
    			j++;k++;
    			mensaje = 'Se est\u00e1 repitiendo el ubigeo de la fila' + ' ' + j + ' ' + 'con el de la fila' + ' ' + k;
    			return mensaje;
    		}
    	}
    }
    return mensaje;
}

function validarGrillaDestinatariosEmails(riesgo, destinatariosRiesgoAltoObligatorio){
	var mensaje = '';
	if($('#destinatariosEmails-' + riesgo + '-grid tr[editable="1"]').length > 0){
		mensaje = 'Hay filas del Listado de Destinatarios que se encuentran en modo de edici\u00f3n, s\u00edrvase primero a confirmar sus cambios o a deshacerlos para poder realizar la grabaci\u00f3n'
		return mensaje;
	}
	
	var gridData = $('#destinatariosEmails-' + riesgo + '-grid').jqGrid('getRowData');
	if(destinatariosRiesgoAltoObligatorio && gridData.length == 0){
		mensaje = 'Debe ingresar por lo menos un Destinatario';
		return mensaje;
	}
	for (var j = 0; j < gridData.length; j++) {
    	for (var k = 0; k < gridData.length; k++){
    		if(j != k && gridData[j].emailDestinatarioAlertaNivelExistenciaCombustible == gridData[k].emailDestinatarioAlertaNivelExistenciaCombustible){
    			j++;k++;
    			mensaje = 'Se est\u00e1 repitiendo la Direcci\u00f3n de correo electr\u00f3nico de la fila' + ' ' + j + ' ' + 'con el de la fila' + ' ' + k;
    			return mensaje;
    		}
    	}
    }
    return mensaje;
}

function obtenerZonaGeograficaDesdeGrilla(){
	var zonaGeografica = {};
	zonaGeografica['idZonaGeografica'] = $('#idZonaGeografica').val();
	zonaGeografica['nombreZonaGeografica'] = $('#nombreZonaGeografica').val();
	var rowData = $('#ubigeosZonaGeografica-grid').getRowData();
	var ubigeosZonaGeografica = new Array();
	var i = 0;
	$.each(rowData, function(idx, datos) {
		var ubigeoZonaGeografica = {};
		$.each(datos, function(key, value) {
			if(key == 'idUbigeoZonaGeografica'){
				ubigeoZonaGeografica['idUbigeoZonaGeografica'] = value;
			}else if(key == 'idZonaGeografica'){
				ubigeoZonaGeografica['idZonaGeografica'] = value;
			}else if(key == 'idDepartamento'){
				ubigeoZonaGeografica['idDepartamento'] = value.substring(0, 2);
			}else if(key == 'idProvincia'){
				if(value != ''){
					ubigeoZonaGeografica['idProvincia'] = value.substring(2, 4);
				}else{
					ubigeoZonaGeografica['idProvincia'] = '00';
				}
			}else if(key == 'idDistrito'){
				if(value != ''){
					ubigeoZonaGeografica['idDistrito'] = value.substring(4, 6);			
				}else{
					ubigeoZonaGeografica['idDistrito'] = '00';
				}
				
			}else if(key == 'estadoUbigeoZonaGeografica'){
				ubigeoZonaGeografica['estadoUbigeoZonaGeografica'] = value;
			}
		});
		ubigeosZonaGeografica[i] = ubigeoZonaGeografica;
		i++;
	});
	zonaGeografica['ubigeos'] = ubigeosZonaGeografica;
    return zonaGeografica;
}

function obtenerAlerta(riesgo){
	var alerta = {};
	var envioActivoEmailsAlerta = null;
	if($('#envioActivoEmails-'+ riesgo + '-chk').is(':checked')){
		envioActivoEmailsAlerta = codigoSi;
	}else{
		envioActivoEmailsAlerta = codigoNo;
	}
	var umbralInferiorAlertaNivelExistenciaCombustible = null;
	if(riesgo == 'riesgoAlto'){
		umbralInferiorAlertaNivelExistenciaCombustible = 0;
	}else if(riesgo == 'riesgoMedio'){
		umbralInferiorAlertaNivelExistenciaCombustible = $('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto').val();
	}else if(riesgo == 'riesgoBajo'){
		umbralInferiorAlertaNivelExistenciaCombustible = $('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio').val();
	}
	alerta['idAlertaNivelExistenciaCombustible'] = $('#idAlertaNivelExistencia-' + riesgo).val();
	alerta['idNivelExistenciaCombustible'] = $('#idNivelExistenciaCombustible').val();
	alerta['idRiesgoNivelExistenciaCombustibleMaestro'] = $('#idRiesgoNivelExistencia-' + riesgo).val();
	alerta['envioActivoEmailsAlertaNivelExistenciaCombustible'] = envioActivoEmailsAlerta;
	alerta['idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro'] = $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-' + riesgo).val();
	alerta['umbralInferiorAlertaNivelExistenciaCombustible'] = umbralInferiorAlertaNivelExistenciaCombustible;
	alerta['umbralSuperiorAlertaNivelExistenciaCombustible'] = $('#umbralSuperiorAlertaNivelExistenciaCombustible-' + riesgo).val();
	alerta['asuntoEmailAlertaNivelExistenciaCombustible'] = $('#asuntoEmailAlertaNivelExistenciaCombustible-' + riesgo).val();
	alerta['cuerpoEmailAlertaNivelExistenciaCombustible'] = $('#cuerpoEmailAlertaNivelExistenciaCombustible-' + riesgo).val();
	var rowData = $('#destinatariosEmails-' + riesgo + '-grid').getRowData();
	var destinatarios = new Array();
	var i = 0;
	$.each(rowData, function(idx, datos) {
		var detinatario = {};
		$.each(datos, function(key, value) {
			if(key == 'idDestinatarioAlertaNivelExistenciaCombustible'){
				detinatario['idDestinatarioAlertaNivelExistenciaCombustible'] = value;
			}else if(key == 'idAlertaNivelExistenciaCombustible'){
				detinatario['idAlertaNivelExistenciaCombustible'] = value;
			}else if(key == 'emailDestinatarioAlertaNivelExistenciaCombustible'){
				detinatario['emailDestinatarioAlertaNivelExistenciaCombustible'] = value;
			}else if(key == 'estadoDestinatarioAlertaNivelExistenciaCombustible'){
				detinatario['estadoDestinatarioAlertaNivelExistenciaCombustible'] = value;
			}
		});
		destinatarios[i] = detinatario;
		i++;
	});
	alerta['destinatarios'] = destinatarios;
    return alerta;
}

function obtenerDatosZonaGeografica(idZonaGeografica){
	if(idZonaGeografica != '' && idZonaGeografica != undefined){
		$('#overlay_loading').css('display','');
		var d = new Date().getTime();
		$.getJSON(contextPath + '/pages/panelControlInventarioCombustibles/obtenerZonaGeografica/' + idZonaGeografica + '?d=' + d, null, function(data,status){
			$('#overlay_loading').css('display','none');
			if(status == "success"){
				if(data.idZonaGeografica != undefined && data.idZonaGeografica != null){
					cargarGrillaUbigeosZonaGeografica(data.ubigeos)
				}else{
					mensajeGrowl(3, "No se pudo obtener los datos de la ZonaGeografica", "");
				}
			}else{
				mensajeGrowl(3, "Ocurrió un error inesperado", "");
			}
		});
	}
}

function cargarDatosUnidadSupervisadaConsulta(codigoOsinergminUnidadSupervisada){
	$('#idUnidadSupervisada-consulta').val('');
	$('#idProducto-consulta').val('');
	$('#nombreProducto-consulta').val('');
	$('#nombreProducto-shadow-consulta').val('');
	var options = Osinergmin.ui.utils.optionVacia('--Seleccione--');
	$('#idCompartimiento-consulta').html(options);
	$('#idCompartimiento-consulta').val('');
	if(codigoOsinergminUnidadSupervisada != ''){
		var codigoTipoNivelExistenciaCombustible = $('#idTipoNivelExistenciaCombustibleMaestro-consulta option[value=' + $('#idTipoNivelExistenciaCombustibleMaestro-consulta').val() + ']').attr('codigo');
		var d = new Date().getTime();
		$('#overlay_loading').css('display','');
		$.getJSON(contextPath  + '/pages/panelControlInventarioCombustibles/obtenerIdUnidadSupervisada/' + codigoOsinergminUnidadSupervisada + '?d=' + d, null, function(data,status){
			$('#overlay_loading').css('display','none');
			if(status == "success"){
				if(data.idUnidadSupervisada != '' && data.idUnidadSupervisada != null){
					$('#idUnidadSupervisada-consulta').val(data.idUnidadSupervisada);
				}
			}else{
				mensajeGrowl("error", "No se pudo obtener los datos de la Unidad Supervisada", "");
			}
	    });
	}
}

function marcarDesmarcarEnvioActivoEmails(envioActivoEmails, riesgo) {
	var envioActivoEmailsChck = $('#envioActivoEmails-' + riesgo + '-chk')
	if(envioActivoEmails == codigoSi){
		envioActivoEmailsChck.prop('checked', true);
	}else{
		envioActivoEmailsChck.prop('checked', false);
	}
}

function modificarNivelExistencia(idNivelExistenciaCombustible){
	configurarModalRegistroNivelExistenciaCombustible('2');
	$('#overlay_loading').css('display','');
	var d = new Date().getTime();
	$.getJSON(contextPath + '/pages/panelControlInventarioCombustibles/obtenerNivelExistenciaCombustible/' + idNivelExistenciaCombustible + '?d=' + d, null, function(data,status){
		$('#overlay_loading').css('display','none');
		if(status == "success"){
			if(data.idNivelExistenciaCombustible != undefined && data.idNivelExistenciaCombustible != null){
				$('#idTipoNivelExistenciaCombustibleMaestro').val(data.idTipoNivelExistenciaCombustibleMaestro);
				mostrarCamposConfiguracion(data.idTipoNivelExistenciaCombustibleMaestro);
				$('#idNivelExistenciaCombustible').val(idNivelExistenciaCombustible);
				var idDepartamento = data.idDepartamento;
				if(idDepartamento != ''){
					var codigoDepartamento = idDepartamento + '0000';
					$('#idDepartamento').val(codigoDepartamento);
					var idProvincia = data.idProvincia;
					if(idProvincia != '' && idProvincia != '00'){
						var codigoProvincia = idDepartamento + idProvincia + '00';
						cargarProvinciasConfiguracion(codigoDepartamento, codigoProvincia);
						var idDistrito = data.idDistrito;
						if(idDistrito != '' && idDistrito != '00'){
							cargarDistritosConfiguracion(codigoProvincia, idDepartamento + idProvincia + idDistrito);
						}
					}
				}
				$('#idZonaGeografica').val(data.idZonaGeografica);
				$('#nombreZonaGeografica').val(data.nombreZonaGeografica);
				$('#nombreZonaGeografica-shadow').val(data.nombreZonaGeografica);
				if(data.idZonaGeografica != undefined && data.idZonaGeografica != null){
					cargarGrillaUbigeosZonaGeografica(data.zonaGeografica.ubigeos);
				}
				$('#codigoOsinergminUnidadSupervisada').val(data.codigoOsinergminUnidadSupervisada);
				var idUnidadSupervisada = data.idUnidadSupervisada;
				$('#idUnidadSupervisada').val(idUnidadSupervisada);
				$('#idProducto').val(data.idProducto);
				$('#nombreProducto').val(data.nombreProducto);
				$('#nombreProducto-shadow').val(data.nombreProducto);
				if(idUnidadSupervisada != null && idUnidadSupervisada != ''){
					cargarCompartimientosConfiguracion(idUnidadSupervisada, data.idProducto, data.idCompartimiento, data.nombreComponenteAlmacenamiento);
				}
				$('#idCompartimiento').val(data.idCompartimiento);
				$('#idTipoUmbralAlertasNivelExistenciaCombustibleMaestro').val(data.idTipoUmbralAlertasNivelExistenciaCombustibleMaestro);
				Osinergmin.ui.utils.cargarCombo(urlTiposUmbralAlertasNivelExistenciaCombustible + 'true', $('#idTipoUmbralAlertasNivelExistenciaCombustibleMaestro'), '--Seleccione--', data.idTipoUmbralAlertasNivelExistenciaCombustibleMaestro, data.nombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro, null, null, true, null, null, null);
				$('#estadoNivelExistenciaCombustible').val(data.estadoNivelExistenciaCombustible);
				var alertaRiesgoAlto = data.alertaRiesgoAlto;
				if(alertaRiesgoAlto != null && alertaRiesgoAlto != ''){
					marcarDesmarcarEnvioActivoEmails(alertaRiesgoAlto.envioActivoEmailsAlertaNivelExistenciaCombustible, "riesgoAlto");
					$('#idAlertaNivelExistencia-riesgoAlto').val(alertaRiesgoAlto.idAlertaNivelExistenciaCombustible);
					$('#idRiesgoNivelExistencia-riesgoAlto').val(alertaRiesgoAlto.idRiesgoNivelExistenciaCombustibleMaestro);
					$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto').val(alertaRiesgoAlto.umbralSuperiorAlertaNivelExistenciaCombustible);
					$('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoAlto').val(alertaRiesgoAlto.idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro);
					Osinergmin.ui.utils.cargarCombo(urlFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustible + 'true', $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoAlto'), '--Seleccione--', alertaRiesgoAlto.idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro, alertaRiesgoAlto.nombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro, null, null, true, null, null, null);
					$('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoAlto').val(alertaRiesgoAlto.asuntoEmailAlertaNivelExistenciaCombustible);
					$('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoAlto').val(alertaRiesgoAlto.cuerpoEmailAlertaNivelExistenciaCombustible);
					cargarGrillaDestinatariosEmails(alertaRiesgoAlto.destinatarios, "riesgoAlto");
				}
				var alertaRiesgoMedio = data.alertaRiesgoMedio;
				if(alertaRiesgoMedio != null && alertaRiesgoMedio != ''){
					marcarDesmarcarEnvioActivoEmails(alertaRiesgoMedio.envioActivoEmailsAlertaNivelExistenciaCombustible, "riesgoMedio");
					$('#idAlertaNivelExistencia-riesgoMedio').val(alertaRiesgoMedio.idAlertaNivelExistenciaCombustible);
					$('#idRiesgoNivelExistencia-riesgoMedio').val(alertaRiesgoMedio.idRiesgoNivelExistenciaCombustibleMaestro);
					$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio').val(alertaRiesgoMedio.umbralSuperiorAlertaNivelExistenciaCombustible);
					$('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoMedio').val(alertaRiesgoMedio.idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro);
					Osinergmin.ui.utils.cargarCombo(urlFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustible + 'true', $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoMedio'), '--Seleccione--', alertaRiesgoMedio.idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro, alertaRiesgoMedio.nombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro, null, null, true, null, null, null);
				   $('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoMedio').val(alertaRiesgoMedio.asuntoEmailAlertaNivelExistenciaCombustible);
					$('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoMedio').val(alertaRiesgoMedio.cuerpoEmailAlertaNivelExistenciaCombustible);
					cargarGrillaDestinatariosEmails(alertaRiesgoMedio.destinatarios, "riesgoMedio");
				}
				var alertaRiesgoBajo = data.alertaRiesgoBajo;
				if(alertaRiesgoBajo != null && alertaRiesgoBajo != ''){
					marcarDesmarcarEnvioActivoEmails(alertaRiesgoBajo.envioActivoEmailsAlertaNivelExistenciaCombustible, "riesgoBajo");
					$('#idAlertaNivelExistencia-riesgoBajo').val(alertaRiesgoBajo.idAlertaNivelExistenciaCombustible);
					$('#idRiesgoNivelExistencia-riesgoBajo').val(alertaRiesgoBajo.idRiesgoNivelExistenciaCombustibleMaestro);
					$('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo').val(alertaRiesgoBajo.umbralSuperiorAlertaNivelExistenciaCombustible);
					$('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoBajo').val(alertaRiesgoBajo.idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro);
					Osinergmin.ui.utils.cargarCombo(urlFrecuenciasEnvioEmailsAlertaNivelExistenciaCombustible + 'true', $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoBajo'), '--Seleccione--', alertaRiesgoBajo.idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro, alertaRiesgoBajo.nombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro, null, null, true, null, null, null);
					$('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoBajo').val(alertaRiesgoBajo.asuntoEmailAlertaNivelExistenciaCombustible);
					$('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoBajo').val(alertaRiesgoBajo.cuerpoEmailAlertaNivelExistenciaCombustible);
					cargarGrillaDestinatariosEmails(alertaRiesgoBajo.destinatarios, "riesgoBajo");
				}
				
				$('#mantenimientoNivelExistencia-dialog-form').dialog('option', 'title', 'Modificación de la configuración del Nivel de existencia');
				$('#mantenimientoNivelExistencia-dialog-form').dialog('open');
			}else{
				mensajeGrowl(3, "No se pudo obtener los datos de la configuraci&oacute;n de Nivel de existencia", "");
			}
		}else{
			mensajeGrowl(3, "Ocurrió un error inesperado", "");
		}
	});
}

function validarNivelExistenciaCombustible() {
	
	var idNivelExistenciaCombustible_text													= $('#idNivelExistenciaCombustible'),
		idTipoNivelExistenciaCombustibleMaestro_select										= $('#idTipoNivelExistenciaCombustibleMaestro'),
		idDepartamento_select																= $('#idDepartamento'),
		idProvincia_select																	= $('#idProvincia'),
		idDistrito_select																	= $('#idDistrito'),
		idZonaGeografica_text																= $('#idZonaGeografica'),
		nombreZonaGeografica_text															= $('#nombreZonaGeografica'),
		nombreZonaGeografica_shadow_text													= $('#nombreZonaGeografica-shadow'),
		codigoOsinergminUnidadSupervisada_text												= $('#codigoOsinergminUnidadSupervisada'),
		idUnidadSupervisada_text															= $('#idUnidadSupervisada'),
		idProducto_text										    							= $('#idProducto'),
		nombreProducto_text																	= $('#nombreProducto'),
		nombreProducto_shadow_text															= $('#nombreProducto-shadow'),
		idCompartimiento_select																= $('#idCompartimiento'),
		idTipoUmbralAlertasNivelExistenciaCombustibleMaestro_select							= $('#idTipoUmbralAlertasNivelExistenciaCombustibleMaestro'),
		estadoNivelExistenciaCombustible_select												= $('#estadoNivelExistenciaCombustible'),
		umbralSuperiorAlertaNivelExistenciaCombustible_riesgoAlto_text						= $('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto'),
		idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoAlto_select	= $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoAlto'),
		asuntoEmailAlertaNivelExistenciaCombustible_riesgoAlto_text							= $('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoAlto'),
		cuerpoEmailAlertaNivelExistenciaCombustible_riesgoAlto_text							= $('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoAlto'),
		umbralSuperiorAlertaNivelExistenciaCombustible_riesgoMedio_text						= $('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio'),
		idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoMedio_select	= $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoMedio'),
		asuntoEmailAlertaNivelExistenciaCombustible_riesgoMedio_text						= $('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoMedio'),
		cuerpoEmailAlertaNivelExistenciaCombustible_riesgoMedio_text						= $('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoMedio'),
		umbralSuperiorAlertaNivelExistenciaCombustible_riesgoBajo_text						= $('#umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo'),
		idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoBajo_select	= $('#idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoBajo')
		asuntoEmailAlertaNivelExistenciaCombustible_riesgoBajo_text							= $('#asuntoEmailAlertaNivelExistenciaCombustible-riesgoBajo'),
		cuerpoEmailAlertaNivelExistenciaCombustible_riesgoBajo_text							= $('#cuerpoEmailAlertaNivelExistenciaCombustible-riesgoBajo')
    	
    var idNivelExistenciaCombustible	 												= idNivelExistenciaCombustible_text.val(),
    	idTipoNivelExistenciaCombustibleMaestro											= idTipoNivelExistenciaCombustibleMaestro_select.val(),
    	idDepartamento																	= idDepartamento_select.val(),
    	idProvincia																		= idProvincia_select.val(),
    	idDistrito																		= idDistrito_select.val(),
    	idZonaGeografica																= idZonaGeografica_text.val(),
    	nombreZonaGeografica															= nombreZonaGeografica_text.val(),
    	nombreZonaGeografica_shadow														= nombreZonaGeografica_shadow_text.val(),
    	codigoOsinergminUnidadSupervisada												= codigoOsinergminUnidadSupervisada_text.val(),
    	idUnidadSupervisada																= idUnidadSupervisada_text.val(),
    	idProducto									    								= idProducto_text.val(),
    	nombreProducto								    								= nombreProducto_text.val(),
    	nombreProducto_shadow															= nombreProducto_shadow_text.val(),
    	idCompartimiento																= idCompartimiento_select.val(),
    	idTipoUmbralAlertasNivelExistenciaCombustibleMaestro							= idTipoUmbralAlertasNivelExistenciaCombustibleMaestro_select.val(),
    	estadoNivelExistenciaCombustible												= estadoNivelExistenciaCombustible_select.val(),
    	umbralSuperiorAlertaNivelExistenciaCombustible_riesgoAlto						= umbralSuperiorAlertaNivelExistenciaCombustible_riesgoAlto_text.val(),
    	idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoAlto		= idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoAlto_select.val(),
    	asuntoEmailAlertaNivelExistenciaCombustible_riesgoAlto							= asuntoEmailAlertaNivelExistenciaCombustible_riesgoAlto_text.val(),
    	cuerpoEmailAlertaNivelExistenciaCombustible_riesgoAlto							= cuerpoEmailAlertaNivelExistenciaCombustible_riesgoAlto_text.val(),
    	umbralSuperiorAlertaNivelExistenciaCombustible_riesgoMedio						= umbralSuperiorAlertaNivelExistenciaCombustible_riesgoMedio_text.val(),
    	idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoMedio		= idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoMedio_select.val(),
    	asuntoEmailAlertaNivelExistenciaCombustible_riesgoMedio							= asuntoEmailAlertaNivelExistenciaCombustible_riesgoMedio_text.val(),
    	cuerpoEmailAlertaNivelExistenciaCombustible_riesgoMedio							= cuerpoEmailAlertaNivelExistenciaCombustible_riesgoMedio_text.val(),
    	umbralSuperiorAlertaNivelExistenciaCombustible_riesgoBajo						= umbralSuperiorAlertaNivelExistenciaCombustible_riesgoBajo_text.val(),
    	idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoBajo		= idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoBajo_select.val();
		asuntoEmailAlertaNivelExistenciaCombustible_riesgoBajo							= asuntoEmailAlertaNivelExistenciaCombustible_riesgoBajo_text.val(),
		cuerpoEmailAlertaNivelExistenciaCombustible_riesgoBajo							= cuerpoEmailAlertaNivelExistenciaCombustible_riesgoBajo_text.val()

	removerClaseErrorCampos();	
		
	if(tipoTransaccionModificacion && idNivelExistenciaCombustible == ''){
		mensajeGrowl("error", "Debe ingresar un valor para el campo Nivel Existencia", "");
     	idNivelExistenciaCombustible_text.focus();
     	return false;
    }
		
	var mensajeValidacion = '';
	var datosValidos = true;
	var codigoTipoNivelExistenciaCombustible = '';
	if(idTipoNivelExistenciaCombustibleMaestro == ''){
    	idTipoNivelExistenciaCombustibleMaestro_select.addClass("error");
    	idTipoNivelExistenciaCombustibleMaestro_select.focus();
    	datosValidos = false;
    }else{
    	codigoTipoNivelExistenciaCombustible = $('#idTipoNivelExistenciaCombustibleMaestro option[value=' + idTipoNivelExistenciaCombustibleMaestro + ']').attr('codigo');
        if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDepartamento){
        	if(!$('#aplicaParaTodosDepartamentos-chk').is(':checked') && idDepartamento == ''){
        		mensajeValidacion += 'Debe seleccionar el Departamento.<br />';
        		idDepartamento_select.addClass("error");
        		datosValidos = false;
        	}
    	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorProvincia){
    		if(idDepartamento == ''){
    			mensajeValidacion += 'Debe seleccionar el Departamento.<br />';
    			idDepartamento_select.addClass("error");
        		datosValidos = false;
			}
    		if(!$('#aplicaParaTodasProvincias-chk').is(':checked') && idProvincia == ''){
    			mensajeValidacion += 'Debe seleccionar la provincia.<br />';
    			idProvincia_select.addClass("error");
        		datosValidos = false;
        	}
    	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDistrito){
    		if(idDepartamento == ''){
    			mensajeValidacion += 'Debe seleccionar el Departamento.<br />';
    			idDepartamento_select.addClass("error");
        		datosValidos = false;
			}
    		if(idProvincia == ''){
    			mensajeValidacion += 'Debe seleccionar la Provincia.<br />';
    			idProvincia_select.addClass("error");
        		datosValidos = false;
			}
    		if(!$('#aplicaParaTodosDistritos-chk').is(':checked') && idDistrito == ''){
    			mensajeValidacion += 'Debe seleccionar el Distrito.<br />';
    			idDistrito_select.addClass("error");
        		datosValidos = false;
        	}
    	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorZonaGeografica){
    		if(nombreZonaGeografica == ''){
				mensajeValidacion += 'Debe seleccionar o ingresar la Zona Geogr\u00e1fica.<br />';
				idZonaGeografica_text.val('');
				nombreZonaGeografica_shadow_text.val('');
				nombreZonaGeografica_text.addClass("error");
				datosValidos = false;
			}else{
				if(idZonaGeografica != '' && nombreZonaGeografica != nombreZonaGeografica_shadow){
					mensajeValidacion += 'La selecci\u00f3n de la Zona Geogr\u00e1fica no ha sido realizada correctamente, vuelva a realizar la selecci\u00f3n o ingrese nuevamente el nombre para la nueva Zona.<br />';
					idZonaGeografica_text.val('');
					nombreZonaGeografica_shadow_text.val('');
					nombreZonaGeografica_text.addClass("error");
					datosValidos = false;
	    		}
			}
    		var mensajeValidacionGrillaUbigeosZonaGeografica = validarGrillaUbigeosZonaGeografica();
    		if(mensajeValidacionGrillaUbigeosZonaGeografica != ''){
    			mensajeValidacion += mensajeValidacionGrillaUbigeosZonaGeografica;
    			mensajeGrowl("error", mensajeValidacion, "");
    			return;
    		}
    	}else if(!$('#aplicaParaTodasUnidadesSupervisadas-chk').is(':checked') && codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp){
			if(codigoOsinergminUnidadSupervisada == ''){
				mensajeValidacion += 'Debe ingresar el C\u00f3digo Osinergmin.<br />';
				codigoOsinergminUnidadSupervisada_text.addClass("error");
				datosValidos = false;
			}else{
				if(idUnidadSupervisada == ''){
					mensajeValidacion += 'El C\u00f3digo Osinergmin ingresado no es v\u00e1lido.<br />';
					codigoOsinergminUnidadSupervisada_text.addClass("error");
					datosValidos = false;
				}
			}
    	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorCompartimiento){
			if(codigoOsinergminUnidadSupervisada == ''){
				mensajeValidacion += 'Debe ingresar el C\u00f3digo Osinergmin.<br />';
				codigoOsinergminUnidadSupervisada_text.addClass("error");
				datosValidos = false;
			}else{
				if(idUnidadSupervisada == ''){
					mensajeValidacion += 'El C\u00f3digo Osinergmin ingresado no es v\u00e1lido.<br />';
					codigoOsinergminUnidadSupervisada_text.addClass("error");
					datosValidos = false;
				}
			}
    	}
    }
	
	if(!$('#aplicaParaTodosProductos-chk').is(':checked')){
		if(nombreProducto == ''){
			mensajeValidacion += 'Debe seleccionar el Producto.<br />';
			idProducto_text.val('');
			nombreProducto_shadow_text.val('');
			nombreProducto_text.addClass("error");
			datosValidos = false;
		}else{
			if(idProducto != ''){
    			if(nombreProducto != nombreProducto_shadow){
					mensajeValidacion += 'La selecci\u00f3n del Producto no ha sido realizada correctamente, vuelva a realizar la selecci\u00f3n.<br />';
					idProducto_text.val('');
					nombreProducto_shadow_text.val('');
					nombreProducto_text.addClass("error");
					datosValidos = false;
				}
    		}else{
				nombreProducto_shadow_text.val('');
				nombreProducto_text.addClass("error");
    			mensajeValidacion += 'La selecci\u00f3n del Producto no ha sido realizada correctamente, vuelva a realizar la selecci\u00f3n.<br />';
    			datosValidos = false;
    		}
		}
	}
	
	if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorCompartimiento && !$('#aplicaParaTodosCompartimientos-chk').is(':checked') && idCompartimiento == ''){
		mensajeValidacion += 'Debe seleccionar el Compartimiento.<br />';
		idCompartimiento_select.addClass("error")
		datosValidos = false;
	}
	
	if(idTipoUmbralAlertasNivelExistenciaCombustibleMaestro == ''){
		mensajeValidacion += 'Debe seleccionar el Tipo de l\u00edmite.<br />';
		idTipoUmbralAlertasNivelExistenciaCombustibleMaestro_select.addClass("error");
		datosValidos = false;
	}
	
	if(estadoNivelExistenciaCombustible == ''){
		mensajeValidacion += 'Debe seleccionar el Estado.<br />';
		estadoNivelExistenciaCombustible_select.addClass("error");
		datosValidos = false;
	}
	
	var alertaRiesgoAltoValida = true;
	var destinatariosRiesgoAltoObligatorio = false;
	if(umbralSuperiorAlertaNivelExistenciaCombustible_riesgoAlto == ''){
		mensajeValidacion += 'Debe ingresar el Umbral para el riesgo alto.<br />';
		umbralSuperiorAlertaNivelExistenciaCombustible_riesgoAlto_text.addClass("error");
		datosValidos = false;
		alertaRiesgoAltoValida = false;
	}
	if(idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoAlto == ''){
		mensajeValidacion += 'Debe seleccionar la Frecuencia de env\u00edo para el riesgo alto.<br />';
		idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoAlto_select.addClass("error");
		datosValidos = false;
		alertaRiesgoAltoValida = false;
	}
	if($('#envioActivoEmails-riesgoAlto-chk').is(':checked')){
		if(asuntoEmailAlertaNivelExistenciaCombustible_riesgoAlto == ''){
			mensajeValidacion += 'Debe ingresar el Asunto del correo para el riesgo alto.<br />';
			asuntoEmailAlertaNivelExistenciaCombustible_riesgoAlto_text.addClass("error");
			datosValidos = false;
			alertaRiesgoAltoValida = false;
		}
		if(cuerpoEmailAlertaNivelExistenciaCombustible_riesgoAlto == ''){
			mensajeValidacion += 'Debe ingresar el Cuerpo del correo para el riesgo alto.<br />';
			cuerpoEmailAlertaNivelExistenciaCombustible_riesgoAlto_text.addClass("error");
			datosValidos = false;
			alertaRiesgoAltoValida = false;
		}
		destinatariosRiesgoAltoObligatorio = true;
	}
	
	var mensajeValidacionGrilla = validarGrillaDestinatariosEmails('riesgoAlto', destinatariosRiesgoAltoObligatorio);
	if(mensajeValidacionGrilla != ''){
		mensajeValidacion += mensajeValidacionGrilla;
		alertaRiesgoAltoValida = false;
	}
	if(!alertaRiesgoAltoValida){
		mensajeGrowl("error", mensajeValidacion, "");
		$('#tabsRiesgos').tabs('option', 'active', 0);
		return;
	}
	
	var alertaRiesgoMedioValida = true;
	var destinatariosRiesgoMedioObligatorio = false;
	if(umbralSuperiorAlertaNivelExistenciaCombustible_riesgoMedio == ''){
		mensajeValidacion += 'Debe ingresar el Umbral para el riesgo medio.<br />';
		umbralSuperiorAlertaNivelExistenciaCombustible_riesgoMedio_text.addClass("error");
		datosValidos = false;
		alertaRiesgoMedioValida = false;
	}
	if(idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoMedio == ''){
		mensajeValidacion += 'Debe seleccionar la Frecuencia de env\u00edo para el riesgo medio.<br />';
		idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoMedio_select.addClass("error");
		datosValidos = false;
		alertaRiesgoMedioValida = false;
	}
	if($('#envioActivoEmails-riesgoMedio-chk').is(':checked')){
		if(asuntoEmailAlertaNivelExistenciaCombustible_riesgoMedio == ''){
			mensajeValidacion += 'Debe ingresar el Asunto del correo para el riesgo medio.<br />';
			asuntoEmailAlertaNivelExistenciaCombustible_riesgoMedio_text.addClass("error");
			datosValidos = false;
			alertaRiesgoMedioValida = false;
		}
		if(cuerpoEmailAlertaNivelExistenciaCombustible_riesgoMedio == ''){
			mensajeValidacion += 'Debe ngresar el Cuerpo del correo para el riesgo medio.<br />';
			cuerpoEmailAlertaNivelExistenciaCombustible_riesgoMedio_text.addClass("error");
			datosValidos = false;
			alertaRiesgoMedioValida = false;
		}
		destinatariosRiesgoMedioObligatorio = true;
	}
	mensajeValidacionGrilla = validarGrillaDestinatariosEmails('riesgoMedio', destinatariosRiesgoMedioObligatorio);
	if(mensajeValidacionGrilla != ''){
		mensajeValidacion += mensajeValidacionGrilla;
		alertaRiesgoMedioValida = false;
	}
	if(!alertaRiesgoMedioValida){
		mensajeGrowl("error", mensajeValidacion, "");
		$('#tabsRiesgos').tabs('option', 'active', 1);
		return;
	}
	
	var alertaRiesgoBajoValida = true;
	var destinatariosRiesgoBajoObligatorio = false;
	if(umbralSuperiorAlertaNivelExistenciaCombustible_riesgoBajo == ''){
		mensajeValidacion += 'Debe ingresar el Umbral para el riesgo bajo.<br />';
		umbralSuperiorAlertaNivelExistenciaCombustible_riesgoBajo_text.addClass("error");
		datosValidos = false;
		alertaRiesgoBajoValida = false;
	}
	if(idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoBajo == ''){
		mensajeValidacion += 'Debe seleccionar la Frecuencia de env\u00edo para el riesgo bajo.<br />';
		idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro_riesgoBajo_select.addClass("error");
		datosValidos = false
		alertaRiesgoBajoValida = false;
	}
	if($('#envioActivoEmails-riesgoBajo-chk').is(':checked')){
		if(asuntoEmailAlertaNivelExistenciaCombustible_riesgoBajo == ''){
			mensajeValidacion += 'Debe ingresar el Asunto del correo para el riesgo bajo.<br />';
			asuntoEmailAlertaNivelExistenciaCombustible_riesgoBajo_text.addClass("error");
			datosValidos = false;
			alertaRiesgoBajoValida = false;
		}
		if(cuerpoEmailAlertaNivelExistenciaCombustible_riesgoBajo == ''){
			mensajeValidacion += 'Debe ingresar el Cuerpo del correo para el riesgo bajo';
			cuerpoEmailAlertaNivelExistenciaCombustible_riesgoBajo_text.addClass("error");
			datosValidos = false;
			alertaRiesgoBajoValida = false;
		}
		destinatariosRiesgoBajoObligatorio = true;
	}
	mensajeValidacionGrilla = validarGrillaDestinatariosEmails('riesgoBajo', destinatariosRiesgoBajoObligatorio);
	if(mensajeValidacionGrilla != ''){
		mensajeValidacion += mensajeValidacionGrilla;
		alertaRiesgoBajoValida = false;
	}
	if(!alertaRiesgoBajoValida){
		mensajeGrowl("error", mensajeValidacion, "");
		$('#tabsRiesgos').tabs('option', 'active', 2);
		return;
	}
	
	if(idDepartamento != ''){
		idDepartamento = idDepartamento.substring(0, 2);
	}
	if(idProvincia != ''){
		idProvincia = idProvincia.substring(2, 4);
	}
	if(idDistrito != ''){
		idDistrito = idDistrito.substring(4, 6);
	}
    if(datosValidos){
		nivelExistenciaCombustible = {};
		nivelExistenciaCombustible['idNivelExistenciaCombustible'] = idNivelExistenciaCombustible;
		nivelExistenciaCombustible['idTipoNivelExistenciaCombustibleMaestro'] = idTipoNivelExistenciaCombustibleMaestro;
		nivelExistenciaCombustible['codigoTipoNivelExistenciaCombustibleMaestro'] = codigoTipoNivelExistenciaCombustible;
		nivelExistenciaCombustible['idDepartamento'] = idDepartamento;
		nivelExistenciaCombustible['idProvincia'] = idProvincia;
		nivelExistenciaCombustible['idDistrito'] = idDistrito;
		nivelExistenciaCombustible['idZonaGeografica'] = idZonaGeografica;
		nivelExistenciaCombustible['idUnidadSupervisada'] = idUnidadSupervisada;
		nivelExistenciaCombustible['idProducto'] = idProducto;
		nivelExistenciaCombustible['idCompartimiento'] = idCompartimiento;  
		nivelExistenciaCombustible['idTipoUmbralAlertasNivelExistenciaCombustibleMaestro'] = idTipoUmbralAlertasNivelExistenciaCombustibleMaestro;
		nivelExistenciaCombustible['estadoNivelExistenciaCombustible'] = estadoNivelExistenciaCombustible;
		if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorZonaGeografica){
			nivelExistenciaCombustible['zonaGeografica'] = obtenerZonaGeograficaDesdeGrilla();
		}
		nivelExistenciaCombustible['alertaRiesgoAlto'] = obtenerAlerta('riesgoAlto');
		nivelExistenciaCombustible['alertaRiesgoMedio'] = obtenerAlerta('riesgoMedio');
		nivelExistenciaCombustible['alertaRiesgoBajo'] = obtenerAlerta('riesgoBajo');
    	confirmer.open('¿Est&aacute; seguro de realizar el registro de la configuraci&oacute;n del Nivel de existencia?', "grabarNivelExistencia()");
    }else{
    	mensajeGrowl("error", mensajeValidacion, "");
    }
}

function grabarNivelExistencia(){
	$('#overlay_loading').css('display','');
    $.postJSON(contextPath + '/pages/panelControlInventarioCombustibles/registrarNivelExistencia', 
    		nivelExistenciaCombustible,
			function(data){
				$('#overlay_loading').css('display','none');
				if(data.error == undefined){
					if(data.idNivelExistenciaCombustible != undefined && data.idNivelExistenciaCombustible != null && data.idNivelExistenciaCombustible != ''){
						mensajeGrowl("success", "La configuraci&oacute;n del nivel de existencia fue registrada satisfactoriamente", "");
						$("#mantenimientoNivelExistencia-dialog-form").dialog("close");
						listarNivelesExistenciaCombustible();
					}
				}else{
					mensajeGrowl("error", data.error, "");
				}
			},
			function(error){
				$('#overlay_loading').css('display','none');
				mensajeGrowl("error", "El registro de la configuraci&oacute;n de niveles de existencia no fue satisfactorio.", "");
			}
	);
   nivelExistenciaCombustible = null;
}

function confirmarAnulacionNivelExistencia(idNivelExistenciaCombustible){
	$('#idNivelExistenciaCombustible').val(idNivelExistenciaCombustible);
	confirmer.open('¿Est&aacute; seguro de anular la configuraci&oacute;n del Nivel de existencia?', "anularNivelExistencia()");
}

function anularNivelExistencia(){
	$('#overlay_loading').css('display','');
	nivelExistenciaCombustible = {};
    nivelExistenciaCombustible['idNivelExistenciaCombustible'] = $('#idNivelExistenciaCombustible').val();
	$.postJSON(contextPath + '/pages/panelControlInventarioCombustibles/anularNivelExistencia',
		nivelExistenciaCombustible,
		function(data){
			//sucede si la transacción finaliza su flujo (arroja el código del registro involucrado o en su defecto un mensaje de error)
			$('#overlay_loading').css('display','none');
			if(data.error == undefined){
				if(data.idNivelExistenciaCombustible != undefined && data.idNivelExistenciaCombustible != null && data.idNivelExistenciaCombustible != ''){
					mensajeGrowl("success", "La configuraci&oacute;n del Nivel de existencia fue anulada satisfactoriamente", "");
					listarNivelesExistenciaCombustible();
				}
			}else{
				mensajeGrowl("error", data.error, "");
			}
		},
		function(error){
			//sucede si el error se produce antes de llegar al servidor
			$('#overlay_loading').css('display','none');
			mensajeGrowl("error", "La anulaci&oacute;n de la configuraci&oacute;n del Nivel de existencia no fue satisfactoria", "");
		}
	);
	$('#idNivelExistenciaCombustible').val('');
}

function cargarGraficoExistenciasProducto(nivelesExistencia) {
	$('#seguimientoExistencias-graficos-div').html('');
    var idTipoNivelExistenciaCombustibleMaestro = $('#idTipoNivelExistenciaCombustibleMaestro-consulta').val();
	var codigoTipoNivelExistenciaCombustible = $('#idTipoNivelExistenciaCombustibleMaestro-consulta option[value=' + idTipoNivelExistenciaCombustibleMaestro + ']').attr('codigo');
	var idProducto = $('#idProducto-consulta').val();
	var producto = $('#idProducto-consulta option[value=' + idProducto + ']').text();
	var colorProducto =  $('#colorProducto-consulta').val();
	if(colorProducto == '' || colorProducto == undefined){
		colorProducto = colorPorDefectoProducto;
	}
    //Para obtener los datos desde la grilla de seguimiento
	var grafigoExistenciasProductoHtml = '';
	var porcentajeCapacidadOcupada = null;
	var colorRiesgo = null;
	var codigoRiesgoNivelExistencia = null;
	//para establecer el número de columnas
	var numeroColumnasTotal = nivelesExistencia.length;
	var numeroColumnas = 5;
	var i = 0;
	var j = 0;
	grafigoExistenciasProductoHtml = '<tr>'
	grafigoExistenciasProductoHtml += '<td style="font-weight: bold; font-size:16px;">' + producto + '</td>';
	grafigoExistenciasProductoHtml += '</tr>'
	grafigoExistenciasProductoHtml += '<tr>'
	$.each(nivelesExistencia, function(idx, existencia){
		i++;
		j++;
		codigoRiesgoNivelExistencia = existencia.codigoRiesgoNivelExistencia;
		if(codigoRiesgoNivelExistencia == codigoRiesgoNivelExistenciaCombustibleAlto){
			colorRiesgo = 'red';
		}else if(codigoRiesgoNivelExistencia == codigoRiesgoNivelExistenciaCombustibleMedio){
			colorRiesgo = 'orange';
		}else if(codigoRiesgoNivelExistencia == codigoRiesgoNivelExistenciaCombustibleBajo){
			colorRiesgo = 'ambar';
		}else if(codigoRiesgoNivelExistencia == codigoNivelExistenciaCombustibleAdecuado){
			colorRiesgo = 'green';
		}
		porcentajeCapacidadOcupada = parseInt(existencia.capacidadOcupada/existencia.capacidadTotal*100).toFixed(0) ;
		grafigoExistenciasProductoHtml += '<td style="width: 320px; font-size:75px;">';
		grafigoExistenciasProductoHtml += '<div class="' + colorRiesgo + '" style="width: 250px;">';
		grafigoExistenciasProductoHtml += '<div class="progress">';
		grafigoExistenciasProductoHtml += '<div class="inner">';
		grafigoExistenciasProductoHtml += '<div class="percent" style="background-color:' + colorProducto + '; opacity:0.1; font-size:75px; line-height:90px; align:center;display: flex; justify-content: center; align-items: center;"></div>';
		grafigoExistenciasProductoHtml += '<div style="position:relative; top:40px; align:center;display: flex; justify-content: center; align-items: center;"><span style="opacity:1; font-size:75px;">'+ porcentajeCapacidadOcupada + "%" + '</span></div>';
		grafigoExistenciasProductoHtml += '<div class="water" style="top:' + parseInt(100 - porcentajeCapacidadOcupada) + '%' + '; background-color: ' + colorProducto + '; opacity: .8;"></div>';
		grafigoExistenciasProductoHtml += '<div class="glare"></div>';
		grafigoExistenciasProductoHtml += '</div></div></div>';
		grafigoExistenciasProductoHtml += '<div style="align:center;">';
		grafigoExistenciasProductoHtml += '</br>';
		grafigoExistenciasProductoHtml += '<table>';
		grafigoExistenciasProductoHtml += '<tr>';
		grafigoExistenciasProductoHtml += '<td align:center;">';
		switch(codigoTipoNivelExistenciaCombustible) {
		case codigoTipoNivelExistenciaCombustiblePorDepartamento:
			grafigoExistenciasProductoHtml += '<label>' + "Departamento: " + '</label>';
			grafigoExistenciasProductoHtml += '</td>';
			grafigoExistenciasProductoHtml += '<td class="bold-label-left">';
			grafigoExistenciasProductoHtml += existencia.departamento;
			grafigoExistenciasProductoHtml += '</td>';
			break;	
		case codigoTipoNivelExistenciaCombustiblePorProvincia:
			grafigoExistenciasProductoHtml += '<label>' + "Provincia: " + '</label>';
			grafigoExistenciasProductoHtml += '</td>';
			grafigoExistenciasProductoHtml += '<td class="bold-label-left">';
			grafigoExistenciasProductoHtml += existencia.departamento + " " + existencia.provincia;
			grafigoExistenciasProductoHtml += '</td>';
			break;
		case codigoTipoNivelExistenciaCombustiblePorDistrito:
			grafigoExistenciasProductoHtml += '<label>' + "Distrito: " + '</label>';
			grafigoExistenciasProductoHtml += '</td>';
			grafigoExistenciasProductoHtml += '<td class="bold-label-left">';
			grafigoExistenciasProductoHtml += existencia.departamento + " " + existencia.provincia + " " + existencia.distrito;
			grafigoExistenciasProductoHtml += '</td>';
			break;
		case codigoTipoNivelExistenciaCombustiblePorZonaGeografica:
			grafigoExistenciasProductoHtml += '<label>' + "Zona geográfica: " + '</label>';
			grafigoExistenciasProductoHtml += '</td>';
			grafigoExistenciasProductoHtml += '<td class="bold-label-left">';
			grafigoExistenciasProductoHtml += existencia.zonaGeografica;
			grafigoExistenciasProductoHtml += '</td>';
			break;
		case codigoTipoNivelExistenciaCombustiblePorEvp:
			grafigoExistenciasProductoHtml += '<label>' + "EVP: " + '</label>';
			grafigoExistenciasProductoHtml += '</td>';
			grafigoExistenciasProductoHtml += '<td class="bold-label-left">';
			grafigoExistenciasProductoHtml += existencia.evp;
			grafigoExistenciasProductoHtml += '</td>';
			break;
		case codigoTipoNivelExistenciaCombustiblePorCompartimiento:
			grafigoExistenciasProductoHtml += '<label>' + "Compartimiento: " + '</label>';
			grafigoExistenciasProductoHtml += '</td>';
			grafigoExistenciasProductoHtml += '<td class="bold-label-left">';
			grafigoExistenciasProductoHtml += (existencia.componenteAlmacenamiento).split("(")[0]; ;
			grafigoExistenciasProductoHtml += '</td>';
			break;
		}
		grafigoExistenciasProductoHtml += '</td>';
		grafigoExistenciasProductoHtml += '</tr>';
		grafigoExistenciasProductoHtml += '<td>';
		grafigoExistenciasProductoHtml += '<label>' + "Capacidad total: " + '</label>';
		grafigoExistenciasProductoHtml += '</td>';
		grafigoExistenciasProductoHtml += '<td class="bold-label-left">';
		grafigoExistenciasProductoHtml += existencia.capacidadTotalString;
		grafigoExistenciasProductoHtml += '</td>';
		grafigoExistenciasProductoHtml += '<tr>';
		grafigoExistenciasProductoHtml += '<td>';
		grafigoExistenciasProductoHtml += '<label>' + "Capacidad ocupada: " + '</label>';
		grafigoExistenciasProductoHtml += '</td>';
		grafigoExistenciasProductoHtml += '<td class="bold-label-left">';
		grafigoExistenciasProductoHtml += existencia.capacidadOcupadaString;
		grafigoExistenciasProductoHtml += '</td>';
		grafigoExistenciasProductoHtml += '</tr>';
		grafigoExistenciasProductoHtml += '<tr>';
		grafigoExistenciasProductoHtml += '<td>';
		grafigoExistenciasProductoHtml += '<label>' + "Capacidad disponible: " + '</label>';
		grafigoExistenciasProductoHtml += '</td>';
		grafigoExistenciasProductoHtml += '<td class="bold-label-left">';
		grafigoExistenciasProductoHtml += existencia.capacidadDisponibleString;
		grafigoExistenciasProductoHtml += '</td>';
		grafigoExistenciasProductoHtml += '</tr>';		
		grafigoExistenciasProductoHtml += '</table>';
		grafigoExistenciasProductoHtml += '</div>';
		grafigoExistenciasProductoHtml += '</div>';
		grafigoExistenciasProductoHtml += '</td>';
		if(j == numeroColumnasTotal){
			grafigoExistenciasProductoHtml += '</tr>';
		}else if(i == numeroColumnas){
			i = 0;
			grafigoExistenciasProductoHtml += '</tr>';
			grafigoExistenciasProductoHtml += '<tr>';
		}
	});
    $('#seguimientoExistencias-graficos-div').html(grafigoExistenciasProductoHtml);
}

function exportarNivelesExistencia(){
	var gridData = $('#nivelesExistencia-grid').jqGrid('getRowData');
	if(gridData.length > 0){
		var d = new Date().getTime();
		window.location = contextPath + '/pages/panelControlInventarioCombustibles/exportarNivelesExistencia?d=' + d;
	}else{
		mensajeGrowl("warn", "No hay datos para exportar", "");
	}
}

function buscarExistencias(){
	//para validar los filtros que son obligatorios
	var idTipoNivelExistenciaCombustibleMaestro_select			= $('#idTipoNivelExistenciaCombustibleMaestro-consulta'),
		idDepartamento_select									= $('#idDepartamento-consulta'),
		idProvincia_select										= $('#idProvincia-consulta'),
		idDistrito_select										= $('#idDistrito-consulta'),
		idZonaGeografica_select									= $('#idZonaGeografica-consulta'),
		codigoOsinergminUnidadSupervisada_text					= $('#codigoOsinergminUnidadSupervisada-consulta'),
		idProducto_text										    = $('#idProducto-consulta'),
		nombreProducto_text										= $('#nombreProducto-consulta'),
		nombreProducto_shadow_text								= $('#nombreProducto-shadow-consulta'),
		idCompartimiento_select									= $('#idCompartimiento-consulta'),
		codigoRiesgoNivelExistenciaCombustibleMaestro_select	= $('#codigoRiesgoNivelExistenciaCombustibleMaestro-consulta');
	
	var idTipoNivelExistenciaCombustibleMaestro			= idTipoNivelExistenciaCombustibleMaestro_select.val(),
		idDepartamento									= idDepartamento_select.val(),
		idProvincia										= idProvincia_select.val(),
		idDistrito										= idDistrito_select.val(),
		idZonaGeografica								= idZonaGeografica_select.val(),
		codigoOsinergminUnidadSupervisada				= codigoOsinergminUnidadSupervisada_text.val(),
		nombreProducto								    = nombreProducto_text.val(),
		nombreProducto_shadow							= nombreProducto_shadow_text.val(),
		idCompartimiento								= idCompartimiento_select.val(),
		codigoRiesgoNivelExistenciaCombustibleMaestro	= codigoRiesgoNivelExistenciaCombustibleMaestro_select.val();
	
	idTipoNivelExistenciaCombustibleMaestro_select.removeClass('error');
	idDepartamento_select.removeClass('error');
	idProvincia_select.removeClass('error');
	idDistrito_select.removeClass('error');
	idZonaGeografica_select.removeClass('error');
	codigoOsinergminUnidadSupervisada_text.removeClass('error');
	nombreProducto_text.removeClass('error');
	idCompartimiento_select.removeClass('error');
	codigoRiesgoNivelExistenciaCombustibleMaestro_select.removeClass('error');
	
	var datosValidos = true;
	
	var codigoTipoNivelExistenciaCombustible = $('#idTipoNivelExistenciaCombustibleMaestro-consulta option:selected').attr('codigo');
	if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDepartamento){
		if(idTipoNivelExistenciaCombustibleMaestro == ''){
			idTipoNivelExistenciaCombustibleMaestro_select.addClass("error");
			datosValidos = false;
		}
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorProvincia){
		if(idTipoNivelExistenciaCombustibleMaestro == ''){
			idTipoNivelExistenciaCombustibleMaestro_select.addClass("error");
			datosValidos = false;
		}
		if(idDepartamento == ''){
			idDepartamento_select.addClass("error");
			datosValidos = false;
		}
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorDistrito){
		if(idTipoNivelExistenciaCombustibleMaestro == ''){
			idTipoNivelExistenciaCombustibleMaestro_select.addClass("error");
			datosValidos = false;
		}
		if(idDepartamento == ''){
			idDepartamento_select.addClass("error");
			datosValidos = false;
		}
		if(idProvincia == ''){
			idProvincia_select.addClass("error");
			datosValidos = false;
		}
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorZonaGeografica){
		if(idTipoNivelExistenciaCombustibleMaestro == ''){
			idTipoNivelExistenciaCombustibleMaestro_select.addClass("error");
			datosValidos = false;
		}
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorEvp){
		if(idTipoNivelExistenciaCombustibleMaestro == ''){
			idTipoNivelExistenciaCombustibleMaestro_select.addClass("error");
			datosValidos = false;
		}
		if(codigoOsinergminUnidadSupervisada == ''){
			if(idDepartamento == ''){
				idDepartamento_select.addClass("error");
				datosValidos = false;
			}
			if(idProvincia == ''){
				idProvincia_select.addClass("error");
				datosValidos = false;
			}
			if(idDistrito == ''){
				idDistrito_select.addClass("error");
				datosValidos = false;
			}
		}
	}else if(codigoTipoNivelExistenciaCombustible == codigoTipoNivelExistenciaCombustiblePorCompartimiento){
		if(idTipoNivelExistenciaCombustibleMaestro == ''){
			idTipoNivelExistenciaCombustibleMaestro_select.addClass("error");
			datosValidos = false;
		}
		if(codigoOsinergminUnidadSupervisada == ''){
			codigoOsinergminUnidadSupervisada_text.addClass("error");
			datosValidos = false;
		}
	}else{
		if(idTipoNivelExistenciaCombustibleMaestro == ''){
			idTipoNivelExistenciaCombustibleMaestro_select.addClass("error");
			datosValidos = false;
		}
	}
	
	if(idTipoNivelExistenciaCombustibleMaestro != ''){
		if(nombreProducto == ''){
			idProducto_text.val('');
			nombreProducto_text.val('');
			nombreProducto_shadow_text.val('');
			nombreProducto_text.addClass("error");
			datosValidos = false;
		}else if(nombreProducto != nombreProducto_shadow){
			mensajeGrowl("warn", "La selecci\u00f3n del Producto no ha sido realizada correctamente, vuelva a realizar la selecci\u00f3n", "");
			idProducto_text.val('');
			nombreProducto_shadow_text.val('');
			nombreProducto_text.addClass("error");
			datosValidos = false;
		}
	}
	
	if(!datosValidos){
		return;
	}
	
	//para realizar la búsqueda
	$('#seguimientoExistencias-grid').jqGrid('setGridParam', {
		url: contextPath + '/pages/panelControlInventarioCombustibles/buscarExistencias?' + serializarCamposBusquedaExistencias(),
        page: 1
    }).trigger('reloadGrid');
}

function serializarCamposBusquedaExistencias(){
	var idTipoNivelExistenciaCombustibleMaestro = $('#idTipoNivelExistenciaCombustibleMaestro-consulta').val();
	var codigoTipoNivelExistenciaCombustibleMaestro = '';
	if(idTipoNivelExistenciaCombustibleMaestro != ''){
		codigoTipoNivelExistenciaCombustibleMaestro = $('#idTipoNivelExistenciaCombustibleMaestro-consulta option[value=' + idTipoNivelExistenciaCombustibleMaestro + ']').attr('codigo');
	}
	var idDepartamento = $('#idDepartamento-consulta').val();
	if(idDepartamento != ''){
		idDepartamento = idDepartamento.substring(0, 2);
	}
	var idProvincia = $('#idProvincia-consulta').val();
	if(idProvincia != ''){
		idProvincia = idProvincia.substring(2, 4);
	}
	var idDistrito = $('#idDistrito-consulta').val();
	if(idDistrito != ''){
		idDistrito = idDistrito.substring(4, 6);
	}
	var serialized = 'codigoTipoNivelExistenciaCombustibleMaestro=' + encodeURIComponent(codigoTipoNivelExistenciaCombustibleMaestro)
		+ '&idDepartamento=' + encodeURIComponent(idDepartamento)
		+ '&idProvincia=' + encodeURIComponent(idProvincia)
		+ '&idDistrito=' + encodeURIComponent(idDistrito)
 		+ '&idZonaGeografica=' + encodeURIComponent($('#idZonaGeografica-consulta').val())
 		+ '&codigoOsinergminUnidadSupervisada=' + encodeURIComponent($('#codigoOsinergminUnidadSupervisada-consulta').val())
 		+ '&idProducto=' + encodeURIComponent($('#idProducto-consulta').val())
 		+ '&idCompartimiento=' + encodeURIComponent($('#idCompartimiento-consulta').val())
 		+ '&codigoRiesgoNivelExistenciaCombustibleMaestro=' + encodeURIComponent($('#codigoRiesgoNivelExistenciaCombustibleMaestro-consulta').val());
	return serialized;
}

function exportarReporteSeguimientoExistencias(){
	var gridData = $('#seguimientoExistencias-grid').jqGrid('getRowData');
	if(gridData.length > 0){
		var d = new Date().getTime();
		window.location = contextPath + '/pages/panelControlInventarioCombustibles/exportarExistencias?d=' + d;
	}else{
		mensajeGrowl("warn", "No hay datos para exportar", "");
	}
}
