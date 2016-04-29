<%-- 
    Document   : mantenimiento
    Created on : 04/11/2013, 12:52:12 PM
    Author     : ttorres
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Mantenimiento de Modulos" scrollPanelTitle="Mantenimiento de Modulos">
	<jsp:attribute name="headArea">	
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/modulos/modulo.js" />' charset="utf-8"></script>
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
		<fieldset> <input type="hidden" id="txtTipoBusqueda" 
			value="${filtro.tipoBusqueda}"/> 
				<legend>Busqueda</legend>
                                <form id="formBusqueda">
				<table class="tableCenter">
					<tr>
						<td colspan="2" align="center">  					
						
						</td>
						<td rowspan="4" align="center"><div id="botones">	
						  <button id="btnBusquedaNormal" type="button" title="buscar"  class="btnBusquedaNormal" ></button>
							
							<button id="btnRegresar" type="button" title="Regresar" class="btnRegresar" ></button><br/>
						<!--	<button id="btnSalir" type="button"  class="btnSalir"></button></div>-->
				</div> </td> 
					</tr>   	
				        <tr>
				 		<td><label>Nombre :</label></td>
						<td><input id="txtDescripcion" type="text" class="inputText" name="descripcion" style="width:295px;" value="${filtro.descripcion}"/></td>
							
					</tr>
                                    <!-- <tr >
						<td><label >Ruta :</label></td>
						<td><input id="txtRuta" type="text" class="inputText" style="width:295px;"/>
						<button id="btnBusqRuta">l</button>
						
						</td>	    				
					</tr>	-->				
					<tr>
						<td colspan="2" align="center">  					
						
						</td>
					</tr>   				    			
				</table>
                              </form>
                        <div id="botonesDerecha" >

                    <button id="btnNuevo" type="button" style="width:120px;" class="btnNuevo" title="Nuevo Modulo"></button>
                    </div>
				<!--<div id="botones">	<button id="btnBusquedaNormal" type="button" ></button>
							<button id="btnNuevo" type="button" ></button>
							<button id="btnRegresar" type="button" class="btnRegresar" ></button>
							<button id="btnSalir" type="button"  class="btnSalir"></button></div>
				</div>-->
			</fieldset>
			<fieldset id="fieldsetBusqueda"  style="display: none;"> <legend>Resultados de la Búsqueda</legend><div id="contenedorGrilla"><div id="gridContenedor"></div><div id="divContextMenu"></div></div></fieldset>	    		
		
   			    		
    	<div id="dialogDetalleModulo" class="dialog" style="display: none;"></div>  
<!-- 			<div id="detalleUnidadMedida" ></div>		     -->
<!-- 			<hr class="ui-separator ui-state-default ui-corner-all" /> -->
<!-- 			<table style="width: 100%; text-align: right;"> -->
<!-- 				<tr> -->
<!-- 					<td> -->
<!-- 						<button id="salirDetalleUnidadMedida" type="button" class="boton">Salir</button> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 			</table>    			    		  	     -->
<!-- 		</div> -->
<!-- 		<div id="dialogUnidadMedida" class="dialog" style="display: none;">          -->
<!-- 		</div> -->
<!-- 		<div id="confirmacionRegistro" class="dialog" style="display: none;" title="Registro"> -->
<!-- 			<p> -->
<!-- 				Ud está seguro de registrar estos cambios? -->
<!-- 			</p> -->
<!-- 		</div> -->

<div id="dialogRuta" class="dialog" style="display: none;" title="Seleccione archivo">

<div id="divTreePopup">
 <div id="tree">
    <ul id="treeData" style="display: none;">
      <li id="id1" title="Look, a tool tip!">item1 with key and tooltip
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
              <li id="id4.1.1">Sub-item 4.1.1
              <li id="id4.1.2">Sub-item 4.1.2
            </ul>
          <li id="id4.2">Sub-item 4.2
            <ul>
              <li id="id4.2.1">Sub-item 4.2.1
              <li id="id4.2.2">Sub-item 4.2.2
            </ul>
        </ul>
    </ul>
  </div>


</div>
<p id="pSeleccion"  style="display: none;"> 
Ruta: <input id="txtRutaSelect" type="hidden" class="inputText" style="width:200px; border:none" readonly="readonly"/>
<span id="spanRutaSelect"> </span>
</p>
</div>
	</jsp:attribute>
</t:templateMantenimientos>
