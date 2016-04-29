<%-- 
    Document   : modulo_datos_empresa
    Created on : 04/04/2014, 11:48:28 AM
    Author     : lchancayauri
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<div id="divDatosTecnicosHistorico" >
	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/historico/modulos/moduloDatosTecnicosHistorico.js" />" charset="utf-8"></script>
	<fieldset id='fieldSetDatosTecnicosHistorico' class='classExpand'><legend>HISTORIAL DEL COMPONENTE DATOS TECNICOS</legend>
		<!-- Tabla Productos -->
		<table id='gridProductosComercialHistorico' class='tbHistorico'></table>
		
		<!-- Tabla Certificado Conformidad -->
		<table id='gridCertificadoConformidadHistorico' class='tbHistorico'></table>
		 
	</fieldset>
	
</div>

	

