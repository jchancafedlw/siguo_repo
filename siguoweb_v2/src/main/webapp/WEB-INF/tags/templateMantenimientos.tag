<%@tag language="java" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<%@attribute name="pageTitle"%>
<%@attribute name="scrollPanelTitle"%>
<%@attribute name="headArea" fragment="true" %>
<%@attribute name="bodyArea" fragment="true" %>
<!DOCTYPE html> 
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
        <jsp:include page ="/WEB-INF/templates/osinergmin/css.jspf"/>
        <jsp:include page ="/WEB-INF/templates/osinergmin/js.jspf"/>
        <jsp:invoke fragment="headArea"/>
 		<title>SIGUO | ${pageTitle}</title>
 	</head>
	<body>
		<jsp:include page ="/WEB-INF/templates/osinergmin/header.jspf"/>
		<div id="notify"></div>    
		<jsp:invoke fragment="bodyArea"/>
	</body>
</html>