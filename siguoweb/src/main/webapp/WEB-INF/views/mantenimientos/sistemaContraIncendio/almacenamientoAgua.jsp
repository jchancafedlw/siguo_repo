<!-- 
* Resumen                        
* Objeto                         : bombaContraIncendio.jsp
* Descripción                    : Vista del mantenimiento de Almacenamiento de Agua
* Fecha de Creación      		 : 15/08/2016.
* PR de Creación            	 : OSINE_SFS-598
* Autor                          : Victor Rojas Barboza          
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
 -->
 <%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/sistemaContraIncendio/almacenamientoAgua.js" />" charset="utf-8"></script>
    	 <style>	
			.display{display:none;}				
		</style>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />	
    	<style type="text/css">
		.divsumas {width: 80px !important;}
		.divcontador {width: 60px !important;}
		.divlabel{width: 130px !important;}
  		</style>
	</head>
	<body>
		<input type="hidden" id="idUnidadSupervisada" name="idUnidadSupervisada" value="${idUnidadSupervisada}">
    	<input type="hidden" id="accion" value="${accion}">
    	<div style="width: 1000px; margin-left:1%;">
    		<div style="width: 615px;">
		  		<div class="fila <c:if test="${tipo=='CO'}">display</c:if>" id="botonesDerechaAlmacen" style="margin-bottom:10px;text-align:right;">
	        		<seg:botonTag code="IN" value="Nuevo" styleClass="btn_a btn_small" id="btnNuevoAlmacenAgua" title="Nuevo" onclick=""/>
	        	</div>
	      	</div>	      
          	<div style="width: 1000px;" class="fila" style="margin-top:10px;">
      		 	<div id='gridContenedorAlmacenamientoAgua' style="width:50%;"></div>
          	</div>  
	        <br>
	    	<br>	    	
	    	<div class="filaForm">
				<div class="divlabel">
					<label> Total de Pozos\Tanques:</label>
				</div>
				<div>
					<input type="text" id="idNumeroAlmacenamientoAgua" name="idNumTanques" class="divcontador" value="${numeroAlmacenamientoAgua}" disabled="true" validate="[O]" />
				</div>
				<div style="width:15.8%;">
					
				</div>
				<div class="divlabel">
					<label> Capacidad Total (m3):</label>					
				</div>
				<div>
					<input type="text" id="idSumaCapacidad" name="idCapacidadTotal" class="divsumas two-digits" value="${sumaCapacidad}" disabled="true" validate="[O]" style="text-align:right;" />
				</div>
			</div>
	    	<div id="divContextMenuAlmacenAgua"></div>	   		
	   		<div id="divTagEnlacesAlmacenAgua" style="display: none;">
	   			<div id="divEnlaceTagVerAlmacenAgua">
	   			    <span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkVerAlmacenAgua" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar</span>
				</div>
		       	<div id="divEnlaceTagEditarAlmacenAgua">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
		            <seg:enlaceTag id="linkEditarAlmacenAgua" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Editar</span>
		       	</div>
		       	<div id="divEnlaceTagEliminarAlmacenAgua">
		       	    <span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
		            <seg:enlaceTag id="linkEliminarAlmacenAgua" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Eliminar</span>
				</div>
	   		</div>
    	</div>	
    	<div id="dialogMantenimientoAlmacenAgua" class="dialog" style="display:none;"></div>
    </body>
</html>	
	
	
 