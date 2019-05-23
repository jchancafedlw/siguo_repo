<!--  
* Resumen                        
* Objeto                 : mantenimientoCompartimiento.jsp
* Descripción            : Vista que contiene el mantenimiento de los Compartimientos.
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
        <script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/almacenamiento/mantenimientoCompartimiento.js" />' charset="utf-8"></script>
        <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
    <body>
        
		<div id="formularioCompartimiento" class="form">
            <form id="formMantCompartimiento" action="/siguoweb/pages/almacenamiento/guardarCompartimiento" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
                <div id="divMensajeValidaFormMantCompartimiento" class="errorMensaje" style="display: none"></div>
					
					<input type="hidden" id="idAlmacenamientoCompartimiento" name="idAlmacenamientoCompartimiento" value="${idAlmacenamientoCompartimiento}">
			        <input type="hidden" id="compartimientoUMInicial" name="compartimientoUMInicial" value="${compartimientoUMInicial}">
			        
<%-- 			        <input type="hidden" id="longitudDiametroInicial" name="longitudDiametroInicial" value="${longitudDiametroInicial}"> --%>
<%-- 			        <input type="hidden" id="ubicacionInicial" name="ubicacionInicial" value="${ubicacionInicial}"> --%>
					
					
                	<input type="hidden" id="idCompartimiento" name="idCompartimiento" value="${compartimiento.idCompartimiento}">
                	<input type="hidden" id="accionCompartimiento" name="accionCompartimiento" value="${accionCompartimiento}">
                	<input type="hidden" id="numeroCompartimiento" name="numeroCompartimiento" value="${compartimiento.numero}">
                	
                	<input type="hidden" id="idExistenteMC" name="idExistenteMC" value="${idExistenteMC}">
                	<input type="hidden" id="idProductoExistenteMC" name="idProductoExistenteMC" value="${idProductoExistenteMC}">
                	<input type="hidden" id="idProductoXCompartimiento" name="idProductoXCompartimiento" value="">
                	<input type="hidden" id="contextPath" value="${contextPath}" />
                	
                <div class="filaForm">
                    <div style="width:140px;"><label >Tanque N°:</label></div>
                    
                    <div>
                    	<input type="text" id="idNumeroTanqueCompartimiento" name="idNumeroTanqueCompartimiento" class="ipt-tnq-small" value="${idNumeroTanqueCompartimiento}" disabled/>
                    </div>
                </div>
                
                <div class="filaForm">
                    <div style="width:140px;"><label>Capacidad Total:</label></div>
                    <div>
                        <input type="text" id="idCapacidadAlmacenamiento" name="idCapacidadAlmacenamiento" class="ipt-tnq-small two-digits" value="${idCapacidadAlmacenamiento}" disabled />
                    </div>
                    
                    <div class="lbl-ap-espacio"></div>
                    
                    <div style="width:140px;" id="divLblNroCompartimiento"><label>Compartimiento N°:</label></div>
                    <div id="divNroCompartimiento">
                        <input type="text" id="idNumeroCompartimiento" name="idNumeroCompartimiento" class="ipt-tnq-small" value="${compartimiento.numero}" disabled />
                    </div>
                </div> 
			
                <div class="filaForm">                    
                    <div style="width:140px;"><label>Exclusivo:</label></div>
                    <div>
                        <select id="idExclusivo" name="idExclusivo" class="slct-medium">
                            <option value="">--Seleccione--</option>
                            <option value='1' <c:if test="${compartimiento.exclusivo=='SI'}">selected</c:if>>SI</option>
                            <option value='0' <c:if test="${compartimiento.exclusivo=='NO'}">selected</c:if>>NO</option>
                        </select>
                    </div> 
                    
	                <div class="lbl-ap-espacio"></div>
	                
                    <div style="width:140px;"><label>Sistema Recuperaci&oacute;n de vapor:</label></div>
                    <div>
                        <select id="idSistemaRecVapores" name="idSistemaRecVapores" class="slct-medium">
                            <option value="">--Seleccione--</option>
                            <option value='1' <c:if test="${compartimiento.sistemaRecVapores=='SI'}">selected</c:if>>SI</option>
                            <option value='0' <c:if test="${compartimiento.sistemaRecVapores=='NO'}">selected</c:if>>NO</option>
                        </select>
                    </div> 
                </div>
               
                <div class="filaForm">
                    <div style="width:140px;"><label>Capacidad: (*)</label></div>
                    <div>
                        <input type="text" id="idCapacidadCompartimiento" name="idCapacidadCompartimiento" class="ipt-tnq-small two-digits" validate="[O]" value="${compartimiento.capacidad}" />
                    </div>
                    
                    <div class="lbl-ap-espacio"></div>
                    
                    <div style="width:140px;"><label>Unidad Medida del Compartimiento: (*)</label></div>
                    <div>
                        <select id="idUMCompartimiento" name="idUMCompartimiento" class="slct-medium" validate="[O]">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoUMCompartimiento}" var="ml">
                                <option value='${ml.idUnidadMedida}' <c:if test="${(compartimiento.idUnidMediCompartimiento.idUnidadMedida==ml.idUnidadMedida) || (ml.nombreCorto == compartimientoUMInicial)}">selected</c:if>>${ml.nombreLargo}</option>
                            </c:forEach>
                        </select>
                    </div> 
                </div>
                <c:if test="${visualizarFechaHermeticidad=='S'}">
	                <div class="filaForm">
	                    <div style="width:140px;"><label >Proxima prueba de hermeticidad(*):</label></div>
	                    <div>
	                    	<input type="text" id="idProximaPruebaHermeticidadCompartimiento" name="idProximaPruebaHermeticidadCompartimiento" class="ipt-tnq-small margin-right" maxlength=30 validate="[O]" value='<fmtj:formatDate pattern="dd/MM/yyyy" value="${compartimiento.fechaProxPruebHermeticidad}" />' />
	                    </div>
	                </div>
               </c:if>                 
			</form> 
			<c:if test="${accionCompartimiento=='insertar'}"> 
				<div style="text-align: center;">
					<div id="botonGuardarCompartimiento" class="botones" style="display:inline-block;margin-top:10px;">
		        		<div>
		        		<seg:botonTag code="IN" value="Agregar Compartimiento" styleClass="btn_a btn_large" id="btnGuardarCompartimiento" title="Guardar" onclick=""/>
		        		</div>
					</div>
				</div>
	            <p>&nbsp;</p>
	           	<label style="font-size:20px; font-weight: bold; color: black; ">Compartimientos</label>
	           	<p>&nbsp;</p>
	           	<div id='gridContenedorCompartimiento' style="width:98%;"></div>
				<div id="divContextMenuCompartimiento"></div>
				
				<div id="divTagEnlacesCompartimiento" style="display:none;">
					<div id="divEnlaceTagAgregarProductoCompartimiento">
						<span class="pui-menuitem-icon ui-icon ui-icon-plus"></span>
			            <seg:enlaceTag id="linkAgregarProductoCompartimiento" code="IN" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Agregar Producto</span>
					</div>
			       	<div id="divEnlaceTagEliminarCompartimiento">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarCompartimiento" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar Compartimiento</span>
			       	</div>
				</div>
             </c:if>
             <p>&nbsp;</p>
            <c:if test="${accionCompartimiento=='modificar'}">      
				<div style="text-align: left;">
					<div id="botonBuscarProducto" class="botones" style="display:inline-block;">
		        		<div>
		        		<seg:botonTag code="MO" value="Buscar Producto" styleClass="btn_a btn_large" id="btnAbrirBusquedaProductoCompartimiento" title="Buscar Producto" onclick=""/>
		        		</div>
					</div>
				</div>
                 <p>&nbsp;</p>
               	<label style="font-size:20px; font-weight: bold; color: black; ">Producto Asociado</label>
               	<p>&nbsp;</p>
               	<div id='gridContenedorProductoAsociado' style="width:98%;"></div>
				<div id="divContextMenuProductoAsociado"></div>
				
				<div id="divTagEnlacesProductoAsociado" style="display:none;">
			       	<div id="divEnlaceTagEliminarProductoAsociado">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarProductoAsociado" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar Producto</span>
					</div>
				</div>
				<p>&nbsp;</p>
				<div class="filaForm">
					<table>
						<tr>
							<td>
								<label>Tiene sifon hacia (Seleccionar solo en caso exista sifón): </label>
							</td>
							<td>
								<select id="idCompartimientoSifonHacia" name="idCompartimientoSifonHacia" style="width:390px;" class="slct-medium">
                           	 		<option value="">--Seleccione--</option>
                        		</select>
                        	</td>
	                	</tr>
	                </table>
                    	
	            </div>
			</c:if>
        </div>
        <div class="txt-obligatorio">(*) Campos obligatorios</div>
        <p>&nbsp;</p>
	        <div style="text-align: center;">
	        	
				<div id="botonEditarCompartimiento" class="botones" style="display:inline-block;">
	        		<div  >
	        		<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarCompartimiento" title="Guardar" onclick=""/>
	        		</div>
				</div>
				<div class="lbl-ap-espacio" style="display:inline-block;"></div>
				<input id="btnCerrarMantenimientoCompartimiento" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
	        </div>
    </body>
</html>
