<!--  
* Resumen                        
* Objeto                 : mantenimientoConsultaIslas.jsp
* Descripción            : Vista que contiene la busqueda de productos
* Fecha de Creación      : 22/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS15.
* Autor                  : Victor Rojas Barboza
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
	  <script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/despachos/buscarProductos.js" />"charset="utf-8"></script>
	</head>
	<body>
	<div id="formularioBuscarProducto" class="form">
		<form id="formMantBuscarProducto" action="" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
		<input type="hidden" id="accionBuscarProducto" name="accionBuscarProducto" value="${accionBuscarProducto}" />
			<div id="divMensajeValidaformMantBuscarProducto" class="errorMensaje" style="display: none"></div>
				<div class="filaForm" style="margin-bottom:10px;">
                	<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Nombre Corto:</label>
                    </div>
                    <div>
                        <input type="text" id="idNombreCorto" name="idNombreCorto" class="ipt-tnq-small" value="" maxlength="20"  />
                    </div>
                </div>
				<div class="filaForm" style="margin-bottom:10px;">
               		<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Nombre Largo:</label>
                    </div>
                    <div>
                        <input type="text" id="idNombreLargo" name="idNombreLargo" class="ipt-tnq-small" value="" maxlength="20"  />
                    </div>
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
					<div id="botonesProducto" style="text-align:left;">
			        		<seg:botonTag code="IN" value="Buscar" styleClass="btn_a btn_small" id="btnBuscarProducto" title="Buscar" onclick="" />
			        </div>
	      	    </div>
	      		<div id="contenedorListaProductosDetalleIslas_buscarProducto" style="margin-bottom:10px;">
					<!--grilla jQGrid  -->
					<table id='gridContenedorProductosDetalleIslas_buscarProducto' style="width: 98%;"></table>
			
				</div>
	      		<div class="filaForm">
               		<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Lado:</label>
                    </div>
                    <div>
                        <select id="idLado" name="idLado" class="divcombo" validate="[O]">
                            <c:forEach items="${listaLados}" var="lado">
                                <option value='${lado.idMaestroColumna}'>${lado.descripcion}</option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
               		<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Componente de almacenamiento (*):</label>
                    </div>
                    <div>
                        <select id="idCompartimientoManguera" name="idCompartimientoManguera" class="divcombo" validate="[O]" style="width: 400px;">
                        	<option value="">--SELECCIONE--</option>
                        </select>
                    </div>
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
               		<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Valor actual del totalizador de ventas (*):</label>
                    </div>
                    <div>
                        <input type="text" id="valorActualTotalizadorVentas" name="valorActualTotalizadorVentas" validate="[O]" class="ipt-tnq-small two-digits" value="" maxlength="10"  />
                    </div>
                </div>
			</form>
		</div>
		<div class="botones" style="margin-top: 15px;">
			<c:if test="${accionBuscarProducto=='agregarProducto'}">
				<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarProducto" title="Guardar" onclick=""/>
			</c:if>
			<c:if test="${accionBuscarProducto=='modificar'}">
				<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarProducto" title="Guardar" onclick=""/>
			</c:if>
			<input id="btnCerrarMantenimientoProducto" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>
	</body>
</html>