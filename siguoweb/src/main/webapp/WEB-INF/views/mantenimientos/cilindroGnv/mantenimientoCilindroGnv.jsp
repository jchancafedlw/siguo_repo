<!--  
* Resumen                        
* Objeto                 : mantenimientoCilindroGnv.jsp
* Descripción            : Vista que contiene el mantenimiento de los Cilindros de GNV.
* Fecha de Creación      : 18/10/2017.
* PR de Creación         : REQF-005 - BTIMINDS.
* Autor                  : BITMINDS CONSULTORS SAC.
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
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/cilindroGnv/mantenimientoCilindroGnv.js" charset="utf-8"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"/>
		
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
    </head>
    <body>
	   	<form 
	   		id="formMantenimientoCilindroGnv">
			<div class="container-fluid">
				<div class="row">
					<input type="hidden" id="idTipoMaterialSel" name="idTipoMaterialSel" value="${cilindroGnvDto.idTipoCilindro.idMaestroColumna}">
					<input type="hidden" id="numeroCilindro" name="numeroCilindro" value="${cilindroGnvDto.numero}"/>
				</div>
				<div class="row from-group">
					<div class="col-12">
						<div id="validaMsjMantenimientoCilindroGnv" class="errorMensaje" style="display: none"></div>
					</div>
				</div>
				<div class="row">
			    	<div class="col-4">
				  		<div class="form-group">
				    		<label for="idModulo">Nº M&oacute;dulo (*)</label>
 	                		<select 
 	                			id="idModulo" 
 	                			name="idModulo" 
 	                			class="form-control"
								validate="[O]">
				      			<option value="">--Seleccione--</option>
								<c:forEach items="${cilindroGnvModuloLst}" var="cmg">
									<option value='${cmg.idModulo}' idTipoCilindro='${cmg.idTipoCilindro.idMaestroColumna}' <c:if test="${(cilindroGnvDto.idModulo.idModulo == cmg.idModulo)}">selected</c:if>>${cmg.numeroFmt}</option>
								</c:forEach>
				    		</select>
						  </div>
			    	</div>
  				    <div class="col-4">
				  		<div class="form-group">
				    		<label for="numeroSerie">Nº Serie (*)</label>
						    <input 
						    	type="text"  
						    	id="numeroSerie" 
						    	name="numeroSerie"
		  					   	class="form-control"
								maxlength=30
								validate="[O]"
								value="${cilindroGnvDto.numeroSerie}">
						  </div>
			    	</div>
  				    <div class="col-4">
				  		<div class="form-group">
				    		<label for="idTipoEstado">Estado</label>
							<select 
							    id="idTipoEstado" 
							    name="iTipodEstado" 
							    class="form-control">
							    <option value="">--Seleccione--</option>
							    <c:forEach items="${tipoEstadoLst}" var="te">
							        <option value='${te.idMaestroColumna}' 
							            <c:if test="${(cilindroGnvDto.idTipoEstado.idMaestroColumna == te.idMaestroColumna) || (te.idMaestroColumna == 1407 && empty cilindroGnvDto.idTipoEstado)}">
							            selected</c:if>>
							            ${te.descripcion}
							        </option>
							    </c:forEach>
							</select>
						  </div>
			    	</div>			    	
				</div>	
				<div class="row">
			    	<div class="col-4">
				  		<div class="form-group">
				    		<label for="fechaInstalacion">Fecha de Instalaci&oacute;n (*)</label>
						    <input 
						    	type="text"  
						    	id="fechaInstalacion" 
						    	name="fechaInstalacion"
		  					   	class="form-control"
		  					   	maxlength=10
		  					   	placeholder="dd/MM/yyyy"
		  					   	validate="[O]"
		  					   	value="<fmtj:formatDate pattern="dd/MM/yyyy" value="${cilindroGnvDto.fechaInstalacion}" />"/>
						  </div>
			    	</div>
			    	<div class="col-4">
				  		<div class="form-group">
				    		<label for="fechaCertificacionFabricacion">Fecha de certificaci&oacute;n de fabricaci&oacute;n (*)</label>
						    <input 
						    	type="text"  
						    	id="fechaCertificacionFabricacion"
						    	name="fechaCertificacionFabricacion"
						    	
		  					   	class="form-control"
								maxlength=10
								placeholder="dd/MM/yyyy"
								validate="[O]"
		  					   	value="<fmtj:formatDate pattern="dd/MM/yyyy" value="${cilindroGnvDto.fechaCertificacionFabricacion}" />">
						  </div>
			    	</div>
			    	<div class="col-4">
				  		<div class="form-group">
				    		<label for="nombreFabricante">Nombre del Fabricante (*)</label>
						    <input 
						    	type="text"  
						    	id="nombreFabricante"
						    	name="nombreFabricante"
		  					   	class="form-control"
								maxlength=150
								validate="[O]"
		  					   	value="${cilindroGnvDto.nombreFabricante}">
						  </div>
			    	</div>
				</div>
				<div class="row">
					<div class="col-12">
						<div class="form-group">
							<label for="idPaisFabricacion">Pa&iacute;s de procedencia o fabricaci&oacute;n (*)</label>
							<select
									id="idPaisFabricacion"
									name="idPaisFabricacion"
									validate="[O]"
									class="form-control">
								<option value="">--Seleccione--</option>
								<c:forEach items="${paisLst}" var="pl">
									<option value='${pl.idMaestroColumna}' <c:if test="${(cilindroGnvDto.idPaisFabricacion.idMaestroColumna == pl.idMaestroColumna)}">selected</c:if>>${pl.descripcion}</option>
								</c:forEach>
							</select>
  					   	</div>
					</div>
				</div>
				<div class="row">
					<div class="col-4">
						<div class="form-group">
							<label for="idTipoCilindro">Tipo de Cilindro (*)</label>
							<select
									id="idTipoCilindro"
									name="idTipoCilindro"
									class="form-control"
									validate="[O]" disabled>
								<option value="">--Seleccione--</option>
								<c:forEach items="${tipoCilindroLst}" var="tc">
									<option value='${tc.idMaestroColumna}' codigo='${tc.codigo}' <c:if test="${(cilindroGnvDto.idTipoCilindro.idMaestroColumna == tc.idMaestroColumna)}">selected</c:if>>${tc.descripcion}</option>
								</c:forEach>
							</select>
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-12">
						<div class="form-group">
							<label for="idTipoMaterial">Material</label>
							<textarea
									class="form-control osi-textarea"
									rows="2"
									id="idTipoMaterial"
									value="plop"
									disabled></textarea>
						</div>
					</div>
					</div>
				<div class="row">
			    	<div class="col-4">
				  		<div class="form-group">
				    		<label for="capacidad">Capacidad de cilindro en litros (*)</label>
						    <input 
						    	type="text"  
						    	id="capacidad"
						    	name="capacidad"
						    	validate="[O]"
		  					   	class="form-control two-digits"
		  					   	value="${cilindroGnvDto.capacidad}">
						  </div>
			    	</div>
  				    <div class="col-4">
				  		<div class="form-group">
				    		<label for="empresaCertificadora">Empresa Certificadora</label>
						    <input 
						    	type="text"  
						    	id="empresaCertificadora" 
						    	name="empresaCertificadora"
		  					   	class="form-control"
								value="${cilindroGnvDto.empresaCertificadora}">
						  </div>
			    	</div>
  				    <div class="col-4">
				  		<div class="form-group">
				    		<label for="normaDisenio">Norma de Diseño</label>
						    <input 
						    	type="text"  
						    	id="normaDisenio"
						    	name="normaDisenio"
		  					   	class="form-control"
		  					   	value="${cilindroGnvDto.normaDisenio}">
						  </div>
			    	</div>				
				</div>
				<div class="row">
					<div class="col-12">
						<h5><strong>DATOS DE REPRUEBA</strong></h5>
					</div>
				</div>
				<div class="row">
					<div class="col-8">
				  		<div class="form-group">
				    		<label for="empresaCertificadoraReprueba">Centro de Revisi&oacute;n Peri&oacute;dica de Cilindros</label>
						    <input 
						    	type="text"  
						    	id="empresaCertificadoraReprueba"
						    	name="empresaCertificadoraReprueba"
		  					   	class="form-control"
		  					   	value="${cilindroGnvDto.empresaCertificadoraReprueba}">
				  		</div>
					</div>
  				    <div class="col-2" style="padding-right: 0px;">
				  		<div class="form-group">
				    		<label for="presionTrabajo">Presi&oacute;n de trabajo (*)</label>
						    <input 
						    	type="text"  
						    	id="presionTrabajo"
						    	name="presionTrabajo"
		  					   	class="form-control two-digits"
		  					   	validate="[O]"
		  					   	value="${cilindroGnvDto.presionTrabajo}">
						</div>
			    	</div>
			    	<div class="col-2" style="padding-left: 10px;">
			    		<div class="form-group">
			    			<label for="idUMPresionTrabajo">&nbsp;</label>  
							<select id="idUMPresionTrabajo" name="idUMPresionTrabajo" class="form-control">
							    <option value="">Seleccione</option>
							    <c:forEach items="${listadoUMPresionReprueba}" var="ml">
							        <option value='${ml.idUnidadMedida}' 
							            <c:if test="${(cilindroGnvDto.idUnidadPresionTrabajo == ml.idUnidadMedida) || (ml.idUnidadMedida == 26 && empty cilindroGnvDto.idUnidadPresionTrabajo)}">
							            selected</c:if>>
							            ${ml.nombreCorto}
							        </option>
							    </c:forEach>
							</select>
			    		</div>
			    	</div>
	
				</div>
				<div class="row">
			    	<div class="col-4">
				  		<div class="form-group">
				    		<label for="fechaReprueba">Fecha de reprueba</label>
						    <input 
						    	type="text"  
						    	id="fechaReprueba"
						    	name="fechaReprueba"
						    	maxlength=10
		  					   	class="form-control"
		  					   	placeholder="dd/MM/yyyy"
								value="<fmtj:formatDate pattern="dd/MM/yyyy" value="${cilindroGnvDto.fechaReprueba}"/>" />
						  </div>
			    	</div>
  				    <div class="col-2" style="padding-right: 0px;">
				  		<div class="form-group">
				    		<label for="presionReprueba">Presi&oacute;n de reprueba</label>
						    <input 
						    	type="text"  
						    	id="presionReprueba"
						    	name="presionReprueba"
		  					   	class="form-control two-digits"
		  					   	value="${cilindroGnvDto.presionReprueba}">
						</div>
			    	</div>
			    	<div class="col-2" style="padding-left: 10px;">
			    		<div class="form-group">
			    			<label for="idUMPresionReprueba">&nbsp;</label>
			    			<select id="idUMPresionReprueba" name="idUMPresionReprueba" class="form-control">
							    <option value="">Seleccione</option>
							    <c:forEach items="${listadoUMPresionReprueba}" var="ml">
							        <option value='${ml.idUnidadMedida}' 
							            <c:if test="${(cilindroGnvDto.idUnidadPresionReprueba == ml.idUnidadMedida) || (ml.idUnidadMedida == 26 && empty cilindroGnvDto.idUnidadPresionReprueba)}">
							            selected</c:if>>
							            ${ml.nombreCorto}
							        </option>
							    </c:forEach>
							</select>
			    		</div>
			    	</div>
					<div class="col-4">
				  		<div class="form-group">
				    		<label for="idTipoResultado">Resultado de reprueba</label>
 	                		<select 
 	                			id="idTipoResultado"
 	                			name="idTipoResultado"
 	                			class="form-control">
				      			<option value="">--Seleccione--</option>
								<c:forEach items="${tipoResultadoLst}" var="tr">
									<option value='${tr.idMaestroColumna}' <c:if test="${(cilindroGnvDto.idTipoResultado.idMaestroColumna == tr.idMaestroColumna)}">selected</c:if>>${tr.descripcion}</option>
								</c:forEach>
				    		</select>
						  </div>
			    	</div>
				</div>
				<div class="row">

  				    <div class="col-4">
				  		<div class="form-group">
				    		<label for="fechaProximaReprueba">Fecha de pr&oacute;xima reprueba</label>
						    <input 
						    	type="text"  
						    	id="fechaProximaReprueba"
						    	name="fechaProximaReprueba"
		  					   	class="form-control"
		  					   	maxlength=10
		  					   	placeholder="dd/MM/yyyy"
		  					   	value="<fmtj:formatDate pattern="dd/MM/yyyy" value="${cilindroGnvDto.fechaProximaReprueba}"/>">
						  </div>
			    	</div>
			    	
  				    <div class="col-4">
				  		<div class="form-group">
				    		<label for="nroExpedienteIngreso">N&#176; de expediente</label>
					    		<span class="info-icon">
									  <i class="fa fa-info-circle" aria-hidden="true">i</i>
									  <img src="/siguoweb//../images/info2.png" class="InformeES" style="cursor: pointer; width: 16px;"/>
									  <span class="tooltip-text">N&#176; Expediente del Certificado de Supervisi&oacute;n o Informe T&eacute;cnico Favorable de Fin de Construcci&oacute;n</span>
								</span>		                    
							<br>
						    <input 
						    	type="text"  
						    	id="nroExpedienteIngreso"
						    	name="nroExpedienteIngreso"
		  					   	class="form-control"
		  					   	maxlength="30"
		  					   	value="${cilindroGnvDto.nroExpedienteIngreso}">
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
						  	<div class="col-2">
						  		<input 
						  			type="button" 
						  			id="btnGuardarMantenimiento"
						  			name=""
						  			class="btn_a btn_small" 
						  			title="Guardar"
						  			value="Guardar">			  
						  	</div>
						  	<div class="col-2">
						  		<input 
						  			type="button" 
						  			id="btnEditarMantenimiento"
						  			name=""
						  			class="btn_a btn_small" 
						  			title="Editar"
						  			value="Editar">			  
						  	</div>
						  	<div class="col-2">
						  		<input 
						  			type="button" 
						  			id="btnCerrarMantenimiento"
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
    <script>
    
     
    // Seleccionar los elementos
    const selectUM = document.querySelector('#idUMPresionTrabajo');
    const inputPresion = document.querySelector('#presionTrabajo');

    // Añadir evento de cambio
    selectUM.addEventListener('change', function() {
        // Verificar si se ha seleccionado un valor
        if (this.value) {
            // Agregar el atributo validate="[O]" al input
            inputPresion.setAttribute('validate', '[O]');
        } else {
            // Remover el atributo si no hay selección
            inputPresion.removeAttribute('validate');
        }
    });
    
    const selectUMReprueba = document.querySelector('#idUMPresionReprueba');
    const inputPresionReprueba = document.querySelector('#presionReprueba');

    // Añadir evento de cambio
    selectUMReprueba.addEventListener('change', function() {
        if (this.value) {
            inputPresionReprueba.setAttribute('validate', '[O]');
        } else {
            inputPresionReprueba.removeAttribute('validate');
        }
    });
</script>
</html>