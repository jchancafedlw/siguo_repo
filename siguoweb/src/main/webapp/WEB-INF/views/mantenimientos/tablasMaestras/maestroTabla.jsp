<%-- 
    Document   : maestroTabla
    Created on : 05/12/2013, 12:03:57 PM
    Author     : pmoralesg
--%>
<%@ include file="/common/taglibs.jsp"%>
<t:templateMantenimientos pageTitle="Inicio" scrollPanelTitle="Inicio">
    <jsp:attribute name="headArea">
        <script type="text/javascript"
        src="<c:url value="/javascript/app/mantenimientos/tablasMaestras/maestroTabla.js" />"></script>

    </jsp:attribute>
    <jsp:attribute name="bodyArea">

        <div id="busqueda">
            <fieldset>
                <legend>
                    Búsqueda
                </legend>
                
                <form id="formBusquedaTabla" >
                    <input type="hidden" id="txtTipoBusqueda" 
			value="${filtro.tipoBusqueda}"/> 
                    <table  class="tableCenter"  > <tr><td  >
                                <label>Nombre : </label>
                            </td>         
                            <td >    
                                <input type="text" style="width: 250px" id="txtDescripcionBusqueda" name="descripcion" value="${filtro.descripcion}"  /> 
                               <!-- <input type="text" id="txtDominioBusqueda" name="dominio"  >-->
                            </td>
                            <td><button id="btnBuscarTabla" title="Buscar" type="button" class="btnBusquedaNormal" title="Buscar"></button>
                                <button id="btnRegresar" title="Regresa" type="button" class="btnRegresar" title="Regresar a Menu"  ></button></td>
                        </tr>
                         

                    </table> 
                </form>


                <!-- <button id="btnSalir" type="button" style="width:120px;" class="btnSimple">Cerrar</button>-->

                <div id="botonesDerecha" >

                    <button id="btnNuevo" type="button" style="width:120px;" class="btnNuevo" title="Nueva Tabla"></button>
                </div>
            </fieldset>



            <br>

            <fieldset id="fieldsetBusqueda"  style="display: none;"> <legend>Resultados de la Búsqueda</legend><div id="contenedorGrilla"><div id="gridContenedorTablas"></div> <div id="divContextMenu"></div></div></fieldset>	  


            <div id="dialogMaestroTabla" class="dialog" style="display: none;"
                 >
                <form id="formEditarTabla" >

                    <table  width="100%"  > <tr><td width="30%" >
                                <label>Dominio (*):</label>
                            </td>         
                            <td width="70%">    
                                <input type="text" id="txtDominio" readonly="true" name="dominio"   >
                            </td>

                        </tr>
                        <tr><td width="30%" >
                                <label>Descripción (*) :</label>
                            </td>         
                            <td width="70%"><input type="text" style="width: 250px" id="txtDescripcion" name="descripcion"    />       
                            </td>

                        </tr>


                    </table> 
                    <br/>
                    <div id="botones"> <button id="btnGuardar" type="button" class="btnSimple">Guardar</button> <button id="btnCancelar" type="button" class="btnSimple">Cancelar</button></div>
                    <div id="obligatorio"><fmt:message key="comun.camposObligatorios" /></div>
                
                </form>
            </div>

        </div>
        <div id="dialogConfirmacionRegistro" class="dialog" style="display: none;"
             title="Confirmación">
            <p> <span class="ui-icon ui-icon-alert" id="icon"></span>
                Ud está seguro de registrar estos cambios?
            </p>
            <div id="botones"> 
                <button id="btnConfirmacionSi" type="button"  class="btnSimple"><fmt:message key="comun.confirmacion.afirmativo" /></button>
                <button id="btnConfirmacionNo" type="button"  class="btnSimple"><fmt:message key="comun.confirmacion.negativo" /></button>
            </div>
        </div>


    </jsp:attribute>
</t:templateMantenimientos>