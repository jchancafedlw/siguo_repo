<!--  
* Resumen                        
* Objeto                 : mantenimientoAlmacenamiento.jsp
* Descripción            : Vista que contiene el mantenimiento de los Almacenamientos.
* Fecha de Creación      : 24/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS18.
* Autor                  : Hernán Torres.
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
        <script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/almacenamiento/mantenimientoAlmacenamiento.js" charset="utf-8"></script>
        <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
		<!-- REQF-002 - BITMINDS - Inicio -->
		<script>
			var idTipoTanque=[];
            idTipoTanque.cilindrico = "${tipoTanqueCilindrico.idMaestroColumna}";
            idTipoTanque.eliptico = "${tipoTanqueEliptico.idMaestroColumna}";
            idTipoTanque.rectangular = "${tipoTanqueRectangular.idMaestroColumna}";
            idTipoTanque.cuadrado = "${tipoTanqueCuadrado.idMaestroColumna}";
		</script>
		<!-- REQF-002 - BITMINDS - Fin -->
    </head>
    <body>
        
		<div id="formularioAlmacenamiento" class="form">
            <form id="formMantAlmacenamiento" action="/siguoweb/pages/almacenamiento/guardarAlmacenamiento" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
                <div id="divMensajeValidaFormMantAlmacenamiento" class="errorMensaje" style="display: none"></div>
					
			        <input type="hidden" id="longitudDiametroInicial" name="longitudDiametroInicial" value="${longitudDiametroInicial}">
			        <input type="hidden" id="ubicacionInicial" name="ubicacionInicial" value="${ubicacionInicial}">
					
				    <input type="hidden" id="idItem" name="idItem" value="${idItem}">
					
                	<input type="hidden" id="idAlmacenamiento" name="idAlmacenamiento" value="${almacenamiento.idAlmacenamiento}">
                	<input type="hidden" id="accionAlmacenamiento" name="accionAlmacenamiento" value="${accionAlmacenamiento}">
                	
                	<input type="hidden" id="idUMCompartimientoHabilita" name="idUMCompartimientoHabilita" value="${idUMCompartimientoHabilita}">
                	<!-- REQF-002 - BITMINDS - Inicio -->
                	<div class="filaForm" style="margin-bottom:10px;">
<!-- 	                    <div class="d-block" id="divNroTanque"> -->
	                    <div class="d-block">
	                    	<label>Tanque N°: (*):</label>
	                    	<input type="text" id="idNumeroTanqueAlmacenamiento" 
	                    	name="idNumeroTanqueAlmacenamiento" 
	                    	class="ipt-tnq-small margin-right" 
	                    	value="${almacenamiento.numero}" 
	                    	validate="[O]"
	                    	/>
	                    </div>
	                    <div class="d-block">
	                    	<label>N° Serie: </label>
	                    	<input type="text" id="idNumeroSerieAlmacenamiento" 
	                    	name="idNumeroSerieAlmacenamiento" 
	                    	maxlength=30 class="ipt-tnq-small margin-right" 
	                    	value="${almacenamiento.numeroSerie}" 
	                    	/>
	                    </div>
	                    <div class="d-block">
	                    	<label>Fecha de Instalaci&oacute;n:</label>
	                    	<input 
	                    		type="text" 
	                    		id="idFechaInstalacionAlmacenamiento" 
	                    		name="idFechaInstalacionAlmacenamiento" 
	                    		maxlength=30 
	                    		class="ipt-tnq-small" 	               
	                    		value="<fmtj:formatDate pattern="dd/MM/yyyy" 
	                    		value="${almacenamiento.fechaInstalacion}" />"/>
	                    </div>
                    </div>
			        <div class="filaForm" style="margin-bottom:10px;">
			        	<div class="d-block">
			        		<label>Mes Fabricaci&oacute;n: (*)</label>
    		                <select id="idMesFabricacion" name="idMesFabricacion" class="slct-medium margin-right" validate="[O]">
	                            <option value="">--Seleccione--</option>
	                            <c:forEach items="${listadoMesesFabricacion}" var="mf">
	                                <option value='${mf.idMaestroColumna}' <c:if test="${almacenamiento.idMesFabricacion.idMaestroColumna==mf.idMaestroColumna}">selected</c:if>>${mf.descripcion}</option>
	                            </c:forEach>
                        	</select>
			        	</div>
    				    <div class="d-block">
    				    	<label>Año Fabricaci&oacute;n: (*)</label>
    				    	<input type="text" 
    				    	id="idAnioFabricacionAlmacenamiento" 
    				    	name="idAnioFabricacionAlmacenamiento" 
    				    	maxlength=4 class="ipt-tnq-small" 
    				    	value="${almacenamiento.anioFabricacion}"
    				    	validate="[O]" />
			        	</div>                      
                    </div> 
	                <div class="filaForm" style="margin-bottom:10px;">
	                	<div class="d-block">
	                		<label>Nombre del Fabricante:</label>
	                		<input type="text" id="idNombreFabricanteAlmacenamiento" name="idNombreFabricanteAlmacenamiento" maxlength=50 class="ipt-fixed-width-1" value="${almacenamiento.nombreFabricante}" />
	                	</div>
	                </div>
	                <div class="filaForm" style="margin-bottom:10px; display: flex !important; ">
        			  	<div class="d-block" style="">
			        		<label>Tipo de Tanque: (*)</label>
    		                <select id="idTipoTanqueAlmacenamiento" 
    		                name="idTipoTanqueAlmacenamiento" 
    		                class="slct-medium margin-right" 
    		                validate="[O]">
	                            <option value="">--Seleccione--</option>
                      	        <c:forEach items="${listadoTipoTanqueCL}" var="mt">
	                                <option value='${mt.idMaestroColumna}'  <c:if test="${(almacenamiento.idTipoTanque == mt.idMaestroColumna)}">selected</c:if>>${mt.descripcion}</option>
	                            </c:forEach>
                        	</select>
			        	</div>
			        	<div id="cilDim" class="
					            <c:choose>
								    <c:when test="${almacenamiento.idTipoTanque == tipoTanqueCilindrico.idMaestroColumna}">
								    </c:when>    
								    <c:otherwise>
								        hidden 
								    </c:otherwise>
								</c:choose>
								">
				        	<div class="d-block">
				        		<label>Longitud:</label>
				        		<input type="text" id="idLongitudAlmacenamiento" name="idLongitudAlmacenamiento" class="ipt-tnq-small two-digits ipt-fixed-width-3" value="${almacenamiento.longitud}" />
	     		                <select id="idUMLongitudAlmacenamiento" name="idUMLongitudAlmacenamiento" class="slct-tiny ipt-fixed-width-2 margin-right">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${listadoUMLongitud}" var="ml">
		                                <option value='${ml.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadMedidaLongitud == ml.idUnidadMedida)}">selected</c:if>>${ml.nombreCorto}</option>
	                                </c:forEach>
	                        	</select>
				        	</div>
				        	<div class="d-block">
				        		<label>Di&aacute;metro:</label>
				        		<input type="text" id="idDiametroAlmacenamiento" name="idDiametroAlmacenamiento" class="ipt-tnq-small two-digits ipt-fixed-width-3" value="${almacenamiento.diametro}" />
	    		                <select id="idUMDiametroAlmacenamiento" name="idUMDiametroAlmacenamiento" class="slct-tiny ipt-fixed-width-2">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${listadoUMDiametro}" var="md">
		                                <option value='${md.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadMedidaDiametro == md.idUnidadMedida)}">selected</c:if>>${md.nombreCorto}</option>
		                            </c:forEach>
	                        	</select>
				        	</div>
			        	</div>
			            <div id="eliDim" class="d-block 
					            <c:choose>
								    <c:when test="${almacenamiento.idTipoTanque == tipoTanqueEliptico.idMaestroColumna}">
								    </c:when>    
								    <c:otherwise>
								        hidden 
								    </c:otherwise>
								</c:choose>
								">
							<div class="d-inline-block">	
				        	<div class="d-block">
				        		<label>Eje Mayor:</label>
				        		<input type="text" id="idEjeMayorAlmacenamiento" name="idEjeMayorAlmacenamiento" class="ipt-tnq-small two-digits ipt-fixed-width-3" value="${almacenamiento.ejeMayor}" />
	     		                <select id="idUMEjeMayorAlmacenamiento" name="idUMEjeMayorAlmacenamiento" class="slct-tiny ipt-fixed-width-2 margin-right">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${listadoUMLongitud}" var="ml">
		                                <option value='${ml.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadEjeMayor == ml.idUnidadMedida)}">selected</c:if>>${ml.nombreCorto}</option>
	                                </c:forEach>
	                        	</select>
				        	</div>
				        	<div class="d-block">
				        		<label>Eje Menor:</label>
				        		<input type="text" id="idEjeMenorAlmacenamiento" name="idEjeMenorAlmacenamiento" class="ipt-tnq-small two-digits ipt-fixed-width-3" value="${almacenamiento.ejeMenor}" />
	    		                <select id="idUMEjeMenorAlmacenamiento" name="idUMEjeMenorAlmacenamiento" class="slct-tiny ipt-fixed-width-2">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${listadoUMDiametro}" var="md">
		                                <option value='${md.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadEjeMenor == md.idUnidadMedida)}">selected</c:if>>${md.nombreCorto}</option>
		                            </c:forEach>
	                        	</select>
				        	</div>
				        	</div>
				        	<div class="d-block" style="margin-top: 7px;">
				        		<label>Profundidad:</label>
				        		<input type="text" id="idEliProfundidadAlmacenamiento" name="idEliProfundidadAlmacenamiento" class="ipt-tnq-small two-digits ipt-fixed-width-3" value="${almacenamiento.profundidad}" />
	    		                <select id="idUMEliProfundidadAlmacenamiento" name="idUMEliProfundidadAlmacenamiento" class="slct-tiny ipt-fixed-width-2">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${listadoUMDiametro}" var="md">
		                                <option value='${md.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadProfundidad == md.idUnidadMedida)}">selected</c:if>>${md.nombreCorto}</option>
		                            </c:forEach>
	                        	</select>
				        	</div>
			        	</div>
     				    <div id="cuadDim" class="
					            <c:choose>
								    <c:when test="${almacenamiento.idTipoTanque == tipoTanqueCuadrado.idMaestroColumna}">
								    </c:when>    
								    <c:otherwise>
								        hidden 
								    </c:otherwise>
								</c:choose>
								">
				        	<div class="d-block">
				        		<label>Lado:</label>
				        		<input type="text" id="idLadoAlmacenamiento" name="idLadoAlmacenamiento" class="ipt-tnq-small two-digits ipt-fixed-width-3" value="${almacenamiento.lado}" />
	     		                <select id="idUMLadoAlmacenamiento" name="idUMLadoAlmacenamiento" class="slct-tiny ipt-fixed-width-2 margin-right">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${listadoUMLongitud}" var="ml">
		                                <option value='${ml.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadLado == ml.idUnidadMedida)}">selected</c:if>>${ml.nombreCorto}</option>
	                                </c:forEach>
	                        	</select>
				        	</div>
			        	</div>
			        	<div id="rectDim" class="d-block 
					            <c:choose>
								    <c:when test="${almacenamiento.idTipoTanque == tipoTanqueRectangular.idMaestroColumna}">
								    </c:when>    
								    <c:otherwise>
								        hidden 
								    </c:otherwise>
								</c:choose>
								">
								<div class="d-inline-block">
				        	<div class="d-block">
				        		<label>Alto:</label>
				        		<input type="text" id="idAltoAlmacenamiento" name="idAltoAlmacenamiento" class="ipt-tnq-small two-digits ipt-fixed-width-3" value="${almacenamiento.alto}" />
	     		                <select id="idUMAltoAlmacenamiento" name="idUMAltoAlmacenamiento" class="slct-tiny ipt-fixed-width-2 margin-right">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${listadoUMLongitud}" var="ml">
		                                <option value='${ml.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadAlto == ml.idUnidadMedida)}">selected</c:if>>${ml.nombreCorto}</option>
	                                </c:forEach>
	                        	</select>
				        	</div>
				        	<div class="d-block">
				        		<label>Ancho:</label>
				        		<input type="text" id="idAnchoAlmacenamiento" name="idAnchoAlmacenamiento" class="ipt-tnq-small two-digits ipt-fixed-width-3" value="${almacenamiento.ancho}" />
	    		                <select id="idUMAnchoAlmacenamiento" name="idUMAnchoAlmacenamiento" class="slct-tiny ipt-fixed-width-2">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${listadoUMDiametro}" var="md">
		                                <option value='${md.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadAncho == md.idUnidadMedida)}">selected</c:if>>${md.nombreCorto}</option>
		                            </c:forEach>
	                        	</select>
				        	</div>
				        	</div>
				        	<div class="d-block" style="margin-top: 7px;">
				        		<label>Profundidad:</label>
				        		<input type="text" id="idRectProfundidadAlmacenamiento" name="idRectProfundidadAlmacenamiento" class="ipt-tnq-small two-digits ipt-fixed-width-3" value="${almacenamiento.profundidad}" />
	    		                <select id="idUMRectProfundidadAlmacenamiento" name="idUMRectProfundidadAlmacenamiento" class="slct-tiny ipt-fixed-width-2">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${listadoUMDiametro}" var="md">
		                                <option value='${md.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadProfundidad == md.idUnidadMedida)}">selected</c:if>>${md.nombreCorto}</option>
		                            </c:forEach>
	                        	</select>
				        	</div>
			        	</div>	
	                </div>
	                <div class="filaForm" style="margin-bottom:10px;">
	                	<div class="d-block">
         				   	<label>Material: (*)</label>
    		                <select id="idMaterialAlmacenamiento" 
    		                name="idMaterialAlmacenamiento" 
    		                class="slct-medium margin-right"
    		                validate="[O]">
	                            <option value="">--Seleccione--</option>
	                           	<c:forEach items="${listadoTipoMaterial}" var="tm">
	                                <option value='${tm.idMaestroColumna}' <c:if test="${(almacenamiento.idMaterial == tm.idMaestroColumna)}">selected</c:if>>${tm.descripcion}</option>
	                            </c:forEach>
                        	</select>
	                	</div>
        				<div class="d-block">
			        		<label>Espesor: </label>
			        		<input type="text" id="idEspesorAlmacenamiento" name="idEspesorAlmacenamiento" class="ipt-tnq-small ipt-fixed-width-3" value="${almacenamiento.espesor}" />
    		                <select id="idUMEspesorAlmacenamiento" name="idUMEspesorAlmacenamiento" class="slct-medium ipt-fixed-width-2 margin-right">
	                            <option value="">--Seleccione--</option>
	                           	<c:forEach items="${umTipoMaterialLST}" var="umtm">
	                                <option value='${umtm.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadEspesor == umtm.idUnidadMedida)}">selected</c:if>>${umtm.nombreCorto}</option>
	                            </c:forEach>
	                            
                        	</select>
			        	</div>
     		            <div class="d-block">
         				   	<label>Pared: (*)</label>
    		                <select id="idParedAlmacenamiento" name="idParedAlmacenamiento" 
    		                class="slct-medium"
    		                validate="[O]">
	                           	<option value="">--Seleccione--</option>
                      	        <c:forEach items="${listadoTipoPared}" var="tp">
	                                <option value='${tp.idMaestroColumna}'  <c:if test="${(almacenamiento.idPared == tp.idMaestroColumna)}">selected</c:if>>${tp.descripcion}</option>
	                            </c:forEach>
                        	</select>
	                	</div>	
					</div>
               		<div class="filaForm" style="margin-bottom:10px;">
               			<div class="d-block margin-right">
		               		<div class="d-block">
				               				<label>Tipo de Instalaci&oacute;n: (*)</label>
				             				<select id="idUMUbicacionAlmacenamiento" name="idUMUbicacionAlmacenamiento" class="slct-medium" validate="[O]">
					                            <option value="">--Seleccione--</option>
					                            <c:forEach items="${listadoUbicacion}" var="ua">
					                                <option value='${ua.idMaestroColumna}' <c:if test="${(almacenamiento.idUbicacionTanque==ua.idMaestroColumna) || (ua.descripcion== ubicacionInicial)}">selected</c:if>>${ua.descripcion}</option>
					                            </c:forEach>
				                        	</select>
			               	</div>
			               	<div class="d-block">
						                   <label class="lbl-tit">Tubería Enterrada: (*)</label>
						                    <br>
										   <select id=tuberiaEnterrada name="tuberiaEnterrada" class="slct-medium margin-right" validate="[O]">
						                           <option value="">--SELECCIONE--</option>
								                   <option value="1" <c:if test="${almacenamiento.tuberiaEnterrada eq 1}">selected</c:if>>SI</option>
								                   <option value="2" <c:if test="${almacenamiento.tuberiaEnterrada eq 2}">selected</c:if>>NO</option>
						                  </select>   
					        </div>
	               			<div class="d-block">
	               				<label >Capacidad Total:</label>
	               				<input type="text" id="idCapacidadTotalAlmacenamiento" name="idCapacidadTotalAlmacenamiento" class="ipt-tnq-small two-digits" value="${almacenamiento.capacidad}" disabled/>
	               			</div>
               			</div>	
               			<div class="d-block">
               				<label>Sistemas de Protección: (*)</label>
               				<div class="outline" id="proteccionGroup">
	               				<div class="form-check">
	               					<label class="form-check-label">
	               						<input 
	               							class="form-check-input" 
	               							type="checkbox" 
	               							id="idProteccionPinturaAlmacenamiento" 
	               							name="idProteccionPinturaAlmacenamiento" 
	               							
	               							<c:if test="${(almacenamiento.proteccionPintura == 1)}">checked</c:if>>
	               						Protecci&oacute;n de Pintura (Con revestimiento Asf&aacute;ltico)
	               					</label>
	               				</div>
	            				<div class="form-check">
	            					<label class="form-check-label">
	               						<input 
	               							class="form-check-input" 
	               							type="checkbox" 
	               							id="idProteccionCatodicaAlmacenamiento" 
	               							name="idProteccionCatodicaAlmacenamiento" 
	               							
	               							<c:if test="${(almacenamiento.proteccionCatodica == 1)}">checked</c:if>>
	               						Protecci&oacute;n Cat&oacute;dica (Con &Aacute;nodos de sacrificio)
	               					</label>
	               				</div>
	               				<div class="form-check">
	               					<label class="form-check-label">
	               						<input 
	               							class="form-check-input" 
	               							type="checkbox" 
	               							id="idRevestimientoAlmacenamiento" 
	               							name="idRevestimientoAlmacenamiento" 
	               							
	               							<c:if test="${(almacenamiento.proteccionRevestimiento == 1)}">checked</c:if>>
	               						Revestimiento con pl&aacute;stico reforzado (Enfibrado)
	               					</label>
	               				</div>
               				</div>
               			</div>	
               		</div>
                	<div class="filaForm" style="margin-bottom:10px;">
                     	<div class="d-block">
	                    	<label>Estado:</label>
	                    	<select id="idEstadoAlmacenamiento" name="idEstadoAlmacenamiento" class="slct-medium" disabled>
					      		<option value="">--Seleccione--</option>
  				                	<c:forEach items="${listadoTipoEstado}" var="te">
		                           		<option value='${te.idMaestroColumna}' <c:if test="${(almacenamiento.idTipoEstado.idMaestroColumna == te.idMaestroColumna)}">selected</c:if>>${te.descripcion}</option>
		                    		</c:forEach>
					    	</select>
	                    </div>
                	</div>
                	<!-- REQF-002 - BITMINDS - Fin -->
			</form>
		</div>
			<div class="txt-obligatorio">(*) Campos obligatorios</div>        	
	        <div style="text-align: center;">
	        	<div id="botonGuardarAlmacenamiento" class="botones" style="display:inline-block;">
	        		<div  >
	        		<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarAlmacenamiento" title="Guardar" onclick=""/>
	        		</div>
				</div>
				<div id="botonGuardarAlmacenamientoTemp" class="botones" style="display:inline-block;">
	        		<div  >
	        		<seg:botonTag code="MO" value="Migrar" styleClass="btn_a btn_small" id="btnGuardarAlmacenamientoTemp" title="Migra a SIGUO" onclick=""/>
	        		</div>
				</div>
				<div id="botonEditarAlmacenamiento" class="botones" style="display:inline-block;">
	        		<div  >
	        		<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarAlmacenamiento" title="Guardar" onclick=""/>
	        		</div>
				</div>
				<div class="lbl-ap-espacio" style="display:inline-block;"></div>
				<input id="btnCerrarMantenimientoAlmacenamiento" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
	        </div>
			<p>&nbsp;</p>
			
			<c:if test="${accionAlmacenamiento!='insertar'}">
			
				<label style="font-size:20px; font-weight: bold; color: black; ">Compartimientos</label>
				<p>&nbsp;</p>
	            <div id='gridContenedorCompartimientoAlmacenamiento' style="width:98%;"></div>
				<div id="divContextMenuCompartimientoAlmacenamiento"></div>
		
				<div id="divTagEnlacesCompartimientoAlmacenamiento" style="display:none;">
			       	<div id="divEnlaceTagEditarCompartimientoAlmacenamiento">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
			            <seg:enlaceTag id="linkEditarCompartimientoAlmacenamiento" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Editar Compartimiento</span>
			       	</div>
			       	<div id="divEnlaceTagEditarCompartimientoAlmacenamientoTemp">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
			            <seg:enlaceTag id="linkEditarCompartimientoAlmacenamientoTemp" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Editar Compartimiento</span>
			       	</div>
			       	<div id="divEnlaceTagEliminarCompartimientoAlmacenamiento">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarCompartimientoAlmacenamiento" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar Compartimiento</span>
					</div>
					<div id="divEnlaceTagEliminarCompartimientoAlmacenamientoTemp">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarCompartimientoAlmacenamientoTemp" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar Compartimiento</span>
					</div>
					<div id="divEnlaceTagEditarCompartimientoAlmacenamientoTemp2">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-plus"></span>
			            <seg:enlaceTag id="linkEditarCompartimientoAlmacenamientoTemp2" code="IN" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Migrar Compartimiento</span>
					</div>
				</div>
				
			</c:if>	
			<c:if test="${accionAlmacenamiento!='insertar'}">
			
				<p>&nbsp;</p>
	            <div id='gridContenedorCompartimientoAlmacenamientoTemp' style="width:98%;"></div>
				<div id="divContextMenuCompartimientoAlmacenamientoTemp"></div>

			</c:if>	
            <c:if test="${accionAlmacenamiento=='consultar'}">
				<p>&nbsp;</p>
               	<label style="font-size:20px; font-weight: bold; color: black; ">Producto Asociado</label>
               	<p>&nbsp;</p>
               	<div id='gridContenedorProductoAlmacenamiento' style="width:98%;"></div>
				<div id="divContextMenuProductoAlmacenamiento"></div>
			</c:if>
    </body>
<style>
.error {
    border: 2px solid red;
    padding: 10px;
    border-radius: 5px;
}
</style>    
</html>
