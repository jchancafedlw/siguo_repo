<%-- 
* Resumen		
* Objeto			: modulo.jsp
* Descripción		: Diseño web modulo.jsp
* Fecha de Creación	: 22/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 04
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateUnidadSupervisada pageTitle="Unidad Supervisada" scrollPanelTitle="Nueva Unidad Supervisada">
	<jsp:attribute name="headArea">
		<link rel="stylesheet" href="/siguoweb/stylesheets/osinergmin/v1/custom/circularTab.css" type="text/css" />
		<script type="text/javascript" src="/siguoweb/javascript/app/unidadSupervisada/mantenimiento/modulo.js"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<style>				
			.disabled  {
			   pointer-events:none; 
			   opacity:0.6; 
			   cursor: default !important;
			}		
			.estiloSeccionBloqueada{
				color:FFFFFF;
				cursor: default;
				background-color:#9BC5DB;
			}
		</style>	
		<input type="hidden" id="tipo" value="${tipo}">
		<input type="hidden" id="IdUnidadSupervisada" value="${IdUnidadSupervisada}">
		<input type="hidden" id="IdActividad" value="${IdActividad}">		
		<input type="hidden" id="listaComponenteSeccion" value="${listaComponenteSeccion}">
		<input type="hidden" id="idPrimerModulo" value="${idPrimerModulo}">
		<input type="hidden" id="idPrimerSeccion" value="${idPrimerSeccion}">
		<input type="hidden" id="codigoOsinergmin" value="${codigoOsinergmin}">
		<input type="hidden" id="codigoActividad" value="${actividad.codigo}">							    	   
		<div id="menuCircular_steps" class="center stepsClass">		
			<ul id="menuCircular">
				<c:forEach items="${listaComponenteSeccion}" var="comp" varStatus="status">
					<c:if test="${comp.ordenComponente != 9 and comp.ordenComponente != 10 and comp.ordenComponente != 11}">
					<li id="liItems${comp.idModulo.idModulo}" style="display: block;" class="${status.index eq 0 ? 'active' : ((tipo eq 'IN') ? 'disabled' : '')}">																
						<a id="modulo_${comp.idModulo.idModulo}" href='#' onClick="componenteSeccion.obtenerSecciones('liItems${comp.idModulo.idModulo}', ${comp.idModulo.idModulo})" style="text-decoration:none;width:100px;">
							<img src="${comp.idModulo.ruta}" width="60" height="60"/>
							${comp.idModulo.descripcion} 
						</a>
					</li>
					</c:if>
					<jsp:include page="${mxa.rutaModulo}"/>
		  		</c:forEach>
	  		</ul>
  		</div>
  		<div id="divSecciones" class="container2 pui-panel ui-widget-content">
  			<div class="pui-panel-titlebar ui-corner-all">
				<!-- REQF-001 - BITMINDS -->
				<!-- INICIO -->
  				<!--  <span id="spanTituloGeneral" class="ui-panel-title">DATOS DE LA UNIDAD OPERATIVA ${datosUnidadOperativa} - ACTIVIDAD ${actividad.codigo} - ${actividad.nombre}</span> -->
  				<span id="spanTituloGeneral" class="ui-panel-title">DATOS DE LA UNIDAD OPERATIVA ${datosUnidadOperativa} - ${actividad.codigo} - ${actividad.nombre}</span>
  				<!-- FIN -->
  			</div>
  			<div id="tabsSecciones" style="position:relative;"></div>    				
        </div>    
        <div id="stack" class="ui-stack">			
			<a id="btnRegresar" title="Regresar"></a>
		</div>        		   		      		  	
	</jsp:attribute>
</t:templateUnidadSupervisada>

