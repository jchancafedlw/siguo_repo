<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ include file="/WEB-INF/views/common/include.jsp"%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8 ; X-Content-Type-Options=nosniff"/>
        <meta name="viewport" content="width=device-width, initial-scale=1, user-scalable=no"/>        
        <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1"/>
        <meta http-equiv="Expires" content="-1"/>
        <meta http-equiv="Last-Modified" content="-1"/>
        <meta http-equiv="Cache-Control" content="no-cache, mustrevalidate"/>
        <meta http-equiv="Pragma" content="no-cache"/>
        <link rel="icon" href="/siguoweb/images/osinerg.ico"/>
        <title>SIGUO | Formulario de Consultas del RIC</title>
        <%@ include file="/WEB-INF/views/common/staticResources.jsp"%>
        
        <style>
        	body { position:inherit; }
			label, input {display:inline;}
			h1 { font-size: 1.2em; margin: .6em 0; }
			.ui-dialog .ui-state-error { padding: .3em; }
			.ui-autocomplete-loading { background: white url('${contextPath}/images/progress_circular_small.gif') right center no-repeat; }
			.ui-autocomplete {max-height: 250px; overflow-y: auto; overflow-x: hidden; }
			.ui-jqgrid tr.jqgrow td { white-space: normal !important; height:auto; vertical-align:text-top; padding-top:2px; }
			.ui-jqgrid .ui-jqgrid-htable th div { height:auto; overflow:hidden; padding-right:4px; padding-top:2px; position:relative; vertical-align:text-top; white-space:normal !important; }
			.ui-widget { font-family: inherit; font-size: inherit; }
			.ui-widget-content { color: inherit !important; }
			.ui-widget input, .ui-widget textarea, .ui-widget select, .ui-widget input[type="button"] { font-family: Calibri; font-size: 12px !important; }
			.ui-jqgrid input, .ui-jqgrid textarea, .ui-jqgrid select, .ui-jqgrid input[type="button"] { font-size: 12px !important; }
			.ui-jqgrid .ui-pg-selbox { margin: 0 !important; padding: 0 !important; width: auto !important; }
		</style>
		
		<input type="hidden" id="contextPath" value="${contextPath}" />
		<input type="hidden" id="codigoSi" value="${Constantes.VALOR_SI}" />
		<input type="hidden" id="codigoNo" value="${Constantes.VALOR_NO}" />
		<input type="hidden" id="codigoEstadoActivo" value="${Constantes.ESTADO_ACTIVO}" />
		<input type="hidden" id="codigoEstadoInactivo" value="${Constantes.ESTADO_INACTIVO}" />
		<input type="hidden" id="codigoTipoReporteRicConsultaRegistrosDiarios" value="${Constantes.CODIGO_TIPO_REPORTE_RIC_CONSULTA_REGISTROS_DIARIOS}" />
		<input type="hidden" id="codigoTipoReporteRicRegistrosHoraCorteFueraRango" value="${Constantes.CODIGO_TIPO_REPORTE_RIC_REGISTROS_HORA_CORTE_FUERA_RANGO}" />
		<input type="hidden" id="codigoTipoReporteRicRankingModificacionesRic" value="${Constantes.CODIGO_TIPO_REPORTE_RIC_RANKING_MODIFICACIONES_RIC}" />
		<input type="hidden" id="codigoTipoReporteRicRankingMensajesConfirmacionHoraCorteRic" value="${Constantes.CODIGO_TIPO_REPORTE_RIC_RANKING_MENSAJES_CONFIRMACION_HORA_CORTE_RIC}" />
		<input type="hidden" id="codigoTipoReporteRicModificacionesCapacidadCompraScop" value="${Constantes.CODIGO_TIPO_REPORTE_RIC_MODIFICACIONES_CAPACIDAD_COMPRA_SCOP}" />
		<input type="hidden" id="idNivelExistenciaCombustible" />
		<input type="hidden" id="idProducto-consultaRegistrosDiarios" />
		<input type="hidden" id="nombreProducto-shadow-consultaRegistrosDiarios" />
		<input type="hidden" id="idProducto-registrosHoraCorteFueraRango" />
		<input type="hidden" id="nombreProducto-shadow-registrosHoraCorteFueraRango" />
		<input type="hidden" id="idProducto-rankingModificacionesRic" />
		<input type="hidden" id="nombreProducto-shadow-rankingModificacionesRic" />
		<input type="hidden" id="idProducto-modificacionesCapacidadCompraScop" />
		<input type="hidden" id="nombreProducto-shadow-modificacionesCapacidadCompraScop" />
		<input type="hidden" id="idZonaGeografica" />
		<input type="hidden" id="idUnidadSupervisada" />
		<input type="hidden" id="nombreZonaGeografica-shadow" />
		<input type="hidden" id="idRiesgoNivelExistencia-riesgoAlto" />
		<input type="hidden" id="idRiesgoNivelExistencia-riesgoMedio" />
		<input type="hidden" id="idRiesgoNivelExistencia-riesgoBajo" />
		<input type="hidden" id="idAlertaNivelExistencia-riesgoAlto" />
		<input type="hidden" id="idAlertaNivelExistencia-riesgoMedio" />
		<input type="hidden" id="idAlertaNivelExistencia-riesgoBajo" />
		<script type="text/javascript" src="/siguoweb/javascript/app/inventarioCombustibles/consultaRic/consultaRic.js"></script>
    </head>
    
    <body>
        <div id="overlay_loading" style="display:none;">
            <div class="fancytree-loading"><span class="fancytree-expander"></span></div>
        </div>
		<jsp:include page ="/WEB-INF/templates/osinergmin/header.jspf"/>
		<div id="notify"></div>
		<div style="margin: 20px;">
			<h class="superTitle">FORMULARIO DE CONSULTAS DEL RIC</h>
			<div class="littleHeight"></div>
			<div class="littleHeight"></div>
			<fieldset>
				<legend>Filtros para consulta</legend>
				<form id="consulta" method="post">
					<table class="form-table marginZeroDown">
						<tr>
							<td class="defaultWidth">
								<label for="idTipoReporteRicMaestro">Tipo de consulta:</label>
							</td>
							<td colspan="5">
								<select id="idTipoReporteRicMaestro" class="very-long-select-width">
									<option value="">--Seleccione--</option>
								</select>
							</td>
						</tr>
					</table>
					<table id="consultaRegistrosDiarios-table" class="form-table marginZeroUp" style="display: none;">
						<tr>
							<td class="defaultWidth">
								<label for="codigoOsinergminUnidadSupervisada-consultaRegistrosDiarios">C&oacute;digo Osinergmin del EVP:</label>
							</td>
							<td colspan="5">
								<input type="hidden" id="idUnidadSupervisada-consultaRegistrosDiarios" />
								<input type="text" id="codigoOsinergminUnidadSupervisada-consultaRegistrosDiarios" class="short-input-width" onchange="cargarProductosPorUnidadSupervisada(this.value, 'consultaRegistrosDiarios')"/>
							</td>
						</tr>
						<tr>
							<td>
								<label for="nombreProducto-consultaRegistrosDiarios">Producto:</label>
							</td>
							<td>
								<input type="text" id="nombreProducto-consultaRegistrosDiarios" class="input-width" onchange="eliminarValidacion(this)"/>
							</td>
							<td class="right-align defaultWidth">
								<label for="idCompartimiento-consultaRegistrosDiarios">Componente de almacenamiento:</label>
							</td>
							<td colspan="3">
								<select id="idCompartimiento-consultaRegistrosDiarios" class="very-long-select-width">
									<option value="">--Todos--</option>
								</select>
							</td>
						</tr>
						<tr>
							<td>
								<label for="periodoRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios">Periodo: Desde</label>
							</td>
							<td>
								<input type="text" id="periodoRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="periodoRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios" class="short-input-width" />
							</td>
							<td class="right-align defaultWidth">
								<label for="fechaCorteRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios">Fecha de corte: Desde</label>
							</td>
							<td colspan="3">
								<input type="text" id="fechaCorteRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="fechaCorteRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios" class="short-input-width" />
							</td>
						</tr>
						<tr>
							<td>
								<label for="fechaRegistroRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios">Fecha de registro: Desde</label>
							</td>
							<td>
								<input type="text" id="fechaRegistroRegistroDiarioInventarioCombustiblesDesde-consultaRegistrosDiarios" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="fechaRegistroRegistroDiarioInventarioCombustiblesHasta-consultaRegistrosDiarios" class="short-input-width" />
							</td>
							<td class="right-align defaultWidth">
								<label for="usuarioRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios">Usuario que realiz&oacute; el registro:</label>
							</td>
							<td colspan="3">
								<input type="text" id="usuarioRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios" class="input-width" />
							</td>
						</tr>
						<tr>
							<td>
								<label for="idTipoCanalMaestro-consultaRegistrosDiarios">Canal de registro:</label>
							</td>
							<td>
								<select id="idTipoCanalMaestro-consultaRegistrosDiarios" class="long-select-width">
									<option value="">--Todos--</option>
								</select>
							</td>
							<td class="right-align defaultWidth">
								<label for="idTipoOperacionMaestro-consultaRegistrosDiarios">Tipo de operaci&oacute;n:</label>
							</td>
							<td>
								<select id="idTipoOperacionMaestro-consultaRegistrosDiarios" class="long-select-width">
									<option value="">--Todos--</option>
								</select>
							</td>
							<td class="right-align defaultWidth">
								<label for="vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios">Vigente:</label>
							</td>
							<td>
								<select id="vigenteHistorialRegistroDiarioInventarioCombustibles-consultaRegistrosDiarios" class="short-select-width">
									<option value="">--Todos--</option>
									<option value="${Constantes.VALOR_SI}">${Constantes.NOMBRE_SI}</option>
									<option value="${Constantes.VALOR_NO}">${Constantes.NOMBRE_NO}</option>
								</select>
							</td>
						</tr>
					</table>
					<table id="registrosHoraCorteFueraRango-table" class="form-table marginZeroUp" style="display: none;">
						<tr>
							<td class="defaultWidth">
								<label for="codigoOsinergminUnidadSupervisada-registrosHoraCorteFueraRango">C&oacute;digo Osinergmin del EVP:</label>
							</td>
							<td colspan="5">
								<input type="hidden" id="idUnidadSupervisada-registrosHoraCorteFueraRango" />
								<input type="text" id="codigoOsinergminUnidadSupervisada-registrosHoraCorteFueraRango" class="short-input-width" onchange="cargarProductosPorUnidadSupervisada(this.value, 'registrosHoraCorteFueraRango')" />
							</td>
						</tr>
						<tr>
							<td>
								<label for="nombreProducto-registrosHoraCorteFueraRango">Producto:</label>
							</td>
							<td>
								<input type="text" id="nombreProducto-registrosHoraCorteFueraRango" class="input-width" onchange="eliminarValidacion(this)"/>
							</td>
							<td class="right-align defaultWidth">
								<label for="periodoRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango">Periodo: Desde</label>
							</td>
							<td colspan="3">
								<input type="text" id="periodoRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="periodoRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango" class="short-input-width" />
							</td>
						</tr>
						<tr>
							<td>
								<label for="fechaCorteRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango">Fecha de corte: Desde</label>
							</td>
							<td>
								<input type="text" id="fechaCorteRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="fechaCorteRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango" class="short-input-width" />
							</td>
							<td class="right-align defaultWidth">
								<label for="fechaRegistroRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango">Fecha de registro: Desde</label>
							</td>
							<td colspan="3">
								<input type="text" id="fechaRegistroRegistroDiarioInventarioCombustiblesDesde-registrosHoraCorteFueraRango" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="fechaRegistroRegistroDiarioInventarioCombustiblesHasta-registrosHoraCorteFueraRango" class="short-input-width" />
							</td>
						</tr>
					</table>
					<table id="rankingModificacionesRic-table" class="form-table marginZeroUp" style="display: none;">
						<tr>
							<td class="defaultWidth">
								<label for="codigoOsinergminUnidadSupervisada-rankingModificacionesRic">C&oacute;digo Osinergmin del EVP:</label>
							</td>
							<td colspan="5">
								<input type="hidden" id="idUnidadSupervisada-rankingModificacionesRic" />
								<input type="text" id="codigoOsinergminUnidadSupervisada-rankingModificacionesRic" class="short-input-width" onchange="cargarProductosPorUnidadSupervisada(this.value, 'rankingModificacionesRic')"/>
							</td>
						</tr>
						<tr>
							<td>
								<label for="filtrarPorProducto-rankingModificacionesRic">Filtrar por producto:</label>
							</td>
							<td>
								<select id="filtrarPorProducto-rankingModificacionesRic" class="short-select-width">
									<option value="${Constantes.VALOR_NO}">No</option>
									<option value="${Constantes.VALOR_SI}">Si</option>
								</select>
							</td>
						</tr>
						<tr id="idProducto-rankingModificacionesRic-tr" style="display: none;">
							<td>
								<label for="nombreProducto-rankingModificacionesRic">Producto:</label>
							</td>
							<td>
								<input type="text" id="nombreProducto-rankingModificacionesRic" class="input-width" onchange="eliminarValidacion(this)"/>
							</td>
						</tr>
						<tr>
							<td>
								<label for="periodoRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic">Periodo: Desde</label>
							</td>
							<td>
								<input type="text" id="periodoRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="periodoRegistroDiarioInventarioCombustiblesHasta-rankingModificacionesRic" class="short-input-width" />
							</td>
							<td class="right-align defaultWidth">
								<label for="fechaCorteRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic">Fecha de corte: Desde</label>
							</td>
							<td colspan="3">
								<input type="text" id="fechaCorteRegistroDiarioInventarioCombustiblesDesde-rankingModificacionesRic" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="fechaCorteRegistroDiarioInventarioCombustiblesHasta-rankingModificacionesRic" class="short-input-width" />
							</td>
						</tr>
					</table>
					<table id="rankingMensajesConfirmacionHoraCorteRic-table" class="form-table marginZeroUp" style="display: none;">
						<tr>
							<td class="defaultWidth">
								<label for="codigoOsinergminUnidadSupervisada-rankingMensajesConfirmacionHoraCorteRic">C&oacute;digo Osinergmin del EVP:</label>
							</td>
							<td colspan="5">
								<input type="hidden" id="idUnidadSupervisada-rankingMensajesConfirmacionHoraCorteRic" />
								<input type="text" id="codigoOsinergminUnidadSupervisada-rankingMensajesConfirmacionHoraCorteRic" class="short-input-width" />
							</td>
						</tr>
					</table>
					<table id="modificacionesCapacidadCompraScop-table" class="form-table marginZeroUp" style="display: none;">
						<tr>
							<td class="defaultWidth">
								<label for="codigoOsinergminUnidadSupervisada-modificacionesCapacidadCompraScop">C&oacute;digo Osinergmin del EVP:</label>
							</td>
							<td colspan="5">
								<input type="hidden" id="idUnidadSupervisada-modificacionesCapacidadCompraScop" />
								<input type="text" id="codigoOsinergminUnidadSupervisada-modificacionesCapacidadCompraScop" class="short-input-width" onchange="cargarProductosPorUnidadSupervisada(this.value, 'modificacionesCapacidadCompraScop')"/>
							</td>
						</tr>
						<tr>
							<td>
								<label for="nombreProducto-modificacionesCapacidadCompraScop">Producto:</label>
							</td>
							<td>
								<input type="text" id="nombreProducto-modificacionesCapacidadCompraScop" class="input-width" onchange="eliminarValidacion(this)"/>
							</td>
							<td class="right-align defaultWidth">
								<label for="idCompartimiento-modificacionesCapacidadCompraScop">Componente de almacenamiento:</label>
							</td>
							<td colspan="3">
								<select id="idCompartimiento-modificacionesCapacidadCompraScop" class="very-long-select-width">
									<option value="">--Todos--</option>
								</select>
							</td>
						</tr>
						<tr>
							<td>
								<label for="fechaCorteRegistroDiarioInventarioCombustiblesDesde-modificacionesCapacidadCompraScop">Fecha de corte: Desde</label>
							</td>
							<td>
								<input type="text" id="fechaCorteRegistroDiarioInventarioCombustiblesDesde-modificacionesCapacidadCompraScop" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="fechaCorteRegistroDiarioInventarioCombustiblesHasta-modificacionesCapacidadCompraScop" class="short-input-width" />
							</td>
							<td class="right-align defaultWidth">
								<label for="tipoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop">Tipo de operaci&oacute;n:</label>
							</td>
							<td colspan="3">
								<select id="tipoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop" class="select-width">
									<option value="">--Todos--</option>
								</select>
							</td>
						</tr>
						<tr>
							<td>
								<label for="fechaOperacionModificacionCapacidadCompraScopDesde-modificacionesCapacidadCompraScop">Fecha de operaci&oacute;n:</label>
							</td>
							<td>
								<input type="text" id="fechaOperacionModificacionCapacidadCompraScopDesde-modificacionesCapacidadCompraScop" class="short-input-width" />
								&nbsp;&nbsp;&nbsp;Hasta
								<input type="text" id="fechaOperacionModificacionCapacidadCompraScopHasta-modificacionesCapacidadCompraScop" class="short-input-width" />
							</td>
							<td class="right-align defaultWidth">
								<label for="estadoCausalBloqueoCapacidadCompraScop-modificacionesCapacidadCompraScop">Estado de causal:</label>
							</td>
							<td colspan="3">
								<select id="estadoCausalBloqueoCapacidadCompraScop-modificacionesCapacidadCompraScop" class="select-width">
									<option value="">--Todos--</option>
								</select>
							</td>
						</tr>
						<tr>
							<td>
								<label for="estadoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop">Estado de operaci&oacute;n:</label>
							</td>
							<td>
								<select id="estadoOperacionModificacionCapacidadCompraScop-modificacionesCapacidadCompraScop" class="select-width">
									<option value="">--Todos--</option>
								</select>
							</td>
						</tr>
					</table>
					<table class="buttons">
						<tr>
							<td>
								<input type="button" id="buscar-boton" class="btn_a btn_small" value="Buscar" />
							</td>
							<td>
								<input type="button" id="limpiar-boton" class="btn_a btn_small" value="Limpiar" />
							</td>
						</tr>
						<tr class="littleHeight" />
					</table>
				</form>
			</fieldset>
			<table id="sinRegistrosConsulta-table" class="form-table allWidthPossible">
				<tr class="littleHeight" />
				<tr>
					<td>
						<label><b>No hay registros para mostrar</b></label>
					</td>
				</tr>
			</table>
			<div class="littleHeight"></div>
			<div class="littleHeight"></div>
			<div id="consultaRegistrosDiarios-grid-div" class="allWidthPossible" style="display: none;overflow-y: auto; width: 100%!important;">
				<table id="consultaRegistrosDiarios-grid"></table>
				<div id="consultaRegistrosDiarios-pager"></div>
			</div>
			<div id="registrosHoraCorteFueraRango-grid-div" class="allWidthPossible" style="display: none;overflow-y: auto; width: 100%!important;">
				<table id="registrosHoraCorteFueraRango-grid"></table>
				<div id="registrosHoraCorteFueraRango-pager"></div>
			</div>
			<div id="rankingModificacionesRic-grid-div" class="allWidthPossible" style="display: none;overflow-y: auto; width: 100%!important;">
				<table id="rankingModificacionesRic-grid"></table>
				<div id="rankingModificacionesRic-pager"></div>
			</div>
			<div id="rankingMensajesConfirmacionHoraCorteRic-grid-div" class="allWidthPossible" style="display: none;overflow-y: auto; width: 100%!important;">
				<table id="rankingMensajesConfirmacionHoraCorteRic-grid"></table>
				<div id="rankingMensajesConfirmacionHoraCorteRic-pager"></div>
			</div>
			<div id="modificacionesCapacidadCompraScop-grid-div" class="allWidthPossible" style="display: none;overflow-y: auto; width: 100%!important;">
				<table id="modificacionesCapacidadCompraScop-grid"></table>
				<div id="modificacionesCapacidadCompraScop-pager"></div>
			</div>
			<!-- Popup de Niveles de existencia -->                        
	    	<div id="rankingMensajesConfirmacionHoraCorteRic-ric-dialog-form" title='Registros diarios de Inventario de combustibles'>
				<div id="rankingMensajesConfirmacionHoraCorteRic-ric-data">
					<table class="form-table allWidthPossible">
						<tr>
							<td style="width:100px">
								<label for="nombreUnidadSupervisada-rankingModificacionesRic-ric-td">EVP:</label>
							</td>
							<td id="nombreUnidadSupervisada-rankingModificacionesRic-ric-td">
							</td>
						</tr>
						<tr id="producto-rankingModificacionesRic-ric-tr" style="display: none;">
							<td>
								<label for="producto-rankingModificacionesRic-ric-td">Producto:</label>
							</td>
							<td id="producto-rankingModificacionesRic-ric-td">
							</td>
						</tr>
						<tr>
							<td>
								<label for="tipoOperacion-rankingModificacionesRic-ric-td">Tipo de operaci&oacute;n:</label>
							</td>
							<td id="tipoOperacion-rankingModificacionesRic-ric-td">
							</td>
						</tr>
						<table id="rankingModificacionesRic-ric-grid"></table>
						<div id="rankingModificacionesRic-ric-pager"></div>
					</table>
				</div>
			</div>
		</div>
    </body>
</html>