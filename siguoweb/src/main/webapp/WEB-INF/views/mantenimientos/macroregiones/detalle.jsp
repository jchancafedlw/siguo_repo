<%-- 
    Document   : edit
    Created on : 31/10/2013, 04:49:23 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Ver Región" scrollPanelTitle="Ver Región">
	<jsp:attribute name="headArea"> 
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/regiones/detalle.js" />' charset="utf-8"></script>
		<style>
			.oculto{
				display: none;
			}
		</style>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<fieldset>
			<legend>Región</legend>
			<div style="margin:auto; display:table;">
					<input id="id" name="id" type="hidden" value="${region.id}"/>
					<input id="idDireccion" name="direccion.id" type="hidden" value="${region.direccion.id}"/>
					<table>
						<tr>
							<td><label>Nombre(*): </label></td>
							<td colspan="3">
								<input id="nombre" name="nombre" type="text" class="inputText" style="width:200px;" value="${region.nombre}" readonly="readonly"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>
			            <tr>
							<td><label>Jefe regional : </label></td>
							<td colspan="3">
								<input id="jefe" name="jefe" type="text" class="inputText" style="width:200px;" value="${region.jefe}" readonly="readonly"/>
							</td>	    								
							<td>&nbsp;										
							</td>
						</tr>		         
						<tr>
							<td><label>Correo contacto : </label></td>
							<td colspan="3">
								<input id="correoJefe" name="correoJefe" type="text" class="inputText" style="width:200px;" value="${region.correoJefe}" readonly="readonly"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>		         
			            <tr>
							<td><label>Teléfono contacto: </label></td>
							<td colspan="3">
								<input id="telefono" name="telefono" type="text" class="inputText" style="width:200px;" value="${region.telefono}" readonly="readonly"/>
							</td>	    				
							
							<td>&nbsp;
													
							</td>
						</tr>	
						<tr>
			                  <td>
			                    <label ><label> Dirección:</label></label>
			                </td>
			                <td>
			                      <input class="edicionUnidad" id="direccion" name="direccion.descripcion" type="text" style="width:400px;" value="${region.direccion.descripcion}" readonly="readonly"/>					  								
								  <button id="detalleDirRegion">Detalle Dirección</button>					  
			                </td>
			               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> # vía :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad" id="numeroVia" name="direccion.numeroVia" type="text" style="width:400px;" value="${region.direccion.numeroVia}" readonly="readonly"/>	
												  
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> # departamento :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad" id="numeroDepartamento" name="direccion.numeroDepartamento"  type="text" style="width:400px;" value="${region.direccion.numeroDepartamento}" readonly="readonly"/>	
														  
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Manzana :</label>
			                </td>
			                <td>
			                      <input  type="text" class="edicionUnidad" id="manzana" name="direccion.manzana" style="width:400px;" value="${region.direccion.manzana}" readonly="readonly" readonly="readonly"/>		
									
			                </td>               
			            </tr>			
						<tr class="oculto">
			                  <td>
			                    <label> Lote :</label>
			                </td>
			                <td>
			                      <input  class="edicionUnidad" type="text"  id="lote" name="direccion.lote" style="width:400px;" value="${region.direccion.lote}" readonly="readonly"/>	
										
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Kilometro :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad"  type="text"  id="kilometro" name="direccion.kilometro" style="width:400px;" value="${region.direccion.kilometro}" readonly="readonly"/>	
										
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Etapa :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad" type="text"  id="etapa" name="direccion.etapa" style="width:400px;" value="${region.direccion.etapa}" readonly="readonly"/>	
										
			                </td>               
			            </tr>
						<tr class="oculto"> 
			                  <td>
			                    <label> Referencia :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad"  type="text"  id="referencia" name="direccion.referencia" style="width:400px;" value="${region.direccion.referencia}" readonly="readonly"/>	
												  
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Urbanización :</label>
			                </td>
			                <td>
			                      <input class="edicionUnidad"  type="text"  id="urbanizacion" name="direccion.urbanizacion" style="width:400px;" value="${region.direccion.urbanizacion}" readonly="readonly"/>					  
								 
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Interior :</label>
			                </td>
			                <td>
			                      <input  type="text" class="edicionUnidad"  id="interior" name="direccion.interior" style="width:400px;" value="${region.direccion.interior}" readonly="readonly"/>	
									
			                </td>               
			            </tr>
						<tr class="oculto">
			                  <td>
			                    <label> Ubigeo :</label>
			                </td>
			                <td>
								<label>Departamento</label>
								${(nombreDepartamento != null)? nombreDepartamento : "NO ASIGNADO"}																
								&nbsp;
								<label>Provincia</label>
								${(nombreProvincia != null)? nombreProvincia : "NO ASIGNADO"}		
								&nbsp;
								<label>Distrito</label>
								${(nombreDistrito != null)? nombreDistrito : "NO ASIGNADO"}										
			                </td>               
			            </tr>
			            <tr>
							<td><label>Activo : </label></td>
							<td>
								<div id="contenedorActivo">								
									<input id="chkActivo" disabled="disabled" name="activo" type="checkbox" ${region.activo == 'SI' ? 'checked' : ''}>								
								</div>
							</td>
						</tr> 
			            <tr>
							<td colspan="2" style="text-align:center;">	
								<button id="btnBusquedaRegion" class="btnRegresar" type="button" title="Regresar a búsqueda Región"></button>						
							</td>
						</tr>				
					</table> 					
				</div>
		</fieldset>
	</jsp:attribute>
</t:templateMantenimientos>

