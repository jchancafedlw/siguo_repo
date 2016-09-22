<!--  
* Resumen                        
* Objeto                 : mantenimientoAlmacenamiento.jsp
* Descripción            : Vista que contiene el mantenimiento de los Almacenamiento de Agua.
* Fecha de Creación      : 15/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS18.
* Autor                  : Víctor Rojas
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
	src='<c:url value="/javascript/app/mantenimientos/sistemaContraIncendio/mantenimientoAlmacenamientoAgua.js" />'
	charset="utf-8"></script>
	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
	<style type="text/css">
		.divbomba { width: 140px !important; }
		.divcombo { width: 200px !important; }
		.divcombomin { width: 100px !important; }
		.divinput { width: 175px !important; }
	</style>
</head>
<body>
	<div id="formularioAlmacenAgua" class="form">
		<form id="formMantenimientoAlmacenAgua" name="formMantenimientoAlmacenAgua" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
			<div id="divMensajeValidaFormMantAlmacenAgua" class="errorMensaje" style="display: none"></div>
			 	<input type="hidden" id="tipoMaterialInicial" name="tipoMaterialInicial" value="${tipoMaterialInicial}"> 
	            <input type="hidden" id="accionMantenimientoAlmacenAgua" name="accionMantenimientoAlmacenAgua" value="${accionMantenimientoAlmacenAgua}"> 
	            <input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${almacenAgua.idUnidadSupervisada.idUnidadSupervisada}">
	            <input type="hidden" id="idAlmacenamientoAgua" name="idAlmacenamientoAgua"  value="${almacenAgua.idAlmacenamientoAgua}"/> 
				<div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba">
						<label>Pozo\Tanque N°(*) :</label>
					</div>
					<div>
						<input type="text" id="idNumeroAgua" name="idCaudalNominal"
							maxlength="4" class="divinput"
							value="${almacenAgua.numeroAlmacenamientoAgua}" disabled />
					</div>
				</div>
				<div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba">
						<label>Tipo de Material(*) :</label>
					</div>
					<div>
						<select id="idTipoMaterial" name="idTipoMaterial"
							class="divcombo" validate="[O]">
							<option value="">--Seleccione--</option>
							<c:forEach items="${listaTipoMaterial}" var="tb">
								<option value='${tb.idMaestroColumna}'
									<c:if test="${(almacenAgua.idTipoMaterial.idMaestroColumna==tb.idMaestroColumna) || (tb.descripcion==tipoMaterialInicial)}">selected</c:if>>${tb.descripcion}</option>
							</c:forEach>
						</select>
					</div>
				</div>
				<div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba">
						<label> Capacidad (m3)(*) :</label>
					</div>
					<div>
						<input type="text" id="idCapacidadAlmacenamiento" name="idCapacidadAlmacenamiento"
							 class="divinput two-digits" value="${almacenAgua.capacidadAlmacenamiento}" validate="[O]" />
					</div>
			</div>
		</form>
	</div>
	<div class="txt-obligatorio">(*) Campos obligatorios</div>
	<div class="botones" id="botonAlmacenAgua" style="margin-top:10px;">
		<c:if test="${accionMantenimientoAlmacenAgua=='insertar'}">
			<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarAlmacenAgua" title="Guardar" onclick=""/>
		</c:if>
		<c:if test="${accionMantenimientoAlmacenAgua=='modificar'}">
			<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarAlmacenAgua" title="Guardar" onclick=""/>
		</c:if>
		<input id="btnCerrarMantenimientoAlmacenAgua"  type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">	
	</div>
</body>
</html>
