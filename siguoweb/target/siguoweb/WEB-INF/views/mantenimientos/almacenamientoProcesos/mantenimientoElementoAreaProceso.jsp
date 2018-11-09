<!--  
* Resumen                        
* Objeto                 : mantenimientoElementoAreaProceso.jsp
* Descripción            : Vista que contiene el mantenimiento de los Certificados.
* Fecha de Creación      : 05/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS18.
* Autor                  : Hernán Torres.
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
        <script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/almacenamientoProcesos/mantenimientoElementoAreaProceso.js" />' charset="utf-8"></script>
        <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
    <body>
		<div id="formularioElementoAreaProceso" class="form">
            <form id="formMantElementos" action="/siguoweb/pages/areaProceso/guardarElementoAreaProceso" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
                <div id="divMensajeValidaFormMantElementos" class="errorMensaje" style="display: none"></div>
                
                <input type="hidden" id="accionElemento" name="accionElemento" value="${accionElemento}">
                <input type="hidden" id="tipoElemento" name="tipoElemento" value="${tipoElemento}">
                <input type="hidden" id="idElemento" name="idElemento" value="${elemento.idElementoAreaProceso}">
                
                <c:if test="${tipoElemento=='Compresor'}">
	                <div class="filaForm">
	                    <div class="lbl-tnq-medium"><label >Compresor GLP N°:</label></div>
						<div style="margin-right: 13px;"></div>
	                    <div>
	                    	<input type="text" id="idNumeroCompresor" name="idNumeroCompresor" class="ipt-tnq-small" value="${elemento.numeroElemento}" disabled="disabled"/>
	                    </div>
	                </div>
                </c:if>
                <c:if test="${tipoElemento=='Bomba'}">
	                <div class="filaForm">
	                    <div class="lbl-tnq-medium"><label >Bomba GLP N°:</label></div>
	                    <div style="margin-right: 13px;"></div>
	                    <div>
	                    	<input type="text" id="idNumeroBomba" name="idNumeroBomba" class="ipt-tnq-small" value="${elemento.numeroElemento}" disabled="disabled"/>
	                    </div>
	                </div>
                </c:if>
                <div class="filaForm">
                    <div class="lbl-tnq-medium"><label >Marca(*):</label></div>
                    <div style="margin-right: 13px;"></div>
                    <div>
                    	<input type="text" id="idMarca" name="idMarca" class="ipt-tnq-small" maxlength="100" value="${elemento.marca}" validate="[O]"/>
                    </div>
                </div>
                <div class="filaForm">
                    <div class="lbl-tnq-medium"><label >Modelo(*):</label></div>
                      <div style="margin-right: 13px;"></div>
                    <div>
                    	<input type="text" id="idModelo" name="idModelo" class="ipt-tnq-small" maxlength="100" value="${elemento.modelo}" validate="[O]" />
                    </div>
                </div>
                <div class="filaForm">
                    <div class="lbl-tnq-medium"><label >Serie:</label></div>
                    <div style="margin-right: 13px;"></div>
                    <div>
                    	<input type="text" id="idSerie" name="idSerie" class="ipt-tnq-small" maxlength="100" value="${elemento.serie}" />
                    </div>
                </div> 
            </form>
            <p/>
        </div>
        <div class="txt-obligatorio">(*) Campos obligatorios</div>
        <div class="filaForm" style="text-align: center;">
	        <div id="botonGuardarElementoAreaProceso" class="botones" >
	        	<div>
	        		<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarElementoAreaproceso" title="Guardar" onclick=""/>
	        	</div>
	        </div>
	        <div id="botonEditarElementoAreaProceso" class="botones" >
	        	<div  >
	        		<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarElementoAreaproceso" title="Guardar" onclick=""/>
	        	</div>
	        </div>
	        <div class="lbl-ap-espacio"></div>
	        <input id="btnCerrarMantenimientoElemento" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
	    </div>
    </body>
</html>
