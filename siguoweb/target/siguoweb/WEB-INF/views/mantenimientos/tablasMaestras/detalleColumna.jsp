<%-- 
    Document   : detalleColumna
    Created on : 08/01/2014, 11:41:25 AM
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
                   Detalle Columna
                </legend>
                <form id="formEditarColumna" >
               
                 <table    class="tableCenter"   > <tr><td >
                        <label>Tabla :</label>
                    </td>         
                    <td ><span id="spanSelected"></span>  
                        ${c.maestroTabla.descripcion}
                     <input type="hidden" readonly="true" id="txtDominio" name="maestroTabla.dominio" value="${c.maestroTabla.dominio}"  >
                      <input type="hidden" id="txtDescripcionTabla" name="maestroTabla.descripcion" value="${c.maestroTabla.descripcion}"  >   
                    </td>
                   
                   </tr>
                   <tr><td  >
                        <label>Descripción (*):</label>
                    </td>         
                    <td >${c.descripcion}  
                    </td>
                      
                    </tr>
                    <tr><td >
                        <label>Código:</label>
                    </td>         
                    <td >${c.codigo}  
                    </td>
                      
                    </tr>
                    <tr id="trActivo"><td  >
                        <label>Activo :</label>
                    </td >         
                    <td > ${c.activo}       
                    </td>
                      
                    </tr>
                  
              </table> 
                    <br/>
                     <div id="botones">  
                     <button id="btnRegresarListado" type="button" class="btnRegresar" title="Regresar">Regresar</button>
                    </div>
                    
           
           </form>
         </fieldset>
   


    </jsp:attribute>
</t:templateMantenimientos>
