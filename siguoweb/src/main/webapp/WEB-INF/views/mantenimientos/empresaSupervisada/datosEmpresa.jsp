<%-- 
    Document   : busquedaES
    Created on : 31/01/2014, 09:24:31 AM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<form id="formNuevaEmpresaSupervisada">
	<fieldset>
	<div>
		<table style="margin: 0 auto" border="0" >
			<tr class="horizontalTableSpacer">
   				<td colspan="6"></td>
   			</tr>
			<tr>
				<td><label>Tipo Documento:</label></td>
				<td>
					<select id="new_de_cmbTipoDocumento" name="tipoIdentificacion" >
						<option value="">--SELECCIONE--</option>
						<c:forEach items="${listaTiposIdentificacion}" var="tipoIden">
							<option value="${tipoIden.idMaestroColumna}">${tipoIden.codigo}</option>
						</c:forEach>
				   </select>
<!-- 				   <label class="obligatorio">*</label> -->
				</td>
				<td><label>Número Documento:</label></td>
				<td>
					<input id="new_de_txtNumeroDocumento" type="text" name="numeroIdentificacion"/>
<!-- 					<label class="obligatorio">*</label> -->
				</td>	
				<td colspan="2">
					<button id="new_de_btnImportarSunat" type="button" style="width: 160px;" title="Importar desde SUNAT" class="btnNuevo">Importar de SUNAT</button>
				</td>			
			</tr>
			<tr class="new_trEmpresaSupervisadaPersonaNatural">
				<td><label>Nombres:</label></td>
				<td>
					<input id="new_de_txtNombres" type="text" name="nombre"/>
<!-- 					<label class="obligatorio">*</label> -->
				</td>
				<td><label>Apellido Paterno:</label></td>
				<td>
					<input id="new_de_txtApellidoPaterno" type="text" name="apellidoPaterno"/>
<!-- 					<label class="obligatorio">*</label> -->
				</td>
				<td><label>Apellido Materno :</label></td>
				<td>
					<input id="new_de_txtApellidoMaterno" type="text" name="apellidoMaterno"/>
<!-- 					<label class="obligatorio">*</label> -->
				</td>
			</tr>			
			<tr class="new_trEmpresaSupervisadaPersonaJuridica">
				<td><label>Razón Social:</label></td>
				<td colspan="5" class="celdaNombreLargo">
					<input id="new_de_txtRazonSocial" type="text" style="width:100%;" name="razonSocial"/>
<!-- 					<label class="obligatorio">*</label> -->
				</td>
			</tr>
			<tr class="new_trEmpresaSupervisadaPersonaJuridica">
				<td><label>Nombre Comercial:</label></td>
				<td colspan="5" class="celdaNombreLargo">
					<input id="new_de_txtNombreComercial" type="text" style="width: 100%;" name="nombreComercial"/>
				</td>
			</tr>
			<tr>
				<td><label>Teléfono:</label></td>
				<td colspan="3">
					<input id="new_de_txtTelefono" type="text" name="telefono"/>
				</td>
			</tr>	
			<tr class="horizontalTableSpacer">
   				<td colspan="6"></td>
   			</tr>				
		</table>
<!-- 		<table style="margin: 0 auto"> -->
<!-- 			<tr class="horizontalTableSpacer"> -->
<!--    				<td></td> -->
<!--    			</tr> -->
<!-- 			<tr> -->
<!-- 				<td class="botones"> -->
<!-- 					<button id="new_btnCrearEmpresaSupervisada" type="button" title="Crear Empresa Supervisada" class="btnGuardar">Guardar</button> -->
<!-- 					<button id="new_btnCerrarNuevaEmpresaSupervisada" type="button" title="Cancelar" class="btnCancelar">Cancelar</button> -->
<!-- 				</td> -->
<!-- 			</tr> -->
<!-- 			<tr class="horizontalTableSpacer"> -->
<!--    				<td></td> -->
<!--    			</tr> -->
<!-- 		</table> -->
	</div>
	</fieldset>
<%-- 	<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div> --%>
</form>