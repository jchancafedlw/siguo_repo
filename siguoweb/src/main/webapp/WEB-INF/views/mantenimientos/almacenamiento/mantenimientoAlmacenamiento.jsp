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
        <script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/almacenamiento/mantenimientoAlmacenamiento.js" />' charset="utf-8"></script>
        <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
    <body>
        
		<div id="formularioAlmacenamiento" class="form">
            <form id="formMantAlmacenamiento" action="/siguoweb/pages/almacenamiento/guardarAlmacenamiento" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
                <div id="divMensajeValidaFormMantAlmacenamiento" class="errorMensaje" style="display: none"></div>
					
			        <input type="hidden" id="longitudDiametroInicial" name="longitudDiametroInicial" value="${longitudDiametroInicial}">
			        <input type="hidden" id="ubicacionInicial" name="ubicacionInicial" value="${ubicacionInicial}">
					
					
                	<input type="hidden" id="idAlmacenamiento" name="idAlmacenamiento" value="${almacenamiento.idAlmacenamiento}">
                	<input type="hidden" id="accionAlmacenamiento" name="accionAlmacenamiento" value="${accionAlmacenamiento}">
                	
                	<input type="hidden" id="idUMCompartimientoHabilita" name="idUMCompartimientoHabilita" value="${idUMCompartimientoHabilita}">
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium"><label >Tanque N°:</label></div>
                    
                    <div>
                    	<input type="text" id="idNumeroTanqueAlmacenamiento" name="idNumeroTanqueAlmacenamiento" class="ipt-tnq-small" value="${almacenamiento.numero}" disabled/>
                    </div>
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium"><label>N° Serie: (*)</label></div>
                    <div>
                        <input type="text" id="idNumeroSerieAlmacenamiento" name="idNumeroSerieAlmacenamiento" maxlength=30 class="ipt-tnq-small" value="${almacenamiento.numeroSerie}" validate="[O]"/>
                    </div>
                </div> 
			
                <div class="filaForm" style="margin-bottom:10px;">                    
                    <div class="lbl-tnq-medium"><label>Mes Fabricaci&oacute;n</label></div>
                    <div>
                        <select id="idMesFabricacion" name="idMesFabricacion" class="slct-medium" validate="[O]">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoMesesFabricacion}" var="mf">
                                <option value='${mf.idMaestroColumna}' <c:if test="${almacenamiento.idMesFabricacion.idMaestroColumna==mf.idMaestroColumna}">selected</c:if>>${mf.descripcion}</option>
                            </c:forEach>
                        </select>
                    </div> 
	                
                    <div class="lbl-tnq-medium"><label>Año Fabricaci&oacute;n: </label></div>
                    <div>
                        <input type="text" id="idAnioFabricacionAlmacenamiento" name="idAnioFabricacionAlmacenamiento" maxlength=4 class="ipt-tnq-small" value="${almacenamiento.anioFabricacion}" />
                    </div>
                </div>
               
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium"><label>Longitud: </label></div>
                    <div>
                        <input type="text" id="idLongitudAlmacenamiento" name="idLongitudAlmacenamiento" class="ipt-tnq-small two-digits" value="${almacenamiento.longitud}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Unidad Medida de Longitud:</label></div>
                    <div>
                        <select id="idUMLongitudAlmacenamiento" name="idUMLongitudAlmacenamiento" class="slct-medium" validate="[O]">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoUMLongitud}" var="ml">
                                <option value='${ml.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadMedidaLongitud==ml.idUnidadMedida) || (ml.nombreCorto == longitudDiametroInicial)}">selected</c:if>>${ml.nombreLargo}</option>
                            </c:forEach>
                        </select>
                    </div> 
                </div>
                
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium"><label>Di&aacute;metro: </label></div>
                    <div>
                        <input type="text" id="idDiametroAlmacenamiento" name="idDiametroAlmacenamiento" class="ipt-tnq-small two-digits" value="${almacenamiento.diametro}" />
                    </div>
                    
                    <div class="lbl-tnq-medium"><label>Unidad Medida de Di&aacute;metro:</label></div>
                    <div>
                        <select id="idUMDiametroAlmacenamiento" name="idUMDiametroAlmacenamiento" class="slct-medium" validate="[O]">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoUMDiametro}" var="md">
                                <option value='${md.idUnidadMedida}' <c:if test="${(almacenamiento.idUnidadMedidaDiametro==md.idUnidadMedida) || (md.nombreCorto == longitudDiametroInicial)}">selected</c:if>>${md.nombreLargo}</option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium"><label>Ubicaci&oacute;n:</label></div>
                    <div>
                        <select id="idUMUbicacionAlmacenamiento" name="idUMUbicacionAlmacenamiento" class="slct-medium" validate="[O]">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoUbicacion}" var="ua">
                                <option value='${ua.idMaestroColumna}' <c:if test="${(almacenamiento.idUbicacionTanque==ua.idMaestroColumna) || (ua.descripcion== ubicacionInicial)}">selected</c:if>>${ua.descripcion}</option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium"><label >Capacidad Total:</label></div>
                    
                    <div>
                    	<input type="text" id="idCapacidadTotalAlmacenamiento" name="idCapacidadTotalAlmacenamiento" class="ipt-tnq-small two-digits" value="${almacenamiento.capacidad}" disabled/>
                    </div>
                </div>
			</form>
		</div>
			<div class="txt-obligatorio">(*) Campos obligatorios</div>
        	<p>&nbsp;</p>
	        <div style="text-align: center;">
	        	<div id="botonGuardarAlmacenamiento" class="botones" style="display:inline-block;">
	        		<div  >
	        		<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarAlmacenamiento" title="Guardar" onclick=""/>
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
			       	<div id="divEnlaceTagEliminarCompartimientoAlmacenamiento">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarCompartimientoAlmacenamiento" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar Compartimiento</span>
					</div>
				</div>
			</c:if>	
            <c:if test="${accionAlmacenamiento=='consultar'}">
				<p>&nbsp;</p>
               	<label style="font-size:20px; font-weight: bold; color: black; ">Producto Asociado</label>
               	<p>&nbsp;</p>
               	<div id='gridContenedorProductoAlmacenamiento' style="width:98%;"></div>
				<div id="divContextMenuProductoAlmacenamiento"></div>
			</c:if>
    </body>
</html>
