<%-- 
    Document   : busquedaES
    Created on : 31/01/2014, 09:24:31 AM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<html>
	<head>
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/empresaSupervisada/dialog/busquedaES.js" />' charset="utf-8"></script>
	</head>
	<body>
		<input id="idDialogBusquedaEmpresaSupervisada" type="hidden" value="${idDialog}">
		<input id="listenerJsDialogBusquedaEmpresaSupervisada" type="hidden" value="${listenerJS}">
		<div id="${idDialog}">
			<fieldset style="width:700px;"> 
				<legend>Busqueda</legend>
				<table>
					<tr>
						<td><label>Tipo Documento:</label></td>
						<td>
							<select id="bsq_cmbTipoDocumento">
								<option value="">--Seleccione--</option>
								<c:forEach items="${listaTiposIdentificacion}" var="tipoIden">
									<option value="${tipoIden.idMaestroColumna}">${tipoIden.descripcion}</option>
								</c:forEach>
							</select>
						</td>
						<td><label>Número Documento:</label></td>
						<td><input id="bsq_txtNumeroDocumento" type="text"/></td>
					</tr>
					<tr>
						<td><label>Razón Social:</label></td>
						<td colspan="3">
							<input id="bsq_txtNombreMultiple" type="text" style="width:430px;"/>
						</td>
					</tr>
					<tr>
						<td colspan="4" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="4" class="botones">
							<button id="bsq_btnBuscarEmpresa" type="button" title="Buscar Empresa" class="btnBusquedaNormal">Buscar</button>
							<button id="bsq_btnSeleccionarEmpresa" type="button" title="Seleccionar Empresa" class="btnGuardar button_1 disabled" disabled="disabled">Seleccionar</button>
<!-- 							<button id="bsq_btnNuevaEmpresa" type="button" title="Nueva Empresa" class="btnNuevo">Nuevo</button> -->
							<button id="bsq_btnCerrarBusquedaEmpresa" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
						</td>
					</tr>
				</table>
			</fieldset>
			<br/>
			<fieldset>
				<legend>Resultados</legend>
				<table id="gridEmpresasSupervisadas"></table>
			</fieldset>
		</div>
	</body>
</html>