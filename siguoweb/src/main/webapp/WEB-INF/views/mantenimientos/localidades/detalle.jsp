<%-- 
    Document   : ver
    Created on : 07/01/2014, 11:03:19 AM
    Author     : ttorres
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Ver Localidad" scrollPanelTitle="Ver Localidad">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/localidades/detalle.js" />' charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<fieldset>
			<legend>Localidad</legend>
			<div style="margin:auto; display:table;">
				<table border="0" cellspacing="7">
					<tr>
						<td style="width:100px;"><label>Departamento: </label></td>
						<td>
							<input id="txtNombreDepartamento" type="text" value="${localidad.nombreDepartamento}" readonly="readonly"/>
						</td>
					</tr>
					<tr>
						<td><label>Provincia: </label></td>
						<td>
							<input id="txtNombreProvincia" type="text" value="${localidad.nombreProvincia}" readonly="readonly"/>
						</td>
					</tr>
					<tr>
						<td><label>Distrito: </label></td>
						<td>
							<input id="txtNombreDistrito" type="text" value="${localidad.nombreDistrito}" readonly="readonly"/>
						</td>
					</tr>
					<tr>
						<td><label>Nombre : </label></td>
						<td>
							<input id="txtNombreLocalidad" type="text" value="${localidad.nombre}" readonly="readonly"/>
						</td>
					</tr>
					<tr>
						<td><label>Activo : </label></td>
						<td>
							<input id="chkActivo" type="checkbox" ${localidad.activo == 'SI' ? 'checked' : ''} disabled="disabled">
						</td>
					</tr>
					<tr>
						<td colspan="2" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align:center;">
							<button id="btnRegresar" type="button" title="Regresar" class="btnRegresar"></button>
						</td>
					</tr>
				</table>
			</div>
		</fieldset>
	</jsp:attribute>
</t:templateMantenimientos>