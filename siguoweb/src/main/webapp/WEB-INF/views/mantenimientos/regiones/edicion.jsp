<%-- 
    Document   : edit
    Created on : 04/11/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Editar Region" scrollPanelTitle="Editar Region">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/regiones/edicion.js" />' charset="utf-8"></script>
		<style>
			.oculto{
				display: none;
			}
		</style>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<div id="notify"></div>
		<fieldset>
			<legend>Región</legend>
			<form id="formRegion">
				<div style="margin:auto; display:table;">
					<input id="id" name="id" type="hidden" value="${region.id}"/>
					<input id="idDireccion" name="direccion.id" type="hidden" value="${region.direccion.id}"/>
					<table>
						<tr>
							<td><label>Nombre(*): </label></td>
							<td colspan="3">
								<input id="nombre" name="nombre" type="text" class="inputText" style="width:200px;" value="${region.nombre}"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>
			            <tr>
							<td><label>Jefe regional : </label></td>
							<td colspan="3">
								<input id="jefe" name="jefe" type="text" class="inputText" style="width:200px;" value="${region.jefe}"/>
							</td>	    								
							<td>&nbsp;										
							</td>
						</tr>		         
						<tr>
							<td><label>Correo contacto : </label></td>
							<td colspan="3">
								<input id="correoJefe" name="correoJefe" type="text" class="inputText" style="width:200px;" value="${region.correoJefe}"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>		         
			            <tr>
							<td><label>Teléfono contacto: </label></td>
							<td colspan="3">
								<input id="telefono" name="telefono" type="text" class="inputText" style="width:200px;" value="${region.telefono}"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>	
						<tr>
			                  <td>
			                    <label ><label> Dirección:</label></label>
			                </td>
			                <td>
			                      <input class="edicionUnidad" id="direccion" name="direccion.descripcion" type="text" style="width:400px;" value="${region.direccion.descripcion}"/>					  								
								  <button id="detalleDirRegion">Detalle Dirección</button>					  
			                </td>
			               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> # vía :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad" id="numeroVia" name="direccion.numeroVia" type="text" style="width:400px;" value="${region.direccion.numeroVia}"/>	
												  
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> # departamento :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad" id="numeroDepartamento" name="direccion.numeroDepartamento"  type="text" style="width:400px;" value="${region.direccion.numeroDepartamento}"/>	
														  
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Manzana :</label>
			                </td>
			                <td>
			                      <input  type="text" class="edicionUnidad" id="manzana" name="direccion.manzana" style="width:400px;" value="${region.direccion.manzana}"/>		
									
			                </td>               
			            </tr>			
						<tr class="oculto">
			                  <td>
			                    <label> Lote :</label>
			                </td>
			                <td>
			                      <input  class="edicionUnidad" type="text"  id="lote" name="direccion.lote" style="width:400px;" value="${region.direccion.lote}"/>	
										
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Kilometro :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad"  type="text"  id="kilometro" name="direccion.kilometro" style="width:400px;" value="${region.direccion.kilometro}"/>	
										
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Etapa :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad" type="text"  id="etapa" name="direccion.etapa" style="width:400px;" value="${region.direccion.etapa}"/>	
										
			                </td>               
			            </tr>
						<tr class="oculto"> 
			                  <td>
			                    <label> Referencia :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad"  type="text"  id="referencia" name="direccion.referencia" style="width:400px;" value="${region.direccion.referencia}"/>	
												  
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Urbanización :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad"  type="text"  id="urbanizacion" name="direccion.urbanizacion" style="width:400px;" value="${region.direccion.urbanizacion}"/>					  
								 
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Interior :</label>
			                </td>
			                <td>
			                      <input  type="text" class="edicionUnidad"  id="interior" name="direccion.interior" style="width:400px;" value="${region.direccion.interior}"/>	
									
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Ubigeo :</label>
			                </td>
			                <td>
								<label>Departamento</label>
								
								<select	id="cmbDepartamentos" name="direccion.idDepartamento" class="ui-state-default" value="${region.direccion.idDepartamento}">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDepartamentos}" var="dep">
										<option value="${dep.codigoDepartamento}" ${region.direccion.idDepartamento==dep.codigoDepartamento? "selected='selected'" : ""}>${dep.descripcion}</option>
									</c:forEach>
								</select>
								
								<label>Provincia</label>
								<select style="width: 200px" id="cmbProvincias" name="direccion.idProvincia" class="ui-state-default" value="${region.direccion.idProvincia}">
									<option value="">--Seleccione--</option>	
									<c:forEach items="${listaProvincias}" var="pro">
										<option value="${pro.codigoProvincia}" ${region.direccion.idProvincia==pro.codigoProvincia? "selected='selected'" : ""}>${pro.descripcion}</option>
									</c:forEach>													
								</select>
								
								<label>Distrito</label>
								<select  style="width: 200px" id="cmbDistritos" name="direccion.idDistrito" class="ui-state-default" value="${region.direccion.idDistrito}">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDistritos}" var="dis">
										<option value="${dis.codigoDistrito}" ${region.direccion.idDistrito==dis.codigoDistrito? "selected='selected'" : ""}>${dis.descripcion}</option>
									</c:forEach>													
								</select>									
			                </td>               
			            </tr>			            	
						<tr>
							<td><label>Activo : </label></td>
							<td>
								<input id="chkActivo" name="activo" type="checkbox" ${region.activo == 'SI' ? 'checked' : ''}>								
							</td>
						</tr>	
						<tr>
							<td colspan="2" style="text-align:center;">							
								<button id="btnEditarRegion" class="btnGuardar" type="button" title="Editar Región"></button>
								<button id="btnBusquedaRegion" class="btnRegresar" type="button" title="Regresar a búsqueda Región"></button>
<!-- 								<button id="noSirve">click</button> -->
<!-- 								<button id="btnCrearUnidadMedida" type="button" title="Regresar a búsqueda"></button> -->
							</td>
						</tr>		
					</table> 
					<div id="obligatorio">(*) Campos obligatorios</div>
				</div>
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
</t:templateMantenimientos>
