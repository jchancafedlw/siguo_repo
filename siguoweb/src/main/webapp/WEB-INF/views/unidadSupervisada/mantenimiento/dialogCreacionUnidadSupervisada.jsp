<%-- 
    Document   : mantenimiento
    Created on : 30/10/2013, 12:52:12 PM
    Author     : eortizg
--%>
<%@ include file="/common/taglibs.jsp"%>
<script type="text/javascript" src="/siguoweb/javascript/app/unidadSupervisada/mantenimiento/dialogCreacionUnidadSupervisada.js" charset="utf-8"></script>
<div style="display: none;" id="dialogCrearUnidadSupervisada" title="Crear Unidad Operativa" class="dialog-title">

   <form id="formRegistroUnidad" style="display: flex; flex-direction: column; gap: 20px;">
        <div style="display: flex; align-items: center; gap: 50px;">
            <label for="codigoOsinergmin">Código Osinergmin:</label>
            <input 
                type="text" 
                id="codigoOsinergmin" 
                name="codigoOsinergmin" 
                required 
                class="form-control"
                style="width: 150px;"
                inputmode="numeric"
                pattern="[0-9]*"
                title="Solo se permiten números"
            />
		    </div>
		<div style="display: flex; justify-content: center; align-items: center; gap: 10px;">
		    <button type="submit" class="btn btn-primary">Registrar</button>
	    </div>

    </form>
<!-- 	<fieldset> -->
<!-- 		<legend>Seleccione una actividad : &nbsp;</legend> -->
<!-- 		<div class="treeContainer">		 -->
<!-- 			<div id="cus_treeActividad"> -->
<!-- 		    	<ul style="display: none;"> -->
<%-- 		        	${arbolActividades} --%>
<!-- 		       	</ul> -->
<!-- 		    </div> -->
<!-- 	    </div> -->
<!-- 	</fieldset>		 -->
<!-- 	<!-- Definition of context menu --> 
<!-- 	<ul id="myMenu" class="contextMenu ui-helper-hidden"> -->
<!-- 	    <li class="nuevaUnidadSupervisada"><a href="#nuevaUnidadSupervisada">Nueva Unidad Supervisada</a></li> -->
<!-- 	    <li class="edit"><a href="#edit">Edit</a></li> -->
<!-- 	    <li class="cut"><a href="#cut">Cut</a></li> -->
<!-- 	    <li class="copy"><a href="#copy">Copy</a></li> -->
<!-- 	    <li class="paste"><a href="#paste">Paste</a></li> -->
<!-- 	    <li class="ui-state-disabled"><a href="#delete">Delete</a></li> -->
<!-- 	    <li>---</li> -->
<!-- 	    <li class="quit"><a href="#quit">Quit</a></li> -->
<!-- 	    <li><a href="#save"><span class="ui-icon ui-icon-disk"></span>Save</a></li> -->
<!-- 	</ul>		 -->
<!-- 	<div id="dialogConfirmacionCreacion" title="Confirmación" style="display: none;" class="dialog">					 -->
<!-- 	    <p>  -->
<!-- 	    	<span class="ui-icon ui-icon-alert" id="icon"></span> -->
<!-- 			<label id="mensaje"></label> -->
<!-- 		</p> -->
<!-- 		<div class="botones"> -->
<%-- 			<button id="btnConfirmacionSi" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button> --%>
<%--            	<button id="btnConfirmacionNo" type="button" class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button> --%>
<!--         </div>         -->
<!-- 	</div> -->
</div>		

	
		