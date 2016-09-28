<!--  
* Resumen                        
* Objeto                 : islas.jsp
* Descripción            : Vista que contiene lo relacionado a mantenimientodetalleIsla.
* Fecha de Creación      : 18/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS16.
* Autor                  : Cristian Gonzalez Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
-->
<!--  Carga al inicio -->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
        <script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/despachos/detalleIsla/mantenimientodetalleIsla.js" />"charset="utf-8"></script>
    </head>
    <body>
        <style type="text/css">
            .cajatipodespacho { width:150px !important;}
        </style>
        <div id="formularioIsla" class="form">
            <form id="formMantDetalleIslas" action="/siguoweb/pages/isla/guardarIsla"
                  method="post" enctype="multipart/form-data"
                  encoding="multipart/form-data">
                <div id="divMensajeValidaFormMantDetalleIslas" class="errorMensaje"
                     style="display: none">
                </div>
                <div class="filaForm">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Isla N°:</label>
                    </div>
                    <div>
                        <input type="text" id="idNumeroIsla" name="idNumeroIsla" class="ipt-tnq-small" value="${numeroisla}" disabled />
                    </div>
                </div>
                <div class="filaForm" id="">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Tipo de Despacho: (*)</label>
                    </div>
                    <div> 
                        <select
                            id="idTipoDespacho" name="idTipoDespacho" class="divcombo" validate="[O]">
                            <c:forEach items="${listadoTipoDespacho}" var="tb">
                                <option value='${tb.idMaestroColumna}'>
                                    ${tb.descripcion}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                <div class="filaForm">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Eléctrico:</label>
                    </div>
                    <div>
                        <select class="divcombo" validate="[0]" id="idElectrico" name="idElectrico">
                            <option value="1">SI</option>
                            <option value="0">NO</option>
                        </select>
                    </div>
                </div>
                <div class="filaForm">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Mecánico:</label>
                    </div>
                    <div>
                        <select class="divcombo" validate="[0]" id="idMecanico" name="idMecanico">
                            <option value="1">SI</option>
                            <option value="0">NO</option>
                        </select>
                    </div>
                </div>
                <div class="filaForm">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Total mangueras Lado 1:</label>
                    </div>
                    <div>
                        <input type="text" id="idTotalMangueraLado1" name="idTotalMangueraLado1" class="ipt-tnq-small" maxlength="3"  />
                    </div>
                </div>
                <div class="filaForm">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Total mangueras Lado 2:</label>
                    </div>
                    <div>
                        <input type="text" id="idTotalMangueraLado2" name="idTotalMangueraLado2" class="ipt-tnq-small" maxlength="3" />
                    </div>
                </div>
                 <div class="txt-obligatorio">(*) Campos obligatorios</div>
            </form>
        </div>			
		<div class="botones">
                    <div style="display: inline-block;">
                        <seg:botonTag code="IN" value="Agregar Tipo de Despacho" styleClass="btn_a btn_large"
                                      id="btnGuardarDetalleIsla" title="Agregar Tipo de Despacho" onclick="" />
                    </div>
                    <input id="btnCerrarMantenimientoDetalleIsla" type="button" title="Cerrar"
                           class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>
    </body>
</html>