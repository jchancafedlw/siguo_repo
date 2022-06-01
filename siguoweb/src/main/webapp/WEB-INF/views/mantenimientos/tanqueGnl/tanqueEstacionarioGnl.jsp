<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/tanqueGnl/tanqueEstacionarioGnl.js" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
    	<style>	
			.display{display:none;}				
		</style>	
    </head>
	<body>  	
    	<input type="hidden" id="correlativoTanqueGnl" name="correlativoTanqueGnl" value="${correlativoAlmacenamiento}">
   		<div style="width: 610px;margin-left:1%;">
			<div class="fila  <c:if test="${tipo=='CO'}">display</c:if>" id="botonesDerecha"  style="margin-bottom:10px;text-align:right;width: 690px">
        		<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoTanqueEstacionarioGnl" title="Nuevo" onclick=""/>
        	</div>
			<table id='gridContenedorTanqueGnl' style="width:98%;"></table>
			<div id="divContextMenuTanqueGnl"></div>
			
			<div id="divTagEnlacesTanqueGnl" style="display:none;">
				<div id="divLinkTagConsultarTanqueEstacionarioGnl">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarTanqueEstacionarioGnl" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar Tanque</span>
				</div>
				<div id="divLinkTagEditarTanqueEstacionarioGnl">
					<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarTanqueEstacionarioGnl" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar Tanque</span>
		       	</div>
		       	<div id="divLinkTagEliminarTanqueEstacionarioGnl">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarTanqueEstacionarioGnl" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar Tanque</span>
				</div>
			</div>
		</div>
		<br/>
		<div id="dialogMantTanqueEstacionarioGnl" class="dialog" style="display:none;"></div>
    </body>
</html>
