<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
	<head>
    	<style>	
			.table-accesorios thead td{
				padding: 10px 0px;
				font-weight: bold;
				background-color: #e9ecef;
			}
			.table-accesorios tbody td{
				padding: 5px;
			}		
			.table-accesorios td,
			.table-accesorios input{
				border: 1px solid rgba(0,0,0,.15);
			}
			.table-accesorios input[type=file]{
				border: 0px !important;
			}
			.table-accesorios .options{
			    display: inline-block;
			 	margin-right: 10px;  
			 	padding-top: 5px;
			}
		</style>
	</head>

    <body>
    
		<div id="formMantSubaccesorioTanqueGlpConsumidorDir">
			<br/>
			<table width="100%" class="table-accesorios" cellspacing="0">
				<thead>
			    	<tr>
			    		<c:if test="${configEquipamiento.flagCombinaciones}">
			    			<td align="center">&nbsp;</td>
			    		</c:if>
				  		<td align="center">MARCA</td>
				  		<td align="center">MODELO</td>
				  		<!--<c:if test="${configEquipamiento.numeroSerieRequerido}">
				  		<td align="center">N&#186; SERIE</td>
				  		</c:if> -->
				  		<c:if test="${configEquipamiento.mesAnioRequerido}">
				  		<td align="center" colspan="2">MES - AÑO DE FABRICACI&Oacute;N</td>
				  		</c:if>
				  		<c:if test="${configEquipamiento.adjuntoRequerido}">
				  		<td align="center">ADJUNTO</td>
				  		</c:if>
				  	</tr>
				</thead>
				<tbody>
				<c:forEach items="${configEquipamiento.accesoriosConfig}" var="accesorioConfig" varStatus="status">
		    	<tr class="rowAccesorio">
		    		<c:if test="${configEquipamiento.flagCombinaciones}">
		    		<td width="200px">
		    			<strong><c:out value="${accesorioConfig.accesorio}"></c:out></strong>
		    		</td>
		    		</c:if>
			  		<td width="180px">			  		
			  			<input type="hidden" name="accesorioIdTanqueAccesorio" class="accesorioIdTanqueAccesorio" data-index="${status.index}" value="${accesorioConfig.accesorioValue.idTanqueAccesorio}" />
			  			<input type="hidden" name="accesorioId" class="accesorioId" data-index="${status.index}" value="${accesorioConfig.idAccesorio}"/>
			  			<input type="hidden" name="accesorioIdDocumentoAdjunto" data-index="${status.index}" class="accesorioIdDocumentoAdjunto" value="${accesorioConfig.accesorioValue.documentoAdjunto.idDocumentoAdjunto}"/>
			  			<input type="hidden" name="accesorioNombreDocumento" data-index="${status.index}" class="accesorioNombreDocumento" value="${accesorioConfig.accesorioValue.documentoAdjunto.nombreDocumento}"/>
			  			<input type="hidden" name="accesorioNombreTemporalDocumento" data-index="${status.index}" class="accesorioNombreTemporalDocumento" value="${accesorioConfig.accesorioValue.documentoAdjunto.nombreTemporalDocumento}"/>
			  		
					    <input 
					    	type="text" 
					    	name="accesorioMarca"
					    	class="accesorioMarca form-control"
					    	maxlength="100"
					    	value="${accesorioConfig.accesorioValue.marca}"/>
			  		</td>
			  		<td width="180px">
					    <input 
					    	type="text" 
					    	name="accesorioModelo"
					    	class="accesorioModelo form-control"
					    	maxlength="100"
					    	value="${accesorioConfig.accesorioValue.modelo}"/>
			  		</td>
			  		<!--<c:if test="${configEquipamiento.numeroSerieRequerido}">
			  		<td width="180px">
			  			<c:if test="${accesorioConfig.numeroSerieRequerido}">
					    <input 
					    	type="text" 
					    	name="accesorioNumeroSerie"
					    	class="accesorioNumeroSerie form-control"
					    	maxlength="100"
					    	value="${accesorioConfig.accesorioValue.numeroSerie}"/>
				    	</c:if>
			  		</td>
			  		</c:if>-->
			  		<c:if test="${configEquipamiento.mesAnioRequerido}">
			  		<td width="180px">
			  			<c:if test="${accesorioConfig.mesAnioRequerido}">
					    <select name="accesorioIdMesFabricacion" class="accesorioIdMesFabricacion form-control">
                           <option value="">--Seleccione--</option>
                           <c:forEach items="${mesFabricacionList}" var="bean">
                               <option value='${bean.idMaestroColumna}' <c:if test="${(accesorioConfig.accesorioValue.idMesFabricacion == bean.idMaestroColumna)}">selected</c:if>>${bean.descripcion}</option>
                           </c:forEach>
                      	</select>
                      	</c:if>
			  		</td>
			  		<td width="100px">
			  			<c:if test="${accesorioConfig.mesAnioRequerido}">
				    	<input 
				    		type="text" 
				    		name="accesorioAnioFabricacion"
				    		class="accesorioAnioFabricacion form-control" 
				    		maxlength=4
				    		value="${accesorioConfig.accesorioValue.anioFabricacion}"/>
			    		</c:if>
			  		</td>
			  		</c:if>
			  		<c:if test="${accesorioConfig.adjuntoRequerido}">
			  		<td width="180px" align="center">
			  			<form class="accesorioFormUploadDocumentoAdjunto" data-index="${status.index}" method="post" enctype="multipart/form-data">
			  				
			  				<div class="accesorioFormUploadDocumentoAdjuntoContainer" data-index="${status.index}" style="height: 23px">
			  				
			  				</div>

				  			<c:if test="${accion != 'eliminar' and empty accesorioConfig.accesorioValue.documentoAdjunto.idDocumentoAdjunto}">
					      		<script>
					      			mantAccesorioTanqueGlpConsumidorDir.agregar_subir_documento('<c:out value="${status.index}"></c:out>');
					      		</script>
					    	</c:if>
					    	
					    	<c:if test="${not empty accesorioConfig.accesorioValue.documentoAdjunto.idDocumentoAdjunto and empty accesorioConfig.accesorioValue.documentoAdjunto.nombreTemporalDocumento}">
					      		<script>
					      			mantAccesorioTanqueGlpConsumidorDir.agregar_descargar_documento('<c:out value="${accion}"></c:out>', '<c:out value="${status.index}"/>', '<c:out value="${accesorioConfig.accesorioValue.documentoAdjunto.idDocumentoAdjunto}"/>', '<c:out value="${accesorioConfig.accesorioValue.documentoAdjunto.nombreDocumento}"/>', '');
					      		</script>
					    	</c:if>
				    	</form>
			  		</td>
			  		</c:if>
			  	</tr>
			  	</c:forEach>
				</tbody>

			</table>

		</div>

    </body>
</html>
