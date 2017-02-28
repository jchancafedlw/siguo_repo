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
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/aspersor/mantenimientoAspersor.js" />" charset="utf-8"></script> 
		<style>	
			.contenedorMantAS {overflow:hidden;margin:0 auto;width:100%;}			
			.divIzqMantAS{float:left;width:50%;text-align:left;}
			.divDerMantAS{float:right;width:50%;text-align:left;}
			.divInfMantAS{float:left;width:100%;}
			.tituloAS{font-weight:bold;font-size:15px;color:#002c53;}
			.subTituloAS{font-weight:bold;font-size:13px;color:#0156a1;}
			.display{display:none;}			
			.thead{background:#002c53;color:#fff;font-weight:bold;}
		</style>
	</head>
	<body>
		<div class="contenedorMantAS">
			<div style="width:90%; margin:0 auto;">
				<form id="formMantAspersor">
					<div id="divMensajeValidaFormMantAspersor" class="errorMensaje" style="display: none"></div>
					<input type="hidden" id="tipoMantAspersor" name="tipoMantAspersor" value="${tipo}" />
					<input type="hidden" id="accionAspersor" name="accionAspersor" value="${accionAspersor}" />
					<input type="hidden" id="idUnidadSupervisadaMantAspersor" name="idUnidadSupervisadaMantAspersor" value="${idUnidadSupervisada}" />
					<input type="hidden" id="idAspersorMantAspersor" name="idAspersorMantAspersor" value="${idAspersor}" />
					<input type="hidden" id="tipoAspersor" name="tipoAspersor" value="${tipoAspersor}" />					
					<input type="hidden" id="tipoTanque" name="tipoTanque" value="${tipoTanque}" />
					<input type="hidden" id="totalAspersores" name="totalAspersores" value="${totalAspersores}" />
					<div class="divInfAS">
						<div class="tituloAS" style="margin-top:10px;">UBICACIÓN Y CANTIDAD DE ASPERSORES</div>
					</div>
					<c:forEach items="${listaTipoUbicacionAspersor}" var="tu" varStatus="status">
						<!-- Inicio Obtener aspersor -->
						<c:set var="valor" value=""/>
		            	<c:forEach items="${listaAspersor}" var="la">
		            		<c:if test="${tu.codigo == la.tipoUbicacionAspersor.codigo}">
		            			<c:set var="valor" value="${la}"/>
		            		</c:if>
		            	</c:forEach>
		            	<!-- Fin Obtener aspersor -->													
						<div class="divInfAS">
							<div style="width:30%;float:left;">
								<div class="subTituloAS" style="margin-left:5px;margin-top:10px;">
							 	<!-- ${(status.index+1)}. ${tu.descripcion} -->								
									<c:if test="${tu.codigo == codigoUbicacionAspersorPlataforma}">
			            				1. ${tu.descripcion}
			            			</c:if>
									<c:if test="${tu.codigo == codigoUbicacionAspersorZonaCarga}">
			            				2. ${tu.descripcion}
			            			</c:if>
									<c:if test="${tu.codigo == codigoUbicacionAspersorZonaDescarga}">
			            				3. ${tu.descripcion}
			            			</c:if>
			            			<c:if test="${tu.codigo == codigoUbicacionAspersorTanque}">
			            				4. ${tu.descripcion}
			            			</c:if> 
								</div>
								<input type="hidden" id="idTipoUbicacionAspersor${tu.codigo}" name="idTipoUbicacionAspersor${tu.codigo}" value="${tu.idMaestroColumna}" />
								<c:if test="${tu.codigo==codigoUbicacionAspersorTanque}">
									<input type="hidden" id="idTipoUbicacionAspersorTanque" name="idTipoUbicacionAspersorTanque" value="${tu.idMaestroColumna}" />
								</c:if>
							</div>
							<c:if test="${tu.codigo!=codigoUbicacionAspersorTanque}">								
								<div id="divRadio${tu.codigo}" style="width:70%;float:right;margin-top:10px;">
									<div style="width:20%;float:left;">
										<input id="radio${tu.codigo}SI" type="radio" class="ubicacionSI" 
										<c:choose>
										    <c:when test="${valor != ''}">
										       <c:if test="${valor.estadoUbicacion == activo}">checked</c:if>
										    </c:when>
										    <c:when test="${valor == ''}">
										    	<c:if test="${accionAspersor == 'insertar'}">checked</c:if>
										    	<c:if test="${accionAspersor == 'modificar'}">disabled="disabled"</c:if>
										    </c:when>
										</c:choose>>	
										<label for="radio${tu.codigo}SI" class="radio">SI</label>				            	 				               
						            </div>
						            <div style="width:80%;float:right;">
						            	<input id="radio${tu.codigo}NO" type="radio" class="ubicacionNO" 
						            	<c:choose>
										    <c:when test="${valor != ''}">
										       <c:if test="${valor.estadoUbicacion == inactivo}">checked</c:if>
										    </c:when>
										    <c:when test="${valor == ''}">										    	
										    	<c:if test="${accionAspersor == 'modificar'}">disabled="disabled"  checked</c:if>
										    </c:when>
										</c:choose>>
						            	<label for="radio${tu.codigo}NO" class="radio">NO</label>				            						                
						            </div>
						        </div>
						    </c:if>
						</div>
						<c:if test="${tu.codigo!=codigoUbicacionAspersorTanque}">
							<div class="divInfAS">
								<div id='gridContenedor${tu.codigo}' style="width:50%;margin-left:5%;margin-top:40px;">
									<table>
										<thead class="thead">
											<tr height="25px">
												<th style="display: none,"></th>
												<th>Cantidad(*)</th>
											    <th>Marca(*)</th>
											    <th>Modelo</th>
											    <th>&Aacutengulo de descarga</th>
											    <th>Factor K(*)</th>
											</tr>
										</thead>
										<tbody>
									        <tr>
									        	<td>
									        		<input id="txtIdAspersor${tu.codigo}" name="txtIdAspersor${tu.codigo}" class="idAspersor" type="text" style="width:50px;display:none;" 
									        		<c:choose>
													    <c:when test="${valor != ''}">	
													       <c:if test="${valor.estadoUbicacion == activo}"> value="${valor.idAspersor}"  validate="[O]" </c:if>
													    </c:when>													    
													</c:choose>>	
									        	</td>
									        	<td>
									        		<input id="txtCantidad${tu.codigo}" class="cantidad" name="txtCantidad${tu.codigo}" maxlength="10" type="text" style="width:50px;text-align:Center;"
									        		<c:choose>
													    <c:when test="${valor != ''}">
													       <c:if test="${valor.estadoUbicacion == activo}"> value="${valor.cantidad}" validate="[O]" </c:if>
													    </c:when>
													    <c:when test="${valor == ''}">										    	
													    	<c:if test="${accionAspersor == 'modificar'}">disabled="disabled" </c:if>
													    	<c:if test="${accionAspersor == 'insertar'}">validate="[O]" </c:if>
													    </c:when>
													</c:choose>>
									        	</td>
									            <td>
									             	<input id="txtMarca${tu.codigo}" class="marca" name="txtMarca${tu.codigo}" maxlength="150" type="text" style="width:120px;" 
								             		<c:choose>
													    <c:when test="${valor != ''}">													       													       
													       <c:if test="${valor.estadoUbicacion == activo}"> value="${valor.marca}"  validate="[O]" </c:if>
													    </c:when>
													    <c:when test="${valor == ''}">										    	
													    	<c:if test="${accionAspersor == 'modificar'}">disabled="disabled" </c:if>
													    	<c:if test="${accionAspersor == 'insertar'}">validate="[O]" </c:if>
													    </c:when>
													</c:choose>>
									            </td>
									            <td>
									            	<input id="txtModelo${tu.codigo}" class="modelo" name="txtModelo${tu.codigo}" maxlength="255" type="text" style="width:120px;" 
								             		<c:choose>
													    <c:when test="${valor != ''}">													       													       
													       <c:if test="${valor.estadoUbicacion == activo}"> value="${valor.modelo}"</c:if>
													    </c:when>
													    <c:when test="${valor == ''}">										    	
													    	<c:if test="${accionAspersor == 'modificar'}">disabled="disabled" </c:if>
													    	<c:if test="${accionAspersor == 'insertar'}"></c:if>
													    </c:when>
													</c:choose>>
									            </td>
									            <td>
									            	<input id="txtAnguloDescarga${tu.codigo}" class="angulo" name="txtAnguloDescarga${tu.codigo}" maxlength="3" type="text" style="width:120px;" 
								             		<c:choose>
													    <c:when test="${valor != ''}">													       													       
													       <c:if test="${valor.estadoUbicacion == activo}"> value="${valor.anguloDescarga}"</c:if>
													    </c:when>
													    <c:when test="${valor == ''}">										    	
													    	<c:if test="${accionAspersor == 'modificar'}">disabled="disabled" </c:if>
													    	<c:if test="${accionAspersor == 'insertar'}"></c:if>
													    </c:when>
													</c:choose>>
									            </td>
									            <td>
									            	<input id="txtFactor${tu.codigo}" class="factor two-digits" name="txtFactor${tu.codigo}" type="text" style="width:90px;text-align:Center;" 
									            	<c:choose>
													    <c:when test="${valor != ''}">
													       <c:if test="${valor.estadoUbicacion == activo}"> value="${valor.factork}"  validate="[O]" </c:if>
													    </c:when>
													    <c:when test="${valor == ''}">										    	
													    	<c:if test="${accionAspersor == 'modificar'}">disabled="disabled" </c:if>
													    	<c:if test="${accionAspersor == 'insertar'}">validate="[O]" </c:if>
													    </c:when>
													</c:choose>>
									            </td>
									        </tr>
								        </tbody>
							        </table>
								</div>
							</div>	
						 </c:if>	
					</c:forEach>
				</form>
			</div>
		</div>
		<div class="fila" style="margin-top:10px;">
			<form id="formMantGridAspersor">
				<div id="divMensajeValidaFormMantGridAspersor" class="errorMensaje" style="display: none"></div>
				<div id='gridContenedorDetalleAspersor' style="width:90%;"></div>
				<div id="divContextMenuDetalleAspersor"></div>	
			</form>			
		</div>
		<div class="txt-obligatorio" style="margin-left:5%;margin-top: 10px;">(*) Campos obligatorios</div> 
		<div class="botones" style="margin-top: 15px;">
			<c:if test="${accionAspersor=='insertar'}">
				<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarMantAspersor" title="Guardar" onclick=""/>
			</c:if>
			<c:if test="${accionAspersor=='modificar'}">
				<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarMantAspersor" title="Guardar" onclick=""/>
			</c:if>
            <input id="btnCerrarMantAspersor" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>
     </body>
</html>