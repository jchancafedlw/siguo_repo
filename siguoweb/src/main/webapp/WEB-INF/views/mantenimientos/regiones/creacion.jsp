<%@ include file="/common/taglibs.jsp"%>
<div id="siguoRegCreate_create_block">		
	<fieldset>
		<legend>Región</legend>
		<form id="siguoRegCreate_form">
			<div style="margin:auto; display:table;">
				<table>
					<tr>
						<td><label>Nombre(*): </label></td>
						<td colspan="3">
							<input id="siguoRegCreate_nombre" name="nombre" type="text" class="inputText" style="width:200px;"/>
						</td>	    				
						
						<td>&nbsp;
												
						</td>
					</tr>
		            <tr>
						<td><label>Jefe regional : </label></td>
						<td colspan="3">
							<input id="siguoRegCreate_jefe" name="jefe" type="text" class="inputText" style="width:200px;"/>
						</td>	    								
						<td>&nbsp;										
						</td>
					</tr>		         
					<tr>
						<td><label>Correo contacto : </label></td>
						<td colspan="3">
							<input id="siguoRegCreate_correoJefe" name="correoJefe" type="text" class="inputText" style="width:200px;"/>
						</td>	    				
						
						<td>&nbsp;
												
						</td>
					</tr>		         
		            <tr>
						<td><label>Teléfono contacto: </label></td>
						<td colspan="3">
							<input id="siguoRegCreate_telefono" name="telefono" type="text" class="inputText" style="width:200px;"/>
						</td>	    				
						
						<td>&nbsp;
												
						</td>
					</tr>	
					<tr>
		                  <td>
		                    <label ><label> Dirección:</label></label>
		                </td>
		                <td>
		                      <input class="edicionUnidad" id="siguoRegCreate_direccion" name="direccion.descripcion" type="text" style="width:400px;"/>					  								
							  <button id="siguoRegCreate_siguoRegCreate_detalleDirRegion">Detalle Dirección</button>					  
		                </td>
		               
		            </tr>
					<tr class="oculto">
		                  <td>
		                    <label> # vía :</label>
		                </td>
		                <td>
		                      <input class="edicionUnidad" id="siguoRegCreate_numeroVia" name="direccion.numeroVia" type="text" style="width:400px;"/>	
											  
		                </td>               
		            </tr>
					<tr class="oculto">
		                  <td>
		                    <label> # departamento :</label>
		                </td>
		                <td>
		                      <input class="siguoRegCreate_edicionUnidad" id="siguoRegCreate_numeroDepartamento" name="direccion.numeroDepartamento"  type="text" style="width:400px;"/>	
													  
		                </td>               
		            </tr>
					<tr class="oculto">
		                  <td>
		                    <label> Manzana :</label>
		                </td>
		                <td>
		                      <input  type="text" class="edicionUnidad" id="siguoRegCreate_manzana" name="direccion.manzana" style="width:400px;"/>		
								
		                </td>               
		            </tr>			
					<tr class="oculto">
		                  <td>
		                    <label> Lote :</label>
		                </td>
		                <td>
		                      <input  class="edicionUnidad" type="text"  id="siguoRegCreate_lote" name="direccion.lote" style="width:400px;"/>	
									
		                </td>               
		            </tr>
					<tr class="oculto">
		                  <td>
		                    <label> Kilometro :</label>
		                </td>
		                <td>
		                      <input class="edicionUnidad"  type="text"  id="siguoRegCreate_kilometro" name="direccion.kilometro" style="width:400px;"/>	
									
		                </td>               
		            </tr>
					<tr class="oculto">
		                  <td>
		                    <label> Etapa :</label>
		                </td>
		                <td>
		                      <input class="edicionUnidad" type="text"  id="siguoRegCreate_etapa" name="direccion.etapa" style="width:400px;"/>	
									
		                </td>               
		            </tr>
					<tr class="oculto"> 
		                  <td>
		                    <label> Referencia :</label>
		                </td>
		                <td>
		                      <input class="edicionUnidad"  type="text"  id="siguoRegCreate_referencia" name="direccion.referencia" style="width:400px;"/>	
											  
		                </td>               
		            </tr>
					<tr class="oculto">
		                  <td>
		                    <label> Urbanización :</label>
		                </td>
		                <td>
		                      <input class="edicionUnidad"  type="text"  id="siguoRegCreate_urbanizacion" name="direccion.urbanizacion" style="width:400px;"/>					  
							 
		                </td>               
		            </tr>
					<tr class="oculto">
		                  <td>
		                    <label> Interior :</label>
		                </td>
		                <td>
		                      <input  type="text" class="edicionUnidad"  id="siguoRegCreate_interior" name="direccion.interior" style="width:400px;"/>	
								
		                </td>               
		            </tr>
					<tr class="oculto">
		                  <td>
		                    <label> Ubigeo :</label>
		                </td>
		                <td>
							<label>Departamento</label>
							
							<select	id="siguoRegCreate_cmbDepartamentos" name="direccion.idDepartamento" class="ui-state-default">
								<option value="">--Seleccione--</option>
								<c:forEach items="${listaDepartamentos}" var="dep">
									<option value="${dep.codigoDepartamento}">${dep.descripcion}</option>
								</c:forEach>
							</select>
							
							<label>Provincia</label>
							<select style="width: 200px" id="siguoRegCreate_cmbProvincias" name="direccion.idProvincia" class="ui-state-default">
								<option value="">--Seleccione--</option>														
							</select>
							
							<label>Distrito</label>
							<select  style="width: 200px" id="siguoRegCreate_cmbDistritos" name="direccion.idDistrito" class="ui-state-default">
								<option value="">--Seleccione--</option>													
							</select>									
		                </td>               
		            </tr>
		            <tr>
						<td colspan="2" style="text-align:center;">							
							<button id="siguoRegCreate_btnCrearRegion" class="btnGuardar" type="button" title="Crear Región"></button>
							<button id="siguoRegCreate_btnCrearRegion_cerrar" class="btnCancelar" type="button" title="Salir">salir</button>
						</td>
					</tr>				
				</table> 
				<div id="siguoRegCreate_obligatorio">(*) Campos obligatorios</div>
			</div>
		</form>
	</fieldset>
	<div id="siguoRegCreate_dialogConfirmacion" title="Confirmación" style="display: none;" class="dialog">
	    <p> 
	    	<span class="ui-icon ui-icon-alert" id="siguoRegCreate_icon"></span>
			<label id="siguoRegCreate_mensaje"></label>
		</p>
		<div id="siguoRegCreate_botones">
			<button id="siguoRegCreate_btnConfirmacionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
          	<button id="siguoRegCreate_btnConfirmacionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>            	
        </div>
	</div>	
</div>	
		