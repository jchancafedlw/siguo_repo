<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
   		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/cilindroCl/mantenimientoGrupoCilindroCl.js" charset="utf-8"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"/>
		<style>
			div.ui-jqgrid.ui-widget.ui-widget-content {	
				
			}
			ul.ui-autocomplete{ height: 90px !important; }
			ul.ui-autocomplete.ui-menu {
			  z-index: 1000;
			}
		</style>
    </head>
    <body>
	   	<form 
	   		id="formMantenimientoGrupoCilindroCl">
			<div class="container-fluid">
				<div class="row">
					<input type="hidden" id="idProductoSel" name="idProductoSel" value="${grupoCilindroClDto.idProducto.idProducto}">
					<input type="hidden" id="txtNombreProductoSel" name="txtNombreProductoSel" value="${grupoCilindroClDto.idProducto.nombreLargo}">
					<input type="hidden" id="idGrupoCilindroClSel" name="idGrupoCilindroClSel" value="${grupoCilindroClDto.idGrupoCilindroCl}">
			 		 
				</div>
				<div class="row from-group">
					<div class="col-12">
						<div id="validaMsjMantenimientoGrupoCilindroCl" class="errorMensaje" style="display: none"></div>
					</div>
				</div>
				<div class="row">
					<div class="col-4">
				  		<div class="form-group">
				    		<label for="capacidad">Capacidad del Cilindro (*)</label>
						    <input 
						    	type="text"  
						    	id="capacidad"
						    	name="capacidad"
		  					   	class="form-control"
								validate="[O]"
								maxlength="2"
		  					   	value="${empty grupoCilindroClDto.capacidad? 55:grupoCilindroClDto.capacidad }">
		  					   	
		  					   	 
						</div>					
					</div>
					<div class="col-8">
						<div class="form-group">
							<label for="txtNombreProducto">Producto (*)</label>
	    					<input id="txtNombreProducto" value="${grupoCilindroClDto.idProducto.nombreLargo}" type="text" maxlength="200" style="width: 275px;" validate="[O]" />
	    					<input type="hidden" id="txtNombreProducto-shadow" name="txtNombreProducto-shadow" value="${grupoCilindroClDto.idProducto.nombreLargo}" />
	    					<input type="hidden" id="hidIdProducto" name="hidIdProducto" value="${grupoCilindroClDto.idProducto.idProducto}" />
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-4">
				  		<div class="form-group">
				    		<label for="numero">Cantidad de Cilindros (*)</label>
						    <input 
						    	type="text"  
						    	id="cantidad"
						    	name="cantidad"
		  					   	class="form-control"
		  					   	validate="[O]"
		  					   	value="${grupoCilindroClDto.cantidad}">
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
		 
	</body>
</html>