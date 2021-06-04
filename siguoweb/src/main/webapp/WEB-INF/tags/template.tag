<%@tag language="java" pageEncoding="ISO-8859-15"%>
<%@ include file="/common/taglibs.jsp"%>
<%@attribute name="pageTitle"%>
<%@attribute name="scrollPanelTitle"%>
<%@attribute name="fecha"%>
<%@attribute name="usuario"%>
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
       	<div id="default"></div>
        <!-- <div id="notify"></div>-->
        <div id="notifynormal"></div>
        <!--<div id="notifysuccess" class="success"></div>
        <div id="notifyerror" class="error"></div>
        <div id="notifywarning" class="warning"></div>-->
        <div id="baseURL"></div>

        <%--
        <jsp:include page ="/WEB-INF/templates/header.jspf"/>
        --%>
        <div id="header">
            <div id="logoWrapper">
                <img id="logo" alt="logo" src="/siguoweb/images/osinergminLogo.png">
            </div>
            <div id="userWrapper">
                <table>
                    <tr>
                        <td class="tar">${usuario}</td><input type="hidden" id="hddEntidadUsuario" value="${idEntidadUsuario}">
                    </tr>
                    <tr>
                        <td class="tar">${fecha}</td>
                    </tr>
                </table>
            </div>
        </div>
        <div title="${scrollPanelTitle}" class="scrollPanel">
            <jsp:invoke fragment="bodyArea"/>
        </div>
    </body>
</html>