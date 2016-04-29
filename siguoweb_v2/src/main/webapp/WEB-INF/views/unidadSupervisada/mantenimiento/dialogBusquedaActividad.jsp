<%-- 
    Document   : mantenimiento
    Created on : 30/10/2013, 12:52:12 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/mantenimiento/dialogBusquedaActividad.js" />" charset="utf-8"></script>
<div id="dialogBuscarActividad" style="display: none;" title="Buscar Actividad" class="dialog">
	<input id="sbaActividadCodigo" type="hidden" value="-1"></input>
	<input id="sbaActividadDescripcion" type="hidden"></input>			
	<fieldset>		
		<legend>Seleccione una actividad : &nbsp;</legend>		
		<div class="treeContainer">		
			<div id="cus_treeSeleccionActividad">
		    	<ul style="display: none;">
		        	${arbolActividades}
		       	</ul>
		    </div>
	    </div>
	    <div>
	    	<table style="margin: 0 auto">
	    		<tr>
	    			<td>
	    				<button id="sbaSeleccionarActividad" class="btnSimple" type="button" style="width: 130px;">Seleccionar</button>
	    			</td>
	    		</tr>
	    	</table>
	    </div>
	</fieldset>		
	<!-- Definition of context menu -->
<!-- 	<ul id="myMenu" class="contextMenu ui-helper-hidden"> -->
<!-- 	    <li class="nuevaUnidadSupervisada"><a href="#nuevaUnidadSupervisada">Nueva Unidad Supervisada</a></li> -->
<!-- 	</ul>		 -->
</div>		

	
		