<%-- 
    Document   : edit
    Created on : 04/11/2013, 04:49:23 PM
    Author     : eortizg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>    
    </head>
    <body>
    	<input type="hidden" value="${producto.id}" name="idProducto">    	
		<table>
<!-- 			<tr> -->
<!-- 				<td><span style="color:#2e6e9e; font-weight:bold;">Código :</span></td> -->
<!-- 				<td colspan="3"> -->
<%-- 					<input id="txtCodigo" type="text" class="inputText" style="width:200px;" readonly="true" value="${unidadMedidaDetalle.codigo}"/> --%>
<!-- 				</td>	    				 -->
<!-- 				<td rowspan="4" style="width: 50px;"></td> -->
<!-- 				<td> -->
<!-- 					&nbsp;					 -->
<!-- 				</td> -->
<!-- 			</tr> -->
			<tr>
				<td><span style="color:#2e6e9e; font-weight:bold;">Nombre corto:</span></td>
				<td colspan="3">
					<input id="txtNombreCorto" type="text" class="inputText" style="width:200px;" value="${producto.nombreCorto}"/>
				</td>	    				
				<td rowspan="4" style="width: 50px;"></td>
				<td>
					&nbsp;					
				</td>
			</tr>
			<tr>
				<td><span style="color:#2e6e9e; font-weight:bold;">Nombre largo:</span></td>
				<td colspan="4">
					<input id="txtNombreLargo" type="text" class="inputText" style="width:400px;" value="${producto.nombreLargo}"/>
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
				<td><span style="color:#2e6e9e; font-weight:bold;">Dedicado:</span></td>
				<td colspan="3">
					<form:select path="producto.dedicado" id="dedicado" >
							<form:option value="-1" label="- Seleccionar -" />									
							<form:options items="${estados}" itemValue="estado" itemLabel="estado" />
					</form:select>				
				</td>	    				
			</tr>
			<tr>
				<td><span style="color:#2e6e9e; font-weight:bold;">Activo:</span></td>
				<td colspan="3">
					<form:select path="producto.activo" id="estado" >
							<form:option value="-1" label="- Seleccionar -" />									
							<form:options items="${estados}" itemValue="estado" itemLabel="estado" />
					</form:select>				
				</td>	    				
			</tr>   				    			
		</table> 
	</body>
</html>
