<!--
* Resumen
* Objeto                 : dialogExportarExcel.jsp
* Descripción            : Vista que contiene las opciones para exportar excel.
* Fecha de Creación      : 05/11/2017.
* PR de Creación         : REQF-007 - BTIMINDS.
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
    <%--<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>--%>
    <%--<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>--%>
    <script type="text/javascript" src="/siguoweb/javascript/app/unidadSupervisada/mantenimiento/dialogExportarExcel.js" charset="utf-8"></script>
    <%--<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"/>--%>
</head>
<body>
	<div id="overlay_loading" style="display:none;">
    	<div class="fancytree-loading"><span class="fancytree-expander"></span></div>
    </div>
<form
        id="formExportarExcel">
<%--    <div class="container-fluid">
        <div class="row form-group justify-content-center">
            <div class="col-8 extra-padding-top">
                <div class="form-check">
                    <label class="form-check-label">
                        <input
                                type="checkbox"
                                id="datosGenerales"
                                name="datosGenerales"
                                class="form-check-input"
                                value=""
                                >
                        Datos Generales.
                    </label>
                </div>
                <div class="form-check">
                    <label class="form-check-label">
                        <input
                                type="checkbox"
                                id="componentesAlmacenamiento"
                                name="componentesAlmacenamiento"
                                class="form-check-input"
                                value=""
                                >
                        Componentes de Almacenamiento.
                    </label>
                </div>
            </div>
        </div>
        <div class="row form-group">
            <div class="col-12">
                <div class="row justify-content-center">
                    <div class="col-4">
                        <input
                                type="button"
                                id="btnExportarExcel"
                                name="btnExportarExcel"
                                class="btn_a btn_small"
                                title="Exportar"
                                value="Exportar">
                    </div>
                    <div class="col-4">
                        <input
                                type="button"
                                id="btnCancelarExportarExcel"
                                name="btnCancelarExportarExcel"
                                class="btn_a btn_small"
                                title="Cancelar"
                                value="Cancelar">
                    </div>
                </div>
            </div>
        </div>
    </div>--%>
    <div class="align-center">
        <div class="extra-padding-top">
            <div class="form-check">
                <label class="form-check-label">
                    <input
                            type="checkbox"
                            id="datosGenerales"
                            name="datosGenerales"
                            class="form-check-input"
                            value=""
                    >
                    Datos Generales.
                </label>
            </div>
<!--             <div class="form-check"> -->
<!--                 <label class="form-check-label"> -->
<!--                     <input -->
<!--                             type="checkbox" -->
<!--                             id="componentesAlmacenamiento" -->
<!--                             name="componentesAlmacenamiento" -->
<!--                             class="form-check-input" -->
<!--                             value="" -->
<!--                     > -->
<!--                     Componentes de Almacenamiento. -->
<!--                 </label> -->
<!--             </div> -->
            <div class="form-check">
                <label class="form-check-label">
                    <input
                            type="checkbox"
                            id="FichaTecnicaCL"
                            name="FichaTecnicaCL"
                            class="form-check-input"
                            value="FichaTecnicaCL"
                    >
                    Ficha Técnica de Tanques CL.
                </label>
            </div>
            <div class="form-check">
                <label class="form-check-label">
                    <input
                            type="checkbox"
                            id="InspMantLimp"
                            name="InspMantLimp"
                            class="form-check-input"
                            value="InspMantLimp"
                    >
                    Inspecciones/Mantenimientos/Limpieza.
                </label>
            </div>
            <div class="form-check">
                <label class="form-check-label">
                    <input
                            type="checkbox"
                            id="PruebaHermeticidad"
                            name="PruebaHermeticidad"
                            class="form-check-input"
                            value="PruebaHermeticidad"
                    >
                    Prueba de Hermeticidad de STE.
                </label>
            </div>
            <div class="form-check">
                <label class="form-check-label">
                    <input
                            type="checkbox"
                            id="RepruebaGNV"
                            name="RepruebaGNV"
                            class="form-check-input"
                            value="RepruebaGNV"
                    >
                    Repruebas de Cilindros de GNV-C.
                </label>
            </div>
                        <div class="form-check">
                <label class="form-check-label">
                    <input
                            type="checkbox"
                            id="RepruebaGNC"
                            name="RepruebaGNC"
                            class="form-check-input"
                            value="RepruebaGNC"
                    >
                    Repruebas de Cilindros de GNC.
                </label>
            </div>
            <div class="form-check">
                <label class="form-check-label">
                    <input
                            type="checkbox"
                            id="InspeccionTanqueGnl"
                            name="InspeccionTanqueGnl"
                            class="form-check-input"
                            value="InspeccionTanqueGnl"
                    >
                    Inspecciones y/o Pruebas de Tanques de GNL
                </label>
            </div>
            <div class="form-check">
                <label class="form-check-label">
                    <input
                            type="checkbox"
                            id="PruebaGLP"
                            name="PruebaGLP"
                            class="form-check-input"
                            value="PruebaGLP"
                    >
                    Inspecciones de Tanques de GLP.
                </label>
            </div>
            <!-- ENE 147 -->
            <div class="form-check">
                <label class="form-check-label">
                    <input
                            type="checkbox"
                            id="fichaTecnicaTanqueGlp"
                            name="fichaTecnicaTanqueGlp"
                            class="form-check-input"
                            value="fichaTecnicaTanqueGlp"
                    >
                    Ficha Técnica de Tanques de GLP.
                </label>
            </div>
            <!-- FIN ENE 147 -->
        </div>
        <div class="extra-padding-top extra-padding-bottom">
            <input
                    type="button"
                    id="btnExportarExcel"
                    name="btnExportarExcel"
                    class="btn_a btn_small extra-margin-right btn_disable"
                    title="Exportar"
                    value="Exportar"
                    disabled>
            <input
                    type="button"
                    id="btnCancelarExportarExcel"
                    name="btnCancelarExportarExcel"
                    class="btn_a btn_small"
                    title="Cancelar"
                    value="Cancelar">
        </div>
    </div>
</form>
</body>
</html>