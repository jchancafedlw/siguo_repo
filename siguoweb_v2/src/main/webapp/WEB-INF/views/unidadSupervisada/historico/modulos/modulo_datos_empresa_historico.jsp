<%-- 
    Document   : modulo_datos_empresa
    Created on : 21/03/2014, 05:12:28 PM
    Author     : lchancayauri
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<div id="divDatosEmpresaHistorico" >
	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/historico/modulos/moduloDatosEmpresaHistorico.js" />" charset="utf-8"></script>
	<fieldset id='fieldSetDatosEmpresaHistorico' class='classExpand'><legend>HISTORIAL DEL COMPONENTE DATOS EMPRESA SUPERVISADA</legend>
		<!-- Tabla Datos Generales Empresa -->
		<table id='gridDatosEmpresaHistorico' class='tbHistorico'></table>
		<ul id='contextMenuDatosEmpresaHistorico' style='display:none' >
		 	<li><a id='linkVerDireccionesEmpresaHistorico' data-icon='ui-icon-search' title='Ver Direcciones'>Ver Direcciones</a></li>
		</ul>
		 
		<!-- Tabla Direccion -->
		<table id='gridEmpresaDireccionHistorico' class='tbHistorico'></table>
		 
		<!-- Tabla Representante  Legal -->
		<table id='gridEmpresaRepresentanteLegalHistorico' class='tbHistorico'></table>
		 
	</fieldset>
<!-- 	<script type="text/javascript"> -->
	
<!-- 	</script> -->
<!-- 	<div id="dlgDireccionDatosEmpresaHistorico" > -->
<!-- 		dlgDireccionDatosEmpresaHistorico -->
<%-- 		<input type="text" id="txtIDES" value="${dto.id}"> --%>
<!-- 	</div> -->
	
</div>

	

