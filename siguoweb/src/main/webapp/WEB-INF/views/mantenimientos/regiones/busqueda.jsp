<%-- 
    Document   : mantenimiento
    Created on : 30/10/2013, 12:52:12 PM
    Author     : eortizg
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Mantenimiento de Regiones" scrollPanelTitle="Mantenimiento de Regiones">
	<jsp:attribute name="headArea">	
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/regiones/busqueda.js" />' charset="utf-8"></script>
		<style>
			.oculto{
				display: none;
			}
		</style>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">		
		<fieldset>
    		<legend>Búsqueda</legend>   
    		<form id="siguoRegSearch_form">
				<div>
					<table class="tableCenter">
						<tr>
							<td><label>Nombre: </label></td>
							<td colspan="3">
								<input id="siguoRegSearch_nombre" type="text" class="inputText" style="width:200px;"/>
								<button id="siguoRegSearch_btnBusquedaNormal" class="btnBusquedaNormal" type="button" ></button>
		    					&nbsp;
		    					<button id="siguoRegSearch_btnLimpiar" class="btnLimpiar" type="button" ></button>
		    					<button id="siguoRegSearch_dialogCrearButton">Crear</button>
							</td>	    				
							<td rowspan="4" style="width: 50px;"></td>
							<td>&nbsp;
								  				
							</td>
						</tr>							    				    				    							   				    		
					</table>
				</div>
			</form>
    	</fieldset>
    	<div id="siguoRegSearch_gridContenedor"></div>	
    	<div id="siguoRegSearch_divContextMenu"></div>
    	<div id="siguoUniMedSearch_dialogCrearRegion" title="Crear Región" style="display: none;" class="dialog">
			<jsp:include page ="/WEB-INF/views/mantenimientos/regiones/creacion.jsp"/>
		</div>  		
	</jsp:attribute>
</t:templateMantenimientos>
