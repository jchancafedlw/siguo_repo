<%-- 
    Document   : edit
    Created on : 31/10/2013, 04:49:23 PM
    Author     : pmoralesg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
     
    </head>
    <body>
      <form id="formBusquedaTablas" >
                 <input type="hidden" value="${m.idMaestroColumna}" name="idMaestroColumna">
                 <table  width="100%"  > <tr><td width="30%" >
                        <label>Tabla :</label>
                    </td>         
                    <td width="70%"><span id="spanSelected"></span>      
                        <input type="hidden" id="txtDominio" name="dominio"  value="${m.dominio}" >
                    </td>
                   
                   </tr>
                   <tr><td width="30%" >
                        <label>Descripción :</label>
                    </td>         
                    <td width="70%"><input type="text" style="width: 250px" id="txtDescripcion" name="descripcion"  value="${m.descripcion}"   />       
                    </td>
                      
                    </tr>
                     <tr><td width="30%" >
                        <label>Activo :</label>
                    </td >         
                    <td width="70%"> <input type="checkbox" name="activo"  <c:if test="${m.activo == 'SI' }"> checked </c:if> value="SI" >       
                    </td>
                      
                    </tr>
            </table> </form>
    </body>
</html>
