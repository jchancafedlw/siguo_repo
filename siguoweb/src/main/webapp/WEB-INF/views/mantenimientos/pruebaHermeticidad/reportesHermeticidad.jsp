<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="/common/taglibs.jsp"%>

<t:templateMantenimientos pageTitle="Reportes Pruebas" scrollPanelTitle="Reportes de Pruebas de Hermeticidad (STE)">
    
    <jsp:attribute name="headArea">
        <style>
            .separator-box {
                margin-top: 25px;
            }
            form {
                margin: 0;
            }
            /* Fila única de filtros */
            .filtros-linea {
                display: flex;
                flex-wrap: wrap;
                align-items: center;
                gap: 14px;
                padding: 6px 4px;
            }
            .filtros-linea .filtro-grupo {
                display: flex;
                align-items: center;
                gap: 5px;
                white-space: nowrap;
            }
            .filtros-linea label {
                font-weight: bold;
                font-size: 12px;
                margin: 0;
            }
            .filtros-linea select,
            .filtros-linea input[type="date"] {
                padding: 2px 4px;
                font-size: 12px;
            }
            .filtros-linea select { width: 220px; }
            .filtros-linea input[type="date"] { width: 140px; }
            .filtros-acciones {
                display: flex;
                align-items: center;
                gap: 10px;
                padding: 6px 4px;
                flex-wrap: wrap;
            }
            .filtros-acciones span.nota {
                font-size: 11px;
                color: #555;
            }
        </style>
        
        <script type="text/javascript">
            var ctx = "${pageContext.request.contextPath}";

            /* RF-03 */
            function validarDescargaRf03() {
<<<<<<< HEAD
                var fechaInicio = document.getElementById("fechaInicioRp1").value;
                var fechaFin    = document.getElementById("fechaFinRp1").value;
                var depto       = document.getElementById("departamentoRp1").value;

                if (!fechaInicio || !fechaFin) {
                    alert("Por favor seleccione la fecha de inicio y la fecha fin.");
                    return;
                }

                var limiteStr = "2022-01-12";
                if (fechaInicio > limiteStr || fechaFin > limiteStr) {
                    alert("El reporte RF-03 solo permite registros con fechas anteriores o iguales a la vigencia (12/01/2022).");
                    return;
                }

                if (fechaInicio > fechaFin) {
                    alert("La fecha de inicio no puede ser mayor a la fecha fin.");
                    return;
                }

                var url = ctx + "/pages/reportesHermeticidad/descargarRf03"
                    + "?fechaInicio=" + fechaInicio
                    + "&fechaFin="    + fechaFin;
                if (depto) { url += "&idDepartamento=" + depto; }
                window.location = url;
            }

            /* RF-04 */
            function validarDescargaRf04() {
                var fechaInicio = document.getElementById("fechaInicioRp2").value;
                var fechaFin    = document.getElementById("fechaFinRp2").value;
                var depto       = document.getElementById("departamentoRp2").value;

                if (!fechaInicio || !fechaFin) {
                    alert("Por favor seleccione la fecha de inicio y la fecha fin para el Reporte 2.");
                    return;
                }

                if (fechaInicio > fechaFin) {
                    alert("La fecha de inicio no puede ser mayor a la fecha fin.");
                    return;
                }

                var url = ctx + "/pages/reportesHermeticidad/descargarRf04"
                    + "?fechaInicio=" + fechaInicio
                    + "&fechaFin="    + fechaFin;
                if (depto) { url += "&idDepartamento=" + depto; }
                window.location = url;
            }
=======
                var depto              = document.getElementById("departamentoRp1").value;
                var soloSinEjec       = document.getElementById("soloSinEjecucion").checked;
                var fechaUltEjecIni   = document.getElementById("fechaUltEjecIni").value;
                var fechaUltEjecFin   = document.getElementById("fechaUltEjecFin").value;
                var soloSinProx       = document.getElementById("soloSinProxima").checked;
                var fechaProxIni      = document.getElementById("fechaProxIni").value;
                var fechaProxFin      = document.getElementById("fechaProxFin").value;

                // Validar rango última ejecución si se usó
                if (!soloSinEjec && fechaUltEjecIni && fechaProxIni && fechaUltEjecIni > fechaUltEjecFin) {
                    alert("El rango de \u00faltima ejecución es inválido (Desde > Hasta).");
                    return;
                }
                // Validar rango próxima prueba si se usó
                if (!soloSinProx && fechaProxIni && fechaProxFin && fechaProxIni > fechaProxFin) {
                    alert("El rango de próxima prueba es inválido (Desde > Hasta).");
                    return;
                }

                var url = ctx + "/pages/reportesHermeticidad/descargarRf03";
                var params = [];
                if (depto)        { params.push("idDepartamento=" + depto); }
                if (soloSinEjec)  {
                    params.push("soloSinEjecucion=true");
                } else {
                    if (fechaUltEjecIni) { params.push("fechaUltEjecInicio=" + fechaUltEjecIni); }
                    if (fechaUltEjecFin) { params.push("fechaUltEjecFin="    + fechaUltEjecFin); }
                }
                if (soloSinProx) {
                    params.push("soloSinProxima=true");
                } else {
                    if (fechaProxIni) { params.push("fechaProxInicio=" + fechaProxIni); }
                    if (fechaProxFin) { params.push("fechaProxFin="    + fechaProxFin); }
                }
                if (params.length > 0) { url += "?" + params.join("&"); }
                window.location = url;
            }

            function toggleRangoEjecucion() {
                var checked = document.getElementById("soloSinEjecucion").checked;
                document.getElementById("fechaUltEjecIni").disabled = checked;
                document.getElementById("fechaUltEjecFin").disabled = checked;
                if (checked) {
                    document.getElementById("fechaUltEjecIni").value = "";
                    document.getElementById("fechaUltEjecFin").value = "";
                }
            }

            function toggleRangoProxima() {
                var checked = document.getElementById("soloSinProxima").checked;
                document.getElementById("fechaProxIni").disabled = checked;
                document.getElementById("fechaProxFin").disabled = checked;
                if (checked) {
                    document.getElementById("fechaProxIni").value = "";
                    document.getElementById("fechaProxFin").value = "";
                }
            }

            /* RF-04 */
            function validarDescargaRf04() {
                var depto           = document.getElementById("departamentoRp2").value;
                var soloSinEjec     = document.getElementById("soloSinEjecucionRp2").checked;
                var fechaUltEjecIni = document.getElementById("fechaUltEjecIniRp2").value;
                var fechaUltEjecFin = document.getElementById("fechaUltEjecFinRp2").value;
                var soloSinProx     = document.getElementById("soloSinProximaRp2").checked;
                var fechaProxIni    = document.getElementById("fechaProxIniRp2").value;
                var fechaProxFin    = document.getElementById("fechaProxFinRp2").value;

                if (!soloSinEjec && fechaUltEjecIni && fechaUltEjecFin && fechaUltEjecIni > fechaUltEjecFin) {
                    alert("El rango de \u00faltima ejecuci\u00f3n es inv\u00e1lido (Desde > Hasta).");
                    return;
                }
                if (!soloSinProx && fechaProxIni && fechaProxFin && fechaProxIni > fechaProxFin) {
                    alert("El rango de pr\u00f3xima prueba es inv\u00e1lido (Desde > Hasta).");
                    return;
                }

                var url = ctx + "/pages/reportesHermeticidad/descargarRf04";
                var params = [];
                if (depto) { params.push("idDepartamento=" + depto); }
                if (soloSinEjec) {
                    params.push("soloSinEjecucion=true");
                } else {
                    if (fechaUltEjecIni) { params.push("fechaUltEjecInicio=" + fechaUltEjecIni); }
                    if (fechaUltEjecFin) { params.push("fechaUltEjecFin="    + fechaUltEjecFin); }
                }
                if (soloSinProx) {
                    params.push("soloSinProxima=true");
                } else {
                    if (fechaProxIni) { params.push("fechaProxInicio=" + fechaProxIni); }
                    if (fechaProxFin) { params.push("fechaProxFin="    + fechaProxFin); }
                }
                if (params.length > 0) { url += "?" + params.join("&"); }
                window.location = url;
            }

            function toggleRangoEjecucionRp2() {
                var checked = document.getElementById("soloSinEjecucionRp2").checked;
                document.getElementById("fechaUltEjecIniRp2").disabled = checked;
                document.getElementById("fechaUltEjecFinRp2").disabled = checked;
                if (checked) {
                    document.getElementById("fechaUltEjecIniRp2").value = "";
                    document.getElementById("fechaUltEjecFinRp2").value = "";
                }
            }

            function toggleRangoProximaRp2() {
                var checked = document.getElementById("soloSinProximaRp2").checked;
                document.getElementById("fechaProxIniRp2").disabled = checked;
                document.getElementById("fechaProxFinRp2").disabled = checked;
                if (checked) {
                    document.getElementById("fechaProxIniRp2").value = "";
                    document.getElementById("fechaProxFinRp2").value = "";
                }
            }
>>>>>>> ac5e893 (siguo-93)
        </script>
    </jsp:attribute>

    <jsp:attribute name="bodyArea">

<<<<<<< HEAD
        <!-- ===== RF-03: STE Preexistentes ===== -->
        <fieldset class="busqueda separator-box">
            <legend>Reporte: STE Prexistentes — Anterior al 12/01/2022</legend>
            <form id="formReportePrexistentes" action="#" method="GET">

                <!-- FILA ÚNICA de filtros -->
=======
        <!-- ===== RF-03 (REQ-03): STE Preexistentes — Pruebas de Hermeticidad Pendientes ===== -->
        <fieldset class="busqueda separator-box">
            <legend>Reporte 3: STE Prexistentes — Pruebas de Hermeticidad Pendientes</legend>
            <form id="formReportePrexistentes" action="#" method="GET">

                <!-- Fila 1: Departamento -->
>>>>>>> ac5e893 (siguo-93)
                <div class="filtros-linea">
                    <div class="filtro-grupo">
                        <label for="departamentoRp1">Región (Departamento):</label>
                        <select id="departamentoRp1" name="idDepartamento">
                            <option value="">-- Todos --</option>
                            <c:forEach items="${listaDepartamentos}" var="dep">
                                <option value="${dep.idDepartamento}">${dep.nombre}</option>
                            </c:forEach>
                        </select>
                    </div>
<<<<<<< HEAD

                    <div class="filtro-grupo">
                        <label>Rango de Fecha:</label>
                    </div>

                    <div class="filtro-grupo">
                        <label for="fechaInicioRp1">Desde:</label>
                        <input type="date" id="fechaInicioRp1" name="fechaInicio" />
                    </div>

                    <div class="filtro-grupo">
                        <label for="fechaFinRp1">Hasta:</label>
                        <input type="date" id="fechaFinRp1" name="fechaFin" />
=======
                </div>

                <!-- Fila 2: Última ejecución hermeticidad -->
                <div class="filtros-linea">
                    <div class="filtro-grupo">
                        <label style="font-weight:bold;font-size:12px;">Última ejecución hermeticidad:</label>
                    </div>
                    <div class="filtro-grupo">
                        <input type="checkbox" id="soloSinEjecucion" name="soloSinEjecucion" onchange="toggleRangoEjecucion()" />
                        <label for="soloSinEjecucion">Solo sin fecha de ejecución</label>
                    </div>
                    <div class="filtro-grupo">
                        <label for="fechaUltEjecIni">Desde:</label>
                        <input type="date" id="fechaUltEjecIni" name="fechaUltEjecInicio" />
                    </div>
                    <div class="filtro-grupo">
                        <label for="fechaUltEjecFin">Hasta:</label>
                        <input type="date" id="fechaUltEjecFin" name="fechaUltEjecFin" />
                    </div>
                </div>

                <!-- Fila 3: Próxima prueba hermeticidad -->
                <div class="filtros-linea">
                    <div class="filtro-grupo">
                        <label style="font-weight:bold;font-size:12px;">Próxima prueba hermeticidad:</label>
                    </div>
                    <div class="filtro-grupo">
                        <input type="checkbox" id="soloSinProxima" name="soloSinProxima" onchange="toggleRangoProxima()" />
                        <label for="soloSinProxima">Solo sin próxima prueba</label>
                    </div>
                    <div class="filtro-grupo">
                        <label for="fechaProxIni">Desde:</label>
                        <input type="date" id="fechaProxIni" name="fechaProxInicio" />
                    </div>
                    <div class="filtro-grupo">
                        <label for="fechaProxFin">Hasta:</label>
                        <input type="date" id="fechaProxFin" name="fechaProxFin" />
>>>>>>> ac5e893 (siguo-93)
                    </div>
                </div>

                <div class="filtros-acciones">
                    <button id="btnGenerarRf03" class="btn_small btnSimple" type="button" onclick="validarDescargaRf03()">Buscar y Descargar</button>
<<<<<<< HEAD
                    <span class="nota">* Solo registros anteriores o iguales a la vigencia (12/01/2022).</span>
=======
                    <span class="nota">* STE preexistentes. Los registros con fecha vencida se marcan como NO CUMPLE en el Excel.</span>
>>>>>>> ac5e893 (siguo-93)
                </div>
            </form>
        </fieldset>

<<<<<<< HEAD
        <!-- ===== RF-04: STE Posteriores ===== -->
        <fieldset class="busqueda separator-box">
            <legend>Reporte: STE Posteriores — Próximos a Vencer</legend>
            <form id="formReportePosteriores" action="#" method="GET">

                <!-- FILA ÚNICA de filtros -->
=======
        <!-- ===== RF-04 (REQ-04): STE Nuevos — Posteriores al 12/01/2022 ===== -->
        <fieldset class="busqueda separator-box">
            <legend>Reporte 4: STE Nuevos — Posteriores al 12/01/2022</legend>
            <form id="formReporteNuevos" action="#" method="GET">

                <!-- Fila 1: Departamento -->
>>>>>>> ac5e893 (siguo-93)
                <div class="filtros-linea">
                    <div class="filtro-grupo">
                        <label for="departamentoRp2">Región (Departamento):</label>
                        <select id="departamentoRp2" name="idDepartamento">
                            <option value="">-- Todos --</option>
                            <c:forEach items="${listaDepartamentos}" var="dep">
                                <option value="${dep.idDepartamento}">${dep.nombre}</option>
                            </c:forEach>
                        </select>
                    </div>
<<<<<<< HEAD

                    <div class="filtro-grupo">
                        <label>Rango de Fecha Próx. Prueba:</label>
                    </div>

                    <div class="filtro-grupo">
                        <label for="fechaInicioRp2">Desde:</label>
                        <input type="date" id="fechaInicioRp2" name="fechaInicio" />
                    </div>

                    <div class="filtro-grupo">
                        <label for="fechaFinRp2">Hasta:</label>
                        <input type="date" id="fechaFinRp2" name="fechaFin" />
=======
                </div>

                <!-- Fila 2: Última ejecución hermeticidad -->
                <div class="filtros-linea">
                    <div class="filtro-grupo">
                        <label style="font-weight:bold;font-size:12px;">Última ejecución hermeticidad:</label>
                    </div>
                    <div class="filtro-grupo">
                        <input type="checkbox" id="soloSinEjecucionRp2" name="soloSinEjecucion" onchange="toggleRangoEjecucionRp2()" />
                        <label for="soloSinEjecucionRp2">Solo sin fecha de ejecución</label>
                    </div>
                    <div class="filtro-grupo">
                        <label for="fechaUltEjecIniRp2">Desde:</label>
                        <input type="date" id="fechaUltEjecIniRp2" name="fechaUltEjecInicio" />
                    </div>
                    <div class="filtro-grupo">
                        <label for="fechaUltEjecFinRp2">Hasta:</label>
                        <input type="date" id="fechaUltEjecFinRp2" name="fechaUltEjecFin" />
                    </div>
                </div>

                <!-- Fila 3: Próxima prueba hermeticidad -->
                <div class="filtros-linea">
                    <div class="filtro-grupo">
                        <label style="font-weight:bold;font-size:12px;">Próxima prueba hermeticidad:</label>
                    </div>
                    <div class="filtro-grupo">
                        <input type="checkbox" id="soloSinProximaRp2" name="soloSinProxima" onchange="toggleRangoProximaRp2()" />
                        <label for="soloSinProximaRp2">Solo sin próxima prueba</label>
                    </div>
                    <div class="filtro-grupo">
                        <label for="fechaProxIniRp2">Desde:</label>
                        <input type="date" id="fechaProxIniRp2" name="fechaProxInicio" />
                    </div>
                    <div class="filtro-grupo">
                        <label for="fechaProxFinRp2">Hasta:</label>
                        <input type="date" id="fechaProxFinRp2" name="fechaProxFin" />
>>>>>>> ac5e893 (siguo-93)
                    </div>
                </div>

                <div class="filtros-acciones">
                    <button id="btnGenerarRf04" class="btn_small btnSimple" type="button" onclick="validarDescargaRf04()">Buscar y Descargar</button>
<<<<<<< HEAD
                    <span class="nota">* Muestra tanques con prueba posterior al 12/01/2022 según rango de fecha próxima de vencimiento.</span>
=======
                    <span class="nota">* STE nuevos posteriores al 12/01/2022. Los registros con fecha vencida se marcan como NO CUMPLE en el Excel.</span>
>>>>>>> ac5e893 (siguo-93)
                </div>
            </form>
        </fieldset>

    </jsp:attribute>
</t:templateMantenimientos>
