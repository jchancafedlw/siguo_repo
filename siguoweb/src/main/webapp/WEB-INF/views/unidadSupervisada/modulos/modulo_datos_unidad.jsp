<%-- 
    Document   : modulo_datos_unidad
    Created on : 22/01/2014, 05:12:28 PM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosUnidad.js" />" charset="utf-8"></script>
    </head>
    <body>
    <div id="containerDlgCreacionDetalleEdicionCoordenadaUnidad"></div>
		<fieldset>			   
<%-- 			<input type="text" id="idUnidadSupervisadaMant2" value="${pageContext.request.contextPath}/images/optimus.jpg"></input> --%>
<%-- 			<input type="hidden" id="idUnidadSupervisadaMant" value="${idUnidadSupervisadaMant}"></input> --%>
<!-- 			<legend >Datos de la Unidad</legend> -->
			<form id="formDatosUnidadSupervisada">
				<input type="hidden" name="idActividad" value="${actividad.idActividad}" />
				<input type="hidden" id="du_idUnidadSupervisada" name="idUnidadSupervisada"  />
				<input type="hidden" id="du_codigoOsinergmin" name="codigoOsinergmin" value="${codigoOsinergmin}" />
				<table class="tblFormulario">
					<tr>
						<td rowspan="4" class="fotoPrincipal">
							<a id="fotoPrincipal" href="${ (actividadConfiguracion.tipoActividad == 'LOCAL') ? '/siguoweb/images/grifo.jpg' : pageContext.request.contextPath }${(actividadConfiguracion.tipoActividad == 'TRANSPORTE')?'/siguoweb/images/optimus.jpg':''}">
								<img src="${ (actividadConfiguracion.tipoActividad == 'LOCAL') ? '/siguoweb/images/grifo.jpg' : pageContext.request.contextPath}${(actividadConfiguracion.tipoActividad == 'TRANSPORTE')?'/siguoweb/images/optimus.jpg':''}" 
									width="140" height="130" alt="Frontis del local" title="Frontis"/>
							</a>
						</td>
						<td><label>Código Osinergmin:</label></td>
						<td>
							<input id="du_codOsinergmin" name="codigoOsinergmin" type="text" value="${codigoOsinergmin}" disabled="disabled">
							&nbsp;
							<button id="btnGuardarDatosUnidad" name="btnGuardarDatosUnidad" type="button" title="Guardar" class="btnGuardar">Guardar</button>
						</td>
					</tr>
					<tr>
						<td><label>Razón Social:</label></td>
						<td><input id="du_nombreComercial" name="nombreUnidad" type="text" value="${nombreComercial}" style="width:300px;"></td>
					</tr>
					<tr>
						<td><label>Actividad:</label></td>
						<td><input type="text" style="width:723px;" value="${actividad.codigo} - ${actividad.nombre}" disabled="disabled"></td>
					</tr>
					<tr>
						<td><label>Estado Actividad:</label></td>
						<td>
							<select id="du_estadoActividad" name="estado" disabled="disabled">
								<option value="">--Seleccione--</option>
								<option value="1" selected="selected">HABILITADO</option>
								<option value="0">INHABILITADO</option>
<!-- 								<option value="SUSPENDIDO">SUSPENDIDO</option> -->
							</select>
						</td>
					</tr>
					<tr>
		  				<td><label>Observaciones:</label></td>
		  				<td colspan="2" style="padding-right: 16px;">
		  					<textarea id="du_observaciones" name="observaciones" rows="5" style="width:830px;">${observaciones}</textarea>
		  				</td>
		  			</tr>
				</table>
			</form>
<!-- 			<div> -->
<!-- 				<table class="centerTable">	 -->
<!-- 					<tr class="horizontalTableSpacer">					 -->
<!-- 					</tr> -->
<!-- 					<tr> -->
<!-- 						<td>	 -->
<!-- 							<button id="btnGuardarDatosUnidad" name="btnGuardarDatosUnidad" type="button" title="Guardar" class="btnGuardar">Guardar</button> -->
<!-- 						</td> -->
<!-- 					</tr> -->
<!-- 					<tr class="horizontalTableSpacer">					 -->
<!-- 					</tr> -->
<!-- 				</table> -->
<!-- 			</div> -->			
			<table class="tblFormulario">
				<tr style="height:10px;"></tr>
				<tr>
					<td style="width:120px;"><label id="lblDireccion"></label></td>
					<td>
						<button id="btnNuevaDireccionUnidad" name="btnNuevaDireccionUnidad" type="button" title="Nueva Dirección" 
							class="btnNuevo">Nuevo</button>
					</td>
				</tr>
			</table>
			<table id="gridDireccionesUnidad"></table>
			<ul id='contextMenuDireccionesUnidad' >
				<li><a id='linkVerDireccionUnidad' data-icon='ui-icon-search' title='Ver Direccion Unidad'>Detalle</a></li>
				<li class='menuItemEditar'><a id='linkEditarDireccionUnidad' data-icon='ui-icon-pencil' title='Editar Direccion Unidad'>Edición</a></li>
				<li class='menuItemEditar'><a id='linkEditarCoordenadaDireccionUnidad' data-icon='ui-icon-pencil' title='Editar Coordenada'>Editar Coordenada</a></li>
				<li class='menuItemEditar'><a id='linkEliminarDireccionUnidad' data-icon='ui-icon-trash' title='Eliminar Direccion Unidad'>Eliminar</a></li>
				
							
			</ul>	
		</fieldset>
		<div id="dialogConfirmacionEliminarDireccionUnidad" title="Confirmación" style="display: none;" class="dialog">
			<input type="hidden" class="hidden_idDireccionUnidad" ></input>
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label class="mensaje">¿Está Seguro de eliminar la Dirección de Unidad?</label>
			</p>
			<div class="botones">
				<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>
		<div id="dialogConfirmacionGuardarDatosUnidad" title="Confirmación" style="display: none;" class="dialog">			
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label class="mensaje">¿Está seguro de guardar la Unidad Supervisada?</label>
			</p>
			<div class="botones">
				<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>
    </body>
</html>
