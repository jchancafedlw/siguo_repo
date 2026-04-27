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
        </script>
    </jsp:attribute>

    <jsp:attribute name="bodyArea">

        <!-- ===== RF-03: STE Preexistentes ===== -->
        <fieldset class="busqueda separator-box">
            <legend>Reporte: STE Prexistentes — Anterior al 12/01/2022</legend>
            <form id="formReportePrexistentes" action="#" method="GET">

                <!-- FILA ÚNICA de filtros -->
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
                    </div>
                </div>

                <div class="filtros-acciones">
                    <button id="btnGenerarRf03" class="btn_small btnSimple" type="button" onclick="validarDescargaRf03()">Buscar y Descargar</button>
                    <span class="nota">* Solo registros anteriores o iguales a la vigencia (12/01/2022).</span>
                </div>
            </form>
        </fieldset>

        <!-- ===== RF-04: STE Posteriores ===== -->
        <fieldset class="busqueda separator-box">
            <legend>Reporte: STE Posteriores — Próximos a Vencer</legend>
            <form id="formReportePosteriores" action="#" method="GET">

                <!-- FILA ÚNICA de filtros -->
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
                    </div>
                </div>

                <div class="filtros-acciones">
                    <button id="btnGenerarRf04" class="btn_small btnSimple" type="button" onclick="validarDescargaRf04()">Buscar y Descargar</button>
                    <span class="nota">* Muestra tanques con prueba posterior al 12/01/2022 según rango de fecha próxima de vencimiento.</span>
                </div>
            </form>
        </fieldset>

    </jsp:attribute>
</t:templateMantenimientos>
