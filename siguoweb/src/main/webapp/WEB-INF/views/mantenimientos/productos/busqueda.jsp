<%-- 
    Document   : mantenimiento
    Created on : 30/10/2013, 12:52:12 PM
    Author     : eortizg
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Mantenimiento de Productos" scrollPanelTitle="Mantenimiento de Productos">
	<jsp:attribute name="headArea">	
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/productos/producto.js" />' charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<fieldset>
    		<legend>Búsqueda</legend>    					
				<table style="width: 100%">
	    			<tr>
	    				<td><span style="color:#2e6e9e; font-weight:bold;">Nombre corto :</span></td>
	    				<td colspan="3">
	    					<input id="txtNombreCorto" type="text" class="inputText" style="width:200px;"/>
	    				</td>	    				
	    				<td rowspan="4" style="width: 50px;"></td>
	    				<td>
	    					&nbsp;  				
	    				</td>
	    			</tr>
	    			<tr>
	    				<td><span style="color:#2e6e9e; font-weight:bold;">Nombre largo :</span></td>
	    				<td colspan="3">
	    					<input id="txtNombreLargo" type="text" class="inputText" style="width:400px;"/>
	    				</td>
	    				<td>
	    					&nbsp;
	    				</td>
	    			</tr>	
	    			<tr>
	    				<td><span style="color:#2e6e9e; font-weight:bold;">Tipo :</span></td>
	    				<td colspan="3">
	    					<select>
	    						<option value="TIPO1">TIPO1</option>
	    						<option value="TIPO2">TIPO2</option>
	    						<option value="TIPO3">TIPO3</option>
	    						<option value="TIPO4">TIPO4</option>
	    					</select>
	    				</td>
	    				<td>
	    					&nbsp;
	    				</td>
	    			</tr>	
	    			<tr>
	    				<td><span style="color:#2e6e9e; font-weight:bold;">Grupo :</span></td>
	    				<td colspan="3">
	    					<select>
	    						<option value="TIPO1">GRUPO1</option>
	    						<option value="TIPO2">GRUPO2</option>
	    						<option value="TIPO3">GRUPO3</option>
	    						<option value="TIPO4">GRUPO4</option>
	    					</select>
	    				</td>
	    				<td>
	    					&nbsp;
	    				</td>
	    			</tr>    				    				    		
	    			<tr>
	    				<td colspan="5" align="center">  					
	    					<button id="btnBusquedaNormal" type="button" style="width: 130px;">Buscar</button>	    					
	    					<button id="btnNuevo" type="button" style="width: 130px;">Nuevo</button>
	    				</td>
	    			</tr>  
	    			 				    			
	    		</table>				    	
    	</fieldset>
    	<div id="gridContenedor"></div>	    		
		
    	<div id="dialogDetalleProducto" class="dialog" title="Detalle Producto" style="display: none;">     			    		  	     -->
		</div>
		<div id="dialogProducto" class="dialog" style="display: none;">         
		</div>
		<div id="confirmacionRegistro" class="dialog" style="display: none;" title="Registro">
			<p>
				¿Está seguro de registrar estos cambios?
			</p>
		</div>
	</jsp:attribute>
</t:templateMantenimientos>
