<%-- 
    Document   : busquedaES
    Created on : 31/01/2014, 09:24:31 AM
    Author     : ttorres
--%>
<%@ include file="/common/taglibs.jsp"%>
<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/empresaSupervisada/sunat/dialogBusquedaSunat.js" />' charset="utf-8"></script>
<div id="dialogBusquedaSunat" title="Consulta RUC" style="display: none;" class="dialog">			
	<fieldset> 
		<legend>Criterios de Búsqueda</legend>
		<form id="buscarRuc_form">		
			<div id="divMensajeValidacionSunat" class="errorMensaje" tabindex='1' style="display: none"></div>
			<div style="margin:auto; display:table;">
				<table border="0" class="siguoTblLayout">
					<tr>
						<td colspan="2" class="horizontalTableSpacer"></td>
					</tr>
					<tr>
						<td>
							<label>Tipo de Búsqueda: </label>
						</td>
						<td>
							<select id="snt_tipoBUsqueda" style="width: 200px;">								
								<option value="1">RUC</option>
								<option value="2">RAZÓN SOCIAL</option>
							</select>
						</td>
						<td>
							<input id="snt_txtCampo" type="text" name="campoBusqueda" validate="[O][SN]"/>
							<input id="snt_txtRazonSocial" class="textoMayusculas" type="text" name="razonSocial" style="display:none;" validate="[O]"/>
						</td>
						<td>
							<button id="snt_btnBuscar" class="btnBusquedaNormal" type="button" title="Buscar">Buscar</button>
						</td>							
					</tr>			
					<tr>
						<td colspan="2" class="horizontalTableSpacer"></td>
					</tr>								
				</table>
			</div>
		</form>		
	</fieldset>	
	<br />
	<div id="snt_busqueda_block">
		<div id="snt_gridContenedor"></div>
		<div id="snt_divContextMenu"></div>	
	</div>		
    <div id="snt_detalle_block" style="display: none;">
    	<fieldset>
    		<div>
				<table style="margin: 0 auto" border="0" class="siguoTblLayout">
					<tr>
						<td colspan="2" class="horizontalTableSpacer"></td>
					</tr>
					<tr>
						<td>
							<label>Nro. RUC</label>
						</td>
						<td>
							<label> : </label>
						</td>
						<td>
<!-- 							<label id="snt_detalle_ruc">20503840121</label> -->
							<label id="snt_detalle_ruc"></label>
						</td>
					</tr>
					<tr>
						<td>
							<label>Tipo de contribuyente</label>
						</td>
						<td>
							<label> : </label>
						</td>
						<td>
							<label id="snt_detalle_tipoContribuyente"></label>
						</td>
					</tr>
					<tr>
						<td>
							<label>Nombre o Razón Social</label>
						</td>
						<td>
							<label> : </label>
						</td>
						<td>
							<label id="snt_detalle_nombreComercial"></label>
						</td>
					</tr>
					<tr>
						<td>
							<label>Fecha de Inscripción</label>
						</td>
						<td>
							<label> : </label>
						</td>
						<td>
							<label id="snt_detalle_fechaInscripcion"></label>
						</td>
					</tr>
					<tr>
						<td>
							<label>Fecha de Inicio de Actividades</label>
						</td>
						<td>
							<label> : </label>
						</td>
						<td>
							<label id="snt_detalle_fechaInicioActividades"></label>
						</td>
					</tr>
					<tr>
						<td>
							<label>Condición del Contribuyente</label>
						</td>
						<td>
							<label> : </label>
						</td>
						<td>
							<label id="snt_detalle_condificionContribuyente"></label>
						</td>
					</tr>
					<tr>
						<td>
							<label>Dirección del Domicilio Fiscal</label>
						</td>
						<td>
							<label> : </label>
						</td>
						<td>
							<label id="snt_detalle_direccionDomicilioFiscal"></label>
						</td>
					</tr>
				</table>
				<table style="margin: 0 auto">
					<tr>
						<td colspan="2" class="horizontalTableSpacer"></td>
					</tr>
					<tr>
						<td colspan="2">
							<button id="snt_btnVerBusqueda" class="btnBusquedaNormal" type="button" title="Buscar">Volver</button>
							<button id="snt_btnSeleccionar" class="btnSimple" type="button" title="Buscar" title="Guardar">Guardar</button>
						</td>
					</tr>
					<tr>
						<td colspan="2" class="horizontalTableSpacer"></td>
					</tr>
				</table>
			</div>
    	</fieldset>
    </div>			
	<div id="dialogConfirmacionImportarSunat" title="Confirmación" style="display: none;" class="dialog">		
	    <p> 
	    	<span class="ui-icon ui-icon-alert" id="icon"></span>
			<label class="mensaje">¿Está Seguro de importar la Empresa Supervisada?</label>
		</p>
		<div class="botones">
			<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
        </div>
	</div>
</div>