<%-- 
    Document   : busqueda
    Created on : 16/10/2013, 11:20:15 AM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Inicio"
	scrollPanelTitle="Mantenimiento de Unidades supervisadas">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src="/siguoweb/javascript/app/unidadSupervisada/mantenimiento/busqueda.js" charset="utf-8"></script>
	   	<style>
			div.ui-jqgrid.ui-widget.ui-widget-content  {	
				/* OSINE_SFS-598 - RSIS 04 - Inicio */		    
				/* margin-left: 15px; */
			    /* OSINE_SFS-598 - RSIS 04 - Fin */		
			}	   						   				   																
			#busquedaAvanzadaUnidadSuperisada tr td.celdaNombreLargo {
				padding-right: 18px;
			}																		
			#dialogCrearUnidadSupervisada .treeContainer,#dialogBuscarActividad .treeContainer
			{
				height: 300px;
				width: 800px;
				overflow: auto;
			}
			
			.divAlert {
				  border:1px solid #E5E510;
				  heigth: 35px;
				  width: 200px;
				  background: #F5F6CE;
				 /* padding:3px 3px 3px 3px;*/
				 text-align:center;
				  color:red;
				  font-size:12px;
				  font-weight:bold;
				 }
		</style>	
	</jsp:attribute>
	<jsp:attribute name="bodyArea">
	
	    <input id="ruta"    type="hidden" value="/findUnidadSupervisada"/>
	    <input id="metodo"  type="hidden" value="POST"/>	
	    <input id="rolName" type="hidden" value="${sessionScope.identificadorRol}"/>
	    <input id="AlertFechaD" type="hidden" value="off"/>
	    		    					 		
  		<fieldset id="busquedaSimpleUnidadSuperisada" class="busqueda">
			<legend>Mantenimiento de Unidades Operativas</legend>
			<div>                       
	    		<table class="centerTable">    		
	    		   <tr>
                        <td><label for="txtActivP1">Agente y/o Instalación:</label></td>
                        <td>
                            <input id="txtActivP1" onclick="abrirPopupBusqActividad()" type="text" style="cursor: pointer; width: 350px;" readonly placeholder="Click para seleccionar rubro"/>
                            <input id="txtIdActivP1" type="hidden" class="requerido_1"/>
                        </td>
                        <div id="dialogBusqActividad" class="dialog" style="display:none;"></div>
                    </tr>
	    			<!-- REQF-007 - BITMINDS - Inicio -->
<!-- 					<tr> -->
<!-- 						<td> -->
<!-- 							<label>Sector: </label> -->
<!-- 						</td> -->
<!-- 						<td> -->
<!-- 							<select id="cmbSector" style="width: 100%;"> -->
<!-- 								<option value="">--Seleccione--</option> -->
<%-- 								<c:forEach items="${sectorLst}" var="sl"> --%>
<%-- 									<option value='${sl.idActividad}'>${sl.nombre}</option> --%>
<%-- 								</c:forEach> --%>
<!-- 							</select> -->
<!-- 						</td> -->
<!-- 						<td align="right"> -->
<!-- 							<label>Sub Sector: </label> -->
<!-- 						</td> -->
<!-- 						<td> -->
<!-- 							<select id="cmbSubSector" style="width: 100%;"> -->
<!-- 								<option value="">--Seleccione--</option> -->
<!-- 							</select> -->
<!-- 						</td> -->
<!-- 					</tr> -->
<!-- 	    			<tr> -->
<!-- 	    				<td> -->
<!-- 	    					<label>Actividad: </label> -->
<!-- 	    				</td> -->
<!-- 	    				<td> -->
<!-- 	    					<select id="cmbActividad" style="width: 100%;"> -->
<!-- 								<option value="">--Seleccione--</option> -->
<!-- 							</select> -->
<!-- 	    				</td> -->
<!-- 	    				<td align="right"> -->
<!-- 	    					<label>Agente y/o Instalación: </label> -->
<!-- 	    				</td> -->
<!-- 	    				<td> -->
<!-- 	    					<select id="cmbAgenteInstalacion" style="width: 100%;"> -->
<!-- 								<option value="">--Seleccione--</option> -->
<!-- 							</select> -->
<!-- 	    				</td> -->
<!-- 	    			</tr> -->
	    			<!-- REQF-007 - BITMINDS - Fin -->
	    			<tr>			    			
	    				<td>
	    					<label>Código Osinergmin: </label>	    					
	    				</td>
	    				<td>
	    					<input id="txtCodigoOsinerg" type="text" style="width: 100px;" maxlength="12" class="requerido_1"/>
	    				</td>
	    				<td align="right">
	    					<!-- OSINE_SFS-598 - RSIS 06 - Inicio  -->
	    					<label>R.U.C.: </label>	    					
	    					<label style="display:none;">Nro. Placa: </label>
	    					<!-- OSINE_SFS-598 - RSIS 06 - Fin  -->
	    				</td>
	    				<td>
	    					<!-- OSINE_SFS-598 - RSIS 06 - Inicio  -->
	    					<input id="txtRuc" type="text" maxlength="11" style="width: 100px;" class="requerido_1"/>
	    					<input id="txtPlaca" type="text" maxlength="8" style="width: 100px;display:none;" />
	    					<!-- OSINE_SFS-598 - RSIS 06 - Fin  -->
	    				</td>
	    				<td>
	    					<label>Registro de Hidrocarburos: </label>
	    				</td>
	    				<td>
	    					<input id="txtRho" type="text" style="width: 120px;" maxlength="20" class="requerido_1"/>
	    				</td>	    				
	    			</tr>	
	    			<tr>
	    				<td >
							<label>Razón Social: </label>
						</td>	    			
						<td colspan="5" class="celdaNombreLargo">
	    					<input id="txtRazonSocialPropietario" type="text" style="width: 100%;" maxlength="200" class="requerido_1"/>
	    				</td>
	    			</tr>
	    			<tr>
	    				<td>
	    					<label>Dirección Operativa: </label>
	    				</td>
	    				<td colspan="5" class="celdaNombreLargo">
	    					<input id="txtFullDireccion" type="text" style="width: 100%;" maxlength="200" />
	    				</td>
	    			</tr>
	    			<tr>
						<td>
							<label>Departamento: </label>
						</td>
	    				<td>
	    					<select id="cmbDepartamento" style="width: 100%;">
								<option value="">--Seleccione--</option>
									<c:forEach items="${listaDepartamentos}" var="dep">
									 <option value="${dep.idDepartamento}"
										${direccion.idDepartamento == dep.idDepartamento ? 'selected="selected"' : ''}>${dep.nombre}</option>
									</c:forEach>
								
							</select>
							<input id="departamento"  type="hidden" value="" class="requerido_1"/>	
							
						</td>
						<td align="right" width="150px">
							<label>Provincia: </label>
						</td>							
	    				<td>
	    					<select id="cmbProvincia" style="width: 100%;">
								<option value="">--Seleccione--</option>
								<c:forEach items="${listaProvincias}" var="prov">
											<option value="${prov.idProvincia}"
												${direccion.idProvincia == prov.idProvincia ? 'selected="selected"' : ''}>${prov.nombre}</option>
								</c:forEach>
								
							</select>
							<input id="provincia"  type="hidden" value="" class="requerido_1"/>	
							
						</td>
						<td align="right">
							<label>Distrito: </label>
						</td>
						<td>
	    					<select id="cmbDistrito" style="width: 100%;">
								<option value="">--Seleccione--</option>
								<c:forEach items="${listaDistritos}" var="dist">
											<option value="${dist.idDistrito}"
												${direccion.idDistrito == dist.idDistrito ? 'selected="selected"' : ''}>${dist.nombre}</option>
								</c:forEach>
							</select>
							<input id="distrito"  type="hidden" value="" class="requerido_1"/>	
							
						</td>
					</tr>
					<!-- REQF-007 - BITMINDS - Inicio -->
					<tr>
						<td>
							&nbsp;
						</td>
					</tr>
					<tr>
						<th height="15px">
							<label><strong>Componentes de Almacenamiento:</strong></label>
						</th>
					</tr>
					<tr>
						<td>
							<label>Tipo:</label>
						</td>
						<td>
	    					<select id="cmbComponenteAlmacenamiento" style="width: 100%;">
								<option value="">--Seleccione--</option>
								<c:forEach items="${compAlmaLst}" var="calma">
									<option value='${calma.codigo}'>${calma.descripcion}</option>
								</c:forEach>
							</select>
						</td>
						<td align="right">
							<label>Num.Serie:</label>
						</td>
						<td>
							<input id="txtNumSerie" type="text" maxlength="20" style="width: 100px;" />
						</td>
						<td align="right">
							<label>Producto:</label>
						</td>
						<td>
							<input type="text" id="txtProducto" name="txtProducto"  style="width: 120px;" value=""/>
							<input type="hidden" id="idProductoSel" name="idProductoSel" value="">
						</td>												
					</tr>
					<!-- REQF-007 - BITMINDS - Fin -->
					<!-- REQF-002 - CAMBIOS - Inicio -->
					<tr>
						<td>
							&nbsp;
						</td>
					</tr>
					<tr>
						<th height="15px" style="text-align: left;">
							<label><strong>Seguimiento y Monitoreo:</strong></label>
						</th>
					</tr>
					<tr>
						<td>
							<label>Tipo de Revisi&oacute;n / Solicitud:</label>
						</td>
						<td>
	    					<select id="cmbTipoRevisionSolicitud" style="width: 100%;" class="requerido_2">
								<option value="0">--Seleccione--</option>
								<option value="IML">Inspección/Mantenimiento/Limpieza CL</option>
								<option value="PRUEBA DE HERMETICIDAD">Pruebas de Hermeticidad STE</option>
								<option value="REPRUEBA CILINDRO GNV">Repruebas de Cilindros de GNV-C</option>
								<option value="PRUEBA TANQUE GLP">Inspecciones Tanques GLP</option>
								<option value="INSPECCIONES_TANQUE_GNL">Inspecciones de Tanques de GNL</option>
								<option value="REPRUEBA CILINDRO GNC">Repruebas de Cilindros de GNC</option>
								<!-- <c:forEach items="${compAlmaLst}" var="calma">
									<option value='${calma.codigo}'>${calma.descripcion}</option>
								</c:forEach> -->
							</select>
						</td>
						<td align="right" width="150px">
							<label>Estado: </label>
						</td>							
	    				<td>
	    					<select id="cmbEstadoRevSol" style="width: 100%;" class="requerido_2">
								<option value="0">--Seleccione--</option>
								<!-- <c:forEach items="${listaProvincias}" var="prov">
											<option value="${prov.idProvincia}">${prov.nombre}</option>
								</c:forEach> -->
								
							</select>
						</td>												
					</tr>
					<tr>
						<td>
							<label>Fecha de:</label>
						</td>
						<td>
	    					<select id="cmbFechaD" style="width: 100%;" class="requerido_2">
								<option value="0">--Seleccione--</option>
								<option value="PRUEBA DE HERMETICIDAD">Pruebas de Hermeticidad STE</option>
								<option value="REPRUEBA CILINDRO GNV">Repruebas de Cilindros de GNV-C</option>
								<option value="REPRUEBA CILINDRO GNC">Repruebas de Cilindros de GNC</option>
								<option value="PRUEBA TANQUE GLP">Inspecciones Tanques GLP</option>
								<!-- <c:forEach items="${compAlmaLst}" var="calma">
									<option value='${calma.codigo}'>${calma.descripcion}</option>
								</c:forEach> -->
							</select>
						</td>
						
						<td align="right" width="150px">
							<label>Estado: </label>
						</td>							
	    				<td>
	    					<select id="cmbEstado" style="width: 100%;" class="requerido_2">
								<option value="0">--Seleccione--</option>
								<!-- <option value="1">Fuera de Plazo</option>
								<option value="2">Fuera de plazo y sin solicitud asociada</option> -->
								<!-- <c:forEach items="${listaProvincias}" var="prov">
											<option value="${prov.idProvincia}">${prov.nombre}</option>
								</c:forEach> -->
							</select>
						</td>												
					</tr>
					<!-- REQF-002 - CAMBIOS - Fin -->	    			    				    									    									    
	    		</table>
	    		<table class="centerTable" cellspacing="5">
	    			<tr class="horizontalTableSpacer"></tr>
	    			<tr>
	    			<td>
    					<button id="btnBusquedaNormal" class="btn_small  btnSimple" type="button" >Buscar</button>
    				</td>
    				<td>	
						<button id="btnLimpiar" class="btn_small  btnSimple" type="button">Limpiar</button>
					</td>
					<td>
						<!-- REQF-001 - BITMINDS - Inicio -->	
						<seg:botonTag code="IN" value="Nuevo" styleClass="btn_small btnSimple" id="btnNuevaUnidad" title="Nuevo" onclick="" />
						<!-- REQF-001 - BITMINDS - Fin -->
					</td>
					<td>	
	                    <button id="btnTrazabilidad" class="btn_small" type="button" style="width: 130px; display:none" >Trazabilidad</button>
	                 </td>
	                 <td>   
	                    <!-- OSINE_SFS-598 - RSIS 06 - Inicio  -->
	                    <button id="btnMostrarDlgBusqAvanzada" class="btnBusquedaNormal" type="button" style="width: 130px;display:none;">Búsq. Avanzada</button>
	                    <!-- OSINE_SFS-598 - RSIS 06 - Fin -->
    				</td>
	    			</tr>
	    			<tr class="horizontalTableSpacer"></tr>
	    		</table>	
    		</div>
		</fieldset>	
		
		<!-- OSINE_SFS-598 - RSIS 04 - Inicio  -->		
		<div style="margin: 10px 17px;">		
			<div id="gridContenedorUnidadesSupervisadas" style="width:100%;margin: 0 auto;"></div>
			<div id="divContextMenuUnidadSupervisada"></div>
			<div id="divTagEnlacesUnidadSupervisada" style="display:none;">
				<div id="divEnlaceTagConsultarUnidadSupervisada">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkVerUnidadSupervisada" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar</span>
				</div>
		       	<c:if test="${sessionScope.identificadorRol == 'ADMINISTRADOR SIGUO'}">
		       	<div id="divEnlaceTagEditarUnidadSupervisada">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarUnidadSupervisada" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarUnidadSupervisada">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEliminarUnidadSupervisada" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar</span>
		       	</div>
				</c:if>
			</div>		
			<!--	
			<table id="gridUnidadesSupervisadas" style="margin:0 auto;"></table>
			<ul id='contextMenuUnidadesSupervisadas'>
				<li><a id='linkVerUnidadSupervisada' data-icon='ui-icon-search' title='Detalle'>Detalle</a></li>
				<li><a id='linkEditarUnidadSupervisada' data-icon='ui-icon-pencil' title='Editar'>Editar</a></li>
			</ul>	
			-->
		</div>	
		<!-- OSINE_SFS-598 - RSIS 04 - Fin  -->			                     
		<div id="dlgBusquedaAvanzada" title="Búsqueda Avanzada">
			<fieldset id="busquedaAvanzadaUnidadSuperisada"
				style="padding-left: 10px; padding-right: 10px;">  
				<div>
			    	<table class="centerTable">
			    		
			    		
			    		<tr style="font-weight: bold; color: #002C53; height: 40px;">
			    		
			    			<td colspan="6">
			    				<label class="tituloSeparador">Empresa Supervisada</label>	
			    				<hr />		    				
			    			</td>
			    			
			    		</tr>			
			    		   		
	    				<tr>
	    					<td>
	    						<label>Tipo Documento:</label>
							</td>
							<td>
								<select id="baCmbTipoDocumento" style="width: 100%;">
									<option value="-1">--Seleccione--</option>
									<c:forEach items="${listaTiposIdentificacion}" var="tipoIden">
									<option value="${tipoIden.idMaestroColumna}">${tipoIden.descripcion}</option>
								</c:forEach>						
								</select>
								<div id="mensajeAlerta"></div>
							</td>
							
							<td>
								<label>Número Documento:</label>
							</td>
							<td>
								<input id="baTxtNumeroDocumento" type="text" style="width: 150px;" />
							</td>	
							<td colspan="2">
								&nbsp;
							</td>						
						</tr>
						<tr>
							<td>
								<label>Razón Social:</label>
							</td>
							<td colspan="5" class="celdaNombreLargo">
								<input id="baTxtRazonSocialPropietario" type="text" style="width: 100%;" />
							</td>
						</tr>
						<tr style="font-weight: bold; color: #002C53; height: 40px;">
							<td colspan="6">
								<label class="tituloSeparador">Unidad Supervisada</label>								
								<hr />
							</td>
						</tr>						
						<tr>
							<td>
		    					<label>Código Osinergmin: </label>	    					
		    				</td>
		    				<td>
		    					<input id="baTxtCodigoOsinerg" type="text" style="width: 150px;" />
		    				</td>
		    				<td>
								<label>Nombre Unidad:</label>
							</td>	    			
							<td colspan="3" class="celdaNombreLargo">
		    					<input id="baTxtRazonSocial" type="text" style="width: 100%;" />
		    				</td>
						</tr>
						<tr>
							<td>
								<label>Nro. I.T.F.: </label>
							</td>
							<td>
								<input id="baTxtNroITF" type="text" style="width: 150px;" />
							</td>
							<td>
								<label>Nro. Expediente: </label>
							</td>
							<td>
								<input id="baTxtNroExpediente" type="text" style="width: 150px;" />
							</td>
													
						</tr>
						<tr >
							<td>
								<label>Registro de Hidrocarburos: </label>
							</td>
							<td>
								<input id="baTxtNroRho" type="text" style="width: 150px;" />
							</td>	
							<td style="width:107px">
								<label>Estado registro de Hidrocarburos:</label>
							</td>
							<td>
								<select id="baCmbEstadoRHO" style="width: 100%;">
									<option value="-1">--Seleccione--</option>
									<c:forEach items="${listaEstadoProcesoRH}" var="tipoIden">
									<option value="${tipoIden.idMaestroColumna}">${tipoIden.descripcion}</option>
								</c:forEach>
								</select>
							</td>
							
						</tr>						
						
						<tr>
							<td>
								<label>Nro. Placa:</label>
							</td>
							<td>
								<input id="baTxtPlaca" type="text" maxlength="8" />
							</td>
			    			<td>
			    				<label>Actividad: </label>
			    			</td>
			    			<td colspan="3" class="celdaNombreLargo">
			    				<input id="baTxtCodigoActividad" type="hidden" type="text"></input>
			    				<input id="baTxtActividad" type="text"
								style="width: 100%; cursor: pointer;" readonly="readonly"
								placeholder="Click para seleccionar actividad"
								title="Click para seleccionar actividad" />
			    			</td>
			    		</tr>	
			    		<tr>
			    			<td>
			    				<label>Dirección Operativa: </label>
			    			</td>
			    			<td colspan="5" class="celdaNombreLargo">
			    				<input id="baTxtFullDireccion" type="text"
								style="width: 100%;" />
			    			</td>
			    		</tr>	
			    		<tr>
							<td>
								<label>Departamento: </label>
							</td>
		    				<td>
		    					<select id="baCmbDepartamento" style="width: 100%;">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDepartamentos}" var="dep">
									 <option value="${dep.idDepartamento}"
										${direccion.idDepartamento == dep.idDepartamento ? 'selected="selected"' : ''}>${dep.nombre}</option>
									</c:forEach>
								</select>
							</td>
							<td>
								<label>Provincia:</label>
							</td>							
		    				<td>
		    					<select id="baCmbProvincia" style="width: 100%;">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaProvincias}" var="prov">
											<option value="${prov.idProvincia}"
												${direccion.idProvincia == prov.idProvincia ? 'selected="selected"' : ''}>${prov.nombre}</option>
									</c:forEach>
								</select>
							</td>
							<td>
								<label>Distrito: </label>
							</td>
							<td>
		    					<select id="baCmbDistrito" style="width: 100%;">
									<option value="">--Seleccione--</option>
									<c:forEach items="${listaDistritos}" var="dist">
											<option value="${dist.idDistrito}"
												${direccion.idDistrito == dist.idDistrito ? 'selected="selected"' : ''}>${dist.nombre}</option>
									</c:forEach>
								</select>
							</td>
						</tr>	    		
						<tr class="horizontalTableSpacer"></tr>			    		
					</table>
					<table class="centerTable">	
						<tr>
							<td>
								<button id="btnBusquedaAvanzadaFind" class="btnBusquedaNormal" type="button" style="width: 130px;">Buscar</button>
								<button id="btnBusquedaAvanzadaLimpiar" class="btnLimpiar" type="button" style="width: 130px;">Limpiar</button>
								<button id="btnBusquedaRegresar" class="btnSimple" type="button" style="width: 130px;">Cancelar</button>
							</td>
						</tr>
						<tr class="horizontalTableSpacer"></tr>
					</table>
				</div>
			</fieldset>			
		</div> 
				<!-- Modal de confirmación -->
		<div id="modalConfirmacion" style="
		    display: none;
		    position: fixed;
		    top: 0; left: 0;
		    width: 100%; height: 100%;
		    background-color: rgba(0,0,0,0.5);
		    z-index: 1000;
		    justify-content: center;
		    align-items: center;
		    font-family: Arial, sans-serif;
		">
		    <div style="
		        position: relative;
		        background: #fff;
		        padding: 20px 30px;
		        border-radius: 8px;
		        width: 350px;
		        box-shadow: 0 0 10px rgba(0,0,0,0.3);
		        text-align: center;
		    ">
		        <!-- Botón de cierre "X" -->
		        <span onclick="cerrarModal()" style="
		            position: absolute;
		            top: 10px;
		            right: 15px;
		            font-size: 18px;
		            font-weight: bold;
		            color: #888;
		            cursor: pointer;
		        " title="Cerrar">&times;</span>
		
		        <!-- Título -->
				<h3 style="font-size: 20px; font-weight: bold; margin-top: 0; margin-bottom: 15px;">
				    Confirmar eliminación
				</h3>
		        <!-- Mensaje -->
		        <p style="margin-bottom: 25px;">
		            ¿Estás seguro de que deseas eliminar esta unidad supervisada?
		        </p>
		
		        <!-- Botones -->
		        <div style="display: flex; justify-content: center; gap: 15px;">
		            <button onclick="confirmarEliminar()" class="btnConfirmar">Eliminar</button>
		            <button onclick="cerrarModal()" class="btnCancelar">Cancelar</button>
		        </div>
		    </div>
		</div>
		<div id="createContainer"></div>
		<!-- REQF-007 - BITMINDS - Inicio -->
		<div id="dialogExportarExcel" class="dialog" style="display:none;"></div>
		<!-- REQF-007 - BITMINDS - Fin -->
	</jsp:attribute>
</t:templateMantenimientos>

<script>
    // Obtener todos los inputs
    var inputs = document.querySelectorAll('input[type="text"]');

    // Agregar un listener para el evento de pegado a cada input
    inputs.forEach(function(input) {
        input.addEventListener('paste', function(event) {
            // Prevenir el comportamiento predeterminado de pegar
            event.preventDefault();
            
            // Obtener el contenido que se está pegando
            var clipboardData = event.clipboardData || window.clipboardData;
            var pastedText = clipboardData.getData('text');

            // Pegar el texto en el input
            input.value += pastedText;
        });
    });
</script>
