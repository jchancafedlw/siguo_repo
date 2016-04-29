<%-- 
    Document   : modulo_datos_empresa
    Created on : 22/01/2014, 05:12:28 PM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosEmpresa.js" />" charset="utf-8"></script>
    	<script type="text/javascript" src="http://maps.googleapis.com/maps/api/js?key=AIzaSyDFfGainApdvh_KW3JqPQhr0HR4g_H3Jn4&sensor=false" ></script>
    </head>
    <body>
    	<input type="hidden" id="path" value="" />
    	<div id="containerDlgBusquedaSunat"></div>
    	<div id="containerDlgBusquedaEmpresa"></div>
    	<div id="containerDlgCreacionDetalleEdicionEmpresa"></div>
    	<div id="containerDlgCreacionDetalleEdicionDireccion"></div>
    	<div id="containerDlgCreacionDetalleEdicionCoordenada"></div>
    	<div id="containerDlgCreacionDetalleEdicionRepresentanteLegal"></div>
<!--     	<div id="dialogHistorialEmpresa" title="Historial Empresa de Unidad"> -->
<!--     		<table id="gridHistorialEmpresaSupervisada"></table> -->
<!--     	</div> -->
    	<fieldset>   
<!-- 			<legend >Datos Empresa de la Unidad</legend> -->
			<div style="float:left; width:55%;">
				<fieldset class="fsetBusqueda">
					<legend>Búsqueda Empresa</legend>
					<table class="tblFormulario tblBusqueda">
						<tr>
							<td><label for="tipoDocumento">Tipo Documento:</label></td>
							<td>
								<input id="rdRuc" type="radio" name="tipoDocumento" value="RUC" checked="checked"/>
								<label for="rdRuc" class="radio">RUC</label>
							</td>
							<td>
								<input id="rdDni" type="radio" name="tipoDocumento" value="DNI"/>
								<label for="rdDni" class="radio">DNI</label>
							</td>
							<td>
								<input id="rdOtro" type="radio" name="tipoDocumento" value="Otros"/>
								<label for="rdOtro" class="radio">CE</label>
							</td>
							<td>
								<button id="btnBuscarEmpresa" name="btnBuscarEmpresa" type="button" title="Buscar Empresa" class="btnBusquedaNormal">Buscar</button>
							</td>
						</tr>
						<tr>
							<td ><label for="txtNumeroDocumento">Número Documento:</label></td>
							<td colspan="4">
								<input id="aucNumeroDocumento" name="txtNumeroDocumento" type="text" style="width: 260px;"/>
							</td>
						</tr>
					</table>
				</fieldset>
			</div>
			<div style="float:right; width:42%;">
				<fieldset class="fsetNuevo">
					<legend>¿Desea crear una nueva empresa?</legend>
					<table class="tblFormulario tblBusqueda">
						<tr>
							<td style="width:200px;">
								<input id="rdSunatReniec" type="radio" name="fuente" value="SUNAT/RENIEC" checked="checked"/>
								<label for="rdSunatReniec" class="radio">Datos desde SUNAT</label>
							</td>
							<td style="height:27px;">	
							</td>
						</tr>
						<tr>
							<td>
								<input id="rdManual" type="radio" name="fuente" value="Manual"/>
								<label for="rdManual" class="radio">Datos ingreso manual</label>
							</td>
							<td>
								<button id="btnNuevaEmpresa" name="btnNuevaEmpresa" type="button" title="Nueva Empresa" 
									class="btnNuevo">Nuevo</button>
							</td>
						</tr>
					</table>
				</fieldset>
			</div>
			<div style="clear:both; height:20px;"></div>
			
			<table id="gridEmpresaSupervisada"></table>
			<ul id='contextMenuEmpresaSupervisada' style="display: none;">
				<li><a id='linkVerEmpresa' data-icon='ui-icon-search' title='Ver Empresa'>Detalle</a></li>
				<li class='menuItemEditar'><a id='linkEditarEmpresa' data-icon='ui-icon-pencil' title='Editar Empresa'>Edición</a></li>
<!-- 				<li><a id='linkVerHistorialEmpresa' data-icon='ui-icon-contact' title='Ver Historial Empresa'>Historial</a></li> -->
			</ul>
			
    		<hr class="ui-separator ui-state-default ui-corner-all"/>
    		<table class="tblFormulario">
    			<tr>
    				<td style="width:120px;"><label>Dirección Empresa Supervisada:</label></td>
    				<td>
    					<button id="btnNuevaDireccionEmpresa" name="btnNuevaDireccionEmpresa" type="button" title="Nueva Dirección" 
    						class="btnNuevo">Nuevo</button>
    				</td>
    			</tr>
    		</table>
    		<table id="gridDireccionesEmpresa"></table>
			<ul id='contextMenuDireccionesEmpresa' style="display: none;">
				<li><a id='linkVerDireccionEmpresa' data-icon='ui-icon-search' title='Ver Direccion Empresa'>Detalle Dirección</a></li>
				<li class='menuItemEditar'><a id='linkEditarDireccionEmpresa' data-icon='ui-icon-pencil' title='Editar Direccion Empresa'>Editar Dirección</a></li>
<!-- 				<li><a id='linkVerCoordenadaDireccionEmpresa' data-icon='ui-icon-search' title='Ver Coordenada'>Detalle Coordenada</a></li> -->
				<li class='menuItemEditar'><a id='linkEditarCoordenadaDireccionEmpresa' data-icon='ui-icon-pencil' title='Editar Coordenada'>Editar Coordenada</a></li>
				<li class='menuItemEditar'><a id='linkEliminarDireccionEmpresa' data-icon='ui-icon-trash' title='Eliminar Direccion Empresa'>Eliminar Dirección</a></li>
			</ul>
			
			<hr class="ui-separator ui-state-default ui-corner-all"/>
			<table class="tblFormulario">
				<tr>
					<td style="width:120px;"><label>Representante Legal:</label></td>
					<td>
						<button id="btnNuevoRepresentanteLegal" name="btnNuevoRepresentanteLegal" type="button" title="Nuevo Representante Legal" 
							class="btnNuevo">Nuevo</button>
					</td>
				</tr>
			</table>
			<table id="gridRepresentantesLegal"></table>
			<ul id='contextMenuRepresentantesLegal' style="display: none;">
				<li><a id='linkVerRepresentanteLegal' data-icon='ui-icon-search' title='Ver Representante Legal'>Detalle</a></li>
				<li class='menuItemEditar'><a id='linkEditarRepresentanteLegal' data-icon='ui-icon-pencil' title='Editar Representante Legal'>Edición</a></li>
				<li class='menuItemEditar'><a id='linkEliminarRepresentanteLegal' data-icon='ui-icon-trash' title='Eliminar Representante Legal'>Eliminar</a></li>
			</ul>
			
		</fieldset>
		
		<div id="dialogConfirmacionEliminarDireccionEmpresa" title="Confirmación" style="display: none;" class="dialog">
			<input type="hidden" id="dcede_idDireccion" ></input>
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="dcede_mensaje">¿Está Seguro de eliminar la Dirección de Empresa?</label>
			</p>
			<div class="botones">
				<button id="dcede_btnConfirmacionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button id="dcede_btnConfirmacionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>
		
		<div id="dialogConfirmacionEliminarRepresentanteLegal" title="Confirmación" style="display: none;" class="dialog">
			<input type="hidden" id="dcerl_idRepresentante" ></input>
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="dcerl_mensaje">¿Está Seguro de eliminar el Representante Legal?</label>
			</p>
			<div class="botones">
				<button id="dcerl_btnConfirmacionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button id="dcerl_btnConfirmacionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>
    </body>
</html>
