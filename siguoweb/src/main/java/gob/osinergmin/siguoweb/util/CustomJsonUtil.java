package gob.osinergmin.siguoweb.util;

import gob.osinergmin.siguoweb.dto.ConsultaRicDTO;
import gob.osinergmin.siguoweb.dto.ExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.NivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.util.jqgrid.JqGridDataDTO;
import gob.osinergmin.siguoweb.util.jqgrid.JqGridDataRowDTO;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;

public final class CustomJsonUtil extends JsonUtil {
	
	private static final DateFormat DTF = DateUtil.getDateTimeFormatter();
	
	public static String buildJSONNivelesExistenciaCombustibles(List<NivelExistenciaCombustibleDTO> lista, Long totalRecords, Integer page, Integer recordsPerPage) {
        try {
        	long numRecords = totalRecords.intValue();
        	long numPages = 0;
            if (numRecords > 0) {
                if (numRecords % recordsPerPage == 0) {
                    numPages = numRecords / recordsPerPage;
                } else {
                    numPages = (numRecords / recordsPerPage) + 1;
                }
            }

            List<JqGridDataRowDTO> rows = new ArrayList<JqGridDataRowDTO>();
            JqGridDataRowDTO row = null;
            List<String> cells = null;
            for(NivelExistenciaCombustibleDTO dto : lista){
                row = new JqGridDataRowDTO();
                row.setId(dto.getIdNivelExistenciaCombustible().toString());
                
                cells = new ArrayList<String>();	
                cells.add(dto.getIdNivelExistenciaCombustible().toString());
                cells.add(dto.getNombreTipoNivelExistenciaCombustibleMaestro());
                cells.add(!dto.getNombreUbigeo().equals("")?dto.getNombreUbigeo():!dto.getNombreZonaGeografica().equals("")?dto.getNombreZonaGeografica():dto.getCodigoNombreUnidadSupervisada());
                cells.add(dto.getNombreProducto());
                cells.add(dto.getNombreComponenteAlmacenamiento());
                cells.add(dto.getEstadoNivelExistenciaCombustible());
                cells.add(dto.getNombreEstadoNivelExistenciaCombustible());
                row.setCell(cells);
                rows.add(row);
            }

            JqGridDataDTO dataDTO = new JqGridDataDTO(page, numPages, numRecords, rows);
            return convertObjectToJSON(dataDTO);
        } catch (Exception ex) {
        	logger.error("No se puede convertir a JSON el listado de Niveles de Existencia de Combustibles", ex);
            return null;
        }
    }
	
	public static String buildJSONConsultaRegistrosDiarios(List<ConsultaRicDTO> lista, Long totalRecords, Integer page, Integer recordsPerPage) {
        try {
        	long numRecords = totalRecords.intValue();
        	long numPages = 0;
            if (numRecords > 0) {
                if (numRecords % recordsPerPage == 0) {
                    numPages = numRecords / recordsPerPage;
                } else {
                    numPages = (numRecords / recordsPerPage) + 1;
                }
            }

            List<JqGridDataRowDTO> rows = new ArrayList<JqGridDataRowDTO>();
            JqGridDataRowDTO row = null;
            List<String> cells = null;
            DecimalFormatSymbols dfs = new DecimalFormatSymbols();
            dfs.setDecimalSeparator('.');
            dfs.setGroupingSeparator(',');
            DecimalFormat nf = new DecimalFormat("###,###,###,###,###,##0.00", dfs);
            for(ConsultaRicDTO dto : lista){
                row = new JqGridDataRowDTO();
                row.setId(dto.getIdHistorialRegistroDiarioInventarioCombustibles().toString());
                
                cells = new ArrayList<String>();	
                cells.add(dto.getIdHistorialRegistroDiarioInventarioCombustibles().toString());
                cells.add(dto.getCodigoOsinergminUnidadSupervisada() + " - " + dto.getNombreUnidadSupervisada());
                cells.add(dto.getNombreProducto());
                cells.add(dto.getNombreComponenteAlmacenamiento());
                cells.add(dto.getPeriodoRegistroDiarioInventarioCombustibles());
                cells.add(dto.getNombreTipoCanalMaestro());
                cells.add(dto.getNombreTipoOperacionMaestro());
                cells.add(DTF.format(dto.getFechaCorteRegistroDiarioInventarioCombustibles()));
                cells.add(DTF.format(dto.getFechaRegistroDiarioInventarioCombustibles()));
                cells.add(dto.getUsuarioRegistroDiarioInventarioCombustibles());
                cells.add(nf.format(dto.getExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getComprasRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getVentasRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getExistenciaTeoricaActualRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getExistenciaFisicaActualRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getDiferenciaExistenciasRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getDevolucionesRegistroDiarioInventarioCombustibles()));
                cells.add(dto.getObservacionesHistorialRegistroDiarioInventarioCombustibles()!=null?dto.getObservacionesHistorialRegistroDiarioInventarioCombustibles():"");
                cells.add(dto.getNumeroCorreccionesRegistroDiarioInventarioCombustibles().toString());
                cells.add(dto.getNumeroRho()!=null?dto.getNumeroRho():"");
                cells.add(dto.getNombreVigenteHistorialRegistroDiarioInventarioCombustibles());
                cells.add(dto.getNombreEstadoHistorialRegistroDiarioInventarioCombustibles());
                row.setCell(cells);
                rows.add(row);
            }

            JqGridDataDTO dataDTO = new JqGridDataDTO(page, numPages, numRecords, rows);
            return convertObjectToJSON(dataDTO);
        } catch (Exception ex) {
        	logger.error("No se puede convertir a JSON el listado de Consulta de Registros diarios", ex);
            return null;
        }
    }
	
	public static String buildJSONRegistrosHoraCorteFueraRango(List<ConsultaRicDTO> lista, Long totalRecords, Integer page, Integer recordsPerPage) {
        try {
        	long numRecords = totalRecords.intValue();
        	long numPages = 0;
            if (numRecords > 0) {
                if (numRecords % recordsPerPage == 0) {
                    numPages = numRecords / recordsPerPage;
                } else {
                    numPages = (numRecords / recordsPerPage) + 1;
                }
            }

            List<JqGridDataRowDTO> rows = new ArrayList<JqGridDataRowDTO>();
            JqGridDataRowDTO row = null;
            List<String> cells = null;
            DecimalFormatSymbols dfs = new DecimalFormatSymbols();
            dfs.setDecimalSeparator('.');
            dfs.setGroupingSeparator(',');
            DecimalFormat nf = new DecimalFormat("###,###,###,###,###,##0.00", dfs);
            for(ConsultaRicDTO dto : lista){
                row = new JqGridDataRowDTO();
                row.setId(dto.getIdRegistroDiarioInventarioCombustibles().toString());
                
                cells = new ArrayList<String>();	
                cells.add(dto.getIdRegistroDiarioInventarioCombustibles().toString());
                cells.add(dto.getCodigoOsinergminUnidadSupervisada() + " - " + dto.getNombreUnidadSupervisada());
                cells.add(dto.getNombreProducto());
                cells.add(dto.getNombreComponenteAlmacenamiento());
                cells.add(dto.getPeriodoRegistroDiarioInventarioCombustibles());
                cells.add(dto.getNombreTipoCanalMaestro());
                cells.add(DTF.format(dto.getFechaCorteRegistroDiarioInventarioCombustibles()));
                cells.add(DTF.format(dto.getFechaRegistroDiarioInventarioCombustibles()));
                cells.add(dto.getUsuarioRegistroDiarioInventarioCombustibles());
                cells.add(nf.format(dto.getExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getComprasRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getVentasRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getExistenciaTeoricaActualRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getExistenciaFisicaActualRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getDiferenciaExistenciasRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getDevolucionesRegistroDiarioInventarioCombustibles()));
                cells.add(dto.getObservacionesRegistroDiarioInventarioCombustibles()!=null?dto.getObservacionesRegistroDiarioInventarioCombustibles():"");
                cells.add(dto.getNumeroCorreccionesRegistroDiarioInventarioCombustibles().toString());
                cells.add(dto.getNumeroRho()!=null?dto.getNumeroRho():"");
                row.setCell(cells);
                rows.add(row);
            }

            JqGridDataDTO dataDTO = new JqGridDataDTO(page, numPages, numRecords, rows);
            return convertObjectToJSON(dataDTO);
        } catch (Exception ex) {
        	logger.error("No se puede convertir a JSON el listado de Registros realizados con hora de corte fuera de rango", ex);
            return null;
        }
    }
	
	public static String buildJSONRankingModificacionesRic(List<ConsultaRicDTO> lista, Long totalRecords, Integer page, Integer recordsPerPage) {
        try {
        	long numRecords = totalRecords.intValue();
        	long numPages = 0;
            if (numRecords > 0) {
                if (numRecords % recordsPerPage == 0) {
                    numPages = numRecords / recordsPerPage;
                } else {
                    numPages = (numRecords / recordsPerPage) + 1;
                }
            }

            List<JqGridDataRowDTO> rows = new ArrayList<JqGridDataRowDTO>();
            JqGridDataRowDTO row = null;
            List<String> cells = null;
            for(ConsultaRicDTO dto : lista){
            	row = new JqGridDataRowDTO();
                row.setId(dto.getIdUnidadSupervisada().toString());
                
                cells = new ArrayList<String>();	
                cells.add(dto.getIdUnidadSupervisada().toString());
                cells.add(dto.getCodigoOsinergminUnidadSupervisada() + " - " + dto.getNombreUnidadSupervisada());
                cells.add(dto.getIdProducto()!=null?dto.getIdProducto().toString():"");
                cells.add(dto.getNombreProducto());
                cells.add(dto.getNumeroModificacionesRegistroDiarioInventarioCombustibles().toString());
                row.setCell(cells);
                rows.add(row);
            }

            JqGridDataDTO dataDTO = new JqGridDataDTO(page, numPages, numRecords, rows);
            return convertObjectToJSON(dataDTO);
        } catch (Exception ex) {
        	logger.error("No se puede convertir a JSON el listado del Ranking de modificaciones en el RIC", ex);
            return null;
        }
    }
	
	public static String buildJSONRankingMensajesConfirmacionHoraCorteRic(List<ConsultaRicDTO> lista, Long totalRecords, Integer page, Integer recordsPerPage) {
        try {
        	long numRecords = totalRecords.intValue();
        	long numPages = 0;
            if (numRecords > 0) {
                if (numRecords % recordsPerPage == 0) {
                    numPages = numRecords / recordsPerPage;
                } else {
                    numPages = (numRecords / recordsPerPage) + 1;
                }
            }

            List<JqGridDataRowDTO> rows = new ArrayList<JqGridDataRowDTO>();
            JqGridDataRowDTO row = null;
            List<String> cells = null;
            for(ConsultaRicDTO dto : lista){
                row = new JqGridDataRowDTO();
                row.setId(dto.getIdConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada().toString());
                
                cells = new ArrayList<String>();	
                cells.add(dto.getIdConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada().toString());
                cells.add(dto.getCodigoOsinergminUnidadSupervisada() + " - " + dto.getNombreUnidadSupervisada());
                cells.add(dto.getNumeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada().toString());
                cells.add(dto.getNumeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada().toString());
                row.setCell(cells);
                rows.add(row);
            }

            JqGridDataDTO dataDTO = new JqGridDataDTO(page, numPages, numRecords, rows);
            return convertObjectToJSON(dataDTO);
        } catch (Exception ex) {
        	logger.error("No se puede convertir a JSON el listado del Ranking de mensajes de confirmación de hora de corte en el RIC", ex);
            return null;
        }
    }
	
	public static String buildJSONModificacionesCapacidadCompraScop(List<ConsultaRicDTO> lista, Long totalRecords, Integer page, Integer recordsPerPage) {
        try {
        	long numRecords = totalRecords.intValue();
        	long numPages = 0;
            if (numRecords > 0) {
                if (numRecords % recordsPerPage == 0) {
                    numPages = numRecords / recordsPerPage;
                } else {
                    numPages = (numRecords / recordsPerPage) + 1;
                }
            }

            List<JqGridDataRowDTO> rows = new ArrayList<JqGridDataRowDTO>();
            JqGridDataRowDTO row = null;
            List<String> cells = null;
            for(ConsultaRicDTO dto : lista){
                row = new JqGridDataRowDTO();
                row.setId(dto.getIdCausalBloqueoCapacidadCompraScop().toString());
                
                cells = new ArrayList<String>();	
                cells.add(dto.getIdCausalBloqueoCapacidadCompraScop().toString());
                cells.add(dto.getCodigoOsinergminUnidadSupervisada() + " - " + dto.getNombreUnidadSupervisada());
                cells.add(dto.getNombreProducto());
                cells.add(dto.getNombreComponenteAlmacenamiento());
                cells.add(dto.getFechaCorteRegistroDiarioInventarioCombustiblesString());
                cells.add(dto.getTipoOperacionModificacionCapacidadCompraScop());
                cells.add(dto.getFechaOperacionModificacionCapacidadCompraScopString());
                cells.add(dto.getCapacidadImplicadaOperacionModificacionCapacidadCompraScopString());
                cells.add(dto.getEstadoCausalBloqueoCapacidadCompraScop());
                cells.add(dto.getEstadoOperacionModificacionCapacidadCompraScop());
                row.setCell(cells);
                rows.add(row);
            }

            JqGridDataDTO dataDTO = new JqGridDataDTO(page, numPages, numRecords, rows);
            return convertObjectToJSON(dataDTO);
        } catch (Exception ex) {
        	logger.error("No se puede convertir a JSON el listado de las Modificaciones de capacidad de compra en el SCOP", ex);
            return null;
        }
    }
	
	public static String buildJSONRegistrosDiariosInventarioCombustiblesRankingModificacionesRic(List<ConsultaRicDTO> lista, Long totalRecords, Integer page, Integer recordsPerPage) {
        try {
        	long numRecords = totalRecords.intValue();
        	long numPages = 0;
            if (numRecords > 0) {
                if (numRecords % recordsPerPage == 0) {
                    numPages = numRecords / recordsPerPage;
                } else {
                    numPages = (numRecords / recordsPerPage) + 1;
                }
            }

            List<JqGridDataRowDTO> rows = new ArrayList<JqGridDataRowDTO>();
            JqGridDataRowDTO row = null;
            List<String> cells = null;
            DecimalFormatSymbols dfs = new DecimalFormatSymbols();
            dfs.setDecimalSeparator('.');
            dfs.setGroupingSeparator(',');
            DecimalFormat nf = new DecimalFormat("###,###,###,###,###,##0.00", dfs);
            for(ConsultaRicDTO dto : lista){
                row = new JqGridDataRowDTO();
                row.setId(dto.getIdHistorialRegistroDiarioInventarioCombustibles().toString());
                
                cells = new ArrayList<String>();	
                cells.add(dto.getIdHistorialRegistroDiarioInventarioCombustibles().toString());
                cells.add(dto.getCodigoOsinergminUnidadSupervisada() + " - " + dto.getNombreUnidadSupervisada());
                cells.add(dto.getNombreProducto());
                cells.add(dto.getNombreComponenteAlmacenamiento());
                cells.add(dto.getPeriodoRegistroDiarioInventarioCombustibles());
                cells.add(dto.getNombreTipoCanalMaestro());
                cells.add(dto.getNombreTipoOperacionMaestro());
                cells.add(DTF.format(dto.getFechaCorteRegistroDiarioInventarioCombustibles()));
                cells.add(DTF.format(dto.getFechaRegistroDiarioInventarioCombustibles()));
                cells.add(dto.getUsuarioRegistroDiarioInventarioCombustibles());
                cells.add(nf.format(dto.getExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getComprasRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getVentasRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getExistenciaTeoricaActualRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getExistenciaFisicaActualRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getDiferenciaExistenciasRegistroDiarioInventarioCombustibles()));
                cells.add(nf.format(dto.getDevolucionesRegistroDiarioInventarioCombustibles()));
                cells.add(dto.getObservacionesHistorialRegistroDiarioInventarioCombustibles()!=null?dto.getObservacionesHistorialRegistroDiarioInventarioCombustibles():"");
                cells.add(dto.getNumeroCorreccionesRegistroDiarioInventarioCombustibles().toString());
                cells.add(dto.getNumeroRho()!=null?dto.getNumeroRho():"");
                cells.add(dto.getNombreVigenteHistorialRegistroDiarioInventarioCombustibles());
                cells.add(dto.getNombreEstadoHistorialRegistroDiarioInventarioCombustibles());
                row.setCell(cells);
                rows.add(row);
            }

            JqGridDataDTO dataDTO = new JqGridDataDTO(page, numPages, numRecords, rows);
            return convertObjectToJSON(dataDTO);
        } catch (Exception ex) {
        	logger.error("No se puede convertir a JSON el listado de Consulta de Registros diarios", ex);
            return null;
        }
    }
	
	public static String buildJSONExistenciasCombustible(List<ExistenciaCombustibleDTO> lista, Long totalRecords, Integer page, Integer recordsPerPage) {
        try {
        	long numRecords = totalRecords.intValue();
        	long numPages = 0;
            if (numRecords > 0) {
                if (numRecords % recordsPerPage == 0) {
                    numPages = numRecords / recordsPerPage;
                } else {
                    numPages = (numRecords / recordsPerPage) + 1;
                }
            }

            List<JqGridDataRowDTO> rows = new ArrayList<JqGridDataRowDTO>();
            JqGridDataRowDTO row = null;
            List<String> cells = null;
            DecimalFormatSymbols dfs = new DecimalFormatSymbols();
            dfs.setDecimalSeparator('.');
            dfs.setGroupingSeparator(',');
            DecimalFormat nf1 = new DecimalFormat("###,###,###,###,###,##0.00", dfs);
            DecimalFormat nf2 = new DecimalFormat("#################0.00", dfs);
            int i = 1;
            for(ExistenciaCombustibleDTO dto : lista){
                row = new JqGridDataRowDTO();
                row.setId(String.valueOf(i));
                
                cells = new ArrayList<String>();	
                cells.add(dto.getDepartamento()!=null?dto.getDepartamento():"");
                cells.add(dto.getProvincia()!=null?dto.getProvincia():"");
                cells.add(dto.getDistrito()!=null?dto.getDistrito():"");
                cells.add(dto.getZonaGeografica()!=null?dto.getZonaGeografica():"");
                cells.add(dto.getEvp()!=null?dto.getEvp():"");
                cells.add(dto.getProducto()!=null?dto.getProducto():"");
                cells.add(dto.getComponenteAlmacenamiento()!=null?dto.getComponenteAlmacenamiento():"");
                cells.add(dto.getCapacidadTotal()!=null?(nf1.format(dto.getCapacidadTotal())+" "+dto.getUnidadMedida()):"");
                cells.add(dto.getCapacidadTotal()!=null?nf2.format(dto.getCapacidadTotal()):"");
                cells.add(dto.getCapacidadOcupada()!=null?(nf1.format(dto.getCapacidadOcupada())+" "+dto.getUnidadMedida()):"");
                cells.add(dto.getCapacidadOcupada()!=null?nf2.format(dto.getCapacidadOcupada()):"");
                cells.add(dto.getCapacidadDisponible()!=null?(nf1.format(dto.getCapacidadDisponible())+" "+dto.getUnidadMedida()):"");
                cells.add(dto.getCapacidadDisponible()!=null?nf2.format(dto.getCapacidadDisponible()):"");
                cells.add(dto.getCodigoRiesgoNivelExistencia()!=null?dto.getCodigoRiesgoNivelExistencia():"");
                cells.add(dto.getNombreRiesgoNivelExistencia()!=null?dto.getNombreRiesgoNivelExistencia():"");
                row.setCell(cells);
                rows.add(row);
                i++;
            }

            JqGridDataDTO dataDTO = new JqGridDataDTO(page, numPages, numRecords, rows);
            return convertObjectToJSON(dataDTO);
        } catch (Exception ex) {
        	logger.error("No se puede convertir a JSON el listado de Existencias de combustible", ex);
            return null;
        }
    }
	
}
