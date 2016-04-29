<%-- 
    Document   : mantenimiento
    Created on : 30/10/2013, 12:52:12 PM
    Author     : eortizg
--%>

<%@ include file="/common/taglibs.jsp"%>
<t:templateUnidadSupervisada pageTitle="Mantenimiento de Regiones"
	scrollPanelTitle="Mantenimiento de Regiones">
	<jsp:attribute name="headArea">		
<%-- 		<spring:message code="region.busqueda.label.busqueda" var="busqueda" /> --%>
<%-- 		<spring:message code="region.busqueda.label.nombre" var="nombre" /> --%>
		<script type="text/javascript"
			src='<c:url value="/javascript/app/mantenimientos/regiones/busqueda2.js" />'
			charset="utf-8"></script>
<!-- 		<style> -->

			
<!-- 		</style> -->
	</jsp:attribute>
	<jsp:attribute name="bodyArea">		
		<fieldset>
    		<legend>Busqueda</legend>   
    		<article>
    			<div class="container">
    				<br />
    				<section id="filtros" class="overflow">    														
						<div class="left">
							<div class="container_input padding-left">
								<input id="nombre" type="text"
									placeholder="Nombre de región" name="nombre">
								<div class="error_input">X</div>
								<label for="nombre">NOMBRE</label>
							</div>													
						</div>
<!-- 						<div class="left"> -->
<!-- 							<div class="container_input padding-left"> -->
<!-- 								<input id="step1_email" type="text" placeholder="Dirección email válida" -->
<!-- 																	name="step1_email"> -->
<!-- 								<label for="step1_email">CORREO</label> -->
<!-- 							</div> -->
<!-- 							<div class="container_input padding-left"> -->
<!-- 								<input id="step1_telefono" type="text" -->
<!-- 																	placeholder="Número telefónico válido" name="step1_telefono"> -->
<!-- 								<label for="step1_telefono">TELÉFONO</label> -->
<!-- 							</div> -->
<!-- 							<div class="container_input padding-left"> -->
<!-- 								<input id="step1_direccion" type="text" -->
<!-- 																	placeholder="Cadena alfanumérica" name="step1_direccion"> -->
<!-- 								<label for="step1_direccion">DIRECCIÓN</label> -->
<!-- 							</div> -->
<!-- 						</div> -->
<!-- 						<div class="left"> -->
<!-- 							<div class="container_input"> -->
<!-- 								<input id="filtro_atencion_anonima" type="checkbox" value="1" -->
<!-- 																	name="filtro_atencion_anonima"> -->
<!-- 								<label class="checkbox relative" for="filtro_atencion_anonima">¿ATENCIÓN ANÓNIMA?</label> -->
<!-- 							</div> -->
<!-- 							<br> -->
<!-- 							<div class="container_input"> -->
<!-- 								<input id="filtro_con_representante" type="checkbox" value="1" -->
<!-- 																	name="filtro_con_representante"> -->
<!-- 								<label class="checkbox relative" for="filtro_con_representante">CON REPRESENTANTE</label> -->
<!-- 							</div> -->
<!-- 						</div> -->
						<div class="left clear">
							<button id="btnBusquedaNormal" class="button_1" type="button" >BUSQUEDA</button>
		    					&nbsp;
		    				<button id="btnLimpiar" class="button_1" type="button" >LIMPIAR</button>
						</div>																
    				</section>
    				<br />
    			</div>
    		</article>    			
    	</fieldset>
    	<div id="gridContenedor"></div>	
	</jsp:attribute>
</t:templateUnidadSupervisada>
