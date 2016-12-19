<!-- 
* Resumen                        
* Objeto                         : datosContacto.jsp
* Descripción                    : Vista del mantenimiento de Datos del contacto.
* Fecha de Creación      		 : 13/08/2016
* PR de Creación            	 : OSINE_SFS-598
* Autor                          : Daniel Cuse          
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
 -->

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%> 
<!DOCTYPE html>
<html>
	<head>
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/datosContacto/mntDatosContacto.js" />" charset="utf-8"></script>
	   	<style>
			.display{display:none;}				
		</style>
	   	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
	</head>
	<body>
		<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}">
    	<input type="hidden" id="accion" value="${accion}">
    	<div style="width: 1240px;margin-left:1%;">			
			<div style="width:772px;">
				<div id="botonesDerechaBomba" style="margin-bottom:10px;text-align:right;">
					<table>
		    			<tr class="horizontalTableSpacer"></tr>
		    		</table>
	        	<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" style="text-align:right;">
		        	<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoDatosContacto" title="Nuevo" onclick=""/>
			</div>
	        	</div>
        	</div>        	
        	<table id='gridContenedorDatosContactos' style="width:98%;"></table>
    		<div id="divContextMenuDatosContactos"></div>    		
    		<div id="divTagEnlacesDatosContacto" style="display:none;">
				<div id="divEnlaceTagVerDatosContacto">
				    <span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkVerDatosContacto" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar</span>
				</div>
		       	<div id="divEnlaceTagEditarDatosContacto">
		       	   <span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarDatosContacto" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarDatosContacto">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarDatosContacto" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar</span>
				</div>
			</div>
		</div>
	 	<div id="dialogMantenimientoDatosContacto" class="dialog" style="display:none;">  
			<div>
				<form id="DatosContactoForm"> 
				   <input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}">
				   <!-- <input type="text" id="idEmpresaContacto" name="idEmpresaContacto" value="${idEmpresaContacto}">-->  
				   <input type="hidden" id="idEmpresaContactoDC" name="idEmpresaContacto">
			    	
			    	<div id="divMensajeValidacionContacto" class="errorMensaje" style="display: none"  tabindex="1"></div>
			    	<table class="centerTable" id="empresaContactoDtoTable" style="border-spacing:10px;">
		    		   	<tr>
							<td>
								<label for="txtNombres">Nombres(*): </label>
							</td>
							<td>
								<input id="txtNombresDc" type="text" name="nombre"  style="width: 150px;" validate="[O]" maxlength="100"/>
							</td>
						</tr>
						<tr>
							<td>
								<label for="txtApellidoPaterno">Apellido Paterno(*): </label>
								
							</td>
							<td>
								<input id="txtApellidoPaternoDc" type="text" name="apellidoPaterno"  style="width: 150px;" validate="[O]" maxlength="50"/>
							</td>
						
							<td>
								<label for="txtApellidoMaterno">Apellido Materno: </label>
							
								
							</td>
							<td>
								<input id="txtApellidoMaternoDc" type="text" name="apellidoMaterno"  style="width: 150px;" maxlength="50"/>
							</td>
						</tr>
						<tr>
							<td>
								<label>Nombres  Completos: </label>
								
							</td>
							<td colspan="3">
								<input id="txtNombresCompletosDc" type="text" name="nombreCompletoArmado" style="width: 443px;" disabled />
							</td>
						</tr>
						<tr>
							<td>
								<label for="txtTelefonoContactoDc">Tel&eacute;fono: </label>
								
							</td>
							<td>
								<input id="txtTelefonoContactoDc" type="text" name="telefonoContacto" placeholder="Número de 9 dígitos"  style="width: 150px;" minlength="9" maxlength="9"/>
							</td>
						</tr>
						<tr>
							<td>
								<label for="txtCorreoDc">Correo Electr&oacute;nico: </label>
								
							</td>
							<td colspan="3">
								<input id="txtCorreoDc" type="text" name="correoElectronico" style="width: 443px;" validate="[CORREO]" placeholder="alguien@ejemplo.com" maxlength="50"/>
							</td>
						</tr>
						<tr>
							<td>
								<label>Cargo : </label>
								
							</td>
							<td>
								<input id="txtCargoDc" type="text" name="cargo"  style="width: 150px;" maxlength="150"/>
							</td>
						</tr>
					</table>						
				</form>
			</div>		
			<div class="txt-obligatorio">(*) Campos obligatorios</div>
			<div class="botones" style="margin-top: 15px;">
				<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarDatosContacto" title="Guardar" onclick=""/>				
				<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarDatosContacto" title="Guardar" onclick=""/>
				<input id="btnCerrarMantDatosContacto" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">									
			</div>
		</div>		
    </body>
</html>
