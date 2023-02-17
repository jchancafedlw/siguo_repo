<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
    
    	<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/repruebaGnv/frmRepruebaCilindrosGNV.js" charset="utf-8"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/moment.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap-datetimepicker.min.js"></script>   
		
		
    </head>
    
    <style type="text/css">

        .customfile {
       
            position: relative;
            overflow: hidden;
            width: 230px;
            height: 19px;
            border: solid 0px red;
            background: #fff;
            -moz-border-radius: 5px;
            -webkit-border-radius: 5px;
            border-radius: 5px;
            border: solid 2px #002c53;
            padding: 2px;
            -webkit-box-shadow: inset 1px 1px 2px #e4e4e4;
            box-shadow: inset 1px 1px 2px #e4e4e4;
        }
        
        .customfile span.cust-btn {
            float: right;
            line-height: 20px;
            padding: 1px 10px;
            height: 18px;
            text-align: center;
            font-weight: bold;
            cursor: pointer;
            color: #333;
            background: #e1e1e1;
            -moz-border-radius: 3px;
            -webkit-border-radius: 3px;
            border-radius: 3px;
            text-transform: uppercase;
        }
        
        .customfile span.cust-field {
            line-height: 20px;
            padding: 3px 4px;
            width: 225px;
            height: 20px;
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

        .ui-datepicker-today a.ui-state-highlight {
				background: #9cbcdc !important;
				color: #333 !important;
		}
			
		.ui-jqgrid tr.jqgrow td { white-space:pre-wrap; height:22px; text-align:center; padding-top:2px; }
		.ui-jqgrid .ui-jqgrid-htable th div { height:auto; overflow:hidden; padding-right:4px; padding-top:2px; position:relative; vertical-align:text-top; white-space:normal !important; }
			
		<!-- style panel -->
			
		/* tamaño y forma del panel principal */
		div#panel {
			position: relative; width:400px; height: 300px;
		}
			
		/* configuracion de las pestañas */
		ul#tabs {
			left: 0px; top: 0px; margin:0; padding:0; width: 400px; height: 24px; z-index: 20;
		}
		ul#tabs li {
			float:left; height: 23px; padding-left: 8px; list-style: none; margin-right: 1px; background: #cadada;
		}
		ul#tabs li.actual {
			height: 24px; background: #016aa3;
		}
		ul#tabs li a {
			display: block;
			/* hack para ie6 */
			.display: inline-block;
			/* fin del hack */
			height: 23px; line-height: 23px; padding-right: 8px; outline: 0px none; font-family: arial; 
			font-size: 10px; text-decoration: none; color: #000; background: #cadada;
		}
				
		ul#tabs li.actual a {
			height: 24px; line-height: 24px; background: #016aa3; cursor: default; color: #FFF;	
		}
		
		/* Configuración de los paneles */
		div#panel #paneles {
			left: 0px; top: 23px; width: auto; height: 275px; border: 1px solid #91a7b4;
			background: #fff; overflow: hidden; z-index: 10px;
		}
					
		.ui-dialog .ui-button-icon-primary, .ui-dialog .ui-button-text {
			display: block;
	    }
	   
	   .container {
		    width: auto;
		}
		
/* 		.ui-dialog .ui-button-icon-primary, .ui-dialog .ui-button-text { */
/* 				    display: none; */
/* 	    } */
			  
	    .ui-dialog .ui-dialog-titlebar {
  
            height: 14px;
         }
		 .modal-header{
	        border-bottom: 1px solid #0a9ee4 !important;
	    	color: #0a9ee4 !important;
    	}
      	.ui-jqgrid-bdiv {
       		overflow-x: hidden !important;
   		}
   		
			label {
			    display: inline-block;
			    font-weight: bold;
			}
			
		.nav-tabs .nav-link {
		    color: gray;
		    border-bottom: 1px solid grey;
		}
		
		
		.nav-tabs .nav-link.active {
		    color: #000000;
		    border-bottom: 2px solid #0a9ee4;
		}
		
		select {
		  -webkit-appearance: none;
		  -moz-appearance: none;
		  text-indent: 1px;
		  text-overflow: '';
		}
	 
    </style>
    <body>
    	<form id="form_registroRepruebaCilindrosGNV" class="form-horizontal" action="">
    		<input type="text"   id="txtSetFocus" class="ipt-medium" name="txtSetFocus" style="background-color: transparent;color:#EFEFEF;border-style:none;height:0px;"/>       
            <input type="hidden" id="idUnidadSupervisada" class="ipt-medium" name="idUnidadSupervisada" />
            <input type="hidden" id="idEmpresaSupervisada" class="ipt-medium" name="idEmpresaSupervisada" />
            <input type="hidden" id="fechaSolicitud" class="ipt-medium" name="fechaSolicitud" />
            <input type="hidden" id="idSolicitudPR" class="ipt-medium" name="idSolicitudPR" />
            <input type="hidden" id="idResultadoPR" class="ipt-medium" name="idResultadoPR" />
            <input type="hidden" id="estadoRegistro" class="ipt-medium" name="estadoRegistro" />
            <input type="hidden" id="fechaActual" class="ipt-medium-large" name="fechaActual" value=''/>
             
<!--             <input type="hidden" id="" class="ipt-medium" name="" /> -->
<!--             <input type="hidden" id="" class="ipt-medium" name="" /> -->
<!--             <input type="hidden" id="" class="ipt-medium" name="" /> -->
<!--             <input type="hidden" id="" class="ipt-medium" name="" /> -->

            <div class="modal-content">
                <div class="modal-body">
                	
                	<div class="row">

                			<div class="col-lg-4 col-sm-4">
								<label for="txtEmpAcreditada" style="margin: 10px 0px 0px 0px;">EMPRESA AUTORIZADA:</label>
							</div>
							<div class="col-lg-4 col-sm-4">
								<label for="txtFechaInicio" style="margin: 10px 0px 0px 0px;">FECHA PRUEBA:</label>
							</div>
							<div class="col-lg-4 col-sm-4">
								<label for="txtResultado" style="margin: 10px 0px 0px 0px;">RESULTADO:</label>
							</div>

					</div>

					<div class="row">
                			<div class="col-lg-4 col-sm-4">
								<span id="txtEmpAcreditada"></span>
							</div>
							<div class="col-lg-4 col-sm-4">
								<input id="txtFechaInicio" type="text" class="form-control" name="orden" maxlength="0" autocomplete="off" style="text-transform:uppercase; width:110px;"/>
							</div>
							<div class="col-lg-4 col-sm-4">
								<span id="txtResultado"></span>
							</div>
					</div>	

					<div>

						<div id="tabModulo" class="tab-hide-unidad">
							<div class="tab-box-content">


								<div class="tab-custom-rwd">

									<ul class="nav nav-tabs nav-tabs-horizontal" id="myTab" role="tablist">
		                                

		                               <li class="nav-item">
										    <a class="nav-link active" href="#moduloGNV" data-target="#moduloGNV" aria-current="page" href="#">
										    M&Oacute;DULO N&deg; <span id="txtModulo"></span></a>
										  </li>
									</ul>


									<div class="tab-content" id="myTabContent">
									  <div class="tab-pane fade show active"   id="moduloGNV" role="tabpanel" aria-labelledby="moduloGNV" 
									  	style="border: 1px solid #dddddd;
									  	background: #f2f5f7 url(images/ui-bg_highlight-hard_100_f2f5f7_1x100.png) 50% top repeat-x;
									  	color: #362b36;">


									  	 
										<div class="row mt-2">



											<div class="col-sm-6" >

												<div class="row  mt-2">

													<div class="col-lg-6 col-sm-6 " style="position: relative;left: 22px;">
												 
														<label class="control-label col-sm-0" for="txtRH">CILINDRO:
														<span id="txtCilindro"></span></label>
													</div>													 
													 
													<div class="col-lg-6 col-sm-6" >

														  <label for="txtRG">N° SERIE:<span
																	id="txtNroSerie"></span></label>
													</div>


													 												
												</div>
												
												<div class="row  mt-2">

													<div class="col-sm-0" >

															<label class="control-label col-sm-0"
															for="cmbResultReprueba" style="margin: 0px 0px 0px 35px;">Resultado
															de Reprueba:</label>
													</div>

												</div>

												<div class="row  mt-2">

													<div class="col-sm-0" >
															<select class="form-control" id="cmbResultReprueba"
																name="cmbResultReprueba"
																style="margin: 0px 0px 0px 35px; height: auto">
																<option value="">--Seleccione--</option>
																<option value="A">APROBADO</option>
																<option value="C">CONDENADO</option>
																<option value="R">RECHAZADO</option>
															</select>
													</div>


												</div>

												<div class="row  mt-2">

													<div class="col-sm-0" >

															<label class="control-label col-sm-0"
															for="txtFechaProxReprueba"
															style="margin: 0px 0px 0px 35px;">Fecha
															Pr&oacute;xima Reprueba GNV:</label>
													</div>

												</div>

												<div class="row  mt-2" >

													<div class="col-sm-0" >
															<input id="txtFechaProxReprueba" class="form-control"
																name="orden" type="text" maxlength="0"
																autocomplete="off"
																style="text-transform: uppercase; margin: 0px 0px 15px 35px;" />
													</div>


												</div>												
												 
											</div>



											<div class="col-sm-6" >

												<div class="row  mt-2">
													<div class="col-sm-0" >
															DATOS DEL CERTIFICADO DE INSPECCI&Oacute;N
													</div>
												</div>

												<div class="row  mt-2">
													<div class="col-sm-0" >
														<label class="control-label col-sm-0"
														for="txtCodCertificado"style="margin: 0px 0px 0px 10px;">C&oacute;digo de Certificado:</label>									 
													</div>
												</div>

												<div class="row  mt-2">
													<div class="col-sm-0" >
														<input id="txtCodCertificado" class="form-control"
															name="orden" type="text" maxlength=""
															style="text-transform: uppercase; margin: 0px 0px 0px 18px; width: 294px" />												
													</div>
												</div>

												<div class="row  mt-2">
													<div class="col-sm-0" >
														<label class="control-label col-sm-0"for="txtFechaEmision"
															style="margin: 0px 0px 0px 10px;">Fecha de Emisi&oacute;n:</label>									 
													</div>
												</div>

												<div class="row mt-2">

													<div class="col-sm-0" >
														<input id="txtFechaEmision" class="form-control"name="orden" type="text" autocomplete="off"
															maxlength="" style="text-transform: uppercase; margin: 0px 0px 0px 18px; width: 294px" />									
													</div>
												</div>

												<div class="row mt-2">
													<div class="col-sm-0" >
														<label class="control-label col-sm-0" for="cmbInspector" 
															style="margin: 0px 0px 0px 10px">Inspector que firma el Certificado:</label>									 
													</div>
												</div>

												<div class="row mt-2">

													<div class="col-sm-0" >
														<select class="form-control" id="cmbInspector" name="cmbInspector"
																style="margin: 0px 0px 0px 18px; width: 294px; height: auto">
																<option value="">--Seleccione--</option>
														</select>									
													</div>
												</div>	
											</div>



									  	</div>


									  	
									  	




										<br/><br/>
									  </div>
									 
									</div>

								</div>

							</div>

						</div>


					 
					</div>

					<br/><br/>
					<div class="row">
						 
						<div class="col-lg-12 col-sm-12">
							<label>Detalle del Trabajo realizado / Observaciones / Evidencias:
							</label>							
						</div>
					</div>

					<div class="row" style="margin: 1px 1px 1px 1px;">
						<div class="filaForm">
							<div class="lble">
								<textarea class="form-control" id="txtObservacion"
									name="txtObservacion" rows="7" style="width: 390px;"
									cols="150"></textarea>
							</div>
						</div>
					</div>

					<br/><br/>
		 

					<div class="row" style="margin: 1px 1px 1px 1px;">						
						<div id="gridContenedorDocumentos" style="margin: 0px 0px 0px 0px;"></div>
					</div>
                		<!-- <form id="frmReprueba" class="tac">
                		
                			<div class="form" style="width:auto; position: relative; margin: 0px 0px 0px 35px;padding:0px 60px 0px 0px">

						      	<div class="row">
								    <div class="col-sm-4">
								    	<label for="txtEmpAcreditada" style="margin: 10px 0px 0px 0px;">EMPRESA AUTORIZADA:</label>
								    </div>
								    <div class="col-sm-4">
								    	<label for="txtFechaInicio" style="margin: 10px 0px 0px 0px;">FECHA PRUEBA:</label>
								    </div>
								    <div class="col-sm-4">
								    	<label for="txtResultado" style="margin: 10px 0px 0px 0px;">RESULTADO:</label>
								    </div>
								</div>
								
						      	<div class="row">
								    <div class="col-sm-4">
                                		<span id="txtEmpAcreditada"></span>
                                	</div>
								    <div class="col-sm-4">
								    	<input id="txtFechaInicio" type="text" class="form-control" name="orden" maxlength="0" autocomplete="off" style="text-transform:uppercase; width:110px;"/> 
								    </div>
								    <div class="col-sm-4">
                                		<span id="txtResultado"></span>
                					</div>
								</div>

                			</div>

                		</form> -->

					 

				 


                	

<!--                 	<div class="row"> -->

<!-- 						<div id="tabModulo" class="tab-hide-unidad"> -->
<!-- 							<div class="tab-box-content"> -->
<!-- 		                        Tab responsive -->
<!-- 		                        <div class="tab-custom-rwd"> -->
<!-- 		                            <a href="#" class="nav-tabs-dropdown">Tab responsive</a> -->
<!-- 		                            <ul id="nav-tabs-wrapper" class="nav nav-tabs nav-tabs-horizontal"> -->
<!-- 		                                <li id="idListaModulo" class="active"> -->
<!-- 		                                    <a id="tab_modulo" href="#moduloGNV" data-toggle="tab" aria-expanded="false">M&Oacute;DULO N&deg; <span id="txtModulo"></span></a> -->
<!-- 		                                </li> -->
<!-- 									</ul> -->
<!-- 								   Tabs -->
<!-- 		                            <div class="tab-content"> -->
<!-- 		                                <div role="tabpanel" class="tab-pane fade active in" id="repruebasGNV"><p style="FONT-SIZE:1px; COLOR:#000000; LINE-HEIGHT:1px;">&nbsp;</p> -->
				                          
<!-- 		                                  <div class="pui-panel-content ui-widget-content"> -->
		                                  
<!-- 									      	<div class="row"> -->
<!-- 											    <div class="col-sm-6"> -->
		                                  
<!-- 					                        <div class="row"> -->
<!-- 						                        <label for="txtRH" style="margin: 15px 55px 0px 35px;">CILINDRO: <span id="txtCilindro"></span></label> -->
						                          	
<!-- 						                       	<label for="txtRG">N° SERIE:<span id="txtNroSerie"></span></label> -->
<!-- 					                        </div> -->
		
<!-- 					                        <div class="row"> -->
<!-- 												<label class="control-label col-sm-0" for="cmbResultReprueba" style="margin: 0px 0px 0px 35px;">Resultado de Reprueba:</label> -->
<!-- 		                                	</div> -->
		
<!-- 		                                	<div class="row"> -->
<!-- 		                                		<div class="col-sm-4"> -->
<!-- 													<select class="form-control" id="cmbResultReprueba" name="cmbResultReprueba" style="margin: 0px 0px 0px 35px;height:auto"> -->
<!-- 														<option value="">--Seleccione--</option> -->
<!-- 						                                <option value="A">APROBADO</option> -->
<!-- 						                                <option value="C">CONDENADO</option> -->
<!-- 						                                <option value="R">RECHAZADO</option> -->
<!-- 													</select> -->
<!-- 						                        </div>  -->
<!-- 		                                	</div> -->
		
<!-- 		                                	<div class="row"> -->
<!-- 												<label class="control-label col-sm-0" for="txtFechaProxReprueba" style="margin: 0px 0px 0px 35px;">Fecha Pr&oacute;xima Reprueba GNV:</label> -->
<!-- 											</div> -->
		
<!-- 											<div class="row"> -->
<!-- 					                        	<div class="col-sm-4"> -->
<!-- 													<input id="txtFechaProxReprueba" class="form-control" name="orden" type="text" maxlength="0" autocomplete="off" style="text-transform:uppercase;margin: 0px 0px 15px 35px;"/> -->
<!-- 											    </div>  -->
<!-- 											</div> -->
			    
<!-- 											    </div> -->
											    
<!-- 											    <div class="col-sm-6"> -->
<!-- 		                                	<div class="row"> -->
<!-- 				                                		<div class="col-sm-12"> -->
<!-- 					                                		<div id="mostrarFieldset" style="display:none"> -->
<!-- 											             	  <div class='tac'> -->
<!-- 								                     <div class="form" style="width:auto; float:left; margin: 0px 0px 20px 0px;"> -->
						                                                                
<!-- 						                                <span id="txtCilindro" class="ui-panel-title"></span>				                                 -->
<!-- 						                                <div class="uk-panel"> -->
<!-- 														    <div class="uk-panel-badge uk-badge" style="margin: 15px 0px 0px 24px;">DATOS DEL CERTIFICADO DE INSPECCI&Oacute;N</div> -->
<!-- 														    <div class="uk-panel-title" style="width:auto; float:left; margin-left: 30px;"> -->
														      
<!-- 						                                        <div class="row"> -->
<!-- 																	<label class="control-label col-sm-0" for="txtCodCertificado" style="margin: 0px 0px 0px 10px;">C&oacute;digo de Certificado:</label> -->
<!-- 							                                	</div> -->
			
<!-- 							                                	<div class="row"> -->
<!-- 							                                		<div class="col-sm-0"> -->
<!-- 																		<input id="txtCodCertificado" class="form-control" name="orden" type="text" maxlength="" style="text-transform:uppercase;margin: 0px 0px 0px 18px;width: 294px"/> -->
<!-- 											                        </div>  -->
<!-- 							                                	</div> -->
			
<!-- 							                                	<div class="row"> -->
<!-- 																	<label class="control-label col-sm-0" for="txtFechaEmision" style="margin: 0px 0px 0px 10px;">Fecha de Emisi&oacute;n:</label> -->
<!-- 							                                	</div> -->
			
<!-- 							                                	<div class="row"> -->
<!-- 							                                		<div class="col-sm-0"> -->
<!-- 																		<input id="txtFechaEmision" class="form-control" name="orden" type="text" autocomplete="off" maxlength="" style="text-transform:uppercase;margin: 0px 0px 0px 18px;width: 294px"/> -->
<!-- 											                        </div>  -->
<!-- 							                                	</div> -->
						                                        				                                        
						                                      
<!-- 													          	<div class="row"> -->
<!-- 																	<label class="control-label col-sm-0" for="cmbInspector" style="margin: 0px 0px 0px 10px">Inspector que firma el Certificado:</label> -->
<!-- 							                                	</div> -->
			
<!-- 							                                	<div class="row"> -->
<!-- 							                                		<div class="col-sm-0"> -->
<!-- 																		<select class="form-control" id="cmbInspector" name="cmbInspector" style="margin: 0px 0px 0px 18px;width: 294px;height:auto"> -->
<!-- 																			<option value="">--Seleccione--</option> -->
<!-- 																		</select> -->
<!-- 											                        </div>  -->
<!-- 							                                	</div>			  -->
														    
<!-- 														    </div> -->
<!-- 														</div>																		                            -->
<!-- 								                     </div> -->
<!-- 								                   </div> -->
<!-- 								                </div>  -->
											                
<!-- 		                                		<div id="mostrarFieldset2" style="display:none"> -->
<!-- 											                   	<div class='tac'> -->
<!-- 											                     	<div class="form" style="width:auto; float:left; margin-left: 40px;margin-top: 30px"> -->
<!-- 						                                    <div class="row"> -->
<!-- 						                                    	<label class="control-label col-sm-0" for="txtNumeroInforme" style="margin: 0px 0px 0px 0px;">N&uacute;mero de Informe:</label> -->
<!-- 						                                    </div> -->
			
<!-- 						                                    <div class="row"> -->
<!-- 							                                	<div class="col-sm-0"> -->
<!-- 						                                    		<input id="txtNumeroInforme" class="form-control" name="orden" type="text" maxlength="" style="text-transform:uppercase;width: 294px;margin: 0px 0px 0px 10px;"/> -->
<!-- 						                                        </div> -->
<!-- 						                                    </div> -->
						                                        
<!-- 						                                    <div class="row"> -->
<!-- 						                                    	<label class="control-label col-sm-0" for="txtFechaInforme" style="margin: 0px 0px 0px 0px;">Fecha de Informe:</label> -->
<!-- 						                                    </div> -->
			
<!-- 						                                    <div class="row"> -->
<!-- 							                                	<div class="col-sm-0"> -->
<!-- 		                                                    		<input id="txtFechaInforme" class="form-control" name="orden" type="text" maxlength="0" autocomplete="off" style="text-transform:uppercase;width: 294px;margin: 0px 0px 0px 10px;"/> -->
<!-- 		                                                    	</div> -->
<!-- 						                                    </div> -->
			
<!-- 									                                </div> -->
<!-- 											                   	</div> -->
<!-- 											                </div> -->
											                
<!-- 						                                </div> -->
<!-- 								                   	</div> -->
<!-- 								                </div> -->
<!-- 		                                	</div> -->

<!-- 										  </div> -->
<!-- 		                            	</div> -->

<!-- 		                            <div class="form" style="width:auto; position: relative;float:left; margin: 0px 0px 30px 20px;padding:0px 40px 0px 0px"> -->
<!-- 		                                <span id="titulo_3" class="ui-panel-title">Observaciones:</span> -->
		
<!-- 		                                <div class="filaForm"> -->
<!-- 		                                   <div class="lble"> -->
<!-- 		                                       <textarea class="form-control" id="txtObservacion" name="txtObservacion" rows="7" style="width: 390px;" cols="150"></textarea>                                         -->
<!-- 		                                   </div> -->
<!-- 		                                </div> -->
		                            
		                                
<!-- 		                            <div class="form" style="width:auto; float:left; margin: -162px 0px 0px 450px;padding:0px 0px 0px 30px"> -->
<!-- 		                               <span id="titulo_2" class="ui-panel-title">Documentos:</span> -->
		
<!-- 		                               <div class="filaForm"> -->
<!-- 		                                    <form id="fileUploadForm" class="tac" method="post" enctype="multipart/form-data">   -->
<!-- 			                                    <div class="filaForm" style="">                     -->
<!-- 			                                        <div class="customfile" style="position: absolute; width: 220px;height: 100%"> -->
<!-- 			                                             <div class="innersec"> -->
<!-- 			                                                  <input type="file" class="fileinput form-control" id="uploadfile"name="uploadfile" style="width: 100%;height: 100%;position: absolute;left: 0px;top: 0px;opacity: 0;"> -->
<!-- 			                                                  <span class="cust-btn" style="height:100%">Examinar</span> -->

<!-- 			                                                  <span class="cust-field" id="nombreArchivo"></span> -->
<!-- 			                                             </div> -->
<!-- 			                                         </div>				                          -->
<!-- 			                                        <div style="width:5px"></div>	 -->
<!-- 			                                        <input type="button" id="btnAgregarDoc" title="Agregar" class="btn btn-default" disabled="disabled" style="width: 80px; margin: 0px 0px 0px 224px;height: 30px" value="Agregar"> -->
<!-- 			                                    </div> -->
<!-- 						                   </form> -->
						                   		        
<!-- 					                       <div id="dialogInspectorAutorizadoRR" class="dialog"  title="PERSONAL AUTORIZADO" style="display:none;"> -->
<!-- 					                       </div> -->
<!-- 		                                </div> -->
		                                
<!-- 		                                <div class="gridMargin" style="margin:0px 0px 30px 0px;"> -->
<!-- 					                         <div id="gridContenedorDocumentos" style="margin:10px 0px 0px 0px;"></div> -->
<!-- 					                    </div>	 -->
		
<!-- 		                            </div> -->

<!-- 		                            </div> -->
<!-- 						      		</div> -->
<!-- 						   </div> -->
<!-- 		                </div> -->

<!--                 	</div> -->

<!--                 </div> -->

                <div class="modal-footer text-center">   

                    <button id="btnRegresarReprueba" title="Regresar" class="btn btn-default" data-dismiss="modal">Regresar</button>
 

                </div>
            </div>

    	</form>

        <div id="dialogInactivarEquipoA" class="dialog"  title="INACTIVAR EQUIPO AUTORIZADO" style="display:none;"></div>
    </body>
</html>