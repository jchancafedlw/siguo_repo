<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

</body>
</html><%-- 
    Document   : unidadSupervisada
    Created on : 23/10/2013, 09:12:30 AM
    Author     : eortiz
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateUnidadSupervisada pageTitle="Unidad Supervisada" scrollPanelTitle="Nueva Unidad Supervisada">
	<jsp:attribute name="headArea">
		<link rel="stylesheet" href="/siguoweb/stylesheets/osinergmin/v1/custom/circularTab.css" type="text/css" />
		<link rel="stylesheet" href="/siguoweb/stylesheets/osinergmin/v1/custom/${claseModulosUnidad}.css" type="text/css" />
<!-- 		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/circularTab.js"></script> -->
		<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/mantenimiento/unidadSupervisada.js"/>"></script>
		<script type="text/javascript">
			var actividadConfiguracion = {idActividad :'${actividadConfiguracion.idActividad}',
										  tieneDireccion: '${actividadConfiguracion.tieneDireccion}',
										  nameTipoDireccion:'${actividadConfiguracion.nameTipoDireccion}',
										  guardarDireccion:'${actividadConfiguracion.guardarDireccion}',
										  tipoActividad :'${actividadConfiguracion.tipoActividad}',
										 };
			var modo = "${modo}";
		</script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<style>						
			div.stepsClass li:nth-child(1) a:before{
 				background-position: -63px -471px; 
			}			
			div.stepsClass li:nth-child(2) a:before{
 				background-position: -3px -524px; 
			}			
			div.stepsClass li:nth-child(3) a:before{
				background-position: -124px -43px;
			}			
			div.stepsClass li:nth-child(4) a:before{
				<c:choose>
				    <c:when test="${actividadConfiguracion.tipoActividad == 'LOCAL'}">
				        background-position: -123px -471px; 
				    </c:when>    
				    <c:otherwise>
				        background-position: -5px -1050px;
				    </c:otherwise>
				</c:choose>

/* 				<c:if test="${actividadConfiguracion.tipoActividad == 'LOCAL'}" > */
/*  					background-position: -123px -471px; */
/*  				</c:if>  */
/*  				<c:if test="${actividadConfiguracion.tipoActividad == 'TRANSPORTE'}" > */
/* 					background-position: -5px -1050px; */
/* 				</c:if> */
			}			
			div.stepsClass li:nth-child(5) a:before{
				<c:choose>
				    <c:when test="${actividadConfiguracion.tipoActividad == 'LOCAL'}">
				        background-position: -3px -289px; 
				    </c:when>    
				    <c:otherwise>
				        background-position: -63px -105px;
				    </c:otherwise>
				</c:choose>
				
/* 				<c:if test="${actividadConfiguracion.tipoActividad == 'LOCAL'}" > */
/* 					background-position: -3px -289px; */
/* 				</c:if> */
/* 				<c:if test="${actividadConfiguracion.tipoActividad == 'TRANSPORTE'}" > */
/* 					background-position: -63px -105px; */
/* 				</c:if> */
				
			}			
			div.stepsClass li:nth-child(6) a:before{
				<c:choose>
				    <c:when test="${actividadConfiguracion.tipoActividad == 'LOCAL'}">
				        background-position: -1px -990px; 
				    </c:when>    
				    <c:otherwise>
				        background-position: -123px -471px;
				    </c:otherwise>
				</c:choose>
				
/* 				<c:if test="${actividadConfiguracion.tipoActividad == 'LOCAL'}" > */
/* 					background-position: -1px -990px; */
/* 				</c:if> */
/* 				<c:if test="${actividadConfiguracion.tipoActividad == 'TRANSPORTE'}" > */
/* 					background-position: -123px -471px; */
/* 				</c:if> */
			}			
			div.stepsClass li:nth-child(7) a:before{
				<c:choose>
				    <c:when test="${actividadConfiguracion.tipoActividad == 'LOCAL'}">
				        background-position: -65px -990px; 
				    </c:when>    
				    <c:otherwise>
				        background-position: -3px -289px;
				    </c:otherwise>
				</c:choose>
				
/* 				<c:if test="${actividadConfiguracion.tipoActividad == 'LOCAL'}" > */
/* 					background-position: -65px -990px; */
/* 				</c:if> */
/* 				<c:if test="${actividadConfiguracion.tipoActividad == 'TRANSPORTE'}" > */
/* 					background-position: -3px -289px; */
/* 				</c:if> */
			}			
			div.stepsClass li:nth-child(8) a:before{
				<c:choose>
				    <c:when test="${actividadConfiguracion.tipoActividad == 'LOCAL'}">
				        background-position: -127px -990px;
				    </c:when>    
				    <c:otherwise>
				        background-position: -1px -990px;
				    </c:otherwise>
				</c:choose>
				
/* 				<c:if test="${actividadConfiguracion.tipoActividad == 'LOCAL'}" > */
/* 					background-position: -127px -990px; */
/* 				</c:if> */
/* 				<c:if test="${actividadConfiguracion.tipoActividad == 'TRANSPORTE'}" > */
/* 					background-position: -1px -990px; */
/* 				</c:if> */
			}
			div.stepsClass li:nth-child(9) a:before{
				background-position: -65px -990px;
			}
			div.stepsClass li:nth-child(10) a:before{
				background-position: -127px -990px;
			}		
			
			/*boton back */
			.ui-stack a {
			    background: url("/siguoweb/images/MB__back3.png") no-repeat scroll right center rgba(0, 0, 0, 0);
			    cursor: pointer;
			    display: block;
			    height: 80px;
			    width: 80px;
			}	
			.ui-stack {
			    bottom: 15px;
			    position: fixed;
			    right: 15px;			    		
			}	
			.ui-stack  a:hover{
   				background-image: url('/siguoweb/images/MB__back3_hover.png')   
			}		
			
			/*estilo desabilitado de bolitas*/
			.stepsClass li.disabled a:before{
 			    background-color: #CCD8E3; 
			    border: 2px solid  #CCD8E3;
			    color: white;
			    display: block;
			    font-size: 14px;
			    font-weight: bold;
			    cursor: not-allowed;
			}
			.stepsClass li.disabled a:hover:before{
			     cursor: not-allowed;
			     color: #415B76;
			     background-color: #CCD8E3;
			     border: 2px solid #CCD8E3;
			     color: #FFFFFF;
			}			
			.stepsClass li.disabled {
			       cursor: not-allowed;
			}
			div fieldset.classExpand .pui-fieldset-legend.ui-corner-all.ui-state-default  
 			{ 
 				border: 1px solid #0073ea; 
 				background: #016AA3; 
 				font-weight: bold; 
 				color: #ffffff; 
 				width: 40%;
 			} 
		</style>						    	   
		<div id="menuCircular_steps" class="center stepsClass">		
			<ul id="menuCircular">
<%-- 				<c:forEach items="${listaModulosActividad}" var="mxa" varStatus="status"> --%>
				<c:forEach items="${listaModulosPorActividad}" var="mxa" varStatus="status">
<%-- 					<li id="menuCircular_item${status.index}" style="display: block;" data-step="panel${mxa.ordenCreacion}" class="${status.index eq 0 ? 'active' : ''}"> --%>
					<li id="menuCircular_item${status.index}" style="display: block;" data-step="panel${mxa.orden}" class="${status.index eq 0 ?  
																															'active' : 
																															((claseModulosUnidad eq 'moduloDetalle' or claseModulosUnidad eq 'moduloEditar') ? '' : 'disabled')}">											
						<a ${status.index eq 0 ? 'href="javascript:void(0)"' : ''} >${mxa.descripcionModulo}</a>
					</li>
		  		</c:forEach>
	  		</ul>
  		</div>			   		      		  	
    	<div id="divModulos" class="${claseModulosUnidad}">                               
<%-- 	         <c:forEach items="${listaModulosActividad}" var="mxa" varStatus="status"> --%>
	         <c:forEach items="${listaModulosPorActividad}" var="mxa" varStatus="status">
<%-- 	             <div id="panel${mxa.ordenCreacion}" title="${mxa.descripcionModulo}  	             	 --%>
	             <div id="panel${mxa.orden}" title="${mxa.descripcionModulo}
	             	${nombreComercial == null ? '':' - '} ${nombreComercial}
	             	${codigoOsinergmin == null ? '':' - '}${codigoOsinergmin}" class="panelUnidadSupervisada menuCircular_panelTabContainer">
	                <jsp:include page="${mxa.rutaModulo}"/>
	             </div>
			 </c:forEach>
<!-- 			<div class="botones"> -->
<!-- 				<button id="btnGuardarUnidadSupervisada" type="button" class="btnGuardar">Guardar</button> -->
<!-- 				<button id="btnVolver" type="button" class="btnCancelar">Volver</button> -->
<!-- 			</div> -->
		</div>
		<div id="stack" class="ui-stack">			
			<a id="btnRegresar" title="Regresar"> </a>
		</div>
		<script type="text/javascript">
			<c:if test="${actividadConfiguracion.tipoActividad == 'LOCAL'}" >
				if(modo == 0){
					var menuItemDatosUnidadSupervisada = document.getElementById("menuCircular_item1"); 
					menuItemDatosUnidadSupervisada.addEventListener("click", mantenimientoUnidad.recargarDatosUnidadSupervisada );	
				}
				var menuItemDatosTecnicos = document.getElementById("menuCircular_item2"); 
				menuItemDatosTecnicos.addEventListener("click", mantenimientoDatosTecnicosLocal.inicializarValores );
			</c:if>
			
			<c:if test="${actividadConfiguracion.tipoActividad == 'TRANSPORTE'}" >
				if(modo == 0){
					var menuItemDatosUnidadSupervisada = document.getElementById("menuCircular_item1"); 
					menuItemDatosUnidadSupervisada.addEventListener("click", mantenimientoUnidad.recargarDatosUnidadSupervisada );					
				}
				var menuItemDatosTecnicos = document.getElementById("menuCircular_item2"); 
				menuItemDatosTecnicos.addEventListener("click", mantenimientoDatosTecnicosLocal.inicializarValores );
			</c:if>
		
		</script>
	</jsp:attribute>
</t:templateUnidadSupervisada>