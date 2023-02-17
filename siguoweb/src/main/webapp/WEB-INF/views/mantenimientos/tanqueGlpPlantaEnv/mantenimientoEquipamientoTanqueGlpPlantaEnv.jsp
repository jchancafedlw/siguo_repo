<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
    <body>
		<div id="formMantAccesorioTanqueGlpPlantaEnv">
			<div class="container-fluid">
			  
				<br/>
				<div class="row">
					<div class="col-12">
						<input type="hidden" id="accion" name="accion" value="${accion}">
						<input type="hidden" id="accesorioIdTanqueEquipamiento" name="accesorioIdTanqueEquipamiento" value="${configEquipamiento.equipamientoValue.idTanqueEquipamiento}">
						<input type="hidden" id="tipoEquipamiento" name="tipoEquipamiento" value="${configEquipamiento.tipoEquipamiento}">
						<input type="hidden" id="codigoEquipamiento" name="codigoEquipamiento" value="${configEquipamiento.codigoTipoEquipamiento}">
					</div>
				</div>
	
			  	<div class="row">
				    <div class="col-4">
					  <div class="form-group">
				  		<label for="accesorioIdTanqueEquipamiento">
				  		<c:if test="${configEquipamiento.flagCombinaciones}">
				  			Servicio
				  		</c:if>
				  		<c:if test="${not configEquipamiento.flagCombinaciones}">
				  			Accesorio
				  		</c:if>	
				  		</label>
					    <select id="idTipoEquipamiento" name="idTipoEquipamiento" class="form-control" disabled="disabled">
                	       <c:forEach items="${tipoEquipamientoList}" var="bean">
	                           <option value='${bean.idMaestroColumna}' data-codigoColumna="${bean.codigo}" <c:if test="${configEquipamiento.idTipoEquipamiento eq bean.idMaestroColumna}">selected</c:if>>${bean.descripcion}</option>
	                       </c:forEach> 
	                  	</select>
					  </div>
				    </div>

				    <c:if test="${configEquipamiento.flagCombinaciones}">
				    <div class="col-8">
				  		<label for="accesorioCombinacionValvula">Combinaci&oacute;n de v&aacute;lvulas</label>
					    <select id="accesorioCombinacionValvula" name="accesorioCombinacionValvula" class="form-control" <c:if test="${accion == 'modificar'}">disabled</c:if>>
					       <option value="">-- Seleccione --</option>
                	       <c:forEach items="${configEquipamiento.combinaciones}" var="bean">
	                           <option value='${bean.key}' <c:if test="${configEquipamiento.equipamientoValue.combinacionValvula eq bean.key}">selected</c:if>>${bean.value.LABEL}</option>
	                       </c:forEach> 
	                  	</select>
				    </div>
				    </c:if>

			  	</div>

		      	<div id="formMantSubaccesoriosTanqueGlpPlantaEnv" style="min-height: 170px">
		      	
		      	</div>
		      	
		      		<script>
		      		mantAccesorioTanqueGlpPlantaEnv.load_subaccesorios(<c:out value="${configEquipamiento.idTipoEquipamiento}"></c:out>, '<c:out value="${configEquipamiento.equipamientoValue.combinacionValvula}"></c:out>');
		      		</script>

			</div>
			
			<br/>
			<div class="container-fluid" style="color: red;">
				* Las im&aacute;genes de los accesorios deben mostrar, de modo legible, la informaci&oacute;n grabada en el accesorio (marca, modelo y/o fecha de fabricaci&oacute;n); seg&uacute;n corresponda.
			</div>
			
		  	<div class="row" style="margin-left: 0px; margin-right: 0px; margin-top: 30px; margin-bottom: 15px; text-align: center;">
			  	<div class="col-12">
			  		<c:if test="${accion == 'insertar' || accion == 'modificar'}">
			  		<input 
			  			type="button" 
			  			id="btnGuardarAccesorioTanqueGlpPlantaEnv"
			  			class="btn_a btn_small" 
			  			title="Guardar"
			  			value="Guardar">
			  		&nbsp;&nbsp;
			  		</c:if>
			  		<c:if test="${accion == 'eliminar'}">
			  		<input 
			  			type="button" 
			  			id="btnEliminarAccesorioTanqueGlpPlantaEnv"
			  			class="btn_a btn_small btn-danger" 
			  			title="Eliminar"
			  			value="Eliminar">
			  		&nbsp;&nbsp;
			  		</c:if>
			  		<input 
			  			type="button" 
			  			id="btnCerrarDialogAccesorioTanqueGlpPlantaEnv"
			  			class="btn_a btn_small" 
			  			title="Cerrar"
			  			value="Cerrar">		
			  	</div> 
		  	</div>
		</div>

    </body>
</html>
