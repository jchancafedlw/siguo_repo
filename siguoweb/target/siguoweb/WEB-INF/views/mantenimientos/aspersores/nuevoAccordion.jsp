<%-- 
    Document   : registro
    Created on : 23/10/2013, 09:12:30 AM
    Author     : pmoralesg
--%>



<%@ include file="/common/taglibs.jsp"%>
<t:templateUnidadSupervisada pageTitle="Inicio" scrollPanelTitle="Nueva Unidad supervisada">
	<jsp:attribute name="headArea">
 		<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/mantenimiento/registro.js" />"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
    	<div id="notify"></div>
    	<div id="steps" class="center">
    		<ul class="overflow">
    			<c:forEach items="${listaModulosPorActividad}" var="mxa" varStatus="status">
	    			<li class="${mxa.orden == 1 ? 'active' : ''}" data-step="${mxa.orden}">
						<a href="javascript:void(0)">${mxa.descripcionModulo}</a>
					</li>
				</c:forEach>
    		</ul>
    	</div>
    	<form id="form_registro">
			<div class="container">
				<c:forEach items="${listaModulosPorActividad}" var="mxa" varStatus="status">
					<section id="step_${mxa.orden}" class="${mxa.orden == 1 ? 'active' : ''} toggle" data-step="${mxa.orden}">
						<h2 class="subtitle"><a href="#">${mxa.descripcionModulo}</a></h2>
						<br>
						<jsp:include page="${mxa.rutaModulo}"/>
					</section>
		       </c:forEach>
	       	</div>  
       	</form>
<!--    		<div id="left" style="width:100%">   -->
<!--     		<ul>   -->
<%--         		<c:forEach items="${listaModulos}" var="p" varStatus="status"> --%>
<%-- 					<li><a href="#tab${status}">${p.descripcion}</a></li>  --%>
<%-- 				</c:forEach> --%>
<!--     		</ul>   -->
<!--     		<div>   -->
<%-- 		        <c:forEach items="${listaModulos}" var="p" varStatus="status"> --%>
<!-- 		             <div id="tab{status}">   -->
<%-- 		                <jsp:include page="${p.ruta}"/> --%>
<!-- 		             </div>   -->
<%-- 				</c:forEach> --%>
<!--     		</div>   -->
<!-- 		</div>                        -->
	</jsp:attribute>
</t:templateUnidadSupervisada>
