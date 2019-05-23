<!--  
* Resumen                        
* Objeto                 : mantenimientoDetalleEditarIsla.jsp
* Descripción            : Vista que contiene lo relacionado a editar detalleIsla.
* Fecha de Creación      : 24/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS16.
* Autor                  : Cristian Gonzalez Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
-->
<!--  Carga al inicio -->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
         <script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/despachos/detalleIsla/editarDetalleIsla.js" />"charset="utf-8"></script>
         <style type="text/css">
            .cajatipodespacho { width:150px !important;}
        </style>
    </head>
    <body>        
        <div id="formularioEditarDetalleIsla" class="form">
            <form id="formMantEditarDetalleIslas" 
                  method="post" enctype="multipart/form-data"
                  encoding="multipart/form-data" action="">
                  <input type="hidden" id="accionMantenimientoDetalleIsla" name="accionMantenimientoDetalleIsla" value="${accionMantenimientoDetalleIsla}" />
                <div id="divMensajeValidaFormMantEditarDetalleIslas" class="errorMensaje"
                     style="display: none">
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Isla N°:</label>
                    </div>
                    <div>
                        <input type="text" id="idNumeroIsla" name="idNumeroIsla" class="ipt-tnq-small"  value="${detalle.idIsla.numeroIsla}"  disabled />
                    </div>
 					<div class="lbl-tnq-medium cajatipodespacho">
                        <label>Tipo de Despacho N°:</label>
                    </div>
                    <div>
                        <input type="text" id="idNumeroDetalleIsla" name="idNumeroDetalleIsla" class="ipt-tnq-small" value="${detalle.numero}" disabled />
                    </div>
                </div>

                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Tipo de Despacho: (*)</label>
                    </div>
                    <div> 
                        <select
                            id="idTipoDespacho_upd" name="idTipoDespacho_upd" class="divcombo" validate="[O]">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoTipoDespacho}" var="tb">
                                <option value='${tb.idMaestroColumna}'
								<c:if test="${(detalle.tipoDespacho.idMaestroColumna==tb.idMaestroColumna)}">selected</c:if>>${tb.descripcion}
								</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Marca: (*)</label>
                    </div>
                    <div>
                        <input type="text" id="marcaDetalleIsla_upd" name="marcaDetalleIsla_upd" class="ipt-tnq-small" validate="[O]" maxlength="50" value="${detalle.marca}"  />
                    </div>
                </div>
                
                <div class="filaForm" style="margin-bottom:10px;">
                   <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Modelo: (*)</label>
                    </div>
                    <div>
                        <input type="text" id="modeloDetalleIsla_upd" name="modeloDetalleIsla_upd" class="ipt-tnq-small" validate="[O]" maxlength="50" value="${detalle.modelo}"  />
                    </div>
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Serie: (*)</label>
                    </div>
                    <div>
                        <input type="text" id="serieDetalleIsla_upd" name="serieDetalleIsla_upd" class="ipt-tnq-small" validate="[O]" maxlength="50" value="${detalle.serie}"  />
                    </div>
                </div>
                
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Eléctrico:</label>
                    </div>
                    <div>
                        <select class="divcombo" validate="[0]" id="idElectrico_upd" name="idElectrico_upd">
                        <c:choose>
							<c:when test="${detalle.estadoElectrico=='SI'}">
									<option value="1" selected>SI</option>
									<option value="0">NO</option>
							</c:when>
							<c:otherwise>
									<option value="1" >SI</option>
									<option value="0" selected>NO</option>
							</c:otherwise>
						</c:choose>
                        </select>
                    </div>
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Mecánico:</label>
                    </div>
                    <div>
                        <select class="divcombo" validate="[0]" id="idMecanico_upd" name="idMecanico_upd">
                        <c:choose>
							<c:when test="${detalle.estadoMecanico=='SI'}">
									<option value="1" selected>SI</option>
									<option value="0">NO</option>
							</c:when>
							<c:otherwise>
									<option value="1" >SI</option>
									<option value="0" selected>NO</option>
							</c:otherwise>
						</c:choose>
                        </select>
                    </div>
                </div>
                <!--  
                <div class="filaForm" style="margin-bottom:10px;">
                </div>
                -->
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Total mangueras Lado 1:</label>
                    </div>
                    <div>
                        <input type="text" id="idTotalMangueraLado1_upd" name="idTotalMangueraLado1_upd" class="ipt-tnq-small" maxlength="3" value="${detalle.nroManguerasLado1}"  />
                    </div>
                    
                <c:choose>
					<c:when test="${atiende=='DOS LADOS'}">
		                <div class="lbl-tnq-medium cajatipodespacho">
		                    <label>Total mangueras Lado 2:</label>
		                </div>
		                <div>
		                    <input type="text" id="idTotalMangueraLado2_upd" name="idTotalMangueraLado2_upd" class="ipt-tnq-small" maxlength="3" value="${detalle.nroManguerasLado2}" />
		                </div>
					</c:when>	
					<c:otherwise>
						<input type="hidden" id="idTotalMangueraLado2_upd" name="idTotalMangueraLado2_upd" class="ipt-tnq-small" maxlength="3" value="0" />                
					</c:otherwise>
                </c:choose>
                </div>
                <div class="txt-obligatorio">(*) Campos obligatorios</div>
            </form>
        </div>
        <!--  btn Agregar Producto -->
        <div class="filaForm">
            <div class="botones">
				<div style="margin-bottom:10px;text-align:right;" id="btnProductoBuscarDiv_editar_TipoDespacho">
			        <input type="button" title="Nuevo" id="btnAbrirBuscarProducto_editar_TipoDespacho" class="btn_a btn_large" name="" value="Buscar Producto">
				</div>
			</div>	
		</div>
        <!-- grilla -->
        <div id="contenedorListaProductosAsociadosEnDetalleEditarTipoDespacho_editar_TipoDespacho">
			<!--grilla jQGrid  -->
			<table id='gridContenedorProductosAsociadosEnDetalleEditarTipoDespacho_editar_TipoDespacho' style="width: 98%;"></table>	
			<!--menus/Opciones Jqgrid -->
			<div id="divContextMenuProductosAsociadosEnDetalleEditarTipoDespacho_editar_TipoDespacho"></div>	
			<!--Enlaces del Menu-->  
			<div id="divTagEnlacesProductosAsociadosEnEditarTipoDespacho_editar_TipoDespacho" style="display: none;">
				<div id="divEnlaceTagEliminarProducto_editar_TipoDespacho">
					<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
					<seg:enlaceTag id="linkEliminarProductoDetalleIslaTipoDespacho_editar_TipoDespacho" code="EL" enlace="" value="Eliminar" onclick="" styleClass="a-ipt"></seg:enlaceTag>
					<span>Eliminar</span>
				</div>
			</div>
		</div>        			
		<div class="botones" style="margin-top:10px;">
        	<div style="display: inline-block;">
         		<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEditarDetalleIsla" title="Guardar" onclick="" />
          </div>
          <input id="btnCerrarMantenimientoEditarDetalleIsla" type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar" />
		</div>        
    </body>
</html>