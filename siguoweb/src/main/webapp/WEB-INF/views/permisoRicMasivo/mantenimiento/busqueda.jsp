<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Inicio"
	scrollPanelTitle="Mantenimiento de permisos brindados al EVP">
	<jsp:attribute name="headArea">
		<script type="text/javascript" src="/siguoweb/javascript/app/permisoRicMasivo/mantenimiento/busqueda.js" charset="utf-8"></script>
	   	<style>
			div.ui-jqgrid.ui-widget.ui-widget-content  {	
			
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
				 text-align:center;
				  color:red;
				  font-size:12px;
				  font-weight:bold;
				 }
		</style>	
	</jsp:attribute>
	<jsp:attribute name="bodyArea">				    					
  		<fieldset id="busquedaSimpleUnidadSuperisada" class="busqueda">
			<legend>Mantenimiento de permisos brindados al EVP</legend>
			<div>                       
	    		<table class="centerTable">
	
	    			<tr>
	    				<td >
							<label>Unidad supervisada: </label>
						</td>	    			
						<td colspan="5" class="celdaNombreLargo">
	    					<input id="txtRazonSocial" type="text" style="width: 715px;" maxlength="200"/>
	    					<input type="hidden" id="txtRazonSocial-shadow" name="txtRazonSocial-shadow" />
							<input type="hidden" id="hidIdUnidadSupervisada" name="hidIdUnidadSupervisada" />
	    				</td>
	    			</tr>
	    			
	    			<tr>
	    				<td>
							<label>Estado: </label>
						</td>	    			
						<td colspan="5" class="celdaNombreLargo">
	    					<select id="cmbEstado" style="width: 149px;">
								<option value="">--Seleccione--</option>
								<option value="1">VIGENTE</option>
								<option value="0">NO VIGENTE</option>
							</select>	
	    				</td>
	    			</tr>
	    			
	    		</table>
	    		<table class="centerTable" cellspacing="5">
	    			<tr class="horizontalTableSpacer"></tr>
	    			<tr>
		    			<td>
	    					<button id="btnBusquedaNormal" class="btn_small  btnSimple" type="button" >Buscar</button>
	    				</td>
	    				<td>	
							<button id="btnLimpiar" class="btn_small  btnSimple" type="button">Limpiar</button>
						</td>
						<td>
							<button id="btnNuevo" class="btn_small  btnSimple" type="button">Nuevo</button>
						</td>
		                 <td>&nbsp;</td>
	    			</tr>
	    			<tr class="horizontalTableSpacer"></tr>
	    		</table>	
    		</div>
		</fieldset>	
				
		<div style="margin: 10px 17px;overflow-y: auto;">		
			<div id="gridContenedorPermisoGridMasivo" style="width:1309px;margin: 0 auto;"></div>
			<div id="divContextMenuUnidadSupervisada"></div>
		</div>
		
		<div id="createContainer"></div>
		<div id="dialogExportarExcel" class="dialog" style="display:none;"></div>
		<div id="dialogJustificacionPermiso" class="dialog" style="display:none;"></div>
		<div id="dialogNuevoPermisoEvp" class="dialog" style="display:none;"></div>
	</jsp:attribute>
</t:templateMantenimientos>
