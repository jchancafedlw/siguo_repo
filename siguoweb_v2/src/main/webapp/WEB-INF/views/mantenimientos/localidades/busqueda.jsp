<%-- 
    Document   : busqueda
    Created on : 27/12/2013, 11:03:19 AM
    Author     : ttorres
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Busqueda de Localidades" scrollPanelTitle="Busqueda de Localidades">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/localidades/busqueda.js" />' charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<fieldset>
			<legend>Busqueda</legend>
			<div style="margin:auto; display:table;">
				<table>
					<tr>
						<td><label>Nombre : </label></td>
						<td>
							<input id="txtNombreLocalidadSimple" type="text" />
							<button id="btnMostrarBusquedaAvanzada" type="button" title="Busqueda Avanzada" class="btnMostrarBusquedaAvanzada"></button>
						</td>
						<td style="width:100px;"></td>
						<td>
							<button id="btnBuscarLocalidadesSimple" type="button" title="Buscar Localidades" class="btnBusquedaNormal"></button>
							<button id="btnRegresar" type="button" title="Regresar" class="btnRegresar"></button>	 
						</td>
					</tr>
				</table>
			</div>
		</fieldset>
		<fieldset>
			<legend>Resultados de Busqueda</legend>
			<div id="gridContenedor"></div>
			<div id="divContextMenu"></div>
		</fieldset>
		<div id="dlgBusquedaAvanzada" title="Busqueda Avanzada" class="dialog">
			<div style="margin:auto; display:table;">
				<table border="0" cellspacing="7">
					<tr>
						<td style="width:100px;"><label>Departamento: </label></td>
						<td style="width:250px;">
							<select	id="cmbDepartamentos" class="ui-state-default">
								<option value="">--Seleccione--</option>
								<c:forEach items="${listaDepartamentos}" var="dep">
									<option value="${dep.codigoDepartamento}">${dep.descripcion}</option>
								</c:forEach>
							</select>
						</td>
					</tr>
					<tr>
						<td><label>Provincia: </label></td>
						<td>
							<select	id="cmbProvincias" class="ui-state-default">
								<option value="">--Seleccione--</option>
							</select>
						</td>
					</tr>
					<tr>
						<td><label>Distrito: </label></td>
						<td>
							<select	id="cmbDistritos" class="ui-state-default">
								<option value="">--Seleccione--</option>
							</select>
						</td>
					</tr>
					<tr>
						<td><label>Nombre : </label></td>
						<td>
							<input id="txtNombreLocalidadAvanzada" type="text" />
						</td>
					</tr>
					<tr>
						<td colspan="2" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align:center;">
							<button id="btnBuscarLocalidadesAvanzada" type="button" title="Buscar Localidades" class="btnBusquedaNormal"></button>
							<button id="btnCerrarBusquedaAvanzada" type="button" title="Cancelar" class="btnCancelar"></button>
						</td>
					</tr>
				</table>
			</div>
		</div>
	</jsp:attribute>
</t:templateMantenimientos>