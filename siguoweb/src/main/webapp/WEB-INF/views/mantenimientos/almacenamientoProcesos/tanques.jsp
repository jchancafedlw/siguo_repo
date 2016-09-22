<!--  
* Resumen                        
* Objeto                 : tanques.jsp
* Descripción            : Vista que contiene el listado de tanques.
* Fecha de Creación      : 22/07/2016.
* PR de Creación         : OSINE_SFS-598-RSIS18.
* Autor                  : Hernán Torres.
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
    	<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/almacenamientoProcesos/tanques.js" />" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
    	<style>
			.display{display:none;}				
		</style>	
    </head>
	<body>
    	<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}">
    	<input type="hidden" id="accion" value="${accion}">
    	<input type="hidden" id="tipoCertificado" value="${certificado}">
    	<input type="hidden" id="correlativo" name="correlativo" value="${correlativo}">
   		<div style="width: 725px;margin-left:1%;">
			<div  class="fila <c:if test="${tipo=='CO'}">display</c:if>" id="botonesDerecha" style="margin-bottom:10px;text-align:right;">
        		<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoTanque" title="Nuevo" onclick=""/>
        	</div>
			<table id='gridContenedorTanques' style="width:98%;"></table>
			<div id="divContextMenuTanques"></div>
			
			<div id="divTagEnlacesTanques" style="display:none;">
				<div id="divEnlaceTagConsultarTanque">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarTanque" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar</span>
				</div>
		       	<div id="divEnlaceTagEditarTanque">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarTanque" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarTanque">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarTanque" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar</span>
				</div>
			</div>
		</div>
		<br/>
		<div id="dialogMantenimientoTanques" class="dialog" style="display:none;"></div>
		<div id="dialogMantenimientoCertificadosTanque" class="dialog" style="display:none;"></div>
    </body>
</html>
