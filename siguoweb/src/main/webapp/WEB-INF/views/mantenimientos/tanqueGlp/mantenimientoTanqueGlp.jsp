<!--  
* Resumen                        
* Objeto                 : mantenimientoTanquesGLP.jsp
* Descripción            : Vista que contiene el mantenimiento de los Tanques de GLP.
* Fecha de Creación      : 25/07/2017.
* PR de Creación         : REQF-004 - BTIMINDS.
* Autor                  : BitMinds Consultors SAC.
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
   		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
		<script type="text/javascript" src='<c:url value="/javascript/app/mantenimientos/tanqueGlp/mantenimientoTanqueGlp.js" />' charset="utf-8"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"  />
    </head>
    <body>
    	<form 
    		id="formMantenimientoTanqueGlp"
    		action="/siguoweb/pages/tanqueGlp/guardarMantenimientoTanqueGlp" 
    		method="post" 
    		enctype="multipart/form-data" 
    		encoding="multipart/form-data">
			<div class="container-fluid">
				<div class="row">
					<div class="col-12">
						<input type="hidden" id="idTanqueGlp" name="idTanqueGlp" value="${tanqueGlpDTO.idTanqueGlp}">
					</div>
				</div>
				<div class="row">
					<div class="col-12">
						<div id="divMensajeValidaFormMantTanqueGlp" class="errorMensaje" style="display: none"></div>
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
  					   	value="${tanqueGlpDTO.numero}"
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
				    	maxlength=30
				    	validate="[O]" 
				    	value="${tanqueGlpDTO.numeroSerie}">
				  </div>
			    </div>
			   	<div class="col-4">
				  <div class="form-group">
				    <label for="idTipoEstado">Estado</label>
	 	                <select id="idTipoEstado" name="idTipoEstado" class="form-control">
				      		<option value="">--Seleccione--</option>
					           	<c:forEach items="${tipoEstadoLst}" var="te">
	                           		<option value='${te.idMaestroColumna}' <c:if test="${(tanqueGlpDTO.idTipoEstado.idMaestroColumna == te.idMaestroColumna)}">selected</c:if>>${te.descripcion}</option>
	                    		</c:forEach>
				    	</select>
				  </div>
			    </div>
			  </div>
  			  <div class="row">
			    <div class="col-4">
				  <div class="form-group">
				    <label for="fechaInstalacion">Fecha de Instalación</label>
				    <input 
				    	type="text" 
				    	id="fechaInstalacion" 
				    	name="fechaInstalacion"
				    	class="form-control"
				    	value="<fmtj:formatDate pattern="dd/MM/yyyy" value="${tanqueGlpDTO.fechaInstalacion}" />"/>
				  </div>
			    </div>
			    <div class="col-4">
			    	<div class="row">
			    		<div class="col-7">
			    			<div class="form-group">
				    			<label for="capacidadTotal">Capacidad total (*)</label>
				    			<input 
				    				type="text" 
			    					class="form-control two-digits" 
			    					id="capacidadTotal" 
			    					name="capacidadTotal"
			    					validate="[O]"
			    					value="${tanqueGlpDTO.capacidadTotal}">
				  			</div>
			    		</div>
			    		<div class="col-5 no-padding-left">
			    			<div class="form-group">
				    			<label for="idUmCapacidadTotal">&nbsp;</label>
   	     		                <select id="idUmCapacidadTotal" name="idUmCapacidadTotal" class="form-control" validate="[O]">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${umCapacidadLst}" var="umc">
		                                <option value='${umc.idUnidadMedida}' <c:if test="${(tanqueGlpDTO.idUmCapacidadTotal.idUnidadMedida == umc.idUnidadMedida)}">selected</c:if>>${umc.nombreCorto}</option>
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
				    	<label for="idMesFabricacion">Mes de Fabricación</label>
    		            <select id="idMesFabricacion" name="idMesFabricacion" class="form-control">
                           <option value="">--Seleccione--</option>
                           <c:forEach items="${mesLst}" var="mf">
                               <option value='${mf.idMaestroColumna}' <c:if test="${tanqueGlpDTO.idMesFabricacion.idMaestroColumna == mf.idMaestroColumna}">selected</c:if>>${mf.descripcion}</option>
                           </c:forEach>
                      	</select>
				  </div>
			  	</div>
			  	<div class="col-4">
 					<div class="form-group">
				    	<label for="anioFabricacion">Año de Fabricación</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="anioFabricacion" 
				    		name="anioFabricacion"
				    		maxlength=4
				    		value="${tanqueGlpDTO.anioFabricacion}">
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
				    		maxlength=50
				    		value="${tanqueGlpDTO.nombreFabricante}">
				  </div>
			  	</div>
			  </div>
			  <div class="row">
			  	<div class="col-4">
			  	 	<div class="form-group">
				    	<label for="idTipoTanque">Tipo de Tanque (*)</label>
   		                <select id="idTipoTanque" name="idTipoTanque" class="form-control" validate="[O]">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoTanqueGlpLst}" var="tt">
                             <option value='${tt.idMaestroColumna}'  <c:if test="${(tanqueGlpDTO.idTipoTanque == tt.idMaestroColumna)}">selected</c:if>>${tt.descripcion}</option>
                         </c:forEach>
                    	</select>
				  </div>
			  	</div>
 				<div class="col-4">
			    	<div class="row">
			    		<div class="col-7">
			    			<div class="form-group">
				    			<label for="longitud">Longitud</label>
				    			<input 
				    				type="text" 
				    				class="form-control two-digits" 
				    				id="longitud" 
				    				name="longitud"
				    				value="${tanqueGlpDTO.longitud}">
				  			</div>
			    		</div>
			    		<div class="col-5 no-padding-left">
			    			<div class="form-group">
				    			<label for="idUmLongitud">&nbsp;</label>
   			   	     		    <select id="idUmLongitud" name="idUmLongitud" class="form-control">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${umTipoTanqueLst}" var="umtt">
		                                <option value='${umtt.idUnidadMedida}' <c:if test="${(tanqueGlpDTO.idUmLongitud == umtt.idUnidadMedida)}">selected</c:if>>${umtt.nombreCorto}</option>
	                                </c:forEach>
	                        	</select>
				  			</div>
			    		</div>
			    	</div>
			    </div>
 				<div class="col-4">
			    	<div class="row">
			    		<div class="col-7">
			    			<div class="form-group">
				    			<label for="diametroExterior">Diámetro exterior</label>
				    			<input 
				    				type="text" 
				    				class="form-control two-digits" 
				    				id="diametroExterior" 
				    				name="diametroExterior"
				    				value="${tanqueGlpDTO.diametroExterior}">
				  			</div>
			    		</div>
			    		<div class="col-5 no-padding-left">
			    			<div class="form-group">
				    			<label for="idUmDiametroExterior">&nbsp;</label>
   			   	     		    <select id="idUmDiametroExterior" name="idUmDiametroExterior" class="form-control">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${umTipoTanqueLst}" var="umtt">
		                                <option value='${umtt.idUnidadMedida}' <c:if test="${(tanqueGlpDTO.idUmLongitud == umtt.idUnidadMedida)}">selected</c:if>>${umtt.nombreCorto}</option>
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
				    	<label for="idTipoAcero">Tipo de Acero (*)</label>
       		            <select id="idTipoAcero" name="idTipoAcero" class="form-control" validate="[O]">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoAceroLst}" var="tace">
                             <option value='${tace.idMaestroColumna}'  <c:if test="${(tanqueGlpDTO.idTipoAcero == tace.idMaestroColumna)}">selected</c:if>>${tace.descripcion}</option>
                         </c:forEach>
                    	</select>
				  </div>
			  	</div>
 				<div class="col-4">
			    	<div class="row">
			    		<div class="col-7">
			    			<div class="form-group">
				    			<label for="espesor">Espesor de Cuerpo</label>
				    			<input 
				    				type="text" 
				    				class="form-control two-digits" 
				    				id="espesor" 
				    				name="espesor"
				    				value="${tanqueGlpDTO.espesor}">
				  			</div>
			    		</div>
			    		<div class="col-5 no-padding-left">
			    			<div class="form-group">
				    			<label for="idUmEspesor">&nbsp;</label>
     			   	     		<select id="idUmEspesor" name="idUmEspesor" class="form-control">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${umTipoAceroLst}" var="umtace">
		                                <option value='${umtace.idUnidadMedida}' <c:if test="${(tanqueGlpDTO.idUmEspesor == umtace.idUnidadMedida)}">selected</c:if>>${umtace.nombreCorto}</option>
	                                </c:forEach>
	                        	</select>
				  			</div>
			    		</div>
			    	</div>
			    </div>
 				<div class="col-4">
			    	<div class="row">
			    		<div class="col-7">
			    			<div class="form-group">
				    			<label for="espesorCabezal">Espesor de Cabezal</label>
				    			<input 
				    				type="text" 
				    				class="form-control two-digits" 
				    				id="espesorCabezal" 
				    				name="espesorCabezal"
				    				value="${tanqueGlpDTO.espesorCabezal}">
				  			</div>
			    		</div>
			    		<div class="col-5 no-padding-left">
			    			<div class="form-group">
				    			<label for="idUmEspesorCabezal">&nbsp;</label>
     			   	     		<select id="idUmEspesorCabezal" name="idUmEspesorCabezal" class="form-control">
		                            <option value="">--Seleccione--</option>
		                            <c:forEach items="${umTipoAceroLst}" var="umtace">
		                                <option value='${umtace.idUnidadMedida}' <c:if test="${(tanqueGlpDTO.idUmEspesorCabezal == umtace.idUnidadMedida)}">selected</c:if>>${umtace.nombreCorto}</option>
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
				    	<label for="idTipoInstalacion">Tipo de Instalación (*)</label>
        		        <select id="idTipoInstalacion" name="idTipoInstalacion" class="form-control" validate="[O]">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoInstalacionLst}" var="tins">
                             <option value='${tins.idMaestroColumna}'  <c:if test="${(tanqueGlpDTO.idTipoInstalacion == tins.idMaestroColumna)}">selected</c:if>>${tins.descripcion}</option>
                         </c:forEach>
                    	</select>
				  </div>
			  	</div>
  			  	<div class="col-4">
			  	 	<div class="form-group">
				    	<label for="idNormaDisenioFabricacion">Norma de Diseño y Fabricación (*)</label>
           		        <select id="idNormaDisenioFabricacion" name="idNormaDisenioFabricacion" class="form-control" validate="[O]">
                         <option value="">--Seleccione--</option>
                  	        <c:forEach items="${tipoNormaDisFabLst}" var="tndf">
                             <option value='${tndf.idMaestroColumna}'  <c:if test="${(tanqueGlpDTO.idNormaDisenioFabricacion == tndf.idMaestroColumna)}">selected</c:if>>${tndf.descripcion}</option>
                         </c:forEach>
                    	</select>
				  </div>
			  	</div>		
			  </div>
			  <div class="row">
  			  	<div class="col-4">
 					<div class="form-group">
				    	<label for="porcentajeRadiografiado">% de radiografiado</label>
				    	<input 
				    		type="text" 
				    		class="form-control two-digits" 
				    		id="porcentajeRadiografiado" 
				    		name="porcentajeRadiografiado"
				    		value="${tanqueGlpDTO.porcentajeRadiografiado}">
				  </div>
			  	</div>
  			  	<div class="col-4">
 					<div class="form-group">
				    	<label for="presionPruebaHidrostat">Presión Prueba Hidrostát. (PSI)</label>
				    	<input 
				    		type="text" 
				    		class="form-control two-digits" 
				    		id="presionPruebaHidrostat" 
				    		name="presionPruebaHidrostat"
				    		value="${tanqueGlpDTO.presionPruebaHidrostat}">
				  </div>
			  	</div>
	  			<div class="col-4">
 					<div class="form-group">
				    	<label for="maxPresionTrabajoAdmisible">Presi&oacute;n de Diseño (PSI)</label>
				    	<input 
				    		type="text" 
				    		class="form-control two-digits" 
				    		id="maxPresionTrabajoAdmisible" 
				    		name="maxPresionTrabajoAdmisible"
				    		value="${tanqueGlpDTO.maxPresionTrabajoAdmisible}">
				  </div>
			  	</div>
			  </div>
			  <div class="row">
			    <div class="col-4">
 					<div class="form-group">
				    	<label for="fechaCertificacion">Fecha de Certificación (*)</label>
				    	<input 
				    		type="text" 
				    		id="fechaCertificacion" 
				    		name="fechaCertificacion"
				    		class="form-control"
				    		validate="[O]" 
				    		value="<fmtj:formatDate pattern="dd/MM/yyyy" value="${tanqueGlpDTO.fechaCertificacion}" />"/>
				  </div>
			  	</div>
			  	<div class="col-8">
			  		<div class="row">
			  			<div class="col">
						 	<div class="form-group">
						    	<label for="idTipoCertificador">Certificado por:</label>
								<select id="idTipoCertificador" name="idTipoCertificador" class="form-control" style="width: 226.25px !important;">
		                         <option value="" codigo="">--Seleccione--</option>
		                  	        <c:forEach items="${tipoCertificadorLst}" var="tcert">
		                             	<option value='${tcert.idMaestroColumna}'  codigo='${tcert.codigo}' <c:if test="${(tanqueGlpDTO.idTipoCertificador == tcert.idMaestroColumna)}">selected</c:if>>${tcert.descripcion}</option>
			                         </c:forEach>
		                    	</select>
						  </div>
			  			</div>
			  			<div class="col" id="idRowBlank" style="display:none;">
			  				<div class="form-group">
			  					<label >&nbsp;</label>
			  				</div>
			  			</div>
			  			<div class="col" id="idRowNombreCertificador">
			  				<div class="form-group">
				    			<label for="nombreCertificador">Nombre y Apellido del inspector</label>
				    			<input 
				    				type="text" 
				    				class="form-control" 
				    				id="nombreCertificador" 
				    				name="nombreCertificador"
				    				value="${tanqueGlpDTO.nombreCertificador}">
				  			</div>
			  			</div>
					   	<div class="col" id="idRowOrganismoAcreditadoInacal" style="display:none;">
						  <div class="form-group">
						    <label for="idOrganismoInspeccionAcreditadoInacal">Org. de Inspec. Acreditados por el INACAL</label>
			 	                <select id="idOrganismoInspeccionAcreditadoInacal" name="idOrganismoInspeccionAcreditadoInacal" class="form-control">
						      		<option value="">--Seleccione--</option>
							           	<c:forEach items="${organismoInspeccionAcreditadoInacalLst}" var="oia">
			                           		<option value='${oia.value}' <c:if test="${(tanqueGlpDTO.idOrganismoInspeccionAcreditadoInacal == oia.longValue)}">selected</c:if>>${oia.label}</option>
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
				    	<label for="numeroCertificado">Nº de Certificado</label>
				    	<input 
				    		type="text" 
				    		class="form-control" 
				    		id="numeroCertificado" 
				    		name="numeroCertificado"
				    		value="${tanqueGlpDTO.numeroCertificado}">
				  </div>
			  	</div>
			  </div>
			  <div class="row">
			  	<div class="col-8">
			  	 	<div class="form-group">
				    	<label><strong>Equipamiento del Tanque</strong></label>
				    	<div class="form-outline">
				    		<div class="form-check">
							  <label class="form-check-label">
							    <input 
							    	type="checkbox" 
							    	id="equipamentoTanque01" 
							    	name="equipamentoTanque01"
							 		class="form-check-input"  
							    	value=""
							    	<c:if test="${(tanqueGlpDTO.equipamentoTanque01 == 1)}">checked</c:if>>
							    Medidor de nivel con indicador local.
							  </label>
							</div>
				    		<div class="form-check">
							  <label class="form-check-label">
							    <input 
							    	type="checkbox" 
							    	id="equipamentoTanque02" 
							    	name="equipamentoTanque02"
							    	class="form-check-input"  
							    	value=""
							    	<c:if test="${(tanqueGlpDTO.equipamentoTanque02 == 1)}">checked</c:if>>
							    Termómetro ubicado en el nivel mínimo del líquido.
							  </label>
							</div>
				    		<div class="form-check">
							  <label class="form-check-label">
							    <input 
							    	type="checkbox" 
							    	id="equipamentoTanque03" 
							    	name="equipamentoTanque03"
							    	class="form-check-input" 
							    	value=""
							    	<c:if test="${(tanqueGlpDTO.equipamentoTanque03 == 1)}">checked</c:if>>
							    Manómetro calibrado con conexión a la fase de vapor.
							  </label>
							</div>
							<div class="form-check">
							  <label class="form-check-label">
							    <input 
							    	type="checkbox" 
							    	id="equipamentoTanque04" 
							    	name="equipamentoTanque04"
							    	class="form-check-input" 
							    	value=""
							    	<c:if test="${(tanqueGlpDTO.equipamentoTanque04 == 1)}">checked</c:if>>
							    Válvula check en las conexiones de entrada de GLP al tanque.
							  </label>
							</div>
							<div class="form-check">
							  <label class="form-check-label">
							    <input  
							    	type="checkbox" 
							    	id="equipamentoTanque05" 
							    	name="equipamentoTanque05"
							    	class="form-check-input" 
							    	value=""
							    	<c:if test="${(tanqueGlpDTO.equipamentoTanque05 == 1)}">checked</c:if>>
							    Válvulas de exceso de flujo en todas las conexiones de salida de GLP.
							  </label>
							</div>
							<div class="form-check">
							  <label class="form-check-label">
							    <input  
							    	type="checkbox" 
							    	id="equipamentoTanque06" 
							    	name="equipamentoTanque06" 
							    	class="form-check-input"
							    	value=""
							    	<c:if test="${(tanqueGlpDTO.equipamentoTanque06 == 1)}">checked</c:if>>
							    Válvula de exceso de flujo para retiro del líquido.
							  </label>
							</div>							
				    	</div> 
				  </div>
			  	</div>
			  </div>
				<div class="row form-group">
					<div class="col-12">
						<span class="txt-obligatorio">(*) Campos obligatorios</span>
					</div>
				</div>
			  <div class="row form-group">
			  	<div class="col-12">
			  		<div class="row justify-content-center">
					  	<div
					  		id="btnGuardarTanqueGlpCont" 
					  		class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnGuardarTanqueGlp"
					  			name=""
					  			class="btn_a btn_small" 
					  			title="Guardar"
					  			value="Guardar">			  
					  	</div>
					  	<div
					  		id="btnEditarTanqueGlpCont" 
					  		class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnEditarTanqueGlp"
					  			name=""
					  			class="btn_a btn_small" 
					  			title="Editar"
					  			value="Editar">			  
					  	</div>
					  	<div
					  		id="btnCerrarTanqueGlpCont" 
					  		class="col-2">
					  		<input 
					  			type="button" 
					  			id="btnCerrarTanqueGlp"
					  			name=""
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
