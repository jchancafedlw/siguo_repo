<%-- 
    Document   : modulo_datos_trazabilidad
    Created on : 21/02/2014, 03:41:12 PM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<script type="text/javascript"
	src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosTrazabilidad.js" />"
	charset="utf-8"></script>
<fieldset>
	<c:forEach items="${listaModulosPorActividad}" var="mxa"
		varStatus="status">
		<c:if test="${mxa.trazabilidad eq '1'}">
			<div
				style="float: left; margin-right: 5px; margin-bottom: 2px; height: 40px; display: table; vertical-align: middle;">
				<table
					style="width: 90px; display: table-cell; vertical-align: middle;">
					<tr>
						<td style="width: 18px;"><input id="chkTraza${mxa.orden}"
							type="checkbox" name="chkTraza"> <label
							for="chkTraza${mxa.orden}" class="checkbox"></label></td>
						<td><label for="chkTraza${mxa.orden}">${mxa.descripcionModulo}</label>
						</td>
					</tr>
				</table>
			</div>
		</c:if>
	</c:forEach>
	<div
		style="float: left; margin-right: 5px; margin-bottom: 2px; height: 40px; display: table; vertical-align: middle;">
		<table
			style="width: 65px; display: table-cell; vertical-align: middle;">
			<tr>
				<td style="width: 22px;">
					<input id="chkTrazaTodos" type="checkbox" name="chkTrazaTodos">
					<label for="chkTrazaTodos" class="checkbox"></label>
				</td>
				<td><label for="chkTrazaTodos">Todos</label></td>
			</tr>
		</table>
	</div>

	<div style="clear: both;"></div>
	<div id="divTrazabilidad"></div>

</fieldset>

