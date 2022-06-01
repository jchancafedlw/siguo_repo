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
                <img id="logo" alt="logo" src="/siguoweb/images/osinergminLogoNuevo.png">
            </div>
            <div id="userWrapper" style="height: 80px!important;padding-right: 12PX;">
                <table>
                    <c:if test="${codigo!=null}">
                        <tr style="display: none;">
                            <td class="tar" style="height: 8px!important;">Codigo Unidad: </td> 
                            <td class="tar" style="height: 8px!important;">${codigo}</td> 
                        </tr>
                        <tr>
                            <td class="tar" style="height: 8px!important;">Usuario : </td> 
                            <td class="tar" style="height: 8px!important;">${usuario}</td>
                            <!-- <td class="tar">${usuario} &nbsp;&nbsp;&nbsp;</td> --> 
                        </tr>
                        <tr>
                            <td class="tar" style="height: 8px!important;">Fecha : </td> 
                            <td class="tar" style="height: 8px!important;">${fecha}</td>
                            <!-- <td class="tar">${fecha} &nbsp;&nbsp;&nbsp;</td> -->
                        </tr>
                    </c:if>
                    <tr>
                        <td class="tar" style="height: 8px!important;text-align: center;" colspan="2">
                          <img src="<c:url value="/images/salir.gif"/>" width="37" height="37" style="cursor:hand;cursor:pointer" onclick="cerrarVentana();" title="SALIR">
                        </td> 
                    </tr>
                </table>
            </div>
        </div>
        <div title="${scrollPanelTitle}" class="scrollPanel">
            <jsp:invoke fragment="bodyArea"/>
        </div>
    </body>
    <script type="text/javascript">
        $(document).ready(function(){ 
            var closing_window = false;
            $(window).on('focus', function () {
                closing_window = false; 
            });
            $(window).on('blur', function () {
                closing_window = true;
                if (!document.hidden) { 
                    closing_window = false;
                }
                $(window).on('resize', function (e) { 
                    closing_window = false;
                });
                $(window).off('resize');
            });
            $('html').on('mouseleave', function () {
                closing_window = true; 
            });
            $('html').on('mouseenter', function () {
                closing_window = false; 
            });
            $(document).on('keydown', function (e) {
                if (e.keyCode == 91 || e.keyCode == 18) {
                    closing_window = false;
                }
                if (e.keyCode == 116 || (e.ctrlKey && e.keyCode == 82)) {
                    closing_window = false;
                }
            });
            $(document).on("click", "a", function () {
                closing_window = false;
            });
            $(document).on("click", "button", function () {
                closing_window = false;
            });
            $(document).on("submit", "form", function () {
                closing_window = false;
            });
            $(document).on("click", "input[type=submit]", function () {
                closing_window = false;
            });
            window.onbeforeunload = function() {                
                if (closing_window) {     
                    cerrarVentana();
                }
            };
        });
        
        function cerrarVentana() {
            $.ajax({
                url: baseURL + "Logout?salir=1",
                type: 'get',
                async: true,
                success: function () {
                    window.close();                    
                },
                error: function (jqXHR) {
                    errorAjax(jqXHR);
                }
            });
        }
    </script>
</html>