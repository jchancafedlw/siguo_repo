<!--  
* Resumen		
* Objeto			: datosGenerales.java
* Descripción		: Deseño de formulario datosGenerales
* Fecha de Creación	: 07/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 06
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%> 
<!DOCTYPE html>
<html>
	<head>
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/programaInsManLimp/tanqueCL.js" charset="utf-8"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"/>
		
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/moment.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap-datetimepicker.min.js"></script>
		
		<style>	
			.contenedorDG {overflow:hidden;margin:0 auto;width:100%;}			
			.divIzqDG{float:left;width:50%;text-align:left;}
			.divDerDG{float:right;width:50%;text-align:left;}
			.divInfDG{float:left;width:100%;}
			.divBottomGuardarDG{margin:0 auto;width:20%;text-align:center;margin-top:8px;}
			.display{display:none;}
			.gridMargin{
			    margin: 10px 0px;
			}
			
						.ui-datepicker-today a.ui-state-highlight {
				background: #9cbcdc !important;
				color: #333 !important;
			}
			
			.ui-jqgrid tr.jqgrow td { white-space:pre-wrap; height:22px; text-align:center; padding-top:2px; }
			.ui-jqgrid .ui-jqgrid-htable th div { height:auto; overflow:hidden; padding-right:4px; padding-top:2px; position:relative; vertical-align:text-top; white-space:normal !important; }
			
			<!-- style panel -->
			
			/* tamaÃ±o y forma del panel principal */
			div#panel {
				position: relative; width:400px; height: 300px;
			}
			
			/* configuracion de las pestaÃ±as */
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
		
				/* ConfiguraciÃ³n de los paneles */
				div#panel #paneles {
					left: 0px; top: 23px; width: auto; height: 275px; border: 1px solid #91a7b4;
					background: #fff; overflow: hidden; z-index: 10px;
				}
					
			  /*.ui-dialog .ui-button-icon-primary, .ui-dialog .ui-button-text {
				    display: none;
			  }*/
			  
			  .ui-dialog .ui-button-icon-primary {
				    display: none;
			  }
			  
			  .ui-dialog .ui-button-text {
				    display: block;
			  }
			  
			  .ui-dialog .ui-dialog-titlebar {
  
                  height: 14px;
              }
		</style>
	</head>
	<body>
		<div class="contenedorDG">
			<form id="formDatosGenerales">
			
			
			 <input type="hidden" id="codigoOsinergmin" class="ipt-medium" name="unidadOperativa" value="${unidadOperativa.codigoOsinergmin}"/>
			 <input type="hidden" id="cod_osinerg" class="ipt-medium" name="unidadOperativa" value="${unidadOperativa.codigoOsinergmin}"/>
			 <input type="hidden" id="nombreUnidad" class="ipt-medium" name="unidadOperativa" value="${unidadOperativa.nombreUnidad}"/>
			 <input type="hidden" id="fechaActual" class="form-control" name="fechaActual" value=''/>
			 	
 		    <div class="gridMargin" style="margin:10px;">
		    	<div id="gridContenedorTanqueCL"></div>
		    </div>
		                
				<div class="row">
					<!-- Modal Registro Resultado Revision / Consultar Resultado RevisiÃ³n -->
					<div id="ResultRevision" class="modal fade" role="dialog" >
					  <div class="modal-dialog  modal-lg">
						<!-- Modal content-->
						<div class="modal-content">
						  <div class="modal-header">
	                       
							<h3 class="modal-title"><span id="titulo_modal_1" style="font-size: 14px"></span></h3>
							<button type="button" class="close" data-dismiss="modal"  style="font-size: 18px">&times;</button>
						  </div>
						  <div id="dialogFrmRevision"></div>
						</div>
					  </div>
					</div>
				</div>
			</form>			
		</div>
		
     </body>
</html>