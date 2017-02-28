<!--  
* Resumen                        
* Objeto                 : mantenimientoBomba.jsp
* Descripción            : Vista que contiene el mantenimiento de los bombas.
* Fecha de Creación      : 03/08/2016.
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
        <script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/sistemaContraIncendio/mantenimientoBomba.js" />' charset="utf-8"></script>
        <link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
        <style type="text/css">
			.divbomba{width: 155px !important;}
			.divcombo{width: 200px !important;}
			.divcombomin{width: 100px !important;}
			.divinput{width: 175px !important;}
			.divbhp{width: 110px !important;}
		</style>
    </head>
	<body>	
	   <div id="formularioBomba" class="form">	 
			<form id="formMantenimientoBomba"  method="post" enctype="multipart/form-data"  encoding="multipart/form-data" >
				<div id="divMensajeValidaFormMantBombas" class="errorMensaje" style="display: none"></div>
	                 <input type="hidden" id="tipoBombaInicial" name="tipoBombaInicial"  value="${tipoBombaInicial}"> 
	                 <input type="hidden" id="tipoMotorInicial" name="tipoMotorInicial"  value="${tipoMotorInicial}"> 
	                 <input type="hidden" id="umPotenciaInicial" name="umPotenciaInicial" value="${umPotenciaInicial}"> 
	                 <input type="hidden" id="nBomba" name="nBomba" value="${nBomba}"> 
	                 <input type="hidden" id="accionMantenimientoBomba" name="accionMantenimientoBomba" value="${accionMantenimientoBomba}"> 
	                 <input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${bomba.idUnidadSupervisada.idUnidadSupervisada}">
	               	 <input type="hidden" id="idBombaIncendio" name="idBombaIncendio"  value="${bomba.idBombaIncendio}"/> 
	             	 <input type="hidden" id="ideCaudalNominal" name="ideCaudalNominal"  value="${ideCaudalNominal}"> 
	                 <input type="hidden" id="idePresionNominal" name="idePresionNominal"  value="${idePresionNominal}"> 
	                 <input type="hidden" id="idePotenciaMotor" name="idePotenciaMotor"  value="${idePotenciaMotor}"> 
	                 <input type="hidden" id="ideVelocidadMotor" name="ideVelocidadMotor"  value="${ideVelocidadMotor}"> 
	            <div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba"><label >Bomba N°:</label></div>
	                <div>
	                	<input type="text" id="idNumeroBomba" name="idNumeroBomba" class="divinput" value="${bomba.numeroBombaIncendio}" disabled/>
	                </div>
	            </div>
	            <div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba"><label>Tipo de Bomba(*):</label></div>
	                <div>
	                     <select id="idTipoBomba" name="idTipoBomba" class="divcombo" validate="[O]">
	                         <option value="">--Seleccione--</option>
	                         <c:forEach items="${listadoTipoBomba}" var="tb">
	                             <option value='${tb.idMaestroColumna}' <c:if test="${(bomba.idTipoBomba.idMaestroColumna==tb.idMaestroColumna) || (tb.descripcion==tipoBombaInicial)}">selected</c:if>>${tb.descripcion}</option>
	                         </c:forEach>
	                     </select>
	                </div> 
				</div>
				<div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba"><label>Marca</label></div>
	                <div>
	                     <input type="text" id="marcaBomba" name="marcaBomba" class="divinput" maxlength="255" style="width:622px !important;" value="${bomba.marcaBomba}"/>
	                </div> 
				</div>
				
				<div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba"><label>Certificaci&oacuten:</label></div>
	                <div>
	                     <input type="text" id="certificacionBomba" name="certificacionBomba" maxlength="255" style="width:622px !important;" class="divinput" value="${bomba.certificacionBomba}"/>
	                </div> 
				</div>
				
				<div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba"><label >Caudal Nominal(GPM)(*):</label></div>
	                <div>
	                  	<input type="text" id="idCaudalNominal" name="idCaudalNominal" maxlength="4" class="divinput" value="${bomba.caudalNominal}" validate="[O]"/>
	                </div>
	                <div style="width:110px;">
	                </div>
	                <div class="divbomba"><label >Presi&oacute;n Nominal(PSI)(*):</label></div>
	                    
	                <div>
	                  	<input type="text" id="idPresionNominal" name="idPresionNominal" maxlength="4" class="divcaja" value="${bomba.presionNominal}" validate="[O]"/>
	                </div>  
				</div>
				<div class="filaForm" style="margin-bottom:10px;">
	                <div class="divbomba"><label > Tipo Motor(*):</label></div>
	                <div>
	                      <select id="idTipoMotor" name="idTipoMotor" class="divcombo" validate="[O]">
	                          <option value="">--Seleccione--</option>
	                          <c:forEach items="${listadoTipoMotor}" var="tm">
	                              <option value='${tm.idMaestroColumna}' <c:if test="${(bomba.idTipoMotor.idMaestroColumna==tm.idMaestroColumna) || (tm.descripcion==tipoMotorInicial)}">selected</c:if>>${tm.descripcion}</option>
	                          </c:forEach>
	                      </select>
	                </div>                
	            </div>
	            <div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba"><label>Marca</label></div>
	                <div>
	                     <input type="text" id="marcaMotor" name="marcaMotor" class="divinput" maxlength="255" style="width:622px !important;" value="${bomba.marcaMotor}"/>
	                </div> 
				</div>
				
				<div class="filaForm" style="margin-bottom:10px;">
					<div class="divbomba"><label>Certificaci&oacuten:</label></div>
	                <div>
	                     <input type="text" id="certificacionMotor" name="certificacionMotor" class="divinput" maxlength="255" style="width:622px !important;" value="${bomba.certificacionMotor}"/>
	                </div> 
				</div>
				<div class="filaForm" style="margin-bottom:10px;">
	            	<div class="divbomba"><label > Potencia Motor(*):</label></div>
	                <div>
	                	<input type="text"  id="idPotenciaMotor" name="idPotenciaMotor" class="divinput two-digits" value="${bomba.potenciaMotor}" validate="[O]"/>
	                </div>
	                <div>
	                    <select id="idUnidadMedidaPotencia" name="idUnidadMedidaPotencia" class="divbhp" validate="[O]">
	                        <option value="">--Seleccione--</option>
	                        <c:forEach items="${listadoUMPotenciaMotor}" var="pm">
	                            <option value='${pm.idUnidadMedida}' <c:if test="${(bomba.idUnidadMedidaPotencia.idUnidadMedida==pm.idUnidadMedida) || (pm.nombreCorto==umPotenciaInicial)}">selected</c:if>>${pm.nombreCorto}</option>
	                        </c:forEach>
	                    </select>
	                 </div>                                
	                <div class="divbomba"><label > Velocidad del Motor (RPM)(*):</label></div>
	                <div>
	                  	<input type="text" id="idVelocidadMotor" maxlength="4" name="idVelocidadMotor" class="divcaja" value="${bomba.velocidadMotor}" validate="[O]" />
	                </div>
				</div>
		  	</form>
		</div>
		<div class="txt-obligatorio">(*) Campos obligatorios</div>
		<div class="botones">
			<c:if test="${accionMantenimientoBomba=='insertar'}">
				<seg:botonTag code="IN" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarBomba" title="Guardar" onclick=""/>
			</c:if>
			<c:if test="${accionMantenimientoBomba=='modificar'}">
				<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnGuardarBomba" title="Guardar" onclick=""/>
			</c:if>
       	    <input id="btnCerrarMantenimientoBomba"  type="button" title="Cerrar" class="btnCloseDialog btn-azul btn-small" value="Cerrar">
       	</div>
	</body>
</html>

