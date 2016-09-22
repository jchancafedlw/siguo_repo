<%-- 
    Document   : index
    Created on : 27/07/2016, 11:22 AM
    Author     : dmedrano
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%> 
<!DOCTYPE html>
<html>
	<head>
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/balonesGLP/mntBalonesGLP.js" />" charset="utf-8"></script>
	   	<style>
			.contenedorBGLP {overflow:hidden;margin-left:1%;width:55%;}
			.display{display:none;}				
		</style>	
	</head>
	<body>
		<div class="contenedorBGLP">	
			<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" style="text-align:right;">
				<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoBalonGLP" title="Nuevo" onclick=""/>
			</div>   
			<div class="fila" style="margin-top:10px;"> 	
				<div id='gridContenedorBalonGLP' style="width:98%;"></div>
	    		<div id="divContextMenuBalonGLP"></div>
	    		<div id="divTagEnlacesBalonGLP" style="display:none;">
					<div id="divEnlaceTagVerBalonGLP">
						<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
			            <seg:enlaceTag id="linkVerBalonGLP"  code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Consultar</span>
					</div>
			       	<div id="divEnlaceTagEditarBalonGLP">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
			            <seg:enlaceTag id="linkEditarBalonGLP" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Editar</span>
			       	</div>
			       	<div id="divEnlaceTagEliminarBalonGLP">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarBalonGLP" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar</span>
					</div>
				</div>
			</div>
		</div>
		   
		
		<div id="dlgNuevoBalonGLP" title="Nuevo Balón GLP"  style="display:none" class=dialog >  
			<form id="balonGlpForm"> 
				<div id="divMensajeValidaFormMantBalonesGLP" class="errorMensaje" style="display: none"></div>
		      	<table class="centerTable" id="valvulaActuacionDtoTable" style="border-spacing:10px;">
	    		   	<tr>
						<td>
							<label>Rack N°: </label>
							<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada.idUnidadSupervisada" value="${idUnidadSupervisada}">
							<input type="hidden" id="idBalon" name="idBalon">
							<input type="hidden" id="txtCapadidadInicial" name="txtCapadidadInicial">							
							<input type="hidden" id="accionBalonGLP" name="accionBalonGLP">
						</td>
						<td>
							<input id="txtnumeroRack" type="text" name="numeroRack" value="${nuevoBalonDto.numeroRack}" style="width: 150px;" />
						</td>
					</tr>
    				<tr>
						<td>
							<label>Tipo de Cilindro (*):</label>
						</td>
						<td>
							<div>
                      			<select id="idProducto"  class="slct-medium" name="idProducto.idProducto" style="width: 220px;" >
                          		<option value="">--Seleccione--</option>
                          			<c:forEach items="${listadoProducto}" var="t">
                              		<option value='${t.idProducto}' selected>${t.nombreLargo} </option>
                          		</c:forEach>
                      			</select>
                					</div> 
						</td>
					</tr>
					<tr>
						<td>
							<label>Cantidad de balones (Max 24 unidades)(*)</label>
						</td>
						<td>
							<div id="idCantidadBalones">
								<input id="txtCantidadBalones" type="text" style="width: 150px;" name="cantidadBalones" validate="[O]" maxlength="2" value="${nuevoBalonDto.cantidadBalones}"/>
							</div>
							<p>
						</td>
				    </tr>						
				</table>
			</form>					
			<div class="txt-obligatorio">(*) Campos obligatorios</div>
			<div class="botones" style="margin-top: 15px;">
				<button id="btnGuardarBalonGLP" class="btn_a btn_small" type="button">Guardar</button>
				<button id="btnEditarBalonGLP" class="btn_a btn_small" type="button" style="style="display:none" >Guardar</button>
				<button id="btnCerrar" class="btnCloseDialog btn-azul btn-small" type="button">cerrar</button>
			</div>					
		</div> 
    </body>
</html>



