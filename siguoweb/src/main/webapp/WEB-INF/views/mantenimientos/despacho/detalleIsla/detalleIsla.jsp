<!--  
* Resumen                        
* Objeto                 : islas.jsp
* Descripción            : Vista que contiene lo relacionado a detalleIsla.
* Fecha de Creación      : 18/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS16.
* Autor                  : Cristian Gonzalez Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
-->
<!--  Agregar tipo de despacho -->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
        <script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/despachos/detalleIsla/detalleIsla.js" />"charset="utf-8"></script>
        <style type="text/css">
            .cajatipodespacho { width:150px !important;}
            .btn_large_isla{width:200px !important;}
        </style>
    </head>
    <body>        
        <div id="formularioIsla" class="form">
            <form id="formMantDetalleIslas" action="/siguoweb/pages/isla/guardarIsla"
                  method="post" enctype="multipart/form-data"
                  encoding="multipart/form-data">
                <div id="divMensajeValidaFormMantDetalleIslas" class="errorMensaje"
                     style="display: none">
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Isla N°:</label>
                    </div>
                    <div>
                        <input type="text" id="idNumeroIsla" name="idNumeroIsla" class="ipt-tnq-small" value="${numeroisla}" disabled />
                    </div>
                    
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Tipo de Despacho: (*)</label>
                    </div>
                    <div> 
                        <select
                            id="idTipoDespacho" name="idTipoDespacho" class="divcombo" validate="[O]">
                            <option value="">--Seleccione--</option>
                            <c:forEach items="${listadoTipoDespacho}" var="tb">
                                <option value='${tb.idMaestroColumna}'>
                                    ${tb.descripcion}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                     <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Marca: (*)</label>
                    </div>
                    <div>
                        <input type="text" id="marcaDetalleIsla" name="marcaDetalleIsla" class="ipt-tnq-small" validate="[O]" maxlength="50" value=""  />
                    </div>
                </div>
               
               <div class="filaForm" style="margin-bottom:10px;">
                   <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Modelo: (*)</label>
                    </div>
                    <div>
                        <input type="text" id="modeloDetalleIsla" name="modeloDetalleIsla" class="ipt-tnq-small" validate="[O]" maxlength="50" value=""  />
                    </div>
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Serie: (*)</label>
                    </div>
                    <div>
                        <input type="text" id="serieDetalleIsla" name="serieDetalleIsla" class="ipt-tnq-small" validate="[O]" maxlength="50" value=""  />
                    </div>
                </div>
                
                <div class="filaForm" style="margin-bottom:10px;">
                    
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Eléctrico:</label>
                    </div>
                    <div>
                        <select class="divcombo" validate="[0]" id="idElectrico" name="idElectrico">
                            <option value="1">SI</option>
                            <option value="0">NO</option>
                        </select>
                    </div>
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Mecánico:</label>
                    </div>
                    <div>
                        <select class="divcombo" validate="[0]" id="idMecanico" name="idMecanico">
                            <option value="1">SI</option>
                            <option value="0">NO</option>
                        </select>
                    </div>
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    
                </div>
                <div class="filaForm" style="margin-bottom:10px;">
                    <div class="lbl-tnq-medium cajatipodespacho">
                        <label>Total mangueras Lado 1:</label>
                    </div>
                    <div>
                        <input type="text" id="idTotalMangueraLado1" name="idTotalMangueraLado1" class="ipt-tnq-small" maxlength="3"  />
                    </div>
                <c:choose>
					<c:when test="${atiende=='DOS LADOS'}">
	                 <div class="filaForm">
	                     <div class="lbl-tnq-medium cajatipodespacho">
	                         <label>Total mangueras Lado 2:</label>
	                     </div>
	                     <div>
	                         <input type="text" id="idTotalMangueraLado2" name="idTotalMangueraLado2" class="ipt-tnq-small" maxlength="3" /> 
	                    </div>
	                </div>
	                </c:when>
	                <c:otherwise>
							<input type="hidden" id="idTotalMangueraLado2" name="idTotalMangueraLado2" class="ipt-tnq-small" maxlength="3" value="0" />			
					</c:otherwise>
				</c:choose>
                </div>
                
                 <div class="txt-obligatorio">(*) Campos obligatorios</div>                 
                 <div id="botonDetalleIsla" class="botones" style="margin-top:10px;">
                    <div style="display: inline-block;">
                        <seg:botonTag code="IN" value="Agregar Tipo de Despacho" styleClass="btn_a btn_large_isla" 
                                      id="btnGuardarDetalleIsla" title="Guardar" onclick="" />
                    </div>
                 </div>
                 <div id="contenedorListarDetalleIsla" style="margin-top:10px;">
					<!--grilla jQGrid  -->
					<table id='gridContenedorDetalleIslas_nuevo' style="width: 98%;"></table>
					<!--menus/Opciones Jqgrid -->
					<div id="divContextMenuDetalleIslas_nuevo"></div>
					<!--Enlaces del Menu  -->
					<div id="divTagEnlacesDetalleIslas_nuevo" style="display: none;">
						<div id="divEnlaceTagAgregarProducto_nuevo">
							<span class="pui-menuitem-icon ui-icon ui-icon-zoomin"></span>
							<seg:enlaceTag id="linkAgregarProducto_nuevo" code="IN" enlace=""
								value="Agregar Producto" onclick="" styleClass="a-ipt"></seg:enlaceTag>
							<span>Agregar Producto</span>
						</div>
						<div id="divEnlaceTagEditarDetalleIsla_nuevo">
							<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
							<seg:enlaceTag id="linkEditarDetalleIsla_nuevo" code="MO" enlace="" value="Editar Tipo Despacho"
								onclick="" styleClass="a-ipt"></seg:enlaceTag>
							<span>Editar Tipo Despacho</span>
						</div>
						<div id="divEnlaceTagEliminarDetalleIsla_nuevo">
							<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
							<seg:enlaceTag id="linkEliminarDetalleIsla_nuevo" code="EL" enlace="" value="Eliminar Tipo Despacho"
								onclick="" styleClass="a-ipt"></seg:enlaceTag>
							<span>Eliminar Tipo Despacho</span>
						</div>
					</div>
				</div>
            </form>
        </div>	
        <div id="botonDetalleIsla" class="botones" style="margin-top:10px;">
                    <input id="btnCerrarMantenimientoDetalleIsla" type="button" title="Cerrar"
                           class="btnCloseDialog btn-azul btn-small" value="Cerrar">
        </div>
    </body>
</html>