<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
   		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/tanqueGnl/mantenimientoTanqueEstacionarioGnl.js" charset="utf-8"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"  />
    </head>
    
<style>
  /* Estilo para el ícono */
  .info-icon {
    position: relative;
    display: inline-block;
    cursor: pointer;
    color: #0000; /* Azul para el ícono */
    font-size: 18px; /* Tamaño del ícono */
  }

  /* Tooltip oculto por defecto */
  .info-icon .tooltip-text {
    visibility: hidden;
    width: 250px; /* Ancho del tooltip */
    background-color: #333; /* Fondo negro */
    color: #fff; /* Texto blanco */
    text-align: center;
    border-radius: 5px;
    padding: 5px;
    position: absolute;
    z-index: 1;
    bottom: 125%; /* Posición arriba del ícono */
    left: 50%;
    transform: translateX(-50%);
    opacity: 0;
    transition: opacity 0.3s ease;
  }

  /* Flecha del tooltip */
  .info-icon .tooltip-text::after {
    content: '';
    position: absolute;
    top: 100%; /* Flecha en la parte inferior del tooltip */
    left: 50%;
    margin-left: -5px;
    border-width: 5px;
    border-style: solid;
    border-color: #333 transparent transparent transparent;
  }

  /* Mostrar el tooltip al pasar el mouse */
  .info-icon:hover .tooltip-text {
    visibility: visible;
    opacity: 1;
  }
</style>
    <body>
    	<form 
    		id="formMantTanqueEstacionarioGnl"
    		action="/siguoweb/pages/tanqueGnl/guardarMantenimientoTanqueGnl" 
    		method="post" 
    		enctype="multipart/form-data" 
    		encoding="multipart/form-data">
    		
			<div class="container-fluid">
				<div class="row">
					<div class="col-12">
						<input type="hidden" id="idTanqueGnl" name="idTanqueGnl" value="${tanqueGnlDTO.idTanqueGnl}">
					</div>
				</div>
				<div class="row">
					<div class="col-12">
						<div id="divMensajeValidaFormMantTanqueGnl" class="errorMensaje" style="display: none"></div>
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
  					   	value="${tanqueGnlDTO.numero}"
				    	disabled>
				  </div>
			    </div>
			    <div class="col-4">
				  <div class="form-group">
				    <label for="numeroSerie">Nº Serie (*)</label>
				    <input 
				    	type="text" 
				    	class="form-control" 
				    	id="numeroSerie" 
				    	name="numeroSerie"
				    	maxlength=50
				    	validate="[O]" 
				    	value="${tanqueGnlDTO.numeroSerie}">
				  </div>
			    </div>
			    
			    <div class="col-4">
				  <div class="form-group">
				    <label for="fechaInstalacionEst">Fecha de Instalaci&oacute;n (*)</label>
				    <input 
				    	type="text" 
				    	id="fechaInstalacionEst" 
				    	name="fechaInstalacionEst"
				    	validate="[O]"
				    	class="form-control"
				    	value="${tanqueGnlDTO.fechaInstalacion}">
				  </div>
			    </div>
			  </div>
			  <div class="row">
			  	<div class="col-4">
 					<div class="form-group">
				    	<label for="idMesFabricacion">Mes de Fabricaci&oacute;n (*)</label>
    		            <select id="idMesFabricacion" name="idMesFabricacion" class="form-control" validate="[O]">
                           <option value="">--Seleccione--</option>
                           <c:forEach items="${mesFabricacionList}" var="bean">
                               <option value='${bean.idMaestroColumna}' <c:if test="${tanqueGnlDTO.idMesFabricacion == bean.idMaestroColumna}">selected</c:if>>${bean.descripcion}</option>
                           </c:forEach>
                      	</select>
				  </div>
			  	</div>
			  	<div class="col-4">
 					<div class="form-group">
				    	<label for="anioFabricacion">A&#241;o de Fabricaci&oacute;n: (*)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="anioFabricacion" 
				    		name="anioFabricacion"
				    		validate="[O]" 
				    		maxlength=4
				    		value="${tanqueGnlDTO.anioFabricacion}">
				  </div>
			  	</div>
			  	<div class="col-4">
 					<div class="form-group">
				    	<label for="nombreFabricante">Nombre del Fabricante (*)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="nombreFabricante" 
				    		name="nombreFabricante"
				    		validate="[O]" 
				    		maxlength=100
				    		value="${tanqueGnlDTO.nombreFabricante}">
				  </div>
			  	</div>
			  </div>
			  <div class="row">
			  	<div class="col-4">
			  	 	<div class="form-group">
				    	<label for="idSubtipoTanque">Tipo de Tanque (*)</label>
   		                <select id="idSubtipoTanque" name="idSubtipoTanque" class="form-control" validate="[O]">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoTanqueList}" var="bean">
                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueGnlDTO.idSubtipoTanque == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                         </c:forEach>
                    	</select>
				  </div>
			  	</div>
			  	
			  	<div class="col-4">
			  	  <div class="form-group">
				    	<label for="idTipoInstalacion">Tipo de Instalaci&oacute;n (*)</label>
        		        <select id="idTipoInstalacion" name="idTipoInstalacion" class="form-control" validate="[O]">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoInstalacionList}" var="bean">
                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueGnlDTO.idTipoInstalacion == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                         </c:forEach>
                    	</select>
				  </div>
			  	</div>
			  	
			  	<div class="col-4">
			  	  <div class="form-group">
				    	<label for="volumenNominal">Volumen Nominal (m3 de agua) (*)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="volumenNominal" 
				    		name="volumenNominal"
				    		validate="[O]" 
				    		maxlength=10
				    		value="${tanqueGnlDTO.volumenNominal}">
				  </div>
			  	</div>    
			  </div>



			  <span class="ft">CERTIFICACI&Oacute;N DEL TANQUE</span>
			  <hr class="col-xs-12 fs" style="padding: 0px !important;">

			  <div class="row">

  			  	<div class="col-4">
			  	 	<div class="form-group">
				    	<label for="fechaCertificacionTanqueEst">Fecha de Certificaci&oacute;n</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="fechaCertificacionTanqueEst" 
				    		name="fechaCertificacionTanqueEst"
				    		maxlength=10
				    		value="${tanqueGnlDTO.fechaCertificacionTanque}">
				  </div>
			  	</div>

  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="organismoCertificacionTanque">Organismo de Certificaci&oacute;n</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="organismoCertificacionTanque" 
				    		name="organismoCertificacionTanque"
				    		maxlength=200
				    		value="${tanqueGnlDTO.organismoCertificacionTanque}">
				  	</div>
			  	</div>

			  </div>
			  
			  

			  <span class="ft">RECIPIENTE INTERIOR</span>
			  <hr class="col-xs-12 fs" style="padding: 0px !important;">

			  <div class="row">

  			  	<div class="col-4">
			  	 	<div class="form-group">
				    	<label for="recipienteIntLongitudTotalNominal">Longitud total nominal (mm)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntLongitudTotalNominal" 
				    		name="recipienteIntLongitudTotalNominal"
				    		maxlength=10
				    		value="${tanqueGnlDTO.recipienteIntLongitudTotalNominal}">
				  </div>
			  	</div>

  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntDiametro">Di&aacute;metro recipiente Interior (mm)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntDiametro" 
				    		name="recipienteIntDiametro"
				    		maxlength=10
				    		value="${tanqueGnlDTO.recipienteIntDiametro}">
				  	</div>
			  	</div>
			  	
			  	<div class="col-4">
			  	  	<div class="form-group">
				    	<label for="recipienteIntIdTipoCabezal">Tipo de cabezal</label>
        		        <select id="recipienteIntIdTipoCabezal" name="recipienteIntIdTipoCabezal" class="form-control">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoCabezalList}" var="bean">
                             <option value='${bean.idMaestroColumna}' data-codigoColumna="${bean.codigo}" <c:if test="${(tanqueGnlDTO.recipienteIntIdTipoCabezal == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                         </c:forEach>
                    	</select>
				  </div>
			  	</div>
			  	
			  </div>
			  
			  <div class="row">
			  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntOtroTipoCabezal">Otro Tipo de Cabezal</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntOtroTipoCabezal" 
				    		name="recipienteIntOtroTipoCabezal"
				    		maxlength=200
				    		value="${tanqueGnlDTO.recipienteIntOtroTipoCabezal}">
				  	</div>
			  	</div>
			  
			  
			  	<div class="col-4">
			  	  	<div class="form-group">
				    	<label for="recipienteIntIdTipoMaterial">Material de construcci&oacute;n</label>
        		        <select id="recipienteIntIdTipoMaterial" name="recipienteIntIdTipoMaterial" class="form-control">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoMaterialRecInteriorList}" var="bean">
                             <option value='${bean.idMaestroColumna}' data-codigocolumna='${bean.codigo}' <c:if test="${(tanqueGnlDTO.recipienteIntIdTipoMaterial == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                         </c:forEach>
                    	</select>
				  </div>
			  	</div>
			  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntTipoAcero">Tipo de Acero</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntTipoAcero" 
				    		name="recipienteIntTipoAcero"
				    		maxlength=100
				    		value="${tanqueGnlDTO.recipienteIntTipoAcero}">
				  	</div>
			  	</div>

			  </div>
			  
			  <div class="row">
			  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntEspesorCuerpo">Espesor de cuerpo (mm)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntEspesorCuerpo" 
				    		name="recipienteIntEspesorCuerpo"
				    		maxlength=10
				    		value="${tanqueGnlDTO.recipienteIntEspesorCuerpo}">
				  	</div>
			  	</div>
			  				  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntEspesorCabezal">Espesor de cabezal (mm)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntEspesorCabezal" 
				    		name="recipienteIntEspesorCabezal"
				    		maxlength=10
				    		value="${tanqueGnlDTO.recipienteIntEspesorCabezal}">
				  	</div>
			  	</div>  	
			  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntNormaDisenoFabricacion">Norma de Dise&ntilde;o y Fabricaci&oacute;n</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntNormaDisenoFabricacion" 
				    		name="recipienteIntNormaDisenoFabricacion"
				    		maxlength="100"
				    		value="${tanqueGnlDTO.recipienteIntNormaDisenoFabricacion}">
				  	</div>
			  	</div>

			  </div>
			  
			  <div class="row">
			  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntTemperaturaMinima">Temperatura m&iacute;nima de Dise&ntilde;o (&#176;C)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntTemperaturaMinima" 
				    		name="recipienteIntTemperaturaMinima"
				    		maxlength="10"
				    		value="${tanqueGnlDTO.recipienteIntTemperaturaMinima}">
				  	</div>
			  	</div>
	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntPresionMaxima">Presi&oacute;n m&aacute;xima de operaci&oacute;n (MAWP)(bar)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntPresionMaxima" 
				    		name="recipienteIntPresionMaxima"
				    		maxlength="10"
				    		value="${tanqueGnlDTO.recipienteIntPresionMaxima}">
				  	</div>
			  	</div>
			  	 
			  
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntPresionPrueba">Presi&oacute;n de prueba (bar)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntPresionPrueba" 
				    		name="recipienteIntPresionPrueba"
				    		maxlength="10"
				    		value="${tanqueGnlDTO.recipienteIntPresionPrueba}">
				  	</div>
			  	</div>

			  </div>
			  
			  <div class="row">
			  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntFechaCertificacionCert">Fecha de Certificaci&oacute;n</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntFechaCertificacionCert" 
				    		name="recipienteIntFechaCertificacionCert"
				    		maxlength="10"
				    		value="${tanqueGnlDTO.recipienteIntFechaCertificacion}">
				  	</div>
			  	</div>
			  	
			  	<div class="col-4">
			  	  	<div class="form-group">
				    	<label for="recipienteIntIdCertificado">Certificado por</label>
        		        <select id="recipienteIntIdCertificado" name="recipienteIntIdCertificado" class="form-control">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoCertificadoList}" var="bean">
                             <option value='${bean.idMaestroColumna}' data-codigoColumna="${bean.codigo}" <c:if test="${(tanqueGnlDTO.recipienteIntIdCertificado == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                         </c:forEach>
                    	</select>
				  	</div>
			  	</div>
			  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntOtroCertificado">Otros</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntOtroCertificado" 
				    		name="recipienteIntOtroCertificado"
				    		maxlength="200"
				    		value="${tanqueGnlDTO.recipienteIntOtroCertificado}">
				  	</div>
			  	</div>

  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteIntNumCertificado">N&#176; de Certificado</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteIntNumCertificado" 
				    		name="recipienteIntNumCertificado"
				    		maxlength="100"
				    		value="${tanqueGnlDTO.recipienteIntNumCertificado}">
				  	</div>
			  	</div>
			  	
			  </div>

			  <span class="ft">RECIPIENTE EXTERIOR</span>
			  <hr class="col-xs-12 fs" style="padding: 0px !important;">
				
			  <div class="row">
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteExtNormaDisenoFabricacion">Norma de Dise&ntilde;o y Fabricaci&oacute;n</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteExtNormaDisenoFabricacion" 
				    		name="recipienteExtNormaDisenoFabricacion"
				    		maxlength="100"
				    		value="${tanqueGnlDTO.recipienteExtNormaDisenoFabricacion}">
				  	</div>
			  	</div>
			  	
			  	<div class="col-4">
			  	  	<div class="form-group">
				    	<label for="recipienteExtIdTipoMaterial">Material de construcci&oacute;n</label>
        		        <select id="recipienteExtIdTipoMaterial" name="recipienteExtIdTipoMaterial" class="form-control">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoMaterialRecExteriorList}" var="bean">
                             <option value='${bean.idMaestroColumna}' data-codigocolumna='${bean.codigo}' <c:if test="${(tanqueGnlDTO.recipienteExtIdTipoMaterial == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                         </c:forEach>
                    	</select>
				  	</div>
			  	</div>
			  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteExtTipoAcero">Tipo de Acero</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteExtTipoAcero" 
				    		name="recipienteExtTipoAcero"
				    		maxlength=100
				    		value="${tanqueGnlDTO.recipienteExtTipoAcero}">
				  	</div>
			  	</div>

  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteExtEspesorCuerpo">Espesor de cuerpo (mm)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteExtEspesorCuerpo" 
				    		name="recipienteExtEspesorCuerpo"
				    		maxlength="10"
				    		value="${tanqueGnlDTO.recipienteExtEspesorCuerpo}">
				  	</div>
			  	</div>
			  	
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="recipienteExtEspesorCabezal">Espesor de cabezal (mm)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="recipienteExtEspesorCabezal" 
				    		name="recipienteExtEspesorCabezal"
				    		maxlength="10"
				    		value="${tanqueGnlDTO.recipienteExtEspesorCabezal}">
				  	</div>
			  	</div>

		  	  </div>
		  	  
			  <span class="ft">EQUIPAMIENTO PARA TANQUE ESTACIONARIO</span>
			  <hr class="col-xs-12 fs" style="padding: 0px !important;">
			  
			  <div class="row fco">
				<c:forEach var="bean" items="${equipamientoTanqueEstacionarioList}">
					<c:set var="is_selected_est" value="0"></c:set>
					<c:forEach var="e" items="${tanqueGnlDTO.equipamientoTanqueEstacionario}">
						<c:if test="${bean.idMaestroColumna eq e}">
							<c:set var="is_selected_est" value="1"></c:set>
						</c:if>
					</c:forEach>
				
					<div class="col-6 fcl">
						<input id="chk_${bean.idMaestroColumna}" type="checkbox" name="equipamientoTanqueEstacionario" class="form-check-input equipamientoTanqueEstacionario" value="${bean.idMaestroColumna}" <c:if test="${is_selected_est == 1}">checked</c:if> >
						&nbsp;
						<label for="chk_${bean.idMaestroColumna}">${bean.descripcion}</label>
					</div>
				</c:forEach>
			  </div>
			  

			  <span class="ft">INFORMACI&Oacute;N ADICIONAL</span>
			  <hr class="col-xs-12 fs" style="padding: 0px !important;">
				
			  <div class="row">
  			  	<div class="col-4">
		  	 		<div class="form-group">
				    	<label for="nroExpedienteIngreso">N&#176; de expediente</label>
				    	<span class="info-icon" id="icon-info">
							    <i class="fa fa-info-circle" aria-hidden="true">i</i>
							    <img src="/siguoweb//../images/info2.png" class="InformeES" style="cursor: pointer; width: 16px;"/>
							    <span class="tooltip-text">N&#176; Expediente del Certificado de Supervisi&oacute;n o Informe T&eacute;cnico Favorable de Fin de Construcci&oacute;n</span>
							</span>                    
							<br>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="nroExpedienteIngreso" 
				    		name="nroExpedienteIngreso"
				    		maxlength="30"
				    		value="${tanqueGnlDTO.nroExpedienteIngreso}">
				  	</div>
			  	</div>
		  	  </div>

			  <div class="row form-group">
				<div class="col-12">
					<br/>
					<span class="txt-obligatorio">(*) Campos obligatorios</span>
				</div>
			  </div>
			  
			  <div class="row form-group">
			  	<div class="col-12">
			  		<div class="row justify-content-center">
					  	<div
					  		id="btnGuardarTanqueGnlCont" 
					  		class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnGuardarTanqueGnl"
					  			class="btn_a btn_small" 
					  			title="Guardar"
					  			value="Guardar">			  
					  	</div>
					  	<div
					  		id="btnEditarTanqueGnlCont" 
					  		class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnEditarTanqueGnl"
					  			class="btn_a btn_small" 
					  			title="Editar"
					  			value="Editar">			  
					  	</div>
					  	<div
					  		id="btnCerrarTanqueGnlCont" 
					  		class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnCerrarTanqueGnl"
					  			class="btn_a btn_small" 
					  			title="Cerrar"
					  			value="Cerrar">
					  	</div>
			  		</div>
			  	</div> 
			  </div>			  
			</div>
		</form>
		<script type="text/javascript">

//obtener el codigo actividad
const spanTexto = document.getElementById("spanTituloGeneral").innerText;
const partes = spanTexto.split("-").map(parte => parte.trim());
const resul = partes[3];

const icon = document.getElementById('icon-info');
const tooltip = icon.querySelector('.tooltip-text');


	  if (resul =='102' || resul == '106' || resul =='107' || resul == '320' || resul =='190' || resul == '101' || resul =='613' || resul == '624' || resul == '651'  ) {
    	   tooltip.innerHTML = 'N&#176; Expediente del Certificado de Supervisi&oacute;n o Informe T&eacute;cnico de Funcionamiento';
       } else {
    	   tooltip.innerHTML = 'N&#176; Expediente del Certificado de Supervisi&oacute;n o Informe T&eacute;cnico Favorable de Fin de Construcci&oacute;n';
       }
       

   </script>
    </body>
</html>
