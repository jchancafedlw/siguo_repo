<%-- 
    Document   : edit
    Created on : 04/11/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<div id="siguoMacRefEdit_edit_block">
		<fieldset>
			<legend>Macroregión</legend>
			<form id="siguoMacRegEdit_form">
				<div style="margin:auto; display:table;">
					<input id="id" name="siguoMacRegEdit_idMacroRegion" type="hidden" value="${macroregion.idMacroRegion}"/>					
					<table>
						<tr>
							<td><label>Nombre(*): </label></td>
							<td colspan="3">
								<input id="siguoMacRegEdit_nombre" name="nombre" type="text" class="inputText" style="width:200px;" value="${macroregion.nombre}"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>
						<tr>
							<td><label>Descripción: </label></td>
							<td colspan="3">
								<input id="siguoMacRegEdit_descripcion" name="descripcion" type="text" class="inputText" style="width:200px;" value="${macroregion.descripcion}"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>			            		            
						<tr>
							<td><label>Activo : </label></td>
							<td>
								<input id="siguoMacRegEdit_chkActivo" name="activo" type="checkbox" ${macroregion.activo == 'SI' ? 'checked' : ''}>								
							</td>
						</tr>	
						<tr>
							<td colspan="2" style="text-align:center;">							
								<button id="siguoMacRegEdit_btnEditarMacroRegion" class="btnGuardar" type="button" title="Editar Macroregión"></button>
								<button id="siguoMacRegEdit_btnBusquedaMacroRegion" class="btnRegresar" type="button" title="Regresar a búsqueda Macroregión"></button>
							</td>
						</tr>		
					</table> 
					<div id="siguoMacRegEdit_obligatorio">(*) Campos obligatorios</div>
				</div>
			</form>
		</fieldset>
		<div id="siguoMacRegEdit_dialogConfirmacion" title="Confirmación" style="display: none;" class="dialog">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="siguoMacRegEdit_icon"></span>
				<label id="siguoMacRegEdit_mensaje"></label>
			</p>
			<div id="siguoMacRegEdit_botones">
				<button id="siguoMacRegEdit_btnConfirmacionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="siguoMacRegEdit_btnConfirmacionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
</div>
