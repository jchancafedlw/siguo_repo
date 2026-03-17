<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
   		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/tanqueGlpUnidadTran/mantenimientoTanqueGlpUnidadTran.js" charset="utf-8"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css" />

		<style type="text/css">
			.numeroSerieTanque{
			    text-transform: initial !important;
			}
			.equipamientoPadre{
				color: red !important;
			}
			#gridConsultaAccesoriosTanqueGlpUnidadTran .ui-state-hover .equipamientoPadre{
				color: white !important;
			} 
		</style>
    </head>
    <body>
    	<form 
    		id="formMantTanqueGlpUnidadTran"
    		action="/siguoweb/pages/tanqueGlpUnidadTran/guardarMantenimientoTanqueGlpUnidadTran" 
    		method="post" 
    		enctype="multipart/form-data" 
    		encoding="multipart/form-data">
    		
			<div class="container-fluid">
				<div class="row">
					<div class="col-12">
						<input type="hidden" id="idTanqueGlpUnidadTran" name="idTanqueGlpUnidadTran" value="${tanqueDTO.idTanqueGlpUnidadTran}">
					</div>
				</div>
				<div class="row">
					<div class="col-12">
						<div id="divMensajeValidaFormMantTanqueGlpUnidadTran" class="errorMensaje" style="display: none"></div>
					</div>
				</div>
				
			  <div class="row">
			    <div class="col-4">
				  <div class="form-group">
				    <label for="numero">Tanque N&#186; (*)</label>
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
				    	<label for="idMesFabricacion">Mes de Fabricaci&oacute;n </label>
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
				    	<label for="anioFabricacion">A&#241;o de Fabricaci&oacute;n (*)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="anioFabricacion" 
				    		name="anioFabricacion"
				    		maxlength=4
				    		validate="[O]"
				    		value="${tanqueDTO.anioFabricacion}">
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
				    		maxlength=100
				    		validate="[O]"
				    		value="${tanqueDTO.nombreFabricante}"
				    		onkeydown="eliminarEspacioInicial(event)">
				  </div>
			  	</div>
			  </div>

			  
			  <div class="row"> 
			      
			    <div class="col-4">
				  <div class="form-group">
				    <label for="fechaMontaje">Fecha de montaje </label>
				    <input 
				    	type="text" 
				    	id="fechaMontaje" 
				    	name="fechaMontaje"
				    	class="form-control"
				    	maxlength="10"
				    	value="${tanqueDTO.fechaMontaje}">
				  </div>
			    </div>
			    
			    <div class="col-4">
				  <div class="form-group">
				    <label for="idFormaMontaje">Forma de Montaje (*)</label>
	                <select id="idFormaMontaje" name="idFormaMontaje" class="form-control" validate="[O]">
                       <option value="">--Seleccione--</option>
               	        <c:forEach items="${formaMontajeList}" var="bean">
                           <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idFormaMontaje == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                       </c:forEach>
                  	</select>
				  </div>
			    </div>	 

			  </div>
		  
			  <span class="ft">FABRICACI&Oacute;N</span>
			  <hr class="col-xs-12 fs" style="padding: 0px !important;">
  
			  <div class="row"> 
			      
			    <div class="col-4">
				  <div class="form-group">
				    <label for="codigoFabricacion">C&oacute;digo de Fabricaci&oacute;n (*)</label>
				    <input 
				    	type="text" 
				    	id="codigoFabricacion" 
				    	name="codigoFabricacion"
				    	class="form-control"
				    	maxlength="50"
				    	validate="[O]"
				    	value="${tanqueDTO.codigoFabricacion}">
				  </div>
			    </div>
			      
			    <div class="col-4">
				  <div class="form-group">
				    <label for="capacidadTanque">Capacidad del Tanque (GL) (*)</label>
				    <input 
				    	type="text" 
				    	id="capacidadTanque" 
				    	name="capacidadTanque"
				    	class="form-control"
				    	maxlength="10"
				    	validate="[O]"
				    	value="${tanqueDTO.capacidadTanque}">
				  </div>
			    </div>
			    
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
				    	<label for="idUbicacionMonholeCuerpo">Ubicaci&oacute;n del manhole (*)</label>
   		                <select id="idUbicacionMonholeCuerpo" validate="[O]" name="idUbicacionMonholeCuerpo" class="form-control">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${ubicacionManholeList}" var="bean">
                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idUbicacionMonholeCuerpo == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                         </c:forEach>
                    	</select>
				  </div>
			  	</div>
	  	
			  	<div class="col-4">
			  	  <div class="form-group">
				    	<label for="certificadoTanqueCuerpo">Fecha de &Uacute;ltima Certificaci&oacute;n del Tanque (*)</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="fechaUltimaCertificacionCuerpo" 
				    		name="fechaUltimaCertificacionCuerpo"
				    		maxlength=100
				    		validate="[O]"
				    		value="${tanqueDTO.fechaUltimaCertificacionCuerpo}">
				  </div>
			  	</div>
				  		
			  </div>
			  
			  <!-- <div class="row">
				  	<div class="col-4">
				  	 	<div class="form-group">
					    	<label for="idTipoCabezal">Tipo de Cabezal</label>
	   		                <select id="idTipoCabezal" name="idTipoCabezal" class="form-control">
	                         <option value="">--Seleccione--</option>
	                  	        <c:forEach items="${tipoCabezalList}" var="bean">
	                             <option value='${bean.idMaestroColumna}'  <c:if test="${(tanqueDTO.idTipoCabezal == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
	                         </c:forEach>
	                    	</select>
					  </div>
				  	</div> 	  	 	
			  	</div>-->
			  	
			  	<span class="ft mb-3">Cabezal:</span>
			  	<div class="row">
			  		<div class="col-4">
				  	  <div class="form-group">
					    	<label for="materialCuerpo">Material (*)</label>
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
					    	<label for="espesorNominalCabezal">Espesor m&iacute;nimo(mm) (*)</label>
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
				</div>  	
				
				<span class="ft mb-3">Cuerpo:</span>
			  	<div class="row">
			  	
			  		<div class="col-4">
				  	  <div class="form-group">
					    	<label for=materialCuerpo>Material (*)</label>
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
					    	<label for="espesorCuerpo">Espesor nomimal (mm) (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="espesorCuerpo" 
					    		name="espesorCuerpo"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.espesorCuerpo}">
					  </div>
				  	</div>
				  	<div class="col-4">
				  	 	<div class="form-group">
					    	<label for="longitudTotalCuerpo">Longitud total (m) (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="longitudTotalCuerpo" 
					    		name="longitudTotalCuerpo"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.longitudTotalCuerpo}">
					  </div>
				  	</div>
				  	
				  	<div class="col-4">
				  	 	<div class="form-group">
					    	<label for="diametroExterior">Di&aacute;metro interior (m) (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control decimal_positivo_2" 
					    		id="diametroExterior" 
					    		name="diametroExterior"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.diametroExterior}">
					  </div>
				  	</div>
		  	
			  	</div>
		  	<div id="seccionCertificadoConformidad">
			  	<span class="ft">CERTIFICADO DE CONFORMIDAD</span>
			  	<hr class="col-xs-12 fs" style="padding: 0px !important;">
  
			  	<div class="row">
			  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="certificadoConformidad">N&uacute;mero de Certificado (*)</label>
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
			  	
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="empresaCertificacion">Empresa de certificaci&oacute;n (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="empresaCertificacion" 
					    		name="empresaCertificacion"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.empresaCertificacion}">
					  </div>
				  	</div>
				  	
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
				  	
			  	</div>
			  	</div>
			  	
			  	<div id="seccionReporteDatos">
			  	<span class="ft">REPORTE DE DATOS U-1 &oacute; U-1A</span>
			  	<hr class="col-xs-12 fs" style="padding: 0px !important;">
  
			 	<div class="row">
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="certificadorAutorizacionReporteDatos">N&#186; del Cert. de Autorizaci&oacute;n del Fabricante (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="certificadorAutorizacionReporteDatos" 
					    		name="certificadorAutorizacionReporteDatos"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.certificadorAutorizacionReporteDatos}">
					  </div>
				  	</div>
				  	<!-- <div class="col-4">
				  	  <div class="form-group">
					    	<label for="nombreFabricanteReporteDatos">Fabricante</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="nombreFabricanteReporteDatos" 
					    		name="nombreFabricanteReporteDatos"
					    		maxlength=100
					    		value="${tanqueDTO.nombreFabricanteReporteDatos}">
					  </div>
				  	</div> -->
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="agenciaAutorizadaNbReporteDatos">Agencia autorizada de la National Board (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="agenciaAutorizadaNbReporteDatos" 
					    		name="agenciaAutorizadaNbReporteDatos"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.agenciaAutorizadaNbReporteDatos}">
					  </div>
				  	</div>
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="inspectorAuotorizadoReporteDatos">Inspector autorizado (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="inspectorAuotorizadoReporteDatos" 
					    		name="inspectorAuotorizadoReporteDatos"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.inspectorAuotorizadoReporteDatos}">
					  </div>
				  	</div>
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="fechaInspeccionReporteDatos">Fecha de Inspecci&oacute;n (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="fechaInspeccionReporteDatos" 
					    		name="fechaInspeccionReporteDatos"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.fechaInspeccionReporteDatos}">
					  </div>
				  	</div>
			  </div>
			  </div>
			 
			 <div id="seccionCertificadoInspeccion">
			  <span class="ft">CERTIFICADO DE INSPECCI&Oacute;N:</span>
			  	<hr class="col-xs-12 fs" style="padding: 0px !important;">
  
			 	<div class="row">
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="numeroCertificadoCI">N&#186; de Certificado (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="numeroCertificadoCI" 
					    		name=numeroCertificadoCI
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.numeroCertificadoCI}">
					  </div>
				  	</div>
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="organismoInsperccionCI">Organismo de Inspecci&oacute;n (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="organismoInsperccionCI" 
					    		name="organismoInsperccionCI"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.organismoInsperccionCI}"
					    		onkeydown="eliminarEspacioInicial(event)">
					  </div>
				  	</div>
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="codigoInsperccionCI">C&oacute;digo de Inspecci&oacute;n (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="codigoInsperccionCI" 
					    		name="codigoInsperccionCI"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.codigoInsperccionCI}">
					  </div>
				  	</div>
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="fechaCertificacionCI">Fecha de Certificaci&oacute;n (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="fechaCertificacionCI" 
					    		name="fechaCertificacionCI"
					    		maxlength=100
					    		validate="[O]"
					    		value="${tanqueDTO.fechaCertificacionCI}">
					  </div>
				  	</div>
<!-- 				  	<div class="col-4"> -->
<!-- 				  	  <div class="form-group"> -->
<!-- 					    	<label for="anioCertificacionCI">A&#241;o de Fabricaci&oacute;n (*)</label> -->
<!-- 					    	<input  -->
<!-- 					    		type="text"  -->
<!-- 					    		class="form-control"  -->
<!-- 					    		id="anioCertificacionCI"  -->
<!-- 					    		name="anioCertificacionCI" -->
<!-- 					    		maxlength=10 -->
<!-- 					    		validate="[O]" -->
<%-- 					    		value="${tanqueDTO.anioCertificacionCI}"> --%>
<!-- 					  </div> -->
<!-- 				  	</div> -->
<!-- 				  	<div class="col-4"> -->
<!-- 				  	  <div class="form-group"> -->
<!-- 					    	<label for="fabricacionCI">Fabricante</label> -->
<!-- 					    	<input  -->
<!-- 					    		type="text"  -->
<!-- 					    		class="form-control"  -->
<!-- 					    		id="fabricacionCI"  -->
<!-- 					    		name="fabricacionCI" -->
<!-- 					    		maxlength=10 -->
<!-- 					    		validate="[O]" -->
<%-- 					    		value="${tanqueDTO.fabricacionCI}"> --%>
<!-- 					  </div> -->
<!-- 				  	</div> -->
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="vidaRemaneteCI">Vida remanente del recipiente (a&#241;os) (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="vidaRemaneteCI" 
					    		name="vidaRemaneteCI"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.vidaRemaneteCI}">
					  </div>
				  	</div>
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="fechaInspeccionExternaCI">Fecha pr&oacute;xima inspecci&oacute;n externa (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="fechaInspeccionExternaCI" 
					    		name="fechaInspeccionExternaCI"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.fechaInspeccionExternaCI}">
					  </div>
				  	</div>
				  	<div class="col-4">
				  	  <div class="form-group">
					    	<label for="fechaInspeccionInternaCI">Fecha pr&oacute;xima inspecci&oacute;n interna (*)</label>
					    	<input 
					    		type="text" 
					    		class="form-control" 
					    		id="fechaInspeccionInternaCI" 
					    		name="fechaInspeccionInternaCI"
					    		maxlength=10
					    		validate="[O]"
					    		value="${tanqueDTO.fechaInspeccionInternaCI}">
					  </div>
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
				  <table id='gridContenedorConsultaAccesoriosTanqueGlpUnidadTran' style="width:100%;"></table>
				  <br/>
			  	  <script type="text/javascript">
			  		mantTanqueGlpUnidadTran.gridConsultaAccesoriosTanqueGlpUnidadTran();
			  	  </script>
		  	  </c:if>
			  
			  <div class="row form-group">
			  	<div class="col-12">
			  		<div class="row justify-content-center">
					  	<div id="btnGuardarTanqueGlpUnidadTranCont" class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnGuardarTanqueGlpUnidadTran"
					  			class="btn_a btn_small" 
					  			title="Guardar"
					  			value="Guardar">			  
					  	</div>
					  	<div id="btnEditarTanqueGlpUnidadTranCont" class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnEditarTanqueGlpUnidadTran"
					  			class="btn_a btn_small" 
					  			title="Editar"
					  			value="Editar">			  
					  	</div>
					  	<div id="btnCerrarTanqueGlpUnidadTranCont" class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnCerrarTanqueGlpUnidadTran"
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
<script type="text/javascript">
	$(function(){   
	     $(".integer_positivo").numeric({ decimal: false, negative : false }); 
	     $(".decimal_positivo_1").numeric({decimalPlaces: 1, negative : false }); 
	     $(".decimal_positivo_2").numeric({decimalPlaces: 2, negative : false });
	     $(".decimal_positivo").numeric({ negative : false }); 
	    
	});  
	
	  function eliminarEspacioInicial(event) {
	        var input = event.target;
	        if (event.keyCode === 32 && input.selectionStart === 0) {
	            event.preventDefault();
	        }
	    }

      
      function verificarSecciones() {
  	    // Variables que representan las secciones
  	    var seccionCertificadoConformidad = $("#seccionCertificadoConformidad");
  	    var seccionReporteDatos = $("#seccionReporteDatos");
  	    var seccionCertificadoInspeccion = $("#seccionCertificadoInspeccion");

  	    // Obtener los valores de los campos en las secciones
  	    var certificadoConformidad = $("#certificadoConformidad").val();
  	    var empresaCertificacion = $("#empresaCertificacion").val();
  	    var fechaCertificacion = $("#fechaCertificacion").val();

  	    var certificadoAutorizacion = $("#certificadorAutorizacionReporteDatos").val();
  	    var agenciaAutorizada = $("#agenciaAutorizadaNbReporteDatos").val();
  	    var inspectorAutorizado = $("#inspectorAuotorizadoReporteDatos").val();
  	    var inspectorReporteDatos = $("#fechaInspeccionReporteDatos").val();

  	    var certificadoInspeccion = $("#numeroCertificadoCI").val();
  	    var organismoInspeccion = $("#organismoInsperccionCI").val();
  	    var codigoInspeccion = $("#codigoInsperccionCI").val();
  	    var fechaCertificacionCI = $("#fechaCertificacionCI").val();
  	    var vidaRemanenteCI = $("#vidaRemaneteCI").val();
  	    var fechaExternaCI = $("#fechaInspeccionExternaCI").val();
  	    var fechaInternaCI = $("#fechaInspeccionInternaCI").val();
			//debugger
  	    // Sección Certificado de Conformidad
  	    if(certificadoConformidad !== "" || empresaCertificacion !== "" || fechaCertificacion !== "") {
  	        seccionCertificadoConformidad.css('display', 'block');
  	    } else {
  	        seccionCertificadoConformidad.css('display', 'none');
  	    }

  	    // Sección Reporte de Datos
  	    if(certificadoAutorizacion !== "" || agenciaAutorizada !== "" || inspectorAutorizado !== "" || inspectorReporteDatos !== "") {
  	        seccionReporteDatos.css('display', 'block');
  	    } else {
  	        seccionReporteDatos.css('display', 'none');
  	    }

  	    // Sección Certificado de Inspección
  	    if(certificadoInspeccion !== "" || organismoInspeccion !== "" || codigoInspeccion !== "" || fechaCertificacionCI !== "" || vidaRemanenteCI !== "" || fechaExternaCI !== "" || fechaInternaCI !== "") {
  	        seccionCertificadoInspeccion.css('display', 'block');
  	    } else {
  	        seccionCertificadoInspeccion.css('display', 'none');
  	    }

  	 // Sección Certificado de Conformidad
  	    if (seccionCertificadoConformidad.css('display') === 'block') {
  	        $("#certificadoConformidad, #empresaCertificacion, #fechaCertificacion").attr('validate', '[O]');
  	    } else {
  	        $("#certificadoConformidad, #empresaCertificacion, #fechaCertificacion").removeAttr('validate');
  	    }

  	    // Sección Reporte de Datos
  	    if (seccionReporteDatos.css('display') === 'block') {
  	        $("#certificadorAutorizacionReporteDatos, #agenciaAutorizadaNbReporteDatos, #inspectorAuotorizadoReporteDatos, #fechaInspeccionReporteDatos").attr('validate', '[O]');
  	    } else {
  	        $("#certificadorAutorizacionReporteDatos, #agenciaAutorizadaNbReporteDatos, #inspectorAuotorizadoReporteDatos, #fechaInspeccionReporteDatos").removeAttr('validate');
  	    }

  	    // Sección Certificado de Inspección
  	    if (seccionCertificadoInspeccion.css('display') === 'block') {
  	    	$("#numeroCertificadoCI, #organismoInsperccionCI, #anioCertificacionCI, #fabricacionCI, #codigoInsperccionCI, #fechaCertificacionCI, #vidaRemaneteCI, #fechaInspeccionExternaCI, #fechaInspeccionInternaCI").attr('validate', '[O]');
  	    } else {    	        
  	    	$("#numeroCertificadoCI, #organismoInsperccionCI, #anioCertificacionCI, #fabricacionCI, #codigoInsperccionCI, #fechaCertificacionCI, #vidaRemaneteCI, #fechaInspeccionExternaCI, #fechaInspeccionInternaCI").removeAttr('validate');
  	    }
  	    
  	    // Verificar si todos los campos están vacíos
  	    if (
  	        certificadoConformidad === "" && empresaCertificacion === "" && fechaCertificacion === "" &&
  	        certificadoAutorizacion === "" && agenciaAutorizada === "" && inspectorAutorizado === "" && inspectorReporteDatos === "" &&
  	        certificadoInspeccion === "" && organismoInspeccion === "" && codigoInspeccion === "" &&
  	        fechaCertificacionCI === "" && vidaRemanenteCI === "" && fechaExternaCI === "" && fechaInternaCI === ""
  	    ) {
  	        seccionCertificadoConformidad.css('display', 'block');
  	        $("#certificadoConformidad, #empresaCertificacion, #fechaCertificacion").attr('validate', '[O]');

  	        seccionReporteDatos.css('display', 'block');
  	        $("#certificadorAutorizacionReporteDatos, #agenciaAutorizadaNbReporteDatos, #inspectorAuotorizadoReporteDatos, #fechaInspeccionReporteDatos").attr('validate', '[O]');

  	        seccionCertificadoInspeccion.css('display', 'block');
  	        $("#numeroCertificadoCI, #organismoInsperccionCI, #anioCertificacionCI, #fabricacionCI, #codigoInsperccionCI, #fechaCertificacionCI, #vidaRemaneteCI, #fechaInspeccionExternaCI, #fechaInspeccionInternaCI").attr('validate', '[O]');

  	    }
  	}

  	// Llamar a la función para verificar secciones
  	verificarSecciones();

  	// Agregar evento 'input' a todos los campos relevantes para verificar las secciones cuando el usuario escribe
  	$("#certificadoConformidad, #empresaCertificacion").on("input", verificarSecciones);
  	$("#fechaCertificacion").on("change", verificarSecciones);
  	$("#certificadorAutorizacionReporteDatos, #agenciaAutorizadaNbReporteDatos, #inspectorAuotorizadoReporteDatos").on("input", verificarSecciones);
  	$("#fechaInspeccionReporteDatos").on("change", verificarSecciones);
  	$("#numeroCertificadoCI, #organismoInsperccionCI, #codigoInsperccionCI, #vidaRemaneteCI").on("input", verificarSecciones);
  	$("#fechaCertificacionCI, #fechaInspeccionExternaCI, #fechaInspeccionInternaCI").on("change", verificarSecciones);

</script>
</html>
