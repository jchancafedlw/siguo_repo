<%-- 
    Document   : creacion
    Created on : 04/11/2013, 04:49:23 PM
    Author     : ttorres
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Mantenimiento de Modulos" scrollPanelTitle="Mantenimiento de Modulos">
	<jsp:attribute name="headArea">	
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/modulos/nuevo.js" charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
<form id="frmNuevoModulo">
    <fieldset>
				<legend>Nuevo M&oacute;dulo</legend>
<table class="tableCenter">
	<tr>
		<td><label>Ruta :</label></td>
                <td><input id="txtRuta" type="text" readonly="true" name="ruta" style="width: 250px" />* <button id="btnBusqRuta" type="button">l</button></td>	    				
	</tr>
	<tr>
		<td><label>Nombre:</label></td>
		<td><input id="txtNombre" type="text"  name="descripcion"  style="width: 250px"/>*</td>	    				
	</tr>	
        <tr>
		<td><label>Descripci&oacute;n:</label></td>
		<td><input id="txtDescripcion" type="text"  name="observaciones"  style="width: 250px"/></td>	    				
	</tr>
</table> 
                                  <div id="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
     <div id="botones">
                        <button id="btnGuardar" type="button" class="btnGuardar"></button>
                        <button id="btnLimpiar" type="button" class="btnLimpiar"></button>
                        <button id="btnIrBusqueda" type="button" class="btnIrBusqueda"></button>
    </div>
       </fieldset>
</form>
            
            <div id="dialogRuta" class="dialog" style="display: none;" title="Seleccione archivo">
                
            </div>
              <div id="dialogConfirmacionRegistro" class="dialog" style="display: none;"
             title="Confirmaci&oacute;n">
            <p> <span class="ui-icon ui-icon-alert" id="icon"></span>
                Ud esta seguro de registrar estos cambios?
            </p>
            <div id="botones"> 
                <button id="btnConfirmacionSi" type="button"  class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
                <button id="btnConfirmacionNo" type="button"  class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
        </div>
</jsp:attribute>
</t:templateMantenimientos>