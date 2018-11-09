<%-- 
    Document   : mantenimiento
    Created on : 30/10/2013, 12:52:12 PM
    Author     : eortizg
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Mantenimiento de Macroregiones" scrollPanelTitle="Mantenimiento de Macroregiones">
	<jsp:attribute name="headArea">	
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/macroregiones/busqueda.js" />' charset="utf-8"></script>
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/macroregiones/creacion.js" />' charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">	
		<div id="notify"></div>	
		<fieldset>
    		<legend>Búsqueda</legend>
    		<form id="siguoMacRegSearch_form">   
				<div>
					<table class="tableCenter">					
						<tr>
							<td><span style="color:#2e6e9e; font-weight:bold;">Nombre: </span></td>
							<td colspan="3">
								<input id="siguoMacRegSearch_nombre" name="nombre" type="text" class="inputText" style="width:200px;"/>
								<button id="siguoMacRegSearch_btnBusquedaNormal" class="btnBusquedaNormal" type="button" ></button>
		    					&nbsp;
		    					<button id="siguoMacRegSearch_btnLimpiar" class="btnLimpiar" type="button" ></button>
		    					&nbsp;
		    					<button id="siguoMacRegSearch_btnNuevo" class="btnNuevo" type="button" ></button>
							</td>	    				
							<td rowspan="4" style="width: 50px;"></td>
							<td>&nbsp;
								  				
							</td>
						</tr>							    				    				    							   				    		
					</table>					
				</div>
			</form>
    	</fieldset>
    	<div id="siguoMacRegSearch_gridContenedor"></div>	
    	<div id="siguoMacRegSearch_divContextMenu"></div>  	
    	<div id="siguoMacRegSearch_dialogCrearMacroregion" title="Crear Macroregión" style="display: none;" class="dialog">
			<jsp:include page ="/WEB-INF/views/mantenimientos/macroregiones/creacion.jsp"/>
		</div>
		<div id="siguoMacRegSearch_dialogEditarMacroregion" title="Editar Macroregión" style="display: none;" class="dialog">			
		</div>			
	</jsp:attribute>
</t:templateMantenimientos>
