package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.FiltroReporteHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.ReporteRf03DTO;
import gob.osinergmin.siguoweb.dto.ReporteRf04DTO;

/**
 * DAO para generar los reportes RF-03 y RF-04 de hermeticidad.
 */
public interface ReporteHermeticidadDAO {

    /**
     * RF-03: Registros (RH emitidos antes del 12/01/2022) cuyos tanques/cilindros
     * NO cuentan con ninguna prueba de hermeticidad registrada.
     * Filtros: departamento y rango de FECHA_EMISION del RH.
     */
    List<ReporteRf03DTO> findRf03(FiltroReporteHermeticidadDTO filtro);

    /**
     * RF-04: Tanques/cilindros que YA tienen prueba posterior al 12/01/2022
     * y están próximos a vencer (o ya vencidos).
     * Filtros: departamento y rango de fecha de la próxima prueba.
     */
    List<ReporteRf04DTO> findRf04(FiltroReporteHermeticidadDTO filtro);
}
