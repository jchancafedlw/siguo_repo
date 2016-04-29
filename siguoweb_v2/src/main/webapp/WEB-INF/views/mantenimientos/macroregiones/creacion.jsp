<%-- 
    Document   : edit
    Created on : 04/11/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<div id="siguoMacRegCreate_block">
		<fieldset>
			<legend>Macroregión</legend>
			<form id="siguoMacRegCreate_form">
				<div style="margin:auto; display:table;">
					<table>
						<tr>
							<td><label>Nombre(*): </label></td>
							<td colspan="3">
								<input id="siguoMacRegCreate_nombre" name="nombre" type="text" class="inputText" style="width:200px;"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>
						<tr>
							<td><label>Descripción: </label></td>
							<td colspan="3">
								<input id="siguoMacRegCreate_descripcion" name="descripcion" type="text" class="inputText" style="width:200px;"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>				                        
			            </tr>
			            <tr>
							<td colspan="2" style="text-align:center;">							
								<button id="siguoMacRegCreate_btnCrearMacroRegion" class="btnGuardar" type="button" title="Crear Macroregión"></button>
								<button id="siguoMacRegCreate_btnCrearMacroRegion_cerrar" class="btnCancelar" type="button" title="Salir"></button>
							</td>
						</tr>				
					</table> 
					<div id="siguoMacRegCreate_obligatorio">(*) Campos obligatorios</div>
				</div>
			</form>
		</fieldset>
		<div id="siguoMacRegCreate_dialogConfirmacion" title="Confirmación" style="display: none;" class="dialog">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="siguoMacRegCreate_icon"></span>
				<label id="siguoMacRegCreate_mensaje"></label>
			</p>
			<div id="siguoMacRegCreate_botones">
				<button id="siguoMacRegCreate_btnConfirmacionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="siguoMacRegCreate_btnConfirmacionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>            	
            </div>
		</div>
</div>
	
		