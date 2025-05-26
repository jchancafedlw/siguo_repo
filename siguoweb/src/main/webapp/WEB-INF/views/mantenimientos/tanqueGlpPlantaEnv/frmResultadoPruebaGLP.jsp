<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
		<script type="text/javascript">
        	var tanqueDTO = ${tanqueDTOJson};
        	var solicitudDTO = ${solicitudDTOJson};
        	$(function() {
        		$('.four-digits').keyup(function() {
        		    if ($(this).val().indexOf('.') != -1) {
        		        if ($(this).val().split(".")[1].length > 4) { // ahora permite hasta 4 decimales
        		            if (isNaN(parseFloat(this.value)))
        		                return;
        		            this.value = parseFloat(this.value).toFixed(4); // fija a 4 decimales
        		        }
        		    }
        		    return this; // para encadenamiento
        		});
        	});

    	</script>
    	<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/tanqueGlpPlantaEnv/frmResultadoPruebaGLP.js" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
    	<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"  />
    	<style>	
			.display{display:none;}				
		</style>
</head>

<style type="text/css">

fieldset.scheduler-border {
	border: 1px groove #ddd !important;
	padding: 0 1.4em 1.4em 1.4em !important;
	margin: 0 0 1.5em 0 !important;
	-webkit-box-shadow: 0px 0px 0px 0px #000;
	box-shadow: 0px 0px 0px 0px #000;
}

legend.scheduler-border {
	font-size: 1.2em !important;
	font-weight: bold !important;
	text-align: left !important;
}

/*OCULTAR BARRAS DE DESPLAZAMIENTO*/
.ui-jqgrid-bdiv {
       		overflow-x: hidden !important;
}

.checkbox-container {
	display: flex;
	flex-wrap: wrap;
	margin: 20px;
}

.checkbox-container label {
	flex: 1 1 50%; /* Cada label ocupará el 50% del ancho disponible */
	margin-bottom: 10px;
}
</style>

<body>

	<form id="formInspTanqueGlpPlantaEnv">
	<div class="col-lg-11"  style="font-size: 13px; margin-left: 15px;">
		<label id="nota1"></label>
		<label id="nota2"></label>
		<label id="nota3"></label>
		<label id="nota4"></label>
		<label id="nota5"></label>
	</div>
	
	<input type="text" id="txtSetFocus" class="ipt-medium"
		name="txtSetFocus"
		style="background-color: transparent; color: #EFEFEF; border-style: none; height: 0px;" />
	<input type="hidden" id="txtflagPersona" class="ipt-medium"
		name="txtflagPersona" style="" />
	<input type="hidden" id="tipoPersonal" class="ipt-medium"
		name="txtflagPersona" style="" />
	<input type="hidden" id="txtEstado" class="ipt-medium" name="txtEstado"
		style="" />
	<input type="hidden" id="fechaCreacion" class="ipt-medium"
		name="fechaCreacion" style="" />
	<input type="hidden" id="fechaProgramacion" class="ipt-medium"
		name="fechaProgramacion" style="" />
	<input type="hidden" id="txtIdPersonaJuridica" class="ipt-medium"
		name="txtIdPersonaJuridica" style="" />
	<input type="hidden" id="txtExisteIdPersonaJuridica"
		class="form-control" name="txtExisteIdPersonaJuridica" value="NO" />

	<input type="hidden" id="txtIdDep" class="form-control" name="txtIdDep" />
	<input type="hidden" id="txtIdDis" class="form-control" name="txtIdDis" />
	<input type="hidden" id="txtIdPro" class="form-control" name="txtIdPro" />
	<input type="hidden" id="txtDirec" class="form-control" name="txtDirec" />

	<input type="hidden" id="clock" class="form-control" name="clock" />

	<div class="container-fluid">
		<div class="modal-body">
			<div id="dInspApi510" style="display:none">
			<div class="row">
				   <div class="col-lg-1">
                   		<label class="control-label col-sm-12" style="padding-block-end: 4px;"></label>
                   </div> 
                   <div class="col-lg-4">
                   		<label class="control-label col-sm-12" style="text-align: start;padding-block-end: 4px; position: relative;left: -14px;">Fecha de inspecci&oacute;n externa:</label>
                   </div> 
                   <div class="col-lg-4">
                     	<label class="control-label col-sm-12" style="text-align: start;padding-block-end: 4px;position: relative;left: -14px;">Fecha de la siguiente inspecci&oacute;n:</label>
                   </div>
                    <div class="col-lg-3">
                    	<label class="control-label col-sm-12" style="text-align: start;padding-block-end: 4px;position: relative;left: -14px;">Velocidad de corrosi&oacute;n:</label>
                    </div>     
                    
            </div>
			<div class="row">
				   <div class="col-lg-1" style="padding-top: 5px;position: relative;left: 38px;"> 
 								<input type="checkbox" class="check1" name="check1" id ="check1">
				   </div>
                   <div class="col-lg-4">
                       <div class="form-group">
                           <div class="col-sm-6">
                               <input type="text" class="form-control" id="txtFechaInsExterna" name="orden" maxlength="0" autocomplete="off" style="text-align: center" disabled/>  
                           </div>
                       </div>   
                   </div> 

                   <div class="col-lg-4">
                       <div class="form-group">
                           <div class="col-sm-6">
                              <input type="text" class="form-control" id="txtFechaSigInps1" name="orden" maxlength="0" autocomplete="off" style="text-align: center" disabled/> 
                           </div>
                       </div> 
                   </div>
                    <div class="col-lg-3">
                       <div class="form-group">
                           <div class="col-sm-7">
                              <input type="number" id="velocidad" name="velocidad" class="form-control two-digits" step="0.01" style="text-align: center" disabled>
                           </div>
                       </div> 
                   </div>          
            </div>
            <div class="row">
            	   <div class="col-lg-1">
                   		<label class="control-label col-sm-12" style=";padding-block-end: 4px;position: relative;left: 38px;"></label>
                   </div> 
                   <div class="col-lg-4">
                   		<label class="control-label col-sm-12" style="text-align: start;padding-block-end: 4px;position: relative;left: -14px;">Fecha de inspecci&oacute;n interna u on-stream:</label>
                   </div> 
                   <div class="col-lg-4">
                     	<label class="control-label col-sm-12" style="text-align: start;padding-block-end: 4px;position: relative;left: -14px;">Fecha de la siguiente inspecci&oacute;n:</label>
                   </div>
                    <div class="col-lg-3">
                    	<label class="control-label col-sm-12" style="text-align: start;padding-block-end: 4px;position: relative;left: -14px;">Vida remanente:</label>
                    </div>        
            </div>
            <div class="row">
            	   <div class="col-lg-1" style="padding-top: 5px;position: relative;left: 38px;"> 
 								<input type="checkbox" class="check2" name="check2" id ="check2">
					</div>
                   <div class="col-lg-4">
                       <div class="form-group">
                           <div class="col-sm-6">
                               <input type="text" class="form-control" id="txtFechaInsInterna" name="orden" maxlength="0" autocomplete="off" style="text-align: center" disabled/>  
                           </div>
                       </div>   
                   </div> 

                   <div class="col-lg-4">
                       <div class="form-group">
                           <div class="col-sm-6">
                              <input type="text" class="form-control" id="txtFechaSigInps2" name="orden" maxlength="0" autocomplete="off" style="text-align: center" disabled/> 
                           </div>
                       </div> 
                   </div>
                    <div class="col-lg-3">
                       <div class="form-group">
                           <div class="col-sm-7">
                              <input type="number" id="vidaRemanente1" name="vidaRemanente1" class="form-control two-digits" step="0.01" style="text-align: center" disabled>
                           </div>
                       </div> 
                   </div>          
            </div>
			
			</div>

			<div id="dInspPrev" style="display:none; padding-bottom: 15px;">
			    <div class="row">
			        <div class="col-lg-6 mt-3">
			            <div class="col-lg-12">
			                <div class="form-group row">
			                    <label class="col-sm-5 col-form-label" for="txtFechaInsPrev">Fecha de la inspección:</label>
			                    <div class="col-sm-7">
			                        <input type="text" id="txtFechaInsPrev" disabled name="orden" maxlength="0" autocomplete="off" class="form-control" />
			                    </div>
			                </div>
			            </div>
			        </div>
			    </div>
			    <div id="dInspApi510I" style="display: none">
		
				<fieldset class="scheduler-border">
					<legend class="scheduler-border">Informaci&oacute;n Adicional</legend>
					
					<div class="row">
					<div class="col-lg-1">
						<label class="control-label col-sm-12"
							style="padding-block-end: 4px;"></label>
					</div>
					<div class="col-lg-4">
						<label class="control-label col-sm-12"
							style="text-align: start; padding-block-end: 4px; position: relative; left: -14px;">Fecha
							de inspecci&oacute;n externa: </label>
					</div>
					<div class="col-lg-4">
						<label class="control-label col-sm-12"
							style="text-align: start; padding-block-end: 4px; position: relative; left: -14px;">Fecha
							de la siguiente inspecci&oacute;n:  </label>
					</div>
					<div class="col-lg-3">
						<label class="control-label col-sm-12"
							style="text-align: start; padding-block-end: 4px; position: relative; left: -14px;">Velocidad
							de corrosi&oacute;n (mm/año):</label>
					</div>
				</div>
				<div class="row">
					<div class="col-lg-1"
						style="padding-top: 5px; position: relative; left: 38px;">
						<input type="checkbox" class="check1I" name="check1I" id="check1I">
					</div>
					<div class="col-lg-4">
						<div class="form-group">
							<div class="col-sm-6">
								<input type="text" class="form-control" id="txtFechaInsExternaI"
									name="orden" maxlength="0" autocomplete="off"
									style="text-align: center" />
							</div>
						</div>
					</div>

					<div class="col-lg-4">
						<div class="form-group">
							<div class="col-sm-6">
								<input type="text" class="form-control" id="txtFechaSigInps1I"
									name="orden" maxlength="0" autocomplete="off"
									style="text-align: center" />
							</div>
						</div>
					</div>
					<div class="col-lg-3">
						<div class="form-group">
							<div class="col-sm-7">
								<input type="number" id="velocidadI" name="velocidadI"
									class="form-control four-digits" step="0.01"
									style="text-align: center">
							</div>
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-lg-1">
						<label class="control-label col-sm-12"
							style="padding-block-end: 4px; position: relative; left: 38px;"></label>
					</div>
					<div class="col-lg-4">
						<label class="control-label col-sm-12"
							style="text-align: start; padding-block-end: 4px; position: relative; left: -14px;">Fecha
							de inspecci&oacute;n interna u on-stream:</label>
					</div>
					<div class="col-lg-4">
						<label class="control-label col-sm-12"
							style="text-align: start; padding-block-end: 4px; position: relative; left: -14px;">Fecha
							de la siguiente inspecci&oacute;n:</label>
					</div>
					<div class="col-lg-3">
						<label class="control-label col-sm-12"
							style="text-align: start; padding-block-end: 4px; position: relative; left: -14px;">Vida
							remanente (años):</label>
					</div>
				</div>
				<div class="row">
					<div class="col-lg-1"
						style="padding-top: 5px; position: relative; left: 38px;">
						<input type="checkbox" class="check2I" name="check2I" id="check2I">
					</div>
					<div class="col-lg-4">
						<div class="form-group">
							<div class="col-sm-6">
								<input type="text" class="form-control" id="txtFechaInsInternaI"
									name="orden" maxlength="0" autocomplete="off"
									style="text-align: center" />
							</div>
						</div>
					</div>

					<div class="col-lg-4">
						<div class="form-group">
							<div class="col-sm-6">
								<input type="text" class="form-control" id="txtFechaSigInps2I"
									name="orden" maxlength="0" autocomplete="off"
									style="text-align: center" />
							</div>
						</div>
					</div>
					<div class="col-lg-3">
						<div class="form-group">
							<div class="col-sm-7">
								<input type="number" id="vidaRemanente1I" name="vidaRemanente1I"
									class="form-control four-digits" step="0.01"
									style="text-align: center">
							</div>
						</div>
					</div>
				</div>
				
				</fieldset>

			</div>
			    
			</div>

			<div id="dInspRea" style="display:none">
				<div class="row">
					<div class="col-lg-12 row" style="padding-top: 15px">

						<div class="col-lg-4">
							<div class="form-group">
								<label class="control-label col-sm-6" for="txtInsRea" style="position: relative;top: -5px;">Inspecci&oacute;n realizada por:</label>
							</div>
						</div>
						<div class="col-lg-8">
							<div class="form-group">
								<input type="text" id="txtInsRea" name="txtInsRea" class="form-control alphanum" style="position: relative;left: -100px;">
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div id="dInsA579" style="display:none">
				<div class="row">
					<div class="col-lg-12" style="padding-top: 15px">

						<div class="col-lg-6">
							<div class="form-group row">
								<label class="control-label col-sm-7" for="txtFechaIns579"
									style="display: block;text-align: left;">Fecha de inspecci&oacute;n:</label>
								<div class="col-sm-5">
									<input type="text" class="form-control" id="txtFechaIns579"
										name="orden" maxlength="0" autocomplete="off" disabled />
								</div>
							</div>
						</div>
						<div class="col-lg-6">
							<div class="form-group row">
								<label class="control-label col-sm-7" for="txtFechaIns579Sig"
									style="display: block;text-align: left;">Fecha de la siguiente inspecci&oacute;n:</label>
								<div class="col-sm-5">
									<input type="text" class="form-control" id="txtFechaIns579Sig"
										name="orden" maxlength="0" autocomplete="off" disabled/>
								</div>
							</div>
						</div>
						<div class="col-lg-4">
							<div class="form-group row">
								<label class="control-label col-sm-8" for="vidaRemanente2"
									style="display: block;text-align: left;">Vida remanente:</label>
								<div class="col-sm-5">
									<input type="number" id="vidaRemanente2" name="vidaRemanente2" class="form-control two-digits" step="0.01" disabled>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>

			<fieldset class="scheduler-border">
				<legend id="numeroSerie" class="scheduler-border"></legend>

				<div class="row">
					<div class="col-lg-12 pt-4">
						<div class="form-group row">
							<label for="cmbTipo_GLP_E" class="col-sm-1"
								style="margin-left: 60px;">Resultado:</label>
							<div class="col-sm-3">
								<select id="cmbTipo_GLP_E" name="cmbTipo_GLP_E"
									class="">
									<option value="0">--Seleccione--</option>
									<option value="C">Conforme</option>
									<option value="N">No Conforme</option>
								</select>
							</div>

						</div>
					</div>
				</div>

				<div class="form-group">
					<div class="row checkbox-container" id="dInspPar">
						<div class="row">
							<label class="control-label col-sm-12" for="txtFechaIns579Sig"
								style="display: block; text-align: left;">Seleccione las
								inspecciones realizadas: </label>
						</div>
						<div class="checkbox-container">
							<label> <input type="checkbox" id="inspec_visual_ext"
								value="inspec_visual_ext" class="form-check-input">Inspección visual externa
							</label> <label> <input type="checkbox" id="med_espesores"
								value="med_espesores" class="form-check-input"> Medición de espesores
							</label> <label> <input type="checkbox" id="ultrasonido"
								value="ultrasonido" class="form-check-input"> Ultrasonido
							</label> <label> <input type="checkbox" id="tin_pen"
								value="tin_pen" class="form-check-input"> Tintes penetrantes
							</label> <label> <input type="checkbox" id="exam_rad"
								value="exam_rad" class="form-check-input"> Exámenes radiográficos
							</label> <label> <input type="checkbox" id="cont_sis_pro"
								value="cont_sis_pro" class="form-check-input"> Control de los sistemas de
								protección catódica
							</label> <label> <input type="checkbox" id="insp_acce"
								value="insp_acce" class="form-check-input"> Inspección de accesorios
							</label>
						</div>
					</div>

					<div class="row checkbox-container" id="dInspTotal">
						<div class="row">
							<label class="control-label col-sm-12" for="txtFechaIns579Sig"
								style="display: block; text-align: left;">Seleccione las
								inspecciones realizadas: </label>
						</div>
						<div class="checkbox-container">
							<label> <input type="checkbox" id="inspec_visual_ext2"
								value="inspec_visual_ext2" class="form-check-input"> Inspección visual externa
							</label> <label> <input type="checkbox" id="insp_int"
								value="insp_int" class="form-check-input"> Inspección interna
							</label> <label> <input type="checkbox" id="exa_esp"
								value="exa_esp" class="form-check-input"> Exámen de espesores
							</label> <label> <input type="checkbox" id="pru_res_hidr"
								value="pru_res_hidr" class="form-check-input"> Prueba de resistencia a presión
								hidrostática
							</label> <label> <input type="checkbox" id="ens_emi_acu"
								value="ens_emi_acu" class="form-check-input"> Ensayo por emisión acústica
							</label> <label> <input type="checkbox" id="reem_val_acc"
								value="reem_val_acc" class="form-check-input"> Reemplazo de válvulas y accesorios
								del tanque
							</label> <label> <input type="checkbox" id="otros" value="otros" class="form-check-input">
								Otros
							</label>
						</div>
					</div>
				</div>
				<div class="row">&nbsp;&nbsp;&nbsp;&nbsp;</div>

			<c:forEach items="${tanqueDTO}" var="tanque">
				<div class="col-lg-12" style="padding-top: 8px">
					<label for="comment"><span class="ui-panel-title"
						style="color: #494242">Resultado y Conclusiones de la
							inspecci&oacute;n </span></label>
					<textarea disabled class="form-control" rows="8" id="txtObservacion"
						name="txtObservacion">${tanque.observacion}</textarea>
				</div>
			
				<div class="col-lg-12" id="formDoc" style="padding-top: 8px">
					<div class="row">
						<div class="col-md-12">
							<form id="fileUploadForm" class="tac" method="post"
								enctype="multipart/form-data">
								<label for="comment"><span class="ui-panel-title"
									style="color: #494242">Documentos</span></label>
								<div id="dDocumento" class="col-sm-12"
									style="padding: 0px; padding-left: 0px !important;">
									<div class="col-sm-9" style="padding: 0px;">
										<div class="customfile"
											style="position: absolute; width: 550px;">
											<div class="innersec">
												<input type="file" class="fileinput" id="uploadfile"
													name="uploadfile"
													style="width: 100%; height: 100%; position: absolute; left: 0px; top: 0px; opacity: 0;">
											</div>
										</div>
									</div>
									<div class="col-sm-1"></div>

								</div>
							</form>
						</div>
						<div class="col-md-12" style="padding-top: 15px">
							<div class="gridMargin">
								<div id="gridContenedorDocumentos_GLP"></div>
							</div>
						</div>
					</div>
				</div>
	</c:forEach>
			</fieldset>
		</div>

		<div class="modal-footer text-center">
			<button type="button" id="btnRegresarPGLP" title="Regresar"
				class="btn btn-default" data-dismiss="modal">Regresar</button>
		</div>
	</div>
	</form>
</body>
</html>
