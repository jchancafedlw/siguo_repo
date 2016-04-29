<%-- 
    Document   : creacionDetalleEdicion
    Created on : 06/02/2014, 06:08:25 PM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/coordenadas/dialog/creacionDetalleEdicionUnidad.js" />' charset="utf-8"></script>
<%-- 		<input id="idDialogCreacionDetalleEdicionDireccion" type="hidden" value="${idDialog}"> --%>
<%-- 		<input id="listenerJsDialogCreacionDetalleEdicionDireccion" type="hidden" value="${listenerJS}"> --%>
		<input id="tituloDialogCreacionDetalleEdicionCoordenada" type="hidden" value="${tituloDialog}">
		<input id="claseDialogCreacionDetalleEdicionCoordenada" type="hidden" value="${claseDialog}">
<%-- 		<input id="claseDireccion" type="hidden" value="${claseDireccion}"> --%>
		<div id="dlgCoordenadaDirUnidadSup">		
<%-- 					<input name="index" value="${direccion.index}" type="hidden"/> --%>
<%-- 					<input id="cde_txtDescripcionTipoVia" name="descripcionTipoVia" value="${direccion.descripcionTipoVia}" type="hidden"/> --%>
<%-- 					<input id="cde_txtNombreDepartamento" name="nombreDepartamento" value="${direccion.nombreDepartamento}" type="hidden"/> --%>
<%-- 					<input id="cde_txtNombreProvincia" name="nombreProvincia" value="${direccion.nombreProvincia}" type="hidden"/> --%>
<%-- 					<input id="cde_txtNombreDistrito" name="nombreDistrito" value="${direccion.nombreDistrito}" type="hidden"/>																 --%>
				<input id="cde_indice" type="hidden" value="${indice}" />					
				<table class="centerTable">
					<tr>
						<td><label for="gps">Tipo :</label></td>
						<td>
<!-- 							<select style="width: 150px;"> -->
<!-- 								<option>--Seleccione--</option> -->
<!-- 								<option value="GPS" selected="selected">GPS</option>								 -->
<!-- 							</select> -->
							<label id="gps">GPS</label>
						</td>
					</tr>
				</table>
			<fieldset>
				<legend>Coordenada</legend>
				<table class="centerTable">
					<tr class="horizontalTableSpacer"></tr>
					<tr>
						<td><label>Latitud (X) :</label></td>
						<td>
							<input id="cde_coordenada_latitud" type="text" value="${punto.coordenadaX}" style="width: 150px;"/>
						</td>
						<td><label>Latitud (Y) :</label></td>
						<td colspan="${('dialogDetalle' eq claseDialog )?'3':'2' }">
							<input id="cde_coordenada_longitud" type="text" value="${punto.coordenadaY}" style="width: 150px;"/>
						</td>
						<td style="${('dialogDetalle' eq claseDialog )?'display: none;':'' } ">
							<button id="cde_btnBuscarCoordenada" type="button" class="btnGuardar" style="width: 60px;">Ir</button>
						</td>
					</tr>		
					<tr class="horizontalTableSpacer"></tr>							
				</table>
				<div id="googleMapUnidad"  style="width:700px;height:300px; margin-left: 10px; margin-right: 10px;"></div>
				<table class="centerTable">
					<tr class="horizontalTableSpacer"></tr>
					<tr>						
<!-- 						<td><button id="new_btnAgregarCoordenada" type="button" class="btnGuardar">Ver Mapa</button></td> -->
						<td><button id="cde_btnGuardarCoordenada" class="btnGuardar">Guardar</button></td>
<!-- 						<td><button class="btnSimple">Limpiar</button></td> -->
						<td><button id="cde_btnCancelarCoordenada" title="Cerrar" class="btnSimple">Cerrar</button></td>
					</tr>
					<tr class="horizontalTableSpacer"></tr>
				</table>				
			</fieldset>							
		</div>
<%-- 		<div id="dlgConfirmacion${idDialog}" title="Confirmación"> --%>
<!-- 		    <p>  -->
<!-- 		    	<span class="ui-icon ui-icon-alert"></span> -->
<!-- 				<label id="mensaje"></label> -->
<!-- 			</p> -->
<!-- 			<div class="botones"> -->
<%-- 				<button id="cde_btnConfirmacionGuardarDireccionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button> --%>
<%--             	<button id="cde_btnConfirmacionGuardarDireccionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button> --%>
<!--             </div> -->
<!-- 		</div> -->
<!-- 		<div id="dlgCoordenadaMaps" title="Seleccionar Punto" style="text-align: center;"> -->
<!-- 			<div id="googleMap"  style="width:700px;height:300px;"></div> -->
<!--    			<img width="700" height="300" src="/siguoweb/images/maps.png" />    -->
<!-- 	 		<div> -->
<!-- 		    	<button id="btnSeleccionPunto" title="Cancelar" type="button" class="btnCancelar" style="width: 200px;"> -->
<!-- 		     		Selecionar punto -->
<!-- 		    	</button> -->
<!-- 	   		</div> -->
<!-- 	  	</div>	 -->