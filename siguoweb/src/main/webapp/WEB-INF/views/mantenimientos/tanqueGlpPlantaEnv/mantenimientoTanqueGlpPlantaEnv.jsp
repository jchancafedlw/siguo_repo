<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
   		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/tanqueGlpPlantaEnv/mantenimientoTanqueGlpPlantaEnv.js" charset="utf-8"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"  />

		<style type="text/css">
			.numeroSerieTanque{
			    text-transform: initial !important;
			}
			.equipamientoPadre{
				color: red !important;
			}
			#gridConsultaAccesoriosTanqueGlpPlantaEnv .ui-state-hover .equipamientoPadre{
				color: white !important;
			} 
		</style>
    </head>
    <body>
    	<form 
    		id="formMantTanqueGlpPlantaEnv"
    		action="/siguoweb/pages/tanqueGlpPlantaEnv/guardarMantenimientoTanqueGlpPlantaEnv" 
    		method="post" 
    		enctype="multipart/form-data" 
    		encoding="multipart/form-data">
    		
			<div class="container-fluid">
				<div class="row">
					<div class="col-12">
						<input type="hidden" id="idTanqueGlpPlantaEnv" name="idTanqueGlpPlantaEnv" value="${tanqueDTO.idTanqueGlpPlantaEnv}">
					</div>
				</div>
				<div class="row">
					<div class="col-12">
						<div id="divMensajeValidaFormMantTanqueGlpPlantaEnv" class="errorMensaje" style="display: none"></div>
					</div>
				</div>
				
			  <div class="row">
			    <div class="col-4">
				  <div class="form-group">
				    <label for="numero">Tanque Nº</label>
				    <input 
				    	type="text"
				    	id="numero" 
				    	name="numero"
  					   	class="form-control"
  					   	validate="[O]"
  					   	value="${tanqueDTO.numero}"
				    	disabled>
				  </div>
			    </div>
			    
			    <div class="col-4">
				  <div class="form-group">
				    <label for="numeroSerie">N&#186; Serie (*)</label>
				    <input 
				    	type="text" 
				    	class="form-control numeroSerieTanque" 
				    	id="numeroSerie" 
				    	name="numeroSerie"
				    	maxlength=30
				    	validate="[O]"
				    	value="${tanqueDTO.numeroSerie}">
				  </div>
			    </div>
			    
			    <div class="col-4">
				  <div class="form-group">
				    <label for="idEstadoTanque">Estado (*)</label>
	                <select id="idEstadoTanque" name="idEstadoTanque" class="form-control" validate="[O]">
                       <option value="">--Seleccione--</option>
                	        <c:forEach items="${estadoTanqueList}" var="bean">
                           <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idEstadoTanque == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                       </c:forEach>
                  	</select>
				  </div>
			    </div>	  
			  </div>  
			  
			  <div class="row"> 
			      
			    <div class="col-4">
				  <div class="form-group">
				    <label for="fechaInstalacion">Fecha de Instalaci&oacute;n</label>
				    <input 
				    	type="text" 
				    	id="fechaInstalacion" 
				    	name="fechaInstalacion"
				    	class="form-control"
				    	value="${tanqueDTO.fechaInstalacion}">
				  </div>
			    </div>
			    
			    <div class="col-4">
				  <div class="form-group">
				    <label for="capacidadTotal">Capacidad total, galones (*)</label>
				    <input 
				    	type="text" 
				    	id="capacidadTotal" 
				    	name="capacidadTotal"
				    	maxlength=5
				    	class="form-control"
				    	validate="[O]"
				    	value="${tanqueDTO.capacidadTotal}">
				  </div>
			    </div>
			  </div>
			  
			  <div class="row">
			  	<div class="col-4">
 					<div class="form-group">
				    	<label for="idMesFabricacion">Mes de Fabricaci&oacute;n</label>
    		            <select id="idMesFabricacion" name="idMesFabricacion" class="form-control">
                           <option value="">--Seleccione--</option>
                           <c:forEach items="${mesFabricacionList}" var="bean">
                               <option value='${bean.idMaestroColumna}' <c:if test="${tanqueDTO.idMesFabricacion == bean.idMaestroColumna}">selected</c:if>>${bean.descripcion}</option>
                           </c:forEach>
                      	</select>
				  </div>
			  	</div>
			  	<div class="col-4">
 					<div class="form-group">
				    	<!-- <label for="anioFabricacion">A&#241;o de Fabricaci&oacute;n</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="anioFabricacion" 
				    		name="anioFabricacion"
				    		maxlength=4
				    		value="${tanqueDTO.anioFabricacion}"> -->
				    	<label class="lbl-tit">A&#241;o de Fabricaci&oacute;n:</label> <br>
						<select class="form-control" id="anioFabricacion" name="anioFabricacion">
						  <option value="">Seleccionar Año</option>
						</select>
						
						<script>
						  var currentYear = new Date().getFullYear();
						  var select = document.getElementById("anioFabricacion");
						  var tanqueDTOAnioFabricacion = parseInt("${tanqueDTO.anioFabricacion}");
						  
						  for (var i = currentYear; i >= 1950; i--) {
						    var option = document.createElement("option");
						    option.text = i;
						    option.value = i;
						    
						    if (i === tanqueDTOAnioFabricacion) {
						      option.selected = true;
						    }
						    
						    select.appendChild(option);
						  }
						</script>
				  </div>				
			  	</div>
			  	<div class="col-4">
 					<div class="form-group">
				    	<label for="nombreFabricante">Nombre del Fabricante</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="nombreFabricante" 
				    		name="nombreFabricante"
				    		maxlength=100
				    		value="${tanqueDTO.nombreFabricante}"
				    		onkeydown="eliminarEspacioInicial(event)">
				  </div>
			  	</div>
			  </div>
			  
			  <div class="row">
				  	<div class="col-4">
				  	 	<div class="form-group">
					    	<label for="idTipoTanque">Tipo de Tanque (*)</label>
	   		                <select id="idTipoTanque" name="idTipoTanque" class="form-control" validate="[O]">
	                         <option value="">--Seleccione--</option>
	                  	        <c:forEach items="${tipoTanqueList}" var="bean">
	                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idTipoTanque == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
	                         </c:forEach>
	                    	</select>
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="areaSuperficieExternaTanque">&Aacute;rea de la superficie ext. del tanque (*)</label>
					    <div class="row">
					    	<div class="col-md-5">
					    	<input 
					    		type="text" 
						    		class="form-control decimal_positivo_2" 
					    		id="areaSuperficieExternaTanque" 
					    		name="areaSuperficieExternaTanque"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.areaSuperficieExternaTanque}">
					  </div>
					    	<div class="col-md-7">
						    	<select id="idUMAreaSuperficieExterna" name="idUMAreaSuperficieExterna" class="form-control" validate="[O]">
		                         <option value="">--Seleccione--</option>
		                  	        <c:forEach items="${unidadSuperficieList}" var="bean">
		                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idUMAreaSuperficieExterna == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
		                         </c:forEach>
	                    	</select>
					    	</div>
					    </div>
					    	
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	 	<div class="form-group">
					    	<label for="idTipoCabezal">Tipo de Cabezales (*)</label>
	   		                <select id="idTipoCabezal" name="idTipoCabezal" class="form-control" validate="[O]">
	                         <option value="">--Seleccione--</option>
	                  	        <c:forEach items="${tipoCabezalList}" var="bean">
	                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idTipoCabezal == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
	                         </c:forEach>
	                    	</select>
					  </div>
				  	</div>
				  	
			  	</div>
			  	
			  	<div class="row">
			  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="longitudTotal">Longitud total del cuerpo (m)(*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="longitudTotal" 
					    		name="longitudTotal"
					    		maxlength=10
				    		 	validate="[O]"
					    		value="${tanqueDTO.longitudTotal}">
					  </div>
				  	</div>
			  	
				  	<div class="col-4">
				  	<label for="diametroExterior">Di&aacute;metro Cabezal (mm) (*)</label> <br>
				  	  <div class="form-group">					  
					  	<div class="row">
					    	<div class="col-md-5">
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="diametroExterior" 
					    		name="diametroExterior"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.diametroExterior}">
					  </div>
					    	<div class="col-md-7">
						    	<select id=tipoDiametroExterior name="tipoDiametroExterior" class="form-control" validate="[O]">
		                         <option value="">--Seleccione--</option>
		                  	        <c:forEach items="${tipoDiametroList}" var="bean">
		                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idTtipoDiametroExterior == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
		                         </c:forEach>
	                    	</select>
					    	</div>
					   	</div>	
				  	</div>
				  	</div>
			  	
				  	<div class="col-4">
				  	<label for="diametroExterior">Di&aacute;metro Cuerpo (mm) (*)</label> <br>
				  	  <div class="form-group">					  
					  	<div class="row">
					    	<div class="col-md-5">
					    		<input 
						    		type="text" 
						    		class="form-control" 
						    		id="diametroCuerpo" 
						    		name="diametroCuerpo"
						    		maxlength=10
						    		validate="[O]"
						    		value="${tanqueDTO.diametroCuerpo}">
					    	</div>
					    	<div class="col-md-7">
						    	<select id=idDiametroCuerpoTipo name="idDiametroCuerpoTipo" class="form-control" validate="[O]">
		                         <option value="">--Seleccione--</option>
		                  	        <c:forEach items="${tipoDiametroList}" var="bean">
		                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idTipoDiametroCuerpo == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
		                         </c:forEach>
	                    	</select>
					    	</div>
					   	</div>	
				  	</div>
				  </div>
			  	</div>
			  	
			 	<div class="row">
			 	
			 				  		
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="materialCuerpo">Material del Cuerpo (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="materialCuerpo" 
					    		name="materialCuerpo"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.materialCuerpo}">
					  </div>
				  	</div>
			  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="materialCabezal">Material de Cabezales (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="materialCabezal" 
					    		name="materialCabezal"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.materialCabezal}">
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="espesorNominalCuerpo">Espesor nominal del cuerpo (mm) (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="espesorNominalCuerpo" 
					    		name="espesorNominalCuerpo"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.espesorNominalCuerpo}">
					  </div>
				  	</div>

			  	</div>

			 	<div class="row">
			 	
				  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="espesorNominalCabezal">Espesor nominal del cabezal (mm) (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="espesorNominalCabezal" 
					    		name="espesorNominalCabezal"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.espesorNominalCabezal}">
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="idFormaMontaje">Forma de Montaje (*)</label>
	   		                <select id="idFormaMontaje" name="idFormaMontaje" class="form-control" validate="[O]">
	                         <option value="">--Seleccione--</option>
	                  	        <c:forEach items="${formaMontajeList}" var="bean">
	                             <option value='${bean.idMaestroColumna}' <c:if test="${(tanqueDTO.idFormaMontaje == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
	                         </c:forEach>
	                    	</select>
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="idNormaDisenoFabricacion">Norma de Dise&ntilde;o de Fabricaci&oacute;n (*)</label>
	   		                <select id="idNormaDisenoFabricacion" name="idNormaDisenoFabricacion" class="form-control" validate="[O]">
	                         <option value="">--Seleccione--</option>
	                  	        <c:forEach items="${normaDisenoList}" var="bean">
	                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idNormaDisenoFabricacion == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
	                         </c:forEach>
	                    	</select>
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="idRadiagrafiadoLongitudinal">Radiografiado Longitudinal (*)</label>
	   		                <select id="idRadiagrafiadoLongitudinal" name="idRadiagrafiadoLongitudinal" class="form-control" validate="[O]">
	                         <option value="">--Seleccione--</option>
	                  	        <c:forEach items="${radiografiadoLongList}" var="bean">
	                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idRadiagrafiadoLongitudinal == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
	                         </c:forEach>
	                    	</select>
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="idRadiagrafiadoCircunferencial">Radiografiado Circunferencial (*)</label>
	   		                <select id="idRadiagrafiadoCircunferencial" name="idRadiagrafiadoCircunferencial" class="form-control" validate="[O]">
	                         <option value="">--Seleccione--</option>
                  	         <c:forEach items="${radiagrafiadoCircList}" var="bean">
	                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idRadiagrafiadoCircunferencial == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
	                         </c:forEach>
	                    	</select>
					  </div>
				  	</div>
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="presionDiseno">Presi&oacute;n de Dise&ntilde;o (PSI) (*)</label>
					    	<input 
					    		type="text" 
						    		class="form-control integer_positivo" 
					    		id="presionDiseno" 
					    		name="presionDiseno"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.presionDiseno}">
					  </div>
				  	</div>
			  	</div>
			  	
			 	<div class="row">

				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="fechaCertificacion">Fecha de Certificaci&oacute;n (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="fechaCertificacion" 
					    		name="fechaCertificacion"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.fechaCertificacion}">
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="idCertificadoPor">Certificado por (*)</label>
	   		                <select id="idCertificadoPor" name="idCertificadoPor" class="form-control" validate="[O]">
	                         <option value="">--Seleccione--</option>
	                  	        <c:forEach items="${certificadorList}" var="bean">
	                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idCertificadoPor == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
	                         </c:forEach>
	                    	</select>
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="nombreInspector">Nombre y apellido del Inspector (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="nombreInspector" 
					    		name="nombreInspector"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.nombreInspector}"
					    		onkeydown="eliminarEspacioInicial(event)">
					  </div>
				  	</div>
					
		  	  </div>
			  	
		 	  <div class="row">

			  	<div class="col-4">
			  	  <div class="form-group">
				    	<label for="nombreOrganismoAcreditadoInacal">Nombre de Organismo Acreditado por (*) <br/>INACAL</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="nombreOrganismoAcreditadoInacal" 
				    		name="nombreOrganismoAcreditadoInacal"
				    		maxlength=100
				    		validate="[O]"
				    		value="${tanqueDTO.nombreOrganismoAcreditadoInacal}"
							onkeydown="eliminarEspacioInicial(event)">
				  </div>
			  	</div>
			  	
			  	<div class="col-4">
			  	  <div class="form-group">
				    	<label for="certificadoConformidad">Nro de Reporte de datos o Nro de Certificado de Conformidad (*)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="certificadoConformidad" 
				    		name="certificadoConformidad"
				    		maxlength=30
				    		validate="[O]"
				    		value="${tanqueDTO.certificadoConformidad}">
				  </div>
			  	</div>
			  </div>

			  <div class="row form-group">
				<div class="col-12">
					<br/>
					<span class="txt-obligatorio">(*) Campos obligatorios</span>
				</div>
			  </div>
			  
			  <c:if test="${accion eq 'consultar'}">
				  <table id='gridContenedorConsultaAccesoriosTanqueGlpPlantaEnv' style="width:100%;"></table>
				  <br/>
			  	  <script type="text/javascript">
			  		mantTanqueGlpPlantaEnv.gridConsultaAccesoriosTanqueGlpPlantaEnv();
			  	  </script>
		  	  </c:if>
			  
			  <div class="row form-group">
			  	<div class="col-12">
			  		<div class="row justify-content-center">
					  	<div id="btnGuardarTanqueGlpPlantaEnvCont" class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnGuardarTanqueGlpPlantaEnv"
					  			class="btn_a btn_small" 
					  			title="Guardar"
					  			value="Guardar">			  
					  	</div>
					  	<div id="btnEditarTanqueGlpPlantaEnvCont" class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnEditarTanqueGlpPlantaEnv"
					  			class="btn_a btn_small" 
					  			title="Editar"
					  			value="Editar">			  
					  	</div>
					  	<div id="btnCerrarTanqueGlpPlantaEnvCont" class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnCerrarTanqueGlpPlantaEnv"
					  			class="btn_a btn_small" 
					  			title="Cerrar"
					  			value="Cerrar">
					  	</div>
			  		</div>
			  	</div> 
			  </div>			  
			</div>
		</form>
    </body>
</html>

<script>
		function habilitarInputs() {
		    var slctCertificado = document.getElementById("idCertificadoPor");
		    var nombre_inspector = document.getElementById("nombreInspector");
		    var nombre_organismo = document.getElementById("nombreOrganismoAcreditadoInacal");
		    
		    // Obtener el valor seleccionado del select
		    var selectedValue = slctCertificado.value;
			var selectedText = $('#idCertificadoPor option:selected').text();
			
		
		    // Habilitar o deshabilitar los inputs basados en la selección
		    if (selectedText == 'INSPECTOR ASME') {
		    	nombre_inspector.disabled = false;
		        nombre_organismo.disabled = true;
		        $('#nombreOrganismoAcreditadoInacal').removeAttr('validate');
		        $('#nombreInspector').attr('validate', '[O]'); 

		        nombre_organismo.value = "";
		    } else if (selectedText == 'ORGANISMO DE CERTIFICACIÓN DE PRODUCTOS ACREDITADO POR INACAL') {
		    	nombre_inspector.disabled = true;
		        nombre_organismo.disabled = false;
		        $('#nombreInspector').removeAttr('validate');
		        $('#nombreOrganismoAcreditadoInacal').attr('validate', '[O]'); 

		        nombre_inspector.value = "";
		    }else{
		    	nombre_inspector.disabled = false;
		        nombre_organismo.disabled = false;
		        $('#nombreOrganismoAcreditadoInacal').attr('validate', '[O]'); 
		        $('#nombreInspector').attr('validate', '[O]'); 

		    }
		}
		
		 function eliminarEspacioInicial(event) {
		        var input = event.target;
		        if (event.keyCode === 32 && input.selectionStart === 0) {
		            event.preventDefault();
		        }
		    }
		 
		$(function(){   
		    $(".integer_positivo").numeric({ decimal: false, negative : false }); 
		     $(".decimal_positivo_1").numeric({decimalPlaces: 1, negative : false }); 
		     $(".decimal_positivo_2").numeric({decimalPlaces: 2, negative : false });
		     $(".decimal_positivo").numeric({ negative : false }); 
		     
		});  
		
		$(document).ready(function(){
		    $("#nombreInspector").on("input", function() {
		        var inputVal = $(this).val();
		        var regex = /^[a-zA-Z\s]*$/; // Expresión regular que solo permite letras y espacios
		        
		        if (!regex.test(inputVal)) {
		            $(this).val(inputVal.replace(/[^a-zA-Z\s]/g, '')); // Elimina cualquier carácter que no sea una letra o espacio
		        }
		    });
		});
		
		 var input = document.getElementById('presionDiseno');

	      input.addEventListener('keydown', function(event) {
	   
	          var key = event.key;

	          if (key === '.') {
	              event.preventDefault();
	          }
	      });
	      
		document.getElementById("idCertificadoPor").addEventListener("change", habilitarInputs);
</script>
