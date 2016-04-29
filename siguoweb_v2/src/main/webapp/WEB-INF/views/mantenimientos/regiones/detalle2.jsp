<%-- 
    Document   : edit
    Created on : 31/10/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateUnidadSupervisada pageTitle="Ver Región" scrollPanelTitle="Ver Región">
	<jsp:attribute name="headArea"> 
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/regiones/detalle2.js" />' charset="utf-8"></script>
		<style>
			.oculto{
				display: none;
			}
			#filtros .padding-left {
			    padding-left: 130px;
			}
		</style>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<fieldset>
			<legend>Región</legend>
				<input id="id" name="id" type="hidden" value="${region.id}"/>
				<input id="idDireccion" name="direccion.id" type="hidden" value="${region.direccion.id}"/>
				<article>
	    			<div class="container">
	    				<br />
	    				<section id="filtros" class="overflow">    														
							<div class="left">
								<div class="container_input padding-left">
									<input id="nombre" type="text" name="nombre" disabled="disabled" value="${region.nombre}"></input>									
									<label for="nombre">NOMBRE</label>
								</div>	
								<div class="container_input padding-left">
									<input id="correoJefe" type="text" name="correoJefe" disabled="disabled" value="${region.correoJefe}"></input>									
									<label for="correoJefe">CORREO CONTACTO</label>
								</div>	
								<div class="container_input padding-left">
									<input id="direccion" type="text" name="direccion.descripcion" disabled="disabled" value="${region.direccion.descripcion}"></input>									
									<label for="direccion">DIRECCION</label>
								</div>																					
							</div>
							<div class="left">
								<div class="container_input padding-left">
									<input id="jefe" type="text" name="jefe" disabled="disabled" value="${region.jefe}" ></input>									
									<label for="jefe">JEFE REGIONAL</label>
								</div>
								<div class="container_input padding-left">
									<input id="telefono" type="text" name="telefono" disabled="disabled" value="${region.telefono}"></input>									
									<label for="telefono">TELEFONO CONTACTO</label>
								</div>		
								<div class="container_input padding-left">
									<input id="activo" type="checkbox" name="activo" disabled="disabled"  ></input>									
									<label class="checkbox" for="activo">ACTIVO</label>
								</div>						
							</div>	
							<div class="left clear">																							
								<div class="container_input padding-left">
									<input id="numeroVia" type="text" name="direccion.numeroVia" disabled="disabled" value="${region.direccion.numeroVia}"></input>									
									<label for="numeroVia"># VIA</label>
								</div>	
								<div class="container_input padding-left">
									<input id="numeroDepartamento" type="text" name="direccion.numeroDepartamento" disabled="disabled" value="${region.direccion.numeroDepartamento}"></input>									
									<label for="numeroDepartamento"># DEPARTAMENTO</label>
								</div>	
								<div class="container_input padding-left">
									<input id="manzana" type="text" name="direccion.manzana" disabled="disabled" value="${region.direccion.manzana}"></input>									
									<label for="manzana">MANZANA</label>
								</div>		
								<div class="container_input padding-left">
									<input id="lote" type="text" name="direccion.lote" disabled="disabled" value="${region.direccion.lote}"></input>									
									<label for="lote">LOTE</label>
								</div>	
								<div class="container_input padding-left">
									<input id="kilometro" type="text" name="direccion.kilometro" disabled="disabled" value="${region.direccion.kilometro}"></input>								
									<label for="kilometro">KILOMETRO</label>
								</div>								
								<div class="container_input padding-left">
									<input id="etapa" type="text" name="direccion.etapa" disabled="disabled" value="${region.direccion.etapa}"></input>									
									<label for="etapa">ETAPA</label>
								</div>																												
							</div>
							<div class="left">
								<div class="container_input padding-left">
									<input id="referencia" type="text" name="direccion.referencia" disabled="disabled" value="${region.direccion.referencia}"></input>									
									<label for="referencia">REFERENCIA</label>
								</div>		
								<div class="container_input padding-left">
									<input id="urbanizacion" type="text" name="direccion.urbanizacion" disabled="disabled" value="${region.direccion.urbanizacion}"></input>									
									<label for="urbanizacion">URBANIZACION</label>
								</div>	
								<div class="container_input padding-left">
									<input id="interior" type="text" name="direccion.interior" disabled="disabled" value="${region.direccion.interior}"></input>									
									<label for="interior">INTERIOR</label>
								</div>	
								<div class="container_input padding-left">
									<input id="departamento" type="text" name="direccion.departamento" disabled="disabled" value='${(nombreDepartamento != null)? nombreDepartamento : "NO ASIGNADO"}'></input>									
									<label for="departamento">DEPARTAMENTO</label>
								</div>	
								<div class="container_input padding-left">
									<input id="provincia" type="text" name="direccion.provincia" disabled="disabled" value='${(nombreProvincia != null)? nombreProvincia : "NO ASIGNADO"}'></input>									
									<label for="provincia">PROVINCIA</label>
								</div>	
								<div class="container_input padding-left">
									<input id="distrito" type="text" name="direccion.distrito" disabled="disabled" value='${(nombreDistrito != null)? nombreDistrito : "NO ASIGNADO"}'></input>									
									<label for="distrito">DISTRITO</label>
								</div>		
							</div>
							<div class="clear left">
								<button id="btnBusquedaRegion" class="button_1" type="button" title="Regresar a búsqueda Región">Regresar</button>
							</div>
						</section>
					</div>
				</article>
			
<!-- 			<div style="margin:auto; display:table;"> -->
<%-- 					<input id="id" name="id" type="hidden" value="${region.id}"/> --%>
<%-- 					<input id="idDireccion" name="direccion.id" type="hidden" value="${region.direccion.id}"/> --%>
<!-- 					<table> --><!-- 						
<!-- 			            <!-- 						
<!-- 						<!-- 						
<!-- 						
<!-- 						
<!-- 					
<!-- 						<tr class="oculto"> -->
<!-- 			                  <td> -->
<!-- 			                    <label> Ubigeo :</label> -->
<!-- 			                </td> -->
<!-- 			                <td> -->
<!-- 								<label>Departamento</label> -->
<%-- 								${(nombreDepartamento != null)? nombreDepartamento : "NO ASIGNADO"}																 --%>
<!-- 								&nbsp; -->
<!-- 								<label>Provincia</label> -->
<%-- 								${(nombreProvincia != null)? nombreProvincia : "NO ASIGNADO"}		 --%>
<!-- 								&nbsp; -->
<!-- 								<label>Distrito</label> -->
<%-- 								${(nombreDistrito != null)? nombreDistrito : "NO ASIGNADO"}										 --%>
<!-- 			                </td>                -->
<!-- 			            </tr> -->
<!-- 			            <tr> -->
<!-- 							<td><label>Activo : </label></td> -->
<!-- 							<td> -->
<!-- 								<div id="contenedorActivo">								 -->
<%-- 									<input id="chkActivo" disabled="disabled" name="activo" type="checkbox" ${region.activo == 'SI' ? 'checked' : ''}>								 --%>
<!-- 								</div> -->
<!-- 							</td> -->
<!-- 						</tr>  -->
<!-- 			            <tr> -->
<!-- 							<td colspan="2" style="text-align:center;">	 -->
<!-- 								<button id="btnBusquedaRegion" class="btnRegresar" type="button" title="Regresar a búsqueda Región"></button>						 -->
<!-- 							</td> -->
<!-- 						</tr>				 -->
<!-- 					</table> 					 -->
<!-- 				</div> -->
		</fieldset>
	</jsp:attribute>
</t:templateUnidadSupervisada>

