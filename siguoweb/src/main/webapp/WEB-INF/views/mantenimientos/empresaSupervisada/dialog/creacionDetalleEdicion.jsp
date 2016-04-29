<%-- 
    Document   : creacionDetalleEdicion
    Created on : 05/02/2014, 09:02:14 AM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<html>
	<head>
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/empresaSupervisada/dialog/creacionDetalleEdicion.js" />' charset="utf-8"></script>
	</head>
	<body>
		<input id="idDialogCreacionDetalleEdicionEmpresaSupervisada" type="hidden" value="${idDialog}">
		<input id="listenerJsDialogCreacionDetalleEdicionEmpresaSupervisada" type="hidden" value="${listenerJS}">
		<input id="tituloDialogCreacionDetalleEdicionEmpresaSupervisada" type="hidden" value="${tituloDialog}">
		<input id="claseDialogCreacionDetalleEdicionEmpresaSupervisada" type="hidden" value="${claseDialog}">
		<div id="${idDialog}">
			<form id="formCreacionDetalleEdicionEmpresaSupervisada">
				<div id="divMensajeValidacionEmpresaSupervisada" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">
					<input type="hidden" value="${empresaSupervisada.idEmpresaSupervisada}" name="idEmpresaSupervisada"></input>
					<input id="cde_es_txtCodigoTipoIdentificacion" name="codigoTipoIdentificacion" type="hidden"/>
					<input id="cde_es_txtTipoEmpresa" name="empresa.tipoEmpresa" type="hidden"/>
					<input id="cde_es_txtDescripcionTipoEmpresa" name="descripcionTipoEmpresa" type="hidden"/>
					<input id="cde_es_txtIndex" name="index" value="${empresaSupervisada.index}" type="hidden"/>
					<table>
						<tr>
							<td><label>Tipo Persona: </label></td>
							<td><input type="hidden" id="cde_es_cmbTipoPersona" name="naturaleza" value="${empresaSupervisada.naturaleza}"></input>
								${empresaSupervisada.descripcionTipoEmpresa}								
<!-- 								<select id="cde_es_cmbTipoPersona" name="codigoTipoEmpresa" disabled="disabled"> -->
<!-- 									<option value="">--Seleccione--</option> -->
<%-- 									<c:forEach items="${listaTiposPersona}" var="tipoPer"> --%>
<%-- 										<option value="${tipoPer.codigo}">${tipoPer.descripcion}</option>  --%>
<%-- 											${empresaSupervisada.empresa.tipoEmpresa == tipoPer.idMaestroColumna ? 'selected="selected"' : ''}>${tipoPer.descripcion}</option> --%> 
<%-- 									</c:forEach> 
<!-- 							   	</select> -->--%>
							</td>
						</tr>
						<tr>
							<td><label>Tipo Documento(*):</label></td>
							<td>								
								<input type="hidden" id="cde_es_cmbTipoDocumentoDescripcion" name="tipoDocumentoIdentidad.codigo" value="${empresaSupervisada.tipoDocumentoIdentidad.codigo}"></input>
								<select id="cde_es_cmbTipoDocumento" name="tipoDocumentoIdentidad.idMaestroColumna" validate="[O]">																	
									<option value="">--Seleccione--</option>	
									<c:forEach items="${listaTiposIdentificacion}" var="tipoIdent"> 
										<option value="${tipoIdent.idMaestroColumna}"
												${(tipoIdent.idMaestroColumna == empresaSupervisada.tipoDocumentoIdentidad.idMaestroColumna) ? 'selected="selected"' : ''} >
												${tipoIdent.descripcion}
										</option>  
									</c:forEach>										
<!-- 									<option value="20" selected="selected">DNI</option> -->
<!-- 									<option value="22">CE</option> 										 -->
							    </select>
							    <label class="obligatorio">*</label>
							</td>
							<td><label>Número Documento(*):</label></td>
							<td>
								<input id="cde_es_txtNumeroDocumento" type="text" name="nroIdentificacion" 
									value="${empresaSupervisada.nroIdentificacion}" maxlength="30" validate="[O][SN]"/>
								<label class="obligatorio">*</label>
							</td>
						</tr>
						<tr class="cde_es_trEmpresaSupervisadaPersonaNatural">
							<td><label>Apellido Paterno(*):</label></td>
							<td>
								<input id="new_txtApellidoPaterno" type="text" name="apellidoPaterno" 
									value="${empresaSupervisada.apellidoPaterno}" maxlength="50" validate="[O][SL]" class="textoMayusculas"/>
								<label class="obligatorio">*</label>
							</td>
							<td><label>Apellido Materno(*):</label></td>
							<td>
								<input id="new_txtApellidoMaterno" type="text" name="apellidoMaterno" 
									value="${empresaSupervisada.apellidoMaterno}" maxlength="50" validate="[O][SL]" class="textoMayusculas" />
							</td>
						</tr>
						<tr class="cde_es_trEmpresaSupervisadaPersonaNatural">
							<td><label>Nombres(*):</label></td>
							<td colspan="3">
								<input id="cde_es_txtNombres" type="text" style="width:442px;" name="nombre" value="${empresaSupervisada.nombre}" maxlength="50"  validate="[O][SL]" class="textoMayusculas"/>
								<label class="obligatorio">*</label>
							</td>
						</tr>
<!-- 						<tr class="cde_es_trEmpresaSupervisadaPersonaJuridica"> -->
<!-- 							<td><label>Razon Social(*):</label></td> -->
<!-- 							<td colspan="3"> -->
<!-- 								<input id="cde_es_txtRazonSocial" type="text" style="width:430px;" name="empresa.razonSocial"  -->
<%-- 									value="${empresaSupervisada.empresa.razonSocial}" /> --%>
<!-- 								<label class="obligatorio">*</label> -->
<!-- 							</td> -->
<!-- 						</tr> -->
						<tr class="cde_es_trEmpresaSupervisadaPersonaJuridica">
							<td><label>Nombre Comercial:</label></td>
							<td colspan="3">
								<input id="cde_es_txtNombreComercial" type="text" style="width:430px;" name="nombreComercial" maxlength="100" value="${empresaSupervisada.nombreComercial}" class="textoMayusculas"/>
							</td>
						</tr>
						<tr>
							<td><label>Telefono:</label></td>
							<td colspan="3">
								<input id="cde_es_txtTelefono" type="text" name="telefono" maxlength="9" value="${empresaSupervisada.telefono}" />
							</td>
						</tr>
						<tr>
							<td><label>CIIU Principal:</label></td>
							<td colspan="3">
								<input id="cde_es_txt_id_CIIU" type="hidden" name="ciiuPrincipal.idMaestroColumna" value="${empresaSupervisada.ciiuPrincipal.idMaestroColumna}" />
								<input id="cde_es_txt_cod_CIIU" type="hidden" name="ciiuPrincipal.codigo" value="${empresaSupervisada.ciiuPrincipal.codigo}" />								
								<input id="cde_es_txt_desc_CIIU" type="hidden" name="ciiuPrincipal.descripcion" value="${empresaSupervisada.ciiuPrincipal.descripcion}" />								
								<input id="cde_es_txtCIIU" type="text" style="width:442px;"  class="textoMayusculas" value="${empresaSupervisada.codigoYDescCiiu}"/>
							</td>
						</tr>						
<!-- 						<tr class="activo" style="display: none;"> -->
<!-- 							<td><label>Activo:</label></td> -->
<!-- 			                <td colspan="3"> -->
<%-- 	                  			<input id="cde_es_chkEmpresaActivo" type="checkbox" name="estado" ${empresaSupervisada.estado == '1' ? 'checked' : ''}> --%>
<!-- 	                  			<label for="cde_es_chkEmpresaActivo" class="checkbox"></label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
						<tr>
							<td colspan="4" style="height:10px;" id="obligatorio">(*) Campos Obigatorios</td>
						</tr>
						<tr>
							<td colspan="4" class="botones">
								<button id="cde_es_btnGuardarEmpresaSupervisada" type="submit" title="Guardar Empresa Supervisada" class="btnGuardar">Guardar</button>
								<button id="cde_es_btnCerrarDlgEmpresaSupervisada" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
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
				<button id="cde_es_btnConfirmacionGuardarEmpresaSupervisadaSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="cde_es_btnConfirmacionGuardarEmpresaSupervisadaNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
	</body>
</html>