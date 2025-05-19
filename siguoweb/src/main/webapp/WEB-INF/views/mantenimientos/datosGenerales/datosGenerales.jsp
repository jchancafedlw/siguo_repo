<!--  
* Resumen		
* Objeto			: datosGenerales.java
* Descripción		: Deseño de formulario datosGenerales
* Fecha de Creación	: 07/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 06
* Autor				: mdiosesf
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
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/datosGenerales/datosGenerales.js" charset="utf-8"></script>
		<style>	
			.contenedorDG {overflow:hidden;margin:0 auto;width:90%;}			
			.divIzqDG{float:left;width:50%;text-align:left;}
			.divDerDG{float:right;width:50%;text-align:left;}
			.divInfDG{float:left;width:100%;}
			.divBottomGuardarDG{margin:0 auto;width:20%;text-align:center;margin-top:8px;}
			.display{display:none;}
		</style>
	</head>
	<body>
		<div class="contenedorDG">
			<form id="formDatosGenerales">
				<div id="divMensajeValidaFormDatosGenerales" class="errorMensaje" style="display: none"></div>
				<input type="hidden" id="tipoDatosGenerales" name="tipoDatosGenerales" value="${tipo}" />
				<input type="hidden" id="idActividadDatosGenerales" name="idActividadDatosGenerales" value="${idActividad}" />
				<div class="divInfDG">				
					<div class="divIzqDG">
					    <div class="filaForm">
			                 <div class="lbl-medium"><label>Código OSINERGMIN:</label></div>
			                 <div class="ipt-medium">
			                     <input id="txtCodOsinergminUO" name="codigoOsinergminUO" maxlength="12" type="text" value="${unidadOperativa.codigoOsinergmin}" disabled="disabled"/>
			                 </div>
			             </div>
			             <div class="filaForm">
			             	<c:if test="${tipoPermiso=='W'}"> 
			             <div class="divIzqDG">
							</c:if>
			                 <div class="lbl-medium"><label>Registro de Hidrocarburos :</label></div>
			                 <div class="ipt-medium">
			                     <input id="txtRegistroHidrocarburosUO" name="registroHidrocarburosUO" type="text" value="${RHO.numeroRegistroHidrocarburo}" disabled="disabled"/>
			                 </div>
			             </div>
			             <c:if test="${tipoPermiso=='W'}">
			             <div class="divDerDG">
			             	 <div class="lbl-small"><label></label></div>
			                 <div class="ipt-small">
			                     <input  class="btn_a btn_large" id="btnActualizarUO" name="btnActualizarUO" value="Sincronizar con SFH" type="button"  onclick="actualizarUO('${unidadOperativa.codigoOsinergmin}','${idUnidadSupervisada}');" />

			                 </div>
			             </div>
				             
				             </div>
			             </c:if>
			             <div class="filaForm">
			             	<div class="lbl-medium"><label>R.U.C.(*):</label></div>
			                 <div class="ipt-medium">
			                     <input id="txtRUCUO" name="rucUO" maxlength="11" type="text" value="${unidadOperativa.ruc}" validate="[O]" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if> />
			                 </div>			                 
			             </div>          
					</div>
					<div class="divDerDG">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Estado de R.H.O:</label></div>
			                 <div class="ipt-medium">
			                 	<input id="txtEstadoRHO" name=estadoRHO type="text" value="${RHO.estadoProcesoDescripcion}" style="width:274px;" disabled="disabled" />
			                 	<input type="hidden" id="txtIdRegistroHidrocarburo" name="idRegistroHidrocarburo" value="${RHO.idRegistroHidrocarburo}" />
			                 </div>
			             </div>
					</div>
				</div>				
				<div class="divInfDG">			
					<div class="filaForm">
		                 <div class="lbl-medium"><label>Razón Social(*):</label></div>
		                 <div class="ipt-medium">
		                     <input id="txtRazonSocialUO" name="razonSocialUO" maxlength="200" style="width:739px;"  type="text" value="${unidadOperativa.nombreUnidad}" validate="[O]" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if> />
		                 </div>
		             </div>
		             <div class="filaForm">
		                 <div class="lbl-medium"><label>Nombre Comercial:</label></div>
		                 <div class="ipt-medium">
		                     <input id="txtNombreComercialUO" name="nombreComercialUO" maxlength="100" style="width:739px;" type="text" value="${unidadOperativa.nombreComercial}" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if> />
		                 </div>
		             </div>   
				</div>
				<!-- REQF-001 - BITMINDS -->
				<!-- INICIO -->
				<div class="divInfDG">
					<div class="divIzqDG">
						<div class="filaForm">
							<div class="lbl-medium"><label>Actividad:</label></div>
			                 <div class="ipt-medium">
			                     <input id="txtActividadPadreUO" name="actividadPadreUO" maxlength="100" type="text" style="width:250px;" value="${actividad.nombreActividadPadre}" disabled="disabled" />
			                     <!-- <input type="hidden" id="txtIdActividadPadre" name="idActividadPadre" value="${actividad.idActividad}" />  -->
			                 </div>
						</div>
					</div>
					<div class="divDerDG">
						<div class="filaForm">
			                 <div class="lbl-medium"><label>Agente y/o Instalaci&oacute;n:</label></div>
			                 <div class="ipt-medium">
			                     <input id="txtActividadUO" name="actividadUO" maxlength="100" type="text" style="width:250px;" value="${actividad.codigo} - ${actividad.nombre}" disabled="disabled" />
			                     <input type="hidden" id="txtIdActividad" name="idActividad" value="${actividad.idActividad}" />
			                 </div>
			             </div>	 
					</div>
				</div>  
				<div class="divInfDG">	
					<div class="divIzqDG">
						<c:if test="${codigoActividadSesion == codigoActividadEstacionServicio}">
			             	<div class="filaForm">
				                 <div class="lbl-medium"><label>Tipo Establecimiento:</label></div>
				                 <div class="">
				                 	<select id="slctTipoEstablecimientoUO" style="width:297px;" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if>>
			                            <option value="">--Seleccione--</option>
				                       	<c:forEach items="${listaEstablecimiento}" var="t">
				                        	<option value='${t.idMaestroColumna}' <c:if test="${t.idMaestroColumna==unidadOperativa.tipoEstablecimiento}">selected</c:if>>${t.descripcion}</option>
				                        </c:forEach>
			                        </select>  
				                 </div>
				             </div>
			             </c:if>  
					</div>	
				</div>
				<!-- FIN -->				
				<div class="divInfDG">
					<div class="filaForm">
		                 <div class="lbl-medium" style="vertical-align:top;margin-top:6px;"><label>Observaciones:</label></div>
		                 <div class="ipt-medium" style="margin-top:1px;">
		                 	 <textarea id="txtObservacionesUO" maxlength="1180" name="observacionesUO" rows="5" style="width:739px;" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if>>${unidadOperativa.observaciones}</textarea>
		                 </div>
		             </div>
				</div>   
			</form>			
		</div>
		<div class="txt-obligatorio" style="margin-left:5%;margin-top: 10px;">(*) Campos obligatorios</div>
		<c:if test="${tipoPermiso=='W'}"> 
        <div class="divBottomGuardarDG <c:if test="${tipo=='CO'}">display</c:if>">
        	<c:if test="${tipo=='IN'}">
				<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarDatosGenerales" title="Guardar" onclick=""/>
			</c:if>
			<c:if test="${tipo=='MO'}">
				<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarDatosGenerales" title="Guardar" onclick=""/>
			</c:if>			
		</div> 		
		</c:if>		
     </body>
</html>