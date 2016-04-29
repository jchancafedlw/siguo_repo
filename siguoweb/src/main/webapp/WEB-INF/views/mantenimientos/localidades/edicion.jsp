<%-- 
    Document   : editar
    Created on : 07/01/2014, 11:55:14 AM
    Author     : ttorres
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Editar Localidad" scrollPanelTitle="Editar Localidad">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/localidades/edicion.js" />' charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<div id="notify"></div>
		<fieldset>
			<legend>Localidad</legend>
			<form id="formLocalidad">
				<div style="margin:auto; display:table;">
					<input id="txtIdLocalidad" name="idLocalidad" type="hidden" value="${localidad.idLocalidad}">
					<table border="0" cellspacing="7">
						<tr>
							<td style="width:100px;"><label>Departamento: </label></td>
							<td>
								<select	id="cmbDepartamentos" name="idDepartamento" class="ui-state-default">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDepartamentos}" var="dep">
										<c:choose>
											<c:when test="${dep.codigoDepartamento==localidad.idDepartamento}">
										    	<option selected="selected" value="${dep.codigoDepartamento}">${dep.descripcion}</option>
								      		</c:when>
								      		<c:otherwise>
								      			<option value="${dep.codigoDepartamento}">${dep.descripcion}</option>
								      		</c:otherwise>
										</c:choose>
									</c:forEach>
								</select>
								<label>*</label>
							</td>
						</tr>
						<tr>
							<td><label>Provincia: </label></td>
							<td>
								<select	id="cmbProvincias" name="idProvincia" class="ui-state-default">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaProvincias}" var="prov">
										<c:choose>
											<c:when test="${prov.codigoProvincia==localidad.idProvincia}">
										    	<option selected="selected" value="${prov.codigoProvincia}">${prov.descripcion}</option>
								      		</c:when>
								      		<c:otherwise>
								      			<option value="${prov.codigoProvincia}">${prov.descripcion}</option>
								      		</c:otherwise>
										</c:choose>
									</c:forEach>
								</select>
								<label>*</label>
							</td>
						</tr>
						<tr>
							<td><label>Distrito: </label></td>
							<td>
								<select	id="cmbDistritos" name="idDistrito" class="ui-state-default">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDistritos}" var="dist">
										<c:choose>
											<c:when test="${dist.codigoDistrito==localidad.idDistrito}">
										    	<option selected="selected" value="${dist.codigoDistrito}">${dist.descripcion}</option>
								      		</c:when>
								      		<c:otherwise>
								      			<option value="${dist.codigoDistrito}">${dist.descripcion}</option>
								      		</c:otherwise>
										</c:choose>
									</c:forEach>
								</select>
								<label>*</label>
							</td>
						</tr>
						<tr>
							<td><label>Nombre : </label></td>
							<td>
								<input id="txtNombreLocalidad" name="nombre" type="text" value="${localidad.nombre}"/>
								<label>*</label>
							</td>
						</tr>
						<tr>
							<td><label>Activo : </label></td>
							<td>
								<input id="chkActivo" name="activo" type="checkbox" ${localidad.activo == 'SI' ? 'checked' : ''}>
							</td>
						</tr>
						<tr>
							<td colspan="2" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="2" style="text-align:center;">
								<button id="btnEditarLocalidad" type="button" title="Editar Localidad" class="btnGuardar"></button>
								<button id="btnRegresar" type="button" title="Regresar" class="btnRegresar"></button>
							</td>
						</tr>
					</table>
				</div>
				<div id="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</fieldset>
		<div id="dialogConfirmacion" title="Confirmación" style="display: none;" class="dialog">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div id="botones">
				<button id="btnConfirmacionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
	</jsp:attribute>
</t:templateMantenimientos>