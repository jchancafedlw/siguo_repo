<%-- 
    Document   : modulo_placas
    Created on : 23/10/2013, 09:52:01 AM
    Author     : pmoralesg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>

<!DOCTYPE html>
<html>      
    <head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosPlaca.js" />" charset="utf-8"></script>	
    </head> 
    <body>
    	<fieldset>   					
			<table cellspacing="7">
				<tr>
					<td><label for="btnMostrarNuevaPlaca">Placa:</label></td>
					<td><button id="btnMostrarNuevaPlaca" type="button" title="Agregar Placa" class="btnNuevo">Nuevo</button></td>
				</tr>
			</table>
			<table id="gridPlacas"></table>			
			<ul id='divContextMenuPlacas'>
				<li><a id='linkVerPlaca' data-icon='ui-icon-search' title='Ver Placa'>Ver Placa</a></li>
				<li class='menuItemEditar'><a id='linkEditarPlaca' data-icon='ui-icon-pencil' title='Editar Placa'>Editar Placa</a></li>
				<li class='menuItemEliminar'><a id='linkEliminarPlaca' data-icon='ui-icon-pencil' title='Eliminar Placa'>Eliminar Placa</a></li>
			</ul>
			<br/>									
			
		</fieldset>
		<br/>
		<div id="dialogNuevoPlaca" title="Nuevo Placa">
			<form id="formCreacionPlaca">
				<div id="divMensajeValidacionCreacionPlaca" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">
					<table>
						<tr>
			                <td><label>Tipo de Placa(*):</label></td>			               			                
			                <td>
			                	<input type="hidden" id="new_placadescripcionTipoPlaca" name="tipoPlaca.descripcion" />
								<select	id="new_txtTipoPlaca" name="tipoPlaca.idMaestroColumna" validate="[O]"></select>
								<label class="obligatorio">*</label>
							</td>				                			               							
			            </tr>	
			            <tr>
			            	<td><label>Número de Placa(*):</label></td>
							<td>
								<input id="new_txtNroPlaca" type="text" name="numeroPlaca" maxlength="8" validate="[O]"/>
								<label class="obligatorio">*</label>
							</td>
			            </tr>
			            <tr>
			            	<td><label>Fecha Registro(*):</label></td>
							<td>
								<input id="new_fecRegistroPlaca" type="text" name="fechaRegistro" validate="[O][FECHA]"/>
								<label class="obligatorio">*</label>
							</td>
			            </tr>
			            <tr>
			            	<td>
			            		<label>Principal :</label>
			            	</td>
			            	<td>
			            		<input id="new_placa_principal" type="checkbox" value="1" name="principal" />
		                  		<label for="new_placa_principal" class="checkbox"></label>  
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
								<button id="new_btnCrearPlaca" type="button" title="Crear Informe Técnico" class="btnGuardar">Guardar</button>
								<button id="new_btnCerrarNuevoPlaca" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionDialogNuevoPlaca" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionNuevoPlacaSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionNuevoPlacaNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		<div id="dialogVerPlaca" title="Detalle Placa">
			<div style="margin:auto; display:table;">
				<table>
					<tr>
		                <td><label>Tipo de Placa:</label></td>
		                 <td>
                     		<input id="det_txtTipoPlaca"  type="text" disabled="disabled"/>
		                </td> 		                					
		            </tr>	
		            <tr>
		            	<td><label>Número de Placa:</label></td>
						<td>
							<input id="det_txtNroPlaca" type="text" disabled="disabled" />
						</td>
		            </tr>
		            <tr>
		            	<td><label>Fecha Registro(*):</label></td>
						<td>
							<input id="det_fecRegistroPlaca" type="text" name="fechaRegistro" disabled="disabled"/>
							<label class="obligatorio">*</label>
						</td>
		            </tr>
		            <tr>
		            	<td>
		            		<label>Principal :</label>
		            	</td>
		            	<td>
		            		<input id="det_placa_principal" type="checkbox" disabled="disabled"/>
	                  		<label for="det_placa_principal" class="checkbox"></label>  
		            	</td>
		            </tr>	           		            
					<tr>
						<td colspan="4" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="4" class="botones">
							<button id="det_btnCerrarVerPlaca" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
						</td>
					</tr>
				</table>
			</div>
		</div>
		<div id="dialogEditarPlaca" title="Editar Placa">
			<form id="formEditarPlaca">
				<div id="divMensajeValidacionEdicionPlaca" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">
					<input id="edt_txtIndexPlaca" type="hidden" name="index" />
					<input id="edt_txtIdPlaca" type="hidden" name="idPlaca" />
					<input id="edt_txtTipoPlacaDescripcion" name="tipoPlaca.descripcion" type="hidden"/>
					<table>
						<tr>																							
			                <td><label>Tipo de Placa(*):</label></td>
			                <td>	                     			                     	
	                     		<select	id="edt_txtTipoPlaca" name="tipoPlaca.idMaestroColumna" validate="[O]"></select>
	                     		<label class="obligatorio">*</label>	                     			                     			                     		  
			                </td>							
			            </tr>
			            <tr>
			            	<td><label>Número de Placa(*):</label></td>
							<td>
								<input id="edt_NroPlacaPlaca" type="text" name="numeroPlaca" maxlength="8" validate="[O]"/>
								<label class="obligatorio">*</label>
							</td>
			            </tr>
			            <tr>
		            	<td><label>Fecha Registro(*):</label></td>
							<td>
								<input id="edt_fecRegistroPlaca" type="text" name="fechaRegistro" validate="[O][FECHA]"/>
								<label class="obligatorio">*</label>
							</td>
			            </tr>
			            <tr>
			            	<td>
			            		<label>Principal :</label>
			            	</td>
			            	<td>
			            		<input id="edt_placa_principal" type="checkbox" value="1" name="principal" />
		                  		<label for="edt_placa_principal" class="checkbox"></label>  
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
								<button id="edt_btnEditarPlaca" type="button" title="Editar Informe Técnico" class="btnGuardar">Guardar</button>
								<button id="edt_btnCerrarEditarPlaca" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionDialogEditarPlaca" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionEditarPlacaSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionEditarPlacaNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		<div id="dialogConfirmacionDialogEliminarPlaca" title="Confirmación" style="display: none;" class="dialog">
			<input type="hidden" id="dcep_IndexPlaca" />
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label class="mensaje">¿Está Seguro de eliminar la Placa?</label>
			</p>
			<div class="botones">
				<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>
</html>
