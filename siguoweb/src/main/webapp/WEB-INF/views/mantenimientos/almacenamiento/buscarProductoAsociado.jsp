<!--  
* Resumen                        
* Objeto                 : buscarProductoAsociado.jsp
* Descripción            : Vista que contiene la busqueda de producto.
* Fecha de Creación      : 22/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS15.
* Autor                  : Hernán Torres Sáenz.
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
	  <script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/almacenamiento/buscarProductoAsociado.js" />"charset="utf-8"></script>
	  <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
	</head>
	<body>
	<div id="formularioBuscarProductoBusqueda" class="form">
		<form id="formMantBuscarProductoBusqueda" action="" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
			<div id="divMensajeValidaformMantBuscarProductoBusqueda" class="errorMensaje" style="display: none"></div>
			<input type="hidden" id="idCompartimientoBP" name="idCompartimientoBP" value="${idCompartimientoBP}">
			<input type="hidden" id="idProductoSeleccionado" name="idProductoSeleccionado" value="${idProductoSeleccionado}">
				<div class="filaForm" style="margin-bottom:10px;">
                	<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Nombre Corto:</label>
                    </div>
                    <div>
                        <input type="text" id="idNombreCortoBusqueda" name="idNombreCortoBusqueda" style="width: 250px;" value=""  />
                    </div>
                </div>
				<div class="filaForm" style="margin-bottom:10px;">
               		<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Nombre Largo:</label>
                    </div>
                    <div>
                        <input type="text" id="idNombreLargoBusqueda" name="idNombreLargoBusqueda" style="width: 250px;" value=""  />
                    </div>
                </div>
                
                <div style="width: 100%;">
					<div id="botonesProductoBusqueda" style="margin-bottom:10px;text-align:left;">
			        		<seg:botonTag code="IN" value="Buscar" styleClass="btn_a btn_small" id="btnBuscarProductoBusqueda" title="Buscar" onclick="" />
			        </div>
	      	    </div>
                
                <div style="width: 100%;" class="fila" style="margin-top:10px;">
	      			<div id='gridContenedorProductoBusqueda' style="width:50%;"></div>
	      			<div id="divContextMenuProductoBusqueda"></div>
	      		</div>
	      		
		</form>
		</div>
		<div style="text-align: center;margin-top:10px;">
			<div id="botonInsertarProductoBusqueda" class="botones" style="display:inline-block;">
    			<div>
    			<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnInsertarProducto" title="Guardar" onclick=""/>
    			</div>
			</div>
			<div class="lbl-ap-espacio" style="display:inline-block;"></div>
			<input id="btnCerrarBuscarProductoBusqueda" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
    	</div>
	</body>
	
</html>

