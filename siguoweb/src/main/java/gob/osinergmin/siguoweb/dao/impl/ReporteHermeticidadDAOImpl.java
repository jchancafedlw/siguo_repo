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
 *
 * NOTA IMPORTANTE SOBRE COLUMNAS DE CILINDROS:
 *   La tabla PGH_SOLICITUD_PRUEBA_REPRUEBA puede contener la columna
 *   ID_CILINDRO_GNV o ID_CILINDRO_GNC según el esquema de BD destino.
 *   Ajustar el nombre de la columna en las queries nativas según corresponda.
 *   En el SQL tentativo se usa ID_CILINDRO_GNV; cambiar a ID_CILINDRO_GNC si aplica.
 */
@Repository("ReporteHermeticidadDAO")
@Transactional
public class ReporteHermeticidadDAOImpl extends BaseDAOImpl implements ReporteHermeticidadDAO {

    private static final Logger LOG = LoggerFactory.getLogger(ReporteHermeticidadDAOImpl.class);

    private static final String FECHA_VIGENCIA = "12/01/2022";
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    /* =====================================================================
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
     */
    @Override
    public List<ReporteRf03DTO> findRf03(FiltroReporteHermeticidadDTO filtro) {
        List<ReporteRf03DTO> resultado = new ArrayList<ReporteRf03DTO>();
        try {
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

            @SuppressWarnings("unchecked")
            List<Object[]> rows = q.getResultList();
            for (Object[] row : rows) {
                ReporteRf03DTO dto = new ReporteRf03DTO();
                dto.setDepartamento(toString(row[0]));
                dto.setCodigoOsinergmin(toString(row[1]));
                dto.setRazonSocial(toString(row[2]));
                dto.setNumeroRegistroHidrocarburo(toString(row[3]));
                dto.setFechaEmisionRh(toDate(row[4]));
                dto.setTipoEquipo(toString(row[5]));
                dto.setIdEquipo(toString(row[6]));
                dto.setNumeroEquipo(toString(row[7]));
                dto.setNumeroSerie(toString(row[8]));
                resultado.add(dto);
            }
        } catch (Exception e) {
            LOG.error("ReporteHermeticidadDAOImpl.findRf03 - Error: " + e.getMessage(), e);
        }
        return resultado;
    }

    @Override
    public List<ReporteRf04DTO> findRf04(FiltroReporteHermeticidadDTO filtro) {
        List<ReporteRf04DTO> resultado = new ArrayList<ReporteRf04DTO>();
        try {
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

            @SuppressWarnings("unchecked")
            List<Object[]> rows = q.getResultList();
            for (Object[] row : rows) {
                ReporteRf04DTO dto = new ReporteRf04DTO();
                dto.setDepartamento(toString(row[0]));
                dto.setCodigoOsinergmin(toString(row[1]));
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
                resultado.add(dto);
            }
        } catch (Exception e) {
            LOG.error("ReporteHermeticidadDAOImpl.findRf04 - Error: " + e.getMessage(), e);
        }
        return resultado;
    }

    // -----------------------------------------------------------------------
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

    private String toString(Object o) {
        return o != null ? o.toString() : null;
    }

    private java.util.Date toDate(Object o) {
        if (o == null) return null;
        if (o instanceof java.util.Date) return (java.util.Date) o;
        return null;
    }
}
