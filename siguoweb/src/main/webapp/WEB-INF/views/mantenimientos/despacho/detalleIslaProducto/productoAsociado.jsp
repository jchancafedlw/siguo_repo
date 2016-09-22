<!--  
* Resumen                        
* Objeto                 : islas.jsp
* Descripción            : Vista que contiene lo relacionado a detalleIslaProducto.
* Fecha de Creación      : 25/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS17.
* Autor                  : Cristian Gonzalez Torres/Victor.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
-->
<!--  Agregar Producto a Detalle Isla -->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
        <script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/despachos/detalleIslaProducto/productoAsociado.js" />"charset="utf-8"></script>
        <style type="text/css">
            .cajatipodespacho { width:150px !important;}
        </style>
    </head>
    <body>      
        <div id="formularioAddProducto" class="form">
        	<input type="hidden" id="accionMantenimientoDetalleIsla" name="accionDetalleIslaProducto" value="${accionDetalleIslaProducto}" />
            <form id="formMantDetalleIslasProductoAsociado" action="" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Isla N°:</label>
                    </div>
                    <div>
                        <input type="text" id="idNumeroIsla" name="idNumeroIsla" class="ipt-tnq-small" value="${Detalle.idIsla.numeroIsla}" disabled />
                    </div>
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Tipo Despacho N°:</label>
                    </div>
                    <div>
                        <input type="text" id="idNumeroDetalleIsla" name="idNumeroDetalleIsla" class="ipt-tnq-small" value="${Detalle.numero}" disabled />
                    </div>
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Atiende:</label>
                    </div>
                    <div>
                        <input type="text" class="ipt-tnq-small" value="${atiende}" disabled />
                    </div>
                </div>  
                <div class="filaForm" style="margin-bottom:10px;">
               		<div  class="botones">
						<div id="btnProductoBuscarDiv" style="margin-bottom:10px;text-align:right;">
			        		<seg:botonTag code="IN" value="Buscar Producto" styleClass="btn_a btn_large" id="btnAbrirBuscarProducto" title="Nuevo" onclick="" />
			            </div>
        			</div>	
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-large">
                        <h1 style="color:#002c53;font-size:18px;">Productos Asociados:</h1>
                    </div>
                </div>
                <!--INICIO GRILLA DE LOS PRODUCTOS ASOCIADOS -->
			   	 <div id="contenedorListaProductosAsociadosDetalleIsla">
					<!--grilla jQGrid  -->
					<table id='gridContenedorProductosAsociadosEnDetalle_editar' style="width: 98%;"></table>
					<!--menus/Opciones Jqgrid -->
					<div id="divContextMenuProductosAsociadosEnDetalle_editar"></div>
					<!--Enlaces del Menu-->  
					<div id="divTagEnlacesProductosAsociadosEnDetalle_editar" style="display: none;">
						<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
						<seg:enlaceTag id="linkEliminarProductoDetalleIsla_editar" code="EL" enlace="" value="Eliminar" onclick="" styleClass="a-ipt"></seg:enlaceTag>
						<span>Eliminar</span>
					</div>
				</div>
				<!--FIN GRILLA DE LOS PRODUCTOS ASOCIADOS -->
			</form>
        </div>	
        <div  class="botones" style="margin-top:10px;">
                    <input id="btnCerrarMantenimientoDetalleIslaProducto" type="button" title="Cerrar"
                           class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>		
    </body>
</html>