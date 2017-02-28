<!--  
* Resumen                        
* Objeto                 : mantenimientoCertificados.jsp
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
    	<script type="text/javascript" src="<c:url value="/javascript/osinergmin/third-party/jqueryForm/jquery.form.js" />" charset="utf-8"></script>
        <script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/almacenamientoProcesos/mantenimientoCertificados.js" />' charset="utf-8"></script>
        <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
    <body>
        
		<div id="formularioCertificado" class="form">
            <form id="formMantCertificados" action="/siguoweb/pages/tanque/guardarCertificado" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
                <div id="divMensajeValidaFormMantCertificados" class="errorMensaje" style="display: none"></div>
                
                <input type="hidden" id="accionCertificado" name="accionCertificado" value="${accionCertificado}">
                <input type="hidden" id="idTanque" name="idTanque" value="${certificado.idTanque}">
                
                <input type="hidden" id="idUMVidaUtil" name="idUMVidaUtil" value="${idUMVidaUtil}">
                <input type="hidden" id="idCertificadoTanque" name="idCertificadoTanque" value="${certificado.idCertificadoTanque}">
                <input type="hidden" id="idDocumentoAdjunto" name="idDocumentoAdjunto" value="${certificado.idDocumentoAdjunto.idDocumentoAdjunto}">
                <input type="hidden" id="tipoCertificadoTanque" name="tipoCertificadoTanque" value="${tipoCertificadoTanque}">
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-large"><label >N° de Certificado(*):</label></div>
                    
                    <div>
                    	<input type="text" id="idNumeroCertificado" name="idNumeroCertificado" maxlength=38 class="ipt-tnq-small" validate="[O]" value="${certificado.numeroCertificado}" />
                    </div>
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-large"><label>Entidad Certificadora:</label></div>
                    <div>
                        <select id="idEntidadCertificadora" name="idEntidadCertificadora" class="slct-large">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoEntidadCertificadora}" var="ec">
                                <option value='${ec.idMaestroColumna}' <c:if test="${(certificado.idEntidadCertificadora.idMaestroColumna==ec.idMaestroColumna)}">selected</c:if>>${ec.descripcion}</option>
                            </c:forEach>
                        </select>
                    </div> 
                </div> 
            </form>
               
			<c:if test="${tipoCertificadoTanque=='Conformidad'}">
				<div class="filaForm" style="margin-bottom:10px;">
				     <div class="lbl-tnq-large"><label >Fecha de Emisión:</label></div>
				     <div>
				     	<input type="text" id="idFechaEmision" name="idFechaEmision" maxlength=10 class="ipt-tnq-small" value="<fmtj:formatDate pattern="dd/MM/yyyy" value="${certificado.fechaEmision}" />" />
				     </div>
				 </div>
			</c:if>
			<c:if test="${tipoCertificadoTanque=='InspeccionAPI510'}">
				<div class="filaForm" style="margin-bottom:10px;">
				    <div class="lbl-tnq-large"><label>Fecha de Inspección: </label></div>
				    <div>
				        <input type="text" id="idFechaUltimaInspeccion" name="idFechaUltimaInspeccion" maxlength=10 class="ipt-tnq-small" value="<fmtj:formatDate pattern="dd/MM/yyyy" value="${certificado.fechaUltimaInspeccion}" />" />
					</div>
				
					<div class="lbl-tnq-large" style="margin-left:20px;"><label>Fecha de Próxima Inspección: </label></div>
					<div>
				    	<input type="text" id="idFechaProximaInspeccion" name="idFechaProximaInspeccion" maxlength=10 class="ipt-tnq-small"  value="<fmtj:formatDate pattern="dd/MM/yyyy" value="${certificado.fechaProximaInspeccion}" />" />
				    </div>
				</div>
				
				<div class="filaForm" style="margin-bottom:10px;">
					<div class="lbl-tnq-large"><label>Espesor de tapas actual(mm): </label></div>
                    <div>
                        <input type="text" id="idEspesorTapasActual" name="idEspesorTapasActual"  class="ipt-tnq-small two-digits" value="${certificado.espesorTapaActual}" />
                    </div>
				</div>
				
				<div class="filaForm" style="margin-bottom:10px;">
					<div class="lbl-tnq-large"><label>Espesor de cuerpo actual(mm): </label></div>
                    <div>
                        <input type="text" id="idEspesorCuerpoActual" name="idEspesorCuerpoActual"  class="ipt-tnq-small two-digits" value="${certificado.espesorCuerpoActual}" />
                    </div>
				</div>
				
				<div class="filaForm" style="margin-bottom:10px;">
				    <div class="lbl-tnq-large"><label>Vida Útil (años): </label></div>
				    <div>
				        <input type="text" id="idVidaUtil" name="idVidaUtil" class="ipt-tnq-small two-digits" value="${certificado.vidaUtil}" />
				    </div>
				</div>
			</c:if>
			<div>
				<div id="divImgDocumentoCertificado" class="vam" >
                    <input id="imgSubir" type="button" value="Adjuntar Documento" class="btn_a" style="width: 155px;"/>
				    <input type="text" id="idNombreArchivo" name="idNombreArchivo" style="width: 276px;" value="${certificado.idDocumentoAdjunto.nombreArchivo}" readonly="readonly"/>    
                </div>
			</div>
            <br/>
            <div class="txt-obligatorio">(*) Campos obligatorios</div>
        </div>
        
        <div  class="botones">
        	<div id="botonGuardarCertificadoTanque" style="display:inline-block;">
        		<div>
        			<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarCertificado" title="Guardar" onclick=""/>
        		</div>
        	</div>
        	<div id="botonEditarCertificadoTanque" style="display:inline-block;">
        		<div>
        			<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarCertificado" title="Guardar" onclick=""/>
        		</div>
        	</div>
        	<div class="lbl-ap-espacio" style="display:inline-block;"></div>
        	<input id="btnCerrarMantenimientoCertificadoTanque" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>
        
        <!-- Dialog para subir Archivos  -->
        <div class="dialog" id="dlgSubImagen" title="Subir Documento" style="display: none;">
            <fieldset>
                <legend>Subir Documento</legend>
                
                <form id="formDocumentoCertificado"  action="/siguoweb/pages/tanque/subirDocumentoCertificado" method="post" enctype="multipart/form-data" encoding="multipart/form-data" >
                    <input type="hidden" id="nombreArchivo" name="nombreArchivo" value="${certificado.idDocumentoAdjunto.nombreArchivo}" />
                    <input id="fileImagenDocumentoCertificado" name="archivos[0]" placeholder="" value="" type="file" validate="[O]" />
                    <input id="txtNombreFileImagenDocumentoCertificado" type="hidden" >
                    <button id="cargarDocumentoCertificado" class="btn_a btn_large" title="Subir Documento" type="button">Subir Documento</button>
                </form>
                <div></div>
            </fieldset>
        </div>
    </body>
</html>
