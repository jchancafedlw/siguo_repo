<!--
* Resumen
* Objeto                 : moduloCilindroGnv.jsp
* Descripción            : Vista que contiene los campos de creacion de modulos para Cilindro Gnv.
* Fecha de Creación      : 18/10/2017.
* PR de Creación         : REQF-005 - BTIMINDS.
* Autor                  : BitMinds Consultors SAC.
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
	<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
	<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
	<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/cilindroGnv/moduloCilindroGnv.js" />' charset="utf-8"></script>
	<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"/>
</head>
<body>
<form
		id="formModuloCilindroGnv">
	<div class="container-fluid">
		<div class="row from-group">
			<div class="col-12">
				<div id="validaMsjModuloCilindroGnv" class="errorMensaje" style="display: none"></div>
			</div>
		</div>
		<div class="row">
			<div class="col-6">
				<div class="form-group">
					<label for="numeroModulo">Nuevo Módulo</label>
					<input
							type="text"
							id="numeroModulo"
							name="numeroModulo"
							class="form-control"
							value=""
							disabled>
				</div>
			</div>
			
			<div class="col-6">
				<div class="form-group">
						<label for="idTipoCilindroModulo">Tipo de Cilindro (*)</label>
							<select
									id="idTipoCilindroModulo"
									name="idTipoCilindroModulo"
									class="form-control"
									validate="[O]">
								<option value="">--Seleccione--</option>
								<c:forEach items="${tipoCilindroLst}" var="tc">
									<option value='${tc.idMaestroColumna}' codigo='${tc.codigo}' >${tc.descripcion}</option>
								</c:forEach>
						</select>
				</div>
			</div>
		</div>
		<div class="row">	
			<div class="col-12">
				<div class="form-group">
						<label for="idTipoMaterialModulo">Material</label>
							<input type="hidden" id="idTipoMaterialModuloSel" name="idTipoMaterialModuloSel" value="">
							<textarea
									class="form-control osi-textarea"
									rows="2"
									id="idTipoMaterialModulo"
									value="plop"
									disabled></textarea>
				</div>
			</div>
		</div>
		<div class="row">	
			<div class="col-6 align-self-end">
				<div class="form-group">
					<input
							type="button"
							id="btnGuardarModulo"
							name="btnGuardarModulo"
							class="btn_a btn_small"
							title="Agregar Módulo"
							value="Agregar Módulo">
				</div>
			</div>
		</div>
		<div class="row">
			<div class="col-12">
				<div class="form-group">
					<table id="gridContainerCilindroGnvModulo"></table>
					<div id="divContextMenuCilindroGnvModulo"></div>
					<div id="divTagEnlacesCilindroGnvModulo" style="display:none;">
						<div id="divEnlaceTagEliminarCilindroGnvModulo">
							<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
							<seg:enlaceTag id="linkEliminarCilindroGnv" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
							<span>Eliminar Módulo</span>
						</div>
					</div>
				</div>
			</div>
		</div>
		<div class="row">
			<div class="col-12">
				<div class="row justify-content-center">
					<div class="col-4">
						<input
								type="button"
								id="btnCerrarModulo"
								name="btnCerrarModulo"
								class="btn_a btn_small"
								title="Cerrar"
								value="Cerrar">
					</div>
				</div>
			</div>
		</div>
	</div>
</form>
</body>
</html>