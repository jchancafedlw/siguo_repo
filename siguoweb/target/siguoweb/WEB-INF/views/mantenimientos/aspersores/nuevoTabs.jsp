<%-- 
    Document   : registro
    Created on : 23/10/2013, 09:12:30 AM
    Author     : pmoralesg
--%>



<%@ include file="/common/taglibs.jsp"%>
<t:templateUnidades pageTitle="Inicio" scrollPanelTitle="Nueva Unidad supervisada">

	<jsp:attribute name="headArea">
	  <script type="text/javascript"
	src="<c:url value="/javascript/app/unidadSupervisada/mantenimiento/registro.js" />"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
    	<div id="notify"></div>                                   
   <div id="left" style="width:100%">  
    <ul>  
         
        <c:forEach items="${listaModulos}" var="p" varStatus="status">
        					<li><a href="#tab${status}">${p.descripcion}</a></li> 
	</c:forEach>
    </ul>  
    <div>  
        <c:forEach items="${listaModulos}" var="p" varStatus="status">
             <div id="tab{status}">  
                <jsp:include page="${p.ruta}"/>
             </div>  
	                    	
	</c:forEach>
         
    </div>  
</div>                       
</jsp:attribute>
</t:templateUnidades>
