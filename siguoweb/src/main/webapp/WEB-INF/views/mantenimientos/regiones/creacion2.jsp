<%-- 
    Document   : edit
    Created on : 04/11/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateUnidadSupervisada pageTitle="Crear Region" scrollPanelTitle="Crear Region">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/regiones/creacion2.js" />' charset="utf-8"></script>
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
		<div id="notify"></div>				
		<fieldset>
			<legend>Región</legend>
			<form id="formRegion">				
				<article>
	    			<div class="container">
	    				<br />
	    				<section id="filtros" class="overflow">    														
							<div class="left">
								<div class="container_input padding-left">
									<input id="nombre" type="text" name="nombre"  ></input>									
									<label for="nombre">NOMBRE</label>
								</div>	
								<div class="container_input padding-left">
									<input id="correoJefe" type="text" name="correoJefe"  ></input>									
									<label for="correoJefe">CORREO CONTACTO</label>
								</div>	
								<div class="container_input padding-left">
									<input id="direccion" type="text" name="direccion.descripcion"  ></input>									
									<label for="direccion">DIRECCION</label>
								</div>																					
							</div>
							<div class="left">
								<div class="container_input padding-left">
									<input id="jefe" type="text" name="jefe"   ></input>									
									<label for="jefe">JEFE REGIONAL</label>
								</div>
								<div class="container_input padding-left">
									<input id="telefono" type="text" name="telefono" ></input>									
									<label for="telefono">TELEFONO CONTACTO</label>
								</div>		
<!-- 								<div class="container_input padding-left"> -->
<!-- 									<input id="activo" type="checkbox" name="activo"   ></input>									 -->
<!-- 									<label class="checkbox" for="activo">ACTIVO</label> -->
<!-- 								</div>						 -->
								<div class="container_input padding-left">
									<input id="referencia" type="text" name="direccion.referencia" ></input>									
									<label for="referencia">REFERENCIA</label>
								</div>
							</div>	
							<div class="left clear">																							
								<div class="container_input padding-left">
									<input id="numeroVia" type="text" name="direccion.numeroVia"  ></input>									
									<label for="numeroVia"># VIA</label>
								</div>	
								<div class="container_input padding-left">
									<input id="numeroDepartamento" type="text" name="direccion.numeroDepartamento"  ></input>									
									<label for="numeroDepartamento"># DEPARTAMENTO</label>
								</div>	
								<div class="container_input padding-left">
									<input id="manzana" type="text" name="direccion.manzana" ></input>									
									<label for="manzana">MANZANA</label>
								</div>		
								<div class="container_input padding-left">
									<input id="lote" type="text" name="direccion.lote" ></input>									
									<label for="lote">LOTE</label>
								</div>	
								<div class="container_input padding-left">
									<input id="kilometro" type="text" name="direccion.kilometro" ></input>								
									<label for="kilometro">KILOMETRO</label>
								</div>								
								<div class="container_input padding-left">
									<input id="etapa" type="text" name="direccion.etapa"  ></input>									
									<label for="etapa">ETAPA</label>
								</div>																												
							</div>
							<div class="left">									
								<div class="container_input padding-left">
									<input id="urbanizacion" type="text" name="direccion.urbanizacion" ></input>									
									<label for="urbanizacion">URBANIZACION</label>
								</div>	
								<div class="container_input padding-left">
									<input id="interior" type="text" name="direccion.interior"  ></input>									
									<label for="interior">INTERIOR</label>
								</div>	
								<div class="container_input padding-left">
									<select	id="cmbDepartamentos" name="direccion.idDepartamento" >
										<option value="">--Seleccione--</option>
										<c:forEach items="${listaDepartamentos}" var="dep">
											<option value="${dep.codigoDepartamento}">${dep.descripcion}</option>
										</c:forEach>
									</select>																		
									<label for="departamento">DEPARTAMENTO</label>
								</div>	
								<div class="container_input padding-left">
									<select id="cmbProvincias" name="direccion.idProvincia" value="${region.direccion.idProvincia}">
										<option value="">--Seleccione--</option>																							
									</select>									
									<label for="provincia">PROVINCIA</label>
								</div>	
								<div class="container_input padding-left">
									<select id="cmbDistritos" name="direccion.idDistrito" value="${region.direccion.idDistrito}">
										<option value="">--Seleccione--</option>																						
									</select>									
									<label for="distrito">DISTRITO</label>
								</div>		
							</div>
							<div class="clear left">
								<button id="btnCrearRegion" class="button_1" type="button" title="Crear Región">Guardar</button>
								<button id="btnNosirve" class="button_1" type="button" title="Crear Región">Nosirve</button>								
							</div>
						</section>
					</div>
				</article>
				
			</form>
		</fieldset>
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
</t:templateUnidadSupervisada>
	
		