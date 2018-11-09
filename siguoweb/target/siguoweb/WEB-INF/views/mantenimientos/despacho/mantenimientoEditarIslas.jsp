<!--  
* Resumen                        
* Objeto                 : mantenimientoEditarIslas.jsp
* Descripción            : Vista que contiene el mantenimiento de editar las Islas.
* Fecha de Creación      : 23/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS15.
* Autor                  : Cristian González torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
<head>
<script type="text/javascript"
	src="<c:url value="/javascript/app/mantenimientos/despachos/mantenimientoEditarIslas.js" />"
	charset="utf-8"></script>
<link rel="stylesheet" href="/siguoweb/stylesheets/general.css"
	type="text/css" />
<style type="text/css">
	.labelGrande {width:160px;}
</style>
</head>
<body>
	<div id="formularioIsla_mantenimientoEditarIslas" class="form">
		<form id="formMantIslas_mantenimientoEditarIslas" action="/siguoweb/pages/isla/guardarIsla"
			method="post" enctype="multipart/form-data"
			encoding="multipart/form-data">
			<div id=divMensajeValidaFormMantIslasEditar class="errorMensaje" style="display: none"></div>
			<div class="filaForm" style="margin-bottom:10px;">
				<div class="labelGrande">
					<label>Isla N°:</label>
				</div>
				<div>
					<input type="text" id="idNumeroIsla" name="idNumeroIsla"
						class="ipt-tnq-small" value="${Isla.numeroIsla}" disabled />
				</div>
			</div>
			<div class="filaForm" style="margin-bottom:10px;">
				<c:choose>
					<c:when test="${radiocheked2!='0'}">
						<div>
							<input type="radio" name="ladoisla" id="idlado1" value="${txtLado1}">
							<label for="idlado1" class="radio">${txtLado1}</label> 
						</div>
						<div style="margin-left:10px;">
							<input type="radio" name="ladoisla" id="idlado2"
								value="${txtLado2}" checked="checked">
							<label for="idlado2" class="radio">${txtLado2}</label> 
						</div>
					</c:when>
					<c:otherwise>
						<div>
							<input type="radio" name="ladoisla" id="idlado1"
								value="${txtLado1}" checked="checked">
								<label for="idlado1" class="radio">${txtLado1}</label>
						</div>
						<div style="margin-left:10px;">
							<input type="radio" name="ladoisla" id="idlado2" 
								value="${txtLado2}" class="radio">
								<label for="idlado2" class="radio">${txtLado2}</label>
						</div>
					</c:otherwise>
				</c:choose>
			</div>
			<div class="filaForm" id="contenedor_lado1" style="margin-bottom:10px;">
				<div class="labelGrande">
					<label>Radio de Giro L1 (metros): (*)</label>
				</div>
				<div> 
					<select id="idTipoRadioGiro" name="idTipoRadioGiro" class="divcombo">
						<option value="">--Seleccione--</option>
						<c:forEach items="${listadoRadioGiro}" var="tb">
							<option value='${tb.idMaestroColumna}'
								<c:if test="${(Isla.radioGiroLado1.idMaestroColumna==tb.idMaestroColumna)}">selected</c:if>>${tb.descripcion}</option>
						</c:forEach>
					</select>
				</div>
			</div>
			<div class="filaForm" id="contenedor_lado2" style="display: none;">
				<div class="labelGrande">
					<label>Radio de Giro L2 (metros): (*)</label>
				</div>
				<select id="idTipoRadioGiro2" name="idTipoRadioGiro2" class="divcombo" >
					<option value="">--Seleccione--</option>
					<c:forEach items="${listadoRadioGiro}" var="tb">
						<option value='${tb.idMaestroColumna}'
							<c:if test="${(Isla.radioGiroLado2.idMaestroColumna==tb.idMaestroColumna)}">selected</c:if>>${tb.descripcion}</option>
					</c:forEach>
				</select>
			</div>
			
		</form>
	</div>	
	<br /><br />
	<div id="botonEditarIsla" class="botones">
		<div style="display: inline-block;margin-bottom:10px;">
			<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarIsla" title="Guardar" onclick="" />
		</div>
	</div>
	<div id="contenedorListarDetalleIsla">
		<!--grilla jQGrid  -->
		<table id='gridContenedorDetalleIslas_editar' style="width: 98%;"></table>
		<!--menus/Opciones Jqgrid repetido-->
		<div id="divContextMenuDetalleIslas_editar"></div>
		<!--Enlaces del Menu  -->
		<div id="divTagEnlacesDetalleIslas_editar" style="display: none;">
			<div id="divEnlaceTagEditarDetalleIsla_editar">
				<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
				<seg:enlaceTag id="linkEditarDetalleIsla_editar" code="MO" enlace="" value="Editar Tipo Despacho"
					onclick="" styleClass="a-ipt"></seg:enlaceTag>
				<span>Editar Tipo Despacho</span>
			</div>
			<div id="divEnlaceTagEliminarDetalleIsla_editar">
				<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
				<seg:enlaceTag id="linkEliminarDetalleIsla_editar" code="EL" enlace="" value="Eliminar Tipo Despacho"
					onclick="" styleClass="a-ipt"></seg:enlaceTag>
				<span>Eliminar Tipo Despacho</span>
			</div>
		</div>
	</div>
	<div class="botones" style="margin-top: 15px;">
		<input id="btnCerrarMantenimientoEditarIsla" type="button" title="Cerrar"
			class="btnCloseDialog btn-azul btn-small" value="Cerrar">
	</div>
</body>
</html>