<%-- 
    Document   : modulo_datos_rho
    Created on : 27/01/2014, 04:55:02 PM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosRho.js" />" charset="utf-8"></script>
<fieldset>   
<!-- 			<legend>Registros Registro de Hidrocarburos</legend> 			 -->
	<table class="tblFormulario">
		<tr>
			<td><label for="btnMostrarNuevoRho">Registro de Hidrocarburos:</label></td>
			<td><button id="btnMostrarNuevaRho" type="button" title="Agregar Registro de Hidrocarburos" class="btnNuevo">Nuevo</button></td>
		</tr>
	</table>
	<table id="gridRho"></table>
	<ul id='contextMenuRho'>
		<li><a id='linkVerRho' data-icon='ui-icon-search' title='Ver Registro de Hidrocarburos'>Detalle</a></li>
		<li class='menuItemEditar'><a id='linkEditarRho' data-icon='ui-icon-pencil' title='Editar Registro de Hidrocarburos'>Edición</a></li>
		<li class='menuItemEliminar'><a id='linkEliminarRho' data-icon='ui-icon-trash' title='Eliminar Registro de Hidrocarburos'>Eliminar</a></li>		
		<li><a id='linkVerDocumentos' data-icon='ui-icon-search' title='Ver Documentos'>Documentos</a></li>
		<li class='menuItemEditar'><a id='linkSuspencion' data-icon='ui-icon-pencil' title='xxx'>xxx</a></li>
	</ul>
<!-- 	<div id="containerGridSuspensionesRHO" style="display: none; text-align: center;"> -->
	<div id="containerGridSuspensionesRHO" style="text-align: center;">
	</div>
</fieldset>
<div id="dialogDocumentosRHO" title="Documentos Registro de Hidrocarburos">
	<table id="gridDocumentosRHO"></table>	
</div>	  
<div id="dialogIniciarSuspension" title="Iniciar Suspensión">	
	<fieldset>
		<form id="disFormIniciarSuspension">
			<input id="disIdRegistroHidrocarburo" type="hidden" name="idRegistroHidrocarburo.idRegistroHidrocarburo"></input>
			<div style="margin-left: 10px; margin-right: 10px;">
				<table class="centerTable">
				    <tr class="horizontalTableSpacer">
				    <tr>
		                <td><label>Fecha Inicio Suspensión:</label></td>
		                <td>
	               			<input id="dsrho_dtpFechaInicioSuspensionRHO" name="fechaRealizacion" type="text" disabled="disabled"/>
	               			<label class="obligatorio">*</label>  
		                </td>
		            </tr>
		            <tr>
		            	<td>
		            		<label>Comentario</label>
		            	</td>
		            	<td>
		            		<textarea id="dsrho_comentario" style="height: 50px; width: 300px;" name="observacion"></textarea>
		            	</td>
		            </tr>	            
		            <tr class="horizontalTableSpacer">	            
				</table>
			</div>
		</form>
	</fieldset>
	<div>
		<table class="centerTable">
			<tr>
				<td>
					<button id="btnIniciarSuspension" style="width: 180px;" type="button" title="Iniciar Suspensión" class="btnGuardar">Iniciar Suspensión</button>
			  		<button id="btnCancelarInicioSuspension" type="button" title="Limpiar" class="btnCancelar">Cancelar</button>
				</td>
			</tr>
		</table>
	</div>	
</div>
<div id="dialogFinalizarSuspension" title="Finalizar Suspensión">	
	<fieldset>
		<form id="disFormFinalizarSuspension">		
			<input id="dfsIdRegistroHidrocaburo" type="hidden" name="idRegistroHidrocarburo.idRegistroHidrocarburo"></input>
			<div style="margin-left: 10px; margin-right: 10px;">
				<table class="centerTable">
				    <tr class="horizontalTableSpacer">
				    <tr>
		                <td><label>Fecha Fin Suspensión:</label></td>
		                <td>
	              			<input id="dsrho_dtpFechaFinSuspensionRHO" name="fechaRealizacion" type="text" />
	              			<label class="obligatorio">*</label>  
		                </td>
		            </tr>	
		            <tr>
		            	<td>
		            		<label>Comentario</label>
		            	</td>
		            	<td>
		            		<textarea id="dsrho_comentario2" style="height: 50px; width: 300px;" name="observacion"></textarea>
		            	</td>
		            </tr>	            
		            <tr class="horizontalTableSpacer">	            
				</table>
			</div>
		</form>
	</fieldset>
	<div>
		<table class="centerTable">
			<tr>
				<td>
					<button id="btnFinalizarSuspension" style="width: 180px;" type="button" title="Finalizar Suspensión" class="btnGuardar">Finalizar Suspensión</button>
			  		<button id="btnCancelarFinSuspension" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
				</td>
			</tr>
		</table>
	</div>	
</div>
<div id="dialogNuevoRho" title="Nuevo Registro de Hidrocarburos" class="dialog">
	<form id="formNuevoRho">
		<div id="divMensajeValidacionRho" class="errorMensaje" tabindex='1' style="display: none"></div>
		<input id="new_txtDescripcionEstadoRHO" name="estadoProcesoDescripcion" type="hidden"/>
		<div>
			<table class="centerTable">
			    <tr class="horizontalTableSpacer">
				<tr>
	                <td style="width:140px;"><label>Nro Registro de Hidrocarburo(*):</label></td>
	                <td>
                   		<input id="new_txtNroRHO" name="numeroRegistroHidrocarburo" type="text" maxlength="20" validate="[O]"/>
                   		<label class="obligatorio">*</label>  
	                </td>
	            </tr>
	         	<tr>
	         		<td><label>Estado(*):</label></td>
	                <td>
						<select	id="new_cboEstadoRHO" name="idEstadoProceso" validate="[O]"></select>
						<label class="obligatorio">*</label>
	                </td>
	         	</tr>
	            <tr>
	                <td><label>Fecha Emisión(*):</label></td>
	                <td>
               			<input id="new_dtpFechaEmisionRHO" name="fechaEmision" type="text" validate="[O][FECHA]"/>
               			<label class="obligatorio">*</label>  
	                </td>
	            </tr>
				<tr>
					<td><label>Fecha Firma(*): </label></td>
					<td >
						<input id="new_dtpFechaAprobacionRHO" name="fechaAprobacion" type="text" validate="[O][FECHA]"/>
						<label class="obligatorio">*</label>
					</td>	
				</tr>
				<tr>
	                <td><label>Nro Expediente SIGED(*) revisar:</label></td>
	                <td>
                   		<input id="new_txtNroExpediente" name="nroExpedienteSiged" type="text" maxlength="20" validate="[O]"/>
                   		<label class="obligatorio">*</label>  
	                </td>
	            </tr>
	             <tr>
                	<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
            	</tr>
			</table>
			<table class="centerTable">				            
				<tr class="horizontalTableSpacer"></tr>
				<tr>
					<td style="text-align:center;">
						<button id="btnCrearRho" type="button" title="Crear Registro de Hidrocarburos" class="btnGuardar">Guardar</button>
						<button id="btnCerrarNuevoRho" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
					</td>
				</tr>	
				<tr class="horizontalTableSpacer">						
			</table>
		</div>
		<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
	</form>
</div>

<div id="dialogConfirmacionNuevoRho" title="Confirmación" class="dialog">
    <p> 
    	<span class="ui-icon ui-icon-alert" id="icon"></span>
		<label id="mensaje"></label>
	</p>
	<div class="botones">
		<button id="btnConfirmacionNuevoRhoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
         	<button id="btnConfirmacionNuevoRhoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
          </div>
</div> 
<div id="dialogVerRho" title="Detalle Registro de Hidrocarburos">		
	<div>
		<table class="centerTable">
			<tr class="horizontalTableSpacer">
			<tr>
                <td style="width:140px;"><label>Nro Registro de Hidrocarburo(*):</label></td>
                <td>
               		<input id="det_txtNroRHO" type="text" disabled="disabled"/>
                </td>
            </tr>
            <tr>
				<td><label>Estado(*): </label></td>
				<td>
					<input id="det_txtDescripcionEstadoRHO" type="text" disabled="disabled"/>
				</td>	
			 </tr>
			 <tr>
	            <td><label>Fecha Emisión(*):</label></td>
	            <td>
	            	<input id="det_dtpFechaEmisionRHO" type="text" disabled="disabled"/>
	            </td>
	        </tr>	
	        <tr>
				<td style="width:100px;"><label>Fecha Firma(*): </label></td>
				<td>
					<input id="det_dtpFechaAprobacionRHO" type="text" disabled="disabled"/>
				</td>	
			</tr>			    			
	       	<tr>
	            <td><label>Nro Expediente SIGED(*):</label></td>
	            <td>
	            	<input id="det_txtNroExpediente" type="text" disabled="disabled"/>
	            </td>
	        </tr>
	         <tr>
                	<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
            	</tr>	            			
		</table>
		<table class="centerTable">
			<tr class="horizontalTableSpacer">
			<tr>
				<td colspan="2" style="text-align:center;">
					<button id="btnCerrarVerRho" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
				</td>
			 </tr>
			<tr class="horizontalTableSpacer">
		</table>
	</div>
</div>
<div id="dialogEditarRho" title="Editar Registro de Hidrocarburos">
	<form id="formEditarRho">	
		<div id="divEdtMensajeValidacionRho" class="errorMensaje" tabindex='1' style="display: none"></div>
		<div>
			<input id="edt_txtIdRegistroHidrocarburo" name="idRegistroHidrocarburo" type="hidden"/>
			<input id="edt_txtDescripcionEstadoRHO" name="estadoProcesoDescripcion" type="hidden"/>
			<input id="edt_txtEstado" name="estado" type="hidden"/>
			<input id="edt_dtpFechaInicioSuspensionRHO" name="fechaInicioSuspencion" type="hidden"/>
			<input id="edt_dtpFechaFinSuspensionRHO" name="fechaFinSuspencion" type="hidden"/>
			<table class="centerTable">
				<tr class="horizontalTableSpacer">
				<tr>
	                <td style="width:140px;"><label>Nro Registro de Hidrocarburo(*):</label></td>
	                <td>
                   		<input id="edt_txtNroRHO" name="numeroRegistroHidrocarburo" type="text" maxlength="20" validate="[O]"/>
                   		<label class="obligatorio">*</label>  
	                </td>
	            </tr>
	            <tr>
					<td><label>Estado(*): </label></td>
					<td>
						<select	id="edt_cmbEstadosRHO" name="idEstadoProceso" validate="[O]"></select>
						<label class="obligatorio">*</label>
					</td>	
				</tr>	
	            <tr>
	                <td><label>Fecha Emisión(*):</label></td>
	                <td>
               			<input id="edt_dtpFechaEmisionRHO" name="fechaEmision" type="text" validate="[O][FECHA]"/>
               			<label class="obligatorio">*</label>  
	                </td>
	            </tr>
	            <tr>
					<td><label>Fecha Firma(*):</label></td>
					<td>
						<input id="edt_dtpFechaAprobacionRHO" name="fechaAprobacion" type="text" validate="[O][FECHA]"/>
						<label class="obligatorio">*</label>
					</td>	
				</tr>
	            <tr>
	                <td><label>Nro Expediente SIGED(*):</label></td>
	                <td>
                  		<input id="edt_txtNroExpediente" name="nroExpedienteSiged" type="text" maxlength="20" validate="[O]"/>
                  		<label class="obligatorio">*</label>  
	                </td>
	            </tr>
<!-- 				<tr> -->
<!-- 	            	<td><label>Registro Vigente</label></td> -->
<!-- 	            	<td> -->
<!-- 	            		<input id="edt_chkRHOActivo" type="checkbox"  /> -->
<!-- 	           			<label for="edt_chkRHOActivo" class="checkbox"></label> -->
<!-- 	           		</td> -->
<!-- 	            </tr> -->
	            <tr>
                	<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
            	</tr>
	        </table>			
			<table class="centerTable">										            		          
				<tr class="horizontalTableSpacer">
				<tr>
					<td colspan="2" style="text-align:center;">
						<button id="btnEditarRho" type="button" title="Editar Registro de Hidrocarburos" class="btnGuardar">Guardar</button>
						<button id="btnCancelatEditarRho" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
					</td>
				</tr>
				<tr class="horizontalTableSpacer">
			</table>
		</div>
	</form>	
	<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
</div>
<div id="dialogConfirmacionEditarRho" title="Confirmación">
    <p> 
    	<span class="ui-icon ui-icon-alert" id="icon"></span>
		<label id="mensaje"></label>
	</p>
	<div class="botones">
		<button id="btnConfirmacionEditarRhoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
       	<button id="btnConfirmacionEditarRhoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
    </div>
</div>
    
