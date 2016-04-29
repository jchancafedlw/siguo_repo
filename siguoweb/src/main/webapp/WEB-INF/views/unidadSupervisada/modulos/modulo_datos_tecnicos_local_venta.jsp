<%-- 
    Document   : modulo_datos_tecnicos_local_venta
    Created on : 27/01/2014, 04:55:02 PM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosTecnicosLocalVenta.js" />" charset="utf-8"></script>	
    </head> 
    <body>
    	<fieldset>  
    		<legend>Productos que comercializa a la fecha</legend>
    		<div>
    		<form id="formDatosTecnicosLocal">
    		<div id="divMensajeValidacionCreacionDatosTecnicosLocal" class="errorMensaje" tabindex='1' style="display: none"></div>
    		<table style="margin:auto; width: 100%" id="tblProducto" class="tblFormulario" >
    			<tr valign="top" id="trProductos" >
    				<td width="120px">
	               		<label>Producto(s)(*):</label>
	               	</td>
    			</tr>
    		</table>
    		<table style="margin:auto; width: 100%" class="tblFormulario">
                <tr>
   		            <td nowrap="nowrap" width="120px"><label>Capacidad Total (*):</label></td>
           		    <td width="120px">
               				<input id="new_txtCapacidadTotalITF" type="text" name="capacidad" value="" style="width:80px;" validate="[O]"/>
               		</td>
					<td width="120px"><label>Unidad Medida:</label></td>
					<td>
						<input id="new_txtIdUnidadMedida" type="hidden" name="idUnidadMedida" value=""/>
						<input id="new_txtDescipcionUnidadMedida" type="hidden" name="nombreLargoUnidadMedida" value=""/>
						<input id="new_txtDescipcionUnidadMedidaShow" type="text" value="" disabled="disabled"/>
					</td>
           		</tr>
           		<tr>
                	<td colspan="4" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
		        </tr>
			</table>
			</form> 
			<table class="centerTable">
				<tr class="horizontalTableSpacer"></tr>
				<tr>	            	
					<td>
						<button id="btnGuardarDatosTecnicos" name="btnGuardarDatosTecnicos" type="button" title="Guardar" class="btnGuardar">Guardar</button>
					</td>
	            </tr>
			</table>
			</div>
		</fieldset>
		<br/>

		<fieldset>   
			<legend>Certificados de Conformidad</legend> 
			<table class="tblFormulario">
				<tr>
					<td style="width:100px;"><label>Certificado de Conformidad:</label></td>
					<td><button id="btnMostrarNuevoCertificado" type="button" title="Agregar Certificado" class="btnNuevo">Nuevo</button></td>
				</tr>
			</table>
			<table id="gridCertificados"></table>
			<ul id='contextMenuCertificados'>
				<li><a id='linkVerCertificado' data-icon='ui-icon-search' title='Ver Certificado'>Ver Certificado</a></li>
				<li class='menuItemEditar'> <a id='linkEditarCertificado' data-icon='ui-icon-pencil' title='Editar Certificado'>Editar Certificado</a></li>
				<li class='menuItemEditar'> <a id='linkEliminarCertificado' data-icon='ui-icon-trash' title='Eliminar Certificado'>Eliminar Certificado</a></li>
			</ul>
		</fieldset>
		<div id="dialogNuevoCertificado" title="Nuevo Certificado de Conformidad">
			<form id="formNuevoCertificado">
				<div id="divNewMensajeValidacionCertificado" class="errorMensaje" tabindex='1' style="display: none"></div>
				<input id="new_aucIdPlantaEnvasadora" name="idPlanta" type="hidden" />
				<div style="margin:auto; display:table;">
					<table>
						<tr>
			                <td><label>Código Certificado(*):</label></td>
			                <td>
	                     		<input id="new_txtCodigoCertificado" name="codigoCertificado" maxlength="30" type="text" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			                <td><label>Capacidad Total(*):</label></td>
			                <td>
	                     		<input id="new_txtCapacidadTotal" name="capacidadTotal" type="text" maxlength="8" validate="[O][SN2D]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Fecha Emisión(*):</label></td>
			                <td>
	                  			<input id="new_dtpFechaEmision" name="fechaEmision" type="text" validate="[O][FECHA]"/>
	                  			<label class="obligatorio">*</label>  
			                </td>
			                <td><label>Fecha Vencimiento(*):</label></td>
			                <td>
	                  			<input id="new_dtpFechaVencimiento" name="fechaVencimiento" type="text" validate="[O][FECHA]"/>
	                  			<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			            	<td><label>Planta Envasadora(*):</label></td>
			            	<td colspan="3">
			            		<input id="new_aucPlantaEnvasadora" style="width:435px;" name="nombreComercialPlanta" type="text" validate="[O]"/>
			            		<label class="obligatorio">*</label>
			            	</td>
			            </tr>
			            <tr>
			                <td><label>Signos:</label></td>
			                <td>
	                  			<input id="new_txtSigno" name="signoPlanta" type="text" disabled="disabled"/>
	                  			<input id="new_txtSignoHidden" name="signoPlanta" type="hidden"/>
			                </td>
			                <td><label>Color:</label></td>
			                <td>
	                  			<input id="new_txtColor" name="colorPlanta" type="text" disabled="disabled"/>
	                  			<input id="new_txtColorHidden" name="colorPlanta" type="hidden"/>
			                </td>
			            </tr>
			            <tr>
			                <td><label>Nombre Firmante(*):</label></td>
			                <td colspan="3">
	                     		<input id="new_txtNombreFirmante" style="width:435px;" name="nombreFirmante" maxlength="100" type="text" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>DNI Firmante(*):</label></td>
			                <td colspan="3">
	                     		<input id="new_txtDniFirmante" name="dniFirmante" type="text" max="8" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Observaciones:</label></td>
			                <td colspan="3">
	                  			<textarea id="new_txtDescripcion" name="descripcion" rows="2" maxlength="300" style="width: 435px;"></textarea>  
			                </td>
			            </tr>
			            <tr>
                			<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
            			</tr>
			            <tr>
							<td colspan="4" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="4" class="botones">
								<button id="btnCrearCertificado" type="button" title="Crear Certificado" class="btnGuardar">Guardar</button>
								<button id="btnCerrarNuevoCertificado" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionNuevoCertificado" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionNuevoCertificadoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionNuevoCertificadoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		<div id="dialogVerCertificado" title="Detalle Certificado de Conformidad">
			<div style="margin:auto; display:table;">
				<table>
					<tr>
		                <td><label>Código Certificado(*):</label></td>
		                <td>
                     		<input id="det_txtCodigoCertificado" name="codigoCertificado" type="text" disabled="disabled"/>
		                </td>
		                <td><label>Capacidad Total(*):</label></td>
		                <td>
                     		<input id="det_txtCapacidadTotal" name="capacidadTotal" type="text" disabled="disabled"/>
		                </td>
		            </tr>
		            <tr>
		                <td><label>Fecha Emisión(*):</label></td>
		                <td>
                  			<input id="det_dtpFechaEmision" name="fechaEmision" type="text" disabled="disabled"/>
		                </td>
		                <td><label>Fecha Vencimiento(*):</label></td>
		                <td>
                  			<input id="det_dtpFechaVencimiento" name="fechaVencimiento" type="text" disabled="disabled"/>
		                </td>
		            </tr>
		            <tr>
		            	<td><label>Planta Envasadora(*):</label></td>
		            	<td colspan="3">
		            		<input id="det_aucPlantaEnvasadora" style="width:435px;" name="nombreComercialPlanta" type="text" disabled="disabled">
		            	</td>
		            </tr>
		            <tr>
		                <td><label>Signo:</label></td>
		                <td>
                  			<input id="det_txtSigno" name="signoPlanta" type="text" disabled="disabled"/>
		                </td>
		                <td><label>Color:</label></td>
		                <td>
                  			<input id="det_txtColor" name="colorPlanta" type="text" disabled="disabled"/>
		                </td>
		            </tr>
		            <tr>
		                <td><label>Nombre Firmante(*):</label></td>
		                <td colspan="3">
                     		<input id="det_txtNombreFirmante" style="width:435px;" name="nombreFirmante" type="text" disabled="disabled"/>
		                </td>
		            </tr>
		            <tr>
		                <td><label>DNI Firmante(*):</label></td>
		                <td colspan="3">
                     		<input id="det_txtDniFirmante" name="dniFirmante" type="text" disabled="disabled"/>
		                </td>
		            </tr>
		            <tr>
		                <td><label>Observaciones:</label></td>
		                <td colspan="3">
                  			<textarea id="det_txtDescripcion" name="descripcion" rows="2" style="width: 435px;" disabled="disabled"></textarea>  
		                </td>
		            </tr>
		            <tr>
                		<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
            		</tr>
		            <tr>
						<td colspan="4" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="4" style="text-align:center;">
							<button id="btnCerrarVerCertificado" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
						</td>
					</tr>
				</table>
			</div>
		</div>
		<div id="dialogEditarCertificado" title="Editar Certificado de Conformidad">
			<form id="formEditarCertificado">
					<div id="divEditMensajeValidacionCertificado" class="errorMensaje" tabindex='1' style="display: none"></div>
					<input id="edt_aucIdPlantaEnvasadora" name="idPlanta" type="hidden" />
					<input id="edt_txtIdCertificado" name="idCertificadoConformidad" type="hidden"/>
					<input id="edt_aucEstado" name="estado" type="hidden" />
					<table>
						<tr>
			                <td><label>Código Certificado(*):</label></td>
			                <td>
	                     		<input id="edt_txtCodigoCertificado" name="codigoCertificado" maxlength="30" type="text" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			                <td><label>Capacidad Total(*):</label></td>
			                <td>
	                     		<input id="edt_txtCapacidadTotal" name="capacidadTotal" type="text" maxlength="8" validate="[O][SN2D]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Fecha Emisión(*):</label></td>
			                <td>
	                  			<input id="edt_dtpFechaEmision" name="fechaEmision" type="text" validate="[O][FECHA]"/>
	                  			<label class="obligatorio">*</label>  
			                </td>
			                <td><label>Fecha Vencimiento(*):</label></td>
			                <td>
	                  			<input id="edt_dtpFechaVencimiento" name="fechaVencimiento" type="text" validate="[O][FECHA]"/>
	                  			<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			            	<td><label>Planta Envasadora(*):</label></td>
			            	<td colspan="3">
			            		<input id="edt_aucPlantaEnvasadora" style="width:435px;" name="nombreComercialPlanta" type="text" validate="[O]">
			            		<label class="obligatorio">*</label>
			            	</td>
			            </tr>
			            <tr>
			                <td><label>Signo:</label></td>
			                <td>
	                  			<input id="edt_txtSigno" name="signoPlanta" type="text" disabled="disabled"/>
	                  			<input id="edt_txtSignoHidden" name="signoPlanta" type="hidden"/>
			                </td>
			                <td><label>Color:</label></td>
			                <td>
	                  			<input id="edt_txtColor" name="colorPlanta" type="text" disabled="disabled"/>
	                  			<input id="edt_txtColorHidden" name="colorPlanta" type="hidden"/>
			                </td>
			            </tr>
			            <tr>
			                <td><label>Nombre Firmante(*):</label></td>
			                <td colspan="3">
	                     		<input id="edt_txtNombreFirmante" style="width:435px;" name="nombreFirmante" maxlength="100" type="text" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>DNI Firmante(*):</label></td>
			                <td colspan="3">
	                     		<input id="edt_txtDniFirmante" name="dniFirmante" type="text" maxlength="8" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
<!-- 			            <tr> -->
<!-- 			                <td><label>Activo:</label></td> -->
<!-- 			                <td colspan="3"> -->
<!-- 	                  			<input id="edt_chkCertificadoActivo" type="checkbox"> -->
<!-- 	                  			<label for="edt_chkCertificadoActivo" class="checkbox"></label>    -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
			            <tr>
			                <td><label>Observaciones:</label></td>
			                <td colspan="3">
	                  			<textarea id="edt_txtDescripcion" name="descripcion" rows="3" maxlength="300" style="width: 435px;"></textarea>  
			                </td>
			            </tr>
			            <tr>
                			<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
            			</tr>
			            <tr>
							<td colspan="4" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="4" class="botones">
								<button id="btnEditarCertificado" type="button" title="Editar Certificado" class="btnGuardar">Guardar</button>
								<button id="btnCerrarEditarCertificado" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
							</td>
						</tr>
					</table>
<!-- 				</div> -->
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionEditarCertificado" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionEditarCertificadoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionEditarCertificadoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>  
		<div id="dialogConfirmacionGuardarDatosTecnicos" title="Confirmación" style="display: none;" class="dialog">			
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label class="mensaje">¿Está seguro de guardar los Datos Técnicos?</label>
			</p>
			<div class="botones">
				<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>		
		<div id="dialogConfirmacionEliminarCertificado" title="Confirmación" style="display: none;" class="dialog">
			<input type="hidden" id="dcect_idCertificadoConformidad"></input>
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label class="mensaje">¿Está seguro de eliminar el certificado de conformidad?</label>
			</p>
			<div class="botones">
				<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>
    </body>
</html>
