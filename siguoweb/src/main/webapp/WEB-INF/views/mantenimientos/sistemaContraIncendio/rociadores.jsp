<!-- 
* Resumen                        
* Objeto                         : rociadores.jsp
* Descripción                    : Vista del mantenimiento de Rociadores
* Fecha de Creación      		 : 17/08/2016.
* PR de Creación            	 : OSINE_SFS-598
* Autor                          : Victor Rojas Barboza          
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
 -->
 
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/sistemaContraIncendio/rociadores.js" />" charset="utf-8"></script>
    	<style>	
			.display{display:none;}				
		</style>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
	</head>
	<body>
		<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}">
    	<input type="hidden" id="accion" value="${accion}">
    	
    	 <div style="width: 1000px;margin-left:1%;">
	      	 <div style="width: 930px;">
				<div id="botonesDerechaRociador" class="fila <c:if test="${tipo=='CO'}">display</c:if>" style="margin-bottom:10px;text-align:right;">
		        	<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoRociador" title="Nuevo" onclick=""/>
		        </div>
	      	</div>
	      	<div style="width: 1000px;" class="fila" style="margin-top:10px;">
	      		<div id='gridContenedorRociadores' style="width:50%;"></div>
	      	</div>
	    	<div id="divContextMenuRociador"></div>
		   	<div id="divTagEnlacesRociador" style="display: none;">
	   			<div id="divEnlaceTagVerRociador">
	   			    <span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkVerRociador" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar</span>
				</div>
		       	<div id="divEnlaceTagEditarRociador">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarRociador" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarRociador">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarRociador" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar</span>
				</div>
		   	 </div>	 
	    </div> 
	    <div id="dialogMantenimientoRociadores" class="dialog" style="display:none;"></div> 
    </body>
</html>	