<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
	    
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/programaInsManLimp/frmRevision.js" charset="utf-8"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/moment.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap-datetimepicker.min.js"></script>
		
    </head>
    <style type="text/css">

        .customfile {
       
            position: relative;
            overflow: hidden;
            width: 230px;
            height: 30px;
            border: solid 0px red;
            background: #fff;
            -moz-border-radius: 5px;
            -webkit-border-radius: 5px;
            border-radius: 5px;
			border: 1px solid #ccc;
            /*border: solid 2px #002c53;*/
            padding: 2px;
            -webkit-box-shadow: inset 1px 1px 2px #e4e4e4;
            box-shadow: inset 1px 1px 2px #e4e4e4;
        }
        
        .customfile span.cust-btn {
            float: right;
            line-height: 20px;
            padding: 1px 10px;
            height: 30px;
            text-align: center;
            font-weight: bold;
            cursor: pointer;
            color: #333;
            background: #e1e1e1;
            -moz-border-radius: 3px;
            -webkit-border-radius: 3px;
            border-radius: 0px;
            text-transform: uppercase;
            /*margin-top: 1px;*/
        }
        
        .customfile span.cust-field {
            line-height: 20px;
            padding: 3px 4px;
            width: 225px;
            height: 30px;
            cursor: pointer;
            color: #212121;
            display: block;
            font-weight: normal;
            color: #333;
        }
        
        .customfile .fileinput {
            position: absolute;
            left: 0px;
            top: 0px;
            cursor: pointer;
            z-index: 99;
        }
		
		.ui-datepicker-inline{
			display:none;
        }
        .modal-header{
	        border-bottom: 1px solid #0a9ee4 !important;
	    	color: #0a9ee4 !important;
    	}
    	.ui-jqgrid-bdiv {
       		overflow-x: hidden !important;
   		}
		
		
    </style>
    <body>
	
	 <!--<form id="form_registro_revision" class="form-horizontal" action="">-->
	
	   <input type="text"  id="txtSetFocus" class="form-control" name="txtSetFocus" style="background-color: transparent;color:#EFEFEF;border-style:none;height:0px;width:0px"/>
	   <input type="hidden" id="idProgramacionRevision" class="form-control" name="idProgramacionRevision" />
	   <input type="hidden" id="idCompartimientoRevision" class="form-control" name="idCompartimientoRevision" />
	   <input type="hidden" id="numeroProgramacionRevision"class="form-control" name="numeroProgramacionRevision" />
	   <input type="hidden" id="idUnidSupervisadaRevision" class="form-control" name="idUnidSupervisadaRevision" />
	   <input type="hidden" id="tipoPersonalAux" class="form-control" name="tipoPersonalAux" value="-"/>
	   <input type="hidden" id="flagPersonaAux" class="form-control" name="flagPersonaAux" />
	   <input type="hidden" id="estadoRegistro" class="form-control" name="estadoRegistro" />
	   <input type="hidden" id="idResultadoRevision" class="form-control" name="idResultadoRevision" />
	   <input type="hidden" id="fechaProgramacion" class="form-control" name="fechaProgramacion" />
	   <input type="hidden" id="txtIdPersonaJuridica" class="form-control" name="txtIdPersonaJuridica" />
	   <input type="hidden" id="txtExisteIdPersonaJuridica" class="form-control" name="txtExisteIdPersonaJuridica"  value="NO"/>
	   
	   <input type="hidden" id="fechaCreacion" class="ipt-medium" name="fechaCreacion" />

	   <input type="hidden" id="txtIdDep" class="form-control" name="txtIdDep" />
	   <input type="hidden" id="txtIdDis" class="form-control" name="txtIdDis" />
	   <input type="hidden" id="txtIdPro" class="form-control" name="txtIdPro" />
	   <input type="hidden" id="txtDirec" class="form-control" name="txtDirec" />	
	   
	   <input type="hidden" class="form-control" id="clock"/>	
	   
       <div class=" container-fluid"> 
			<div class="modal-body">
				<div class="row">
					<div class="col-lg-12" style="padding-bottom:15px;padding-left: 10px;">
						<span id="titulo1" class="ui-panel-title" style="color: #494242;font-size: 17px;font-weight: bold;"></span>
					</div>
					<div class="col-lg-6">
						<div class="form-group">
							<label class="control-label col-sm-4" for="">Fecha Inicio (*):</label>
							<div class="col-sm-8">
							   <input id="txtFechaInicio" class="form-control"  type="text" maxlength="0" autocomplete="off" style="background-color: #fff;"/>
							</div> 
						</div>
					</div>
					<div class="col-lg-6 col-md-offset-3">
						<div class="form-group">
							<label class="control-label col-sm-4" for="">Hora Inicio (*):</label>
							<div class="col-sm-8">
							   <!-- <input id="txtHoraInicioH" class="form-control"  type="time" max="23:59" min="00:00" /> -->
							   <div class="input-group date" id="datetimepickerHoraInicio">
									<input type="text" class="form-control" id="txtHoraInicioH"/>
<!-- 									<span class="input-group-addon"> -->
<!-- 										<span class="glyphicon glyphicon-time"></span> -->
<!-- 									</span> -->
								</div>
							</div> 
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-lg-6">
						<div class="form-group">
							<label class="control-label col-sm-4" for="">Fecha Fin (*):</label>
							<div class="col-sm-8">
							   <input id="txtFechaFin" class="form-control"  type="text" maxlength="0" autocomplete="off" style="background-color: #fff;"/>
							</div> 
						</div>
					</div>
					<div class="col-lg-6 col-md-offset-3">
						<div class="form-group">
							<label class="control-label col-sm-4" for="">Hora Fin (*):</label>
							<div class="col-sm-8">
							   <!-- <input id="txtHoraFinH" class="form-control"  type="time" max="23:59" min="00:00" /> -->
							   <div class="input-group date" id="datetimepickerHoraFin">
									<input type="text" class="form-control" id="txtHoraFinH" autocomplete="off"/>
<!-- 									<span class="input-group-addon"> -->
<!-- 										<span class="glyphicon glyphicon-time"></span> -->
<!-- 									</span> -->
								</div>
							</div> 
						</div>
					</div>
				</div>
				<br/>
				<div class="row">
					<div class="col-lg-12" style="padding-left: 10px;">
						<span id="titulo4" class="ui-panel-title"style="color: #494242;"></span>
					</div>
					<div class="col-lg-12">
						<label class="radio-inline"><input id="chk_PsnalInterno" type="radio" name="Personal" value="0" style="display: inline" >PERSONAL INTERNO</label>
						<label class="radio-inline"><input id="chk_PsnalExterno" type="radio" name="Personal" value="1" style="display: inline">PERSONAL EXTERNO</label>
					</div>
					
<!-- 					<div class="col-lg-4 slcta"> -->
<!-- 						<select id="cmbTipoPersonal" class="form-control" style="display:none;"> -->
<!-- 							<option value="0"> -- Seleccione -- </option> -->
<!-- 							<option value="1"> Natural </option> -->
<!-- 							<option value="2"> Juridico </option> -->
<!-- 						</select>                                -->
<!-- 					</div> -->
				</div>
				<div class="row">&nbsp;&nbsp;&nbsp;&nbsp;</div>	
				
				<div id="empresaJ" style="display:none">
					<div class="row" >
					
						<div class="col-lg-6" style="padding-left: 10px;">
							<div class="form-group">
								<label class="control-label col-sm-12" for="">R.U.C.:</label>
								<div class="col-sm-12">
								   <input id="txtRuc" name="ruc" class="form-control"  type="text" maxlength="11" />
								</div>
							</div>
						</div>
						
						<div class="col-lg-6" style="padding-left: 10px;">
							<div class="form-group">
								<label class="control-label col-sm-12" for="">Raz&oacute;n Social:</label>
								<div class="col-sm-12">
								   <input type="text" id="txtRazonSocial" class="form-control" maxlength="200" style="text-transform:uppercase"/>
								</div> 
							</div>
						</div>	
					
					</div>				
				</div>
				
				
				
				<div id="empresaJ2" style="display:none">			
					<div class="row" >
						<div class="col-lg-12" style="padding-left: 10px;">
							<span class="ui-panel-title" style="color: #494242;">Empresa que realiz&oacute; la revisi&oacute;n </span>
						</div>
						<div class="col-lg-12" style="padding: 0px;">
							<div class="col-lg-7" style="padding-top: 15px;">
								<div style="padding-left: 10px;">
									<div class="form-group">
										<label class="control-label col-sm-2" for="">R.U.C. (*):</label>
										<div class="col-sm-5">
										   <input id="txtRuc" name="ruc" class="form-control"  type="text" maxlength="11" />
										</div>
										<div class="col-lg-1" >
											<button type="button" id="btnValidarRUC" title="Validar" class="btn btn-primary" data-loading-text="<i class='fa fa-spinner fa-spin' ></i> Buscando" value="">Validar</button>
										</div> 
									</div>
								</div>
							</div>
							
					    </div>
					</div>
					<div class="row">
                        <div class="col-lg-12" style="padding: 0px;">
							<div class="col-lg-7">
								<div class="form-group">
									<label class="control-label col-sm-2" for="">Raz&oacute;n Social(*):</label>
									<div class="col-sm-8">
									   <input type="text" id="txtRazonSocial" class="form-control" maxlength="200" style="text-transform:uppercase"/>
									</div> 
								</div>
							</div>
							<div class="col-lg-4">
								<div class="form-group">
									<label class="control-label col-sm-3" for="">Tel&eacute;fono:</label>
									<div class="col-sm-8">
									   <input id="txtTelefono" name="txtTelefono" class="form-control"  type="text" maxlength=""  style="text-transform:uppercase"/>
									</div> 
								</div>
							</div>
						</div>
					</div>
					<div class="row">
                        <div class="col-lg-12" style="padding: 0px;">
							<div class="col-lg-7">
								<div class="form-group">
									<label class="control-label col-sm-2" for="">Direcci&oacute;n(*):</label>
									<div class="col-sm-8">
									   <input id="txtDireccion" name="txtDireccion" class="form-control"  type="text" maxlength=""  style="text-transform:uppercase"/>
									</div> 
								</div>
							</div>
							<div class="col-lg-4">
								<div class="form-group">
									<label class="control-label col-sm-3" for="">E-mail(*):</label>
									<div class="col-sm-8">
									   <input id="txtEmail" name="txtEmail" class="form-control"  type="text" maxlength=""  style="text-transform:uppercase"/>
									</div> 
								</div>
							</div>
						</div>
					</div>
                    <div class="row">
                        <div class="col-lg-12" style="padding: 0px;">
							<div class="col-lg-7">
								<div class="form-group">
									<label class="control-label col-sm-2" for="">Ubigeo(*):</label>
									<div class="col-sm-8">
										<div class="col-sm-4" style="padding: 0px;">
										   <select name="cmbDepartamento" class="form-control" id="cmbDepartamento" class="col-xs-12 col-sm-4">
										   	 <option value="">--Seleccione--</option>
										   </select>
										</div>
										<div class="col-sm-4" style="padding: 0px;">
										    <select name="cmbProvincia"  class="form-control" id="cmbProvincia" class="col-xs-12 col-sm-4">
										   	 <option value="">--Seleccione--</option>
										   </select>
										</div>
										<div class="col-sm-4" style="padding: 0px;">
										   <select name="cmbDistrito" class="form-control" id="cmbDistrito" class="col-xs-12 col-sm-4">
											  <option value="">--Seleccione--</option>
											</select>
										</div>
									</div> 
								</div>
							</div>
						</div>
					</div>

				</div>	
				<div  id="personaN" style="display:none" >
					<div class="row" >
						<div class="col-lg-12">
<!-- 							<span class="ui-panel-title" style="color: #494242;">Persona que realiz&oacute; el mantenimiento </span> -->
						</div>
						<div class="col-lg-12">
<!-- 							<div class="col-lg-1 col-sm-offset-9"> -->
<!-- 								<input type="button" id="btnNuevaPers" title="Nuevo" class="btn btn-primary" value="Nueva Persona"> -->
<!-- 							</div> -->
						</div>
						<div class="col-lg-12" style="padding-top:15px">
							<div class="gridMargin">
								<div id="gridContenedorPersonas"></div>
							</div>
						</div>				
					</div>	
				</div>	
				<div class="row">&nbsp;&nbsp;&nbsp;&nbsp;</div>	
				<div class="row">
<!-- 					<div class="col-lg-12" style="padding-left: 10px;"> -->
<!-- 						<span id="titulo2" class="ui-panel-title" style="color: #494242;"></span> -->
<!-- 					</div> -->
<!-- 					<div class="col-lg-12"> -->
<!-- 						<div class="form-group"> -->
<!-- 							<label class="control-label col-sm-2" for="">Tipo:</label> -->
<!-- 							<div class="col-sm-4">						 -->
<!-- 							   <label class="control-label col-sm-4" for=""><span  id="titulo3"></span></label> -->
<!-- 							</div>  -->
<!-- 						</div> -->
<!-- 					</div> -->
<!-- 					<div class="col-lg-12" style="padding-left: 10px;"> -->
<!-- 						<span class="ui-panel-title" style="color:#494242"> Compartimientos y Productos </span> -->
<!-- 					</div> -->
					<div class="col-lg-12" style="padding-top:8px">
						<div class="gridMargin">
							<div id="gridContenedorCompartimientos"></div>
						</div>
					</div>				
				</div>	
				<div class="row">
					<div class="col-lg-12" style="padding-top:8px">
						<label for="comment"><span class="ui-panel-title" style="color:#494242"> Detalle del Trabajo realizado/Observaciones/Evidencias <span id="lblDetalle" style="display:none;">(*)</span></span></label>
						  <textarea class="form-control" rows="8" id="txtDetalle"  name="Detalle"></textarea>
					</div>
					<div class="col-lg-12" id="formDoc" style="padding-top:8px">
					    <div class="row" >
<!-- 							<div class="col-md-12" > -->
<!-- 								<form id="fileUploadForm" class="tac" method="post" enctype="multipart/form-data">   -->
<!-- 									<label for="comment"><span class="ui-panel-title" style="color:#494242">Documentos (*)</span></label> -->
<!-- 									<div class="col-sm-12" style="padding: 0px;">	 -->
<!-- 										<div class="col-sm-6" style="padding: 0px;">								 -->
<!-- 											<div class="customfile" style="position: absolute; width: 234px;"> -->
<!-- 												<div class="innersec"> -->
<!-- 													  <input type="file" class="fileinput" id="uploadfile"name="uploadfile" style="width: 100%;height: 100%;position: absolute;left: 0px;top: 0px;opacity: 0;"> -->
<!-- 													  <span class="cust-btn">Examinar</span> -->
<!-- 													  <span class="cust-field" id="nombreArchivoRR"></span> -->
<!-- 												</div> -->
<!-- 											</div> -->
<!-- 										</div>  -->
<!-- 										<div class="col-sm-4" id="button_1"> -->
<!-- 											<div id="button_2"> -->
<%-- 											    <button type="button" id="btnAgregarDoc" title="Agregar" class="btn btn-primary btn-block" data-loading-text="<i class='fa fa-spinner fa-spin' ></i> Agregando" disabled="disabled"  value="" style="height: 30px;">Agregar</button> --%>
<!-- 											</div>  -->
<!-- 										</div>  -->
<!-- 									</div>	 -->
<!-- 								</form> -->
<!-- 							</div>	 -->
							<div class="col-md-12" style="padding-top:15px">
								<div class="gridMargin">
									<div id="gridContenedorDocumentos"></div>
								</div>
							</div>
						</div>
					</div>				
				</div>
				</div>
				<div class="col-lg-12">
<!-- 			       <div class="form-group"> -->
<!-- 			        	<label class="lbl-tit">(*) Campos obligatorios</label> -->
<!-- 			     </div> -->
			</div>		
			<div class="modal-footer">
			   <div class="col-md-12" >
				   <button type="button" id="btnRegresar" class="btn btn-default" data-dismiss="modal">Regresar</button>
<%-- 				   <button type="button" id="btnGuardarRegistro"  class="btn btn-primary" data-loading-text="<i class='fa fa-spinner fa-spin '></i> Guardando">Guardar</button> --%>
<%-- 				   <button type="button" id="btnFinalizarRegistro"  class="btn btn-primary" data-loading-text="<i class='fa fa-spinner fa-spin '></i> Finalizando">Finalizar Registro</button> --%>
				</div>		   
			</div>
		</div>
	 <!--</form>
	 <div id="dialogInactivarEquipoA" class="dialog"  title="INACTIVAR EQUIPO AUTORIZADO" style="display:none;"></div>-->
	 
	
    