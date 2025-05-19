<%@tag language="java" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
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
        <style>
        /* Reset de márgenes y padding */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            background-color: white;
            font-family: Calibri, sans-serif;
            color: #333;
        }

        /* Header */
        .header {
            background-color: #0039AA; /* Fondo oscuro para la cabecera */
            color: white;
            padding: 20px;
        }

        .header .logo-container {
            height: 40px;
            width: 260px;
        }

        .header .logo {
            height: 100%;
            width: 100%;
        }

        /* Header2 */
        .header2 {
            background-color: #D2F7FC; /* Fondo azul claro */
            padding: 10px;
            display: flex;
            flex-direction: column; /* Alinear los elementos verticalmente */
            align-items: center; /* Alinear los elementos al centro */
        }

        .header2 .title {
            text-align: center;
            font-size: 1.7rem;
            font-weight: bold;
            background-color: #D2F7FC; /* Fondo azul claro */
            color: #0039AA; /* Texto azul oscuro */
            padding: 10px;
            border-radius: 5px; /* Borde redondeado */
            display: inline-block; /* Para que el fondo se ajuste al contenido */
            width: 100%; /* Aseguramos que tome todo el ancho disponible */
            box-sizing: border-box;
        }

        .header2 .user-info {
            background-color: #D2F7FC; /* Fondo azul claro */
            color: #0039AA; /* Texto azul oscuro */
            text-align: right; /* Mantener el texto alineado a la derecha */
            font-size: 0.9rem;
            width: 100%; /* Aseguramos que el fondo tome todo el ancho disponible */
            box-sizing: border-box;
            padding: 10px 20px; /* Añadimos algo de relleno para que se vea bien */
        }

        /* Barra de información */
        .info-bar {
            background-color: #0039AA; /* Fondo oscuro */
            color: white;
            text-align: right;
            padding: 10px;
        }

        /* Sección de contenido */
        .content {
            padding: 20px;
            background-color: white;
        }

        .content .subtitulo1 {
            font-size: 1.25rem;
            font-weight: 600;
            margin-left: 30px;
        }

        /* Pie de página */
        .footer {
            background-color: #0039AA; /* Fondo oscuro */
            color: white;
            text-align: center;
            padding: 10px;
            position: fixed;
            width: 100%;
            bottom: 0;
        }

        /* Estilo para tablas de información */
        .table-info {
            width: 100%;
            margin-top: 10px;
            font-size: 0.9rem;
        }

        .table-info td {
            padding: 5px;
        }

        /* Diseño responsivo */
        @media (max-width: 768px) {
            .header .logo,
            .header2 .title {
                text-align: center;
                font-size: 1rem;
            }

            .header2 .user-info {
                text-align: center;
                font-size: 0.8rem;
            }
        }
        #dateTimeWrapper{
         	display: flex;
		    justify-content: space-between;
		    align-items: center;
		    color: 0039AA;
		    font-weight: bold;
		    font-family: Calibri, sans-serif;
		    background-color: #D2F7FC;
		    padding: 5px 15px;
        }
    </style>
</head>
    <body>
        <jsp:include page ="/WEB-INF/templates/osinergmin/headerNew.jspf"/>
		<div id="dateTimeWrapper">
		    <span style="font-size: 14px;">Usuario: ${usuario}</span>
		    <span style="font-size: 14px;">${fecha}</span>
		</div>
        <div id="notify"></div> 
        <jsp:invoke fragment="bodyArea"/>
    </body>
</html>