<%-- 
    Document   : edit
    Created on : 04/11/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/unidadesMedida/edicion.js" />' charset="utf-8"></script>
<div id="dialogEditarUnidadMedida" title="Editar Unidad de Medida" class="dialog" style="display: none;">					
	<fieldset style="width: 600px;">
		<legend>Unidad de Medida</legend>
		<form id="siguoUniMedEdit_form">
			<div style="margin:auto; display:table;">
				<input id="idUnidadMedida" name="id" type="hidden" value="${unidad.id}">
				<table border="0" class="siguoTblLayout">
					<tr>
						<td colspan="5" class="horizontalTableSpacer"></td>
					</tr>
					<tr>
						<td style="width:100px;"><label>Código: </label></td>
						<td>
							<input id="codigo" name="codigo" type="text" size="3" maxlength="3" class="inputText" style="width: 50px;" value="${unidad.codigo}"/>
							<label class="obligatorio">*</label>
						</td>
						<td style="width:100px;"><label>Nombre Corto: </label></td>
						<td>
							<input id="nombreCorto" name="nombreCorto" type="text" class="inputText" size="10" maxlength="10" style="width: 100%;" value="${unidad.nombreCorto}"/>							
						</td>						
						<td>
							<label class="obligatorio">*</label>
						</td>
					</tr>					
					<tr>
						<td><label>Nombre Largo: </label></td>
						<td colspan="3">
							<input id="nombreLargo" name="nombreLargo" type="text" class="inputText" style="width: 100%;" value="${unidad.nombreLargo}"/>							
						</td>
						<td>
							<label class="obligatorio">*</label>
						</td>
					</tr>						
					<tr>
						<td><label>Activo : </label></td>
						<td colspan="4">
							<input id="edicionActivo" name="activo" type="checkbox" ${unidad.activo == 'SI' ? 'checked' : ''}>
							<label for="edicionActivo" class="checkbox"></label>								
						</td>
					</tr>
					<tr>
						<td colspan="5" class="horizontalTableSpacer"></td>
					</tr>					
					<tr>
						<td colspan="5" class="botones">
							<button id="btnEditarUnidadMedida" class="btnGuardar" type="button" title="Editar Unidad Medida">Guardar</button>
							<button id="btnEditarUnidadMedida_cerrar" class="btnCancelar" type="button" title="Salir">Salir</button>
						</td>
					</tr>
					<tr>
						<td colspan="5" class="horizontalTableSpacer"></td>
					</tr>
				</table>
			</div>
		</form>
	</fieldset>
	<div id="dialogConfirmacionEdicion" title="Confirmación" style="display: none;" class="dialog">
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
