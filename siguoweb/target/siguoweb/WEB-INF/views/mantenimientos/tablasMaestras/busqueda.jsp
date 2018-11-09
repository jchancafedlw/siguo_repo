<%-- 
    Document   : mantenimiento
    Created on : 30/10/2013, 12:52:12 PM
    Author     : pmoralesg
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Inicio" scrollPanelTitle="Inicio">
	<jsp:attribute name="headArea">
	    <script type="text/javascript"
	src="<c:url value="/javascript/app/mantenimientos/tablasMaestras/maestroColumna.js" />"></script>
     
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
 
     <div id="busqueda">
	
		
		<fieldset>
			<legend>
				Mantenimiento de Tablas
			</legend>
			<p align="center">
                            <label>Tabla:</label> <select id="cmbTabla" style="width: 400px;" >
					<option value="">--Seleccione--</option>
					<c:forEach items="${listadoTablas}" var="p">
						<option value="${p.dominio}"
							>${p.descripcion}</option>
					</c:forEach>
				</select>
			</p>

			<div id="botones" align="center">
                             <button id="btnNuevo" type="button" style="width: 130px;" >Nueva Columna</button>
			     <button id="btnLimpiar" type="button" style="width: 130px;" >Limpiar</button>
			

			</div>
			<br>
		</fieldset>

	

	<br>
	<div id="gridContenedor"></div>
	
  
		
	<div id="dialogMaestro" class="dialog" style="display: none;"
	>
         
	</div>
      
</div>
<div id="confirmacionRegistro" class="dialog" style="display: none;"
	title="Confirmación">
    <p> <span class="ui-icon ui-icon-alert" id="icon"></span>
		Ud está seguro de registrar estos cambios?
	</p>
</div>
	</jsp:attribute>
</t:templateMantenimientos>



