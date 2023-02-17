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
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/repruebaGnv/repruebaGnv.js" charset="utf-8"></script>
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
			.modal-title{
	    	color: #0a9ee4 !important;
    	}
		</style>
	</head>
	<body>
		<div class="contenedorDG">
			<form id="formDatosGenerales">
			
			 <input type="hidden" id="codigoOsinergmin" class="ipt-medium" name="unidadOperativa" value="${unidadOperativa.codigoOsinergmin}"/>
			 <input type="hidden" id="nombreUnidad" class="ipt-medium" name="unidadOperativa" value="${unidadOperativa.nombreUnidad}"/>
 
 		                <div class="gridMargin" style="margin:10px;">
		                	<div id="gridContenedorRepruebas"></div>
		                </div>
			</form>			
		</div>
		
		<div class="modal fade" id="ResRepbaGnv" role="dialog"> 
		  <div class="modal-dialog modal-lg">
		    <div class="modal-content">
		      <div class="modal-header">
		       
		        <h4 class="modal-title">
		        	<span id="titulo_modal_Reprueba_GNV" style="font-size: 19px;font-weight: bold;"></span>
		        </h4>
		         <button type="button" class="close" data-dismiss="modal" ><span aria-hidden="true" style="font-size: 22px">&times;</span><span class="sr-only">Close</span></button>
		      </div>
			  <div id="dialogFrmReprueba" class="dialog"  title=""></div>			    
		     </div>
		  </div>
		</div>		
		
     </body>
</html>