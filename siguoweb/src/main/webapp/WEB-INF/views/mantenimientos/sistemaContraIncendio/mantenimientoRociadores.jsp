<!--  
* Resumen                        
* Objeto                 : mantenimientoRociadores.jsp
* Descripción            : Vista que contiene el mantenimiento de los Rociadores.
* Fecha de Creación      : 18/08/2016.
* PR de Creación         : OSINE_SFS-598-RSIS18.
* Autor                  : Víctor Rojas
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
	<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/sistemaContraIncendio/mantenimientoRociadores.js" />' charset="utf-8"></script>
	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
	<style type="text/css">
			.divbomba {width: 140px !important;}
			.divmarca{width: 160px !important;}
			.divcombo {width: 150px !important;}
			.divcombomin {width: 100px !important;}
			.divinput {width: 60px !important;}
			.thead{background:#002c53;color:#fff;font-weight:bold;}
			.paddingBetweenCols td{ padding:0 5px 0 5px; }
/* 			.paddingBetweenCols tr{ padding:0 3px 0 3px; } */
	</style>
</head>
<body>
	<div id="formularioRociador" class="form">
		<form id="formMantenimientoRociador" name="formMantenimientoRociador" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
			<div id="divMensajeValidaFormMantRociador" class="errorMensaje" style="display:none;"></div>			
			 <input type="hidden" id="accionMantenimientoRociador" name="accionMantenimientoRociador" value="${accionMantenimientoRociador}"> 
             <input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${rociador.idUnidadSupervisada.idUnidadSupervisada}">
             <input type="hidden" id="idRociador" name="idRociador"  value="${rociador.idRociador}"/>            
           <div class="fila-Form">
           		<label style="font-size:15px; font-weight: bold; color: black; ">
           			Ubicación y Cantidad de Rociadores
           		</label>
           </div>
           <div id="idUbicacion1">
	           	<div class="fila-Form" style="margin-bottom:10px;">
	           		<div class="subTituloAS" style="color: #0156a1;font-weight:bold; float:left; margin-right:5px;">
	           		  1. CUARTO DE BOMBAS CONTRA INCENDIO
	           		</div>
	           		<div id="radios1" style="width:60%;float:right;margin-top:10px;">
	           		 	<div style="width:60px;float:left;">
		           		    <input type = "radio" name="radios1" id="radio1si" value = "Si" checked="checked" codigo="${codigoCuartoBombas}" />
		           		    <label for="radio1si"  class="radio">Si</label>
		           		</div>
		           		<div style="width:60px;float:left;">
		                 	<input type = "radio" name="radios1" id="radio1no" value = "No" codigo="${codigoCuartoBombas}" />
		                 	<label for="radio1no" class="radio">No</label>
		                 </div>	  
		                 <div style="clear:both;"></div>
	                 </div>
	                 <div style="clear:both;"></div>
	           	</div>           
            	<div class="fila-Form" id="idtabla1">
           			<table class="paddingBetweenCols">
           				<thead height="20px">
           					<th style="display: none,"></th>
           					<td class="thead" style="text-align: center;">Cantidad (*)</td>
           					<td class="thead" style="text-align: center;">Marca (*)</td>
           					<td class="thead" style="text-align: center;">Color de Bulbo (*)</td>
           					<td class="thead" style="text-align: center;">Temperatura (°C)</td>
           					<td class="thead" style="text-align: center;">FactorK (*)</td>           					
           				</thead>
           				<tbody>
           						<td>
           							<div>
										<input type="text" id="idRoceador1" name="idRoceador1" style="width:50px;display:none;" value="${rociador1.idRociador}" />
									</div>
           						</td>
           						<td>
           							<div>
										<input type="text" id="idCantidad1" name="idCantidad1" maxlength="10" class="divinput"  value="${rociador1.cantidad}" validate="[O]"/>
									</div>
           						</td>
           						<td>
           							<div>
										<input type="text" id="idMarca1" name="idMarca1" class="divmarca" value='${rociador1.marca}' maxlength="150" />
									</div>
           						</td>
           						<td>
           							<div>
										<select id="idColorBulbo1" name="idColorBulbo1"
											class="divcombo" validate="[O]">
											<option value="">Seleccione</option>
											<c:forEach items="${listaColores}" var="mc">
												    <option value='${mc.idMaestroColumna}'
													<c:if test="${(rociador1.idColorBulbo.idMaestroColumna==mc.idMaestroColumna)}">selected</c:if>>${mc.descripcion}</option>
											</c:forEach>
										</select>
									</div>
           						</td>
           						<td>
           							<div>
										<input type="text" id="idTemperatura1" name="idTemperatura1" class="divinput two-digits" value='${rociador1.temperatura}' />
									</div>
           						</td>
           						<td>
           							<div>
										<input type="text" id="idFactork1" name="idFactork1" class="divinput two-digits" value='${rociador1.factorK}' validate="[O]"/>
									</div>
           						</td>
           				</tbody>
           			</table>
           		</div>
           </div>           
           <div id="idUbicacion2">
           		<div class="fila-Form" style="margin-bottom:10px;">
	           		<div class="subTituloAS" style="color: #0156a1;font-weight:bold; float:left; margin-right:5px ">
	           			2. PLATAFORMA DE ENVASADO
	           		</div>
	           		<div style="width:60px;"></div>
	           		    <div id="radios2"  style="width:60%;float:right;margin-top:10px;">
		           		    <div style="width:60px;float:left;">
		                          <input type="radio" name="radios2" id="radio2si" value="Si" checked="checked" codigo="${codigoRociadorPlataforma}" />
		                          <label for="radio2si"  class="radio">Si</label>
							</div>
							<div style="width:60px;float:left;">                                    
		                          <input type="radio" name="radios2" id="radio2no" value="No" codigo="${codigoRociadorPlataforma}" />
		                          <label for="radio2no"  class="radio">No</label>
							</div>
							<div style="clear: both"></div>
	                    </div>
	                    <div style="clear:both;"></div>
	                </div>
          	 		<div class="fila-Form" id="idtabla2">
           				<table class="paddingBetweenCols">
	           				<thead height="20px">
	           					<th style="display: none,"></th>
	           					<td class="thead" style="text-align: center;">Cantidad (*)</td>
	           					<td class="thead" style="text-align: center;">Marca (*)</td>
	           					<td class="thead" style="text-align: center;">Color de Bulbo (*)</td>
	           					<td class="thead" style="text-align: center;">Temperatura (°C)</td>
	           					<td class="thead" style="text-align: center;">FactorK (*)</td>
	           					
	           				</thead>
	           				<tbody>
	           						<td>
	           							<div>
											<input type="text" id="idRoceador2" name="idRoceador2" style="width:50px;display:none;" value="${rociador2.idRociador}" />
										</div>
	           						</td>
	           						<td>
	           							<div>
											<input type="text" id="idCantidad2" name="idCantidad2" maxlength="10" class="divinput" value="${rociador2.cantidad}" validate="[O]"/>
										</div>
	           						</td>
	           						<td>
	           							<div>
											<input type="text" id="idMarca2" name="idMarca2" class="divmarca" value="${rociador2.marca}"  maxlength="150" />
										</div>
	           						</td>
	           						<td>
	           							<div>
											<select id="idColorBulbo2" name="idColorBulbo2"
												class="divcombo" validate="[O]">
												<option value="">Seleccione</option>
												<c:forEach items="${listaColores}" var="co">
														<option value='${co.idMaestroColumna}'
														<c:if test="${(rociador2.idColorBulbo.idMaestroColumna==co.idMaestroColumna)}">selected</c:if>>${co.descripcion}</option>
												</c:forEach>
											</select>
										</div>
	           						</td>
	           						<td>
	           							<div>
											<input type="text" id="idTemperatura2" name="idTemperatura2" class="divinput two-digits" value="${rociador2.temperatura}"/>
										</div>
	           						</td>
	           						<td>
	           							<div>
											<input type="text" id="idFactork2" name="idFactork2" class="divinput two-digits" value="${rociador2.factorK}" validate="[O]"/>
										</div>
	           						</td>
	           				</tbody>
	           		</table>
           		</div>
          	</div>	
        </form>
    </div>
    <div class="txt-obligatorio">(*) Campos obligatorios</div>
   	<div class="botones" id="botonRociador">
   		<c:if test="${accionMantenimientoRociador=='insertar'}">
			<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarRociador" title="Guardar" onclick=""/>
		</c:if>
		<c:if test="${accionMantenimientoRociador=='modificar'}">
			<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarRociador" title="Guardar" onclick=""/>
		</c:if>
		<input id="btnCerrarMantenimiento"  type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">	
	</div>		  
</body>
</html>    