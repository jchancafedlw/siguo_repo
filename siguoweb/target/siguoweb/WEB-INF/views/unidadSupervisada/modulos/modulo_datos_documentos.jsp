<%-- 
    Document   : modulo_datos_documentos
    Created on : 13/01/2014, 03:41:12 PM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="<c:url value="/javascript/app/unidadSupervisada/modulos/moduloDatosDocumentos.js" />" charset="utf-8"></script>	
    </head> 
    <body>
    	<fieldset>   
<!-- 			<legend>Expedientes</legend> -->
			<table class="tblFormulario">
				<tr>
					<td style="width:70px;"><label>Expediente:</label></td>
					<td><button id="btnMostrarNuevaExpediente" type="button" title="Agregar Expediente" class="btnNuevo">Nuevo</button></td>
				</tr>
			</table>
			<table id="gridExpedientes"></table>
			<ul id='contextMenuExpedientes'>
				<li><a id='linkVerExpediente' data-icon='ui-icon-search' title='Ver Expediente'>Ver Expediente</a></li>
				<li class='menuItemEditar'><a id='linkEditarExpediente' data-icon='ui-icon-pencil' title='Editar Expediente'>Editar Expediente</a></li>
				<li class='menuItemEditar'><a id='linkEliminarExpediente' data-icon='ui-icon-trash' title='Eliminar Expediente'>Eliminar Expediente</a></li>
				<li><a id='linkVerDocumentosExpediente' data-icon='ui-icon-search' title='Ver Documentos'>Documentos</a></li>
			</ul>
			<br/>
		</fieldset>
		<div id="dialogDocumentosExpediente" title="Documentos de Expediente">
			<input type="hidden" id="mddde_index_expediente" />
			<table id="gridDocumentosExpediente"></table>
		</div>
		<div id="dialogArchivosDocumento" title="Archivos del Documento">			
			<table id="gridArchivosDocumento"></table>
		</div>
		<div id="dialogNuevoExpediente" title="Nuevo Expediente">
			<form id="formNuevoExpediente">
<!-- 				<input type="text" class="rutaNuevoExpediente" value="http://11.160.121.132:8180/siged-rest-old/remote/expediente/find/"  /> -->
				<div id="divMensajeValidacionExpediente" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">			
					<table>
						<tr>
			                <td style="width:150px;"><label>Nro. Expediente SIGED(*):</label></td>
			                <td>
	                     		<input id="new_txtNumeroExpediente" name="numero" type="text" validate="[O][SN]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
			                <td><label>Fecha Registro SIGED(*):</label></td>
			                <td>
	                  			<input id="new_dtpFechaIngresoExpediente" name="fechaIngreso" type="text" validate="[O][FECHA]" class="calendarxxx"/>
	                  			<label class="obligatorio">*</label>  
			                </td>
			            </tr>
						<tr>
							<td><label>Proceso: </label></td>
							<td style="width:250px;">
								<input id="new_aucProcesoExpedienteId" type="hidden" name="proceso.idMaestroColumna" />
								<input id="new_aucProcesoExpediente" name="proceso.descripcion" type="text" class="textoMayusculas"/>
							</td>	
						</tr>
			            <tr>
			                <td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
			            </tr>
						<tr>
							<td colspan="2" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="2" class="botones">
								<button id="btnCrearExpediente" type="button" title="Crear Expediente" class="btnGuardar">Guardar</button>
								<button id="btnCerrarNuevoExpediente" type="button" title="Cancelar" class="btnCancelar">Cancelar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionNuevoExpediente" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionNuevoExpedienteSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionNuevoExpedienteNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
		<div id="dialogVerExpediente" title="Detalle Expediente" class="dialog">
			<div style="margin:auto; display:table;">
				<table>
					<tr>
		                <td style="width:150px;"><label>Nro. Expediente SIGED:</label></td>
		                <td>
                     		<input id="det_txtNumeroExpediente" type="text" disabled="disabled"/>
		                </td>
		            </tr>
					<tr>
		                <td><label>Fecha Registro SIGED:</label></td>
		                <td>
                  			<input id="det_dtpFechaIngresoExpediente" type="text" disabled="disabled"/>
		                </td>
	            	</tr>
	            	<tr>
						<td><label>Proceso: </label></td>
						<td>
							<input id="det_txtProcesoDescripcion" type="text" disabled="disabled" class="textoMayusculas"/>
						</td>	
					</tr>
<!-- 	            	<tr> -->
<!-- 		                <td><label>Activo:</label></td> -->
<!-- 		                <td> -->
<!--                   			<input id="det_chkExpedienteActivo" type="checkbox" disabled="disabled"> -->
<!--                   			<label for="det_chkExpedienteActivo" class="checkbox"></label>   -->
<!-- 		                </td> -->
<!-- 		            </tr> -->
		            <tr>
	                	<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
	            	</tr>
					<tr>
						<td colspan="2" style="height:10px;"></td>
					</tr>
					<tr>
						<td colspan="2" class="botones">
							<button id="btnCerrarVerExpediente" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
						</td>
					</tr>
				</table>
			</div>
		</div>
		<div id="dialogEditarExpediente" title="Editar Expediente" class="dialog">
			<form id="formEditarExpediente">
				<div id="divMensajeValidacionExpedienteEditar" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div style="margin:auto; display:table;">
					<input id="edt_txtIndexExpediente" name="index" type="hidden"/>
					<input id="edt_txtIdExpediente" name="idDocuUnidadSup" type="hidden"/>
<!-- 					<input id="edt_txtProcesoDescripcion" name="proceso.descripcion" type="hidden"/> -->
					<table>
						<tr>
			                <td style="width:150px;"><label>Nro. Expediente SIGED(*):</label></td>
			                <td>
	                     		<input id="edt_txtNumeroExpediente" name="numero" type="text" validate="[O][SN]"/>
	                     		<label class="obligatorio">*</label>  
			                </td>
			            </tr>
						<tr>
			                <td><label>Fecha Registro SIGED(*):</label></td>
			                <td>
	                  			<input id="edt_dtpFechaIngresoExpediente" name="fechaIngreso" type="text" validate="[O][FECHA]"/>
	                  			<label class="obligatorio">*</label>  
			                </td>
			            </tr>
			            <tr>
							<td><label>Proceso: </label></td>
							<td style="width:250px;">
								<input id="edt_aucProcesoExpedienteId" type="hidden" name="proceso.idMaestroColumna"/>
								<input id="edt_aucProcesoExpediente" name="proceso.descripcion" type="text" class="textoMayusculas"/>
								<label class="obligatorio">*</label>
							</td>	
						</tr>
<!-- 			            <tr> -->
<!-- 		                <td><label>Activo:</label></td> -->
<!-- 			                <td> -->
<!-- 	                  			<input id="edt_chkExpedienteActivo" name="activo" type="checkbox"> -->
<!-- 	                  			<label for="edt_chkExpedienteActivo" class="checkbox"></label>   -->
<!-- 			                </td> -->
<!-- 			            </tr> -->
			            <tr>
		                	<td colspan="2" ><label id="obligatorio">(*) Campos Obligatorios</label></td>
		            	</tr>
						<tr>
							<td colspan="2" style="height:10px;"></td>
						</tr>
						<tr>
							<td colspan="2" class="botones">
								<button id="btnEditarExpediente" type="button" title="Editar Expediente" class="btnGuardar">Guardar</button>
								<button id="btnCerrarEditarExpediente" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
							</td>
						</tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dialogConfirmacionEditarExpediente" title="Confirmación" style="display: none;">
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="btnConfirmacionEditarExpedienteSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="btnConfirmacionEditarExpedienteNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div> 
		<div id="dialogConfirmacionEliminarExpediente" title="Confirmación" style="display: none;" class="dialog">
			<input type="hidden" id="dcee_idExpediente" ></input>
		    <p> 
		    	<span class="ui-icon ui-icon-alert" id="icon"></span>
				<label class="mensaje">¿Está Seguro de eliminar el Expediente?</label>
			</p>
			<div class="botones">
				<button type="button" class="btnSimple btnConfirmacionSi"><fmt:message key="comun.confirmacion.afirmativo" /></button>
	          	<button type="button" class="btnSimple btnConfirmacionNo"><fmt:message key="comun.confirmacion.negativo" /></button>
	        </div>
		</div>
    </body>
</html>
