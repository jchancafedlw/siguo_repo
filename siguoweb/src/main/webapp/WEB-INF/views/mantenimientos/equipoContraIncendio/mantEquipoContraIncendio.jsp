<!--  
* Resumen		
* Objeto			: mantEquipoContraIncendio.java
* Descripción		: Diseño de formulario mantEquipoContraIncendio
* Fecha de Creación	: 26/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 06
* Autor				: Victoria Ubaldo 
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
-->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
	<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/equipoContraIncendio/mantEquipocontraIncendio.js" />' charset="utf-8"></script>
	    <style>	
			.display{display:none;}				
		</style>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
	</head>
<body>
	<div style="margin-top:10px;margin-left:1%;">
		<div id="formularioEquipoContraIncendio" class="form" class="fila <c:if test="${tipo=='CO'}">display</c:if>">
	   		<form id="formMantEquipoContraIncendio" action="/siguoweb/pages/tanque/guardarEquipo" method="post" enctype="multipart/form-data" encoding="multipart/form-data">
	    		<div id="divMensajeValidaFormMantEquipoContraIncendio" class="errorMensaje" style="display: none"></div>
				<input type="hidden" id="idEquipoContraIncendio" name="idEquipoContraIncendio"  value="${equipo.idEquipoContraIncendio}"/> 
               		<!-- Se envia el parametro  accionMantenimientoEquipo--> 
              	 	<input type="hidden" id="accionMantenimientoEquipo" name="accionMantenimientoEquipo" value="${accionMantenimientoEquipo}"> 
              		<div style="width: 100%;">
					<div class="filaForm">
	                    <div class="lbl-ap-large"><label style="font-size:15px; font-weight: bold; color: black; ">Equipo</label></div>
	                    <div>
	                    	<label style="font-size:15px; font-weight: bold; color: black; ">Cantidad</label>
		                    <input type="hidden" id="idUnidadSupervisada" maxlength="5" name="idUnidadSupervisada.idUnidadSupervisada" value="${idUnidadSupervisada}"> 
	                    </div>
	                </div>
                	<p>&nbsp;</p>
					<div class="filaForm">
	                    <div class="lbl-ap-large"><label >Gabinetes de mangueras Clase I:</label></div>
	                    <div class="ipt-medium">
	                    	<input type="text" style="width:80px;" maxlength="5"  id="txtGabinetesManguerasClaseI" name="gabineteManguerasClaseI"  value="${equipo.gabineteManguerasClaseI}" class="ipt-ap-small" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if> />
	                    </div>
	                </div>		            
	                <div class="filaForm">
	                    <div class="lbl-ap-large"><label >Gabinetes de mangueras Clase II:</label></div>
	                     <div class="ipt-medium">
	                    <input type="text" style="width:80px;" maxlength="5"  id="txtGabinetesManguerasClaseIi" name="gabineteManguerasClaseIi" value="${equipo.gabineteManguerasClaseIi}" class="ipt-ap-small" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if> />
	                    </div>
	                </div>
	                <div class="filaForm">
	                    <div class="lbl-ap-large"><label >Gabinetes de mangueras Clase III:</label></div>
	                     <div class="ipt-medium">
	                    <input type="text" style="width:80px;" maxlength="5"  id="txtGabinetesManguerasClaseIii" name="gabineteManguerasClaseIii"  value="${equipo.gabineteManguerasClaseIii}"  class="ipt-ap-small" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if> />
	                    </div>
	                </div>
	                <div class="filaForm">
	                    <div class="lbl-ap-large"><label >Conexión de Bomberos:</label></div>
	                    <div class="ipt-medium">
	                    	<input type="text" style="width:80px;" maxlength="5"  id="txtConexionBomberos" name="conexionBomberos" value="${equipo.conexionBomberos}" class="ipt-ap-small" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if> />
	                    </div>
	                </div>
	                <div class="filaForm">
	                    <div class="lbl-ap-large"><label >Monitores de Agua:</label></div>
	                     <div class="ipt-medium">
	                    	<input type="text" style="width:80px;" maxlength="5"  id="txtMonitoresAgua" name="monitoresAgua" value="${equipo.monitoresAgua}" class="ipt-ap-small" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if> />
	                    </div>
	                </div>
	                 <div class="filaForm">
	                    <div class="lbl-ap-large"><label >Hidrantes dentro de la Planta:</label></div>
	                    <div class="ipt-medium">
	                    	<input type="text"  style="width:80px;" maxlength="5"  id="txtHidrantedePlanta" name="hidrantesPlanta" value="${equipo.hidrantesPlanta}" class="ipt-ap-small" <c:if test="${tipo=='CO'}">disabled="disabled"</c:if> />
	                    </div>
	                </div>
	                <div class="filaForm">
	              		<div class="txt-obligatorio">(*) Campos obligatorios</div>
	                </div>
                	<p>&nbsp;</p>                	
	  				<div  class="botones">
			        	<div id="botonEquipoContraIncendios" style="display:inline-block;">
			        		<div class="fila <c:if test="${tipo=='CO'}">display</c:if>">
			        			<seg:botonTag code="MO" value="Guardar" styleClass="btn_a btn_small" id="btnEquipoContraIncendio" title="Guardar" onclick=""/>
			        		</div>
			        	</div>
      				</div>
				</div>	
			</form>
		</div>
	</div>
</body>
</html>