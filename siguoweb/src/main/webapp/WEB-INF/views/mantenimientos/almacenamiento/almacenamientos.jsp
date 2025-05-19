<!--  
* Resumen                        
* Objeto                 : almacenamientos.jsp
* Descripción            : Vista que contiene el listado de almacenamientos.
* Fecha de Creación      : 24/08/2016.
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
    	<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/almacenamiento/almacenamientos.js" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
    	<style>	
			.display{display:none;}				
		</style>	
    </head>
	<body>
		<input type="hidden" id="tipoPermiso" name="tipoPermiso" value="${tipoPermiso}" />
   		<div style="width: 635px;margin-left:1%;">
   		   	<c:if test="${tipoPermiso=='W'}"> 
			<div class="fila  <c:if test="${tipo=='CO'}">display</c:if>" id="botonesDerecha"  style="margin-bottom:10px;text-align:right;">
        		<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoAlmacenamiento" title="Nuevo" onclick=""/>
        	</div>
        	</c:if>
			<table id='gridContenedorAlmacenamiento' style="width:98%;"></table>
			<table id='gridContenedorAlmacenamientoTemp' style="width:98%;margin-top:10px"></table>
			
			<div id="divContextMenuAlmacenamiento"></div>
			<div id="divContextMenuAlmacenamientoTemp"></div>
			
			<div id="divTagEnlacesAlmacenamiento" style="display:none;">
			
				<div id="divEnlaceTagConsultarAlmacenamiento">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarAlmacenamiento" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar Tanque</span>
				</div>
			<c:if test="${tipoPermiso=='W'}"> 
				<div id="divEnlaceTagEditarAlmacenamiento">
					<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarAlmacenamiento" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar Tanque</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarAlmacenamiento">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarAlmacenamiento" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar Tanque</span>
				</div>
				<div id="divEnlaceTagAgregarCompartimiento">					
						<span class="pui-menuitem-icon ui-icon ui-icon-plus"></span>
		            <seg:enlaceTag id="linkAgregarCompartimiento" code="IN" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Agregar Compartimiento</span>
				</div>
			</c:if>
			</div>
		
		<!-- Division Temporales -->
		
		<div id="divTagEnlacesAlmacenamientoTemp" style="display:none;">
							
		       	<div id="divEnlaceTagConsultarAlmacenamientoTemp">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarAlmacenamientoTemp" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar Tanque</span>
				</div>
		       	<c:if test="${tipoPermiso=='W'}"> 
				<div id="divEnlaceTagEditarAlmacenamientoTemp">
					<span class="pui-menuitem-icon ui-icon ui-icon-plus"></span>
		            <seg:enlaceTag id="linkEditarAlmacenamientoTemp" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Migrar a SIGUO</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarAlmacenamientoTemp">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarAlmacenamientoTemp" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar Tanque</span>
				</div>
				<div id="divEnlaceTagAgregarCompartimientoTemp">					
						<span class="pui-menuitem-icon ui-icon ui-icon-plus"></span>
		            <seg:enlaceTag id="linkAgregarCompartimientoTemp" code="IN" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Agregar Compartimiento</span>
				</div>
				</c:if>
			</div>
		</div>
		<br/>
		<div id="dialogMantenimientoAlmacenamiento" class="dialog" style="display:none;"></div>
		<div id="dialogMantenimientoCompartimiento" class="dialog" style="display:none;"></div>
		<div id="dialogMantenimientoProductoCompartimiento" class="dialog" style="display:none;"></div>
		<div id="dialogBuscarProductosCompartimiento" class="dialog" style="display:none;"></div>
		<div id="dialogBuscarProductosCompartimientoMC" class="dialog" style="display:none;"></div>
		
    </body>
</html>
