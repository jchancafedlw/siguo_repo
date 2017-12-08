<!--  
* Resumen                        
* Objeto                 : mantenimientoCilindroCl.jsp
* Descripción            : Vista que contiene el mantenimiento de los Cilindros de CL.
* Fecha de Creación      : 18/10/2017.
* PR de Creación         : REQF-006 - BTIMINDS.
* Autor                  : BITMINDS CONSULTORS SAC.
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
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/cilindroCl/mantenimientoCilindroCl.js" />' charset="utf-8"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"/>
    </head>
    <body>
	   	<form 
	   		id="formMantenimientoCilindroCl">
			<div class="container-fluid">
				<div class="row">
					<input type="hidden" id="idProductoSel" name="idProductoSel" value="${cilindroClDto.idProducto.idProducto}">
				</div>
				<div class="row from-group">
					<div class="col-12">
						<div id="validaMsjMantenimientoCilindroCl" class="errorMensaje" style="display: none"></div>
					</div>
				</div>
				<div class="row">
					<div class="col-4">
				  		<div class="form-group">
				    		<label for="numero">Nº de Cilindro</label>
						    <input 
						    	type="text"  
						    	id="numero"
						    	name="numero"
		  					   	class="form-control"
		  					   	value="${cilindroClDto.numero}"
						    	disabled>
						</div>					
					</div>
					<div class="col-4">
				  		<div class="form-group">
				    		<label for="capacidad">Capacidad de Cilindro (*)</label>
						    <input 
						    	type="text"  
						    	id="capacidad"
						    	name="capacidad"
		  					   	class="form-control"
								validate="[O]"
		  					   	value="${cilindroClDto.capacidad}">
						</div>					
					</div>
					<div class="col-4">
						<div class="form-group">
							<label for="idTipoEstado">Estado</label>
							<select
									id="idTipoEstado"
									name="idTipoEstado"
									class="form-control">
								<option value="">--Seleccione--</option>
								<c:forEach items="${tipoEstadoLst}" var="te">
									<option value='${te.idMaestroColumna}' <c:if test="${(cilindroClDto.idTipoEstado.idMaestroColumna == te.idMaestroColumna)}">selected</c:if>>${te.descripcion}</option>
								</c:forEach>
							</select>
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-6">
				  		<div class="form-group">
							<input
                                    type="button"
                                    id="btnAbrirBuscarProducto"
									name="btnAbrirBuscarProducto"
									class="btn_a btn_large2"
									title="Buscar Producto"
									value="Buscar Producto">
				  		</div>
					</div>
				</div>
				<div class="row">
					<div class="col-12">
						<div class="form-group">
                            <span>Producto Asociado</span>
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-12">
						<div class="form-group">
							<table id="gridContainerProducto"></table>
						</div>
					</div>
				</div>
				<div class="row form-group">
					<div class="col-12">
						<span class="txt-obligatorio">(*) Campos obligatorios</span>
					</div>
				</div>
				<div class="row form-group">
					<div class="col-12">
			  			<div class="row justify-content-center">
						  	<div class="col-3">
						  		<input 
						  			type="button" 
						  			id="btnGuardarMantenimiento"
						  			name=""
						  			class="btn_a btn_small" 
						  			title="Guardar"
						  			value="Guardar">			  
						  	</div>
						  	<div class="col-3">
						  		<input 
						  			type="button" 
						  			id="btnEditarMantenimiento"
						  			name=""
						  			class="btn_a btn_small" 
						  			title="Editar"
						  			value="Editar">			  
						  	</div>
						  	<div class="col-3">
						  		<input 
						  			type="button" 
						  			id="btnCerrarMantenimiento"
						  			name=""
						  			class="btn_a btn_small" 
						  			title="Cerrar"
						  			value="Cerrar">			  
						  	</div>
				  		</div>					
					</div>
				</div>
			</div>
		</form>
        <div id="dialogBuscarProducto" class="dialog" style="display:none;"></div>
	</body>
</html>