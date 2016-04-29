<%-- 
    Document   : detalleTabla
    Created on : 08/01/2014, 11:41:15 AM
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
                   Detalles Tabla
                </legend>
          <form id="formEditarTabla" >

                    <table class="tableCenter" > <tr><td  >
                            <label>Dominio:</label>
                            </td>         
                            <td >    
                                ${m.dominio}
                            </td>

                        </tr>
                        <tr><td >
                                <label>Descripción:</label></td>
                            <td>         
                            ${m.descripcion}
                            </td>

                        </tr>


                    </table> 
                    <br/>
                    <div id="botones">
                        <button id="btnCancelar" type="button" class="btnRegresar" title="Regresar">Regresar</button></div>
                   
                </form>
        </fieldset>
   


    </jsp:attribute>
</t:templateMantenimientos>