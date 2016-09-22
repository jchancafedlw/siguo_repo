<!--  
* Resumen		
* Objeto			: direccionAgente.jsp
* Descripción		: Deseño de formulario direccionAgente
* Fecha de Creación	: 16/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS9
* Autor				: kperezm
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%> 
<!DOCTYPE html>
<html>
	<head>
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/direccionAgente/mantenimientoDireccionAgente.js" />" charset="utf-8"></script>
		<style>	
			.contenedorMantDA {overflow:hidden;margin:0 auto;width:100%;}			
			.divIzqMantDA{float:left; width:33%;text-align:left;padding: 0;}
			.divDerMantDA{float:right;width:33%;text-align:left;}
			.divCentMantDA{display:inline-block;width:33%;text-align:left;}
			.divInfMantDA{float:left;width:100%;}
			.leftDA{margin-left:5px;}
			.display{display:none;}	

		</style>
	</head>
	<body>
		<div class="contenedorMantDA">
			<form id="frmMantDireccionUnidadSupervisada">
				<div id="divMensajeValidaFormMantDireccionUnidadSupervisada" class="errorMensaje" style="display: none"></div>
				<input type="hidden" id="accionDireccionUnidadSupervisada" name="accionDireccionUnidadSupervisada" value="${accionDireccionUnidadSupervisada}" />
				<input type="hidden" id="idDireccionUnidadSupervisadaMant" name="idDireccionUnidadSupervisadaMant" value="${direccionAgente.idDirccionUnidadSuprvisada}" />
 				<input type="hidden" id="idDepartamentoDireccionUnidadSupervisada" name="idDepartamentoDireccionUnidadSupervisada" value="${direccionAgente.departamento.idDepartamento}" />
 				<input type="hidden" id="idProvinciaDireccionUnidadSupervisada" name="idProvinciaDireccionUnidadSupervisada" value="${direccionAgente.provincia.idProvincia}" />
				<input type="hidden" id="idDistritoDireccionUnidadSupervisada" name="idDistritoDireccionUnidadSupervisada" value="${direccionAgente.distrito.idDistrito}" />
				<input type="hidden" id="idUnidadSupervisadaDireccion" name="idUnidadSupervisada" value="${idUnidadSupervisada}" />
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm"></div>
			         </div>
			         <div class="divDerMantDA"> 
			         	<div class="filaForm"></div>           
			         </div>
			         <div class="divCentMantDA">
			             <div class="filaForm">
			            	<div class="lbl-small"><label>Tipo Direcci&oacute;n(*):</label></div>
		                	<div class="slct-medium leftDA">
		                    	<select id="cmbTipoDireccionDUS" name="idTipoDireccion" validate="[O]">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaTipoDireccion}" var="td">
										<option value="${td.idMaestroColumna}"
										${direccionAgente.idTipoDireccion.idMaestroColumna == td.idMaestroColumna ? 'selected="selected"' : ''}>${td.descripcion}</option>
									</c:forEach>
								</select>
		                 	</div>
			             </div>	
			         </div>
				</div>
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			            	<div class="lbl-small"><label>Departamento(*):</label></div>
		                	<div class="slct-medium leftDA">
		                    	<select id="cmbDepartamentoDUS" name="idDepartamento" validate="[O]">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDepartamentosDU}" var="dep">
								 		<option value="${dep.idDepartamento}" 
								 		${direccionAgente.departamento.idDepartamento == dep.idDepartamento ? 'selected="selected"' : ''}>${dep.nombre}
										</option>
									</c:forEach>
								</select>
		                 	</div>
			             </div>	
			         </div>
			         <div class="divDerMantDA">
			         	<div class="filaForm">
			            	<div class="lbl-small"><label>Distrito(*):</label></div>
		                	<div class="slct-medium leftDA">
		                    	<select id="cmbDistritoDUS" name="idDistrito" validate="[O]">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDistritos}" var="dist">
										<option value="${dist.idDistrito}">${dist.nombre}</option>
									</c:forEach>
								</select>
		                 	</div>
			             </div>		             
			         </div>
			         <div class="divCentMantDA">
			             <div class="filaForm">
			            	<div class="lbl-small"><label>Provincia(*): </label></div>
		                	<div class="slct-medium leftDA">
		                    	<select id="cmbProvinciaDUS" name="idProvincia" validate="[O]">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaProvincias}" var="prov">
										<option value="${prov.idProvincia}">${prov.nombre}</option>
									</c:forEach>
								</select>
		                 	</div>
			             </div>	
			         </div>
				</div>
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			            	<div class="lbl-small"><label>Tipo V&Iacute;a(*):</label></div>
		                	<div class="slct-medium leftDA">
		                    	<select id="cmbTipoViaDUS" name="idTipoVia.idMaestroColumna" validate="[O]">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaTipoVia}" var="tv">
										<option value="${tv.idMaestroColumna}" 
										${direccionAgente.idTipoVia.idMaestroColumna == tv.idMaestroColumna ? 'selected="selected"' : ''}>${tv.descripcion}</option>
									</c:forEach>
								</select>
		                 	</div>
			             </div>	
			         </div>
			         <div class="divCentMantDA">
						<div class="filaForm">
			                 <div class="ipt-medium leftDA">
		                     	<input id="txtNombreViaDUS" placeholder="Nombre V&iacute;a (*)" name="descripcionVia" style="width:250px;" maxlength="60" type="text" value="${direccionAgente.descripcionVia}" validate="[O]" />
			                 </div>
		             	</div>
					</div>
			         <div class="divDerMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>N&uacute;mero:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtnumeroViaDUS" name="numeroVia" maxlength="8" type="text" value="${direccionAgente.numeroVia}" />
			                 </div>
		             	</div>
					</div>
				</div>
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Interior:</label></div>
			                 <div class="ipt-medium leftDA">
 			                     <input id="txtInteriorDUS" name="interior" maxlength="8" type="text" value="${direccionAgente.interior}" />
			                 </div>
	             		</div>
					</div>						
					<div class="divDerMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Lote:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtLoteDUS" name="lote" maxlength="4" type="text" value="${direccionAgente.lote}" />
			                 </div>
		             	</div>
					</div>
		             <div class="divCentMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Manzana:</label></div>
			                 <div class="ipt-medium leftDA">
		                     <input id="txtManzanaDUS" name="manzana" maxlength="4" type="text" value="${direccionAgente.manzana}" />
			                 </div>
		             	</div>
					</div>	
				</div>
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Kil&oacute;metro:</label></div>
			                 <div class="ipt-medium leftDA">
 			                     <input id="txtKilometroDUS" name="kilometro" type="text" value="${direccionAgente.kilometro}" /> 
			                 </div>
	             		</div>
					</div>						
					<div class="divDerMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Etapa:</label></div>
			                 <div class="ipt-medium leftDA">
 			                     <input id="txtEtapaDUS" name="etapa" maxlength="4" type="text" value="${direccionAgente.etapa}" />
			                 </div>
		             	</div>
					</div>
		             <div class="divCentMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Block:</label></div>
			                 <div class="ipt-medium leftDA">
 			                     <input id="txtBlockDUS" name="blockChalet" maxlength="3" type="text" value="${direccionAgente.blockChalet}" />
			                 </div>
		             	</div>
					</div>	
				</div>
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>N&uacute;mero Dpto:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtNumeroDepartamentoDUS" name="numeroDepartamento" maxlength="8" type="text" value="${direccionAgente.numeroDepartamento}" />
			                 </div>
	             		</div>
					</div>
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Urbanizaci&oacute;n:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtUrbanizacionDUS" name="urbanizacion" maxlength="30" type="text" style="width:450px;" value="${direccionAgente.urbanizacion}" />
			                 </div>
	             		</div>
					</div>
				</div>
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Direcci&oacute;n Completa:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtDireccionCompletaDUS" name="direccionCompleta" maxlength="500" type="text" style="width:740px;" value="${direccionAgente.direccionCompleta}" disabled/>
			                 </div>
	             		</div>
					</div>
				</div>
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small" style="vertical-align:top;margin-top:6px;"><label>Referencia:</label></div>
			                 <div class="ipt-medium leftDA">
		                  		 <textarea id="txtReferenciaDUS" maxlength="200" name="referencia" rows="5" style="width:740px;"  maxlength="200">${direccionAgente.referencia}</textarea>
			                 </div>
	             		</div>
					</div>
				</div>
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Tel&eacute;fono 1:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtTelefonoUnoDUS" name="telefono1" maxlength="30" type="text" value="${direccionAgente.telefono1}" />
			                 </div>
	             		</div>
					</div>						
					<div class="divDerMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Tel&eacute;fono 3:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtTelefonoTresDUS" name="telefono3" maxlength="30" type="text" value="${direccionAgente.telefono3}" />
			                 </div>
		             	</div>
					</div>
		             <div class="divCentMantDA">
		             	<div class="filaForm">
			                 <div class="lbl-small"><label>Tel&eacute;fono 2:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtTelefonoDosDUS" name="telefono2" maxlength="30" type="text" value="${direccionAgente.telefono2}" />
			                 </div>
		             	</div>						
					</div>	
				</div>
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Fax:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtFaxDUS" name="fax" maxlength="9" type="text" value="${direccionAgente.fax}" />
			                 </div>
	             		</div>
					</div>						
					<div class="divDerMantDA">
					</div>
		             <div class="divCentMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Correo Electr&oacute;nico:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtCorreoDUS" name="correoElectronico" style="width:450px;" placeholder="alguien@ejemplo.com" maxlength="100" type="text" value="${direccionAgente.correoElectronico}" validate ="[CORREO]"/>
			                 </div>
		             	</div>
					</div>	
				</div>			
				<div class="divInfMantDA">
					<div class="divIzqMantDA">
						<div class="filaForm">
							<label style="font-size:20px; font-weight: bold; color:#002c53;">Coordenadas:</label>
							<input type="hidden" id="idCoordenadaDA" value="${coordenadaAgente.idCoordenada}" />							
						</div>
					</div>
				</div>
				<div class="divInfMantVA">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"></div>
			                 <div class="ipt-medium leftDA">
		                     	<div style="width:522px;" id="divRadioTipoCoordenada">
				                 	<c:forEach items="${listaTipoCoordenada}" var="tc">
					                 	<div style="width:200px;">					                 		
					                 		<input id="${tc.idMaestroColumna}" type="radio" name="tipoCoordenada" codigo="${tc.codigo}" 
				                 				${coordenadaAgente.tipoCoordenada.idMaestroColumna == tc.idMaestroColumna ? 'checked' : ''}>
					                 		<label for="${tc.idMaestroColumna}" class="radio">Coordenada ${tc.descripcion}</label>				                 						                 		
					                 	</div>
				                 	</c:forEach>
			                 	</div>
			                 </div>
	             		</div>
					</div>
				</div>
				<div class="divInfMantDA" style="margin-left: 20px;">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>X:</label></div>
			                 <div class="ipt-medium leftDA">
			                 	 <input type="hidden" id="idPuntoDA" value="${puntoAgente.idPunto}" />
			                     <input id="txtPuntoX" name="coordenadaX" maxlength="20" type="text" value="${puntoAgente.coordenadaX}" />
			                 </div>
			                 <div id="idMsjeLatitud"></div>
	             		</div>
					</div>
					<div class="divDerMantDA">
						<div class="filaForm">
		             	</div>
					</div>
		             <div class="divCentMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Y:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtPuntoY" name="coordenadaY" maxlength="20" type="text" value="${puntoAgente.coordenadaY}" />
			                 </div>
		             	</div>
					</div>	
				</div>
				<div class="divInfMantDA" style="margin-left: 20px;">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Zona:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtZonaPunto" name="" maxlength="50" type="text" value="${puntoAgente.zonautm}" />
			                 </div>
	             		</div>
					</div>
						
					<div class="divDerMantDA">
						<div class="filaForm">
		             	</div>
					</div>
		             <div class="divCentMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Banda:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtBandaPunto" name="" maxlength="1" type="text" value="${puntoAgente.bandautm}" />
			                 </div>
		             	</div>
					</div>	
				</div>
				<div class="divInfMantDA" style="margin-left: 20px;">
					<div class="divIzqMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Northing:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtNorthingPunto" name="norteutm" maxlength="50" type="text" value="${puntoAgente.norteutm}" />
			                 </div>
	             		</div>
					</div>						
					<div class="divDerMantDA">
						<div class="filaForm">
		             	</div>
					</div>
		             <div class="divCentMantDA">
						<div class="filaForm">
			                 <div class="lbl-small"><label>Easting:</label></div>
			                 <div class="ipt-medium leftDA">
			                     <input id="txtEastingPunto" name="esteutm" maxlength="50" type="text" value="${puntoAgente.esteutm}" />
			                 </div>
		             	</div>
					</div>	
				</div>
			</form>
		</div>
		<div class="txt-obligatorio" style="margin-left:5%;margin-top: 10px;">(*) Campos obligatorios</div> 
		<div class="botones" style="margin-top: 15px;">
			<c:if test="${accionDireccionUnidadSupervisada=='insertar'}">
				<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarDirecAgente" title="Guardar" onclick=""/>
			</c:if>
			<c:if test="${accionDireccionUnidadSupervisada=='modificar'}">
				<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarDirecAgente" title="Guardar" onclick=""/>
			</c:if>
            <input id="btnCerrarMantDirecAgente" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>				 	
     </body>
</html>