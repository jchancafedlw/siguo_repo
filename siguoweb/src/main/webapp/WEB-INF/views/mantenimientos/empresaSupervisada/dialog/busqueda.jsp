<%-- 
    Document   : empresaSupervisada
    Created on : 30/10/2013, 12:52:12 PM
    Author     : jasparrin
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Empresa Bandera" scrollPanelTitle="Busqueda Empresa Supervisada">
	<jsp:attribute name="headArea">	
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/empresaSupervisada/dialog/busqueda.js" />' charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<fieldset>
    		<legend>Búsqueda</legend>    
    			<div>
    			<div id="notify"></div>				
				<table style="margin: 0 auto">
					
	    			<tr>
							<td colspan="6" align="center"><label>Natural :</label>
							    <input type="radio" name="test" id="natural" value="1">
							   
							    
							    <label>Juridico :</label>
                                <input type="radio" name="test" id="juridico" value="2">
								<!--select name="codigo" id="cmbNvoClienteTipoBus" class="combo"
								  style="width: 120px;">
								   <option value="">-SELECCIONE-</option>
									<c:forEach items="${listaTiposPersona}"  var="t">
										<option value="${t.idMaestroColumna}">${t.descripcion}</option>
									</c:forEach>
							   </select-->
							   
							   
							   <!--label>Tipo Documento :</label>
							   <select name="tipoIdentificacion" id="cmbNvoClienteTipoDoc" class="combo"
								style="width: 120px;">
									<option value="">-SELECCIONE-</option>
									<c:forEach items="${listaTiposIdentificacion}" var="t">
										<option value="${t.idMaestroColumna}">${t.codigo}</option>
									</c:forEach>
							   </select>
							   
							   <label>Numero Documento :</label>
							<input id="txtNvoClienteNumDoc" name="numeroIdentificacion" type="text"	style="width: 150px;" /-->
							
							</td>
							
							<td></td>
							<td></td>
							
							
						</tr>
						<tr class="pjuridico">
						   
							  <td colspan="4"><label>Tipo Documento :</label>
							    <select name="tipoIdentificacion" id="cmbNvoClienteTipoDoc" class="combo"
								style="width: 100px;">
									<option value="">-SELECCIONE-</option>
									<c:forEach items="${listaTiposIdentificacion}" var="t">
										<option value="${t.idMaestroColumna}">${t.codigo}</option>
									</c:forEach>
							        </select>
							   
							   <label>Numero Documento :</label>
							<input id="txtNvoClienteNumDoc" name="numeroIdentificacion" type="text"	style="width: 150px;" /></td>
						     
						</tr>
						
						
						<!--tr>
							<td><label>Tipo Documento :</label></td>
							<td>
								
								<select name="tipoIdentificacion" id="cmbNvoClienteTipoDoc" class="combo"
								style="width: 120px;">
									<option value="">-SELECCIONE-</option>
									<c:forEach items="${listaTiposIdentificacion}" var="t">
										<option value="${t.idMaestroColumna}">${t.codigo}</option>
									</c:forEach>
							   </select>
							</td>
							<td><label>Numero Documento :</label></td>
							<td><input id="txtNvoClienteNumDoc" name="numeroIdentificacion" type="text"	style="width: 150px;" /></td>
						</tr-->
						
						<tr class="pnatural" id="appApmNantural">
							<td><label>Ap Paterno :</label></td>
							<td><input id="txtNvoClientePaterno" name="apellidoPaterno" type="text" style="width: 390px;"/></td>
							<!--td><label>Ap Materno :</label></td>
							<td><input id="txtNvoClienteMaterno" name="apellidoMaterno" type="text" style="width: 150px;"/></td-->
						</tr>
						
						<tr class="pnatural" id="appApMaterno">
						     <td><label>Ap Materno :</label></td>
							<td><input id="txtNvoClienteMaterno" name="apellidoMaterno" type="text" style="width: 390px;"/></td>
						</tr>
						
						<tr class="pnatural" id="nomNantural">
							<td><label>Nombres :</label></td>
							<td colspan="3"><input id="txtNvoClienteNombres" name="nombre" type="text" style="width: 390px;"/></td>
						</tr>
						
						<tr class="pjuridica" id="razSocJuridico">
							<td><label>Razon Social :</label></td>
							<td colspan="3"><input id="txtNvoClienteRazSocial" name="razonSocial" type="text" style="width: 350px;" onkeypress="return solo_alfanumerico(event);"/></td>
						</tr>
						<tr class="pjuridica" id="nomComercialJuridico">
							<td><label>Nombre Comercial :</label></td>
							<td colspan="3"><input id="txtNvoClienteNomComercial" name="nombreComercial" type="text" style="width: 350px;"/></td>
						</tr>
	    			 
	    			<tr>
	    			  
						<td colspan="4" style="text-align:center">
							<button id="btnBuscarCliente" style="width: 120px;"> Buscar</button>
							<button id="btnSeleccionarCliente" style="width: 120px;"> Seleccionar</button>
							<button id="btnNuevoCliente" style="width: 120px;">Nuevo</button>
							<button id="btnCerrarDlgBusqCliente" style="width: 120px;">Cancelar</button>
						</td>
					</tr>		    				    				    		
 				    			 
	    		</table>
	    		</div>					    	
    	</fieldset>
    	<div id="gridContenedor"></div>	
    	    		
		<div id="poopupNuevoEmpresaSup" class="dialog">
		</div>

		
		
	
		
	</jsp:attribute>
</t:templateMantenimientos>
