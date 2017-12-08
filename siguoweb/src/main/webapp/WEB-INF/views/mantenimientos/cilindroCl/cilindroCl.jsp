<!--  
* Resumen                        
* Objeto                 : cilindroCl.jsp
* Descripción            : Vista que contiene el listado de almacenamientos Cilindro CL.
* Fecha de Creación      : 18/10/2017.
* PR de Creación         : REQF-006 - BITMINDS.
* Autor                  : BITMINDS CONSULTORS SAC.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/cilindroCl/cilindroCl.js" />" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
	<body>
		<input type="hidden" id="correlativoCilindroCl" name="correlativoCilindroCl" value="">
		<input type="hidden" id="idCilindroClSel" name="idCilindroClSel" value="">
   		<div style="width: 460px;margin-left:1%;">
			<div class="fila  <c:if test="${tipo=='CO'}">display</c:if>" id="botonesDerecha"  style="margin-bottom:10px;text-align:right;">
				<!-- BITMINDS - FORZAR SALTAR SEGURIDAD - Inicio-->
        		<!--<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoAlmacenamiento" title="Nuevo" onclick=""/>-->
        		<input type="button" value="Nuevo" name="" class="btn_a btn_small" id="btnNuevoCilindroCl" title="Nuevo">
        		<!-- BITMINDS - FORZAR SALTAR SEGURIDAD - Fin-->
        	</div>
			<!-- <table id='gridContenedorTanqueGlp' style="width:98%;"></table>-->
			<table id="gridContainerCilindroCl"></table>
			<div id="divContextMenuCilindroCl"></div>
		
			<div id="divTagEnlacesCilindroCl" style="display:none;">
				<div id="divEnlaceTagConsultarCilindroCl">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarCilindroCl" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar Cilindro</span>
				</div>
				<div id="divEnlaceTagEditarCilindroCl">
					<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarCilindroCl" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar Cilindro</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarCilindroCl">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarCilindroCl" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar Cilindro</span>
				</div>
			</div>
		</div>
		<br/>		
		<div id="dialogMantenimientoCilindroCl" class="dialog" style="display:none;"></div>
	</body>
</html>  