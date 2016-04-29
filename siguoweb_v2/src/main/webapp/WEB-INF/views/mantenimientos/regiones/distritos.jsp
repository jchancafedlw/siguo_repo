<%-- 
    Document   : edit
    Created on : 04/11/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Editar Region" scrollPanelTitle="Editar Region">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/regiones/distritos.js" />' charset="utf-8"></script>
		<style>
			.oculto{
				display: none;
			}
		</style>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<div id="notify"></div>
		<form id="formDistritos">
		<fieldset>
			<legend>Distrito Por Región</legend>
			<input type="hidden" id="idRegion" name="idRegion" value="${region.id}"></input>
			<table style="width: 100%"   >
				<tr>
					<td>
						<label>
							Región: 
						</label>
					</td>
					<td>
						${region.nombre}
					</td>
					<td>
						<label>
							Jefe:
						</label>
					</td>
					<td colspan="4">
						${region.jefe}
					</td>
				</tr>
				<tr>	
					<td>
						<label>
							Departamento
						</label>
					</td>
					<td>
						<select	id="cmbDepartamentos" name="codigoDepartamento" class="ui-state-default">
							<option value="">--Seleccione--</option>
							<c:forEach items="${listaDepartamentos}" var="dep">
								<option value="${dep.codigoDepartamento}">${dep.descripcion}</option>
							</c:forEach>
						</select>
					</td>
					<td>
						<label>
							Provincia
						</label>
					</td>
					<td><div>
						<select style="width: 200px" id="cmbProvincias" name="codigoProvincia" class="ui-state-default">
							<option value="">--Seleccione--</option>														
						</select>
					</td>
					<td>
						<label>
							Distritos
						</label>
					</td>
					<td> <label>
						<select  style="width: 200px" id="cmbDistritos" name="codigoDistrito" class="ui-state-default">
							<option value="">--Seleccione--</option>													
						</select>
					</td>
					<td>
						<button id="btnAgregarDistrito2" class="btnNuevo" title="Agregar Distritos"></button>
						<button id="btnEliminarDistrito" class="btnEliminar" title="Eliminar Distritos"></button>
						<button id="btnBusquedaRegion" class="btnRegresar" type="button" title="Regresar a búsqueda Región"></button>
					</td>
				</tr>											
			</table> 
		</fieldset>
		</form>
		<br />
		<div id="gridContenedorDistritos"></div>
		<div id="dialogConfirmacion" title="Confirmación"  class="dialog">
		    <p> 
		    	<input type="hidden" id="comando" ></input>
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
