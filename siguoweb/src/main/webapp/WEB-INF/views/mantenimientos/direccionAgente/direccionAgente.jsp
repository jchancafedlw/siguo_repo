<!--  
* Resumen		
* Objeto			: direccionAgente.java
* Descripción		: Deseño de formulario direccionAgente
* Fecha de Creación	: 16/08/2016
* PR de Creación	: OSINE_SFS-598 - 
* Autor				: kperezm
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
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/direccionAgente/direccionAgente.js" charset="utf-8"></script>
		<style>	
			.contenedorEB {overflow:hidden;margin-left:1%;width:90%;}
			.display{display:none;}				
		</style>
	</head>
	<body>
		<div class="contenedorEB">
			<input type="hidden" id="tipoEmpresaBandera" name="tipoEmpresaBandera" value="${tipo}" />
			<input type="hidden" id="idUnidadSupervisadaDireccionUnidadSupervisada" name="idUnidadSupervisadaDireccionUnidadSupervisada" value="${idUnidadSupervisada}" />			
			<c:if test="${tipoPermiso=='W'}"> 
			<div class="fila <c:if test="${tipo=='CO'}">display</c:if>"  style="text-align:right;">
				<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoDireccionAgente" title="Nuevo" onclick=""/>
			</div>
			</c:if>
			<div class="fila" style="margin-top:10px;">
				<div id='gridContenedorDireccionAgente' style="width:90%;"></div>
				<div id="divContextMenuDireccionUnidadSupervisada"></div>
				<div id="divTagEnlacesDireccionUnidadSupervisada" style="display:none;">
				<div id="divEnlaceTagConsultarDireccionUnidadSupervisada">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarDireccionUnidadSupervisada" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar</span>
				</div>
				<c:if test="${tipoPermiso=='W'}"> 
		       	<div id="divEnlaceTagEditarDireccionUnidadSupervisada">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarDireccionUnidadSupervisada" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarDireccionUnidadSupervisada">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarDireccionUnidadSupervisada" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar</span>
				</div>
				</c:if>
			</div>				
			</div>
			<div id="dialogMantenimientoDireccionAgente" class="dialog" style="display:none;"></div>	
	 	</div>	
     </body>
</html>