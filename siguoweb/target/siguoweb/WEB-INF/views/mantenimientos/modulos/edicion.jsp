<%-- 
    Document   : edicion
    Created on : 04/11/2013, 04:49:23 PM
    Author     : ttorres
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Mantenimiento de Modulos" scrollPanelTitle="Mantenimiento de Modulos">
    <jsp:attribute name="headArea">	
        <script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/modulos/editar.js" />' charset="utf-8"></script>
    </jsp:attribute>
    <jsp:attribute name="bodyArea">
        <form id="frmEditarModulo">
            <input id="txtIdModulo" type="hidden" name="idModulo"  value="${m.idModulo}"  />
             <fieldset>
				<legend>Editar Módulo</legend>
            <table class="tableCenter">
                <tr>
                    <td><label>Ruta :</label></td>
                    <td><input id="txtRuta" type="text" readonly="true" name="ruta"  value="${m.ruta}"  style="width: 250px" />*<button id="btnBusqRuta" type="button"></button></td>	    				
                </tr>
                <tr>
                    <td><label>Nombre:</label></td>
                    <td><input id="txtNombre" type="text"  name="descripcion" value="${m.descripcion}" style="width: 250px"/>*</td>	    				
                </tr>	
                <tr>
                    <td><label>Descripción:</label></td>
                    <td><input id="txtDescripcion" type="text"  name="observaciones" value="${m.observaciones}"   style="width: 250px"/></td>	    				
                </tr>
                <tr id="trActivo"><td  >
                        <label>Activo :</label>
                    </td >         
                    <td > <input type="checkbox" name="activo" id="txtActivo"   value="SI" <c:if test="${m.activo=='SI'}">checked="true" </c:if> >       
                        </td>

                    </tr>
                </table> 
                          <div id="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
                <div id="botones">
                    <button id="btnGuardar" type="button" class="btnGuardar"></button>
                    <button id="btnRegresar" type="button" class="btnRegresar"></button>
                </div>
 </fieldset>
            </form>

            <div id="dialogRuta" class="dialog" style="display: none;" title="Seleccione archivo">

            </div>
            <div id="dialogConfirmacionRegistro" class="dialog" style="display: none;"
                 title="Confirmación">
                <p> <span class="ui-icon ui-icon-alert" id="icon"></span>
                    Ud está seguro de registrar estos cambios?
                </p>
                <div id="botones"> 
                    <button id="btnConfirmacionSi" type="button"  class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
                <button id="btnConfirmacionNo" type="button"  class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
        </div>
    </jsp:attribute>
</t:templateMantenimientos>