<%-- 
    Document   : modulo_datos_representante
    Created on : 11/10/2013, 12:59:37 PM
    Author     : pmoralesg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<div>  
    <div id="tabCliente">  
    <ul>  
        <li><a href="#tab1">Datos de le empresa</a></li>  
        <li><a href="#tab2">Representante Legal</a></li>  
        <li><a href="#tab3">Direcciones</a></li>  
    </ul>  
    <div>  
        <div id="tab1">  
        <table>
            <tr>	 <td>Empresa Bandera </td> <td> <select >
                          <option value="" selected="true">-Seleccione-</option>
                          <option value="1" >PETROPERU  </option>
					<option value="2">DODF</option>
					
					
			</select></td>
</tr>
		<tr>
                    <td>	Razón social: </td> <td> <input id="txtNombreResp" type="text"
				class="inputText" style="width: 300px;" value=""
				name="datosResponsable.nombre" /></td>
                    </tr>
		<tr>
	   <td>Nombre comercial: </td> <td>  <input id="txtNombreResp" type="text"
				class="inputText" style="width: 300px;" value=""
				name="datosResponsable.nombre" /></td>
</tr>
		<tr>
	 <td>Tipo de persona: </td> <td>  <select >
                          <option value="" selected="true">-Seleccione-</option>
                          <option value="1" >Natural  </option>
					<option value="2">Juridica</option>
					
					
			</select></td>
</tr>
		<tr>
	 <td>Tipo de documento de identidad: </td> <td><select >
                          <option value="" selected="true">-Seleccione-</option>
                          <option value="1" >RUC </option>
					<option value="2">DNI</option>
					<option value="2">CE</option>
					
			</select></td>
</tr>
		<tr>
	 <td>Número del documento de identidad </td> <td> <input id="txtNombreResp" type="text"
				class="inputText" style="width: 300px;" value=""
				name="datosResponsable.nombre" /></td>
</tr>
	
		<tr>
	 <td>Teléfonos </td> <td> <input id="txtNombreResp" type="text"
				class="inputText" style="width: 300px;" value=""
				name="datosResponsable.nombre" /></td>
</tr>
		

	<!--<tr>
	 <td>Dirección legal del cliente </td> <td>  <input id="txtNombreResp" type="text"
				class="inputText" style="width: 300px;" value=""
				name="datosResponsable.nombre" /></td>
</tr>-->
		<tr>
	 <td> </td> <td>
             
         </td>
</tr>
        </table>
        </div>  
        <div id="tab2">  
            
              <fieldset>    <legend style=" color: #2E6E9E; font-size: 10px">
                       Representante Legal
                    </legend>
	<table>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Nombre:</span></td>
			<td colspan="3"><input id="txtNombreResp" type="text"
				class="inputText" style="width: 300px;" value=""
				name="datosResponsable.nombre" value="${uniope.representanteLegal}" />
			</td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Dirección:</span></td>
			<td colspan="3"><input id="txtDireccionResp" type="text"
				class="inputText" style="width: 400px;" value=""
				name="datosResponsable.direccion" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">DNI:</span></td>
			<td colspan="3"><input id="txtDniResp" type="text"
				class="inputText" style="width: 100px;" value=""
				name="datosResponsable.dni" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Teléfono:</span></td>
			<td colspan="3"><input id="txtTelefonoResp" type="text"
				class="inputText" style="width: 100px;" value=""
				name="datosResponsable.telefono" /></td>
		</tr>
		<tr>
			<td><span style="color: #2e6e9e; font-weight: bold;">Observaciones:</span></td>
			<td colspan="3"><textarea id="txtObservacionesResp"
					class="textArea" rows="5" style="width: 400px;"></textarea></td>
		</tr>
	</table>
    </fieldset>
               </div>  
        <div id="tab3">  
          
        </div>  
    </div>  
</div>
    
   
</div>
</html>
