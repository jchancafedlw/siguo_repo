<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <head>
   		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/popper.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/osinergmin/third-party/bootstrap/bootstrap.min.js"></script>
		<script type="text/javascript" src="/siguoweb/javascript/app/mantenimientos/tanqueGlpConsumidorDir/accesorioTanqueGlpConsumidorDir.js" charset="utf-8"></script>
		<link rel="stylesheet" type="text/css" href="/siguoweb/stylesheets/osinergmin/v1/bootstrap/bootstrap.min.css"  />
		
		<style type="text/css">
			#contextMenuAccesorioTanqueGlpConsumidorDir .pui-menuitem-active{
				color: white !important;
			}
			.equipamientoPadre{
				color: red !important;
			}
			#gridAccesoriosTanqueGlpConsumidorDir .ui-state-hover .equipamientoPadre{
				color: white !important;
			} 
		</style>
    </head>
    <body>
		<div id="formAccesorioTanqueGlpConsumidorDir">
			<div class="container-fluid">
			  
				<br/>
				<div class="row">
					<div class="col-12">
						<input type="hidden" id="accesorioIdTanqueGlpConsumidorDir" name="accesorioIdTanqueGlpConsumidorDir" value="${tanqueDTO.idTanqueGlpConsumidorDir}">
					</div>
				</div>
	
			  	<div class="row">
				    <div class="col-3">
					    <strong>N&#176; TANQUE</strong><br/>
					    <c:out value="${tanqueDTO.numero}"></c:out>
				    </div>
				    <!-- <div class="col-3">
					    <strong>N&#176; SERIE</strong><br/>
					    <c:out value="${tanqueDTO.numeroSerie}"></c:out>
				    </div> -->
				    <div class="col-3">
					    <strong>CAPACIDAD DEL TANQUE</strong><br/>
					    <c:out value="${tanqueDTO.capacidadTanque}"></c:out>
				    </div>
				    <div class="col-3">
					    <strong>ESTADO</strong><br/>
					    <c:out value="${tanqueDTO.estadoTanque}"></c:out>
				    </div>
			  	</div>
			  
			  	<br/><br/>
			  
			  	<div class="row">
					<div class="col-sm-4">
						  <div class="form-group">
						    <label for="servicioIdTipoEquipamiento"><strong>Servicio:</strong></label>
						    <select id="servicioIdTipoEquipamiento" name="servicioIdTipoEquipamiento" class="form-control">
		                       <option value="">--Seleccione--</option>
		                	       <c:forEach items="${accesorioList}" var="bean">
		                           <option value='${bean.idMaestroColumna}' data-codigoColumna="${bean.codigo}">${bean.descripcion}</option>
		                       </c:forEach>
		                  	</select>
						  </div>
					    </div>
				    <div class="col-5">
					  <div class="form-group">
					    <label for="accesorioIdEquipamiento">Accesorio:</label>
					    <select id="accesorioIdEquipamiento" name="accesorioIdEquipamiento" class="form-control">
	                       <option value="">--Seleccione--</option>
	                	       <c:forEach items="${equipamientoList}" var="bean">
	                           <option value='${bean.idMaestroColumna}' data-codigoColumna="${bean.codigo}">${bean.descripcion}</option>
	                       </c:forEach>
	                  	</select>
					  </div>
				    </div>
				    <div class="col-6">
				    	<label>&nbsp;</label>
				    	<div class="form-group">
				  			<input 
					  			type="button" 
					  			id="btnNuevoAccesorioTanqueGlpConsumidorDir" 
					  			class="btn_a btn_small" 
					  			title="Nuevo"
					  			value="Nuevo"
					  			style="display: none;"/>
			  			</div>
				    </div>
		      	</div>
	
			</div>
			
			<div style="width: 610px;margin-left:1%;margin-top: 5px">
			
			  	<table id='gridContenedorAccesoriosTanqueGlpConsumidorDir' style="width:100%;"></table>
			  	
				<div id="divContextMenuAccesorioTanqueGlpConsumidorDir"></div>
				
				<div id="divTagEnlacesTanqueGlpConsumidorDir" style="display:none;">
					<div id="divLinkTagEditarAccesorioTanqueGlpConsumidorDir">
						<span class="pui-menuitem-icon ui-icon ui-icon-pencil"></span>
			            <seg:enlaceTag id="linkEditarAccesorioTanqueGlpConsumidorDir" code="MO" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Editar Accesorio</span>
			       	</div>
			       	<div id="divLinkTagEliminarAccesorioTanqueGlpConsumidorDir">
			       		<span class="pui-menuitem-icon ui-icon ui-icon-trash"></span>
			            <seg:enlaceTag id="linkEliminarAccesorioTanqueGlpConsumidorDir" code="EL" enlace="" value="" onclick="" styleClass="a-ipt"></seg:enlaceTag>
			            <span>Eliminar Accesorio</span>
					</div>
				</div>
				
			</div>
	
		  	<div class="row" style="margin-left: 0px; margin-right: 0px; margin-top: 30px; text-align: center;">
			  	<div class="col-12">
			  		<input 
			  			type="button" 
			  			id="btnCerrarAccesorioTanqueGlpConsumidorDir"
			  			class="btn_a btn_small" 
			  			title="Cerrar"
			  			value="Cerrar">		
			  	</div> 
		  	</div>
		</div>

    </body>
    <script>
    document.getElementById('servicioIdTipoEquipamiento').addEventListener('change', function() {

        const servicioSeleccionado = this.options[this.selectedIndex].getAttribute('data-codigoColumna');
        
        console.log(servicioSeleccionado);
        const comboAccesorio = document.getElementById('accesorioIdEquipamiento');
        comboAccesorio.value = '';

        const opcionesAccesorios = comboAccesorio.querySelectorAll('option');
    	$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").hide();

        opcionesAccesorios.forEach(option => {
          option.style.display = 'none'; 
        });
        if (servicioSeleccionado === 'ACCESGLPCD-01') {
          comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-01"]').style.display = 'block';
          comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-02"]').style.display = 'block';
          comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-03"]').style.display = 'block';
        } else if (servicioSeleccionado === 'ACCESGLPCD-02') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-08"]').style.display = 'block';
        } else if (servicioSeleccionado === 'ACCESGLPCD-03') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-10"]').style.display = 'block';
        } else if (servicioSeleccionado === 'ACCESGLPCD-04') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-06"]').style.display = 'block';
            comboAccesorio.value = comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-06"]').value;
        	$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").show();
        } else if (servicioSeleccionado === 'ACCESGLPCD-05') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-05"]').style.display = 'block';
            comboAccesorio.value = comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-05"]').value;
        	$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").show();
        } else if (servicioSeleccionado === 'ACCESGLPCD-06') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-07"]').style.display = 'block';
            comboAccesorio.value = comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-07"]').value;
        	$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").show();
        } else if (servicioSeleccionado === 'ACCESGLPCD-07') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-04"]').style.display = 'block';
            comboAccesorio.value = comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPCD-04"]').value;
        	$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").show();
            //gasocentros
        } else if (servicioSeleccionado === 'ACCESGLPGC-01') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-01"]').style.display = 'block';
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-02"]').style.display = 'block';
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-03"]').style.display = 'block';
        } else if (servicioSeleccionado === 'ACCESGLPGC-02') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-09"]').style.display = 'block';
        } else if (servicioSeleccionado === 'ACCESGLPGC-03') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-08"]').style.display = 'block';
            comboAccesorio.value = comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-08"]').value;
        	$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").show();
        } else if (servicioSeleccionado === 'ACCESGLPGC-04') { 
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-05"]').style.display = 'block';
            comboAccesorio.value = comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-05"]').value;
        	$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").show();
        } else if (servicioSeleccionado === 'ACCESGLPGC-05') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-06"]').style.display = 'block';
            comboAccesorio.value = comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-06"]').value;
        	$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").show();
        } else if (servicioSeleccionado === 'ACCESGLPGC-06') {
            comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-07"]').style.display = 'block';
            comboAccesorio.value = comboAccesorio.querySelector('option[data-codigocolumna="EQUIPTAGLPGC-07"]').value;
        	$form.find("#btnNuevoAccesorioTanqueGlpConsumidorDir").show();
        }
        
        // Reiniciar el valor seleccionado del combo accesorio
       // comboAccesorio.value = ""; // Dejar la primera opción visible seleccionada
      });
    </script>
</html>
