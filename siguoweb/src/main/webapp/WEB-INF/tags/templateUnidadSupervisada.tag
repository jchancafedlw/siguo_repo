<%@tag language="java" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<%@attribute name="pageTitle"%>
<%@attribute name="scrollPanelTitle"%>
<%@attribute name="headArea" fragment="true" %>
<%@attribute name="bodyArea" fragment="true" %>
<!DOCTYPE html> 
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
<!-- 		<meta http-equiv="Cache-Control" content="no-cache, no-store, must-revalidate"/> -->
<!-- 		<meta http-equiv="Pragma" content="no-cache"/> -->
<!-- 		<meta http-equiv="Expires" content="-1"/>	 -->
<%-- 		<base href="${pageContext.request.contextPath}">			 --%>
        <jsp:include page ="/WEB-INF/templates/osinergmin/css.jspf"/>        	        
        <jsp:include page ="/WEB-INF/templates/osinergmin/js.jspf"/>
        <jsp:invoke fragment="headArea"/>
 		<title>SIGUO | ${pageTitle}</title>
 	</head>
	<body>
		<div id="overlay_loading" style="display:none;">
            <div class="fancytree-loading"><span class="fancytree-expander"></span></div>
        </div>
		<jsp:include page ="/WEB-INF/templates/osinergmin/header.jspf"/>
		<div id="notify"></div>
		<jsp:invoke fragment="bodyArea"/>
	</body>
</html>