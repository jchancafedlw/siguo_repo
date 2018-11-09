<%-- 
    Document   : busqueda
    Created on : 16/10/2013, 11:20:15 AM
    Author     : ttorres
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Inicio"
	scrollPanelTitle="Mantenimiento de Unidades supervisadas">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src="<c:url value="/javascript/app/mantenimientos/aspersores/busqueda.js" />" charset="utf-8"></script>
	   	<style>
			div.ui-jqgrid.ui-widget.ui-widget-content  {			    
			    margin-left: 15px;
			}	   						   				   																
			#busquedaAvanzadaUnidadSuperisada tr td.celdaNombreLargo {
				padding-right: 18px;
			}																		
			#dialogCrearUnidadSupervisada .treeContainer,#dialogBuscarActividad .treeContainer
			{
				height: 300px;
				width: 800px;
				overflow: auto;
			}
			
			.divAlert {
				  border:1px solid #E5E510;
				  heigth: 35px;
				  width: 200px;
				  background: #F5F6CE;
				 /* padding:3px 3px 3px 3px;*/
				 text-align:center;
				  color:red;
				  font-size:12px;
				  font-weight:bold;
				 }
		</style>	
	</jsp:attribute>
	<jsp:attribute name="bodyArea">				    					
  		<fieldset id="busquedaSimpleUnidadSuperisada" class="busqueda">
			<legend>Opciones</legend>
			<div>  			
	    		<table class="centerTable">
	    			<tr class="horizontalTableSpacer"></tr>
	    			<tr>
	    			<td>
    					<button id="btnBusquedaNormal" class="btnBusquedaNormal" type="button" style="width: 130px;">Buscar</button>
	                    <button id="btnMostrarDlgBusqAvanzada" class="btnBusquedaNormal" type="button" style="width: 130px;">Nuevo</button>
    				</td>
	    			</tr>
	    			<tr class="horizontalTableSpacer"></tr>
	    		</table>	
    		</div>
		</fieldset>				
		<table id="gridUnidadesSupervisadas"></table>
		<ul id='contextMenuUnidadesSupervisadas'>
			<li><a id='linkVerUnidadSupervisada' data-icon='ui-icon-search' title='Detalle'>Detalle</a></li>
			<li><a id='linkEditarUnidadSupervisada' data-icon='ui-icon-pencil' title='Editar'>Editar</a></li>
		</ul>			                     
		<div id="dlgBusquedaAvanzada" title="Nuevo Aspersor">
			<fieldset id="busquedaAvanzadaUnidadSuperisada"
				style="padding-left: 10px; padding-right: 10px;">  
				<div>
			    	<table class="centerTable">
			    		
			    		
			    		<tr style="font-weight: bold; color: #002C53; height: 40px;">
			    		
			    			<td colspan="6">
			    				<label class="tituloSeparador">Ubicaci&oacute;n y Cantidad Aspersores</label>	
			    				<hr />		    				
			    			</td>
			    			
			    		</tr>
						<tr>
							<td><label>Plataforma de Envasado :</label></td>
							<td>
								<input id="rdPlataformaEnvasado1" type="radio" name="plataformaEnvasado1" value="SI"/>
								<label for="rdPlataformaEnvasado1" class="radio">SI</label>
							</td>
							<td>
								<input id="rdPlataformaEnvasado2" type="radio" name="plataformaEnvasado2" value="NO"/>
								<label for="rdPlataformaEnvasado2" class="radio">NO</label>
							</td>
						</tr>
						<tr>
							<td><label>Zona de Carga :</label></td>
							<td>
								<input id="rdZonaCarga1" type="radio" name="zonaCarga1" value="SI"/>
								<label for="rdzonaCarga1" class="radio">SI</label>
							</td>
							<td>
								<input id="zonaCarga2" type="radio" name="zonaCarga2" value="NO"/>
								<label for="zonaCarga2" class="radio">NO</label>
							</td>
						</tr>
						<tr>
							<td><label>Zona de Descarga :</label></td>
							<td>
								<input id="rdzonaDescarga1" type="radio" name="zonaDescarga" value="SI" checked="checked"/>
								<label for="rdzonaDescarga1" class="radio">SI</label>
							</td>
							<td>
								<input id="rdzonaDescarga2" type="radio" name="zonaDescarga" value="NO"/>
								<label for="rdzonaDescarga2" class="radio">NO</label>
							</td>
						</tr>	
						<tr class="horizontalTableSpacer"></tr>			    		
					</table>
					<table class="centerTable">	
						<tr>
							<td>
								<button id="btnBusquedaAvanzadaFind" class="btnBusquedaNormal" type="button" style="width: 130px;">Guardar</button>
								<button id="btnBusquedaAvanzadaLimpiar" class="btnLimpiar" type="button" style="width: 130px;">Limpiar</button>
								<button id="btnBusquedaRegresar" class="btnSimple" type="button" style="width: 130px;">Cancelar</button>
							</td>
						</tr>
						<tr class="horizontalTableSpacer"></tr>
					</table>
				</div>
			</fieldset>			
		</div> 
		<div id="createContainer"></div>
	</jsp:attribute>
</t:templateMantenimientos>


