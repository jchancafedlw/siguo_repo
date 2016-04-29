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
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosTecnicosTransporte.js" />" charset="utf-8"></script>	
    </head> 
    <body>
    	<fieldset>   
			<legend >Informes Técnicos</legend> 			
			<table cellspacing="7">
				<tr>
					<td><label for="btnMostrarNuevaInformeTecnico">Informe Técnico:</label></td>
					<td><button id="btnMostrarNuevaInformeTecnico" type="button" title="Agregar Informe Técnico" class="btnNuevo">Nuevo</button></td>
				</tr>
			</table>
			<table id='gridInformesTecnicos' style="width:98%;"></table>
			<div id="divContextMenuInformesTecnicos"></div>
			
			<br/>
		</fieldset>
		<br/>
		<div id="dialogNuevoITF" title="Nuevo Informe Técnico">
			<form id="formCreacionITF">
				<div id="divNewMensajeValidacionITF" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">
					<table>
						<tr>
			                <td><label>Nro. Informe Técnico(*):</label></td>
			                <td>
	                     		<input id="new_txtNroITF" type="text" name="numeroInformeTecnico" style="width:80px;" maxlength="30" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
							<td><label>Fecha Informe Técnico(*):</label></td>
							<td>
								<input id="new_dtpFechaITF" type="text" name="fechaInformeTecnico" validate="[O][FECHA]"/>
								<label class="obligatorio">*</label>
							</td>
			            </tr>			            
			            <tr>
			                <td><label>Capacidad Total(*):</label></td>
			                <td>
	                     		<input id="new_txtCapacidadTotalITF" type="text" name="capacidad" style="width:80px;" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
							<td><label>Unidad Medida:</label></td>
							<td>
								<input id="new_txtIdUnidadMedida" type="hidden" name="idUnidadMedida" value=""/>
<!-- 								<input id="new_txtDescipcionUnidadMedida" type="hidden" name="nombreUnidadMedida" value=""/> -->
								<input id="new_txtDescipcionUnidadMedida" type="text" value="" disabled="disabled"/>
							</td>
			            </tr>	
			            <tr>
			            	<td>
			            		<label>Tipo de transporte(*):</label>
			            	</td>
			            	<td colspan="3">
			            		<select id="new_cboTipoTransporte" name="tipoTransporte" validate="[O]">
			            			<option value=""  >--SELECCIONE--</option>
			            			<option value="1" >CAMION TANQUE</option>
			            			<option value="2" >CAMION CISTERNA</option>
			            			<option value="3" >CAMION BARANDA</option>
			            		</select>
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
								<button id="new_btnCrearInformeTecnico" type="button" title="Crear Informe Técnico" class="btnGuardar">Guardar</button>
								<button id="new_btnCerrarNuevoInformeTecnico" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionDialogNuevoITF" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionNuevoITFSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionNuevoITFNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		<div id="dialogVerITF" title="Detalle Informe Técnico">
			<div style="margin:auto; display:table;">
				<table>
					<tr>
		                <td><label>Nro. Informe Técnico:</label></td>
		                <td>
                     		<input id="det_txtNroITF" type="text" style="width:80px;" disabled="disabled"/>
		                </td>
						<td><label>Fecha Informe Técnico:</label></td>
						<td>
							<input id="det_dtpFechaITF" type="text" disabled="disabled"/>
						</td>
		            </tr>
		            <tr>
		                <td><label>Capacidad Total:</label></td>
		                <td>
                     		<input id="det_txtCapacidadTotalITF" type="text" style="width:80px;" disabled="disabled"/>
		                </td>
						<td><label>Unidad Medida:</label></td>
						<td>
							<input id="det_txtDescipcionUnidadMedida" type="text" disabled="disabled"/>
						</td>
		            </tr>
		            <tr>
		            	<td>
		            		<label>Tipo de transporte:</label>
		            	</td>
		            	<td >
		            		<select id="det_cboTipoTransporte" disabled="disabled">
			            			<option>--SELECCIONE--</option>
			            			<option value="1" >CAMION TANQUE</option>
			            			<option value="2" >CAMION CISTERNA</option>
			            			<option value="3" >CAMION BARANDA</option>
			            		</select>
		            	</td>
<!-- 		            	<td style="display: none;"> -->
<!-- 							<label>Activo:</label> -->
<!-- 						</td> -->
<!-- 		                <td style="display: none;"> -->
<!--                   			<input id="det_chkITFActivo" type="checkbox" disabled="disabled"> -->
<!--                   			<label for="det_chkITFActivo" class="checkbox"></label>   -->
<!-- 		                </td> -->
		            </tr>	
					<tr>
						<td colspan="4" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="4" class="botones">
							<button id="det_btnCerrarVerInformeTecnico" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
						</td>
					</tr>
				</table>
			</div>
		</div>
		<div id="dialogEditarITF" title="Editar Informe Técnico">
			<form id="formEditarITF">
				<div id="divEdtMensajeValidacionITF" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">
					<input id="edt_txtIdInformeTecnico" type="hidden" name="idDetalleUnidadSupervisada">
					<input id="edt_txtITFActivo" type="hidden" name="estado">
					<table>
						<tr>
			                <td><label>Nro. Informe Técnico(*):</label></td>
			                <td>
	                     		<input id="edt_txtNroITF" type="text" name="numeroInformeTecnico" style="width:80px;" maxlength="30" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
							<td><label>Fecha Informe Técnico(*):</label></td>
							<td>
								<input id="edt_dtpFechaITF" type="text" name="fechaInformeTecnico" validate="[O][FECHA]"/>
								<label class="obligatorio">*</label>
							</td>
			            </tr>
			            <tr>
			                <td><label>Capacidad Total(*):</label></td>
			                <td>
	                     		<input id="edt_txtCapacidadTotalITF" type="text" name="capacidad" style="width:80px;" validate="[O]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
							<td><label>Unidad Medida:</label></td>
							<td>
								<input id="edt_txtIdUnidadMedida" type="hidden" name="idUnidadMedida"/>
<!-- 								<input id="edt_txtDescipcionUnidadMedidaH" type="hidden" name="nombreLargoUnidadMedida"/> -->
								<input id="edt_txtDescipcionUnidadMedida" type="text" disabled="disabled"/>
							</td>
			            </tr>
			            <tr>
<!-- 			                <td><label>Productos:</label></td> -->
<!-- 			                <td> -->
<!-- 			                	<table id="edt_listProductosxActividad"> -->
<%-- 			                		<c:forEach items="${listaProductosxActividad}" var="pxa" varStatus="status"> --%>
<!-- 			                			<tr> -->
<!-- 			                				<td> -->
<%-- 			                					<input id="edt_chProd${pxa.id}" type="checkbox" name="productosAsignados[<c:out value="${status.index}" />].idProducto" value="${pxa.id}"> --%>
<%-- 			                					<label for="edt_chProd${pxa.id}" class="checkbox">${pxa.nombreCorto}</label> --%>
<!-- 		                					</td> -->
<!-- 			                			</tr> -->
<%-- 			                		</c:forEach> --%>
<!-- 			                	</table> -->
<!-- 			                </td> -->
							<td>
			            		<label>Tipo de transporte(*):</label>
			            	</td>
			            	<td>
			            		<select id="edt_txtComboTipoTransporte" name="tipoTransporte" validate="[O]">
			            			<option>--SELECCIONE--</option>
			            			<option value="1">CAMION TANQUE</option>
			            			<option value="2">CAMION CISTERNA</option>
			            			<option value="3">CAMION BARANDA</option>
			            		</select>
			            	</td>
<!-- 			                <td style="display: none;"><label>Activo:</label></td> -->
<!-- 			                <td style="display: none;"> -->
<!-- 	                  			<input id="edt_chkITFActivo" type="checkbox" name="estado"> -->
<!-- 	                  			<label for="edt_chkITFActivo" class="checkbox"></label>   -->
<!-- 			                </td> -->
			            </tr>
			            <tr>
			                <td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
			            </tr>
						<tr>
							<td colspan="4" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="4" class="botones">
								<button id="edt_btnEditarInformeTecnico" type="button" title="Editar Informe Técnico" class="btnGuardar">Guardar</button>
								<button id="edt_btnCerrarEditarInformeTecnico" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionDialogEditarITF" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionEditarITFSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionEditarITFNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		
		<div id="dialogConfirmacionDialogEliminarITF" title="Confirmación">
			<input id="dlt_txtIdInformeTecnico" type="hidden" >
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionEliminarITFSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionEliminarITFNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		
    </body>
</html>
