<!--
* Resumen                        
* Objeto                 : tanquesGLP.jsp
* Descripción            : Vista que contiene el listado de almacenamientos tanques GLP.
* Fecha de Creación      : 26/09/2017.
* PR de Creación         : REQF-003 - BITMINDS.
* Autor                  : BITMINDS CONSULTORS.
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
    	<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/tanqueGlp/tanqueGlp.js" />" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
    	<style>	
			.display{display:none;}				
		</style>	
    </head>
	<body>  	
    	<input type="hidden" id="correlativoTanqueGlp" name="correlativoTanqueGlp" value="${correlativoAlmacenamiento}">
   		<div style="width: 610px;margin-left:1%;">
			<div class="fila  <c:if test="${tipo=='CO'}">display</c:if>" id="botonesDerecha"  style="margin-bottom:10px;text-align:right;">
				<!-- BITMINDS - FORZAR SALTAR SEGURIDAD - Inicio-->
        		<!--<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoAlmacenamiento" title="Nuevo" onclick=""/>-->
        		<input type="button" value="Nuevo" name="" class="btn_a btn_small" id="btnNuevoTanqueGLP" title="Nuevo">
        		<!-- BITMINDS - FORZAR SALTAR SEGURIDAD - Fin-->
        	</div>
			<table id='gridContenedorTanqueGlp' style="width:98%;"></table>
			<div id="divContextMenuTanqueGlp"></div>
			
			<div id="divTagEnlacesTanqueGlp" style="display:none;">
				<div id="divEnlaceTagConsultarTanqueGlp">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarTanqueGlp" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar Tanque</span>
				</div>
				<div id="divEnlaceTagEditarTanqueGlp">
					<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarTanqueGlp" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar Tanque</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarTanqueGlp">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarTanqueGlp" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar Tanque</span>
				</div>
			</div>
		</div>
		<br/>
		<div id="dialogMantenimientoTanqueGlp" class="dialog" style="display:none;"></div>
    </body>
</html>
