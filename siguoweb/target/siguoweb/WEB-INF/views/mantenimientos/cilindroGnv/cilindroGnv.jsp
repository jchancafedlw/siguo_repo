<!--  
* Resumen                        
* Objeto                 : cilindroGnv.jsp
* Descripción            : Vista que contiene el listado de almacenamientos Cilindro GNV.
* Fecha de Creación      : 11/10/2017.
* PR de Creación         : REQF-005 - BITMINDS.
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
    	<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/cilindroGnv/cilindroGnv.js" />" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
	<body>  	
    	<input type="hidden" id="correlativoCilindroGnv" name="correlativoCilindroGnv" value="">
		<input type="hidden" id="correlativoCilindroGnvModulo" name="correlativoCilindroGnv" value="">
		<input type="hidden" id="idCilindroGnvSel" name="idCilindroGnvSel" value="">
   		<div style="width: 690px;margin-left:1%;">
			<div class="fila  <c:if test="${tipo=='CO'}">display</c:if>" id="botonesDerecha"  style="margin-bottom:10px;text-align:right;">
				<input type="button" value="Nuevo Módulo" name="" class="btn_a btn_small" id="btnNuevoModulo" title="Nuevo Módulo">
				<!-- BITMINDS - FORZAR SALTAR SEGURIDAD - Inicio-->
        		<!--<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoAlmacenamiento" title="Nuevo" onclick=""/>-->
        		<input type="button" value="Nuevo Cilindro Gnv" name="" class="btn_a btn_medium" id="btnNuevoCilindroGnv" title="Nuevo">
        		<!-- BITMINDS - FORZAR SALTAR SEGURIDAD - Fin-->
        	</div>
			<!-- <table id='gridContenedorTanqueGlp' style="width:98%;"></table>-->
			<table id="gridContainerCilindroGnv"></table>
			<div id="divContextMenuCilindroGnv"></div>
			
			<div id="divTagEnlacesCilindroGnv" style="display:none;">
				<div id="divEnlaceTagConsultarCilindroGnv">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarCilindroGnv" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar Cilindro</span>
				</div>
				<div id="divEnlaceTagEditarCilindroGnv">
					<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarCilindroGnv" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar Cilindro</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarCilindroGnv">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarCilindroGnv" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar Cilindro</span>
				</div>
			</div>
		</div>
		<br/>
		<div id="dialogModuloCilindroGnv" class="dialog" style="display:none;"></div>
		<div id="dialogMantenimientoCilindroGnv" class="dialog" style="display:none;"></div>
    </body>
</html>
