<!--  
* Resumen                        
* Objeto                 : mantenimientoTanques.jsp
* Descripción            : Vista que contiene el mantenimiento de los Tanques.
* Fecha de Creación      : 01/08/2016.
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
        <script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/almacenamientoProcesos/mantenimientoTanques.js" />' charset="utf-8"></script>
        <style>	
			.display{display:none;}				
		</style>
        <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
    <body>
        
		<div id="formularioTanque" class="form">
            <form id="formMantTanques" action="/siguoweb/pages/tanque/guardarTanque" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
                <div id="divMensajeValidaFormMantTanques" class="errorMensaje" style="display: none"></div>
                
                <input type="hidden" id="accionMantenimiento" name="accionMantenimiento" value="${accionMantenimiento}">
                <input type="hidden" id="idTanque" name="idTanque" value="${tanque.idTanque}">
                <input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${tanque.idUnidadSupervisada.idUnidadSupervisada}">
                <input type="hidden" id="tipoTanqueInicial" name="tipoTanqueInicial" value="${tipoTanqueInicial}">
                <input type="hidden" id="tipoInstalacionInicial" name="tipoInstalacionInicial" value="${tipoInstalacionInicial}">
                
                <input type="hidden" id="idUMCapacidadNominal" name="idUMCapacidadNominal" value="${idUMCapacidadNominal}">
                <input type="hidden" id="idUMPresionDisenio" name="idUMPresionDisenio" value="${idUMPresionDisenio}">
                <input type="hidden" id="idUMPresionPrueba" name="idUMPresionPrueba" value="${idUMPresionPrueba}">
                <input type="hidden" id="idUMPruebaRadiografica" name="idUMPruebaRadiografica" value="${idUMPruebaRadiografica}">
                <input type="hidden" id="idUMDiametroInterior" name="idUMDiametroInterior" value="${idUMDiametroInterior}">
                <input type="hidden" id="idUMDiametroExterior" name="idUMDiametroExterior" value="${idUMDiametroExterior}">
                <input type="hidden" id="idUMLongitudCilindro" name="idUMLongitudCilindro" value="${idUMLongitudCilindro}">
                <input type="hidden" id="idUMLongitudTotal" name="idUMLongitudTotal" value="${idUMLongitudTotal}">
                <input type="hidden" id="idUMEspesorTapa" name="idUMEspesorTapa" value="${idUMEspesorTapa}">
                <input type="hidden" id="idUMEspesorCuerpo" name="idUMEspesorCuerpo" value="${idUMEspesorCuerpo}">
                
                <div class="filaForm">
                    <div class="lbl-tnq-medium"><label >Tanque N°:</label></div>
                    
                    <div>
                    	<input type="text" id="idNumeroTanque" name="idNumeroTanque" class="ipt-tnq-small" value="${tanque.numeroTanque}" disabled/>
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Tipo de Tanque(*):</label></div>
                    <div>
                        <select id="idTipoTanque" name="idTipoTanque" class="slct-medium" validate="[O]">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoTipoTanque}" var="t">
                                <option value='${t.idMaestroColumna}' <c:if test="${(tanque.idTipoTanque.idMaestroColumna==t.idMaestroColumna) || (t.descripcion==tipoTanqueInicial)}">selected</c:if>>${t.descripcion}</option>
                            </c:forEach>
                        </select>
                    </div> 
                </div>
                <div class="filaForm">
                    <div class="lbl-tnq-medium"><label>N° Serie(*):</label></div>
                    <div>
                        <input type="text" id="idNumeroSerie" name="idNumeroSerie" maxlength=30 class="ipt-tnq-small" value="${tanque.serie}" validate="[O]"/>
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Capacidad Nominal (gal.)(*):</label></div>
                    <div>
                        <input type="text" id="idCapacidadNominal" name="idCapacidadNominal" maxlength=10 class="ipt-tnq-small"  value="${tanque.capacidadNominal}" validate="[O]"/>
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Tipo de Instalación(*):</label></div>
                    <div>
                        <select id="idTipoInstalacion" name="idTipoInstalacion" class="slct-medium" validate="[O]">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoTipoInstalacion}" var="ti">
                                <option value='${ti.idMaestroColumna}' <c:if test="${(tanque.idTipoInstalacion.idMaestroColumna==ti.idMaestroColumna) || (ti.descripcion==tipoInstalacionInicial)}">selected</c:if>>${ti.descripcion}</option>
                            </c:forEach>
                        </select>
                    </div> 
                </div> 
			</form> 
                <div class="filaForm">
                    <div class="lbl-tnq-medium"><label>Año de Fabricación: </label></div>
                    <div>
                        <input type="text" id="idAnioFabricacion" name="idAnioFabricacion" maxlength=4 class="ipt-tnq-small" value="${tanque.anioFabricacion}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Presión de Diseño (PSI): </label></div>
                    <div>
                        <input type="text" id="idPresionDisenio" name="idPresionDisenio" maxlength=10 class="ipt-tnq-small"  value="${tanque.presionDisenio}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Presión de Prueba (PSI): </label></div>
                    <div>
                        <input type="text" id="idPresionPrueba" name="idPresionPrueba" maxlength=10 class="ipt-tnq-small"  value="${tanque.presionPrueba}" />
                    </div>
                </div>
                
                <div class="filaForm">
                    <div class="lbl-tnq-medium"><label>Prueba Radiográfica (%): </label></div>
                    <div>
                        <input type="text" id="idPruebaRadiografica" name="idPruebaRadiografica" maxlength=3 class="ipt-tnq-small" value="${tanque.pruebaRadiografica}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Diámetro Interior (mm): </label></div>
                    <div>
                        <input type="text" id="idDiamentroInterior" name="idDiametroInterior" class="ipt-tnq-small two-digits"  value="${tanque.diametroInterior}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Diámetro Exterior (mm): </label></div>
                    <div>
                        <input type="text" id="idDiametroExterior" name="idDiametroExterior" class="ipt-tnq-small two-digits"  value="${tanque.diametroExterior}" />
                    </div>
                </div>
                
                <div class="filaForm">
                    <div class="lbl-tnq-medium"><label>Longitud de Cilindro (mm): </label></div>
                    <div>
                        <input type="text" id="idLongitudCilindro" name="idLongitudCilindro" class="ipt-tnq-small two-digits" value="${tanque.longitudCilindro}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Longitud Total (mm): </label></div>
                    <div>
                        <input type="text" id="idLongitudTotal" name="idLongitudTotal" class="ipt-tnq-small two-digits"  value="${tanque.longitudTotal}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Espesor de Tapas (mm): </label></div>
                    <div>
                        <input type="text" id="idEspesorTapas" name="idEspesorTapas" class="ipt-tnq-small two-digits"  value="${tanque.espesorTapas}" />
                    </div>
                </div>
                
                <div class="filaForm">
                    <div class="lbl-tnq-medium"><label>Espesor de Cuerpo (mm): </label></div>
                    <div>
                        <input type="text" id="idEspesorCuerpo" name="idEspesorCuerpo"  class="ipt-tnq-small two-digits" value="${tanque.espesorCuerpo}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Material de Tapas: </label></div>
                    <div>
                        <input type="text" id="idMaterialTapas" name="idMaterialTapas" maxlength=200 class="ipt-tnq-small"  value="${tanque.materialTapas}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Material de Cuerpo: </label></div>
                    <div>
                        <input type="text" id="idMaterialCuerpo" name="idMaterialCuerpo" maxlength=200 class="ipt-tnq-small"  value="${tanque.materialCuerpo}" />
                    </div>
                </div>
                 <p>&nbsp;</p>
                 	<div style="width: 400px;">
	                 	<label style="font-size:20px; font-weight: bold; color: black;display:inline-block;">Certificado de Conformidad</label>
	                 	<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" id="botonNuevaConformidad"  style="display:inline-block;float: right;">
	                 		<div>
	        				<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoCertificadoConformidad" title="Nuevo" onclick=""/>
	        				</div>
	                 	</div>
	                 </div>
                 	<p>&nbsp;</p>
                 	<div id='gridContenedorCertificadoConformidad' style="width:98%;"></div>
					<div id='divContextMenuCertificadoConformidad'></div>
					
					<div id="divTagEnlacesCertificadoConformidad" style="display:none;">
						<div id="divEnlaceTagConsultarCertificadoConformidad">
							<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
				            <seg:enlaceTag id="linkConsultarCertificadoConformidad" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
				            <span>Consultar</span>
						</div>
				       	<div id="divEnlaceTagEditarCertificadoConformidad">
				       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
				            <seg:enlaceTag id="linkEditarCertificadoConformidad" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
				            <span>Editar</span>
				       	</div>
				       	<div id="divEnlaceTagEliminarCertificadoConformidad">
				       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
				            <seg:enlaceTag id="linkEliminarCertificadoConformidad" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
				            <span>Eliminar</span>
						</div>
					</div>
                 <p>&nbsp;</p>
              	<div style="width: 400px;">
              		<label style="font-size:20px; font-weight: bold; color: black;display:inline-block;">Certificado de Inspección API 510</label>
              		<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" id="botonNuevaInspeccion"  style="display:inline-block;float: right;">	
              			<div>
              				<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoCertificadoInspeccionAPI510" title="Nuevo" onclick=""/>
              			</div>
              		</div>
              	</div>
              	<p>&nbsp;</p>
              	<div id='gridContenedorCertificadoInspeccionAPI510' style="width:98%;"></div>
				<div id='divContextMenuCertificadoInspeccionAPI510'></div>
		
				<div id="divTagEnlacesCertificadoInspeccionAPI510" style="display:none;">
					<div id="divEnlaceTagConsultarCertificadoInspeccionAPI510">
						<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
			            <seg:enlaceTag id="linkConsultarCertificadoInspeccionAPI510" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Consultar</span>
					</div>
			       	<div id="divEnlaceTagEditarCertificadoInspeccionAPI510">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
			            <seg:enlaceTag id="linkEditarCertificadoInspeccionAPI510" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Editar</span>
			       	</div>
			       	<div id="divEnlaceTagEliminarCertificadoInspeccionAPI510">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarCertificadoInspeccionAPI510" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar</span>
					</div>
				</div>
			
        
        </div>
        <div class="txt-obligatorio">(*) Campos obligatorios</div>
        <p>&nbsp;</p>
	        <div style="text-align: center;">
	        	<div id="botonGuardarTanque" class="botones" style="display:inline-block;">
	        		<div  >
	        		<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarTanque" title="Guardar" onclick=""/>
	        		</div>
				</div>
				<div id="botonEditarTanque" class="botones" style="display:inline-block;">
	        		<div  >
	        		<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarTanque" title="Guardar" onclick=""/>
	        		</div>
				</div>
				<div class="lbl-ap-espacio" style="display:inline-block;"></div>
				<input id="btnCerrarMantenimientoTanque" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
	        </div>
    </body>
</html>
