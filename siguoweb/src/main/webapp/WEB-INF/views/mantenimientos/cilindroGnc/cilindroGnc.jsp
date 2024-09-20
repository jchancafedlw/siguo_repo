<!--  
* Resumen                        
* Objeto                 : cilindroGnc.jsp
* Descripción            : Vista que contiene el listado de almacenamientos Cilindro GNC.
* Fecha de Creación      : 27/10/2021.
* PR de Creación         : REQF-001 - Techera.
* Autor                  : Techera.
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
    	<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/cilindroGnc/cilindroGnc.js" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
	<body>  	
    	<input type="hidden" id="correlativoCilindroGnc" name="correlativoCilindroGnc" value="">
		<input type="hidden" id="correlativoCilindroGncModulo" name="correlativoCilindroGnc" value="">
		<input type="hidden" id="idCilindroGncSel" name="idCilindroGncSel" value="">
   		<div style="width: 690px;margin-left:1%;">
   		<c:if test="${tipo=='MO'}">
			<div class="fila"   style="margin-bottom:10px;text-align:right;">
				<input type="button" value="Nuevo Módulo" name="" class="btn_a btn_small" id="btnNuevoModulo" title="Nuevo M&oacute;dulo">
				<!-- BITMINDS - FORZAR SALTAR SEGURIDAD - Inicio-->
        		<!--<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoAlmacenamiento" title="Nuevo" onclick=""/>-->
        		<input type="button" value="Nuevo Cilindro GNC" name="" class="btn_a btn_medium" id="btnNuevoCilindroGnc" title="Nuevo">
        		<!-- BITMINDS - FORZAR SALTAR SEGURIDAD - Fin-->
        	</div>
        	</c:if>
        	
			<!-- <table id='gridContenedorTanqueGlp' style="width:98%;"></table>-->
			<table id="gridContainerCilindroGnc"></table>
			<div id="divContextMenuCilindroGnc"></div>
			
			<div id="divTagEnlacesCilindroGnc" style="display:none;">
				<div id="divEnlaceTagConsultarCilindroGnc">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarCilindroGnc" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar Cilindro</span>
				</div>
				<div id="divEnlaceTagEditarCilindroGnc">
					<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarCilindroGnc" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar Cilindro</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarCilindroGnc">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarCilindroGnc" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar Cilindro</span>
				</div>
			</div>
		</div>
		<br/>
		<div id="dialogModuloCilindroGnc" class="dialog" style="display:none;"></div>
		<div id="dialogMantenimientoCilindroGnc" class="dialog" style="display:none;"></div>
    </body>
</html>
