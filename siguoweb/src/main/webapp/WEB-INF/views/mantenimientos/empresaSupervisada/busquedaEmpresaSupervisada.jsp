<%-- 
    Document   : busquedaES
    Created on : 31/01/2014, 09:24:31 AM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Mantenimiento de Unidades de Medida" scrollPanelTitle="Mantenimiento de Unidades de Medida">
	<jsp:attribute name="headArea">	
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/empresaSupervisada/busquedaEmpresaSupervisada.js" />' charset="utf-8"></script>
		<style>
			legend{
				padding-left: 5px; padding-right: 5px;
			}	   
				   
			.tituloSeparador {
				font-weight: bold;
				font-size: 1.2em;
			}
			
			.horizontalTableSpacer,.horizontalTableSpacer td {
				height: 10px;
			}
			
			.celdaNombreLargo {
				padding-right: 24px;
			}
			
			#busquedaAvanzadaUnidadSuperisada tr td.celdaNombreLargo {
				padding-right: 18px;
			}
			
			fieldset {
				margin: 10px;
			}
			
			label {
				padding-left: 10px;
			}
			
			.tableContainer {
				margin-left: 10px;
				margin-right: 10px;
			}
			
			.ui-pg-input {
				text-align: center;
			}
		
			#dialogCrearUnidadSupervisada .treeContainer,#dialogBuscarActividad .treeContainer
			{
				height: 300px;
				width: 800px;
				overflow: auto;
			}
		</style>	
	</jsp:attribute>
	<jsp:attribute name="bodyArea">	
		<div>
			<fieldset class="bsq_empresaSupervisada">
				<legend>Búsqueda</legend>
				<table style="margin: 0 auto">
					<tr class="horizontalTableSpacer">
	    				<td colspan="4"></td>
	    			</tr>
					<tr>
						<td><label>Tipo Documento : </label></td>
						<td>
							<select id="bsq_cmbTipoDocumento" style="width: 120px;">
								<option value="">--Seleccione--</option>
								<c:forEach items="${listaTiposIdentificacion}" var="tipoIden">
									<option value="${tipoIden.idMaestroColumna}">${tipoIden.descripcion}</option>
								</c:forEach>
							</select>
						</td>
						<td><label>Número Documento : </label></td>
						<td><input id="bsq_txtNumeroDocumento" type="text" style="width: 120px;"/></td>
					</tr>
					<tr>
						<td><label>Razón Social: </label></td>
						<td colspan="3" class="celdaNombreLargo">
							<input id="bsq_txtNombreMultiple" type="text" style="width:100%;"/>
						</td>
					</tr>					
				</table>
				<table style="margin: 0 auto">
	    			<tr class="horizontalTableSpacer">
	    				<td>
	    				</td>
	    			</tr>
	    			<tr>
	    			<td>
    					<button id="bsq_btnBuscarEmpresa" type="button" title="Buscar Empresa" class="btnBusquedaNormal">Buscar</button>
    					<button id="bsq_btnLimpiar" type="button" title="Limpiar" class="btnLimpiar">Limpiar</button>
<!-- 						<button id="bsq_btnSeleccionarEmpresa" type="button" title="Seleccionar Empresa" class="btnGuardar button_1 disabled" disabled="disabled">Seleccionar</button> -->
						<button id="bsq_btnNuevaEmpresa" type="button" title="Nueva Empresa" class="btnNuevo">Nuevo</button>
						
<!-- 						<button id="bsq_btnCerrarBusquedaEmpresa" type="button" title="Cancelar" class="btnCancelar">Cancelar</button> -->
    				</td>
	    			</tr>
	    			<tr class="horizontalTableSpacer">
	    				<td>
	    				</td>
	    			</tr>
	    		</table>	
			</fieldset>			
<!-- 			<fieldset> -->
<!-- 				<legend>Resultados</legend> -->
				<div id="bsq_gridContenedorEmpresasSupervisadas" class="tableContainer"></div>				
<!-- 			</fieldset> -->
		</div>
	</jsp:attribute>
</t:templateMantenimientos>