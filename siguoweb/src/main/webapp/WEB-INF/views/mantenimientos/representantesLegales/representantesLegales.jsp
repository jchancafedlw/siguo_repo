<!-- 
* Resumen                        
* Objeto                         : representantesLegales.jsp
* Descripción                    : Vista del mantenimiento de Representantes Legales.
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
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/representantesLegales/mntRepresentantesLegales.js" />" charset="utf-8"></script>
	   	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
	   	<style>	
			.contenedorRL {overflow:hidden;margin-left:1%;width:90%;}
			.display{display:none;}				
		</style>
	</head>
	<body>
		<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}">
    	<input type="hidden" id="accion" value="${accion}">
    	<div class="contenedorRL">		
			<div style="width: 708px;">
				<div id="botonesDerechaBomba" style="margin-bottom:10px;text-align:right;">
					<table>
		    			<tr class="horizontalTableSpacer"></tr>
		    		</table>
		    		<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" style="text-align: right;">
		    			<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoRepresentantesLegales" title="Nuevo" onclick=""/>
	        		</div>       
	        	</div>
	        </div>
        	<table id='gridContenedorRepresentantesLegales' style="width:98%;"></table>
	    	<div id="divContextMenuRepresentantesLegales"></div>    		
	   		<div id="divTagEnlacesRepresentantesLegales" style="display:none;">
				<div id="divEnlaceTagVerRepresentantesLegales">
				    <span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkVerRepresentantesLegales" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar</span>
				</div>
		       	<div id="divEnlaceTagEditarRepresentantesLegales">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarRepresentantesLegales" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarRepresentantesLegales">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarRepresentantesLegales" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar</span>
				</div>
			</div>
		</div>
	 	<div id="dialogMantenimientoRepresentantesLegales" class="dialog" style="display:none;">
			<div>
				<form id="RepresentantesLegalesForm"> 
				   	<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}">
				   	<input type="hidden" id="idEmpresaContacto" name="idEmpresaContacto" value="${idEmpresaContacto}">
			    	<div id="divMensajeValidacion" class="errorMensaje" style="display: none"  tabindex="1"></div>
			    	<table class="centerTable" id="empresaContactoDtoTable" style="border-spacing:8px;">
			    		<tr>
							<td>
								<label for="cmbTipoContacto">Tipo Representante(*): </label>
							</td>
							<td colspan="2">
								<select style="width: 240px;" id="cmbTipoContacto" name="idTipoContacto.idMaestroColumna"  validate="[O]">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaTipoRepresentante}" var="tb">
			                        	<option value='${tb.idMaestroColumna}' >${tb.descripcion}</option>
			                        </c:forEach>				
								</select>
							</td>
						</tr>
						<tr>
							<td>
								<label for="cmbTipoDcocumento">Tipo Documento(*): </label>									
							</td>
							<td>
								 <select style="width: 240px;" id="cmbtipoDocumentoIdentidad" name="tipoDocumentoIdentidad.idMaestroColumna" validate="[O]">
		                         <option value="">--Seleccione--</option>
		                         <c:forEach items="${listaTipoDocumento}" var="tb">
		                         	<option value='${tb.idMaestroColumna}'>${tb.descripcion}</option>
		                         </c:forEach>
	                      </select>
							</td>					
							<td>
								<label for="txtNroDocumentoRl">Numero de Documento(*): </label>
							</td>
							<td>
								<input   id="txtNroDocumentoRl" type="text" maxlength="0"  placeholder=""  validate="[O]" name="numeroDocIdentidad" style="width: 214px;">
							</td>
						</tr>
		    		   	<tr>
							<td>
								<label for="txtNombres">Nombres(*): </label>
							</td>
							<td>
								<input  id="txtNombres" type="text" name="nombre" validate="[O]" maxlength="100" style="width: 214px;"/>
							</td>
						</tr>
						<tr>
							<td>
								<label for="txtApellidoPaterno">Apellido Paterno(*): </label>
							</td>
							<td>
								<input  id="txtApellidoPaterno" type="text" name="apellidoPaterno"    validate="[O]" maxlength="50" style="width: 214px;"/>
							</td>
						
							<td>
								<label for="txtApellidoMaterno">Apellido Materno: </label>
							</td>
							<td>
								<input id="txtApellidoMaterno" type="text" name="apellidoMaterno"  maxlength="50" style="width: 214px;"/>
							</td>
						</tr>
						<tr>
							<td>
								<label>Nombres  Completos: </label>
							</td>
							<td colspan="3">
								<input  id="txtNombresCompletosRl" type="text" name="nombreCompletoArmado" style="width: 612px;" disabled />
							</td>
						</tr>
						<tr>
							<td>
								<label for="txtTelefonoPersonal">Tel&eacute;fono Personal: </label>
							</td>
							<td>
								<input  id="txtTelefonoPersonal" type="text" name="telefonoPersonal" placeholder="Número de 9 dígitos"   minlength="9" maxlength="9" style="width: 214px;"/>
							</td>
							<td>
								<label  for="txtTelefonoContacto">Tel&eacute;fono Contacto(*): </label>
								
							</td>
							<td>
								<input id="txtTelefonoContacto" type="text" name="telefonoContacto" validate="[O]" placeholder="Número de 9 dígitos"  minlength="9"  maxlength="9" style="width: 214px;"/>
							</td>
						</tr>
						<tr>
							<td>
								<label for="txtCorreo">Correo Electr&oacute;nico(*): </label>
								
							</td>
							<td colspan="3">
								<input id="txtCorreo" type="text" name="correoElectronico" style="width: 612px;" validate="[CORREO][O]" placeholder="alguien@ejemplo.com" maxlength="50"/>
							</td>
						</tr>
					</table>
				</form>					
			</div>
			<div class="txt-obligatorio">(*) Campos obligatorios</div>
			<div class="botones" style="margin-top: 15px;">				
				<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarRepresentantesLegales" title="Guardar" onclick=""/>				
				<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarRepresentantesLegales" title="Guardar" onclick=""/>
				<input id="btnCerrarMantRepresentanteLegal" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
			</div>			
		</div>		
    </body>
</html>