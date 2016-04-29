<%-- 
    Document   : empresaSupervisada
    Created on : 30/10/2013, 12:52:12 PM
    Author     : jasparrin
--%>

<%@ include file="/common/taglibs.jsp"%>
  <html>
	<head>
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/empresaSupervisada/dialog/creacion.js" />' charset="utf-8"></script>
    </head>

	<form id="formEmpresaSupervisada">
	      
    	<div id="accordionNuevoCliente">  
			    
			    
			    <h3>Datos Cliente</h3>
			  	<div>
			  		<table style="width:100%;">
						<tr>
							<td><label>Tipo Persona (*):</label></td>
							<td>
								<select name="codigo" id="cmbNvoClienteTipos" class="combo"
								  style="width: 120px;">
									<c:forEach items="${listaTiposPersona}"  var="t">
										<option value="${t.codigo}">${t.descripcion}</option>
									</c:forEach>
							   </select>
							</td>
							<td></td>
							<td></td>
						</tr>
						<tr>
							<td><label>Tipo Documento(*):</label></td>
							<td>
								
								<select name="tipoIdentificacion" id="cmbNvoClienteTipoDocCreate" class="combo"
								style="width: 120px;">
									<option value="">-SELECCIONE-</option>
									<c:forEach items="${listaTiposIdentificacion}" var="t">
										<option value="${t.idMaestroColumna}">${t.codigo}</option>
									</c:forEach>
							   </select>
							</td>
							<td><label>Numero Documento (*):</label></td>
							<td><input id="txtNvoClienteNumDocCreate" name="numeroIdentificacion" type="text"	style="width: 150px;" /></td>
						</tr>
						<tr class="pjuridica" id="razSocJuridico1">
							<td><label>Razon Social (*):</label></td>
							<td colspan="3"><input id="txtNvoClienteRazSocialCreate" name="razonSocial" type="text" style="width: 350px;" onkeypress="return solo_alfanumerico(event);"/></td>
						</tr>
						<tr class="pjuridica" id="nomComercialJuridico1">
							<td><label>Nombre Comercial :</label></td>
							<td colspan="3"><input id="txtNvoClienteNomComercial" name="nombreComercial" type="text" style="width: 350px;"/></td>
						</tr>
						<tr class="pnatural" id="appApmNantural1">
							<td><label>Ap Paterno (*):</label></td>
							<td><input id="txtNvoClientePaternoCreate" name="apellidoPaterno" type="text" style="width: 150px;"/></td>
							<td><label>Ap Materno (*):</label></td>
							<td><input id="txtNvoClienteMaternoCreate" name="apellidoMaterno" type="text" style="width: 150px;"/></td>
						</tr>
						<tr class="pnatural" id="nomNantural1">
							<td><label>Nombres (*):</label></td>
							<td colspan="3"><input id="txtNvoClienteNombresCreate" name="nombre" type="text" style="width: 350px;"/></td>
						</tr>
					</table>
			  	</div>
			  	 
			    
			    
			    <h3>Datos Dirección</h3>
			  	<div>
			  		<table style="width:100%;">
			  			<tr>
			  				<td><label>Departamento (*):</label></td>
			  				<td>
								<select	id="cmbDepartamentos" name="idDepartamento" style="width:150px;" class="ui-state-default">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDepartamentos}" var="dep">
										<option value="${dep.codigoDepartamento}">${dep.descripcion}</option>
									</c:forEach>
								</select>
			  				</td>
			  				<td><label>Provincia (*):</label></td>
			  				<td>
								<select	id="cmbProvincias" name="idProvincia" style="width:150px;" class="ui-state-default">
									<option value="">--Seleccione--</option>
								</select>
			  				</td>
			  			</tr>
			  			<tr>
			  				<td><label>Distrito (*):</label></td>
			  				<td>
			  					
								<select	id="cmbDistritos" name="idDistrito" style="width:150px;" class="ui-state-default">
									<option value="">--Seleccione--</option>
								</select>
			  				</td>
			  				<td></td>
			  				<td></td>
			  			</tr>
			  			<tr>
			  				<td><label>Tipo Via (*):</label></td>
			  				<td>
							 <select name="tipoVia" id="cmbTipoVia"
								style="width: 150px;" class="ui-state-default">
									<option value="">-SELECCIONE-</option>
									<c:forEach items="${listaTiposVia}" var="tv">
										<option value="${tv.idMaestroColumna}">${tv.descripcion}</option>
								    </c:forEach>
							  </select>
							
			  				</td>
			  				<td><label>Nombre Via (*):</label></td>
			  				<td><input id="txtNvoClienteNombreVia" name="nombreVia" type="text" style="width: 200px;"/></td>
			  			</tr>
			  			<tr>
			  				<td><label>Numero Via :</label></td>
			  				<td><input id="txtNvoClienteNumeroVia" name="numeroVia" type="text" style="width: 80px;" /></td>
			  				<td><label>Numero Dpto :</label></td>
			  				<td><input id="txtNvoClienteNumeroDpto" name="numeroDepartamento" type="text" style="width: 80px;" /></td>
			  			</tr>
			  			<tr>
			  				<td><label>Interior :</label></td>
			  				<td><input id="txtNvoClienteInterior" name="interior" type="text" style="width: 80px;"/></td>
			  				<td><label>Block :</label></td>
			  				<td><input id="txtNvoClienteBlock" name="blockChalet" type="text" style="width: 80px;"/></td>
			  			</tr>
			  			<tr>
			  				<td><label>Manzana :</label></td>
			  				<td><input id="txtNvoClienteManzana" name="manzana" type="text" style="width: 80px;"/></td>
			  				<td><label>Lote :</label></td>
			  				<td><input id="txtNvoClienteLote" name="lote" type="text" style="width: 80px;" /></td>
			  			</tr>
			  			<tr>
			  				<td><label>Kilometro :</label></td>
			  				<td><input id="txtNvoClienteKilometro" name="kilometro" type="text" style="width: 80px;" /></td>
			  				<td><label>Etapa :</label></td>
			  				<td><input id="txtNvoClienteEtapa" type="text" style="width: 80px;"/></td>
			  			</tr>
			  			<tr>
			  				<td><label>Referencia :</label></td>
			  				<td colspan="3">
			  					<textarea id="txtNvoClienteReferencia" name="referencia" rows="3" style="width:480px;"></textarea>
			  				</td>
			  			</tr>
			  		</table>
			  	</div>
			  	
			  	<div id="obligatorio">(*) Campos obligatorios</div>
		  	<br>
			  	 
		</div>  
	</form>				  

    	<!-- div id="dialogNuevoCliente" style="display:none">
		  	
		</div-->	
    		 
  
</html> 

	
		

