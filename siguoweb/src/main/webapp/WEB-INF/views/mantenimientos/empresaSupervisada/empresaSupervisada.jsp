<%--    
/************************************************************************************
Modulo 					:    Mantenimiento Empresa Supervisada
Creado/Modificado por	:    Erick Ortiz	
Descripción 			:    Esta página realiza combina los modulos de mantenimiento de empresa supervisada.
Fecha y Hora			:    13/01/2014 – 10:00a.m. 
************************************************************************************/    
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Empresa Supervisada" scrollPanelTitle="Mantenimiento de Unidades de Medida">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/empresaSupervisada/empresaSupervisada.js"/>"></script>
		<link rel="stylesheet" href="/siguoweb/stylesheets/osinergmin/v1/custom/circularTab.css" type="text/css" />
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/circularTab.js"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<style>	
			#busquedaAvanzadaUnidadSuperisada tr td.celdaNombreLargo {
				padding-right: 18px;
			}		
			#dialogBusquedaSunat fieldset {
				margin: 0px;
				padding-right: 5px;
			}	
			#dialogCrearUnidadSupervisada .treeContainer,#dialogBuscarActividad .treeContainer
			{
				height: 300px;
				width: 800px;
				overflow: auto;
			}		
			/**/						
 			div.stepsClass li:nth-child(1) a:before{ 
 				background-position: 0 -54px; 
 			}			
 			div.stepsClass li:nth-child(2) a:before{ 
 				background-position: -80px -54px; 
 			} 			
 			div.stepsClass li:nth-child(3) a:before{ 
 				background-position: -160px -54px; 
 			} 			
		</style>			  	    	 	   
    	<ul id="menuCircular">
    		<li data-step="mcircula_panel1">Datos Empresa</li>
    		<li data-step="mcircula_panel2">Direcciones</li>
    		<li data-step="mcircula_panel3">Representantes Legales</li>  		
    	</ul>    	
   		<div id="mcircula_panel1" title="Datos Empresa" >
   			<jsp:include page="datosEmpresa.jsp"/>
   		</div> 
   		<div id="mcircula_panel2" title="Direcciones de Empresa" >
   			<jsp:include page="datosDireccion.jsp"/>
   		</div>
   		<div id="mcircula_panel3" title="Representantes Legales" >
   			<jsp:include page="datosRepresentante.jsp"/>
   		</div>    		                        
		<div id="impotarSunatContainer"></div>
	</jsp:attribute>
</t:templateMantenimientos>