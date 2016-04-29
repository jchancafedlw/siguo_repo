<%-- 
    Document   : editarTabla
    Created on : 07/01/2014, 04:23:49 PM
    Author     : pmoralesg
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Inicio" scrollPanelTitle="Inicio">
    <jsp:attribute name="headArea">
        <script type="text/javascript"
        src="<c:url value="/javascript/app/mantenimientos/tablasMaestras/maestroTabla.js" />"></script>

    </jsp:attribute>
    <jsp:attribute name="bodyArea">
        <fieldset>
                <legend>
                    Editar Tabla
                </legend>
          <form id="formEditarTabla" >

                    <table  class="tableCenter" > <tr><td  >
                                <label>Dominio :</label>
                            </td>         
                            <td >    
                                <input type="text" id="txtDominio" readonly="true" name="dominio" style="width: 250px" value="${m.dominio}"   >
                            </td>

                        </tr>
                        <tr><td >
                                <label>Descripción :</label>
                            </td>         
                            <td ><input type="text" style="width: 250px" id="txtDescripcion" name="descripcion" value="${m.descripcion}"  maxlength="200"   />*       
                            </td>

                        </tr>


                    </table> 
                    <br/>
                    <div id="botones"> <button id="btnGuardar" type="button" title="Guardar" class="btnGuardar"></button> 
                        <button id="btnCancelar" type="button" class="btnRegresar" title="Regresar"></button></div>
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