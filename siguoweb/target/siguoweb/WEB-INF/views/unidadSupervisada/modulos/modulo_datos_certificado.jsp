<%-- 
    Document   : modulo_datos_certificado
    Created on : 21/01/2014, 02:46:12 PM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/certificado.js" />" charset="utf-8"></script>	
    </head>
    <body>
    	<fieldset>   
			<legend >Nuevo certificado</legend>  
			<div style="margin:auto; display:table;">
				<button id="btnMostrarNuevoCertificado" type="button" title="Agregar Certificado" class="btnNuevo"></button>
	    	</div> 
		</fieldset>
		<fieldset>
			<legend>Listado Certificados</legend>
			<div id="gridContenedorCertificados"></div>
			<div id="divContextMenuCertificados"></div>
		</fieldset>
		<div id="dialogNuevoCertificado" title="Nuevo Certificado" class="dialog">
			<form id="formNuevoCertificado">
				<div style="margin:auto; display:table;">
					<table border="0" cellspacing="7">
						<tr>
			                <td><label>Codigo:</label></td>
			                <td>
	                     		<input id="new_txtCodigoCertificado" name="codigoCertificado" type="text"/>
	                     		<label>*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Fecha Emisión:</label></td>
			                <td>
	                  			<input id="new_dtpFechaEmision" name="fechaEmision" type="text" class="calendarxxx" />
	                  			<label>*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Fecha Vencimiento:</label></td>
			                <td>
	                  			<input id="new_dtpFechaVencimiento" name="fechaVencimiento" type="text" class="calendarxxx"/>
	                  			<label>*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Capacidad Total:</label></td>
			                <td>
	                     		<input id="new_txtCapacidadTotal" name="capacidadTotal" type="text"/>
	                     		<label>*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Nombre Firmante:</label></td>
			                <td>
	                     		<input id="new_txtNombreFirmante" name="nombreFirmante" type="text"/>
	                     		<label>*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>DNI Firmante:</label></td>
			                <td>
	                     		<input id="new_txtDniFirmante" name="dniFirmante" type="text"/>
	                     		<label>*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Descripcion:</label></td>
			                <td>
	                  			<textarea id="new_txtDescripcion" name="descripcion" rows="3" style="width: 220px;"></textarea>  
			                </td>
			            </tr>
			            <tr>
							<td colspan="2" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="2" style="text-align:center;">
								<button id="btnCrearCertificado" type="button" title="Crear Certificado" class="btnGuardar"></button>
								<button id="btnCerrarNuevoCertificado" type="button" title="Cancelar" class="btnCancelar"></button>
							</td>
						</tr>
					</table>
				</div>
			</form>
		</div>
    </body>
</html>
