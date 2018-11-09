<!--  
* Resumen		
* Objeto			: mantenimientoValvulaAction
* Descripción		: Deseño de formulario mantenimientoValvulaAction
* Fecha de Creación	: 27/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
* Autor				: keprezm
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%> 
<!DOCTYPE html>
<html>
	<head>
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/valvulaActuacion/mantenimientoValvulaActuacion.js" />" charset="utf-8"></script>
		<style>	
			.contenedorMantVA {overflow:hidden;margin:0 auto;width:100%;}			
			.divIzqMantVA{float:left;width:50%;text-align:left;}
			.divDerMantVA{float:right;width:50%;text-align:left;}
			.divInfMantVA{float:left;width:100%;}
			.display{display:none;}			
		</style>
	</head>
	<body>
		<div class="contenedorMantVA">
			<div style="width:90%; margin:0 auto;">
				<form id="formMantValvulaActuacion">
					<div id="divMensajeValidaFormMantValvulaActuacion" class="errorMensaje" style="display: none"></div>
					<input type="hidden" id="tipoMantValvulaActuacion" name="tipoMantValvulaActuacion" value="${tipo}" />
					<input type="hidden" id="accionValvulaActuacion" name="accionValvulaActuacion" value="${accionValvulaActuacion}" />
					<input type="hidden" id="idUnidadSupervisadaMantValvulaActuacion" name="idUnidadSupervisadaMantValvulaActuacion" value="${idUnidadSupervisada}" />
					<input type="hidden" id="idValvulaActuacionMantValvulaActuacion" name="idValvulaActuacionMantValvulaActuacion" value="${idValvulaActuacion}" />
					<input type="hidden" id="accionValvulaActuacion" name="accionValvulaActuacion" value="${accionValvulaActuacion}" />
					<div class="divInfVA">
						<div class="filaForm">
			                 <div class="lbl-medium"><label>Válvula N°:</label></div>
			                 <div class="ipt-medium">
			                     <input id="txtValvulaVA" name="valvulaVA" maxlength="" type="text" value="${valvulaActuacion.contador}" disabled />
			                 </div>
			             </div>	
					</div>
					<div class="divInfVA">
						<div class="divIzqMantVA">
							<div class="filaForm">
				            	<div class="lbl-medium"><label>Marca(*): </label></div>
			                	<div class="ipt-medium">
				                     <input id="txtMarcaVA" name="marcaVA" maxlength="150" type="text" value="${valvulaActuacion.marca}" validate="[O]" />
				                 </div>
				             </div>	
				         </div>
				         <div class="divDerMantVA">
				         	<div class="filaForm">
				            	<div class="lbl-medium"><label>Modelo(*): </label></div>
			                	<div class="ipt-medium">
				                     <input id="txtModeloVA" name="ModeloVA" maxlength="150" type="text" value="${valvulaActuacion.modelo}" validate="[O]" />
				                 </div>
				             </div>		             
				         </div>
					</div>
					<div class="divInfMantVA">
						<div class="filaForm">
			                 <div class="lbl-medium" style="vertical-align:top;margin-top:6px;"><label>Ubicación(*): </label></div>
			                 <div class="ipt-medium">
			                     <textarea id="txtUbicacionVA" maxlength="500"  style="width:545px;" name="ubicacionVA" rows="3" validate="[O]">${valvulaActuacion.ubicacion}</textarea>
			                 </div>
			             </div>	
					</div>
					<div class="divInfMantVA">
						<div class="filaForm">
			                 <div class="lbl-medium"><label>Sistema de Apertura de Válvula de Actuación(*):</label></div>
			                 <div style="width:522px;" id="divCheckSistemaApertura">
			                 	<c:forEach items="${listaSistemaApertura}" var="sa">
				                 	<div style="width:150px;">
				                 		<input id="${sa.idMaestroColumna}" type="checkbox" validate="[O]"
				                 		<c:forEach items="${valvulaActuacion.sistemasAperturaList}" var="list">
				                 			${list.tipoApertura.idMaestroColumna == sa.idMaestroColumna ? 'checked' : ''}
				                 		</c:forEach>>
				                 		<label for="${sa.idMaestroColumna}" class="checkbox">${sa.descripcion}</label>
				                 	</div>
			                 	</c:forEach>   
			                 </div>
			             </div>	
					</div>	
					<div class="divInfMantVA">
						<div class="divIzqMantVA">
							<div class="filaForm">
				                 <div class="lbl-medium"><label>Sistema de Activación Automático: </label></div>
				                 <div class="slct-medium">
				                   	<select id="cmbSistemaActivacionVA" style="width:200px;" >
										<option value="">--Seleccione--</option>
										<c:forEach items="${listaSistemaActivacion}" var="sact">
									 		<option value="${sact.idMaestroColumna}" codigo="${sact.codigo}"
									 		${((valvulaActuacion.idSistemaActivacion == sact.idMaestroColumna) || (sact.codigo == codigoRadiadorPiloto && valvulaActuacion.idValvulaActuacion == null) ) ? 'selected="selected"' : ''}>${sact.descripcion}</option>
										</c:forEach>
									</select>
				                 </div>
				             </div>	
				    	</div>
				    	<div class="divDerMantVA" style="display:none;">
				    		<div class="filaForm">
				                 <div class="lbl-medium"><label>Color Bulba:</label></div>
				                 <div class="slct-medium" id="divColor">
				                   	<select id="cmbColor" class="fila" style="width:130px;">
										<option value="">--Seleccione--</option>
										<c:forEach items="${listaColorBulvo}" var="cb">
									 		<option value="${cb.idMaestroColumna}">${cb.descripcion}</option>
										</c:forEach>
									</select>
				                 </div>
				             </div>	
				    	</div>
					</div>	
					<div class="divInfMantVA">
						<div class="filaForm">
			                 <div class="lbl-medium" style="vertical-align:top;margin-top:6px;"><label>Ubicación de Pulsadores Remoto:</label></div>
			                 <div class="ipt-medium">
			                     <textarea id="txtUbicacionPulseadoresVA" maxlength="500"  style="width:545px;" name="ubicacionPulseadoresVA" rows="3">${valvulaActuacion.ubicacionPulsadores}</textarea>
			                 </div>
			            </div>	
					</div>
				</form>
			</div>
		</div>
		<div class="fila" style="margin-top:10px;">
			<form id="formMantGridValvulaActuacion">
				<div id="divMensajeValidaFormMantGridValvulaActuacion" class="errorMensaje" style="display: none"></div>
				<div id='gridContenedorDetalleValvulaActuacion' style="width:90%;"></div>
				<div id="divContextMenuDetalleValvulaActuacion"></div>	
			</form>			
		</div>
		<div class="txt-obligatorio" style="margin-left:5%;margin-top: 10px;">(*) Campos obligatorios</div> 
		<div class="botones" style="margin-top: 15px;">
			<c:if test="${accionValvulaActuacion=='insertar'}">
				<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarMantValvulaActuacion" title="Guardar" onclick=""/>
			</c:if>
			<c:if test="${accionValvulaActuacion=='modificar'}">
				<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarMantValvulaActuacion" title="Guardar" onclick=""/>
			</c:if>
            <input id="btnCerrarMantValvulaActuacion" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>
     </body>
</html>