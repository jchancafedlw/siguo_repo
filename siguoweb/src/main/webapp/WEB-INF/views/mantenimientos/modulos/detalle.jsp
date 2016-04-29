<%-- 
    Document   : detalle
    Created on : 04/11/2013, 04:49:23 PM
    Author     : ttorres
--%>


<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Mantenimiento de Modulos" scrollPanelTitle="Mantenimiento de Modulos">
    <jsp:attribute name="headArea">	
        <script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/modulos/editar.js" />' charset="utf-8"></script>
    </jsp:attribute>
    <jsp:attribute name="bodyArea">
           <fieldset>
				<legend>Detalles Módulo</legend>
            <input id="txtIdModulo" type="hidden" name="ruta"  value="${m.idModulo}"  />
            <table class="tableCenter">
                <tr>
                    <td><label>Ruta :</label></td>
                    <td>${m.ruta}</td>	    				
                </tr>
                <tr>
                    <td><label>Nombre:</label></td>
                    <td>${m.descripcion}</td>	    				
                </tr>	
                <tr>
                    <td><label>Descripción:</label></td>
                    <td>${m.observaciones}</td>	    				
                </tr>
                <tr id="trActivo"><td  >
                        <label>Activo :</label>
                    </td >         
                    <td > ${m.activo}
                        </td>

                    </tr>
                </table> <br/>
                <div id="botones">
                    
                    <button id="btnRegresar" type="button" class="btnRegresar">Regresar</button>
                </div>

          </fieldset>

    </jsp:attribute>
</t:templateMantenimientos>