<%-- 
    Document   : modulo_datos_tecnicos
    Created on : 27/01/2014, 04:55:02 PM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/rho.js" />" charset="utf-8"></script>	
    </head> 
    <body>
    	<fieldset>   
			<legend>Registros Registro de Hidrocarburo</legend> 			
			<table cellspacing="7">
				<tr>
					<td><label for="btnMostrarNuevoRho">Registro de Hidrocarburos:</label></td>
					<td><button id="btnMostrarNuevaRho" type="button" title="Agregar R.H.O." class="btnNuevo">Nuevo</button></td>
				</tr>
			</table>
			<div id="gridContenedorRHO" style="width:98%; margin:auto;"></div>
			<div id="divContextMenuRho"></div> 
			<br/>
		</fieldset>
		
		<div id="dialogNuevoRho" title="Nuevo R.H.O." class="dialog">
			<form id="formRho">
				<div style="margin:auto; display:table;">
					<table border="0" cellspacing="7" >
						<tr>
			                <td><label>Numero de Registro de Hidrocarburo:</label></td>
			                <td>
	                     		<input id="txtNroPoliza" name="nroPoliza" type="text"/>
	                     		<label>*</label>  
			                </td>
			            </tr>
						<tr>
							<td style="width:100px;"><label>Fecha de aprobación: </label></td>
							<td style="width:250px;">
								<input id="dtpFechaAprobacion" name="fechaAprobacion" type="text"/>
								<label>*</label>
							</td>	
						</tr>
						<tr>
			                <td><label>Fecha Emisión:</label></td>
			                <td>
	                  			<input id="dtpFechaEmision" name="fechaEmision" type="text"/>
	                  			<label>*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Fecha Inicio Suspensión:</label></td>
			                <td>
	                  			<input id="dtpFechaInicioSuspension" name="fechaInicioSuspencion" type="text"/>
	                  			<label>*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Fecha Fin Suspensión:</label></td>
			                <td>
	                  			<input id="dtpFechaFinSuspension" name="fechaFinSuspension" type="text"/>
	                  			<label>*</label>  
			                </td>
			            </tr>			            
						<tr>
							<td colspan="2" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="2" style="text-align:center;">
								<button id="btnCrearRho" type="button" title="Crear R.H.O." class="btnGuardar">Crear R.H.O.</button>
								<button id="btnCerrarNuevoRho" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>						
					</table>
				</div>
				<div id="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>

		<div id="dialogConfirmacionNuevoRho" title="Confirmación" class="dialog">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div id="botones">
				<button id="btnConfirmacionNuevoRhoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionNuevoRhoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div> 

		<div id="dialogVerRhoEog" title="Detalle R.H.O." class="dialog" >		
			<div style="margin:auto; display:table;">
				<table border="0" cellspacing="7">
					<tr>
		                <td><label>Numero de Registro de Hidrocarburo:</label></td>
		                <td>
                     		<input id="verNroRho" name="nroRho" type="text" readonly="readonly"/>
                     		<label>*</label>  
		                </td>
		            </tr>
					<tr>
						<td style="width:100px;"><label>Fecha de aprobación: </label></td>
						<td style="width:250px;">
							<input id="verDtpFechaAprobacion" name="fechaAprobacion" type="text" readonly="readonly"/>
							<label>*</label>
						</td>	
					</tr>
					<tr>
		                <td><label>Fecha Emisión:</label></td>
		                <td>
                  			<input id="verDtpFechaEmision" name="fechaEmision" type="text" readonly="readonly"/>
                  			<label>*</label>  
		                </td>
		            </tr>
		            <tr>
		                <td><label>Fecha Inicio Suspensión:</label></td>
		                <td>
                  			<input id="verDtpFechaInicioSuspension" name="fechaInicioSuspencion" type="text" readonly="readonly"/>
                  			<label>*</label>  
		                </td>
		            </tr>
		            <tr>
		                <td><label>Fecha Fin Suspensión:</label></td>
		                <td> 
                  			<input id="verDtpFechaFinSuspension" name="fechaFinSuspension" type="text" readonly="readonly"/>
                  			<label>*</label>  
		                </td>
		            </tr>	
		            <tr>
		            	<td><label>Activo</label></td>
		            	<td><input id="edt_chkActivo" name="activo" type="checkbox" value="true" /></td>
		            </tr>		            
					<tr>
						<td colspan="2" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align:center;">
<!-- 							<button id="btnVrRho" type="button" title="Crear R.H.O." class="btnGuardar">Ver R.H.O.</button> -->
							<button id="btnCerrarVerRho" type="button" title="Cancelar" class="btnCancelar">Cerrar</button>
						</td>
					</tr>
				</table>
			</div>
		</div>
		
		
		<div id="dialogConfirmacionEditarRho" title="Confirmación" class="dialog">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensajeEditar"></label>
			</p>
			<div id="botones">
				<button id="btnConfirmacionEditarRhoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionEditarRhoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div> 
		
		<div id="dialogEditarRhoEog" title="Editar R.H.O." class="dialog" >		
			<div style="margin:auto; display:table;">
				<table border="0" cellspacing="7">
					<tr>
		                <td><label>Numero de Registro de Hidrocarburo:</label></td>
		                <td>
                     		<input id="edtNroRho" name="nroRho" type="text"/>
                     		<label>*</label>  
		                </td>
		            </tr>
					<tr>
						<td style="width:100px;"><label>Fecha de aprobación: </label></td>
						<td style="width:250px;">
							<input id="edtDtpFechaAprobacion" name="fechaAprobacion" type="text"/>
							<label>*</label>
						</td>	
					</tr>
					<tr>
		                <td><label>Fecha Emisión:</label></td>
		                <td>
                  			<input id="edtDtpFechaEmision" name="fechaEmision" type="text"/>
                  			<label>*</label>  
		                </td>
		            </tr>
		            <tr>
		                <td><label>Fecha Inicio Suspensión:</label></td>
		                <td>
                  			<input id="edtDtpFechaInicioSuspension" name="fechaInicioSuspencion" type="text"/>
                  			<label>*</label>  
		                </td>
		            </tr>
		            <tr>
		                <td><label>Fecha Fin Suspensión:</label></td>
		                <td> 
                  			<input id="edtDtpFechaFinSuspension" name="fechaFinSuspension" type="text"/>
                  			<label>*</label>  
		                </td>
		            </tr>	
		            <tr>
		            	<td><label>Activo</label></td>
		            	<td><input id="edt2_chkActivo" name="activo" type="checkbox" value="true" /></td>
		            </tr>		            
					<tr>
						<td colspan="2" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align:center;">
							<button id="btnActualizarEditarRho" type="button" title="Editar R.H.O." class="btnGuardar">Actualizar R.H.O.</button>
							<button id="btnCancelatEditarRho" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
						</td>
					</tr>
				</table>
			</div>
		</div>

<!-- 		<div id="dialogVerRho22" title="Detalle R.H.O." class="dialog" style="display: none;"> -->
<!-- 			<div style="margin:auto; display:table;"> -->
<!-- 				<table border="0" cellspacing="7"> -->
<!-- 					<tr> -->
<!-- 		                <td><label>Codigo:</label></td> -->
<!-- 		                <td> -->
<!--                      		<input id="det_txtCodigoCertificado" name="codigoCertificado" type="text" disabled="disabled"/> -->
<!-- 		                </td> -->
<!-- 		            </tr> -->
<!-- 		            <tr> -->
<!-- 		                <td><label>Fecha Emisión:</label></td> -->
<!-- 		                <td> -->
<!--                   			<input id="det_dtpFechaEmision" name="fechaEmision" type="text" disabled="disabled"/> -->
<!-- 		                </td> -->
<!-- 		            </tr> -->
<!-- 		            <tr> -->
<!-- 		                <td><label>Fecha Vencimiento:</label></td> -->
<!-- 		                <td> -->
<!--                   			<input id="det_dtpFechaVencimiento" name="fechaVencimiento" type="text" disabled="disabled"/> -->
<!-- 		                </td> -->
<!-- 		            </tr> -->
<!-- 		            <tr> -->
<!-- 		                <td><label>Capacidad Total:</label></td> -->
<!-- 		                <td> -->
<!--                      		<input id="det_txtCapacidadTotal" name="capacidadTotal" type="text" disabled="disabled"/> -->
<!-- 		                </td> -->
<!-- 		            </tr> -->
<!-- 		            <tr> -->
<!-- 		                <td><label>Nombre Firmante:</label></td> -->
<!-- 		                <td> -->
<!--                      		<input id="det_txtNombreFirmante" name="nombreFirmante" type="text" disabled="disabled"/> -->
<!-- 		                </td> -->
<!-- 		            </tr> -->
<!-- 		            <tr> -->
<!-- 		                <td><label>DNI Firmante:</label></td> -->
<!-- 		                <td> -->
<!--                      		<input id="det_txtDniFirmante" name="dniFirmante" type="text" disabled="disabled"/> -->
<!-- 		                </td> -->
<!-- 		            </tr> -->
<!-- 		            <tr> -->
<!-- 		                <td><label>Activo:</label></td> -->
<!-- 		                <td> -->
<!--                   			<input id="det_chkCertificadoActivo" type="checkbox" disabled="disabled"> -->
<!--                   			<label for="det_chkCertificadoActivo" class="checkbox"></label>   -->
<!-- 		                </td> -->
<!-- 		            </tr> -->
<!-- 		            <tr> -->
<!-- 		                <td><label>Descripcion:</label></td> -->
<!-- 		                <td> -->
<!--                   			<textarea id="det_txtDescripcion" name="descripcion" rows="3" style="width: 220px;" disabled="disabled"></textarea>   -->
<!-- 		                </td> -->
<!-- 		            </tr> -->
<!-- 		            <tr> -->
<!-- 						<td colspan="2" style="height:10px;"></td> -->
<!-- 					</tr> -->
<!-- 					<tr> -->
<!-- 						<td colspan="2" style="text-align:center;"> -->
<!-- 							<button id="btnCerrarVerCertificado" type="button" title="Cancelar" class="btnCancelar">Aceptar</button> -->
<!-- 						</td> -->
<!-- 					</tr> -->
<!-- 				</table> -->
<!-- 			</div> -->
<!-- 		</div> -->
<!-- 		<div id="dialogEditarPoliza" title="Editar Poliza" class="dialog"> -->
<!-- 			<form id="formEditarPoliza"> -->
<!-- 				<div style="margin:auto; display:table;"> -->
<!-- 					<input id="edt_txtIndex" name="index" type="hidden"/> -->
<!-- 					<input id="edt_txtIdPoliza" name="idPoliza" type="hidden"/> -->
<!-- 					<input id="edt_txtAseguradoraDescripcion" name="aseguradora.descripcion" type="hidden"/> -->
<!-- 					<input id="edt_txtTipoPolizaDescripcion" name="tipoPoliza.descripcion" type="hidden"/> -->
<!-- 					<input id="edt_txtTipoMonedaDescripcion" name="moneda.descripcion" type="hidden"/> -->
<!-- 					<table border="0" cellspacing="7"> -->
<!-- 						<tr> -->
<!-- 			                <td><label>Nro. Poliza:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="edt_txtNroPoliza" name="nroPoliza" type="text"/> -->
<!-- 	                     		<label>*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 						<tr> -->
<!-- 							<td style="width:100px;"><label>Aseguradora: </label></td> -->
<!-- 							<td style="width:250px;"> -->
<!-- 								<select	id="edt_cmbAseguradoras" name="aseguradora.idMaestroColumna" class="ui-state-default"></select> -->
<!-- 								<label>*</label> -->
<!-- 							</td>	 -->
<!-- 						</tr> -->
<!-- 						<tr> -->
<!-- 			                <td><label>Fecha Inicio:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<input id="edt_dtpFechaInicio" name="fechaIncio" type="text"/>   -->
<!-- 	                  			<label>*</label> -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Fecha Fin:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<input id="edt_dtpFechaFin" name="fechaFin" type="text"/>   -->
<!-- 	                  			<label>*</label> -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 						<tr> -->
<!-- 							<td><label>Tipo poliza: </label></td> -->
<!-- 							<td> -->
<!-- 								<select	id="edt_cmbTiposPoliza" name="tipoPoliza.idMaestroColumna" class="ui-state-default"></select> -->
<!-- 								<label>*</label> -->
<!-- 							</td>	 -->
<!-- 						</tr> -->
<!-- 						<tr> -->
<!-- 							<td><label>Moneda: </label></td> -->
<!-- 							<td> -->
<!-- 								<select	id="edt_cmbTiposMoneda" name="tipoMoneda.idMaestroColumna" class="ui-state-default"></select> -->
<!-- 								<label>*</label> -->
<!-- 							</td>	 -->
<!-- 						</tr> -->
<!-- 						<tr> -->
<!-- 			                <td><label>Monto:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="edt_txtMonto" name="monto" type="text"/>   -->
<!-- 	                     		<label>*</label> -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Monto UIT:</label></td> -->
<!-- 			                <td> -->
<!-- 			                     <input id="edt_txtMontoUIT" name="valorUit" type="text"/>   -->
<!-- 			                     <label>*</label> -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 		                	<td><label>Activo:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<input id="edt_chkActivo" name="activo" type="checkbox">   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Observaciones:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<textarea id="edt_txtObservaciones" name="observaciones" rows="3" style="width: 220px;"></textarea>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 						<tr> -->
<!-- 							<td colspan="2" style="height:10px;"></td> -->
<!-- 						</tr> -->
<!-- 						<tr> -->
<!-- 							<td colspan="2" style="text-align:center;"> -->
<!-- 								<button id="btnEditarPoliza" type="button" title="Editar Poliza" class="btnGuardar"></button> -->
<!-- 								<button id="btnCerrarEditarPoliza" type="button" title="Cancelar" class="btnCancelar"></button> -->
<!-- 							</td> -->
<!-- 						</tr> -->
<!-- 					</table> -->
<!-- 				</div> -->
<%-- 				<div id="obligatorio"><fmt:message key="comun.camposObligatorios" /></div> --%>
<!-- 			</form> -->
<!-- 		</div>  -->

<!-- 		<div id="dialogConfirmacionEditarPoliza" title="Confirmación" class="dialog"> -->
<!-- 		    <p>  -->
<!-- 		    	<span class="ui-icon ui-icon-alert" id="icon"></span> -->
<!-- 				<label id="mensaje"></label> -->
<!-- 			</p> -->
<!-- 			<div id="botones"> -->
<%-- 				<button id="btnConfirmacionEditarPolizaSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button> --%>
<%--             	<button id="btnConfirmacionEditarPolizaNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button> --%>
<!--             </div> -->
<!-- 		</div>   -->
<!-- 		<br/> -->
<!-- 		<fieldset>    -->
<!-- 			<legend >Certificados</legend>  -->
			
<!-- 			<table cellspacing="7"> -->
<!-- 				<tr> -->
<!-- 					<td><label for="btnMostrarNuevoCertificado">Certificado:</label></td> -->
<!-- 					<td><button id="btnMostrarNuevoCertificado" type="button" title="Agregar Certificado" class="btnNuevo">Nuevo</button></td> -->
<!-- 				</tr> -->
<!-- 			</table> -->
<!-- 			<div id="gridContenedorCertificados" style="width:98%; margin:auto;"></div> -->
<!-- 			<div id="divContextMenuCertificados"></div>  -->
<!-- 			<br/> -->
<!-- 		</fieldset> -->
<!-- 		<div id="dialogNuevoCertificado" title="Nuevo Certificado"> -->
<!-- 			<form id="formNuevoCertificado"> -->
<!-- 				<div style="margin:auto; display:table;"> -->
<!-- 					<table border="0" cellspacing="7"> -->
<!-- 						<tr> -->
<!-- 			                <td><label>Codigo:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="new_txtCodigoCertificado" name="codigoCertificado" type="text"/> -->
<!-- 	                     		<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Fecha Emisión:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<input id="new_dtpFechaEmision" name="fechaEmision" type="text"/> -->
<!-- 	                  			<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Fecha Vencimiento:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<input id="new_dtpFechaVencimiento" name="fechaVencimiento" type="text"/> -->
<!-- 	                  			<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Capacidad Total:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="new_txtCapacidadTotal" name="capacidadTotal" type="text"/> -->
<!-- 	                     		<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Nombre Firmante:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="new_txtNombreFirmante" name="nombreFirmante" type="text"/> -->
<!-- 	                     		<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>DNI Firmante:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="new_txtDniFirmante" name="dniFirmante" type="text"/> -->
<!-- 	                     		<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Descripcion:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<textarea id="new_txtDescripcion" name="descripcion" rows="3" style="width: 220px;"></textarea>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 							<td colspan="2" style="height:10px;"></td> -->
<!-- 						</tr> -->
<!-- 						<tr> -->
<!-- 							<td colspan="2" class="botones"> -->
<!-- 								<button id="btnCrearCertificado" type="button" title="Crear Certificado" class="btnGuardar">Guardar</button> -->
<!-- 								<button id="btnCerrarNuevoCertificado" type="button" title="Cancelar" class="btnCancelar">Cancelar</button> -->
<!-- 							</td> -->
<!-- 						</tr> -->
<!-- 					</table> -->
<!-- 				</div> -->
<%-- 				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div> --%>
<!-- 			</form> -->
<!-- 		</div> -->
<!-- 		<div id="dialogConfirmacionNuevoCertificado" title="Confirmación"> -->
<!-- 		    <p>  -->
<!-- 		    	<span class="ui-icon ui-icon-alert" id="icon"></span> -->
<!-- 				<label id="mensaje"></label> -->
<!-- 			</p> -->
<!-- 			<div class="botones"> -->
<%-- 				<button id="btnConfirmacionNuevoCertificadoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button> --%>
<%--             	<button id="btnConfirmacionNuevoCertificadoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button> --%>
<!--             </div> -->
<!-- 		</div> -->

<!-- 		<div id="dialogEditarCertificado" title="Editar Certificado" class="dialog"> -->
<!-- 			<form id="formEditarCertificado"> -->
<!-- 				<div style="margin:auto; display:table;"> -->
<!-- 					<input id="edt_txtIndexCertificado" name="index" type="hidden"/> -->
<!-- 					<input id="edt_txtIdCertificado" name="idCertificadoConformidad" type="hidden"/> -->
<!-- <!-- 					<input id="edt_txtAseguradoraDescripcion" name="aseguradora.descripcion" type="hidden"/> --> 
<!-- <!-- 					<input id="edt_txtTipoPolizaDescripcion" name="tipoPoliza.descripcion" type="hidden"/> --> 
<!-- <!-- 					<input id="edt_txtTipoMonedaDescripcion" name="moneda.descripcion" type="hidden"/> --> 
<!-- 					<table border="0" cellspacing="7"> -->
<!-- 						<tr> -->
<!-- 			                <td><label>Codigo:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="edt_txtCodigoCertificado" name="codigoCertificado" type="text"/> -->
<!-- 	                     		<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Fecha Emisión:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<input id="edt_dtpFechaEmision" name="fechaEmision" type="text"/> -->
<!-- 	                  			<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Fecha Vencimiento:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<input id="edt_dtpFechaVencimiento" name="fechaVencimiento" type="text"/> -->
<!-- 	                  			<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Capacidad Total:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="edt_txtCapacidadTotal" name="capacidadTotal" type="text"/> -->
<!-- 	                     		<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Nombre Firmante:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="edt_txtNombreFirmante" name="nombreFirmante" type="text"/> -->
<!-- 	                     		<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>DNI Firmante:</label></td> -->
<!-- 			                <td> -->
<!-- 	                     		<input id="edt_txtDniFirmante" name="dniFirmante" type="text"/> -->
<!-- 	                     		<label class="obligatorio">*</label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Activo:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<input id="edt_chkCertificadoActivo" name="activo" type="checkbox"> -->
<!-- 	                  			<label for="edt_chkCertificadoActivo" class="checkbox"></label>    -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 			                <td><label>Descripcion:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<textarea id="edt_txtDescripcion" name="descripcion" rows="3" style="width: 220px;"></textarea>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 							<td colspan="2" style="height:10px;"></td> -->
<!-- 						</tr> -->
<!-- 						<tr> -->
<!-- 							<td colspan="2" class="botones"> -->
<!-- 								<button id="btnEditarCertificado" type="button" title="Editar Certificado" class="btnGuardar">Guardar</button> -->
<!-- 								<button id="btnCerrarEditarCertificado" type="button" title="Cancelar" class="btnCancelar">Cancelar</button> -->
<!-- 							</td> -->
<!-- 						</tr> -->
<!-- 					</table> -->
<!-- 				</div> -->
<%-- 				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div> --%>
<!-- 			</form> -->
<!-- 		</div> -->
<!-- 		<div id="dialogConfirmacionEditarCertificado" title="Confirmación"> -->
<!-- 		    <p>  -->
<!-- 		    	<span class="ui-icon ui-icon-alert" id="icon"></span> -->
<!-- 				<label id="mensaje"></label> -->
<!-- 			</p> -->
<!-- 			<div class="botones"> -->
<%-- 				<button id="btnConfirmacionEditarCertificadoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button> --%>
<%--             	<button id="btnConfirmacionEditarCertificadoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button> --%>
<!--             </div> -->
<!-- 		</div>   -->
    </body>
</html>
