<!--  
* Resumen		
* Objeto			: empresaBandera.java
* Descripción		: Deseño de formulario empresaBandera
* Fecha de Creación	: 08/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 07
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
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/empresaBandera/mantenimientoEmpresaBandera.js" />" charset="utf-8"></script>
		<style>	
			.contenedorMantEB {overflow:hidden;margin:0 auto;width:100%;}			
/* 			.divIzqMantEB{float:left; width:33%;text-align:left;padding: 0;} */
			.divIzqMantEB{float:left; width:350px;text-align:left;padding: 0;}
/* 			.divDerMantEB{float:right;width:33%;text-align:left;} */
			.divDerMantEB{float:left;width:350px;text-align:left;}
/* 			.divCentMantEB{display:inline-block;width:33%;text-align:left;} */
			.divCentMantEB{float:left;width:350px;text-align:left;}
/* 			.divInfMantEB{float:left;width:100%;} */
/* 			.divInfMantEB{width:1000px;} */
			.divBottomBuscarMantEB{margin:0 auto;width:11%;text-align:center;margin-top: 3%;}
			.display{display:none;}	
		</style>
	</head>
	<body>
		<div class="contenedorMantEB">
			<form id="frmMantEmpresaBandera">
				<input type="hidden" id="idEmpresaBanderaMant" name="idEmpresaBanderaMant" value="${idEmpresaBanderaMant}" />
				<input type="hidden" id="idUnidSupEmprBanderaMant" name="idUnidSupEmprBanderaMant" value="${idUnidSupEmprBanderaMant}" />
				<input type="hidden" id="tipoMantEmpresaBandera" name="tipoMantEmpresaBandera" value="${accionEmpresaBandera}" />
				<input type="hidden" id="idUnidadSupervisadaMantEmpresaBandera" name="idUnidadSupervisadaMantEmpresaBandera" value="${idUnidadSupervisada}" />
				<input type="hidden" id="idDepartamentoEmpresaBandera" name="idDepartamentoEmpresaBandera" value="${empresaBandera.departamento.idDepartamento}" />
				<input type="hidden" id="idProvinciaEmpresaBandera" name="idProvinciaEmpresaBandera" value="${empresaBandera.provincia.idProvincia}" />
				<input type="hidden" id="idDistritoEmpresaBandera" name="idDistritoEmpresaBandera" value="${empresaBandera.distrito.idDistrito}" />
				<div class="divInfMantEB">
					<div class="filaForm">
		                 <div class="lbl-small"><label>Razón Social:</label></div>
		                 <div class="ipt-medium">
		                     <input id="txtRazonSocialEB" name="razonSocialEB" maxlength="200" type="text" value="${empresaBandera.rzonScial}" />
		                 </div>
		             </div>	
				</div>
				<div class="divInfMantEB">
					<div class="filaForm">
		                 <div class="lbl-small"><label>R.U.C.:</label></div>
		                 <div class="ipt-medium">
		                     <input id="txtRUCEB" name="rucUO" maxlength="11" type="text" value="${empresaBandera.ruc}" />
		                 </div>
		             </div>	
				</div>
				<div class="divInfMantEB">
					<div class="divIzqMantEB">
						<div class="filaForm">
			            	<div class="lbl-small"><label>Departamento:</label></div>
			                <div class="">
		                    	<select id="cmbDepartamentoEB" style="width:225px">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDepartamentos}" var="dep">
								 		<option value="${dep.idDepartamento}"
										${empresaBandera.departamento.idDepartamento == dep.idDepartamento ? 'selected="selected"' : ''}>${dep.nombre}</option>
									</c:forEach>
								</select>
			                 </div>
			             </div>	
			         </div>
			         <div class="divCentMantEB">
			             <div class="filaForm">
			            	<div class="lbl-small"><label>Provincia:</label></div>
		                	<div class="">
		                    	<select id="cmbProvinciaEB" style="width:240px">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaProvincias}" var="prov">
												<option value="${prov.idProvincia}"
													${empresaBandera.provincia.idProvincia == prov.idProvincia ? 'selected="selected"' : ''}>${prov.nombre}</option>
									</c:forEach>
								</select>
		                 	</div>
			             </div>	
			         </div>
			         <div class="divDerMantEB">
			         	<div class="filaForm">
			            	<div class="lbl-small"><label>Distrito:</label></div>
		                	<div class="">
		                    	<select id="cmbDistritoEB" style="width:225px">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDistritos}" var="dist">
												<option value="${dist.idDistrito}"
													${empresaBandera.distrito.idDistrito == dist.idDistrito ? 'selected="selected"' : ''}>${dist.nombre}</option>
									</c:forEach>
								</select>
		                 	</div>
			             </div>		             
			         </div>
			         <div style="clear:both;">
			         </div>
				</div>
			</form>
			<div class="divBottomBuscarMantEB">
				<c:if test="${accionEmpresaBandera=='insertar'}">
					<seg:botonTag code="IN" value="Buscar" styleClass="btn_a btn_small" id="btnBuscarEmpresaBandera" title="Buscar" onclick="" />
				</c:if>
				<c:if test="${accionEmpresaBandera=='modificar'}">
					<seg:botonTag code="MO" value="Buscar" styleClass="btn_a btn_small" id="btnBuscarEmpresaBandera" title="Buscar" onclick="" />
				</c:if>				
			</div> 
			<div class="fila" style="margin-top:10px;">
				<div id='gridContenedorMantEmpresaBandera' style="width:90%;"></div>
				<div id="divContextMantMenuEmpresaBandera"></div>	
				<div id="divTagEnlacesEmpresaBandera" style="display:none;">
			       	<div id="divEnlaceTagSeleccionMantEmpresaBandera">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-check"></span>
			            <seg:enlaceTag id="linkSeleccionMantEmpresaBandera" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Seleccionar Empresa</span>
			       	</div>
				</div>			
					
			</div>			
	 	</div>	
	 	<div class="botones" style="margin-top: 10px;">	        	
            <input id="btnCerrarMantEmpresaBandera" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>
     </body>
