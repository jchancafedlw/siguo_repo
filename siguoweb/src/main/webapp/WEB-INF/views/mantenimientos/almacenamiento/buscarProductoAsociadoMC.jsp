<!--  
* Resumen                        
* Objeto                 : buscarProductoAsociadoMC.jsp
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
	  <script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/almacenamiento/buscarProductoAsociadoMC.js" />"charset="utf-8"></script>
	  <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
	</head>
	<body>
	<div id="formularioBuscarProductoBusquedaMC" class="form">
		<form id="formMantBuscarProductoBusquedaMC" action="" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
			<div id="divMensajeValidaformMantBuscarProductoBusquedaMC" class="errorMensaje" style="display: none"></div>
			<input type="hidden" id="idProductoSeleccionadoMC" name="idProductoSeleccionadoMC" value="${idProductoSeleccionadoMC}">
				<div class="filaForm">
                	<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Nombre Corto:</label>
                    </div>
                    <div>
                        <input type="text" id="idNombreCortoBusquedaMC" name="idNombreCortoBusquedaMC" style="width: 250px;" value=""  />
                    </div>
                </div>
				<div class="filaForm">
               		<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Nombre Largo:</label>
                    </div>
                    <div>
                        <input type="text" id="idNombreLargoBusquedaMC" name="idNombreLargoBusquedaMC" style="width: 250px;" value=""  />
                    </div>
                </div>
                
                <div style="width: 100%;">
					<div id="botonesProductoBusquedaMC" style="margin-bottom:10px;text-align:left;">
			        	<seg:botonTag code="MO" value="Buscar" styleClass="btn_a btn_small" id="btnBuscarProductoBusquedaMC" title="Buscar" onclick="" />
			        </div>
	      	    </div>
                
                <div style="width: 100%;" class="fila" style="margin-top:10px;">
	      			<div id='gridContenedorProductoBusquedaMC' style="width:50%;"></div>
	      			<div id="divContextMenuProductoBusquedaMC"></div>
	      		</div>
	      		
		</form>
		</div>
		<div style="text-align: center;">
			<div id="botonInsertarProductoBusquedaMC" class="botones" style="display:inline-block;">
    			<div>
    			<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnInsertarProductoMC" title="Guardar" onclick=""/>    			
    			</div>
			</div>
			<div class="lbl-ap-espacio" style="display:inline-block;"></div>
			<input id="btnCerrarBuscarProductoBusquedaMC" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
    	</div>
	</body>
	
</html>

