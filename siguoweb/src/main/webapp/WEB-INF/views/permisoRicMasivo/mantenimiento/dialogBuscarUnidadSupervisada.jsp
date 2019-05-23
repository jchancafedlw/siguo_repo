<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<html>
	<head>
		<script type="text/javascript" src='<c:url value="/javascript/app/permisoRicMasivo/mantenimiento/dialogBuscarUnidadSupervisada.js" />' charset="utf-8"></script>
	</head>
	<body>
		<div id="idBusqueda">
			<fieldset > 
				<legend>Busqueda</legend>
				<table>
					<tr>
						<td><label>Unidad Supervisada:&nbsp;</label></td>
						<td colspan="3">
							<input id="txtBusquedaRazonSocial" type="text" style="width:580px;"/>
						</td>
					</tr>
				</table>
				
				<table class="centerTable" cellspacing="5">
	    			<tr class="horizontalTableSpacer"></tr>
	    			<tr>
		    			<td>
	    					<button id="btnBusqueda2" class="btn_small  btnSimple" type="button" >Buscar</button>
	    				</td>
	    				<td>	
							<button id="btnBusquedaLimpiar" class="btn_small  btnSimple" type="button">Limpiar</button>
						</td>
						<td>
							<button id="btnBusquedaCerrar" class="btn_small  btnSimple" type="button">Cerrar</button>
						</td>
		                 <td>&nbsp;</td>
	    			</tr>
	    			<tr class="horizontalTableSpacer"></tr>
	    		</table>	
			</fieldset>
		</div>
		</br>
		<div id="gridContenedorUnidadSupervisadaBusqueda" style="width:100%;margin: 0 auto;"></div>
		<div id="divContextMenuUnidadSupervisadaBusqueda"></div>
	</body>
</html>