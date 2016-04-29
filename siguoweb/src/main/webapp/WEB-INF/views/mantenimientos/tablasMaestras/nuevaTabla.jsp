<%-- 
    Document   : nuevaTabla
    Created on : 06/01/2014, 05:23:09 PM
    Author     : pmoralesg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Inicio" scrollPanelTitle="Inicio">
    <jsp:attribute name="headArea">
        <script type="text/javascript"
        src="<c:url value="/javascript/app/mantenimientos/tablasMaestras/nuevaTabla.js" />"></script>

    </jsp:attribute>
    <jsp:attribute name="bodyArea">
          <fieldset>
                <legend>
                    Nueva Tabla
                </legend>
           <form id="formNuevaTabla" >
                   
                    <table  class="tableCenter" > <tr><td  >
                            <label>Dominio :</label></td><td>
                           
                            <input type="text" id="txtDominioNuevo" name="dominio" maxlength="20" style="width: 250px"  >*
                            </td>

                        </tr>
                        <tr><td  >
                             <label>Descripción :</label></td><td>
                            <input type="text" style="width: 250px" id="txtDescripcionNuevo" name="descripcion" maxlength="200"    />*       
                            </td>

                        </tr>
               
                    </table> 
               <br/>
                    <div id="botones">
                        <button id="btnGuardar" type="button" title="Guardar" class="btnGuardar"></button>
                        <button id="btnLimpiar" type="button" title="Limpiar" class="btnLimpiar"></button>
                        <button id="btnIrBusqueda" type="button"  title="Ir a búsqueda" class="btnIrBusqueda"></button>
                    </div>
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