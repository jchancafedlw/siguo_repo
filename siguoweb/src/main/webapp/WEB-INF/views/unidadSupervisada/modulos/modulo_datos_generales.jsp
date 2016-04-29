<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>

<div>
	<table>
		<tr>
			<td style="width: 120px;"><span
				style="color: #2e6e9e; font-weight: bold;">Empresa Bandera:</span></td>
			<td colspan="3"><select id="cboEmpresasBandera" class="comboBox"
				name="idEmpresa">
					<option value="">Seleccione</option>
					<option value="1">Empresa Bandera 1</option>
					<option value="2">Empresa Bandera 2</option>
					<option value="3">Empresa Bandera 3</option>
					<option value="4">Empresa Bandera 4</option>
			</select></td>
		</tr>
		<tr>
			<td colspan="4"><span style="color: #2e6e9e; font-weight: bold;">Datos
					Generales</span></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Código
					Osinerg:</span></td>
			<td colspan="3"><input id="txtCodigoOsinerg" type="text"
				class="inputText" style="width: 200px;" name="codigoOsinerg"
				value="${uniope.codigoOsinerg}" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Razón
					Social:</span></td>
			<td colspan="3"><input id="txtRazonSocial" type="text"
				class="inputText" style="width: 200px;" name="razonSocial"
				value="${uniope.nombreComercial}" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Rubro:</span></td>
			<td colspan="3"><select id="cboRubros" class="comboBox">
					<option value="">Seleccione</option>
					<option value="1">Rubro 1</option>
					<option value="2">Rubro 2</option>
					<option value="3">Rubro 3</option>
					<option value="4">Rubro 4</option>
			</select></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Nro
					de Expediente:</span></td>
			<td colspan="3"><input id="txtNumeroExpediente" type="text"
				class="inputText" style="width: 200px;" name="nroExpediente"
				value="1004452" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Fecha
					de Expediente:</span></td>
			<td colspan="3"><input class="calendar inputText"
				value="09/10/2013" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Tipo
					de Unidad:</span></td>
			<td colspan="3"><select id="cboTiposUnidad" class="comboBox">
					<option value="">Seleccione</option>
					<option value="1">Unidad Operativa</option>
					<option value="2">Unidad Operativa 2</option>
					<option value="3">Unidad Operativa 3</option>
					<option value="4">Unidad Operativa 4</option>
			</select></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Tipo
					de Zona:</span></td>
			<td colspan="3"><select id="cboTiposZona" class="comboBox">
					<option value="">Seleccione</option>
					<option value="1" selected="selected">Urbanización</option>
					<option value="2">Residencial</option>
					<option value="3">Unidad Vecinal</option>
					<option value="4">-</option>
			</select></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Nombre
					de la Zona:</span></td>
			<td colspan="3"><input id="txtNombreZona" type="text"
				class="inputText" style="width: 200px;" value="Los Granados" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Tipo
					de Vía:</span></td>
			<td colspan="3"><select id="cboTiposVia" class="comboBox">
					<option value="">Seleccione</option>
					<option value="1">Avenida</option>
					<option value="2">Calle</option>
					<option value="3" selected="selected">Jiron</option>
					<option value="4">Prolongación</option>
			</select></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Dirección:</span></td>
			<td colspan="3"><input id="txtDirección" type="text"
				class="inputText" style="width: 400px;" name="direccion"
				value="${uniope.direccion}" /></td>
		</tr>
		<tr>
			<td></td>
			<td><span style="color: #2e6e9e; font-weight: bold;">Departamento:</span></td>
			<td><span style="color: #2e6e9e; font-weight: bold;">Provincia:</span></td>
			<td><span style="color: #2e6e9e; font-weight: bold;">Distrito:</span></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Ubigeo:</span></td>
			<td><select id="cboDepartamentos" class="comboBox">
					<option value="">Seleccione</option>
					<option value="1" selected="selected">Lima</option>
					<option value="2">Arequipa</option>
					<option value="3">Trujillo</option>
					<option value="4">Cuzco</option>
					<option value="5">Madre de Dios</option>
			</select></td>
			<td><select id="cboProvincias" class="comboBox">
					<option value="">Seleccione</option>
					<option value="1" selected="selected">Lima</option>
					<option value="2">Chancay</option>
					<option value="3">Yauyos</option>
					<option value="4">Huarochiri</option>
			</select></td>
			<td><select id="cboDistritos" class="comboBox">
					<option value="">Seleccione</option>
					<option value="1" selected="selected">Santiago de Surco</option>
					<option value="2">San Isidro</option>
					<option value="3">San Borja</option>
					<option value="4">La Victoria</option>
			</select></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">UTM
					1:</span></td>
			<td><input id="txtUtm1" type="text" class="inputText"
				style="width: 100px;" /></td>
			<td><span style="color: #2e6e9e; font-weight: bold;">UTM
					2:</span></td>
			<td><input id="txtUtm2" type="text" class="inputText"
				style="width: 100px;" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">UTM
					3:</span></td>
			<td><input id="txtUtm3" type="text" class="inputText"
				style="width: 100px;" /></td>
			<td><span style="color: #2e6e9e; font-weight: bold;">UTM
					4:</span></td>
			<td><input id="txtUtm4" type="text" class="inputText"
				style="width: 100px;" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Telefono:</span></td>
			<td><input id="txtTelefono" type="text" class="inputText"
				style="width: 100px;" value="${uniope.telefono}" /></td>
			<td><span style="color: #2e6e9e; font-weight: bold;">Fax:</span></td>
			<td><input id="txtFax" type="text" class="inputText"
				style="width: 100px;" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">E-Mail:</span></td>
			<td colspan="3"><input id="txtEmail" type="text"
				class="inputText" style="width: 200px;" value="${uniope.email}" /></td>
		</tr>
	</table>
</div>

</html>