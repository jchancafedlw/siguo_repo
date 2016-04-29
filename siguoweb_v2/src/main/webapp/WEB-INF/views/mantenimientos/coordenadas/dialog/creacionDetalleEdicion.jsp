<%-- 
    Document   : creacionDetalleEdicion
    Created on : 06/02/2014, 06:08:25 PM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/coordenadas/dialog/creacionDetalleEdicion.js" />' charset="utf-8"></script>
<input id="idDialogCreacionDetalleEdicionCoordenada" type="hidden" value="${idDialog}"></input>
<input id="listenerJsDialogCreacionDetalleEdicionCoordenada" type="hidden" value="${listenerJS}"></input>
<input id="tituloDialogCreacionDetalleEdicionCoordenada" type="hidden" value="${tituloDialog}"></input>
<input id="claseDialogCreacionDetalleEdicionCoordenada" type="hidden" value="${claseDialog}"></input>			
<input id="claseDireccion" type="hidden" value="${claseDireccion}"></input>
<input id="direccionCompleta" type="hidden" value="${direccionCompleta}"></input>
<div id="${idDialog}">	 <!-- <div id="dlgCoordenadaDirEmpSup"> -->
	<form id="formCreacionDetalleEdicionCoordenadaDireccion${claseDireccion}">
		<div id="divMensajeValidacionCoordenadaDireccionEmpresa${claseDireccion}" class="errorMensaje" tabindex='1' style="display: none"></div>
		<input id="idCoordenada" type="hidden" name="idCoordenada" value="${punto.idCoordenada}"></input>			
		<input id="idPunto" type="hidden" name="idPunto" value="${punto.idPunto}"></input>								
		<input id="cde_indice" type="hidden" name="indexDireccion" value="${indice}" />
		<table class="centerTable">
			<tr>
				<td><label for="gps">Tipo :</label></td>
				<td>
					<label id="gps">GPS</label>
				</td>
			</tr>
		</table>
		<fieldset>
			<legend>Coordenada</legend>
			<input type="hidden" id="cde_coordenada_precarga_coordenada" value="${coordenadaPrecarga}" />
			<table class="centerTable">
				<tr class="horizontalTableSpacer"></tr>
				<tr>
					<td><label>Latitud (X) (*):</label></td>
					<td>
						<input id="cde_coordenada_latitud" type="text" name="coordenadaX" value="${punto.coordenadaX}" style="width: 150px;" validate="[O]"/>
					</td>
					<td><label>Longitud (Y) (*):</label></td>
					<td colspan="${('dialogDetalle' eq claseDialog )?'3':'2' }">
						<input id="cde_coordenada_longitud" type="text" name="coordenadaY" value="${punto.coordenadaY}" style="width: 150px;" validate="[O]"/>
					</td>
					<td style="${('dialogDetalle' eq claseDialog )?'display: none;':'' } ">
						<button id="cde_btnBuscarCoordenada" type="button" class="btnGuardar" style="width: 60px;">Ir</button>
					</td>
				</tr>		
				<tr class="horizontalTableSpacer"></tr>							
			</table>
			<div id="googleMap"  style="width:700px;height:300px; margin-left: 10px; margin-right: 10px;"></div>
			<table class="centerTable">
				<tr class="horizontalTableSpacer"></tr>
				<tr>						
					<td><button id="cde_btnGuardarCoordenada" class="btnGuardar">Guardar</button></td>
					<td><button id="cde_btnCancelarCoordenada" title="Cerrar" class="btnSimple">Cerrar</button></td>
				</tr>
				<tr class="horizontalTableSpacer"></tr>
			</table>				
		</fieldset>	
	</form>						
</div>
<div id="dlgConfirmacion${idDialog}" title="Confirmación">
    <p> 
    	<span class="ui-icon ui-icon-alert"></span>
		<label id="mensaje"></label>
	</p>
	<div class="botones">
		<button id="cde_btnConfirmacionGuardarDireccionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
          	<button id="cde_btnConfirmacionGuardarDireccionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
          </div>
</div>