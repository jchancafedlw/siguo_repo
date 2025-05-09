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
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/pruebaHermeticidad/pruebaHermeticidad.js" charset="utf-8"></script>
				<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"/>
		
		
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
			
			.modal-lg {
			  max-width: 65% !important; /* desired relative width */
			  margin-left:auto !important;
			  margin-right:auto !important;
			}
			
			.container {
			width: 1170px !important;
			}
			
			.modal-lg{
			 
   			 max-width: 95% !important;
			}
					</style>
	</head>
	<body>
		<div class="contenedorDG">
			<form id="formDatosGenerales">
			
			 <input type="hidden" id="codigoOsinergmin" class="ipt-medium" name="unidadOperativa" value="${unidadOperativa.codigoOsinergmin}"/>
			 <input type="hidden" id="unidadSupervisada" class="ipt-medium" name="unidadOperativa" value="${unidadOperativa.idUnidadSupervisada}"/>
			 <input type="hidden" id="nombreUnidad" class="ipt-medium" name="unidadOperativa" value="${unidadOperativa.nombreUnidad}"/>
 
 		                <div class="gridMargin" style="margin:10px;">
		                	<div id="gridContenedorSolicitudesAtendidas"></div>
		                </div>
<!--  				<div id="dialogResultadoSolicitudPruebaHermeticidad" class="dialog"  title="Resultado Solicitud Prueba Hermeticidad" style="display:none;"></div> -->

					<div id="dialogResultadoSolicitudPruebaHermeticidad" class="modal fade" role="dialog" >
					  <div class="modal-dialog  modal-lg mw-100">
						<!-- Modal content-->
						<div class="modal-content">
						  <div class="modal-header"style="background: #008CD9; color:white;border: 1px solid #000000;
						-moz-border-radius: 7px;
						-webkit-border-radius: 7px;
						padding: 10px;">
	                       
							<h3 class="modal-title"><span id="titulo_modal_1" style="font-size: 16px;font-weight: bold;" > PRUEBAS DE HERMETICIDAD - CONSULTAR RESULTADOS </span></h3>
							<button type="button" class="close" data-dismiss="modal"  style="font-size: 30px" >&times;</button>
						  </div>
						  <div id="dialogFrmPH" ></div>
						</div>
					  </div>
					</div>

			</form>			
		</div>
     </body>
</html>