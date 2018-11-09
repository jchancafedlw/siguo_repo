<!--
* Resumen
* Objeto                 : buscarProducto.jsp
* Descripción            : Vista que contiene la busqueda de producto.
* Fecha de Creación      : 30/10/2017.
* PR de Creación         : REQF-007.
* Autor                  : BITMINDS CONSULTORS SAC.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------
*
-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
        <script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/cilindroCl/buscarProducto.js" />' charset="utf-8"></script>
        <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
    </head>
    <body>
        <form
            id="formBuscarProducto">
            <div class="container-fluid">
                <div class="row form-group">
                    <label for="nombreCorto" class="col-5 col-form-label">Nombre Corto:</label>
                    <div class="col-7">
                        <input
                                stype="text"
                                id="nombreCorto"
                                class="form-control"
                                value="">
                    </div>
                </div>
                <div class="row form-group">
                    <label for="nombreLargo" class="col-5 col-form-label">Nombre Largo:</label>
                    <div class="col-7">
                        <input
                                stype="text"
                                id="nombreLargo"
                                class="form-control"
                                value="">
                    </div>
                </div>
                <div class="row form-group">
                    <div class="col-4">
                        <input
                                type="button"
                                id="btnBuscarProducto"
                                name="btnBuscarProducto"
                                class="btn_a btn_small"
                                title="Buscar"
                                value="Buscar">
                    </div>
                </div>
                <div class="row form-group">
                    <div class="col-12">
                        <table id="gridContainerBuscarProducto"></table>
                    </div>
                </div>
                <div class="row form-group">
                    <div class="col-12">
                        <div class="row justify-content-center">
                            <div class="col-3">
                                <input
                                        type="button"
                                        id="btnSeleccionar"
                                        name="btnSeleccionar"
                                        class="btn_a btn_small"
                                        title="Seleccionar"
                                        value="Seleccionar">
                            </div>
                            <div class="col-3">
                                <input
                                        type="button"
                                        id="btnCerrarBuscarProducto"
                                        name="btnCerrarBuscarProducto"
                                        class="btn_a btn_small"
                                        title="Cerrar"
                                        value="Cerrar">
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </form>
    </body>
</html>