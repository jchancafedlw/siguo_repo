<%-- 
    Document   : creacionDetalleEdicion
    Created on : 10/02/2014, 12:03:25 AM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<html>
	<head>
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/representantesLegales/dialog/creacionDetalleEdicion.js" />' charset="utf-8"></script>
	</head>
	<body>
		<input id="idDialogCreacionDetalleEdicionRepresentanteLegal" type="hidden" value="${idDialog}">
		<input id="listenerJsDialogCreacionDetalleEdicionRepresentanteLegal" type="hidden" value="${listenerJS}">
		<input id="tituloDialogCreacionDetalleEdicionRepresentanteLegal" type="hidden" value="${tituloDialog}">
		<input id="claseDialogCreacionDetalleEdicionRepresentanteLegal" type="hidden" value="${claseDialog}">
		<div id="${idDialog}">
			<form id="formCreacionDetalleEdicionRepresentanteLegal">
				<div id="divMensajeValidacionRepresentanteLegal" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">
					<input type="hidden" value="${representanteLegal.idEmpresaContacto}" name="idEmpresaContacto"></input>
					<input id="cde_ec_txtCodigoTipoIdentificacion" name="codigoTipoIdentificacion" type="hidden"/>
					<input name="index" value="${representanteLegal.index}" type="hidden"/>
					<div id="divMensajeValidacion" class="errorMensaje" tabindex='1' style="display: none"></div>
					<table>
						<tr>
							<td><label>Tipo Documento(*):</label></td>
							<td>
								<input type="hidden" id="cde_ec_cmbTipoDocumentoDescripcion" name="tipoDocumentoIdentidad.descripcion" value="${representanteLegal.tipoDocumentoIdentidad.descripcion}"></input>
								<select id="cde_ec_cmbTipoDocumento" name="tipoDocumentoIdentidad.idMaestroColumna" validate="[O]">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaTiposIdentificacion}" var="tipoIden">
										<option value="${tipoIden.idMaestroColumna}"  ${ tipoIden.idMaestroColumna == representanteLegal.tipoDocumentoIdentidad.idMaestroColumna ? 'selected="selected"' : ''}>${tipoIden.descripcion}</option>
									</c:forEach>
							   </select>
							   <label class="obligatorio">*</label>
							</td>
							<td><label>Número Documento(*):</label></td>
							<td>
								<input id="cde_ec_txtNumeroDocumento" type="text" name="numeroDocIdentidad" value="${representanteLegal.numeroDocIdentidad}" validate="[O]" class="textoMayusculas" maxlength="10"/>
								<label class="obligatorio">*</label>
							</td>
						</tr>
						<c:if test="${!representanteLegal.tieneNombreCompleto}">
						<tr class="nombreSeparado">
							<td><label>Apellido Paterno(*):</label></td>
							<td>
								<input id="cde_ec_txtApellidoPaterno" type="text" name="apellidoPaterno" value="${representanteLegal.apellidoPaterno}" validate="[O]" class="textoMayusculas" maxlength="50"/>
								<label class="obligatorio">*</label>
							</td>
							<td><label>Apellido Materno(*):</label></td>
							<td>
								<input id="cde_ec_txtApellidoMaterno" type="text" name="apellidoMaterno" value="${representanteLegal.apellidoMaterno}" validate="[O]" class="textoMayusculas" maxlength="50"/>
								<label class="obligatorio">*</label>
							</td>
						</tr>
						<tr class="nombreSeparado">
							<td><label>Nombres(*):</label></td>
							<td colspan="3">
								<input id="cde_ec_txtNombres" type="text" style="width:442px;" name="nombre" value="${representanteLegal.nombre}" validate="[O]" class="textoMayusculas" maxlength="100"/>
								<label class="obligatorio">*</label>
							</td>
						</tr>
						</c:if>						
						<c:if test="${representanteLegal.tieneNombreCompleto}">
						<tr class="nombreCompleto">
							<td><label>Nombre completo(*):</label></td>
							<td colspan="3">
								<input id="cde_ec_txtNombreCompleto" type="text" style="width:442px;" name="nombreCompleto" value="${representanteLegal.nombreCompleto}" validate="[O]" class="textoMayusculas" maxlength="100"/>
								<label class="obligatorio">*</label>
							</td>
						</tr>
						</c:if>
						<tr>
							<td><label>Correo:</label></td>
							<td>
								<input id="cde_ec_txtCorreo" type="text" name="correoElectronico" value="${representanteLegal.correoElectronico}" validate="[CORREO]" maxlength="50"/>
							</td>
							<td><label>Teléfono:</label></td>
							<td>
								<input id="cde_ec_txtTelefono" type="text" name="telefonoContacto" value="${representanteLegal.telefonoContacto}" validate="[SN]" maxlength="30"/>
							</td>
						</tr>
						<tr>
							<td><label>Cargo:</label></td>
							<td>
								<input id="cde_ec_txtCargo" type="text" name="cargo" value="${representanteLegal.cargo}" class="textoMayusculas" maxlength="50"/>
							</td>
							<td><label>Nacionalidad:</label></td>
							<td>
								<select id="cde_ec_cmbNacionalidad" name="nacionalidadContacto.idMaestroColumna" >
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaNacionalidad}" var="nacionalidad">
										<option value="${nacionalidad.idMaestroColumna}"  ${ nacionalidad.idMaestroColumna == representanteLegal.nacionalidadContacto.idMaestroColumna ? 'selected="selected"' : ''}>${nacionalidad.descripcion}</option>
									</c:forEach>
							    </select>
<%-- 								<input id="cde_ec_txtNacionalidad" type="text" name="nacionalidadContacto.idMaestroColumna" value="${representanteLegal.nacionalidadContacto.idMaestroColumna}"/> --%>
							</td>
						</tr>
<!-- 						<tr class="activo" style="display: none;"> -->
<!-- 							<td><label>Activo:</label></td> -->
<!-- 			                <td colspan="3"> -->
<%-- 	                  			<input id="cde_ec_chkRepresentanteLegalActivo" type="checkbox" name="representante.activo" ${representanteLegal.representante.activo == 'SI' ? 'checked' : ''}> --%>
<!-- 	                  			<label for="cde_ec_chkRepresentanteLegalActivo" class="checkbox"></label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
			            <tr>
		                	<td colspan="2"  ><label id="obligatorio">(*) Campos Obligatorios</label></td>
		            	</tr>
						<tr>
							<td colspan="4"  style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="4" class="botones">
								<button id="cde_ec_btnGuardarRepresentanteLegal" type="button" title="Guardar Representante Legal" class="btnGuardar">Guardar</button>
								<button id="cde_ec_btnCerrarDlgRepresentanteLegal" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dlgConfirmacion${idDialog}" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="cde_ec_btnConfirmacionGuardarRepresentanteLegalSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="cde_ec_btnConfirmacionGuardarRepresentanteLegalNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
	</body>
</html>