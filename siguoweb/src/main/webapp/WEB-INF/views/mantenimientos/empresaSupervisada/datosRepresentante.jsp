<%-- 
    Document   : busquedaES
    Created on : 31/01/2014, 09:24:31 AM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<form id="formNuevoRepresentanteEmpresaSupervisada">
	<div >		
		<input id="edit_drl_indexRepresentante" type="hidden"></input>
		<input id="view_drl_indexRepresentante" type="hidden"></input>
		<fieldset style="margin: 0 auto; width: 900px;" >
			<table style="margin: 0 auto" border="0">
				<tr class="horizontalTableSpacer">
	   				<td colspan="4"></td>
	   			</tr>
	   			<tr style="font-weight: bold; height: 40px;">
					<td colspan="4">
						<label class="tituloSeparador">Datos Representante</label>
						<hr />
					</td>
				</tr>
				<tr>
					<td>
						<label>Tipo Documento:</label>						
					</td>
					<td>
						<input id="new_drl_descripcionTipoDocumento" name="descripcionTipoIdentificacion" type="hidden"></input>
						<select id="new_drl_cmbTipoDocumento" name="codigoTipoIdentificacion">
							<option value="">--Seleccione--</option>
							<option value="1">DNI</option>
							<option value="2">RUC</option>
							<option value="3">CE</option>
						</select>				
					</td>
					<td>
						<label>Número Documento:</label>
					</td>
					<td>
						<input id="new_drl_txtNumeroDocumento" type="text" value="" name="representante.numeroIdentificacion">				
					</td>
				</tr>
				<tr>
					<td>
						<label>Apellido Paterno:</label>
					</td>
					<td colspan="2" class="celdaNombreLargo">
						<input id="new_drl_txtApellidoPaterno" type="text" value="" name="representante.apellidoPaterno" style="width:100%;">					
					</td>
					
				</tr>
				<tr>
					<td>
						<label>Apellido Materno :</label>
					</td>
					<td colspan="2" class="celdaNombreLargo">
						<input id="new_drl_txtApellidoMaterno" type="text" value="" name="representante.apellidoMaterno" style="width:100%;">
					</td>
				</tr>
				<tr>
					<td >
						<label>Nombres:</label>
					</td>
					<td colspan="2" class="celdaNombreLargo">
						<input id="new_drl_txtNombres" type="text" value="" name="representante.nombre" style="width:100%;">						
					</td>					
				</tr>
				<tr style="font-weight: bold; height: 40px;">
					<td colspan="4">
						<label class="tituloSeparador">Dirección</label>
						<hr />
					</td>
				</tr>
				<tr>
					<td>
						<label>Correo:</label>
					</td>
					<td>
						<input id="new_drl_txtCorreo" type="text" value="" name="representante.correo">
					</td>
					<td>
						<label>Teléfono:</label>
					</td>
					<td>
						<input id="new_drl_txtTelefono" type="text" value="" name="representante.telefono">
					</td>
				</tr>
				<tr>
					<td>
						<label>Cargo:</label>
					</td>
					<td>
						<input id="new_drl_txtCargo" type="text" value="" name="representante.cargo">
					</td>
					<td>
						<label>Nacionalidad:</label>
					</td>
					<td>
						<input id="new_drl_txtNacionalidad" type="text" value="" name="representante.nacionalidad">
					</td>
				</tr>
				<tr class="horizontalTableSpacer">
	   				<td colspan="4"></td>
	   			</tr>
			</table>			
		</fieldset>		
		<table style="margin: 0 auto" border="0">
			<tr class="horizontalTableSpacer">
   				<td></td>
   			</tr>
			<tr>
				<td>
					<button id="new_drl_btnAgregarRepresentante" type="button" title="Agregar nueva agencia" class="btnSimple" style="display: inline-block;">Agregar</button>
					<button id="new_drl_btnEditarRepresentante" type="button" title="Editar agencia" style="display: none;" class="btnSimple">Actualizar</button>
					<button id="new_drl_btnLimpiarRepresentante" type="button" title="Limpiar" class="btnSimple">Limpiar</button>
				</td>
			</tr>
			<tr class="horizontalTableSpacer">
   				<td></td>
   			</tr>
		</table>	
		<table style="margin: 0 auto">
			<tr>
				<td>
					<div id="new_drl_gridContenedor" ></div>
					<div id="new_drl_divContextMenu"></div>		
				</td>
			</tr>
			<tr class="horizontalTableSpacer">
   				<td></td>
   			</tr>
		</table>		
	</div>					   
</form>