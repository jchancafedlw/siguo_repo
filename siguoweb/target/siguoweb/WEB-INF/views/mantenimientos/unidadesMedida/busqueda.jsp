<%-- 
    Document   : mantenimiento
    Created on : 30/10/2013, 12:52:12 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Mantenimiento de Unidades de Medida" scrollPanelTitle="Mantenimiento de Unidades de Medida">
	<jsp:attribute name="headArea">			
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/unidadesMedida/busqueda.js" />' charset="utf-8"></script>
		<style>
			.siguoTblLayout td{
				padding-right :24px;
			}			
 			#celdaNombreLargo{ 
 				padding-right :12px; 
 			} 
			.siguoTblLayout .espacioIzquierda{
				padding-left : 12px;
			}
			.horizontalTableSpacer, .horizontalTableSpacer td{
				height: 10px;
			}
		</style>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">		
		<fieldset >
    		<legend>Búsqueda de Unidades de Medida</legend> 
    		<form id="siguoUniMedSearch_form">   
	   			<div>				
					<table style="margin: 0 auto" class="siguoTblLayout">
						<tr class="horizontalTableSpacer">
		    				<td colspan="4">
		    				</td>
		    			</tr>
						<tr>
		    				<td>
		    					<label>Código :</label>
		    				</td>
		    				<td>
		    					<input id="codigo" name="codigo" type="text" class="inputText" size="3" maxlength="3" style="width:100%;"/>		    					
		    				</td>	    				
		    				<td class="espacioIzquierda">
		    					<label>Nombre Corto :</label>	
		    				</td>
		    				<td>
		    					<input id="nombreCorto" name="nombreCorto" type="text" class="inputText" size="10" maxlength="10"  style="width:100%;"/>   					  		
		    				</td>		    				
		    			</tr>		    			
		    			<tr>
		    				<td><label>Nombre largo :</label></td>
		    				<td colspan="3">
		    					<input id="nombreLargo" name="nombreLargo" type="text" class="inputText" style="width:100%;"/>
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
			    				<button id="btnBusquedaNormal" class="btnGuardar" type="button" >Buscar</button>		    					
			   					<button id="btnLimpiar" class="btnLimpiar" type="button" >Limpiar</button>				    		
					    		<button id="dialogCrearButton" class="btnGuardar" type="button">Crear</button>
		    				</td>
		    			</tr>
		    			<tr class="horizontalTableSpacer">
		    				<td>
		    				</td>
		    			</tr>
		    		</table>		    		
	    		</div>	
    		</form>				    	
    	</fieldset>
    	<div id="gridContenedor"></div>	
    	<div id="divContextMenu"></div> 
    	<div id="createContainer"></div>    	
		<div id="editContainer"></div>				
	</jsp:attribute>
</t:templateMantenimientos>
