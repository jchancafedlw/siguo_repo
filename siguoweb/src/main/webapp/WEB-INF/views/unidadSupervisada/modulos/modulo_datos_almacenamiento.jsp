<%-- 
    Document   : modulo_almacenamiento
    Created on : 24/10/2013, 02:15:02 PM
    Author     : pmoralesg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
        <script type="text/javascript"
	src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosAlmacenamiento.js" />" charset="utf-8"></script>	          
    </head>
    <body>
    	<fieldset>   
			<legend >Almacenamiento</legend> 			
			<table cellspacing="7">
				<tr>
					<td><label for="btnMostrarNuevaAlmacenamiento">Almacenamiento:</label></td>
					<td><button id="btnMostrarNuevaAlmacenamiento" type="button" title="Agregar Almacenamiento" class="btnNuevo">Nuevo</button></td>
				</tr>
			</table>
			<table id='gridAlmacenamientos' style="width:98%;"></table>
			<div id="divContextMenuAlmacenamientos"></div>
			 
<!-- 			<ul id='contextMenuPolizas'> -->
<!-- 				<li><a id='linkVerPoliza' data-icon='ui-icon-search' title='Ver Poliza'>Ver Poliza</a></li> -->
<!-- 				<li class='menuItemEditar'><a id='linkEditarPoliza' data-icon='ui-icon-pencil' title='Editar Poliza'>Editar Poliza</a></li> -->
<!-- 			</ul> -->
			
			<br/>
		</fieldset>
		<br/>        
		<div id="dialogNuevoAlmacenamiento" title="Nuevo Almacenamiento">
			<form id="formCreacionAlmacenamiento">
				<div id="divMensajeValidacionCreacionAlmacanamiento" class="errorMensaje" tabindex='1' style="display: none"></div>				
				<input type="hidden" id="new_tipoAlmacenamiento" name="nombreTipoAlmacenamiento" value="TANQUE"/>
				<input type="hidden" id="new_UndAlmacenamiento" name="nombreUnidadMedidad" value="GALONES"/>
				<div style="margin:auto; display:table;">
					<table>
						<tr>
							<td><label>Tipo de Almacenamiento(*):</label></td>
							<td>								
								<input id="new_txtIdTipoAlmacenamiento" type="hidden" name="tipo.idMaestroColumna"/>								
								<input id="new_txtDescTipoAlmacenamiento" type="hidden" name="tipo.descripcion"/>
								<input id="new_txtDescTipoAlmacenamiento2" type="text" disabled="disabled" name="tipo.descripcion"/>
							</td>			
			            </tr>
						 <tr>
			                <td><label>Unidad de Medida(*):</label></td>
			                <td>
			                	<input id="new_txtIdUndAlmacenamiento" type="hidden" name="unidadMedida.idUnidadMedida"/>
			                	<input id="new_txtDescUndAlmacenamiento" type="hidden"  name="unidadMedida.nombreLargo"/>
	                     		<input id="new_txtDescUndAlmacenamiento2" type="text" disabled="disabled" name="unidadMedida.nombreLargo"/>
			                </td>
			             </tr>
			             		
			            <tr>
			            	<td>
			            		<label>Año fabricación(*):</label>
			            	</td>
			            	<td>
			            		<input id="dtpFechaFabricacion" name="anioFabricacion" maxlength="4" type="text" class="calendarxxx" validate="[O][SN][YEAR]"/>
			            	</td>			            	
			            </tr>	 
			            <tr>
			            	<td>
			            		<label>Número de serie(*):</label>
			            	</td>
			            	<td>
			            		<input id="new_txtNumeroSerie" class="textoMayusculas" maxlength="30" type="text" name="numeroSerie" validate="[O]"/>
			            	</td>
			            </tr>           
			            <tr>
			            	<td>
			            		<label>Observación:</label>
			            	</td>
			            	<td>
			            		<textarea  id="new_txtObservacion" name="observacion" maxlength="200" rows="5" cols=""></textarea>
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
								<button id="new_btnCrearAlmacenamiento" type="button" title="Crear Informe Técnico" class="btnGuardar">Guardar</button>
								<button id="new_btnCerrarNuevoAlmacenamiento" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionDialogNuevoAlmacenamiento" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionNuevoAlmacenamientoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionNuevoAlmacenamientoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>    
    	<div id="dialogVerAlmacenamiento" title="Detalle Almacenamiento">
			<div style="margin:auto; display:table;">				
				<table>
					<tr>
						<td><label>Tipo de Almacenamiento: </label></td>
						<td>
							<input id="det_txtTipoAlmacenamiento" type="text" name="tipoAlmacenamiento" disabled="disabled"/>
						</td>							
		            </tr>
					<tr>
		            	<td>
		            		<label>Capacidad: </label>
		            	</td>
		            	<td>
		            		<input id="det_txtCapAlmacenamiento" type="text"  disabled="disabled"/>
		            	</td>
		            </tr> 
					<tr>
		                <td><label>Unidad de Medida: </label></td>
		                <td>
                     		<input id="det_txtUndAlmacenamiento" type="text"  disabled="disabled"/>
		                </td>
		            </tr>		             		             
		            <tr>
		            	<td>
		            		<label>Año fabricación: </label>
		            	</td>
		            	<td>
		            		<input id="det_txtAnioFabricacion" type="text" disabled="disabled"/>
		            	</td>			            	
		            </tr>	 
		            <tr>
		            	<td>
		            		<label>Número de serie: </label>
		            	</td>
		            	<td>
		            		<input id="det_txtNumeroSerie" type="text" disabled="disabled"/>
		            	</td>
		            </tr> 		                   
		            <tr>
		            	<td>
		            		<label>Observación: </label>
		            	</td>
		            	<td>
		            		<textarea  id="det_txtObservacion" rows="5" cols="" disabled="disabled"></textarea>
		            	</td>
		            </tr>
					<tr>
						<td colspan="4" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="4" class="botones">
							<button id="det_btnCerrarVerAlmacenamiento" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
						</td>
					</tr>
				</table>
			</div>
		</div>
		
		<div id="dialogEditarAlmacenamiento" title="Editar Almacenamiento">
			<form id="formEditarAlmacenamiento">
				<div id="divMensajeValidacionEditarAlmacanamiento" class="errorMensaje" tabindex='1' style="display: none"></div>				
				<div style="margin:auto; display:table;">
					<input id="edt_txtIndexAlmacenamiento" type="hidden" name="index" />
					<input id="edt_txtIdAlmacenamiento" type="hidden" name="idAlmacenamiento" />
					<table>
						<tr>
							<td><label>Tipo de Almacenamiento(*):</label></td>
							<td>
								<input id="edt_txtIdTipoAlmacenamiento" type="hidden" name="tipo.idMaestroColumna"/>								
								<input id="edt_txtDescTipoAlmacenamiento" type="hidden" name="tipo.descripcion"/>
								<input id="edt_txtDescTipoAlmacenamiento2" type="text" name="tipo.descripcion" disabled="disabled"/>
							</td>							
			            </tr>						
						<tr>
			                <td><label>Unidad de Medida(*):</label></td>
			                <td>
			                	<input id="edt_txtIdUndAlmacenamiento" type="hidden" name="unidadMedida.idUnidadMedida"/>
			                	<input id="edt_txtDescUndAlmacenamiento" type="hidden"  name="unidadMedida.nombreLargo"/>
	                     		<input id="edt_txtDescUndAlmacenamiento2" type="text" disabled="disabled" name="unidadMedida.nombreLargo" />
			                </td>
			            </tr>		             		             
			            <tr>
			            	<td>
			            		<label>Año fabricación(*):</label>
			            	</td>
			            	<td>
			            		<input id="edt_txtAnioFabricacion" type="text" maxlength="4" name="anioFabricacion" validate="[O][SN]"/>
			            	</td>			            	
			            </tr>	 
			            <tr>
			            	<td>
			            		<label>Número de serie(*):</label>
			            	</td>
			            	<td>
			            		<input id="edt_txtNumeroSerie" class="textoMayusculas" type="text" name="numeroSerie" validate="[O]"/>
			            	</td>
			            </tr> 		                   
			            <tr>
			            	<td>
			            		<label>Observación:</label>
			            	</td>
			            	<td>
			            		<textarea  id="edt_txtObservacion" name="observacion" maxlength="200" rows="5" cols="" >
			            		</textarea>
			            	</td>
			            </tr>
<!-- 						<tr> -->
<!-- 							<td> -->
<!-- 								<label>Activo:</label> -->
<!-- 							</td> -->
<!-- 			                <td colspan="3"> -->
<!-- 	                  			<input id="edt_chkAlmacenamientoActivo" type="checkbox" checked="checked"> -->
<!-- 	                  			<label for="edt_chkAlmacenamientoActivo" class="checkbox"></label>   -->
<!-- 			                </td> -->
<!-- 						</tr> -->
						<tr>
			                <td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
			            </tr>					
						<tr>
							<td colspan="4" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="4" class="botones">
								<button id="edt_btnEditarAlmacenamiento" type="button" title="Editar Almacenamiento" class="btnGuardar">Guardar</button>
								<button id="edt_btnCerrarEditarAlmacenamiento" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionDialogEditarAlmacenamiento" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionEditarAlmacenamientoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionEditarAlmacenamientoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>						
		<div id="dialogEditarCompartimiento" title="Editar Compartimientos">			
			<fieldset>   
				<legend>Compartimientos</legend> 			
				<table cellspacing="7">
					<tr>
						<td><label for="btnMostrarNuevaCompartimiento">Compartimiento:</label></td>
						<td><button id="btnMostrarNuevaCompartimiento" type="button" title="Agregar Compartimiento" class="btnNuevo">Nuevo</button></td>
					</tr>
				</table>
				<div id="gridContenedorCompartimiento" style="width:100%; margin:auto;"></div>
				<div id="divContextMenuCompartimiento"></div> 
				<br/>
			</fieldset>		
		</div>
		<div id="dialogNuevoCompartimiento" title="Nuevo Compartimiento">
			<form id="formCreacionCompartimiento">				
				<div id="divMensajeValidacionNewCompartimiento" class="errorMensaje" tabindex='1' style="display: none"></div>
				<input id="newComp_prodIds" name ="prodIds" type="hidden" />
				<input id="newComp_prodLabels" name ="prodLabels" type="hidden" />
				<input type="hidden" id="new_compIndexAlmacenamiento" name="indexAlmacenamiento" />
				<div style="margin:auto; display:table;">
					<table>
						<tr>
							<td><label>Unidad de Medida:</label></td>
							<td>
								<input id="new_comp_txtUnidadMedida" style="width: 100px;" type="text" name="unidadMedida" disabled="disabled" />
							</td>
							<td><label>Capacidad(*): </label></td>
							<td>								
	                  			<input id="new_comp_txtCapacidad" style="width: 100px;" type="text" name="stringCapacidad" validate="[O][SN2D]" />
	                  			<label class="obligatorio">*</label>	                  			 
			                </td>								
			            </tr>			            
			            <tr>
							<td><label>Es exclusivo:</label></td>
							<td>								
	                  			<input id="new_comp_chkCompartimientoExclusivo" type="checkbox" value="1" name="exclusivo" />
	                  			<label for="new_comp_chkCompartimientoExclusivo" class="checkbox"></label>  
			                </td>
			                <td><label>S.R.V.:</label></td>
							<td>								
	                  			<input id="new_comp_chkSrv" type="checkbox" name="srv" value="1" />
	                  			<label for="new_comp_chkSrv" class="checkbox"></label>  
			                </td>												
			            </tr>	
			            <tr>
			            	<td colspan="4">
			            		<fieldset style="padding: 10px;" id="fs_new_com_productos">
			            			<legend>Productos</legend>
			            			<div id="productos" style="width: 360px; margin: auto;">  
									    <select id="source"></select>  
									    <select id="target"></select>  
									</div> 
			            		</fieldset>				            	 
			            	</td>
			            </tr>			            			            				 		           	       
						<tr>
							<td colspan="4" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="4" class="botones">
								<button id="new_btnCrearCompartimiento" type="button" title="Crear Compartimiento" class="btnGuardar">Guardar</button>
								<button id="new_btnCerrarNuevoCompartimiento" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionDialogNuevoCompartimiento" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionNuevoCompartimientoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionNuevoCompartimientoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		<div id="dialogVerCompartimientoDetalle" title="Detalle Compartimiento">
			<div style="margin:auto; display:table;">
				<table>
					<tr>
						<td><label>Unidad de Medida</label></td>
						<td>
							<input id="det_com_txtUnidadMedida" type="text" name="unidadMedida" disabled="disabled" style="width: 100px;" value="GALONES"/>
						</td>	
						<td><label>Capacidad(*):</label></td>
						<td>								
                  			<input id="det_com_txtCapacidad" type="text" value="1000" disabled="disabled" style="width: 100px;">
                  				                  			 
		                </td>						
		            </tr>		            
		            <tr>
						<td><label>Es exclusivo:</label></td>
						<td>								
                  			<input id="det_com_chkCompartimientoExclusivo2" type="checkbox" disabled="disabled"/>
                  			<label for="det_com_chkCompartimientoExclusivo2" class="checkbox"></label>  
		                </td>
		                <td><label>S.R.V.:</label></td>
						<td>								
                  			<input id="det_com_chkSrv2" type="checkbox" disabled="disabled"/>
                  			<label for="det_com_chkSrv2" class="checkbox"></label>  
		                </td>												
		            </tr>	
		            <tr>
		            	<td colspan="4">
		            		<fieldset style="padding: 10px; width: 100%;">
		            			<legend>Productos</legend>
		            			<div id="gridContenedorProductos"></div>
		            		</fieldset>	
		            	</td>
		            </tr>				
					<tr>
						<td colspan="4" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="4" class="botones">
							<button id="det_btnCerrarVerCompartimientoDetalle" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
						</td>
					</tr>
				</table>
			</div>
		</div>
		<div id="dialogEditarCompartimientoDetalle" title="Editar Compartimiento">
			<form id="formEditarCompartimiento">
				<div id="divMensajeValidacionEditarCompartimiento" class="errorMensaje" tabindex='1' style="display: none"></div>
				<input type="hidden" id="edt_comp_index_almacenamiento" name="indexAlmacenamiento" />
				<input type="hidden" id="edt_comp_index_compartimiento" name="indexCompartimiento" />
				<input type="hidden" id="edt_comp_id_compartimiento" name="idCompartimiento" />
				<input type="hidden" id="edt_comp_prodIds" name="prodIds"/>
				<input type="hidden" id="edt_comp_prodLabels" name="prodLabels" />
				<div style="margin:auto; display:table;">
					<table>
						<tr>
							<td><label>Unidad de Medida: </label></td>
							<td>
								<input id="edt_comp_txtUnidadMedida" style="width: 100px;" type="text" name="unidadMedida" disabled="disabled" value="GALONES"/>
							</td>
							<td><label>Capacidad (*): </label></td>
							<td>								
	                  			<input id="edt_com_txtCapacidad" style="width: 100px;" type="text" name="stringCapacidad" validate="[O][SN]" />
	                  			<label class="obligatorio">*</label>	                  			 
			                </td>								
			            </tr>			            
			            <tr>
							<td><label>Es exclusivo: </label></td>
							<td>								
	                  			<input id="edt_com_chkCompartimientoExclusivo" type="checkbox" checked="checked" name="exclusivo" value="1" />
	                  			<label for="edt_com_chkCompartimientoExclusivo" class="checkbox"></label>  
			                </td>
			                <td><label>S.R.V.: </label></td>
							<td>								
	                  			<input id="edt_com_chkSrv" type="checkbox" checked="checked" name="srv" value="1" />
	                  			<label for="edt_com_chkSrv" class="checkbox"></label>  
			                </td>												
			            </tr>	
			            <tr>
			            	<td colspan="4">
			            		<fieldset style="padding: 10px;" id="fs_edt_com_productos">
			            			<legend>Productos</legend>
			            			<div id="edt_productos" style="width: 360px; margin: auto;">  
									    <select name="edt_source">  									        									        							       
									    </select>
									    <select name="edt_target"> 
									    </select>
									</div> 
			            		</fieldset>				            	 
			            	</td>
			            </tr>			            			            				 		           	       
						<tr>
							<td colspan="4" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="4" class="botones">
								<button id="edt_btnEditarCompartimientoDetalle" type="button" title="Editar Compartimiento" class="btnGuardar">Guardar</button>
								<button id="edt_btnCerrarEditarCompartimientoDetalle" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionDialogEditarCompartimientoDetalle" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionEditarCompartimientoDetalleSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionEditarCompartimientoDetalleNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		
		<div id="dialogConfirmacionDialogEliminarAlmacenamiento" title="Confirmación" style="display: none;" class="dialog">
			<input type="hidden" id="dcep_IndexAlmacenamiento" />
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label class="mensaje">¿Está seguro de eliminar el almacenamiento?</label>
			</p>
			<div class="botones">
				<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>
		<div id="dialogConfirmacionEliminarCompartimiento" title="Confirmación" style="display: none;" class="dialog">
			<input type="hidden" id="dcec_IndexAlmacenamiento" />
			<input type="hidden" id="dcec_IndexCompartimiento" />
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label class="mensaje">¿Está seguro de eliminar el compartimiento?</label>
			</p>
			<div class="botones">
				<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>
    </body>
</html>
