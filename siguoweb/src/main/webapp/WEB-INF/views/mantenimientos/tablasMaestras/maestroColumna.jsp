<%-- 
    Document   : maestroColumna
    Created on : 05/12/2013, 12:04:08 PM
    Author     : pmoralesg
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Inicio" scrollPanelTitle="Inicio">
	<jsp:attribute name="headArea">
	    <script type="text/javascript"
	src="<c:url value="/javascript/app/mantenimientos/tablasMaestras/maestroColumna.js" />"></script>
     
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
            <div id="busqueda">
	
		
		<fieldset>
			<legend>
				Mantenimiento de Columnas
			</legend>
			<div  >
			<table class="tableCenter">
                             <input type="hidden"  id="txtDominio" value="${m.dominio}">
                             <input type="hidden"  id="txtDescripcion" value="${m.descripcion}">
                            <tr><td style =" text-align:right">  <label >Tabla : </label></td>
							<td>${m.descripcion}</td>
							</tr>
							<!--<select id="cmbTabla"  >
					    <option value="">--Seleccione--</option>
					
						<option value="ASEGURADORA">Empresas Aseguradoras</option>
					
						<option value="TIPO_ACTIVIDAD"
							>Tipos de actividad</option>
					
				          </select>-->
						  <tr><td>&nbsp;</td></tr>
			             <tr>
						 
						 <td> 
                            <label  >Dominio : </label></td>
							<td><span id="DominioSel">${m.dominio}</span></td>
							</tr>
							<!--<select id="cmbTabla"  >
					    <option value="">--Seleccione--</option>
					
						<option value="ASEGURADORA">Empresas Aseguradoras</option>
					
						<option value="TIPO_ACTIVIDAD"
							>Tipos de actividad</option>
					
				          </select>-->
		
         </table>
		 <br/>
			<div id="botones" align="center">
                              <button id="btnNuevo" type="button" class="btnNuevo" title="Nueva Columna">Nueva Columna</button>
			     <button id="btnRegresar" type="button" class="btnRegresar"   title="Regresar a Menu">Regresar</button>
			

			</div>
			<br>
		</fieldset>

	

	<br> <fieldset id="fieldsetBusqueda"> <legend>Resultados de la Búsqueda</legend><div id="contenedorGrilla">
	<div id="gridContenedor"></div><div id="divContextMenu"></div></div></fieldset>
	
  
		
	<!--<div id="dialogMaestro" class="dialog" style="display: none;"
	>
         <form id="formNuevaColumna" >
                 <input type="hidden"  name="idMaestroColumna" id="idMaestroColumna">
                 <table  width="100%"  > <tr><td width="30%" >
                        <label>Tabla :</label>
                    </td>         
                    <td width="70%"><span id="spanSelected"></span>      
                     <input type="hidden" id="txtDominio" name="maestroTabla.dominio"  >
                    </td>
                   
                   </tr>
                   <tr><td width="30%" >
                        <label>Descripción (*):</label>
                    </td>         
                    <td width="70%"><input type="text" style="width: 250px" id="txtDescripcion" name="descripcion"  value=""   />       
                    </td>
                      
                    </tr>
                     <tr id="trActivo"><td width="30%" >
                        <label>Activo :</label>
                    </td >         
                    <td width="70%"> <input type="checkbox" name="activo" id="txtActivo"  value="SI" >       
                    </td>
                      
                    </tr>
            </table> 
			<div id="obligatorio">(*) Campos obligatorios</div></form>
	</div>
      
</div>
<div id="confirmacionRegistro" class="dialog" style="display: none;"
	title="Confirmación">
    <p> <span class="ui-icon ui-icon-alert" id="icon"></span>
		Ud está seguro de registrar estos cambios?
	</p>
</div>-->
</jsp:attribute>
</t:templateMantenimientos>