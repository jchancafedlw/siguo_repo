<%-- 
    Document   : creacionDetalleEdicion
    Created on : 06/02/2014, 06:08:25 PM
    Author     : ttorres
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<html>
	<head>
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/direcciones/dialog/creacionDetalleEdicion.js" />' charset="utf-8"></script>
	</head>
	<body>
		<input id="idDialogCreacionDetalleEdicionDireccion" type="hidden" value="${idDialog}">
		<input id="listenerJsDialogCreacionDetalleEdicionDireccion" type="hidden" value="${listenerJS}">
		<input id="tituloDialogCreacionDetalleEdicionDireccion" type="hidden" value="${tituloDialog}">
		<input id="claseDialogCreacionDetalleEdicionDireccion" type="hidden" value="${claseDialog}">
		<input id="claseDireccion" type="hidden" value="${claseDireccion}">
		<div id="${idDialog}">
			<form id="formCreacionDetalleEdicionDireccion${claseDireccion}">
				<div id="divMensajeValidacionDireccionEmpresa${claseDireccion}" class="errorMensaje" tabindex='1' style="display: none"></div>
				<div>
					<input name="idDireccion" value="${direccion.idDireccion}" type="hidden"/>					
					<input name="index" value="${direccion.index}" type="hidden"/>
					<input id="cde_txtDescripcionTipoDireccion" name="tipoDireccion.descripcion" value="${direccion.tipoDireccion.descripcion}" type="hidden"/>
					<input id="cde_txtDescripcionTipoVia" name="tipoVia.descripcion" value="${direccion.tipoVia.descripcion}" type="hidden"/>
					<input id="cde_txtNombreDepartamento" name="departamento.nombre" value="${direccion.departamento.nombre}" type="hidden"/>
					<input id="cde_txtNombreProvincia" name="provincia.nombre" value="${direccion.provincia.nombre}" type="hidden"/>
					<input id="cde_txtNombreDistrito" name="distrito.nombre" value="${direccion.distrito.nombre}" type="hidden"/>
					<input name="estado" value="${direccion.estado}" type="hidden"/>
					<table class="centerTable">
						<tr>
							<td><label>Tipo Dirección(*):</label></td>
			  				<td>			  					
			  					<select	id="cde_cmbTiposDireccion" name="tipoDireccion.idMaestroColumna" style="width:200px;" validate="[O]">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaTiposDireccion}" var="tdir">
										<option value="${tdir.idMaestroColumna}"
											${direccion.tipoDireccion.idMaestroColumna == tdir.idMaestroColumna ? 'selected="selected"' : ''}>${tdir.descripcion}</option>
									</c:forEach>
								</select>
			  				</td>
						</tr>
					</table>
					<fieldset>
						<legend>Ubicación</legend>
						<table class="centerTable">
							<tr class="horizontalTableSpacer"></tr>
							<tr>							
								<td><label>Departamento(*):</label></td>
				  				<td>
									<select	id="cde_cmbDepartamentos" name="departamento.idDepartamento" style="width:150px;" validate="[O]">
										<option value="">--Seleccione--</option>
										<c:forEach items="${listaDepartamentos}" var="dep">
											<option value="${dep.idDepartamento}"
												${direccion.departamento.idDepartamento == dep.idDepartamento ? 'selected="selected"' : ''}>${dep.nombre}</option>
										</c:forEach>
									</select>
				  				</td>
				  				<td><label>Provincia(*):</label></td>
				  				<td>
									<select	id="cde_cmbProvincias" name="provincia.idProvincia" style="width:150px;" validate="[O]">
										<option value="">--Seleccione--</option>
										<c:forEach items="${listaProvincias}" var="prov">
											<option value="${prov.idProvincia}"
												${direccion.provincia.idProvincia == prov.idProvincia ? 'selected="selected"' : ''}>${prov.nombre}</option>
										</c:forEach>
									</select>
				  				</td>
				  				<td><label>Distrito(*):</label></td>
				  				<td>
									<select	id="cde_cmbDistritos" name="distrito.idDistrito" style="width:150px;" validate="[O]">
										<option value="">--Seleccione--</option>
										<c:forEach items="${listaDistritos}" var="dist">
											<option value="${dist.idDistrito}"
												${direccion.distrito.idDistrito == dist.idDistrito ? 'selected="selected"' : ''}>${dist.nombre}</option>
										</c:forEach>
									</select>
				  				</td>
							</tr>
							<tr class="horizontalTableSpacer"></tr>
						</table>
					</fieldset>
					<fieldset>
						<legend>Dirección</legend>
						<table class="centerTable">		
							<tr class="horizontalTableSpacer"></tr>										
				  			<tr>
				  				<td><label>Tipo Vía (*):</label></td>
				  				<td>
							 		<select id="cde_cmbTipoVia" name="tipoVia.idMaestroColumna" style="width: 150px;" validate="[O]">
										<option value="">--Seleccione--</option>
										<c:forEach items="${listaTiposVia}" var="tv">
											<option value="${tv.idMaestroColumna}"
												${direccion.tipoVia.idMaestroColumna == tv.idMaestroColumna ? 'selected="selected"' : ''}>${tv.descripcion}</option>
									    </c:forEach>
								  	</select>
				  				</td>
<!-- 				  				<td><label>Nombre Vía:</label></td> -->
				  				<td colspan="2" class="celdaNombreLargo" style="padding-right: 36px;">
				  					<input id="cde_txtNombreVia" type="text" name="descripcionVia" placeholder="Nombre Vía (*)" value="${direccion.descripcionVia}" style="width: 100%;" validate="[O]" class="textoMayusculas"/>
			  					</td>
			  					<td><label>Número :</label></td>
				  				<td>
				  					<input id="cde_txtNumeroVia" type="text" name="numeroVia" value="${direccion.numeroVia}" style="width: 80px;" maxlength="8" validate="[SN]"/>
			  					</td>
				  			</tr>
				  			<tr>				  							  			
				  				<td><label>Interior :</label></td>
				  				<td>
				  					<input id="cde_txtInterior" type="text" name="interior" value="${direccion.interior}" style="width: 80px;" maxlength="8" class="textoMayusculas"/>
			  					</td>
			  					<td><label>Manzana :</label></td>
				  				<td>
				  					<input id="cde_txtManzana" type="text" name="manzana" value="${direccion.manzana}" style="width: 80px;" maxlength="4" class="textoMayusculas"/>
			  					</td>
				  				<td><label>Lote :</label></td>
				  				<td>
				  					<input id="cde_txtLote" type="text" name="lote" value="${direccion.lote}" style="width: 80px;"  maxlength="4" class="textoMayusculas"/>
			  					</td>
				  			</tr>
				  			<tr>
				  				<td><label>Kilometro :</label></td>
				  				<td>
				  					<input id="cde_txtKilometro" type="text" name="kilometro" value="${direccion.kilometro}" style="width: 80px;" maxlength="4" validate="[SN]"/>
			  					</td>
				  				<td><label>Block :</label></td>
				  				<td>
				  					<input id="cde_txtBlock" type="text" name="blockChalet" value="${direccion.blockChalet}" style="width: 80px;" maxlength="3" class="textoMayusculas"/>
			  					</td>
			  					<td><label>Etapa :</label></td>
				  				<td>
				  					<input id="cde_txtEtapa" type="text" name="etapa" value="${direccion.etapa}" style="width: 80px;" maxlength="4" class="textoMayusculas"/>
			  					</td>
				  					
				  			</tr>
				  			<tr>
				  				
				  				<td><label>Número Dpto :</label></td>
				  				<td>
				  					<input id="cde_txtNumeroDpto" type="text" name="numeroDepartamento" value="${direccion.numeroDepartamento}" maxlength="8" style="width: 80px;" />
			  					</td>
				  				<td><label>Urbanización :</label></td>
				  				<td colspan="3" style="padding-right: 16px;"><input id="cde_txtUrbanizacion" type="text" name="urbanizacion" style="width: 100%; " maxlength="30"  value="${direccion.urbanizacion}" class="textoMayusculas"/></td>
				  			</tr>
				  			<tr>
				  				<td><label>Dirección completa :</label></td>
				  				<td colspan="5" style="padding-right: 16px;">
				  					<input id="cde_txtDireccionCompleta" type="text" style="width: 100%;" class="textoMayusculas" name="direccionCompleta" maxlength="500" value="${direccion.direccionCompleta}"/>
				  				</td>
				  			</tr>
				  			<tr>
				  				<td><label>Referencia :</label></td>
				  				<td colspan="5" style="padding-right: 16px;">
				  					<textarea id="cde_txtReferenciaDireccion" name="referencia" rows="2" style="width:100%;" maxlength="200" class="textoMayusculas">${direccion.referencia}</textarea>
				  				</td>
				  			</tr>
<!-- 				  			<tr class="activo" style="display: none;"> -->
<!-- 								<td><label>Activo:</label></td> -->
<!-- 				                <td colspan="3"> -->
<%-- 		                  			<input id="cde_chkDireccionActiva" type="checkbox" name="direccion.activo" ${direccion.activo == 'SI' ? 'checked' : ''}> --%>
<!-- 		                  			<label for="cde_chkDireccionActiva" class="checkbox"></label>   -->
<!-- 				                </td> -->
<!-- 				            </tr> -->
				  			<tr>
								<td colspan="6" style="height:10px;" id="obligatorio">(*) Campos Obligatorios</td>
							</tr>											
							<tr class="horizontalTableSpacer"></tr>
						</table>
					</fieldset>
					<table class="centerTable">
						<tr class="horizontalTableSpacer"></tr>
						<tr>
							<td colspan="6" class="botones">
								<button id="cde_btnGuardarDireccion" type="button" title="CrearDireccion" class="btnGuardar">Guardar</button>
								<button id="cde_btnCerrarDlgDireccion" type="button" title="Cerrar" class="btnCancelar">Cerrar</button>
							</td>
						</tr>
						<tr class="horizontalTableSpacer"></tr>
					</table>
				</div>
				<div class="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
			</form>
		</div>
		<div id="dlgConfirmacion${idDialog}" title="Confirmación">
		    <p> 
		    	<span class="ui-icon ui-icon-alert"></span>
				<label id="mensaje"></label>
			</p>
			<div class="botones">
				<button id="cde_btnConfirmacionGuardarDireccionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
            	<button id="cde_btnConfirmacionGuardarDireccionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
		</div>
<!-- 		<div id="dlgMaps" title="Seleccionar Punto" style="text-align: center;"> -->
<!--    			<img width="700" height="300" src="/siguoweb/images/maps.png" />    -->
<!-- 	 		<div> -->
<!-- 		    	<button id="btnSeleccionPunto" title="Cancelar" type="button" class="btnCancelar"> -->
<!-- 		     		Selecionar punto -->
<!-- 		    	</button> -->
<!-- 	   		</div> -->
<!-- 	  	</div> -->
	</body>
</html>