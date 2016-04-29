<%-- 
    Document   : edit
    Created on : 31/10/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Ver Unidad Medida" scrollPanelTitle="Ver Unidad Medida">
	<jsp:attribute name="headArea"> 
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/unidadesMedida/detalle.js" />' charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<fieldset>
			<legend>Unidad de Medida</legend>
			<div style="margin:auto; display:table;">
				<table border="0" cellspacing="7">
					<tr>
						<td style="width:100px;"><label>Código :</label></td>
						<td colspan="3">							
							<input id="txtCodigo" type="text" value="${unidad.codigo}" readonly="readonly" size="3" maxlength="3"/>
						</td>	    										
					</tr>
					<tr>
						<td style="width:100px;"><label>Nombre corto :</label></td>
						<td colspan="3">							
							<input id="txtNombreCorto" type="text" value="${unidad.nombreCorto}" readonly="readonly" size="10" maxlength="10"/>
						</td>							
					</tr>
					<tr>
						<td style="width:100px;"><label>Nombre largo :</label></td>
						<td colspan="3">							
							<input id="txtNombreCorto" type="text" value="${unidad.nombreLargo}" readonly="readonly" style="width:400px;"/>
						</td>								    			
					</tr>																	
					<tr>
						<td><label>Activo : </label></td>
						<td>
							<div id="contenedorActivo">								
								<input id="chkActivo" disabled="disabled" name="activo" type="checkbox" ${unidad.activo == 'SI' ? 'checked' : ''}>								
							</div>
						</td>
					</tr> 					   			
					<tr>
						<td colspan="2" style="text-align:center;">
							<button id="btnBusquedaUnidadMedida" class="btnRegresar" type="button" title="Regresar a búsqueda Unidad de Medida"></button>
						</td>
					</tr>		
				</table>
			</div>
		</fieldset>
	</jsp:attribute>
</t:templateMantenimientos>

