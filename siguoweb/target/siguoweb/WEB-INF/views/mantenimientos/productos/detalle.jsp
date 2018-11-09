<%-- 
    Document   : edit
    Created on : 31/10/2013, 04:49:23 PM
    Author     : eortizg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<table>
	<tr>
		<td><span style="color:#2e6e9e; font-weight:bold;">Código :</span></td>
		<td colspan="3">
			<input id="txtCodigo" type="text" class="inputText" style="width:200px;" readonly="readonly" value="${productoDetalle.codigo}"/>
		</td>	    				
		<td rowspan="4" style="width: 50px;"></td>
		<td>
			&nbsp;					
		</td>
	</tr>
	<tr>
		<td><span style="color:#2e6e9e; font-weight:bold;">Nombre corto:</span></td>
		<td colspan="3">
			<input id="txtNombreCorto" type="text" class="inputText" style="width:200px;" readonly="readonly" value="${productoDetalle.nombreCorto}"/>
		</td>	    				
		<td rowspan="4" style="width: 50px;"></td>
		<td>
			&nbsp;					
		</td>
	</tr>
	<tr>
		<td><span style="color:#2e6e9e; font-weight:bold;">Nombre largo:</span></td>
		<td colspan="4">
			<input id="txtNombreLargo" type="text" class="inputText" style="width:400px;" readonly="readonly" value="${productoDetalle.nombreLargo}"/>
		</td>	    				
	</tr>
	<tr>
		<td><span style="color:#2e6e9e; font-weight:bold;">Tipo:</span></td>
		<td colspan="4">
			<select>
				<option value="TIPO1">TIPO1</option>
				<option value="TIPO2">TIPO2</option>
				<option value="TIPO3">TIPO3</option>
				<option value="TIPO4">TIPO4</option>
			</select>
		</td>	    				
	</tr>
	<tr>
		<td><span style="color:#2e6e9e; font-weight:bold;">Grupo:</span></td>
		<td colspan="4">
			<select>
				<option value="GRUPO1">GRUPO1</option>
				<option value="GRUPO2">GRUPO2</option>
				<option value="GRUPO3">GRUPO3</option>
				<option value="GRUPO4">GRUPO4</option>
			</select>
		</td>	    				
	</tr>
	<tr>
		<td><span style="color:#2e6e9e; font-weight:bold;">Dedicado:</span></td>
		<td colspan="4">
			<input id="dedicado" type="text" class="inputText" style="width:400px;" readonly="readonly" value="${productoDetalle.dedicado}"/>				
		</td>	    				
	</tr>
	<tr>
		<td><span style="color:#2e6e9e; font-weight:bold;">Activo:</span></td>
		<td colspan="4">
			<input id="activo" type="text" class="inputText" style="width:400px;" readonly="readonly" value="${productoDetalle.activo}"/>				
		</td>	    				
	</tr>	    				    			
</table> 

