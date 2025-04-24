<!--  
* Resumen                        
* Objeto                 : mantenimientoProductoCompartimiento.jsp
* Descripción            : Vista que contiene el mantenimiento de los Productos.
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
        <script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/almacenamiento/mantenimientoProductoCompartimiento.js" charset="utf-8"></script>
        <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    </head>
    <body>
        
		<div id="formularioProductoCompartimiento" class="form">
            <form id="formMantProductoCompartimiento" action="/siguoweb/pages/almacenamiento/mantenimientoProductoCompartimiento" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
                <div id="divMensajeValidaFormMantProductoCompartimiento" class="errorMensaje" style="display: none"></div>
					<!-- <input type="hidden" id="idItem" name="idItem" value="${compartimiento.idItem}"> -->
							
                	<input type="hidden" id="idCompartimientoProducto" name="idCompartimientoProducto" value="${compartimiento.idCompartimiento}">
                	<input type="hidden" id="idExistente" name="idExistente" value="${idExistente}">
                	<input type="hidden" id="idProductoExistente" name="idProductoExistente" value="${idProductoExistente}">
                <div class="filaForm" style="margin-bottom:10px;">
                    <div style="width:140px;"><label >Tanque N°:</label></div>
                    
                    <div>
                    	<input type="text" id="idNumeroTanqueProductoCompartimiento" name="idNumeroTanqueProductoCompartimiento" class="ipt-tnq-small" value="${compartimiento.idAlmacenamiento.numero}" disabled/>
                    </div>
                </div>
                
                <div class="filaForm" style="margin-bottom:10px;">
                    <div style="width:140px;"><label>Capacidad Total:</label></div>
                    <div>
                        <input type="text" id="idCapacidadAlmacenamientoProducto" name="idCapacidadAlmacenamientoProducto" class="ipt-tnq-small" value="${compartimiento.idAlmacenamiento.capacidad}" disabled />
                    </div>
                </div> 
			
                <div class="filaForm" style="margin-bottom:10px;">
                    <div style="width:140px;"><label>Compartimiento N°:</label></div>
                    <div>
                        <input type="text" id="idNumeroCompartimiento" name="idNumeroCompartimiento" class="ipt-tnq-small" value="${compartimiento.numero}" disabled />
                    </div>
                </div> 
                
                <div class="filaForm" style="margin-bottom:10px;">	
                	<div style="width:140px;"><label>Capacidad Compartimiento:</label></div>
                    <div>
                        <input type="text" id="idCapacidadCompartimiento" name="idCapacidadCompartimiento" class="ipt-tnq-small" value="${compartimiento.idUnidMediCompartimiento.nombreCorto}" disabled />
                    </div>
                </div>
			</form>
			<p>&nbsp;</p>
           	<label style="font-size:20px; font-weight: bold; color: black; ">Producto Asociado</label>
			<div style="text-align: left;margin-top:10px;">
				<div id="botonAbrirBusquedaProducto" class="botones" style="display:inline-block;">
	        		<div>
	        		<seg:botonTag code="IN" value="Buscar Producto" styleClass="btn_a btn_medium" id="btnAbrirBusquedaProducto" title="Buscar Producto" onclick=""/>
	        		</div>
				</div>
			</div>
			<p>&nbsp;</p>
   			<div id='gridContenedorProductoCompartimiento' style="width:50%;"></div>
   			<div id="divContextMenuProductoCompartimiento"></div>
            
            <div id="divTagEnlacesProductoCompartimiento" style="display:none;">
		       	<div id="divEnlaceTagEliminarProductoCompartimiento">
		       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarProductoCompartimiento" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar Producto</span>
				</div>
			</div>
        </div>
        <p>&nbsp;</p>
        <div style="text-align: center;">
			<input id="btnCerrarMantenimientoProducto" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>
    </body>
</html>
