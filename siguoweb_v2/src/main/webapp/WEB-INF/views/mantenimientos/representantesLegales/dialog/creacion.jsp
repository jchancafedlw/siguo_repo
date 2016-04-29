<%-- 
    Document   : creacionES
    Created on : 31/01/2014, 04:52:54 AM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<html>
	<head>
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/representantesLegales/dialog/creacion.js" />' charset="utf-8"></script>
	</head>
	<body>
		<form id="formNuevoRepresentanteLegal">
			<div style="margin:auto; display:table;">
				<table border="0" cellspacing="7">
					<tr>
						<td><label>Tipo Documento:</label></td>
						<td>
							<select id="new_cmbTipoDocumento" name="tipoIdentificacion.idMaestroColumna">
								<option value="">--Seleccione--</option>
								<c:forEach items="${listaTiposIdentificacion}" var="tipoIden">
									<option value="${tipoIden.idMaestroColumna}">${tipoIden.codigo}</option>
								</c:forEach>
						   </select>
						   <label class="obligatorio">*</label>
						</td>
						<td><label>Número Documento:</label></td>
						<td>
							<input id="new_txtNumeroDocumento" type="text" name="numeroIdentificacion"/>
							<label class="obligatorio">*</label>
						</td>
					</tr>
					<tr>
						<td><label>Apellido Paterno:</label></td>
						<td>
							<input id="new_txtApellidoPaterno" type="text" name="apellidoPaterno"/>
							<label class="obligatorio">*</label>
						</td>
						<td><label>Apellido Materno :</label></td>
						<td>
							<input id="new_txtApellidoMaterno" type="text" name="apellidoMaterno"/>
							<label class="obligatorio">*</label>
						</td>
					</tr>
					<tr>
						<td><label>Nombres:</label></td>
						<td colspan="3">
							<input id="new_txtNombres" type="text" style="width:250px;" name="nombre"/>
							<label class="obligatorio">*</label>
						</td>
					</tr>
					<tr>
						<td><label>Correo:</label></td>
						<td>
							<input id="new_txtCorreo" type="text" name="correo"/>
						</td>
						<td><label>Telefono:</label></td>
						<td>
							<input id="new_txtTelefono" type="text" name="telefono"/>
						</td>
					</tr>
					<tr>
						<td><label>Cargo:</label></td>
						<td>
							<input id="new_txtCargo" type="text" name="cargo"/>
						</td>
						<td><label>Nacionalidad:</label></td>
						<td>
							<input id="new_txtNacionalidad" type="text" name="nacionalidad"/>
						</td>
					</tr>
					<tr>
						<td colspan="4" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="4" class="botones">
							<button id="new_btnCrearRepresentanteLegal" type="button" title="Crear Representante Legal" class="btnGuardar">Guardar</button>
							<button id="new_btnCerrarNuevaRepresentanteLegal" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
						</td>
					</tr>
				</table>
			</div>
			<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
		</form>
	</body>
</html>