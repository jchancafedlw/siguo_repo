<%-- 
    Document   : busquedaRuta
    Created on : 08/01/2014, 03:20:13 PM
    Author     : pmoralesg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/modulos/ruta.js" />' charset="utf-8"></script>
<input id="txtTipoSeleccion" type="hidden" value="${tipoSelect}"   />
<div id="divTreePopup">
 <div id="tree">
    <ul id="treeData" style="display: none;">
        ${arbol}
     <!-- <li id="id1" title="Look, a tool tip!">item1 with key and tooltip
      <li id="id2">item2
      <li id="id3" class="folder">Folder with some children
        <ul>
          <li id="id3.1">Sub-item 3.1
            <ul>
              <li id="id3.1.1">Sub-item 3.1.1
              <li id="id3.1.2">Sub-item 3.1.2
            </ul>
          <li id="id3.2">Sub-item 3.2
            <ul>
              <li id="id3.2.1">Sub-item 3.2.1
              <li id="id3.2.2">Sub-item 3.2.2
            </ul>
        </ul>
      <li id="id4" class="expanded">Document with some children (expanded on init)
        <ul>
          <li id="id4.1"  class="active focused">Sub-item 4.1 (active and focus on init)
            <ul>
              <li id="id4.1.1" >Sub-item 4.1.1
              <li id="id4.1.2">Sub-item 4.1.2
            </ul>
          <li id="id4.2">Sub-item 4.2
            <ul>
              <li id="id4.2.1">Sub-item 4.2.1
              <li id="id4.2.2">Sub-item 4.2.2
            </ul>
        </ul>-->
    </ul>
  </div>


</div>
<p id="pSeleccion"  style="display: none;"> 
Ruta: <input id="txtRutaSelect" type="text" class="inputText" style="width:400px; border:none" readonly="readonly"/>
<!--<span id="spanRutaSelect"> </span>-->
</p>
<div id="botones">
<button id="btnAceptar" type="button"  class="btnSimple"><fmt:message key="comun.confirmacion.aceptar" /></button>
<button id="btnCancelar" type="button"  class="btnSimple"><fmt:message key="comun.confirmacion.cancelar" /></button>
</div>