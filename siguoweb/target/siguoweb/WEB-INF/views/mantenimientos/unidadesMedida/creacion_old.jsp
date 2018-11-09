<%-- 
    Document   : edit
    Created on : 04/11/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Crear Unidad de Medida" scrollPanelTitle="Crear Unidad de Medida">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/unidadesMedida/creacion.js" />' charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<div id="siguo_nombredialog_contenido">
		<div id="notify"></div>		
		<fieldset>
			<legend>Unidad de Medida</legend>
			<form id="formUnidadMedida">
				<div style="margin:auto; display:table;">
					<table border="0" cellspacing="7">
						<tr>
							<td style="width:100px;"><label>Código: </label></td>
							<td>
								<input id="codigo" name="codigo" type="text" size="3" maxlength="3" class="inputText" />
							</td>
						</tr>
						<tr>
							<td style="width:100px;"><label>Nombre corto: </label></td>
							<td>
								<input id="nombreCorto" name="nombreCorto" type="text" class="inputText" size="10" maxlength="10"/>
							</td>
						</tr>
						<tr>
							<td><label>Nombre largo:: </label></td>
							<td>							
								<input id="nombreLargo" name="nombreLargo" type="text" class="inputText" style="width:400px;"/>
							</td>
						</tr>
						
						<tr>
							<td colspan="2" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="2" style="text-align:center;">							
								<button id="btnCrearUnidadMedida" type="button" title="Crear Unidad de Medida"></button>
<!-- 								<button id="btnCrearUnidadMedida" type="button" title="Regresar a búsqueda"></button> -->
							</td>
						</tr>
					</table>
				</div>
			</form>		
		</fieldset>
		</div>
		<div id="dialogComponente" title="Dialog" style="display: none;" class="dialog">
			<div id="reemplazar">
			</div>
		</div>
		<div id="dialogConfirmacion" title="Confirmación" style="display: none;" class="dialog">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div id="botones">
				<button id="btnConfirmacionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		
	</jsp:attribute>
</t:templateMantenimientos>
	
		