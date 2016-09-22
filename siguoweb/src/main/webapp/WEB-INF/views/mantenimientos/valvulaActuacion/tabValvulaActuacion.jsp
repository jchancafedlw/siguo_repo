<!--  
* Resumen		
* Objeto			: tabValvulaAction
* Descripción		: Deseño de formulario tabValvulaAction
* Fecha de Creación	: 27/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
* Autor				: keprezm
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%> 
<!DOCTYPE html>
<html>
	<head>
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/valvulaActuacion/valvulaActuacion.js" />" charset="utf-8"></script>
		<style>	
			.contenedorVA {overflow:hidden;margin-left:1%;width:90%;}
			.display{display:none;}				
		</style>
	</head>
	<body>
		<div class="contenedorVA">
			<input type="hidden" id="tipoValvulaActuacion" name="tipoValvulaAccion" value="${tipo}" />
			<input type="hidden" id="idUnidadSupervisadaValvulaActuacion" name="idUnidadSupervisadaValvulaActuacion" value="${idUnidadSupervisada}" />
			<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" style="text-align:right;">
				<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevaValvulaDlg" title="Nuevo" onclick=""/>
			</div>
			<div class="fila" style="margin-top:10px;">
				<div id='gridContenedorValvulaActuacion' style="width:90%;"></div>
				<div id="divContextMenuValvulaActuacion"></div>				
				<div id="divTagEnlacesValvulaActuacion" style="display:none;">
					<div id="divEnlaceTagConsultarValvulaActuacion">
						<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
			            <seg:enlaceTag id="linkConsultarValvulaActuacion" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Consultar</span>
					</div>
			       	<div id="divEnlaceTagEditarValvulaActuacion">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
			            <seg:enlaceTag id="linkEditarValvulaActuacion" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Editar</span>
			       	</div>
			       	<div id="divEnlaceTagEliminarValvulaActuacion">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarValvulaActuacion" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar</span>
					</div>
				</div>				
			</div> 
			<div id="dialogDetalleValvulaActuacion" class="dialog" style="display:none;"></div>		
		</div>	
     </body>
</html>