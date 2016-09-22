<!--  
* Resumen		
* Objeto			: aspersor.jsp
* Descripción		: Deseño de formulario aspersor
* Fecha de Creación	: 22/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 27
* Autor				: mdiosesf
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
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/aspersor/aspersor.js" />" charset="utf-8"></script>
		<style>	
			.contenedorAS {overflow:hidden;margin-left:1%;width:90%;}
			.display{display:none;}				
		</style>
	</head>
	<body>
		<div class="contenedorAS">
			<input type="hidden" id="tipoAspersor" name="tipoAspersor" value="${tipo}" />
			<input type="hidden" id="idUnidadSupervisadaAspersor" name="idUnidadSupervisadaAspersor" value="${idUnidadSupervisada}" />
			<input type="hidden" id="totalAspersor" name="totalAspersor" value="${totalAspersor}" />
			<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" style="text-align:right;">
				<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoAspersorDlg" title="Nuevo" onclick=""/>
			</div>
			<div class="fila" style="margin-top:10px;">
				<div id='gridContenedorAspersor' style="width:90%;"></div>
				<div id="divContextMenuAspersor"></div>				
				<div id="divTagEnlacesAspersor" style="display:none;">
					<div id="divEnlaceTagConsultarAspersor">
						<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
			            <seg:enlaceTag id="linkConsultarAspersor" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Consultar</span>
					</div>
			       	<div id="divEnlaceTagEditarAspersor">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
			            <seg:enlaceTag id="linkEditarAspersor" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Editar</span>
			       	</div>
			       	<div id="divEnlaceTagEliminarAspersor">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarAspersor" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar</span>
					</div>
				</div>			
			</div> 
			<div id="dialogMantAspersor" class="dialog" style="display:none;"></div>		
		</div>	
     </body>
</html>