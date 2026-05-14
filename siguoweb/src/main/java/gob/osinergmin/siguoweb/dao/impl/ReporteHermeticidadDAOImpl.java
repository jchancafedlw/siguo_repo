package gob.osinergmin.siguoweb.dao.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ReporteHermeticidadDAO;
import gob.osinergmin.siguoweb.dto.FiltroReporteHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.ReporteRf03DTO;
import gob.osinergmin.siguoweb.dto.ReporteRf04DTO;

/**
 * Implementación DAO para los reportes RF-03 y RF-04.
<<<<<<< HEAD
 *
 * NOTA IMPORTANTE SOBRE COLUMNAS DE CILINDROS:
 *   La tabla PGH_SOLICITUD_PRUEBA_REPRUEBA puede contener la columna
 *   ID_CILINDRO_GNV o ID_CILINDRO_GNC según el esquema de BD destino.
 *   Ajustar el nombre de la columna en las queries nativas según corresponda.
 *   En el SQL tentativo se usa ID_CILINDRO_GNV; cambiar a ID_CILINDRO_GNC si aplica.
=======
>>>>>>> ac5e893 (siguo-93)
 */
@Repository("ReporteHermeticidadDAO")
@Transactional
public class ReporteHermeticidadDAOImpl extends BaseDAOImpl implements ReporteHermeticidadDAO {

    private static final Logger LOG = LoggerFactory.getLogger(ReporteHermeticidadDAOImpl.class);

    private static final String FECHA_VIGENCIA = "12/01/2022";
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    /* =====================================================================
<<<<<<< HEAD
     * RF-03
     * =====================================================================
     *
     * SQL COMPLETO RF-03:
     * -------------------
     * -- Tanques GLP sin prueba
     * SELECT
     *     ub.NOMBRE         AS DEPARTAMENTO,
     *     us.CODIGO_OSINERGMIN,
     *     pj.RAZON_SOCIAL,
     *     rh.NUMERO_REGISTRO_HIDROCARBURO,
     *     rh.FECHA_EMISION,
     *     'TANQUE GLP'       AS TIPO_EQUIPO,
     *     TO_CHAR(t.ID_TANQUE_GLP) AS ID_EQUIPO,
     *     t.NUMERO           AS NUMERO_EQUIPO,
     *     t.NUMERO_SERIE
     * FROM MDI_REGISTRO_HIDROCARBURO  rh
     * INNER JOIN MDI_UNIDAD_SUPERVISADA us
     *        ON us.ID_UNIDAD_SUPERVISADA = rh.ID_UNIDAD_SUPERVISADA
     * INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA dir
     *        ON dir.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA
     * INNER JOIN MDI_UBIGEO ub
     *        ON ub.ID_DEPARTAMENTO = dir.ID_DEPARTAMENTO
     *       AND ub.ID_PROVINCIA    = '00'
     *       AND ub.ID_DISTRITO     = '00'
     * LEFT JOIN PGH_PERSONA_JURIDICA pj
     *        ON pj.ID_PERSONA_JURIDICA = us.ID_PERSONA_JURIDICA
     * INNER JOIN PGH_TANQUE_GLP t
     *        ON t.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA
     *       AND t.ESTADO = '1'
     * WHERE rh.FECHA_EMISION < TO_DATE('12/01/2022','DD/MM/YYYY')
     *   AND rh.FECHA_EMISION BETWEEN TO_DATE(:fechaInicio,'DD/MM/YYYY')
     *                            AND TO_DATE(:fechaFin,   'DD/MM/YYYY')
     *   AND (ub.ID_DEPARTAMENTO = :idDepto OR :idDepto IS NULL)
     *   AND NOT EXISTS (
     *         SELECT 1 FROM PGH_SOLICITUD_PRUEBA_REPRUEBA pr
     *          WHERE pr.ID_TANQUE_GLP = t.ID_TANQUE_GLP
     *            AND pr.ESTADO = '1'
     *   )
     * UNION ALL
     * -- Cilindros GNV sin prueba (cambiar ID_CILINDRO_GNV por ID_CILINDRO_GNC si aplica)
     * SELECT
     *     ub.NOMBRE,
     *     us.CODIGO_OSINERGMIN,
     *     pj.RAZON_SOCIAL,
     *     rh.NUMERO_REGISTRO_HIDROCARBURO,
     *     rh.FECHA_EMISION,
     *     'CILINDRO GNV',
     *     TO_CHAR(c.ID_CILINDRO_GNV),
     *     c.NUMERO,
     *     c.NUMERO_SERIE
     * FROM MDI_REGISTRO_HIDROCARBURO  rh
     * INNER JOIN MDI_UNIDAD_SUPERVISADA us   ON us.ID_UNIDAD_SUPERVISADA = rh.ID_UNIDAD_SUPERVISADA
     * INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA dir ON dir.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA
     * INNER JOIN MDI_UBIGEO ub  ON ub.ID_DEPARTAMENTO = dir.ID_DEPARTAMENTO AND ub.ID_PROVINCIA='00' AND ub.ID_DISTRITO='00'
     * LEFT  JOIN PGH_PERSONA_JURIDICA pj ON pj.ID_PERSONA_JURIDICA = us.ID_PERSONA_JURIDICA
     * INNER JOIN PGH_CILINDRO_GNV c ON c.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA AND c.ESTADO = '1'
     * WHERE rh.FECHA_EMISION < TO_DATE('12/01/2022','DD/MM/YYYY')
     *   AND rh.FECHA_EMISION BETWEEN TO_DATE(:fechaInicio,'DD/MM/YYYY') AND TO_DATE(:fechaFin,'DD/MM/YYYY')
     *   AND (ub.ID_DEPARTAMENTO = :idDepto OR :idDepto IS NULL)
     *   AND NOT EXISTS (
     *         SELECT 1 FROM PGH_SOLICITUD_PRUEBA_REPRUEBA pr
     *          WHERE pr.ID_CILINDRO_GNV = c.ID_CILINDRO_GNV   -- o ID_CILINDRO_GNC
     *            AND pr.ESTADO = '1'
     *   )
     * ORDER BY DEPARTAMENTO, FECHA_EMISION DESC;
=======
     * RF-03 (REQ-03): STE Preexistentes — Pruebas de hermeticidad pendientes
     *
     * Query base con los JOINs del query global validado.
     * Solo se agregan condiciones dinámicas al WHERE según los filtros.
     *
     * Filtros disponibles:
     *   - idDepartamento       → AND ub.ID_DEPARTAMENTO = :idDepto
     *   - soloSinEjecucion     → AND rpr.FECHA_FIN IS NULL
     *   - fechaUltEjecInicio   → AND rpr.FECHA_FIN >= TO_DATE(:ultEjecIni,'DD/MM/YYYY')
     *   - fechaUltEjecFin      → AND rpr.FECHA_FIN <= TO_DATE(:ultEjecFin,'DD/MM/YYYY')
     *   - soloSinProxima       → AND rpr.FECHA_PROXIMA_PRUEBA IS NULL
     *   - fechaProxInicio      → AND rpr.FECHA_PROXIMA_PRUEBA >= TO_DATE(:proxIni,'DD/MM/YYYY')
     *   - fechaProxFin         → AND rpr.FECHA_PROXIMA_PRUEBA <= TO_DATE(:proxFin,'DD/MM/YYYY')
     *
     * Exclusión mutua:
     *   soloSinEjecucion=true  → no se aplica rango de última ejecución
     *   soloSinProxima=true    → no se aplica rango de próxima prueba
     * =====================================================================
>>>>>>> ac5e893 (siguo-93)
     */
    @Override
    public List<ReporteRf03DTO> findRf03(FiltroReporteHermeticidadDTO filtro) {
        List<ReporteRf03DTO> resultado = new ArrayList<ReporteRf03DTO>();
        try {
<<<<<<< HEAD
            // ------------------------------------------------------------------
            // Parte 1: Compartimientos sin prueba
            // ------------------------------------------------------------------
            StringBuilder sqlTanque = new StringBuilder();
            sqlTanque.append(
                "SELECT DISTINCT ub.NOMBRE AS DEPARTAMENTO, us.CODIGO_OSINERGMIN, us.NOMBRE_UNIDAD, " +
                "       rh.NUMERO_REGISTRO_HIDROCARBURO, rh.FECHA_EMISION, " +
                "       'COMPARTIMIENTO' AS TIPO_EQUIPO, TO_CHAR(cp.ID_COMPARTIMIENTO), TO_CHAR(cp.NUMERO), alm.NUMERO_SERIE " +
                "FROM PGH_COMPARTIMIENTO cp " +
                "INNER JOIN PGH_ALMACENAMIENTO alm ON alm.ID_ALMACENAMIENTO = cp.ID_ALMACENAMIENTO " +
                "INNER JOIN MDI_UNIDAD_SUPERVISADA us ON us.ID_UNIDAD_SUPERVISADA = alm.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_ACTIVIDAD act ON act.ID_ACTIVIDAD = us.ID_ACTIVIDAD " +
                "INNER JOIN MDI_REGISTRO_HIDROCARBURO rh ON rh.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA dir ON dir.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_UBIGEO ub ON ub.ID_DEPARTAMENTO = dir.ID_DEPARTAMENTO AND ub.ID_PROVINCIA = '00' AND ub.ID_DISTRITO = '00' " +
                "LEFT JOIN SIBAD_SOL_PRUEBA_REPRUEBA_VW spp ON cp.ID_COMPARTIMIENTO = spp.ID_COMPARTIMIENTO AND spp.ESTADO NOT IN ('I', 'E', 'C') " +
                "WHERE spp.ID_COMPARTIMIENTO IS NULL " +
                "  AND cp.ESTADO = '1' " +
                "  AND act.CODIGO IN ('050','056', '071', '106', '107') " +
                "  AND alm.Anio_Fabricacion < EXTRACT(YEAR FROM TO_DATE('" + FECHA_VIGENCIA + "','DD/MM/YYYY')) "
            );
            aplicarFiltrosFechaDepto(sqlTanque, filtro);

            String sqlFinal = sqlTanque.toString() + " ORDER BY 1 ASC, 5 DESC ";
            LOG.info("RF-03 SQL: " + sqlFinal);

            Query q = getEm().createNativeQuery(sqlFinal);
            applyQueryParams(q, filtro);
=======
            StringBuilder sql = new StringBuilder();

            // ------------------------------------------------------------------
            // SELECT — columnas del query global validado
            // ------------------------------------------------------------------
            sql.append(
                "SELECT " +
                "    ub.NOMBRE                       AS DEPARTAMENTO, " +
                "    us.CODIGO_OSINERGMIN, " +
                "    us.NOMBRE_UNIDAD, " +
                "    al.ID_ALMACENAMIENTO, " +
                "    co.ID_COMPARTIMIENTO, " +
                "    spr.FECHA_SOLICITUD, " +
                "    al.ANIO_FABRICACION, " +
                "    spr.ID_SOLICITUD_PRUEBA_REPRUEBA, " +
                "    RPR.FECHA_PROXIMA_PRUEBA        AS PROXIMA_PRUEBA_HERMETICIDAD, " +
                "    rpr.FECHA_FIN                   AS ULTIMA_EJECUCION_HERMETICIDAD, " +
                "    (SELECT " +
                "        CASE mc.CODIGO " +
                "            WHEN 'ENE' THEN 1  WHEN 'FEB' THEN 2  WHEN 'MAR' THEN 3 " +
                "            WHEN 'ABR' THEN 4  WHEN 'MAY' THEN 5  WHEN 'JUN' THEN 6 " +
                "            WHEN 'JUL' THEN 7  WHEN 'AGO' THEN 8  WHEN 'SEP' THEN 9 " +
                "            WHEN 'OCT' THEN 10 WHEN 'NOV' THEN 11 WHEN 'DIC' THEN 12 " +
                "        END " +
                "     FROM MDI_MAESTRO_COLUMNA mc " +
                "     WHERE mc.ID_MAESTRO_COLUMNA = al.id_mes_fabricacion " +
                "    )                               AS MES_FABRICACION, " +
                "    CASE " +
                "      WHEN rpr.FECHA_FIN IS NULL AND SYSDATE < TO_DATE('01/09/2026','DD/MM/YYYY') " +
                "        THEN 'SIN PRUEBAS' " +
                "      WHEN rpr.FECHA_FIN IS NULL AND SYSDATE >= TO_DATE('01/09/2026','DD/MM/YYYY') " +
                "        THEN 'NO CUMPLE' " +
                "      WHEN SYSDATE > RPR.FECHA_PROXIMA_PRUEBA " +
                "        THEN 'NO CUMPLE' " +
                "      ELSE '' " +
                "    END                               AS ESTADO_CUMPLIMIENTO, " +
                "    al.NUMERO_SERIE, " +
                "    al.NUMERO                       AS NUMERO_TANQUE, " +
                "    al.FECHA_INSTALACION, " +
                "    al.NOMBRE_FABRICANTE, " +
                "    co.NUMERO                       AS NUMERO_COMPARTIMIENTO, " +
                "    co.CAPACIDAD                    AS CAPACIDAD_COMPARTIMIENTO "
            );

            // ------------------------------------------------------------------
            // FROM + JOINs — exactamente los del query global validado
            // ------------------------------------------------------------------
            sql.append(
                "FROM PGH_ALMACENAMIENTO al " +
                "INNER JOIN PGH_COMPARTIMIENTO co " +
                "        ON al.ID_ALMACENAMIENTO = co.ID_ALMACENAMIENTO " +
                "INNER JOIN MDI_UNIDAD_SUPERVISADA us " +
                "        ON us.ID_UNIDAD_SUPERVISADA = al.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA dir " +
                "        ON dir.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_ACTIVIDAD act " +
                "        ON act.ID_ACTIVIDAD = us.ID_ACTIVIDAD " +
                "INNER JOIN MDI_UBIGEO ub " +
                "        ON ub.ID_DEPARTAMENTO = dir.ID_DEPARTAMENTO " +
                "       AND ub.ID_PROVINCIA = '00' AND ub.ID_DISTRITO = '00' " +
                "INNER JOIN PGH_SOLICITUD_PRUEBA_REPRUEBA spr " +
                "        ON spr.ID_COMPARTIMIENTO = co.ID_COMPARTIMIENTO " +
                "       AND spr.FECHA_SOLICITUD = ( " +
                "               SELECT MAX(spr2.FECHA_SOLICITUD) " +
                "               FROM PGH_SOLICITUD_PRUEBA_REPRUEBA spr2 " +
                "               WHERE spr2.ID_COMPARTIMIENTO = co.ID_COMPARTIMIENTO " +
                "           ) " +
                "LEFT JOIN PGH_RESULTADO_PRUEBA_REPRUEBA rpr " +
                "       ON rpr.ID_SOLICITUD_PRUEBA_REPRUEBA = spr.ID_SOLICITUD_PRUEBA_REPRUEBA "
            );

            // ------------------------------------------------------------------
            // WHERE base — condiciones fijas del query global validado
            // ------------------------------------------------------------------
            sql.append(
                "WHERE co.ESTADO = '1' " +
                "  AND dir.ID_TIPO_DIRECCION IN ( " +
                "        SELECT ID_MAESTRO_COLUMNA FROM ( " +
                "            SELECT mc.ID_MAESTRO_COLUMNA FROM MDI_MAESTRO_COLUMNA mc " +
                "            WHERE mc.CODIGO = 'TDIR02' AND mc.DOMINIO = 'TIPO_DIRECCION' " +
                "        ) WHERE ROWNUM = 1 " +
                "      ) " +
                "  AND act.CODIGO IN ('050','056','071','106','107') " +
                // STE Preexistentes: año+mes de fabricación ANTERIOR a enero 2022 (202201)
                // Si el último día del mes de fabricación es < 12/01/2022 => preexistente
                // Comparamos ANIO*100 + MES_NUM < 202201  (p.ej. dic-2021 = 202112 < 202201)
                "  AND ( " +
                "    al.ANIO_FABRICACION IS NULL " +
                "    OR ( " +
                "      al.ANIO_FABRICACION * 100 + " +
                "      NVL( " +
                "        (SELECT CASE mc2.CODIGO " +
                "                    WHEN 'ENE' THEN 1  WHEN 'FEB' THEN 2  WHEN 'MAR' THEN 3 " +
                "                    WHEN 'ABR' THEN 4  WHEN 'MAY' THEN 5  WHEN 'JUN' THEN 6 " +
                "                    WHEN 'JUL' THEN 7  WHEN 'AGO' THEN 8  WHEN 'SEP' THEN 9 " +
                "                    WHEN 'OCT' THEN 10 WHEN 'NOV' THEN 11 WHEN 'DIC' THEN 12 " +
                "                END " +
                "         FROM MDI_MAESTRO_COLUMNA mc2 " +
                "         WHERE mc2.ID_MAESTRO_COLUMNA = al.id_mes_fabricacion), 0) " +
                "      < 202201 " +
                "    ) " +
                "  ) " +
                // Excluir compartimientos reclasificados como STE nuevos por el área usuaria
                "  AND co.ID_COMPARTIMIENTO NOT IN ( " +
                "        SELECT tt.ID_COMPARTIMIENTO " +
                "        FROM SIGUO_TT_REP_HERMETICIDAD tt " +
                "        WHERE tt.ID_COMPARTIMIENTO IS NOT NULL " +
                "  ) "
            );

            // ------------------------------------------------------------------
            // WHERE dinámico — filtros del REQ-03
            // ------------------------------------------------------------------
            aplicarFiltrosRf03(sql, filtro);

            // ------------------------------------------------------------------
            // ORDER BY
            // ------------------------------------------------------------------
            sql.append("ORDER BY ub.NOMBRE ASC, al.ID_ALMACENAMIENTO, co.ID_COMPARTIMIENTO DESC ");

            String sqlFinal = sql.toString();
            LOG.info("RF-03 SQL: " + sqlFinal);

            Query q = getEm().createNativeQuery(sqlFinal);
            applyQueryParamsRf03(q, filtro);
>>>>>>> ac5e893 (siguo-93)

            @SuppressWarnings("unchecked")
            List<Object[]> rows = q.getResultList();
            for (Object[] row : rows) {
                ReporteRf03DTO dto = new ReporteRf03DTO();
                dto.setDepartamento(toString(row[0]));
                dto.setCodigoOsinergmin(toString(row[1]));
<<<<<<< HEAD
                dto.setRazonSocial(toString(row[2]));
                dto.setNumeroRegistroHidrocarburo(toString(row[3]));
                dto.setFechaEmisionRh(toDate(row[4]));
                dto.setTipoEquipo(toString(row[5]));
                dto.setIdEquipo(toString(row[6]));
                dto.setNumeroEquipo(toString(row[7]));
                dto.setNumeroSerie(toString(row[8]));
=======
                dto.setNombreUnidad(toString(row[2]));
                dto.setIdAlmacenamiento(toString(row[3]));
                dto.setIdCompartimiento(toString(row[4]));
                dto.setFechaSolicitud(toDate(row[5]));
                dto.setAnioFabricacion(toString(row[6]));
                dto.setIdSolicitudPruebaReprueba(toString(row[7]));
                dto.setProximaPruebaHermeticidad(toDate(row[8]));
                dto.setUltimaEjecucionHermeticidad(toDate(row[9]));
                dto.setMesFabricacion(toString(row[10]));
                dto.setEstadoCumplimiento(toString(row[11]));
                dto.setNumeroSerie(toString(row[12]));
                dto.setNumeroTanque(toString(row[13]));
                dto.setFechaInstalacion(toDate(row[14]));
                dto.setNombreFabricante(toString(row[15]));
                dto.setNumeroCompartimiento(toString(row[16]));
                dto.setCapacidadCompartimiento(toString(row[17]));
>>>>>>> ac5e893 (siguo-93)
                resultado.add(dto);
            }
        } catch (Exception e) {
            LOG.error("ReporteHermeticidadDAOImpl.findRf03 - Error: " + e.getMessage(), e);
        }
        return resultado;
    }

<<<<<<< HEAD
=======
    /* =====================================================================
     * RF-04 (REQ-04): STE Nuevos — Posteriores al 12/01/2022.
     *
     * Usa el mismo query global validado que RF-03.
     * Mismo SELECT, mismos JOINs, mismo ESTADO_CUMPLIMIENTO.
     * Los mismos 5 filtros dinámicos del REQ-03 aplican aquí.
     * =====================================================================
     */
>>>>>>> ac5e893 (siguo-93)
    @Override
    public List<ReporteRf04DTO> findRf04(FiltroReporteHermeticidadDTO filtro) {
        List<ReporteRf04DTO> resultado = new ArrayList<ReporteRf04DTO>();
        try {
<<<<<<< HEAD
            StringBuilder sqlTanque = new StringBuilder();
            sqlTanque.append(
                "SELECT DISTINCT ub.NOMBRE AS DEPARTAMENTO, us.CODIGO_OSINERGMIN, us.NOMBRE_UNIDAD, " +
                "       rh.NUMERO_REGISTRO_HIDROCARBURO, " +
                "       'COMPARTIMIENTO' AS TIPO_EQUIPO, TO_CHAR(cp.ID_COMPARTIMIENTO) AS ID_COMPARTIMIENTO, " +
                "       TO_CHAR(cp.NUMERO) AS NUMERO_EQUIPO, alm.NUMERO_SERIE, " +
                "       spp.FECHA_INICIO AS FECHA_ULTIMA_PRUEBA, spp.FECHA_FIN AS FECHA_PROXIMA_PRUEBA, spp.RESULTADO_PRUEBA, " +
                "       CASE " +
                "         WHEN spp.fEcha_solicitud < SYSDATE THEN 'VENCIDO' " +
                "         WHEN spp.fEcha_solicitud BETWEEN SYSDATE AND SYSDATE+90 THEN 'PROXIMO A VENCER' " +
                "         ELSE 'VIGENTE' " +
                "       END AS ESTADO_VEN, " +
                "       spp.fEcha_solicitud as FECHA_PRUEBA " +
                "FROM SIBAD_SOL_PRUEBA_REPRUEBA_VW spp " +
                "INNER JOIN PGH_COMPARTIMIENTO cp ON cp.ID_COMPARTIMIENTO = spp.ID_COMPARTIMIENTO " +
                "INNER JOIN PGH_ALMACENAMIENTO alm ON alm.ID_ALMACENAMIENTO = cp.ID_ALMACENAMIENTO " +
                "INNER JOIN MDI_UNIDAD_SUPERVISADA us ON us.ID_UNIDAD_SUPERVISADA = alm.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_ACTIVIDAD act ON act.ID_ACTIVIDAD = us.ID_ACTIVIDAD " +
                "INNER JOIN MDI_REGISTRO_HIDROCARBURO rh ON rh.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA dir ON dir.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_UBIGEO ub ON ub.ID_DEPARTAMENTO = dir.ID_DEPARTAMENTO AND ub.ID_PROVINCIA = '00' AND ub.ID_DISTRITO = '00' " +
                "WHERE spp.ID_COMPARTIMIENTO IS NOT NULL " +
                "  AND spp.ESTADO NOT IN ('I', 'E', 'C') " +
                "  AND act.CODIGO IN ('050','056', '071', '106', '107') " +
                "  AND alm.Anio_Fabricacion >= EXTRACT(YEAR FROM TO_DATE('" + FECHA_VIGENCIA + "','DD/MM/YYYY')) "
            );
            aplicarFiltrosProxPrueba(sqlTanque, filtro);
            sqlTanque.append(
                "  AND spp.fEcha_solicitud = ( " +
                "      SELECT MAX(spp2.fEcha_solicitud) " +
                "      FROM SIBAD_SOL_PRUEBA_REPRUEBA_VW spp2 " +
                "      WHERE spp2.ID_COMPARTIMIENTO = spp.ID_COMPARTIMIENTO " +
                "  ) "
            );

            String sqlFinal = sqlTanque.toString() + " ORDER BY 1 ASC, 10 ASC ";
            LOG.info("RF-04 SQL: " + sqlFinal);

            Query q = getEm().createNativeQuery(sqlFinal);
            applyQueryParams(q, filtro);
=======
            StringBuilder sql = new StringBuilder();

            // ------------------------------------------------------------------
            // SELECT — igual al query global validado (mismo que RF-03)
            // ------------------------------------------------------------------
            sql.append(
                "SELECT " +
                "    ub.NOMBRE                       AS DEPARTAMENTO, " +
                "    us.CODIGO_OSINERGMIN, " +
                "    us.NOMBRE_UNIDAD, " +
                "    al.ID_ALMACENAMIENTO, " +
                "    co.ID_COMPARTIMIENTO, " +
                "    spr.FECHA_SOLICITUD, " +
                "    al.ANIO_FABRICACION, " +
                "    spr.ID_SOLICITUD_PRUEBA_REPRUEBA, " +
                "    RPR.FECHA_PROXIMA_PRUEBA        AS PROXIMA_PRUEBA_HERMETICIDAD, " +
                "    rpr.FECHA_FIN                   AS ULTIMA_EJECUCION_HERMETICIDAD, " +
                "    (SELECT " +
                "        CASE mc.CODIGO " +
                "            WHEN 'ENE' THEN 1  WHEN 'FEB' THEN 2  WHEN 'MAR' THEN 3 " +
                "            WHEN 'ABR' THEN 4  WHEN 'MAY' THEN 5  WHEN 'JUN' THEN 6 " +
                "            WHEN 'JUL' THEN 7  WHEN 'AGO' THEN 8  WHEN 'SEP' THEN 9 " +
                "            WHEN 'OCT' THEN 10 WHEN 'NOV' THEN 11 WHEN 'DIC' THEN 12 " +
                "        END " +
                "     FROM MDI_MAESTRO_COLUMNA mc " +
                "     WHERE mc.ID_MAESTRO_COLUMNA = al.id_mes_fabricacion " +
                "    )                               AS MES_FABRICACION, " +
                "    CASE " +
                "      WHEN rpr.FECHA_FIN IS NULL AND SYSDATE < TO_DATE('01/09/2026','DD/MM/YYYY') " +
                "        THEN 'SIN PRUEBAS' " +
                "      WHEN rpr.FECHA_FIN IS NULL AND SYSDATE >= TO_DATE('01/09/2026','DD/MM/YYYY') " +
                "        THEN 'NO CUMPLE' " +
                "      WHEN SYSDATE > RPR.FECHA_PROXIMA_PRUEBA " +
                "        THEN 'NO CUMPLE' " +
                "      ELSE '' " +
                "    END                               AS ESTADO_CUMPLIMIENTO, " +
                "    al.NUMERO_SERIE, " +
                "    al.NUMERO                       AS NUMERO_TANQUE, " +
                "    al.FECHA_INSTALACION, " +
                "    al.NOMBRE_FABRICANTE, " +
                "    co.NUMERO                       AS NUMERO_COMPARTIMIENTO, " +
                "    co.CAPACIDAD                    AS CAPACIDAD_COMPARTIMIENTO "
            );

            // ------------------------------------------------------------------
            // FROM + JOINs — exactamente los del query global validado
            // ------------------------------------------------------------------
            sql.append(
                "FROM PGH_ALMACENAMIENTO al " +
                "INNER JOIN PGH_COMPARTIMIENTO co " +
                "        ON al.ID_ALMACENAMIENTO = co.ID_ALMACENAMIENTO " +
                "INNER JOIN MDI_UNIDAD_SUPERVISADA us " +
                "        ON us.ID_UNIDAD_SUPERVISADA = al.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA dir " +
                "        ON dir.ID_UNIDAD_SUPERVISADA = us.ID_UNIDAD_SUPERVISADA " +
                "INNER JOIN MDI_ACTIVIDAD act " +
                "        ON act.ID_ACTIVIDAD = us.ID_ACTIVIDAD " +
                "INNER JOIN MDI_UBIGEO ub " +
                "        ON ub.ID_DEPARTAMENTO = dir.ID_DEPARTAMENTO " +
                "       AND ub.ID_PROVINCIA = '00' AND ub.ID_DISTRITO = '00' " +
                "INNER JOIN PGH_SOLICITUD_PRUEBA_REPRUEBA spr " +
                "        ON spr.ID_COMPARTIMIENTO = co.ID_COMPARTIMIENTO " +
                "       AND spr.FECHA_SOLICITUD = ( " +
                "               SELECT MAX(spr2.FECHA_SOLICITUD) " +
                "               FROM PGH_SOLICITUD_PRUEBA_REPRUEBA spr2 " +
                "               WHERE spr2.ID_COMPARTIMIENTO = co.ID_COMPARTIMIENTO " +
                "           ) " +
                "LEFT JOIN PGH_RESULTADO_PRUEBA_REPRUEBA rpr " +
                "       ON rpr.ID_SOLICITUD_PRUEBA_REPRUEBA = spr.ID_SOLICITUD_PRUEBA_REPRUEBA "
            );

            // ------------------------------------------------------------------
            // WHERE base — condiciones fijas del query global validado
            // ------------------------------------------------------------------
            sql.append(
                "WHERE co.ESTADO = '1' " +
                "  AND dir.ID_TIPO_DIRECCION IN ( " +
                "        SELECT ID_MAESTRO_COLUMNA FROM ( " +
                "            SELECT mc.ID_MAESTRO_COLUMNA FROM MDI_MAESTRO_COLUMNA mc " +
                "            WHERE mc.CODIGO = 'TDIR02' AND mc.DOMINIO = 'TIPO_DIRECCION' " +
                "        ) WHERE ROWNUM = 1 " +
                "      ) " +
                "  AND act.CODIGO IN ('050','056','071','106','107') " +
                // STE Nuevos: año+mes de fabricación en enero 2022 o posterior (202201)
                // Cualquier mes de 2022 tiene su último día > 12/01/2022 => es NUEVO
                // O bien: reclasificados por el área usuaria via SIGUO_TT_REP_HERMETICIDAD
                "  AND ( " +
                "    ( " +
                "      al.ANIO_FABRICACION IS NOT NULL " +
                "      AND ( " +
                "        al.ANIO_FABRICACION * 100 + " +
                "        NVL( " +
                "          (SELECT CASE mc2.CODIGO " +
                "                      WHEN 'ENE' THEN 1  WHEN 'FEB' THEN 2  WHEN 'MAR' THEN 3 " +
                "                      WHEN 'ABR' THEN 4  WHEN 'MAY' THEN 5  WHEN 'JUN' THEN 6 " +
                "                      WHEN 'JUL' THEN 7  WHEN 'AGO' THEN 8  WHEN 'SEP' THEN 9 " +
                "                      WHEN 'OCT' THEN 10 WHEN 'NOV' THEN 11 WHEN 'DIC' THEN 12 " +
                "                  END " +
                "           FROM MDI_MAESTRO_COLUMNA mc2 " +
                "           WHERE mc2.ID_MAESTRO_COLUMNA = al.id_mes_fabricacion), 0) " +
                "        >= 202201 " +
                "      ) " +
                "    ) " +
                "    OR co.ID_COMPARTIMIENTO IN ( " +
                "        SELECT tt.ID_COMPARTIMIENTO " +
                "        FROM SIGUO_TT_REP_HERMETICIDAD tt " +
                "        WHERE tt.ID_COMPARTIMIENTO IS NOT NULL " +
                "    ) " +
                "  ) "
            );

            // ------------------------------------------------------------------
            // WHERE dinámico — mismos filtros que RF-03
            // ------------------------------------------------------------------
            aplicarFiltrosRf03(sql, filtro);

            // ------------------------------------------------------------------
            // ORDER BY
            // ------------------------------------------------------------------
            sql.append("ORDER BY ub.NOMBRE ASC, al.ID_ALMACENAMIENTO, co.ID_COMPARTIMIENTO DESC ");

            String sqlFinal = sql.toString();
            LOG.info("RF-04 SQL: " + sqlFinal);

            Query q = getEm().createNativeQuery(sqlFinal);
            applyQueryParamsRf03(q, filtro);
>>>>>>> ac5e893 (siguo-93)

            @SuppressWarnings("unchecked")
            List<Object[]> rows = q.getResultList();
            for (Object[] row : rows) {
                ReporteRf04DTO dto = new ReporteRf04DTO();
                dto.setDepartamento(toString(row[0]));
                dto.setCodigoOsinergmin(toString(row[1]));
<<<<<<< HEAD
                dto.setRazonSocial(toString(row[2]));
                dto.setNumeroRegistroHidrocarburo(toString(row[3]));
                dto.setTipoEquipo(toString(row[4]));
                dto.setIdEquipo(toString(row[5]));
                dto.setNumeroEquipo(toString(row[6]));
                dto.setNumeroSerie(toString(row[7]));
                dto.setFechaUltimaPrueba(toDate(row[8]));
                dto.setFechaProximaPrueba(toDate(row[9]));
                dto.setResultadoPrueba(toString(row[10]));
                dto.setEstadoVencimiento(toString(row[11]));
                dto.setFechaPrueba(toDate(row[12]));
=======
                dto.setNombreUnidad(toString(row[2]));
                dto.setIdAlmacenamiento(toString(row[3]));
                dto.setIdCompartimiento(toString(row[4]));
                dto.setFechaSolicitud(toDate(row[5]));
                dto.setAnioFabricacion(toString(row[6]));
                dto.setIdSolicitudPruebaReprueba(toString(row[7]));
                dto.setProximaPruebaHermeticidad(toDate(row[8]));
                dto.setUltimaEjecucionHermeticidad(toDate(row[9]));
                dto.setMesFabricacion(toString(row[10]));
                dto.setEstadoCumplimiento(toString(row[11]));
                dto.setNumeroSerie(toString(row[12]));
                dto.setNumeroTanque(toString(row[13]));
                dto.setFechaInstalacion(toDate(row[14]));
                dto.setNombreFabricante(toString(row[15]));
                dto.setNumeroCompartimiento(toString(row[16]));
                dto.setCapacidadCompartimiento(toString(row[17]));
>>>>>>> ac5e893 (siguo-93)
                resultado.add(dto);
            }
        } catch (Exception e) {
            LOG.error("ReporteHermeticidadDAOImpl.findRf04 - Error: " + e.getMessage(), e);
        }
        return resultado;
    }

    // -----------------------------------------------------------------------
<<<<<<< HEAD
    // Helpers privados
    // -----------------------------------------------------------------------

    /** Agrega condiciones de rango de fecha de emisión del RH y departamento (RF-03). */
    private void aplicarFiltrosFechaDepto(StringBuilder sql, FiltroReporteHermeticidadDTO filtro) {
        if (filtro.getFechaInicio() != null && filtro.getFechaFin() != null) {
            sql.append("AND alm.Anio_Fabricacion BETWEEN EXTRACT(YEAR FROM TO_DATE(:fechaInicio,'DD/MM/YYYY')) " +
                       "                         AND EXTRACT(YEAR FROM TO_DATE(:fechaFin,'DD/MM/YYYY')) ");
        }
        if (filtro.getIdDepartamento() != null && !filtro.getIdDepartamento().isEmpty()) {
            sql.append("AND ub.ID_DEPARTAMENTO = :idDepto ");
        }
    }

    /** Agrega condiciones de rango sobre FECHA_PROG_PROX_PRUEBA y departamento (RF-04). */
    private void aplicarFiltrosProxPrueba(StringBuilder sql, FiltroReporteHermeticidadDTO filtro) {
        if (filtro.getFechaInicio() != null && filtro.getFechaFin() != null) {
            sql.append("AND alm.Anio_Fabricacion BETWEEN EXTRACT(YEAR FROM TO_DATE(:fechaInicio,'DD/MM/YYYY')) " +
                       "                         AND EXTRACT(YEAR FROM TO_DATE(:fechaFin,'DD/MM/YYYY')) ");
        }
        if (filtro.getIdDepartamento() != null && !filtro.getIdDepartamento().isEmpty()) {
            sql.append("AND ub.ID_DEPARTAMENTO = :idDepto ");
        }
    }

    private void applyQueryParams(Query q, FiltroReporteHermeticidadDTO filtro) {
        if (filtro.getFechaInicio() != null && filtro.getFechaFin() != null) {
            q.setParameter("fechaInicio", sdf.format(filtro.getFechaInicio()));
            q.setParameter("fechaFin",    sdf.format(filtro.getFechaFin()));
        }
        if (filtro.getIdDepartamento() != null && !filtro.getIdDepartamento().isEmpty()) {
            q.setParameter("idDepto", filtro.getIdDepartamento());
        }
    }

=======
    // Helpers privados — RF-03 (REQ-03)
    // -----------------------------------------------------------------------

    /**
     * Agrega condiciones dinámicas al WHERE para los filtros del REQ-03.
     * Los JOINs del query base NO se modifican.
     *
     * Reglas de exclusión mutua:
     *  - soloSinEjecucion=true  → AND rpr.FECHA_FIN IS NULL (ignora rango ejecución)
     *  - soloSinProxima=true    → AND rpr.FECHA_PROXIMA_PRUEBA IS NULL (ignora rango próxima)
     */
    private void aplicarFiltrosRf03(StringBuilder sql, FiltroReporteHermeticidadDTO filtro) {
        // Filtro 1: Departamento
        if (filtro.getIdDepartamento() != null && !filtro.getIdDepartamento().isEmpty()) {
            sql.append("  AND ub.ID_DEPARTAMENTO = :idDepto ");
        }

        // Filtro 2/3: Última ejecución hermeticidad (rpr.FECHA_FIN)
        if (filtro.isSoloSinEjecucion()) {
            sql.append("  AND rpr.FECHA_FIN IS NULL ");
        } else {
            if (filtro.getFechaUltEjecInicio() != null) {
                sql.append("  AND rpr.FECHA_FIN >= TO_DATE(:ultEjecIni,'DD/MM/YYYY') ");
            }
            if (filtro.getFechaUltEjecFin() != null) {
                sql.append("  AND rpr.FECHA_FIN <= TO_DATE(:ultEjecFin,'DD/MM/YYYY') ");
            }
        }

        // Filtro 4/5: Próxima prueba hermeticidad (rpr.FECHA_PROXIMA_PRUEBA)
        if (filtro.isSoloSinProxima()) {
            sql.append("  AND rpr.FECHA_PROXIMA_PRUEBA IS NULL ");
        } else {
            if (filtro.getFechaProxInicio() != null) {
                sql.append("  AND rpr.FECHA_PROXIMA_PRUEBA >= TO_DATE(:proxIni,'DD/MM/YYYY') ");
            }
            if (filtro.getFechaProxFin() != null) {
                sql.append("  AND rpr.FECHA_PROXIMA_PRUEBA <= TO_DATE(:proxFin,'DD/MM/YYYY') ");
            }
        }
    }

    /**
     * Enlaza los parámetros nombrados generados por aplicarFiltrosRf03().
     */
    private void applyQueryParamsRf03(Query q, FiltroReporteHermeticidadDTO filtro) {
        if (filtro.getIdDepartamento() != null && !filtro.getIdDepartamento().isEmpty()) {
            q.setParameter("idDepto", filtro.getIdDepartamento());
        }
        if (!filtro.isSoloSinEjecucion()) {
            if (filtro.getFechaUltEjecInicio() != null) {
                q.setParameter("ultEjecIni", sdf.format(filtro.getFechaUltEjecInicio()));
            }
            if (filtro.getFechaUltEjecFin() != null) {
                q.setParameter("ultEjecFin", sdf.format(filtro.getFechaUltEjecFin()));
            }
        }
        if (!filtro.isSoloSinProxima()) {
            if (filtro.getFechaProxInicio() != null) {
                q.setParameter("proxIni", sdf.format(filtro.getFechaProxInicio()));
            }
            if (filtro.getFechaProxFin() != null) {
                q.setParameter("proxFin", sdf.format(filtro.getFechaProxFin()));
            }
        }
    }

    // Helpers obsoletos del RF-04 original eliminados.
    // RF-04 ahora reutiliza aplicarFiltrosRf03() y applyQueryParamsRf03().

    // -----------------------------------------------------------------------
    // Utilidades
    // -----------------------------------------------------------------------

>>>>>>> ac5e893 (siguo-93)
    private String toString(Object o) {
        return o != null ? o.toString() : null;
    }

    private java.util.Date toDate(Object o) {
        if (o == null) return null;
        if (o instanceof java.util.Date) return (java.util.Date) o;
        return null;
    }
}
