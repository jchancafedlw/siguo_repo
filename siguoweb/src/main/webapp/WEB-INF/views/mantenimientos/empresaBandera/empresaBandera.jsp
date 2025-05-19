<!--  
* Resumen		
* Objeto			: empresaBandera.java
* Descripción		: Deseño de formulario empresaBandera
* Fecha de Creación	: 08/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 07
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
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/empresaBandera/empresaBandera.js" charset="utf-8"></script>
		<style>	
			.contenedorEB {overflow:hidden;margin-left:1%;width:90%;}
			.display{display:none;}				
		</style>
	</head>
	<body>
		<div class="contenedorEB">
			<input type="hidden" id="tipoEmpresaBandera" name="tipoEmpresaBandera" value="${tipo}" />
			<input type="hidden" id="idUnidadSupervisadaEmpresaBandera" name="idUnidadSupervisadaEmpresaBandera" value="${idUnidadSupervisada}" />			
			<c:if test="${tipoPermiso=='W'}"> 
			<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" style="text-align:right;">
				<seg:botonTag code="IN" value="Asociar" styleClass="btn_a btn_small" id="btnNuevoEmpresaBandera" title="Asociar" onclick=""/>
			</div> 		
			</c:if>	
			<div class="fila" style="margin-top:10px;">
				<div id='gridContenedorEmpresaBandera' style="width:90%;"></div>
				<div id="divContextMenuEmpresaBandera"></div>			
				<div id="divTagEnlacesEmpresaBandera" style="display:none;">
					<div id="divEnlaceTagConsultarEmpresaBandera">
						<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
			            <seg:enlaceTag id="linkConsultarEmpresaBandera" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Consultar</span>
					</div>
					<c:if test="${tipoPermiso=='W'}"> 
			       	<div id="divEnlaceTagEditarEmpresaBandera">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
			            <seg:enlaceTag id="linkEditarEmpresaBandera" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Editar</span>
			       	</div>
			       	<div id="divEnlaceTagEliminarEmpresaBandera">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarEmpresaBandera" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar</span>
					</div>
					</c:if>
				</div>				
			</div>
			<div id="dialogMantenimientoEmpresaBandera" class="dialog" style="display:none;"></div>	
	 	</div>	
     </body>
</html>