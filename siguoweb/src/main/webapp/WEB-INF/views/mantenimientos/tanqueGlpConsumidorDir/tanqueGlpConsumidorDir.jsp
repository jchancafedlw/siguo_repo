<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/tanqueGlpConsumidorDir/tanqueGlpConsumidorDir.js" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
    	<style>	
			.display{display:none;}				
		</style>	
    </head>
	<body>  	
		<input type="hidden" id="tipoPermiso" name="tipoPermiso" value="${tipoPermiso}" />
   		<div style="width: 610px;margin-left:1%;">
   		   	<c:if test="${tipoPermiso=='W'}"> 
			<div class="fila  <c:if test="${tipo=='CO'}">display</c:if>" id="botonesDerecha"  style="margin-bottom:10px;text-align:right;width: 690px">
        		<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoTanqueGlpConsumidorDir" title="Nuevo" onclick=""/>
        	</div>
        	</c:if>
			<table id='gridContenedorTanqueGlpConsumidorDir' style="width:98%;"></table>
			<div id="divContextMenuTanqueGlpConsumidorDir"></div>
			
			<div id="divTagEnlacesTanqueGlpConsumidorDir" style="display:none;">
				<div id="divLinkTagConsultarTanqueGlpConsumidorDir">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarTanqueGlpConsumidorDir" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar Tanque</span>
				</div>
				<c:if test="${tipoPermiso=='W'}"> 
				<div id="divLinkTagEditarTanqueGlpConsumidorDir">
					<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarTanqueGlpConsumidorDir" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar Tanque</span>
		       	</div>
		       	<div id="divLinkTagEliminarTanqueGlpConsumidorDir">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarTanqueGlpConsumidorDir" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar Tanque</span>
				</div>
		       	<div id="divLinkTagAccesorioTanqueGlpConsumidorDir">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-plus"></span>
		            <seg:enlaceTag id="linkAccesorioTanqueGlpConsumidorDir" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Accesorios</span>
				</div>
				</c:if>
			</div>
		</div>
		<br/>
		<div id="dialogMantTanqueGlpConsumidorDir" class="dialog" style="display:none;"></div>
		
		<div id="dialogAccesorioTanqueGlpConsumidorDir" class="dialog" style="display:none;"></div>
		
		<div id="dialogMantAccesorioTanqueGlpConsumidorDir" class="dialog" style="display:none;"></div>
    </body>
</html>
