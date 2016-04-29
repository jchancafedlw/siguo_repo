<%-- 
    Document   : modulo_datos_tecnicos_transporte_historico
    Created on : 04/04/2014, 11:48:28 AM
    Author     : lchancayauri
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<div id="divDatosTecnicosTransporteHistorico" >
	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/historico/modulos/moduloDatosTecnicosTransporteHistorico.js" />" charset="utf-8"></script>
	<fieldset id='fieldSetDatosTecnicosTransporteHistorico' class='classExpand'><legend>HISTORIAL DEL COMPONENTE DATOS TECNICOS TRANSPORTE</legend>
		<!-- Tabla Productos -->
		<table id='gridInformeTecnicoTransporteHistorico' class='tbHistorico'></table>
		 
	</fieldset>
	
</div>