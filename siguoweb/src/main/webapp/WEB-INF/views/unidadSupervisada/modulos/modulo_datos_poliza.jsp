<%-- 
    Document   : modulo_datos_polizas
    Created on : 28/01/2014, 06:11:51 PM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosPolizas.js" />" charset="utf-8"></script>	
    </head> 
    <body>
    	<fieldset>   
<!-- 			<legend>Pólizas</legend>  -->
			<table class="tblFormulario">
				<tr>
					<td style="width:100px;"><label>Póliza de Seguro:</label></td>
					<td><button id="btnMostrarNuevaPoliza" type="button" title="Agregar Poliza" class="btnNuevo">Nuevo</button></td>
				</tr>
			</table>
			<table id="gridPolizas"></table>
			<ul id='contextMenuPolizas'>
				<li><a id='linkVerPoliza' data-icon='ui-icon-search' title='Ver P&oacute;liza'>Ver P&oacute;liza</a></li>
				<li class='menuItemEditar'><a id='linkEditarPoliza' data-icon='ui-icon-pencil' title='Editar P&oacute;liza'>Editar P&oacute;liza</a></li>
				<li class='menuItemEditar'><a id='linkEliminarPoliza' data-icon='ui-icon-pencil' title='Eliminar P&oacute;liza'>Eliminar P&oacute;liza</a></li>
			</ul>
		</fieldset>
		
		<div id="dialogNuevaPoliza" title="Nueva P&oacute;liza">
			<form id="formPoliza">
				<div id="divMensajeValidacionCreacionPoliza" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">
					<input id="txtAseguradoraDescripcion" name="aseguradora.descripcion" type="hidden"/>
					<input id="txtTipoPolizaDescripcion" name="tipoPoliza.descripcion" type="hidden"/>
					<input id="txtTipoMonedaDescripcion" name="moneda.descripcion" type="hidden"/>
					<table border="0">
						<tr>
			                <td><label>Nro. Póliza(*):</label></td>
			                <td>
	                     		<input id="txtNroPoliza" name="numeroPoliza" type="text" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Certificado Póliza(*):</label></td>
			                <td>
	                     		<input id="txtCertificadoPoliza" name="certificadoPoliza" type="text" validate="[O]" class="textoMayusculas"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
							<td><label>Tipo Póliza(*):</label></td>
							<td>
								<select	id="cmbTiposPoliza" name="tipoPoliza.idMaestroColumna" validate="[O]"></select>
								<label class="obligatorio">*</label>
							</td>	
						</tr>
						<tr>
							<td style="width:100px;"><label>Aseguradora(*):</label></td>
							<td style="width:250px;">
								<select	id="cmbAseguradoras" name="aseguradora.idMaestroColumna" validate="[O]"></select>
								<label class="obligatorio">*</label>
							</td>	
						</tr>
						<tr>
			                <td><label>Fecha Inicio(*):</label></td>
			                <td>
	                  			<input id="dtpFechaInicio" name="fechaInicio" type="text" class="calendarxxx" validate="[O][FECHA]"/>
	                  			<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Fecha Fin(*):</label></td>
			                <td>
	                  			<input id="dtpFechaFin" name="fechaFin" type="text" class="calendarxxx" validate="[O][FECHA]"/>
	                  			<label class="obligatorio">*</label>  
			                </td>
			            </tr>
						<tr>
			                <td><label>Monto Cobertura(*):</label></td>
			                <td>
	                     		<input id="txtMonto" name="montoCoberturaString" type="text" validate="[O][SN2D]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
							<td><label>Moneda(*):</label></td>
							<td>
								<select	id="cmbTiposMoneda" name="moneda.idMaestroColumna" validate="[O]"></select>
								<label class="obligatorio">*</label>
							</td>	
						</tr>
			            <tr>
			                <td><label>Número UIT(*):</label></td>
			                <td>
			                     <input id="txtMontoUIT" name="valorUitString" type="text" validate="[O][SN2D]"/>
			                     <label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Observaciones:</label></td>
			                <td>
	                  			<textarea id="txtObservaciones" name="observaciones" rows="3" style="width: 220px;" class="textoMayusculas"></textarea>  
			                </td>
			            </tr>
			            <tr>
		                	<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
		            	</tr>
						<tr>
							<td colspan="2" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="2" class="botones">
								<button id="btnCrearPoliza" type="button" title="Crear Poliza" class="btnGuardar">Guardar</button>
								<button id="btnCerrarNuevaPoliza" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionPoliza" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionPolizaSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionPolizaNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div> 
		<div id="dialogVerPoliza" title="Detalle P&oacute;liza">
			<div style="margin:auto; display:table;">
				<table border="0">
					<tr>
		                <td><label>Nro. Póliza(*):</label></td>
		                <td>
                     		<input id="det_txtNroPoliza" type="text" disabled="disabled"/>  
		                </td>
		            </tr>
		            <tr>
		                <td><label>Certificado Póliza(*):</label></td>
		                <td>
                     		<input id="det_txtCertificadoPoliza" type="text" disabled="disabled" class="textoMayusculas"/>
		                </td>
		            </tr>
		            <tr>
						<td><label>Tipo Póliza(*):</label></td>
						<td>
							<input id="det_txtTipoPoliza" type="text" disabled="disabled"/>
						</td>	
					</tr>
					<tr>
						<td style="width:100px;"><label>Aseguradora(*):</label></td>
						<td style="width:250px;">
							<input id="det_txtAseguradora" type="text" disabled="disabled"/>
						</td>	
					</tr>
					<tr>
		                <td><label>Fecha Inicio(*):</label></td>
		                <td>
                  			<input id="det_dtpFechaInicio" type="text" disabled="disabled"/>  
		                </td>
		            </tr>
		            <tr>
		                <td><label>Fecha Fin(*):</label></td>
		                <td>
                  			<input id="det_dtpFechaFin" type="text" disabled="disabled"/>  
		                </td>
		            </tr>
		            <tr>
		                <td><label>Monto Cobertura(*):</label></td>
		                <td>
                     		<input id="det_txtMonto" type="text" disabled="disabled"/>  
		                </td>
		            </tr>
		            <tr>
						<td><label>Moneda(*):</label></td>
						<td>
							<input id="det_txtTipoMoneda" type="text" disabled="disabled"/>
						</td>	
					</tr>
		            <tr>
		                <td><label>Número UIT(*):</label></td>
		                <td>
		                     <input id="det_txtMontoUIT" type="text" disabled="disabled"/>  
		                </td>
		            </tr>
		            <tr>
		                <td><label>Observaciones:</label></td>
		                <td>
                  			<textarea id="det_txtObservaciones" rows="3" style="width: 220px;" disabled="disabled" class="textoMayusculas"></textarea>  
		                </td>
		            </tr>
		            <tr>
                		<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
            		</tr>
					<tr>
						<td colspan="2" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="2" class="botones">
							<button id="btnCerrarVerPoliza" type="button" title="Cancelar" class="btnCancelar">Aceptar</button>
						</td>
					</tr>
				</table>
			</div>
		</div>
		<div id="dialogEditarPoliza" title="Editar P&oacute;liza" class="dialog">
			<form id="formEditarPoliza">
				<div id="divMensajeValidacionEdicionPoliza" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">
					<input id="edt_txtIndex" name="index" type="hidden"/>
					<input id="edt_txtIdPoliza" name="idPoliza" type="hidden"/>
					<input id="edt_txtAseguradoraDescripcion" name="aseguradora.descripcion" type="hidden"/>
					<input id="edt_txtTipoPolizaDescripcion" name="tipoPoliza.descripcion" type="hidden"/>
					<input id="edt_txtTipoMonedaDescripcion" name="moneda.descripcion" type="hidden"/>
					<table border="0">
						<tr>
			                <td><label>Nro. Póliza(*):</label></td>
			                <td>
	                     		<input id="edt_txtNroPoliza" name="numeroPoliza" type="text" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Certificado Póliza(*):</label></td>
			                <td>
	                     		<input id="edt_txtCertificadoPoliza" name="certificadoPoliza" type="text" validate="[O]" class="textoMayusculas"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
							<td><label>Tipo Póliza(*):</label></td>
							<td>
								<select	id="edt_cmbTiposPoliza" name="tipoPoliza.idMaestroColumna" validate="[O]"></select>
								<label class="obligatorio">*</label>
							</td>	
						</tr>
						<tr>
							<td style="width:100px;"><label>Aseguradora(*):</label></td>
							<td style="width:250px;">
								<select	id="edt_cmbAseguradoras" name="aseguradora.idMaestroColumna" validate="[O]"></select>
								<label class="obligatorio">*</label>
							</td>	
						</tr>
						<tr>
			                <td><label>Fecha Inicio(*):</label></td>
			                <td>
	                  			<input id="edt_dtpFechaInicio" name="fechaInicio" type="text" validate="[O][FECHA]"/>  
	                  			<label class="obligatorio">*</label>
			                </td>
			            </tr>
			            <tr>
			                <td><label>Fecha Fin(*):</label></td>
			                <td>
	                  			<input id="edt_dtpFechaFin" name="fechaFin" type="text" validate="[O][FECHA]"/>  
	                  			<label class="obligatorio">*</label>
			                </td>
			            </tr>
						<tr>
			                <td><label>Monto Cobertura(*):</label></td>
			                <td>
	                     		<input id="edt_txtMonto" name="montoCoberturaString" type="text" validate="[O][SN2D]"/>  
	                     		<label class="obligatorio">*</label>
			                </td>
			            </tr>
			            <tr>
							<td><label>Moneda(*):</label></td>
							<td>
								<select	id="edt_cmbTiposMoneda" name="moneda.idMaestroColumna" validate="[O]"></select>
								<label class="obligatorio">*</label>
							</td>	
						</tr>
			            <tr>
			                <td><label>Número UIT(*):</label></td>
			                <td>
			                     <input id="edt_txtMontoUIT" name="valorUitString" type="text" validate="[O][SN2D]"/>  
			                     <label class="obligatorio">*</label>
			                </td>
			            </tr>			           
			            <tr>
			                <td><label>Observaciones:</label></td>
			                <td>
	                  			<textarea id="edt_txtObservaciones" name="observaciones" rows="3" style="width: 220px;" class="textoMayusculas"></textarea>  
			                </td>
			            </tr>
			            <tr>
	                		<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
	            		</tr>
						<tr>
							<td colspan="2" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="2" class="botones">
								<button id="btnEditarPoliza" type="button" title="Editar Poliza" class="btnGuardar">Guardar</button>
								<button id="btnCerrarEditarPoliza" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div> 
		<div id="dialogConfirmacionEditarPoliza" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionEditarPolizaSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionEditarPolizaNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div> 
		<div id="dialogConfirmacionDialogEliminarPoliza" title="Confirmación" style="display: none;" class="dialog">
			<input type="hidden" id="dcepol_IndexPoliza" />
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label class="mensaje">¿Está seguro de eliminar la póliza?</label>
			</p>
			<div class="botones">
				<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div> 
    </body>
</html>
