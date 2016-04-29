<%-- 
    Document   : mantenimiento
    Created on : 30/10/2013, 12:52:12 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/unidadesMedida/creacion.js" />' charset="utf-8"></script>
<div id="dialogCrearUnidadMedida" title="Crear Unidad de Medida" style="display: none;" class="dialog">			
	<fieldset style="width: 600px;">
		<legend>Unidad de Medida</legend>
		<form id="siguoUniMedCreate_form">
			<div style="margin:auto; display:table;">
				<table border="0" class="siguoTblLayout">
					<tr>
						<td colspan="2" class="horizontalTableSpacer"></td>
					</tr>
					<tr>
						<td style="width:100px;"><label>Código: </label></td>
						<td>
							<input id="codigo" name="codigo" type="text" size="3" maxlength="3" class="inputText" style="width: 50px;" />
							<label class="obligatorio">*</label>
						</td>
						<td style="width:100px;" class="espacioIzquierda"><label>Nombre corto: </label></td>
						<td id="celdaNombreCorto">
							<input id="nombreCorto" name="nombreCorto" type="text" class="inputText" size="10" maxlength="10" style="width: 100px;"/>													
						</td>	
						<td>
							<label class="obligatorio">*</label>
						</td>					
					</tr>				
					<tr>
						<td><label>Nombre largo: </label></td>
						<td colspan="3">							
							<input id="nombreLargo" name="nombreLargo" type="text" class="inputText" style="width: 100%;"/>																				
						</td>
						<td>
							<label class="obligatorio">*</label>
						</td>										
					</tr>					
					<tr>
						<td colspan="2" class="horizontalTableSpacer"></td>
					</tr>	
					<tr>
						<td colspan="5" class="botones">
							<button id="btnCrearUnidadMedida" class="btnGuardar" type="button" title="Crear Unidad de Medida">Crear</button>
							<button id="btnCrearUnidadMedida_cerrar" class="btnCancelar" type="button" title="Salir">Salir</button>
						</td>
					</tr>				
				</table>
			</div>
			<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
		</form>		
	</fieldset>				
	<div id="dialogConfirmacionCreacion" title="Confirmación" style="display: none;" class="dialog">					
	    <p> 
	    	<span class="ui-icon ui-icon-alert" id="icon"></span>
			<label id="mensaje"></label>
		</p>
		<div class="botones">
			<button id="btnConfirmacionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
           	<button id="btnConfirmacionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
        </div>        
	</div>
</div>		

	
		