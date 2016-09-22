<!--  
* Resumen                        
* Objeto                 : areaProceso.jsp
* Descripción            : Vista que contiene información del Area de Proceso.
* Fecha de Creación      : 22/07/2016.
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
    	<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/almacenamientoProcesos/areaProceso.js" />" charset="utf-8"></script>
    	<style>
			.display{display:none;}				
		</style>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
	<body>
    	<div style="text-align: center;">
	    	<div id="formularioAreaProceso" class="form">
	    		<form id="formMantAreaProceso" action="/siguoweb/pages/tanque/guardarCertificado" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
	    			<div id="divMensajeValidaFormMantAreaProceso" class="errorMensaje" style="display: none"></div>
	    			<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}">
			    	<input type="hidden" id="idAreaProceso" name="idAreaProceso" value="${areaProceso.idAreaProceso}">
			    	<input type="hidden" id="areaProceso" name="areaProceso" value="${areaProceso}">
			    	<input type="hidden" id="accion" value="${accion}">
			    	<input type="hidden" id="idUMAreaPlataforma" name="idUMAreaPlataforma" value="${idUMAreaPlataforma}">
			    	<input type="hidden" id="idUMAreaNoPlataforma" name="idUMAreaNoPlataforma" value="${idUMAreaNoPlataforma}">
		    		<div style="width: 100%;">
						<div class="filaForm">
		                    <div class="lbl-ap-large"><label >Cantidad de zonas de carga y/o descarga de GLP o granel(*):</label></div>
		                    
		                    <div>
		                    	<input type="text" id="idCantidadZonasCarga" name="idCantidadZonasCarga" validate="[O]" maxlength="10" class="ipt-ap-small" value="${areaProceso.cantidadZonasGlp}" />
		                    </div>
		                </div>
						<div class="filaForm">
		                    <div class="lbl-ap-large"><label >&Aacute;rea de plataforma(m2)(*):</label></div>
		                    
		                    <div>
		                    	<input type="text" id="idAreaPlataforma" name="idAreaPlataforma" validate="[O]" class="ipt-ap-small two-digits" value="${areaProceso.areaPlataforma}" />
		                    </div>
		                    <div class="lbl-ap-espacio"></div>
		                    <div class="lbl-ap-large"><label >N° de cilindros en plataforma:</label></div>
		                    
		                    <div>
		                    	<input type="text" id="idNumeroCilindrosPlataforma" name="idNumeroCilindrosPlataforma" maxlength="8" class="ipt-ap-small" value="${areaProceso.cantCilindrosPlataforma}" />
		                    </div>
		                </div>
		                <div class="filaForm">
		                    <div class="lbl-ap-large"><label >&Aacute;rea para almacenamiento de cilindros en zonas distintas a la plataforma (m2):</label></div>
		                    
		                    <div>
		                    	<input type="text" id="idAreaNoPlataforma" name="idAreaNoPlataforma" class="ipt-ap-small two-digits" value="${areaProceso.areaNoPlataforma}" />
		                    </div>
		                    <div class="lbl-ap-espacio"></div>
		                    <div class="lbl-ap-large"><label >N° de cilindros en zonas distintas de la plataforma:</label></div>
		                    
		                    <div>
		                    	<input type="text" id="idNumeroCilindrosNoPlataforma" name="idNumeroCilindrosNoPlataforma" maxlength="8" class="ipt-ap-small" value="${areaProceso.cantCilindrosNoPlataforma}" />
		                    </div>
		                </div>
						<p>&nbsp;</p>
						<div class="filaForm <c:if test="${tipo=='CO'}">display</c:if>" >
							<div id="botonNuevaBomba" style="width: 390px;">
								<label style="font-size:15px; font-weight: bold; color: black; ">Bombas GLP:</label>
								<div  style="display:inline-block;float: right;">
			                    	<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevaBomba" title="Nuevo" onclick=""/>
			                    </div>
			                </div>
			                <div class="lbl-ap-espacio"></div>
			                <div id="botonNuevoCompresor" style="width: 390px;">
								<label style="font-size:15px; font-weight: bold; color: black; ">Compresores GLP:</label>
								<div class="fila <c:if test="${tipo=='CO'}">display</c:if>"  style="display:inline-block;float: right;">
			                    	<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoCompresor" title="Nuevo" onclick=""/>
			                    </div>
		
							</div>
		                </div>
		                <p>&nbsp;</p>
						<div>
		                    <div style="display:inline-block;vertical-align:top;">
		                    	<div id='gridContenedorBomba' style="width:98%;"></div>
								<div id="divContextMenuBomba"></div>
								
								<div id="divTagEnlacesBomba" style="display:none;">
									<div id="divEnlaceTagConsultarBomba">
									    <span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
							            <seg:enlaceTag id="linkConsultarBomba" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
							            <span>Consultar</span>
									</div>
							       	<div id="divEnlaceTagEditarBomba">
							       	    <span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
							            <seg:enlaceTag id="linkEditarBomba" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
							            <span>Editar</span>
							       	</div>
							       	<div id="divEnlaceTagEliminarBomba">
							       	    <span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
							            <seg:enlaceTag id="linkEliminarBomba" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
							            <span>Eliminar</span>
									</div>
								</div>
		                    </div>
		                    <div style="display:inline-block;" class="lbl-ap-espacio"></div>
		                    <div style="display:inline-block;vertical-align:top;">
		                    	<div id='gridContenedorCompresor' style="width:98%;"></div>
								<div id="divContextMenuCompresor"></div>
								
								<div id="divTagEnlacesCompresor" style="display:none;">
									<div id="divEnlaceTagConsultarCompresor">
									    <span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
							            <seg:enlaceTag id="linkConsultarCompresor" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
							            <span>Consultar</span>
									</div>
							       	<div id="divEnlaceTagEditarCompresor">
							       	    <span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
							            <seg:enlaceTag id="linkEditarCompresor" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
							            <span>Editar</span>
							       	</div>
							       	<div id="divEnlaceTagEliminarCompresor">
							       	    <span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
							            <seg:enlaceTag id="linkEliminarCompresor" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
							            <span>Eliminar</span>
									</div>
								</div>
		                    </div>
		                </div>
		                <p>&nbsp;</p>
						<div class="filaForm">
		                    <div class="lbl-ap-large"><label >N° de Bombas de GLP:</label></div>
		                    
		                    <div style="width:175px;">
		                    	<input type="text" id="idNumeroBombas" name="idNumeroBombas" style="width:40px; display:inline-block;float: right;" disabled="disabled"/>
		                    </div>
		                    <div class="lbl-ap-espacio"></div>
		                    <div class="lbl-ap-large"><label >N° de Compresores de GLP:</label></div>
		                    
		                    <div style="width:175px;">
		                    	<input type="text" id="idNumeroCompresoras" name="idNumeroCompresoras" style="width:40px; display:inline-block;float: right;" disabled="disabled"/>
		                    </div>
		                </div>
		                <p>&nbsp;</p>
		                <div id="idSistemasEnvasado" style="text-align: center;">
						</div>
						<p>&nbsp;</p>
						<div id="idCilindros" class="filaForm">
		                </div>
					</div>
				</form>
				<p>&nbsp;</p>
				<div class="txt-obligatorio">(*) Campos obligatorios</div>
				<p>&nbsp;</p>
			    <div id="botonGuardarAreaProceso" class="botones">
		        	<div class="filaForm <c:if test="${tipo=='CO'}">display</c:if>" style="display:inline-block;">
		        		<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarAreaProceso" title="Guardar" onclick=""/>
					</div>
		        </div>
				<div id="botonModificarAreaProceso" class="botones">
		        	<div  style="display:inline-block;">
		        		<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarAreaProceso" title="Guardar" onclick=""/>
					</div>
		        </div>
			</div>
		</div>
		<div id="dialogMantenimientoElementoAreaProceso" class="dialog" style="display:none;"></div>
    </body>
</html>
