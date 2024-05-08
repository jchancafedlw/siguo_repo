<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/tanqueGlpPlantaEnv/InsTanqueGlpPlantaEnv.js" charset="utf-8"></script>
    	<link rel="stylesheet" href="/siguoweb/stylesheets/general.css" type="text/css" />
    	<style>	
			.display{display:none;}				
		</style>	
    </head>
	<body>  	
   		<div style="width: 610px;margin-left:1%;">

			<table id="gridContenedorTanqueGlpPlantaEnv" style="width:100%;"></table>
			<div id="divContextMenuTanqueGlpPlantaEnv"></div>
			
			<div id="divTagEnlacesTanqueGlpPlantaEnv" style="display:none;">
				<div id="divLinkTagConsultarTanqueGlpPlantaEnv">
					<span class="pui-menuitem-icon ui-icon ui-icon-search"></span>
		            <seg:enlaceTag id="linkConsultarTanqueGlpPlantaEnv" code="CO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
		            <span>Consultar</span>
				</div>
			</div>
		</div>
		<br/>
		<div id="dialogInspTanqueGlpPlantaEnv" class="dialog" style="display:none;"></div>
    </body>
	
</html>

    