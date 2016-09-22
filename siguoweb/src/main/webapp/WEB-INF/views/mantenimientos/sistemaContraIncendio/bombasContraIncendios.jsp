<!-- 
* Resumen                        
* Objeto                         : bombaContraIncendio.jsp
* Descripción                    : Vista del mantenimiento de Bombas contra incendio
* Fecha de Creación      		 : 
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
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/sistemaContraIncendio/bombasContraIncendios.js" />" charset="utf-8"></script>
    	<style>
			.display{display:none;}				
		</style>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
	</head>
	<body>
		<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}">
		<input type="hidden" id="hdn_nBombas" name="hdn_nBombas" value="">
		
    	<input type="hidden" id="accion" value="${accion}">
    	<div style="width: 1006px;margin-left:1%;">
			<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" style="text-align:right;">
        		<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoBomba" title="Nuevo" onclick=""/>
        	</div>
        	<br>
        	<div id='gridContenedorBombas' style="width:98%;"></div>
    		<div id="divContextMenuBombas"></div>
    		
    		<div id="divTagEnlacesBombas" style="display:none;">
				<div id="divEnlaceTagVerBomba">
				    <span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkVerBomba" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar</span>
				</div>
		       	<div id="divEnlaceTagEditarBomba">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarBomba" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarBomba">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarBomba" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar</span>
				</div>
			</div>
		</div>
		<div id="dialogMantenimientoBombas" class="dialog" style="display:none;"></div>
 	</body>
</html>