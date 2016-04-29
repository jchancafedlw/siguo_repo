<%-- 
    Document   : edit
    Created on : 31/10/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateUnidadSupervisada pageTitle="Ver Región" scrollPanelTitle="Ver Región">
	<jsp:attribute name="headArea"> 
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/regiones/detalle2.js" />' charset="utf-8"></script>
		<style>
			.oculto{
				display: none;
			}
			#filtros .padding-left {
			    padding-left: 130px;
			}
		</style>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<input id="chkActivo"  name="activo" type="checkbox" >
		<label class="checkbox" for="chkActivo">Ejemplo de checkbox</label>
		<br />
		<button id="boton" class="button_1">prueba</button>
		
	</jsp:attribute>
</t:templateUnidadSupervisada>

