<%-- 
    Document   : busquedaES
    Created on : 31/01/2014, 09:24:31 AM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<form id="formNuevaDireccionEmpresaSupervisada">
	<div >
		<table style="margin: 0 auto" border="0" >
			<tr>				
				<td>
					<label>Tipo Dirección: </label> 
					<input id="new_dd_descripcionTipoDireccion" name="descripcionTipoDireccion" type="hidden"></input>
					<select id="new_dd_cmbTipoAgencia" name="codigoTipoDireccion">
						<option value="">--Seleccione--</option>
						<option value="1">Fiscal</option>
						<option value="2">Comercial</option>
					</select>
				</td>
			</tr>
		</table>		
		<input id="edit_dd_indexDireccion" type="hidden"></input>
		<input id="view_dd_indexDireccion" type="hidden"></input>
		<fieldset style="margin: 0 auto; width: 900px;" >
			<table style="margin: 0 auto" border="0">
				<tr style="font-weight: bold; height: 40px;">
					<td colspan="6">
						<label class="tituloSeparador">Ubicación</label>
						<hr />
					</td>
				</tr>
				<tr>
					<td >
						<label >Departamento : </label>
					</td>
					<td>
						<input id="new_dd_departamento" name="nombreDepartamento" type="hidden"></input>
						<select id="new_dd_cmbDepartamentos" name="idDepartamento">
							<option value="">--Seleccione--</option>
							<option value="15">Lima</option>
						</select>
					</td>
					<td >
						<label>Provincia : </label>
					</td>
					<td >
						<input id="new_dd_provincia" name="nombreProvincia" type="hidden"></input>
						<select id="new_dd_cmbProvincias" name="idProvincia">
							<option value="">--Seleccione--</option>
							<option value="15">Lima</option>
						</select>
					</td>
					<td >
						<label>Distrito : </label>
					</td>
					<td >
						<input id="new_dd_distrito" name="nombreDistrito" type="hidden"></input>
						<select id="new_dd_cmbDistritos" name="idDistrito">
							<option value="">--Seleccione--</option>
							<option value="15">Lima</option>
							<option value="16">Magdalena</option>
						</select>
					</td>
				</tr>
				<tr style="font-weight: bold; height: 40px;">
					<td colspan="6">
						<label class="tituloSeparador">Dirección</label>
						<hr />
					</td>
				</tr>
				<tr>
					<td >
						<label>Tipo Vía : </label>
					</td>
					<td>			
						<input id="new_dd_tipoVia" name="descripcionTipoVia" type="hidden"></input>			
						<select id="new_dd_cmbTipoVia" name="tipoVia">
							<option value="">--Seleccione--</option>
							<option value="1">Tipo Via 1</option>
							<option value="2">tipo Via 2</option>
						</select>
					</td>
					<td colspan="2" class="celdaNombreLargo">
						<input id="new_dd_txtDescripcionVia" name="nombreVia" type="text" style="width: 100%;"></input>
					</td>
					<td >
						<label>Número : </label>
					</td>
					<td>
						<input id="new_dd_txtNumeroVia" name="numeroVia" type="text" style="width: 61px;"></input>
					</td>
				</tr>
				<tr>
					<td >
						<label>Interior : </label>
					</td>
					<td>
						<input id="new_dd_txtInterior" name="interior" type="text" style="width: 61px;"></input>
					</td>
					<td >
						<label>Manzana : </label>
					</td>
					<td>
						<input id="new_dd_txtManzana" name="manzana" type="text" style="width: 61px;"></input>
					</td>
					<td >
						<label>Lote : </label>
					</td>
					<td>
						<input id="new_dd_txtLote" name="lote" type="text" style="width: 61px;"></input>
					</td>
				</tr>
				<tr>
					<td >
						<label>Kilómetro: </label>
					</td>
					<td>
						<input id="new_dd_txtKilometro" name="kilometro" type="text" style="width: 61px;"></input>
					<td >
						<label>Block-Chalet: </label>
					</td>
					<td>
						<input id="new_dd_txtBlockChalet" name="blockChalet" type="text" style="width: 61px;"></input>
					</td>
					<td >
						<label>Etapa: </label>
					</td>
					<td>
						<input id="new_dd_txtEtapa" name="etapa" type="text" style="width: 61px;"></input>
					</td>
				</tr>
				<tr>
					<td >
						<label>Urbanización </label>
					</td>
					<td colspan="5" class="celdaNombreLargo">
						<input id="new_dd_txtUrbanizacion" name="urbanizacion" type="text" style="width: 100%;" ></input>
					</td>
				</tr>
				<tr>
					<td >
						<label>Referencia: </label>
					</td>
					<td colspan="5" class="celdaNombreLargo">
						<input id="new_dd_txtReferencia" name="referencia" type="text" style="width: 100%;" ></input>
					</td>
				</tr>
				<tr>
					<td>
						<label>Dirección Completa: </label>
					</td>
					<td colspan="5" class="celdaNombreLargo">
						<input id="new_dd_txtDireccionCompleta" name="direccionCompleta" type="text" style="width: 100%;" ></input>
					</td>
				</tr>
				<tr style="font-weight: bold; height: 40px;">
					<td colspan="6">
						<label class="tituloSeparador">Telefonos</label>
						<hr />
					</td>
				</tr>				
				<tr>
					<td>
						<label>Teléfono Agencia: </label>
					</td>
					<td>
						<input id="new_dd_txtTelefonoAgencia" type="text"></input>
					</td>					
					<td>
						<label>Fax Agencia: </label>
					</td>
					<td>
						<input id="new_dd_txtFaxAgencia" type="text"></input>
					</td>
				</tr>
				<tr class="horizontalTableSpacer">
	   				<td colspan="6"></td>
	   			</tr>
			</table>			
		</fieldset>		
		<table style="margin: 0 auto" border="0">
			<tr class="horizontalTableSpacer">
   				<td></td>
   			</tr>
			<tr>
				<td>
					<button id="new_dd_btnAgregarDireccion" type="button" title="Agregar nueva agencia" class="btnSimple" style="display: inline-block;">Agregar</button>
					<button id="new_dd_btnEditarAgencia" type="button" title="Editar agencia" style="display: none;" class="btnSimple">Actualizar</button>
					<button id="new_dd_btnLimpiarAgencia" type="button" title="Limpiar" class="btnSimple">Limpiar</button>
				</td>
			</tr>
			<tr class="horizontalTableSpacer">
   				<td></td>
   			</tr>
		</table>	
		<table style="margin: 0 auto">
			<tr>
				<td>
					<div id="new_dd_gridContenedor" ></div>
					<div id="new_dd_divContextMenu"></div>		
				</td>
			</tr>
			<tr class="horizontalTableSpacer">
   				<td></td>
   			</tr>
		</table>		
	</div>					   
</form>