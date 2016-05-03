<%-- 
    Document   : modulo_datos_fotos
    Created on : 21/02/2014, 03:41:12 PM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosFotos.js" />" charset="utf-8"></script>	
    	<script type="text/javascript" src="<c:url value="/javascript/osinergmin/third-party/jqueryForm/jquery.form.js" />" charset="utf-8"></script>	
    	<style>
    	.fileUpload{
			width: 437px;
			height: 25px;
			opacity: 0;
			z-index: 5;
			position: absolute;
			top: 5;
			left: 300;
			cursor: pointer;
		}
    	</style>
    	
    	<script type="text/javascript">
    	
    	$("#formArchivo")
		.ajaxForm(
				{
					dataType : 'json',
					resetForm : true,
					success : function(data) {
						var mensaje;
						var resultado;
						//clearDiv('div_msje_archivo');
						if (data != null && data.error != null) {
							resultado=data.error;
							if (data.error) {
								mensaje=data.mensaje;				
								
							} else {
								if (data.intValue != undefined
										&& data.intValue != null) {
									nArchivos = data.intValue;
									
								}
								mensaje="";
								
							}
							fotos.enviarDatosFoto(resultado,mensaje);

						}
						
						
						
					}
				});

    	$("#formArchivoEdit")
		.ajaxForm(
				{
					dataType : 'json',
					resetForm : true,
					success : function(data) {
						var mensaje;
						var resultado;
						//clearDiv('div_msje_archivo');
						if (data != null && data.error != null) {
							resultado=data.error;
							if (data.error) {
								mensaje=data.mensaje;				
								
							} else {
								if (data.intValue != undefined
										&& data.intValue != null) {
									nArchivos = data.intValue;
									
								}
								mensaje="";
								
							}
							fotos.enviarDatosFotoEdit(resultado,mensaje);

						}
						
						
						
					}
				});

    	</script>
    </head>
    <body>
    	<fieldset>
<!--     		<legend>Fotos</legend> -->
			<div id="galFotos" style="margin:auto;">  
				<ul id="lstFotos">  
				</ul>  
			</div>
			<table class="tblFormulario menuItemEditar" ${claseModulosUnidad eq 'moduloDetalle' ? 'style="display:none;"' : ''}>
				<tr>
					<td style="width:50px;"><label for="txtRutaFoto">Foto:</label></td>
					<td><button id="btnNuevaFoto" type="button" title="Subir Foto" class="btnNuevo">Subir Foto</button></td>
				</tr>
			</table>
			<table id="gridFotos"></table>
			<ul id='contextMenuFotos'>
				<li><a id='linkVerFoto' data-icon='ui-icon-search' title='Ver Foto'>Detalle Foto</a></li>
				<li class='menuItemEditar'><a id='linkEditarFoto' data-icon='ui-icon-pencil' title='Editar Foto'>Editar Foto</a></li>
				<li class='menuItemEditar'><a id='linkEliminarFoto' data-icon='ui-icon-trash' title='Eliminar Foto'>Eliminar Foto</a></li>
				<!--  li class='menuItemEditar'><a id='linkDescargarFoto' data-icon='ui-icon-trash' title='Descargar Foto'>Descargar Foto</a></li-->
			</ul>
			<div id="dialogGaleria" title="Galeria">
	    		
			</div>
			<div id="dialogNuevaFoto" title="Nueva Foto" style="display: none;">
				
				<form id="formArchivo"  action="/siguoweb/pages/unidadSupervisada/moduloFotosUnidadSupervisada/subirArchivo"
						method="post" enctype="multipart/form-data" encoding="multipart/form-data" >
				
							<table>
								<tr>
								<td><label>Nombre Foto:</label></td>
									<td colspan="3">
									<input id="fileArchivo"   name="archivos[0]" placeholder="" value="" type="file" class="fileUpload" />
										
									<input id="file_name" type="text" value="" name="nombreArchivo" disabled="disabled" style="width:254px;">

									<td><button id="search_file" type="button" title="Seleccionar Foto" class="btnGuardar" style="width:165px;">Seleccionar Foto</button>
									<!--  button id="add_file" type="button" title="Agregar Archivo" class="btnGuardar" onclick="javascript:validarArchivo();" >Agregar</button> </td-->
									
								</tr>							
							
							</table>

					</form>				
				
				
				<form id="formNuevaFoto">
					<div id="divMensajeValidacionCreacionFoto" class="errorMensaje" tabindex='1' style="display: none"></div>
					<div style="margin:auto; display:table;">
					<input id="new_fotoPrincipal" type="hidden" name="fotoPrincipal" />
						<table>
				
							<tr>
								<td><label>Proceso(*):</label></td>
								<td>
									<select id="new_cboTipoDocumento" name="tipoProceso" validate="[O]">
										
									</select>
								</td>
								<td><label>Nro. Documento(*):</label></td>
								<td>
									<input id="new_txtNroDocumento" name="nroDocumento" type="text" maxlength="8" validate="[O]" />
								</td>
							</tr>
							<tr>
								<td><label>Título Foto(*):</label></td>
								<td colspan="3">
									<input id="new_txtTituloFoto" name="titulo" type="text" class="textoMayusculas" style="width:422px;" validate="[O]" />
								</td>
							</tr>
							<tr>
								<td><label>Fecha Captura(*):</label></td>
								<td>
									<input id="new_dtpFechaCaptura" name="fechaCaptura" type="text" validate="[O]"/>
								</td>
								<td><label>Foto Principal:</label></td>
								<td>
									<input id="new_chkFotoPrinciapl" type="checkbox" />
									<label for="new_chkFotoPrinciapl" class="checkbox"></label>
								</td>
							</tr>
							<tr>
				                <td><label>Descripción:</label></td>
				                <td colspan="3">
		                  			<textarea id="new_txtDescripcionFoto" name="comentario" class="textoMayusculas" rows="2" style="width: 422px;"></textarea>  
				                </td>
				            </tr>
				            <tr>
			                	<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
			            	</tr>
				            <tr>
								<td colspan="4" style="height:10px;"></td>
							</tr>
							<tr>
								<td colspan="4" class="botones">
									<button id="btnCrearFoto" type="button" title="Crear Foto" class="btnGuardar">Guardar</button>
									<button id="btnCerrarNuevaFoto" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
								</td>
							</tr>
						</table>
					</div>
				</form>
			</div>
			<div id="dialogConfirmacionNuevaFoto" title="Confirmación" style="display: none;">
			    <p> 
			    	<span class="ui-icon ui-icon-alert" id="icon"></span>
					<label id="mensaje"></label>
				</p>
				<div class="botones">
					<button id="btnConfirmacionNuevaFotoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	            	<button id="btnConfirmacionNuevaFotoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
	            </div>
			</div>
						
			<div id="dialogEditarFoto" title="Editar Foto" style="display: none;">
			
				<form id="formArchivoEdit"  action="/siguoweb/pages/unidadSupervisada/moduloFotosUnidadSupervisada/subirArchivoEdit"
						method="post" enctype="multipart/form-data" encoding="multipart/form-data" >
				
							<table>
							<tr>
								<td><label>Nombre Foto:</label></td>
								<td colspan="3">
									<input type="file" name="edt_archivos[0]" class="fileUpload">
									<input id="edt_file_name" type="text" value="" name="" disabled="disabled" style="width:254px;">
									<button id="edt_search_file" type="button" title="Seleccionar Foto" class="btnGuardar" style="width:165px;">Seleccionar Foto</button>
								<!-- <button id="add_file" type="button" title="Agregar Archivo" class="btnGuardar">Agregar</button> -->
								</td>
							</tr>
							</table>
				</form>			
				<form id="formEditarFoto">
					<div id="divMensajeValidacionEdicionFoto" class="errorMensaje" tabindex='1' style="display: none"></div>
					<div style="margin:auto; display:table;">
						<table>
							
							<tr>
							<td><input type="hidden" id="edt_idDocumentoAdjunto"  name ="idDocumentoAdjunto">
							<input id="edt_fotoPrincipal" type="hidden" name="fotoPrincipal" /></td>
							</tr>
							
							<tr>
								<td><label>Proceso(*):</label></td>
								<td>
									<select id="edt_cboTipoDocumento" name="tipoProceso" validate="[O]" >
									</select>
								</td>
								<td><label>Nro. Documento(*):</label></td>
								<td>
									<input id="edt_txtNroDocumento" name="nroDocumento" type="text" maxlength="8" validate="[O]" />
								</td>
							</tr>
							<tr>
								<td><label>Título Foto(*):</label></td>
								<td colspan="3">
									<input id="edt_txtTituloFoto" name="titulo" type="text"  class="textoMayusculas" style="width:422px;" validate="[O]" />
								</td>
							</tr>
							<tr>
								<td><label>Fecha Captura(*):</label></td>
								<td>
									<input id="edt_dtpFechaCaptura" name="fechaCaptura" type="text" validate="[O]"/>
								</td>
								<td><label>Foto Principal:</label></td>
								<td>
									<input id="edt_chkFotoPrinciapl" type="checkbox"/>
									<label for="edt_chkFotoPrinciapl" class="checkbox"></label>
								</td>
							</tr>
							<tr>
				                <td><label>Descripción:</label></td>
				                <td colspan="3">
		                  			<textarea id="edt_txtDescripcionFoto" name="comentario"  class="textoMayusculas" rows="2" style="width: 422px;"></textarea>  
				                </td>
				            </tr>
				            <tr>
			                	<td colspan="2" ><label class="obligatorio">(*) Campos Obligatorios</label></td>
			            	</tr>
				            <tr>
								<td colspan="4" style="height:10px;"></td>
							</tr>
							<tr>
								<td colspan="4" class="botones">
									<button id="btnEditarFoto" type="button" title="Crear Foto" class="btnGuardar">Guardar</button>
									<button id="btnCerrarEditarFoto" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
								</td>
							</tr>
						</table>
					</div>
				</form>
			</div>
			<div id="dialogConfirmacionEditarFoto" title="Confirmación" style="display: none;">
			    <p> 
			    	<span class="ui-icon ui-icon-alert icon"></span>
					<label id="edt_mensaje"></label>
				</p>
				<div class="botones">
					<button id="edt_btnConfirmacionNuevaFotoSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	            	<button id="edt_btnConfirmacionNuevaFotoNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
	            </div>
			</div>
			
			<div id="dialogVerFoto" title="Detalle Foto" style="display: none;">
				<form id="formVerFoto">
					<div style="margin:auto; display:table;">
						<table>
							<tr>
								<td><label>Nombre Foto:</label></td>
								<td colspan="3">
<!-- 									<input type="file" name="vw_archivos[0]" class="fileUpload"> -->
									<input id="vw_file_name" type="text" value="" name="" disabled="disabled" style="width:254px;">
<!-- 									<button id="vw_search_file" type="button" title="Seleccionar Foto" class="btnGuardar" style="width:165px;">Seleccionar Foto</button> -->
<!-- 									<button id="add_file" type="button" title="Agregar Archivo" class="btnGuardar">Agregar</button> -->
								</td>
							</tr>
							<tr>
								<td><label>Proceso(*):</label></td>
								<td>
									<select id="vw_cboTipoDocumento" disabled="disabled" name="tipoProceso">
									
									</select>
								</td>
								<td><label>Nro. Documento(*):</label></td>
								<td>
									<input id="vw_txtNroDocumento" name="titulo" type="text" disabled="disabled" value="${nroDocumento}"/>
								</td>
							</tr>
							<tr>
								<td><label>Título Foto(*):</label></td>
								<td colspan="3">
									<input id="vw_txtTituloFoto" name="titulo" type="text" style="width:422px;" disabled="disabled" value="${tiulo}"/>
								</td>
							</tr>
							<tr>
								<td><label>Fecha Captura(*):</label></td>
								<td>
									<input id="vw_dtpFechaCaptura" name="fechaCaptura" type="text" disabled="disabled" value="${fechaCaptura} }"/>
								</td>
								<td><label>Foto Principal:</label></td>
								<td>
									<input id="vw_chkFotoPrinciapl" type="checkbox"/>
									<label for="vw_chkFotoPrinciapl" class="checkbox"></label>
								</td>
							</tr>
							<tr>
				                <td><label>Descripción:</label></td>
				                <td colspan="3">
		                  			<textarea id="vw_txtDescripcionFoto" name="descripcion" rows="2" style="width: 422px;" disabled="disabled" value="${comentario}"></textarea>  
				                </td>
				            </tr>
				            <tr>
			                	<td colspan="2" ><label class="obligatorio">(*) Campos Obligatorios</label></td>
			            	</tr>
				            <tr>
								<td colspan="4" style="height:10px;"></td>
							</tr>
							<tr>
								<td colspan="4" class="botones">
<!-- 									<button id="btnVerFoto" type="button" title="Crear Foto" class="btnGuardar">Guardar</button> -->
									<button id="btnCerrarVerFoto" type="button" title="Salir" class="btnCancelar">Salir</button>
								</td>
							</tr>
						</table>
					</div>
				</form>
			</div>
    		<div id="dialogConfirmacionEliminarFoto" title="Confirmación" style="display: none;" class="dialog">
				<input type="hidden" class="hidden_idFotoSelected" ></input>
			    <p> 
			    	<span class="ui-icon ui-icon-alert" id="icon"></span>
					<label class="mensaje">¿Está seguro de eliminar la foto de la unidad?</label>
				</p>
				<div class="botones">
					<button type="button" id="btnEliminarFoto" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
		          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
		        </div>
			</div>
			
			
			  <div id="dialogConfirmacionDescargarFoto" title="Confirmación" style="display: none;" class="dialog">
				<input type="hidden" class="hidden_idFotoSelected2" ></input>
			    <p> 
			    	<span class="ui-icon ui-icon-alert" id="icon"></span>
					<label class="mensaje">¿Está seguro descargar la foto de la unidad?</label>
				</p>
				<div class="botones">
					<button type="button" id="btnDescargarFoto" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
		          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
		        </div>
			</div>
			
    	</fieldset>
    </body>
</html>