<!--  
* Resumen                        
* Objeto                 : mantenimientoConsultaIslas.jsp
* Descripción            : Vista que contiene el mantenimiento de las Islas.
* Fecha de Creación      : 22/08/2016.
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
	src="<c:url value="/javascript/app/mantenimientos/despachos/mantenimientoConsultaIslas.js" />"
	charset="utf-8"></script>
<link rel="stylesheet" href="/siguoweb/stylesheets/general.css"
	type="text/css" />
<style type="text/css">
	.labelGrande {width:160px;}
</style>
</head>
<body>
	<div id="formularioIsla" class="form">
		<form id="formMantIslas" action="/siguoweb/pages/isla/guardarIsla"
			method="post" enctype="multipart/form-data" encoding="multipart/form-data">
			<div id="divMensajeValidaformMantIslas" class="errorMensaje"
				style="display: none"></div>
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
							<input type="radio" name="ladoisla" id="idlado2" value="${txtLado2}" checked="checked">
							<label for="idlado2" class="radio">${txtLado2}</label>
						</div>
					</c:when>
					<c:otherwise>
						<div>
							<input type="radio" name="ladoisla" id="idlado1" value="${txtLado1}" checked="checked">
							<label for="idlado1" class="radio">${txtLado1}</label>
						</div>
						<div style="margin-left:10px;">
							<input type="radio" name="ladoisla" id="idlado2" class="radio" value="${txtLado2}">
							<label for="idlado2" class="radio">${txtLado2}</label>
						</div>
					</c:otherwise>
				</c:choose>
			</div>
			<div class="filaForm" id="contenedor_lado1" style="margin-bottom:10px;">
				<div class="labelGrande">
					<label>Radio de Giro L1 (metros):</label>
				</div>
				<div> 
					<select
						id="idTipoRadioGiro" name="idTipoRadioGiro" class="divcombo"
						validate="[O]">
						<c:forEach items="${listadoRadioGiro}" var="tb">
							<%--                                 <option value='${tb.idMaestroColumna}' <c:if test="${(isla.idTipoMotor.idMaestroColumna==tb.idMaestroColumna) || (tb.descripcion==tipoMotorInicial)}">selected</c:if>>${tb.descripcion}</option> --%>
							<option value='${tb.idMaestroColumna}'
								<c:if test="${(Isla.radioGiroLado1.idMaestroColumna==tb.idMaestroColumna)}">selected</c:if>>${tb.descripcion}</option>
						</c:forEach>
					</select>
				</div>
			</div>
			<div class="filaForm" id="contenedor_lado2" style="display: none;margin-bottom:10px;">
				<div class="labelGrande">
					<label>Radio de Giro L2 (metros):</label>
				</div>
				<select
					id="idTipoRadioGiro2" name="idTipoRadioGiro2" class="divcombo">
					<c:forEach items="${listadoRadioGiro}" var="tb">
						<option value='${tb.idMaestroColumna}'
							<c:if test="${(Isla.radioGiroLado2.idMaestroColumna==tb.idMaestroColumna)}">selected</c:if>>${tb.descripcion}</option>
					</c:forEach>
				</select>
			</div>
		</form>
	</div>
	<br/>
	<div id="contenedorListaDetalleIslas_consultar" style="margin-top:10px;">
		<!--grilla jQGrid  -->
		<table id='gridContenedorDetalleIslas_consultar' style="width: 98%;"></table>
		<!--menus/Opciones Jqgrid -->
		<div id="divContextMenuDetalleIslas_consultar"></div>
		<!--Enlaces del Menu-->  
		<div id="divTagEnlacesDetalleIslas_consultar" style="display: none;"></div>
	</div>
	<div id="contenedorListaProductosDetalleIslas_consultar" style="margin-top:10px;">
		<!--grilla jQGrid  -->
		<table id='gridContenedorProductosDetalleIslas_consultar' style="width: 98%;"></table>
		<!--menus/Opciones Jqgrid -->
		<div id="divContextMenuProductoDetalleIslas_consultar"></div>
		<!--Enlaces del Menu-->  
		<div id="divTagEnlacesProductoDetalleIslas_consultar" style="display: none;"></div>
	</div>
	<div class="botones" style="margin-top:10px;">
		<input id="btnCerrarMantenimientoConsultaIsla" type="button" title="Cerrar"
			class="btnCloseDialog btn-azul btn-small" value="Cerrar">
	</div>
</body>
</html>