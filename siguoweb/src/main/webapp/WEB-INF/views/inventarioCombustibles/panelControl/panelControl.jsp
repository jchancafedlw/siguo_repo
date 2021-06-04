<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ include file="/WEB-INF/views/common/include.jsp"%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8 ; X-Content-Type-Options=nosniff"/>
        <meta name="viewport" content="width=device-width, initial-scale=1, user-scalable=no"/>        
        <meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1"/>
        <meta http-equiv="Expires" content="-1"/>
        <meta http-equiv="Last-Modified" content="-1"/>
        <meta http-equiv="Cache-Control" content="no-cache, mustrevalidate"/>
        <meta http-equiv="Pragma" content="no-cache"/>
        <link rel="icon" href="/siguoweb/images/osinerg.ico"/>
        <title>SIGUO | Panel de Control de Inventario de Combustibles</title>
        <%@ include file="/WEB-INF/views/common/staticResources.jsp"%>

        <style>
            body { position:inherit; }
            label, input {display:inline;}
            fieldset { padding:0; border:0; margin-top:25px; }
            h1 { font-size: 1.2em; margin: .6em 0; }
            .ui-dialog .ui-state-error { padding: .3em; }
            .ui-autocomplete-loading { background: white url('${contextPath}/images/progress_circular_small.gif') right center no-repeat; }
            .ui-autocomplete {max-height: 250px; overflow-y: auto; overflow-x: hidden; }
            .ui-jqgrid tr.jqgrow td { white-space: normal !important; height:auto; vertical-align:text-top; padding-top:2px; }
            .ui-jqgrid .ui-jqgrid-htable th div { height:auto; overflow:hidden; padding-right:4px; padding-top:2px; position:relative; vertical-align:text-top; white-space:normal !important; }
            .ui-widget { font-family: inherit; font-size: inherit; }
            .ui-widget-content { color: inherit !important; }
            .ui-widget input, .ui-widget textarea, .ui-widget select, .ui-widget input[type="button"] { font-family: Calibri; font-size: 12px !important; }
            .ui-jqgrid input, .ui-jqgrid textarea, .ui-jqgrid select, .ui-jqgrid input[type="button"] { font-size: 12px !important; }
            .ui-jqgrid .ui-pg-selbox { margin: 0 !important; padding: 0 !important; width: auto !important; }
            .informativo{width: 15px !important;border: 1px;border-radius: 10px 10px 10px 10px;border-color: #000000;border-style: solid;background: #fbec88!important;height: 15px;background-color: white;text-align: center;font-weight: bold;cursor: pointer;}
            .ui-tabs .ui-tabs-nav li.ui-tabs-active {background: #082A48 !important;}
        </style>

    <input type="hidden" id="contextPath" value="${contextPath}" />
    <input type="hidden" id="codigoSi" value="${Constantes.VALOR_SI}" />
    <input type="hidden" id="codigoNo" value="${Constantes.VALOR_NO}" />
    <input type="hidden" id="codigoEstadoActivo" value="${Constantes.ESTADO_ACTIVO}" />
    <input type="hidden" id="codigoEstadoInactivo" value="${Constantes.ESTADO_INACTIVO}" />
    <input type="hidden" id="nombreEstadoActivo" value="${Constantes.NOMBRE_ESTADO_ACTIVO}" />
    <input type="hidden" id="nombreEstadoInactivo" value="${Constantes.NOMBRE_ESTADO_INACTIVO}" />
    <input type="hidden" id="codigoTipoNivelExistenciaCombustiblePorDepartamento" value="${Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO}" />
    <input type="hidden" id="codigoTipoNivelExistenciaCombustiblePorProvincia" value="${Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA}" />
    <input type="hidden" id="codigoTipoNivelExistenciaCombustiblePorDistrito" value="${Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO}" />
    <input type="hidden" id="codigoTipoNivelExistenciaCombustiblePorZonaGeografica" value="${Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA}" />
    <input type="hidden" id="codigoTipoNivelExistenciaCombustiblePorEvp" value="${Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP}" />
    <input type="hidden" id="codigoTipoNivelExistenciaCombustiblePorCompartimiento" value="${Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO}" />
    <input type="hidden" id="codigoRiesgoNivelExistenciaCombustibleAlto" value="${Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO}" />
    <input type="hidden" id="codigoRiesgoNivelExistenciaCombustibleMedio" value="${Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO}" />
    <input type="hidden" id="codigoRiesgoNivelExistenciaCombustibleBajo" value="${Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO}" />
    <input type="hidden" id="codigoNivelExistenciaCombustibleAdecuado" value="${Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO}" />
    <input type="hidden" id="codigoTipoUmbralAlertasNivelExistenciaCombustibleNumero" value="${Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO}" />
    <input type="hidden" id="codigoTipoUmbralAlertasNivelExistenciaCombustiblePorcentaje" value="${Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE}" />
    <input type="hidden" id="idNivelExistenciaCombustible" />
    <input type="hidden" id="idEntidad" />
    <input type="hidden" id="nombreEntidad-shadow" />
    <input type="hidden" id="idProducto-configuracionConsulta" />
    <input type="hidden" id="nombreProducto-shadow-configuracionConsulta" />
    <input type="hidden" id="nombreEntidad-shadow" />
    <input type="hidden" id="nombreProvincia" />
    <input type="hidden" id="nombreDistrito" />
    <input type="hidden" id="idZonaGeografica" />
    <input type="hidden" id="nombreZonaGeografica-shadow" />
    <input type="hidden" id="idProducto" />
    <input type="hidden" id="nombreProducto-shadow" />
    <input type="hidden" id="idUnidadSupervisada" />
    <input type="hidden" id="idUnidadSupervisada-consulta" />
    <input type="hidden" id="idProducto-consulta" />
    <input type="hidden" id="nombreProducto-shadow-consulta" />
    <input type="hidden" id="colorProducto-consulta" />
    <input type="hidden" id="idRiesgoNivelExistencia-riesgoAlto" />
    <input type="hidden" id="idRiesgoNivelExistencia-riesgoMedio" />
    <input type="hidden" id="idRiesgoNivelExistencia-riesgoBajo" />
    <input type="hidden" id="idAlertaNivelExistencia-riesgoAlto" />
    <input type="hidden" id="idAlertaNivelExistencia-riesgoMedio" />
    <input type="hidden" id="idAlertaNivelExistencia-riesgoBajo" />
    <script type="text/javascript" src="/siguoweb/javascript/osinergmin/loader.js"></script>
    <script type="text/javascript" src="/siguoweb/javascript/app/inventarioCombustibles/panelControl/panelControl.js"></script>
</head>

<body>
    <div id="overlay_loading" style="display:none;">
        <div class="fancytree-loading"><span class="fancytree-expander"></span></div>
    </div>
    <jsp:include page ="/WEB-INF/templates/osinergmin/header.jspf"/>
    <div id="notify"></div>
    <div style="margin: 20px;">
        <h class="superTitle">PANEL DE CONTROL DE INVENTARIO DE COMBUSTIBLES</h>
        <div class="littleHeight"></div>
        <div class="littleHeight"></div>
        <div class="pui-panel ui-widget-content">
            <div id="configuracionNivelesExistencia" class="panelMensaje">
                <h3>CONFIGURACI&Oacute;N DE NIVELES DE EXISTENCIA</h3>
                <form id="configuracion" method="post">
                    <table class="buttons">
                        <tr>
                            <td>
                                <input type="button" id="nuevo-configuracion-boton" class="btn_a btn_small" value="Nuevo" />
                            </td>
                        </tr>
                        <tr class="littleHeight" />
                    </table>
                    <div id="nivelesExistencia-grid-div" class="allWidthPossible">
                        <table id="nivelesExistencia-grid"></table>
                        <div id="nivelesExistencia-pager"></div>
                    </div>
                    <!-- Popup de Niveles de existencia -->                        
                    <div id="mantenimientoNivelExistencia-dialog-form" title='Nueva configuraci&oacute;n de niveles de existencia'>
                        <div id="mantenimientoNivelExistencia-data">
                            <table class="form-table allWidthPossible">
                                <tr>
                                    <td colspan="2">
                                        <label style="margin-left: -10px;"><b>Configuraci&oacute;n general</b></label>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <label for="idTipoNivelExistenciaCombustibleMaestro">Tipo de alerta (*):</label>
                                    </td>
                                    <td>
                                        <select id="idTipoNivelExistenciaCombustibleMaestro" class="select-width" onchange="eliminarValidacion(this)">
                                            <option value="">--Seleccione--</option>
                                        </select>
                                    </td>
                                </tr>
                                <tr id="departamento-tr" style="display: none;">
                                    <td>
                                        <label for="idDepartamento">Departamento (*):</label>
                                    </td>
                                    <td>
                                        <select id="idDepartamento" class="long-select-width" onchange="eliminarValidacion(this)">
                                            <option value="">--Seleccione--</option>
                                        </select>
                                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                        <input type="checkbox" id="aplicaParaTodosDepartamentos-chk" name="aplicaParaTodosDepartamentos-chk" style="display: inline;" />
                                        <label id="aplicaParaTodosDepartamentos-label">Configuraci&oacute;n aplica para todos los departamentos</label>
                                    </td>
                                </tr>
                                <tr id="provincia-tr" style="display: none;">
                                    <td>
                                        <label for="idProvincia">Provincia (*):</label>
                                    </td>
                                    <td>
                                        <select id="idProvincia" class="long-select-width" onchange="eliminarValidacion(this)">
                                            <option value="">--Seleccione--</option>
                                        </select>
                                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                        <input type="checkbox" id="aplicaParaTodasProvincias-chk" name="aplicaParaTodasProvincias-chk" style="display: inline;" />
                                        <label id="aplicaParaTodasProvincias-label">Configuraci&oacute;n aplica para todas las provincias</label>
                                    </td>
                                </tr>
                                <tr id="distrito-tr" style="display: none;">
                                    <td>
                                        <label for="idDistrito">Distrito (*):</label>
                                    </td>
                                    <td>
                                        <select id="idDistrito" class="long-select-width" onchange="eliminarValidacion(this)">
                                            <option value="">--Seleccione--</option>
                                        </select>
                                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                        <input type="checkbox" id="aplicaParaTodosDistritos-chk" name="aplicaParaTodosDistritos-chk" style="display: inline;" />
                                        <label id="aplicaParaTodosDistritos-label">Configuraci&oacute;n aplica para todos los distritos</label>
                                    </td>
                                </tr>
                                <tr id="zonaGeografica-tr" style="display: none;">
                                    <td>
                                        <label for="nombreZonaGeografica">Zona geogr&aacute;fica (*):</label>
                                    </td>
                                    <td>
                                        <input type="text" id="nombreZonaGeografica" class="very-long-input-width" onchange="cambiarIdZonaGeografica()" onchange="eliminarValidacion(this)"/>
                                    </td>
                                </tr>
                                <tr id="zonaGeografica-tr2" style="display: none;">
                                    <td>
                                        <label for="ubigeosZonaGeografica-grid">Ubigeos (*):</label>
                                    </td>
                                    <td colspan="3">
                                        <table id="ubigeosZonaGeografica-grid"></table>
                                    </td>
                                </tr>
                                <tr id="unidadSupervisada-tr" style="display: none;">
                                    <td>
                                        <label for="codigoOsinergminUnidadSupervisada">C&oacute;digo Osinergmin del EVP (*):</label>
                                    </td>
                                    <td>
                                        <input type="text" id="codigoOsinergminUnidadSupervisada" class="short-input-width"  onchange="cargarDatosUnidadSupervisadaConfiguracion(this.value);eliminarValidacion(this)"/>
                                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                        <input type="checkbox" id="aplicaParaTodasUnidadesSupervisadas-chk" name="aplicaParaTodasUnidadesSupervisadas-chk" style="display: inline;" />
                                        <label id="aplicaParaTodasUnidadesSupervisadas-label">Configuraci&oacute;n aplica para todas las EVPs</label>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <label for="nombreProducto">Producto (*):</label>
                                    </td>
                                    <td>
                                        <input type="text" id="nombreProducto" class="input-width" onchange="borrarCompartimientosCargadosConfiguracion(this.value);eliminarValidacion(this)"/>
                                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                        <input type="checkbox" id="aplicaParaTodosProductos-chk" name="aplicaParaTodosProductos-chk" style="display: inline;" />
                                        Configuraci&oacute;n aplica para todos los productos
                                    </td>
                                </tr>
                                <tr id="compartimiento-tr" style="display: none;">
                                    <td>
                                        <label for="idCompartimiento">Componente de almacenamiento (*):</label>
                                    </td>
                                    <td>
                                        <select id="idCompartimiento" class="very-long-select-width" onchange="eliminarValidacion(this)">
                                            <option value="">--Seleccione--</option>
                                        </select>
                                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                        <input type="checkbox" id="aplicaParaTodosCompartimientos-chk" name="aplicaParaTodosCompartimientos-chk" style="display: inline;" />
                                        Configuraci&oacute;n aplica para todos los componentes
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <label for="idTipoUmbralAlertasNivelExistenciaCombustibleMaestro">Tipo de l&iacute;mites (*):</label>
                                    </td>
                                    <td>
                                        <select id="idTipoUmbralAlertasNivelExistenciaCombustibleMaestro" class="select-width" onchange="eliminarValidacion(this)">
                                            <option value="">--Seleccione--</option>
                                        </select>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <label for="estadoNivelExistenciaCombustible">Estado (*):</label>
                                    </td>
                                    <td>
                                        <select id="estadoNivelExistenciaCombustible" class="select-width" onchange="eliminarValidacion(this)">
                                            <option value="">--Seleccione--</option>
                                            <option value="${Constantes.ESTADO_ACTIVO}">Activo</option>
                                            <option value="${Constantes.ESTADO_INACTIVO}">Inactivo</option>
                                        </select>
                                    </td>
                                </tr>
                                <tr class="littleHeight" />
                                <tr>
                                    <td colspan="2">
                                        <label style="margin-left: -10px;"><b>Configuraci&oacute;n de env&iacute;o de correos electr&oacute;nicos</b></label>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="2">
                                        <div id="tabsRiesgos" style="margin-left: -10px; margin-right: 10px;">
                                            <ul>
                                                <li><a href="#riesgoAlto-tab" id="riesgoAltoTab">Riesgo alto</a></li>
                                                <li><a href="#riesgoMedio-tab">Riesgo medio</a></li>
                                                <li><a href="#riesgoBajo-tab">Riesgo bajo</a></li>
                                            </ul>

                                            <!-- Tab de datos de Riesgo Alto -->
                                            <div id="riesgoAlto-tab">
                                                <table class="form-table allWidthPossible">
                                                    <tr>
                                                        <td colspan="4">
                                                            Env&iacute;o activo de correos electr&oacute;nicos (*)
                                                            &nbsp;&nbsp;
                                                            <input type="checkbox" id="envioActivoEmails-riesgoAlto-chk" name="envioActivoEmails-riesgoAlto-chk" style="display: inline;" />
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <label for="umbralSuperiorAlertaNivelExistenciaCombustibleMaestro-riesgoAlto">Umbral (*):</label>
                                                        </td>
                                                        <td>
                                                            <input type="text" id="umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto" class="short-input-width" onchange="eliminarValidacion(this)">
                                                            <span id="umbralSuperiorAlertaNivelExistenciaCombustible-riesgoAlto-porcentaje" style="display: none;">%</span>
                                                        </td>
                                                        <td>
                                                            <label for="idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoAlto">Frecuencia de env&iacute;o (*):</label>
                                                        </td>
                                                        <td>
                                                            <select id="idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoAlto" class="select-width" onchange="eliminarValidacion(this)">
                                                                <option value="">--Seleccione--</option>
                                                            </select>
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <table>
                                                                <tr>
                                                                    <td>
                                                                        <label for="asuntoEmailAlertaNivelExistenciaCombustible-riesgoAlto" style="margin-left: -4px;">Asunto del correo <span id="asuntoEmailAlertaNivelExistenciaCombustible-riesgoAlto-obligatorio">(*)</span>:</label>
                                                                    </td>
                                                                    <td>
                                                                        <div class="informativo">i
                                                                        </div>
                                                                    </td>
                                                                </tr>
                                                            </table>
                                                        </td>
                                                        <td colspan="3">
                                                            <input type="text" id="asuntoEmailAlertaNivelExistenciaCombustible-riesgoAlto" class="much-very-long-input-width" onchange="eliminarValidacion(this)"/>
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <label for="cuerpoEmailAlertaNivelExistenciaCombustible-riesgoAlto">Cuerpo del correo <span id="cuerpoEmailAlertaNivelExistenciaCombustible-riesgoAlto-obligatorio">(*)</span>:</label>
                                                        </td>
                                                        <td colspan="3">
                                                            <textarea id="cuerpoEmailAlertaNivelExistenciaCombustible-riesgoAlto" class="much-very-long-textarea-width very-long-textarea-height" onchange="eliminarValidacion(this)"></textarea>
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <label for="destinatariosEmails-riesgoAlto-grid">Destinatarios del correo <span id="destinatariosEmails-riesgoAlto-grid-obligatorio">(*)</span>:</label>
                                                        </td>
                                                        <td colspan="3">
                                                            <table id="destinatariosEmails-riesgoAlto-grid"></table>
                                                        </td>
                                                    </tr>
                                                </table>
                                            </div>

                                            <!-- Tab de datos de Riesgo Medio -->
                                            <div id="riesgoMedio-tab">
                                                <table class="form-table allWidthPossible">
                                                    <tr>
                                                        <td colspan="4">
                                                            Env&iacute;o activo de correos electr&oacute;nicos (*)
                                                            &nbsp;&nbsp;
                                                            <input type="checkbox" id="envioActivoEmails-riesgoMedio-chk" name="envioActivoEmails-riesgoMedio-chk" style="display: inline;" />
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <label for="umbralSuperiorAlertaNivelExistenciaCombustibleMaestro-riesgoMedio">Umbral (*):</label>
                                                        </td>
                                                        <td>
                                                            <input type="text" id="umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio" class="short-input-width" onchange="eliminarValidacion(this)">
                                                            <span id="umbralSuperiorAlertaNivelExistenciaCombustible-riesgoMedio-porcentaje" style="display: none;">%</span>
                                                        </td>
                                                        <td>
                                                            <label for="idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoMedio">Frecuencia de env&iacute;o (*):</label>
                                                        </td>
                                                        <td>
                                                            <select id="idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoMedio" class="select-width" onchange="eliminarValidacion(this)">
                                                                <option value="">--Seleccione--</option>
                                                            </select>
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <table>
                                                                <tr>
                                                                    <td>
                                                                        <label for="asuntoEmailAlertaNivelExistenciaCombustible-riesgoMedio" style="margin-left: -4px;">Asunto del correo <span id="asuntoEmailAlertaNivelExistenciaCombustible-riesgoMedio-obligatorio">(*)</span>:</label>
                                                                    </td>
                                                                    <td>
                                                                        <div class="informativo">i
                                                                        </div>
                                                                    </td>
                                                                </tr>
                                                            </table>
                                                        </td>
                                                        <td colspan="3">
                                                            <input type="text" id="asuntoEmailAlertaNivelExistenciaCombustible-riesgoMedio" class="much-very-long-input-width" onchange="eliminarValidacion(this)" />
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <label for="cuerpoEmailAlertaNivelExistenciaCombustible-riesgoMedio">Cuerpo del correo <span id="cuerpoEmailAlertaNivelExistenciaCombustible-riesgoMedio-obligatorio">(*)</span>:</label>
                                                        </td>
                                                        <td colspan="3">
                                                            <textarea id="cuerpoEmailAlertaNivelExistenciaCombustible-riesgoMedio" class="much-very-long-textarea-width very-long-textarea-height" onchange="eliminarValidacion(this)"></textarea>
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <label for="destinatariosEmails-riesgoMedio-grid">Destinatarios del correo <span id="destinatariosEmails-riesgoMedio-grid-obligatorio">(*)</span>:</label>
                                                        </td>
                                                        <td colspan="3">
                                                            <table id="destinatariosEmails-riesgoMedio-grid"></table>
                                                        </td>
                                                    </tr>
                                                </table>
                                            </div>

                                            <!-- Tab de datos de Riesgo Bajo -->
                                            <div id="riesgoBajo-tab">
                                                <table class="form-table allWidthPossible">
                                                    <tr>
                                                        <td colspan="4">
                                                            Env&iacute;o activo de correos electr&oacute;nicos (*)
                                                            &nbsp;&nbsp;
                                                            <input type="checkbox" id="envioActivoEmails-riesgoBajo-chk" name="envioActivoEmails-riesgoBajo-chk" style="display: inline;" />
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <label for="umbralSuperiorAlertaNivelExistenciaCombustibleMaestro-riesgoBajo">Umbral (*):</label>
                                                        </td>
                                                        <td>
                                                            <input type="text" id="umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo" class="short-input-width" onchange="eliminarValidacion(this)">
                                                            <span id="umbralSuperiorAlertaNivelExistenciaCombustible-riesgoBajo-porcentaje" style="display: none;">%</span>
                                                        </td>
                                                        <td>
                                                            <label for="idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoBajo">Frecuencia de env&iacute;o (*):</label>
                                                        </td>
                                                        <td>
                                                            <select id="idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro-riesgoBajo" class="select-width" onchange="eliminarValidacion(this)">
                                                                <option value="">--Seleccione--</option>
                                                            </select>
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <table>
                                                                <tr>
                                                                    <td>
                                                                        <label for="asuntoEmailAlertaNivelExistenciaCombustible-riesgoBajo" style="margin-left: -4px;">Asunto del correo <span id="asuntoEmailAlertaNivelExistenciaCombustible-riesgoBajo-obligatorio">(*)</span>:</label>
                                                                    </td>
                                                                    <td>
                                                                        <div class="informativo">i
                                                                        </div>
                                                                    </td>
                                                                </tr>
                                                            </table>
                                                        </td>
                                                        <td colspan="3">
                                                            <input type="text" id="asuntoEmailAlertaNivelExistenciaCombustible-riesgoBajo" class="much-very-long-input-width" onchange="eliminarValidacion(this)" />
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <label for="cuerpoEmailAlertaNivelExistenciaCombustible-riesgoBajo">Cuerpo del correo <span id="cuerpoEmailAlertaNivelExistenciaCombustible-riesgoBajo-obligatorio">(*)</span>:</label>
                                                        </td>
                                                        <td colspan="3">
                                                            <textarea id="cuerpoEmailAlertaNivelExistenciaCombustible-riesgoBajo" class="much-very-long-textarea-width very-long-textarea-height" onchange="eliminarValidacion(this)"></textarea>
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td>
                                                            <label for="destinatariosEmails-riesgoBajo-grid">Destinatarios del correo <span id="destinatariosEmails-riesgoBajo-grid-obligatorio">(*)</span>:</label>
                                                        </td>
                                                        <td colspan="3">
                                                            <table id="destinatariosEmails-riesgoBajo-grid"></table>
                                                        </td>
                                                    </tr>
                                                </table>
                                            </div>
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <div class="txt-obligatorio">(*) Campos obligatorios</div>
                                    </td>
                                </tr>
                            </table> 
                        </div>
                        <div>
                            <table class="buttons">
                                <tr>
                                    <td>
                                        <input type="button" id="grabal-nivelExistencia-boton" class="btn_a btn_small" value="Grabar" />
                                    </td>
                                    <td>
                                        <input type="button" id="regresar-nivelExistencia-boton" class="btn_a btn_small" value="Cerrar" />
                                    </td>
                                </tr>
                            </table>
                        </div>
                    </div>
                </form>
            </div>
        </div>
        <div class="littleHeight"></div>
        <div class="pui-panel ui-widget-content">
            <div id="seguimientoExistencias" class="panelMensaje">
                <h3>SEGUIMIENTO DE EXISTENCIAS</h3>
                <form id="consulta" method="post">
                    <table class="form-table">
                        <tr>
                            <td colspan="2">
                                <label style="margin-left: -10px;"><b>Filtros para reporte</b></label>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="idTipoNivelExistenciaCombustibleMaestro-consulta">Visualizar por:</label>
                            </td>
                            <td>
                                <select id="idTipoNivelExistenciaCombustibleMaestro-consulta" class="select-width" onchange="eliminarValidacion(this)">
                                    <option value="">--Seleccione--</option>
                                </select>
                                &nbsp;&nbsp;
                                Visualizar gr&aacute;ficos de Nivel de Existencias
                                <input type="checkbox" id="visualizarGraficoNivelExistencias-chk-consulta" style="display: inline;" />
                            </td>
                        </tr>
                        <tr id="departamento-consulta-tr" style="display: none;">
                            <td>
                                <label for="idDepartamento-consulta">Departamento:</label>
                            </td>
                            <td>
                                <select id="idDepartamento-consulta" class="long-select-width" onchange="eliminarValidacion(this)">
                                    <option value="">--Todos--</option>
                                </select>
                            </td>
                        </tr>
                        <tr id="provincia-consulta-tr" style="display: none;">
                            <td>
                                <label for="idProvincia-consulta">Provincia:</label>
                            </td>
                            <td>
                                <select id="idProvincia-consulta" class="long-select-width" onchange="eliminarValidacion(this)">
                                    <option value="">--Todos--</option>
                                </select>
                            </td>
                        </tr>
                        <tr id="distrito-consulta-tr" style="display: none;">
                            <td>
                                <label for="idDistrito-consulta">Distrito:</label>
                            </td>
                            <td>
                                <select id="idDistrito-consulta" class="long-select-width" onchange="eliminarValidacion(this)">
                                    <option value="">--Todos--</option>
                                </select>
                            </td>
                        </tr>
                        <tr id="zonaGeografica-consulta-tr" style="display: none;">
                            <td>
                                <label for="idZonaGeografica-consulta">Zona geogr&aacute;fica:</label>
                            </td>
                            <td>
                                <select id="idZonaGeografica-consulta" class="long-select-width" onchange="eliminarValidacion(this)">
                                    <option value="">--Todos--</option>
                                </select>
                            </td>
                        </tr>
                        <tr id="unidadSupervisada-consulta-tr" style="display: none;">
                            <td>
                                <label for="codigoOsinergminUnidadSupervisada-consulta">C&oacute;digo Osinergmin del EVP:</label>
                            </td>
                            <td>
                                <input type="text" id="codigoOsinergminUnidadSupervisada-consulta" class="short-input-width" onchange="cargarDatosUnidadSupervisadaConsulta(this.value); eliminarValidacion(this)" />
                            </td>
                        </tr>
                        <tr id="producto-consulta-tr" style="display: none;">
                            <td>
                                <label for="nombreProducto-consulta">Producto:</label>
                            </td>
                            <td>
                                <input type="text" id="nombreProducto-consulta" class="input-width" onchange="borrarCompartimientosCargadosConsulta(this.value);eliminarValidacion(this)"/>
                            </td>
                        </tr>
                        <tr id="componenteAlmacenamiento-consulta-tr" style="display: none;">
                            <td>
                                <label for="idCompartimiento-consulta">Componente de almacenamiento:</label>
                            </td>
                            <td>
                                <select id="idCompartimiento-consulta" class="very-long-select-width" onchange="eliminarValidacion(this)">
                                    <option value="">--Todos--</option>
                                </select>
                            </td>
                        </tr>
                        <tr id="riesgoNivelExistenciaCombustible-consulta-tr" style="display: none;">
                            <td>
                                <label for="codigoRiesgoNivelExistenciaCombustibleMaestro-consulta">Riesgo de nivel de existencia:</label>
                            </td>
                            <td>
                                <select id="codigoRiesgoNivelExistenciaCombustibleMaestro-consulta" class="select-width" onchange="eliminarValidacion(this)">
                                    <option value="">--Todos--</option>
                                    <option value="${Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO}">${Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO}</option>
                                    <option value="${Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO}">${Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO}</option>
                                    <option value="${Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO}">${Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO}</option>
                                    <option value="${Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO}">${Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO}</option>
                                </select>
                            </td>
                        </tr>
                    </table>
                    <table class="buttons">
                        <tr>
                            <td>
                                <input type="button" id="buscar-consulta-boton" class="btn_a btn_small" value="Buscar" />
                            </td>
                            <td>
                                <input type="button" id="limpiar-consulta-boton" class="btn_a btn_small" value="Limpiar" />
                            </td>
                        </tr>
                        <tr class="littleHeight" />
                    </table>
                    <table id="sinRegistrosSeguimiento-table" class="allWidthPossible">
                        <tr class="littleHeight" />
                        <tr>
                            <td>
                                <label><b>No hay registros para mostrar</b></label>
                            </td>
                        </tr>
                    </table>
                    <div id="seguimientoExistencias-grid-div" class="allWidthPossible" style="display: none;">
                        <table id="seguimientoExistencias-grid"></table>
                        <div id="seguimientoExistencias-pager"></div>
                        </br>
                        <table id="seguimientoExistencias-graficos-div">
                        </table>
                    </div>
                </form>
            </div>
        </div>

        <!-- Popup de información del asunto de las alertas -->                        
        <div id="informativoAsuntoAlertas-dialog-form" title='A tomar en cuenta para el cuerpo del correo'>
            <table class="form-table allWidthPossible">
                <tr>
                    <td>
                        <label>El cuerpo del correo est&aacute; en formato HTML por lo que
                            </br>puede usar cualquier elemento v&aacute;lido de ese lenguaje,
                            </br>tambi&eacute;n puede hacer uso de los siguientes tags que
                            </br>representar&aacute;n datos correspondientes al tipo de alerta
                            </br>que se est&eacute; lanzando según aplique:
                            <ul style="margin-left:30px;">
                                </br>
                                <li>&#60;&#60;DEPARTAMENTO&#62;&#62;</li>
                                <li>&#60;&#60;PROVINCIA&#62;&#62;</li>
                                <li>&#60;&#60;DISTRITO&#62;&#62;</li>
                                <li>&#60;&#60;PRODUCTO&#62;&#62;</li>
                                <li>&#60;&#60;COMPONENTE_ALMACENAMIENTO&#62;&#62;</li>
                                <li>&#60;&#60;LIMITE_NIVELES_BAJO_Y_MEDIO&#62;&#62;</li>
                                <li>&#60;&#60;LIMITE_NIVELES_MEDIO_ALTO&#62;&#62;</li>
                            </ul>
                            </br>Ejemplo de uso de tags: "Esta alerta es para la EVP con
                            </br>c&oacute;digo Osinergmin 9655 cuya capacidad disponible est&aacute;
                            </br>por debajo de
                            </br>&#60;&#60;LIMITE_NIVELES_BAJO_Y_MEDIO&#62;&#62;"
                        </label>
                    </td>
                </tr>
                <tr class="littleHeight" />
                </tr>
                <td>
                    <input type="button" id="regresar-informativoAsuntoAlertas-boton" class="btn_a btn_small" value="Cerrar" />
                </td>
                </tr>
            </table>
        </div>
    </div>
</body>
</html>
