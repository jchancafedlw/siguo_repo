<!--  
* Resumen                        
* Objeto                 : islas.jsp
* Descripción            : Vista que contiene Solo contiene el editar de Islas y el boton nuevo.
* Fecha de Creación      : 08/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS15.
* Autor                  : Cristian Gonzalez Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
Formato inadecuado 12/08/2016			Cristian Gonzalez   Actualice el estado y el CSS.
* ---------------------------------------------------------------------------------------------------              
*
-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
<head>
<script type="text/javascript"
	src="<c:url value="/javascript/app/mantenimientos/despachos/islas.js" />"
	charset="utf-8"></script>
<link rel="stylesheet" href="/siguoweb/stylesheets/general.css"	type="text/css" />
<style>
	.display{display:none;}
	.contextMenuIslas{width:300px !important}
</style>
</head>
<body>
	<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}" />
	<input type="hidden" id="idIsla" name="idIsla" value="${Isla.idIsla}" />
	<input type="hidden" id="idDetalleIsla" value="${detalle.idDetalleIsla}" />
	<input type="hidden" id="idProductoDetalleIsla" value="" />
	<input type="hidden" id="idProductoSeleccionado" value="" />
	<input type="hidden" id="accionIsla" name="accionIsla" value="" />
	<input type="hidden" id="accionMantDetalleIsla_upd" name="accionMantDetalleIsla_upd" value="" />
	<input type="hidden" id="atiendeIsla" name="atiendeIsla" value="" />
	<input type="hidden" id="gridPantallaProductosAsociados" name="gridPantallaProductosAsociados" value="" />
	<input type="hidden" id="nroManguerasLado1" name="nroManguerasLado1" value="" />
	<input type="hidden" id="nroManguerasLado2" name="nroManguerasLado2" value="" />
	<div style="width: 545px;margin-left:1%;">
		<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" id="botonesDerechaIslas" style="margin-bottom: 10px; text-align: right;">
			<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevaIsla" title="Nuevo" onclick="" />
		</div>
		<!--grilla jQGrid  -->
		<table id='gridContenedorIslas' style="width: 98%;"></table>
		<!--menus/Opciones Jqgrid -->
		<div id="divContextMenuIslas"></div>
		<!--Enlaces del Menu  -->
		<div id="divTagEnlacesIslas" style="display: none; width:300px !important">
			<div id="divEnlaceTagVerIsla">
			<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
				<seg:enlaceTag id="linkVerIsla" code="CO" enlace="" value="Consultar"
					onclick="" styleClass="a-ipt"></seg:enlaceTag>
				<span>Consultar</span>
			</div>
			<div id="divEnlaceTagEditarIsla">
				<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
				<seg:enlaceTag id="linkEditarIsla" code="MO" enlace="" value=""
					onclick="" styleClass="a-ipt"></seg:enlaceTag>
				<span>Editar</span>
			</div>
			<div id="divEnlaceTagEliminarIsla">
				<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
				<seg:enlaceTag id="linkEliminarIsla" code="EL" enlace="" value=""
					onclick="" styleClass="a-ipt"></seg:enlaceTag>
				<span>Eliminar</span>
			</div>
			<div id="divEnlaceTagAgregarTipoDespacho">
				<span class="pui-menuitem-icon ui-icon ui-icon-zoomin"></span>
				<seg:enlaceTag id="linkAgregarTipoDespacho" code="IN" enlace=""
					value="Agregar Tipo de Despacho" onclick="" styleClass="a-ipt"></seg:enlaceTag>
				<span>Agregar Tipo de Despacho</span>
			</div>
		</div>
	</div>
	<div id="stack" class="ui-stack">
		<a id="btnRegresar" title="Regresar"></a>
	</div>
	<!-- MODALES -->
	<div id="dialogMantenimientoIslas" class="dialog" style="display: none;"></div>
	<div id="dialogMantenimientoDetalleIsla" class="dialog" style="display: none;"></div>
	<div id="dialogMantenimientoEditarDetalleIsla" class="dialog" style="display: none;"></div>
	<div id="dialogMantenimientoEditarDetalleIslaProducto" class="dialog" style="display: none;"></div>
	<div id="dialogBuscarProducto" class="dialog" style="display: none;"></div>
</body>
</html>