<%@tag language="java" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<%@attribute name="pageTitle"%>
<%@attribute name="scrollPanelTitle"%>
<%@attribute name="headArea" fragment="true" %>
<%@attribute name="bodyArea" fragment="true" %>
<!DOCTYPE html> 
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8 ; X-Content-Type-Options=nosniff"/>
        <meta name="viewport" content="width=device-width, initial-scale=1, user-scalable=no"/>        
        <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1"/>
        <meta http-equiv="Expires" content="-1"/>
        <meta http-equiv="Last-Modified" content="-1"/>
        <meta http-equiv="Cache-Control" content="no-cache, mustrevalidate"/>
        <meta http-equiv="Pragma" content="no-cache"/>
        <link rel="icon" href="/siguoweb/images/osinerg.ico"/>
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