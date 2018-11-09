<%-- 
    Document   : editarColumna
    Created on : 07/01/2014, 06:27:37 PM
    Author     : pmoralesg
--%>

<%-- 
    Document   : nuevaColumna
    Created on : 07/01/2014, 06:27:25 PM
    Author     : pmoralesg
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Inicio" scrollPanelTitle="Inicio">
    <jsp:attribute name="headArea">
        <script type="text/javascript"
        src="<c:url value="/javascript/app/mantenimientos/tablasMaestras/maestroColumna.js" />"></script>

    </jsp:attribute>
    <jsp:attribute name="bodyArea">
          <fieldset>
                <legend>
                    Editar Columna
                </legend>
                <form id="formEditarColumna" >
               
                 <table   class="tableCenter"   > <tr><td  >
                        <label>Tabla :</label>
                    </td>         
                    <td ><span id="spanSelected"></span>  
                     <input type="text" readonly="true"  id="txtDescripcionTabla" name="maestroTabla.descripcion" value="${c.maestroTabla.descripcion}"  >   
                     <input type="hidden" readonly="true" id="txtDominio" name="maestroTabla.dominio" value="${c.maestroTabla.dominio}"  >
                     <input type="hidden" readonly="true"  name="idMaestroColumna" value="${c.idMaestroColumna}"  >
                    </td>
                   
                   </tr>
                   <tr><td  >
                        <label>Descripción:</label>
                    </td>         
                    <td ><input type="text" style="width: 250px" id="txtDescripcion" name="descripcion" maxlength="200" value="${c.descripcion}"   />*       
                    </td>
                      
                    </tr>
                    <tr><td>
                        <label>Código:</label>
                    </td>         
                    <td ><input type="text" style="width: 250px" id="txtCodigo" name="codigo" maxlength="5"  value="${c.codigo}"  />       
                    </td>
                      
                    </tr>
                    <tr id="trActivo"><td  >
                        <label>Activo :</label>
                    </td >         
                    <td > <input type="checkbox" name="activo" id="txtActivo"   value="SI" <c:if test="${c.activo=='SI'}">checked="true" </c:if> >       
                    </td>
                      
                    </tr>
                  
              </table> 
                    <div id="botones">   <button id="btnGuardar" type="button" class="btnGuardar" title="Guardar"></button>
                     <button id="btnRegresarListado" type="button" class="btnRegresar" title="Regresar"></button></div>
                    <div id="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
           
           </form>
         </fieldset>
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
