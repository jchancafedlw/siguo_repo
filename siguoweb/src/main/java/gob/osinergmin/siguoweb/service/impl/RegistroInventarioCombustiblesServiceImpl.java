package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.QueryParameter;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.MdiUbigeo;
import gob.osinergmin.siguoweb.domain.MdiUbigeoPK;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghHistorialRegistroDiarioInventarioCombustibles;
import gob.osinergmin.siguoweb.domain.PghRegistroDiarioInventarioCombustibles;
import gob.osinergmin.siguoweb.domain.PghZonaGeografica;
import gob.osinergmin.siguoweb.dto.ConsultaRicDTO;
import gob.osinergmin.siguoweb.dto.ExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroConsultaRicDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.RegistroInventarioCombustiblesService;
import gob.osinergmin.siguoweb.service.common.CrudService;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.DateUtil;

import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("registroInventarioCombustiblesService")
@Transactional(rollbackFor = Exception.class)
public class RegistroInventarioCombustiblesServiceImpl implements RegistroInventarioCombustiblesService {

	@Inject
    private CrudService crud;
	@Inject
	private MaestroColumnaServiceNeg maestroColumnaService;
	
	private static final Integer TAMANIO_PAGINA_QUERY_EXCEL = new Integer(1000);

	@Override
	public Long getCantidadHistorialRegistrosDiariosInventarioCombustibles(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		Date fechaCorteRegistrosDiariosInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde();
		Date fechaCorteRegistrosDiariosInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta();
		if(fechaCorteRegistrosDiariosInventarioCombustiblesDesde == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaCorteRegistrosDiariosInventarioCombustiblesHasta == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
		
		Date fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde();
		Date fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta();
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesDesde == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesHasta == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
		
		Long count = (Long)(crud.findByNamedQuery(PghHistorialRegistroDiarioInventarioCombustibles.GET_COUNT_RECORDS_BY_PARAMETERS,
				QueryParameter.with("idUnidadSupervisada", filtroConsultaRicDTO.getIdUnidadSupervisada())
				.and("codigoOsinergminUnidadSupervisada", filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada())
    			.and("idProducto", filtroConsultaRicDTO.getIdProducto())
    			.and("idCompartimiento", filtroConsultaRicDTO.getIdCompartimiento())
    			.and("periodoRegistroDiarioInventarioCombustiblesDesde", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde())
    			.and("periodoRegistroDiarioInventarioCombustiblesHasta", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta())
    			.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistrosDiariosInventarioCombustiblesDesde)
    			.and("fechaCorteRegistroDiarioInventarioCombustiblesHasta", fechaCorteRegistrosDiariosInventarioCombustiblesHasta)
    			.and("fechaRegistroRegistroDiarioInventarioCombustiblesDesde", fechaRegistroRegistrosDiarioInventarioCombustiblesDesde)
    			.and("fechaRegistroRegistroDiarioInventarioCombustiblesHasta", fechaRegistroRegistrosDiarioInventarioCombustiblesHasta)
    			.and("usuarioRegistroDiarioInventarioCombustibles", filtroConsultaRicDTO.getUsuarioRegistroDiarioInventarioCombustibles())
    			.and("idTipoCanalMaestro", filtroConsultaRicDTO.getIdTipoCanalMaestro())
    			.and("idTipoOperacionMaestro", filtroConsultaRicDTO.getIdTipoOperacionMaestro())
    			.and("vigenteHistorialRegistroDiarioInventarioCombustibles", filtroConsultaRicDTO.getVigenteHistorialRegistroDiarioInventarioCombustibles())
    			.and("estadoHistorialRegistroDiarioInventarioCombustibles", Constantes.ESTADO_ACTIVO)
        		.parameters(), 
    			null, null, null, null).get(0));
    	
    	return count;
	}
	
	@Override
	public Long getCantidadRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		Date fechaCorteRegistrosDiariosInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde();
		Date fechaCorteRegistrosDiariosInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta();
		if(fechaCorteRegistrosDiariosInventarioCombustiblesDesde == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaCorteRegistrosDiariosInventarioCombustiblesHasta == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
		
		Date fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde();
		Date fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta();
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesDesde == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesHasta == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
		
		Long count = (Long)(crud.findByNamedQuery(PghRegistroDiarioInventarioCombustibles.GET_COUNT_RECORDS_BY_PARAMETERS,
				QueryParameter.with("idUnidadSupervisada", filtroConsultaRicDTO.getIdUnidadSupervisada())
				.and("codigoOsinergminUnidadSupervisada", filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada())
    			.and("idProducto", filtroConsultaRicDTO.getIdProducto())
    			.and("idCompartimiento", null)
    			.and("periodoRegistroDiarioInventarioCombustiblesDesde", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde())
    			.and("periodoRegistroDiarioInventarioCombustiblesHasta", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta())
    			.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistrosDiariosInventarioCombustiblesDesde)
    			.and("fechaCorteRegistroDiarioInventarioCombustiblesHasta", fechaCorteRegistrosDiariosInventarioCombustiblesHasta)
    			.and("fechaRegistroRegistroDiarioInventarioCombustiblesDesde", fechaRegistroRegistrosDiarioInventarioCombustiblesDesde)
    			.and("fechaRegistroRegistroDiarioInventarioCombustiblesHasta", fechaRegistroRegistrosDiarioInventarioCombustiblesHasta)
    			.and("usuarioRegistroDiarioInventarioCombustibles", null)
    			.and("idTipoCanalMaestro", null)
    			.and("fueraRangoHoraCorteRegistroDiarioInventarioCombustibles", Constantes.VALOR_SI)
    			.and("estadoRegistroDiarioInventarioCombustibles", Constantes.ESTADO_ACTIVO)
        		.parameters(), 
    			null, null, null, null).get(0));
    	
    	return count;
	}

	@Override
	public Long getCantidadRankingModificacionesRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		Long idUnidadSupervisada = filtroConsultaRicDTO.getIdUnidadSupervisada();
		Long idProducto  = filtroConsultaRicDTO.getIdProducto();
		String periodoRegistroDiarioInventarioCombustiblesDesde = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde();
		String periodoRegistroDiarioInventarioCombustiblesHasta = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta();
		Date fechaCorteRegistroDiarioInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde();
		Date fechaCorteRegistroDiarioInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta();
		Long idTipoOperacionMaestro = filtroConsultaRicDTO.getIdTipoOperacionMaestro();
		String filtrarPorProducto = filtroConsultaRicDTO.getFiltrarPorProductoRankingModificacionesRic();
		String estadoActivo = Constantes.ESTADO_ACTIVO;
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQueryConsultaGetCantidadRankingModificacionesRic(idUnidadSupervisada, idProducto, periodoRegistroDiarioInventarioCombustiblesDesde, periodoRegistroDiarioInventarioCombustiblesHasta, fechaCorteRegistroDiarioInventarioCombustiblesDesde, fechaCorteRegistroDiarioInventarioCombustiblesHasta, idTipoOperacionMaestro, filtrarPorProducto, estadoActivo);
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersConsultaGetCantidadRankingModificacionesRic(idUnidadSupervisada, idProducto, periodoRegistroDiarioInventarioCombustiblesDesde, periodoRegistroDiarioInventarioCombustiblesHasta, fechaCorteRegistroDiarioInventarioCombustiblesDesde, fechaCorteRegistroDiarioInventarioCombustiblesHasta, idTipoOperacionMaestro, filtrarPorProducto, estadoActivo);
		//ejecución del query
		BigDecimal count = (BigDecimal)(crud.findByNativeQuery(nativeQuery, parameters, null, null).get(0));
		return new Long(count.longValue());
	}
	
	@Override
	public Long getCantidadRankingMensajesConfirmacionHoraCorteRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		Long count = (Long)(crud.findByNamedQuery(PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.GET_COUNT_RECORDS_BY_PARAMETERS,
				QueryParameter.with("idUnidadSupervisada", filtroConsultaRicDTO.getIdUnidadSupervisada())
				.and("codigoOsinergminUnidadSupervisada", filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada())
    			.and("tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada", Constantes.CODIGO_TIPO_CONFIRMACION_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES_UNIDAD_SUPERVISADA_POR_HORA_CORTE)
    			.and("estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada", Constantes.ESTADO_ACTIVO)
        		.parameters(), 
    			null, null, null, null).get(0));
    	
    	return count;
	}
	
	@Override
	public Long getCantidadExistenciasCombustible(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		String codigoTipoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro();
		if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO)){
			return this.getCantidadExistenciasCombustiblePorDepartamento(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA)){
			return this.getCantidadExistenciasCombustiblePorProvincia(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO)){
			return this.getCantidadExistenciasCombustiblePorDistrito(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA)){
			return this.getCantidadExistenciasCombustiblePorZonaGeografica(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP)){
			return this.getCantidadExistenciasCombustiblePorEvp(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO)){
			return this.getCantidadExistenciasCombustiblePorCompartimiento(filtroExistenciaCombustibleDTO);
		}else{
			return new Long(0);
		}
	}
	
	@Override
	public List<ConsultaRicDTO> listarHistorialRegistrosDiariosInventarioCombustibles(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		List<ConsultaRicDTO> listConsultaRicDTO = new ArrayList<ConsultaRicDTO>();
    	
		Integer startIndex = null;
		if(filtroConsultaRicDTO.getRowsPerPage() != null && filtroConsultaRicDTO.getStartPage() != null){
    		startIndex = new Integer(filtroConsultaRicDTO.getRowsPerPage().intValue() * (filtroConsultaRicDTO.getStartPage().intValue() - 1));
    	}
		
		String sortField = null;
    	if(filtroConsultaRicDTO.getSortField() != null){
    		sortField = filtroConsultaRicDTO.getSortField().getSortField();
    	}
    	
    	String sortOrder = null;
    	if(filtroConsultaRicDTO.getSortOrder() != null){
    		sortOrder = filtroConsultaRicDTO.getSortOrder().getOrder();
    	}
    	
    	Date fechaCorteRegistrosDiariosInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde();
		Date fechaCorteRegistrosDiariosInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta();
		
		if(fechaCorteRegistrosDiariosInventarioCombustiblesDesde == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaCorteRegistrosDiariosInventarioCombustiblesHasta == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
    	
    	Date fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde();
		Date fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta();
		
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesDesde == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesHasta == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
    	
    	List<PghHistorialRegistroDiarioInventarioCombustibles> results = (List<PghHistorialRegistroDiarioInventarioCombustibles>)crud.findByNamedQuery(PghHistorialRegistroDiarioInventarioCombustibles.FIND_BY_PARAMETERS,
    			QueryParameter.with("idUnidadSupervisada", filtroConsultaRicDTO.getIdUnidadSupervisada())
    			.and("codigoOsinergminUnidadSupervisada", filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada())
    			.and("idProducto", filtroConsultaRicDTO.getIdProducto())
    			.and("idCompartimiento", filtroConsultaRicDTO.getIdCompartimiento())
    			.and("periodoRegistroDiarioInventarioCombustiblesDesde", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde())
    			.and("periodoRegistroDiarioInventarioCombustiblesHasta", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta())
    			.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistrosDiariosInventarioCombustiblesDesde)
    			.and("fechaCorteRegistroDiarioInventarioCombustiblesHasta", fechaCorteRegistrosDiariosInventarioCombustiblesHasta)
    			.and("fechaRegistroRegistroDiarioInventarioCombustiblesDesde", fechaRegistroRegistrosDiarioInventarioCombustiblesDesde)
    			.and("fechaRegistroRegistroDiarioInventarioCombustiblesHasta", fechaRegistroRegistrosDiarioInventarioCombustiblesHasta)
    			.and("usuarioRegistroDiarioInventarioCombustibles", filtroConsultaRicDTO.getUsuarioRegistroDiarioInventarioCombustibles())
    			.and("idTipoCanalMaestro", filtroConsultaRicDTO.getIdTipoCanalMaestro())
    			.and("idTipoOperacionMaestro", filtroConsultaRicDTO.getIdTipoOperacionMaestro())
    			.and("vigenteHistorialRegistroDiarioInventarioCombustibles", filtroConsultaRicDTO.getVigenteHistorialRegistroDiarioInventarioCombustibles())
    			.and("estadoHistorialRegistroDiarioInventarioCombustibles", Constantes.ESTADO_ACTIVO)
        		.parameters(), 
        		startIndex, filtroConsultaRicDTO.getRowsPerPage(), 
        		sortField, sortOrder);
    	
    	if(results != null && results.size() > 0){
    		for(PghHistorialRegistroDiarioInventarioCombustibles pghHistorialRegistroDiarioInventarioCombustibles : results){
    			listConsultaRicDTO.add(pghHistorialRegistroDiarioInventarioCombustibles.getConsultaRicDTO());
    		}
    	}
    	return listConsultaRicDTO;	
	}
	
	@Override
	public List<ConsultaRicDTO> listarRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		List<ConsultaRicDTO> listConsultaRicDTO = new ArrayList<ConsultaRicDTO>();
    	
		Integer startIndex = null;
		if(filtroConsultaRicDTO.getRowsPerPage() != null && filtroConsultaRicDTO.getStartPage() != null){
    		startIndex = new Integer(filtroConsultaRicDTO.getRowsPerPage().intValue() * (filtroConsultaRicDTO.getStartPage().intValue() - 1));
    	}
		
		String sortField = null;
    	if(filtroConsultaRicDTO.getSortField() != null){
    		sortField = filtroConsultaRicDTO.getSortField().getSortField();
    	}
    	
    	String sortOrder = null;
    	if(filtroConsultaRicDTO.getSortOrder() != null){
    		sortOrder = filtroConsultaRicDTO.getSortOrder().getOrder();
    	}
    	
    	Date fechaCorteRegistrosDiariosInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde();
		Date fechaCorteRegistrosDiariosInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta();
		
		if(fechaCorteRegistrosDiariosInventarioCombustiblesDesde == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaCorteRegistrosDiariosInventarioCombustiblesHasta == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
    	
    	Date fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde();
		Date fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta();
		
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesDesde == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesHasta == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
    	
    	List<PghRegistroDiarioInventarioCombustibles> results = (List<PghRegistroDiarioInventarioCombustibles>)crud.findByNamedQuery(PghRegistroDiarioInventarioCombustibles.FIND_BY_PARAMETERS,
    			QueryParameter.with("idUnidadSupervisada", filtroConsultaRicDTO.getIdUnidadSupervisada())
				.and("codigoOsinergminUnidadSupervisada", filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada())
    			.and("idProducto", filtroConsultaRicDTO.getIdProducto())
    			.and("idCompartimiento", null)
    			.and("periodoRegistroDiarioInventarioCombustiblesDesde", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde())
    			.and("periodoRegistroDiarioInventarioCombustiblesHasta", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta())
    			.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistrosDiariosInventarioCombustiblesDesde)
    			.and("fechaCorteRegistroDiarioInventarioCombustiblesHasta", fechaCorteRegistrosDiariosInventarioCombustiblesHasta)
    			.and("fechaRegistroRegistroDiarioInventarioCombustiblesDesde", fechaRegistroRegistrosDiarioInventarioCombustiblesDesde)
    			.and("fechaRegistroRegistroDiarioInventarioCombustiblesHasta", fechaRegistroRegistrosDiarioInventarioCombustiblesHasta)
    			.and("usuarioRegistroDiarioInventarioCombustibles", null)
    			.and("idTipoCanalMaestro", null)
    			.and("fueraRangoHoraCorteRegistroDiarioInventarioCombustibles", Constantes.VALOR_SI)
    			.and("estadoRegistroDiarioInventarioCombustibles", Constantes.ESTADO_ACTIVO)
        		.parameters(),
        		startIndex, filtroConsultaRicDTO.getRowsPerPage(), 
        		sortField, sortOrder);
    	
    	if(results != null && results.size() > 0){
    		for(PghRegistroDiarioInventarioCombustibles pghRegistroDiarioInventarioCombustibles : results){
    			listConsultaRicDTO.add(pghRegistroDiarioInventarioCombustibles.getConsultaRicDTO());
    		}
    	}
    	return listConsultaRicDTO;	
	}
	
	@Override
	public List<ConsultaRicDTO> listarRankingModificacionesRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		List<ConsultaRicDTO> results = null;
    	
		Date fechaCorteRegistrosDiariosInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde();
		Date fechaCorteRegistrosDiariosInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta();
		if(fechaCorteRegistrosDiariosInventarioCombustiblesDesde == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaCorteRegistrosDiariosInventarioCombustiblesHasta == null){
			fechaCorteRegistrosDiariosInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
		
		Date fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde();
		Date fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta();
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesDesde == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesDesde = DateUtil.getFechaMinima();
		}
		if(fechaRegistroRegistrosDiarioInventarioCombustiblesHasta == null){
			fechaRegistroRegistrosDiarioInventarioCombustiblesHasta = DateUtil.getFechaMinima();
		}
		
		Integer startIndex = null;
		if(filtroConsultaRicDTO.getRowsPerPage() != null && filtroConsultaRicDTO.getStartPage() != null){
    		startIndex = new Integer(filtroConsultaRicDTO.getRowsPerPage().intValue() * (filtroConsultaRicDTO.getStartPage().intValue() - 1));
    	}
		
		String sortField = null;
    	if(filtroConsultaRicDTO.getSortField() != null){
    		sortField = filtroConsultaRicDTO.getSortField().getSortField();
    	}
    	
    	String sortOrder = null;
    	if(filtroConsultaRicDTO.getSortOrder() != null){
    		sortOrder = filtroConsultaRicDTO.getSortOrder().getOrder();
    	}
		if(filtroConsultaRicDTO.getFiltrarPorProductoRankingModificacionesRic().equals(Constantes.VALOR_SI)){
			results = (List<ConsultaRicDTO>)crud.findByNamedQuery(PghHistorialRegistroDiarioInventarioCombustibles.FIND_NUMERO_MODIFICACIONES_BY_UNIDAD_SUPERVISADA_PRODUCTO,
	    			QueryParameter.with("idUnidadSupervisada", filtroConsultaRicDTO.getIdUnidadSupervisada())
	    			.and("codigoOsinergminUnidadSupervisada", filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada())
	    			.and("idProducto", filtroConsultaRicDTO.getIdProducto())
	    			.and("periodoRegistroDiarioInventarioCombustiblesDesde", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde())
	    			.and("periodoRegistroDiarioInventarioCombustiblesHasta", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta())
	    			.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistrosDiariosInventarioCombustiblesDesde)
	    			.and("fechaCorteRegistroDiarioInventarioCombustiblesHasta", fechaCorteRegistrosDiariosInventarioCombustiblesHasta)
	    			.and("idTipoOperacionMaestro", filtroConsultaRicDTO.getIdTipoOperacionMaestro())
	    			.and("estadoHistorialRegistroDiarioInventarioCombustibles", Constantes.ESTADO_ACTIVO)
	        		.parameters(), 
	        		startIndex, filtroConsultaRicDTO.getRowsPerPage(), 
	        		sortField, sortOrder);
	    	
	    	
		}else{
			results = (List<ConsultaRicDTO>)crud.findByNamedQuery(PghHistorialRegistroDiarioInventarioCombustibles.FIND_NUMERO_MODIFICACIONES_BY_UNIDAD_SUPERVISADA,
	    			QueryParameter.with("idUnidadSupervisada", filtroConsultaRicDTO.getIdUnidadSupervisada())
	    			.and("codigoOsinergminUnidadSupervisada", filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada())
	    			.and("periodoRegistroDiarioInventarioCombustiblesDesde", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde())
	    			.and("periodoRegistroDiarioInventarioCombustiblesHasta", filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta())
	    			.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistrosDiariosInventarioCombustiblesDesde)
	    			.and("fechaCorteRegistroDiarioInventarioCombustiblesHasta", fechaCorteRegistrosDiariosInventarioCombustiblesHasta)
	    			.and("idTipoOperacionMaestro", filtroConsultaRicDTO.getIdTipoOperacionMaestro())
	    			.and("estadoHistorialRegistroDiarioInventarioCombustibles", Constantes.ESTADO_ACTIVO)
	        		.parameters(), 
	        		startIndex, filtroConsultaRicDTO.getRowsPerPage(), 
	        		sortField, sortOrder);
		}	
		return results;
	}
	
	@Override
	public List<ConsultaRicDTO> listarRankingMensajesConfirmacionHoraCorteRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		List<ConsultaRicDTO> listConsultaRicDTO = new ArrayList<ConsultaRicDTO>();
    	
		Integer startIndex = null;
		if(filtroConsultaRicDTO.getRowsPerPage() != null && filtroConsultaRicDTO.getStartPage() != null){
    		startIndex = new Integer(filtroConsultaRicDTO.getRowsPerPage().intValue() * (filtroConsultaRicDTO.getStartPage().intValue() - 1));
    	}
		
		String sortField = null;
    	if(filtroConsultaRicDTO.getSortField() != null){
    		sortField = filtroConsultaRicDTO.getSortField().getSortField();
    	}
    	
    	String sortOrder = null;
    	if(filtroConsultaRicDTO.getSortOrder() != null){
    		sortOrder = filtroConsultaRicDTO.getSortOrder().getOrder();
    	}
    	
    	List<PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada> results = (List<PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada>)crud.findByNamedQuery(PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.FIND_BY_PARAMETERS,
    			QueryParameter.with("idUnidadSupervisada", filtroConsultaRicDTO.getIdUnidadSupervisada())
				.and("codigoOsinergminUnidadSupervisada", filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada())
    			.and("tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada", Constantes.CODIGO_TIPO_CONFIRMACION_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES_UNIDAD_SUPERVISADA_POR_HORA_CORTE)
    			.and("estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada", Constantes.ESTADO_ACTIVO)
        		.parameters(), 
        		startIndex, filtroConsultaRicDTO.getRowsPerPage(), 
        		sortField, sortOrder);
    	
    	if(results != null && results.size() > 0){
    		for(PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada pghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada : results){
    			listConsultaRicDTO.add(pghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.getConsultaRicDTO());
    		}
    	}
    	return listConsultaRicDTO;	
	}
	
	@Override
	public List<ExistenciaCombustibleDTO> listarExistenciasCombustible(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		String codigoTipoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro();
		if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO)){
			return this.listarExistenciasCombustiblePorDepartamento(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA)){
			return this.listarExistenciasCombustiblePorProvincia(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO)){
			return this.listarExistenciasCombustiblePorDistrito(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA)){
			return this.listarExistenciasCombustiblePorZonaGeografica(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP)){
			return this.listarExistenciasCombustiblePorEvp(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO)){
			return this.listarExistenciasCombustiblePorCompartimiento(filtroExistenciaCombustibleDTO);
		}else{
			return null;
		}	
	}
	
	@Override
	public Long getCantidadModificacionesCapacidadCompraScop(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		//filtros a utilizar en el query
		String codigoOsinergminUnidadSupervisada = filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada();
		Long idProducto = filtroConsultaRicDTO.getIdProducto();
		Long idCompartimiento = filtroConsultaRicDTO.getIdCompartimiento();
		Date fechaCorteRegistroDiarioInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde();
		Date fechaCorteRegistroDiarioInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta();
		String tipoOperacionModificacionCapacidadCompraScop = filtroConsultaRicDTO.getTipoOperacionModificacionCapacidadCompraScop();
		Date fechaOperacionModificacionCapacidadCompraScopDesde = filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopDesde();
		Date fechaOperacionModificacionCapacidadCompraScopHasta = filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopHasta();
		String estadoCausalBloqueoCapacidadCompraScop = filtroConsultaRicDTO.getEstadoCausalBloqueoCapacidadCompraScop();
		String estadoOperacionModificacionCapacidadCompraScop = filtroConsultaRicDTO.getEstadoOperacionModificacionCapacidadCompraScop();
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQueryModificacionesCapacidadCompraScop(codigoOsinergminUnidadSupervisada, idProducto, idCompartimiento, fechaCorteRegistroDiarioInventarioCombustiblesDesde, fechaCorteRegistroDiarioInventarioCombustiblesHasta, tipoOperacionModificacionCapacidadCompraScop, fechaOperacionModificacionCapacidadCompraScopDesde, fechaOperacionModificacionCapacidadCompraScopHasta, estadoCausalBloqueoCapacidadCompraScop, estadoOperacionModificacionCapacidadCompraScop, true);
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersModificacionesCapacidadCompraScop(codigoOsinergminUnidadSupervisada, idProducto, idCompartimiento, fechaCorteRegistroDiarioInventarioCombustiblesDesde, fechaCorteRegistroDiarioInventarioCombustiblesHasta, tipoOperacionModificacionCapacidadCompraScop, fechaOperacionModificacionCapacidadCompraScopDesde, fechaOperacionModificacionCapacidadCompraScopHasta, estadoCausalBloqueoCapacidadCompraScop, estadoOperacionModificacionCapacidadCompraScop);
		//ejecución del query
		BigDecimal count = (BigDecimal)(crud.findByNativeQuery(nativeQuery, parameters, null, null).get(0));
    	return new Long(count.longValue());
	}
	
	@Override
	public List<ConsultaRicDTO> listarModificacionesCapacidadCompraScop(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		//filtros a utilizar en el query
		String codigoOsinergminUnidadSupervisada = filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada();
		Long idProducto = filtroConsultaRicDTO.getIdProducto();
		Long idCompartimiento = filtroConsultaRicDTO.getIdCompartimiento();
		Date fechaCorteRegistroDiarioInventarioCombustiblesDesde = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde();
		Date fechaCorteRegistroDiarioInventarioCombustiblesHasta = filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta();
		String tipoOperacionModificacionCapacidadCompraScop = filtroConsultaRicDTO.getTipoOperacionModificacionCapacidadCompraScop();
		Date fechaOperacionModificacionCapacidadCompraScopDesde = filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopDesde();
		Date fechaOperacionModificacionCapacidadCompraScopHasta = filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopHasta();
		String estadoCausalBloqueoCapacidadCompraScop = filtroConsultaRicDTO.getEstadoCausalBloqueoCapacidadCompraScop();
		String estadoOperacionModificacionCapacidadCompraScop = filtroConsultaRicDTO.getEstadoOperacionModificacionCapacidadCompraScop();
		
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQueryModificacionesCapacidadCompraScop(codigoOsinergminUnidadSupervisada, idProducto, idCompartimiento, fechaCorteRegistroDiarioInventarioCombustiblesDesde, fechaCorteRegistroDiarioInventarioCombustiblesHasta, tipoOperacionModificacionCapacidadCompraScop, fechaOperacionModificacionCapacidadCompraScopDesde, fechaOperacionModificacionCapacidadCompraScopHasta, estadoCausalBloqueoCapacidadCompraScop, estadoOperacionModificacionCapacidadCompraScop, false);
		
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersModificacionesCapacidadCompraScop(codigoOsinergminUnidadSupervisada, idProducto, idCompartimiento, fechaCorteRegistroDiarioInventarioCombustiblesDesde, fechaCorteRegistroDiarioInventarioCombustiblesHasta, tipoOperacionModificacionCapacidadCompraScop, fechaOperacionModificacionCapacidadCompraScopDesde, fechaOperacionModificacionCapacidadCompraScopHasta, estadoCausalBloqueoCapacidadCompraScop, estadoOperacionModificacionCapacidadCompraScop);
		
		//ejecución del query
		List<ConsultaRicDTO> listConsultaRicDTO = new ArrayList<ConsultaRicDTO>();
    	
		Integer startIndex = null;
		if(filtroConsultaRicDTO.getRowsPerPage() != null && filtroConsultaRicDTO.getStartPage() != null){
    		startIndex = new Integer(filtroConsultaRicDTO.getRowsPerPage().intValue() * (filtroConsultaRicDTO.getStartPage().intValue() - 1));
    	}
    	
    	List<Object[]> results = (List<Object[]>)crud.findByNativeQuery(nativeQuery, parameters, 
        		startIndex, filtroConsultaRicDTO.getRowsPerPage());
    	
    	if(results != null && results.size() > 0){
    		ConsultaRicDTO consultaRicDTO = null;
    		for(Object[] datos : results){
    			if(datos != null){
    				consultaRicDTO = new ConsultaRicDTO();
    				if(datos[0] != null){
    					consultaRicDTO.setIdCausalBloqueoCapacidadCompraScop(new Integer(datos[0].toString()));
    				}
    				if(datos[1] != null){
    					consultaRicDTO.setCodigoOsinergminUnidadSupervisada(datos[1].toString());
    				}
    				if(datos[2] != null){
    					consultaRicDTO.setNombreUnidadSupervisada(datos[2].toString());
    				}
    				if(datos[3] != null){
    					consultaRicDTO.setNombreProducto(datos[3].toString());
    				}
    				if(datos[4] != null){
    					consultaRicDTO.setNombreComponenteAlmacenamiento(datos[4].toString());
    				}
    				if(datos[5] != null){
    					consultaRicDTO.setFechaCorteRegistroDiarioInventarioCombustiblesString(datos[5].toString());
    				}
    				if(datos[6] != null){
    					consultaRicDTO.setTipoOperacionModificacionCapacidadCompraScop(datos[6].toString());
    				}
    				if(datos[7] != null){
    					consultaRicDTO.setFechaOperacionModificacionCapacidadCompraScopString(datos[7].toString());
    				}
    				if(datos[8] != null){
    					consultaRicDTO.setCapacidadImplicadaOperacionModificacionCapacidadCompraScopString(datos[8].toString());
    				}
    				if(datos[9] != null){
    					consultaRicDTO.setEstadoCausalBloqueoCapacidadCompraScop(datos[9].toString());
    				}
    				if(datos[10] != null){
    					consultaRicDTO.setEstadoOperacionModificacionCapacidadCompraScop(datos[10].toString());
    				}
    				listConsultaRicDTO.add(consultaRicDTO);
    			}
    		}
    	}
    	return listConsultaRicDTO;	
	}
	
	private String obtenerNativeQueryModificacionesCapacidadCompraScop(String codigoOsinergminUnidadSupervisada, Long idProducto, Long idCompartimiento, Date fechaCorteRegistroDiarioInventarioCombustiblesDesde, Date fechaCorteRegistroDiarioInventarioCombustiblesHasta, String tipoOperacionModificacionCapacidadCompraScop, Date fechaOperacionModificacionCapacidadCompraScopDesde, Date fechaOperacionModificacionCapacidadCompraScopHasta, String estadoCausalBloqueoCapacidadCompraScop, String estadoOperacionModificacionCapacidadCompraScop, boolean mostrarCuenta) throws Exception {
		StringBuilder strQuery = new StringBuilder();
		strQuery.append("SELECT ");
		if(!mostrarCuenta){
			strQuery.append("BR.ID_CAUSAL_BLQ_CAP_CMP_UO, UO.CODIGO_OSINERGMIN, UO.NOMBRE_UNIDAD, P.NOMBRE_LARGO, 'Tanque Nro. ' || A.NUMERO || ' Compartimiento Nro. ' || C.NUMERO || ' (' || C.CAPACIDAD || ' ' || UM1.ABREVIATURA || ')' COMP_ALM, TO_CHAR(BR.FECHA_CORTE, 'DD/MM/RRRR') FECHA_CORTE, TB.DES_COLUMNA TIPO_OPE, TO_CHAR(OB.FECHA, 'DD/MM/RRRR HH:MI:SS AM') FECHA_OPE, OB.CAPACIDAD_IMPLICADA || ' ' || UM2.ABREVIATURA, EC.DES_COLUMNA EST_CAUSAL, EO.DES_COLUMNA EST_OPE ");
		}else{
			strQuery.append("COUNT(1) ");
		}
		strQuery.append("FROM PGH_BLOQ_CAP_COMPRA_RIC BR ");
		strQuery.append("INNER JOIN SCOP_CAUSAL_BLQ_CAP_CMP_UO CB ON CB.ID_CAUSAL_BLQ_CAP_CMP_UO_AGR = BR.ID_CAUSAL_BLQ_CAP_CMP_UO ");
		strQuery.append("INNER JOIN SCOP_OPE_MODIF_CAP_COMP_UO OB ON OB.ID_OPE_MODIF_CAP_COMP_UO = CB.ID_BLOQ_CAP_COMP_UO ");
		strQuery.append("INNER JOIN MDI_UNIDAD_SUPERVISADA UO ON UO.ID_UNIDAD_SUPERVISADA = BR.ID_UNIDAD_SUPERVISADA ");
		strQuery.append("INNER JOIN MDI_PRODUCTO P ON P.ID_PRODUCTO = BR.ID_PRODUCTO ");
		strQuery.append("INNER JOIN PGH_ALMACENAMIENTO A ON A.ID_ALMACENAMIENTO = BR.ID_ALMACENAMIENTO ");
		strQuery.append("INNER JOIN PGH_COMPARTIMIENTO C ON C.ID_COMPARTIMIENTO = BR.ID_COMPARTIMIENTO ");
		strQuery.append("INNER JOIN MDI_UNIDAD_MEDIDA UM1 ON UM1.ID_UNIDAD_MEDIDA = C.ID_UNID_MEDI_COMPARTIMIENTO ");
		strQuery.append("INNER JOIN MDI_UNIDAD_MEDIDA UM2 ON UM2.ID_UNIDAD_MEDIDA = OB.ID_UM_CAPACIDAD_IMPLICADA ");
		strQuery.append("INNER JOIN MAESTRO_COLUMNA TB ON (TB.COD_TABLA = :dominioTiposOperacionModificacionCapacidadCompraUo AND TB.COD_COLUMNA = OB.TIPO) ");
		strQuery.append("LEFT JOIN MAESTRO_COLUMNA EO ON (EO.COD_TABLA = :dominioEstadosOperacioModificacionCapacidadCompraUo AND EO.COD_COLUMNA = OB.ESTADO) ");
		strQuery.append("LEFT JOIN MAESTRO_COLUMNA EC ON (EC.COD_TABLA = :dominioEstadosCausalBloqueoCapacidadCompraUo AND EC.COD_COLUMNA = CB.ESTADO) ");
		strQuery.append("WHERE BR.ESTADO = :estadoActivo ");
		if(codigoOsinergminUnidadSupervisada != null && !codigoOsinergminUnidadSupervisada.equals("")){
			strQuery.append("AND UO.CODIGO_OSINERGMIN = :codigoOsinergminUnidadSupervisada ");
		}
		if(idProducto != null){
			strQuery.append("AND BR.ID_PRODUCTO = :idProducto ");
		}
		if(idCompartimiento != null){
			strQuery.append("AND BR.ID_COMPARTIMIENTO = :idCompartimiento ");
		}
		strQuery.append("AND ( ");
		strQuery.append("(TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('").append(Constantes.FECHA_MINIMA).append("', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR')) ");
		strQuery.append("OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('").append(Constantes.FECHA_MINIMA).append("', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(BR.FECHA_CORTE) <= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) ");
		strQuery.append("OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) != TO_DATE('").append(Constantes.FECHA_MINIMA).append("', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(BR.FECHA_CORTE) >= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde)) ");
		strQuery.append("OR (TRUNC(BR.FECHA_CORTE) BETWEEN TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) ");
		strQuery.append(") ");
		if(tipoOperacionModificacionCapacidadCompraScop != null && !tipoOperacionModificacionCapacidadCompraScop.equals("")){
			strQuery.append("AND OB.TIPO = :tipoOperacionModificacionCapacidadCompraScop ");
		}
		strQuery.append("AND ( ");
		strQuery.append("(TRUNC(:fechaOperacionModificacionCapacidadCompraScopDesde) = TO_DATE('").append(Constantes.FECHA_MINIMA).append("', 'DD/MM/RRRR') AND TRUNC(:fechaOperacionModificacionCapacidadCompraScopHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR')) ");
		strQuery.append("OR (TRUNC(:fechaOperacionModificacionCapacidadCompraScopDesde) = TO_DATE('").append(Constantes.FECHA_MINIMA).append("', 'DD/MM/RRRR') AND TRUNC(:fechaOperacionModificacionCapacidadCompraScopHasta) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(OB.FECHA) <= TRUNC(:fechaOperacionModificacionCapacidadCompraScopHasta)) ");
		strQuery.append("OR (TRUNC(:fechaOperacionModificacionCapacidadCompraScopDesde) != TO_DATE('").append(Constantes.FECHA_MINIMA).append("', 'DD/MM/RRRR') AND TRUNC(:fechaOperacionModificacionCapacidadCompraScopHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(OB.FECHA) >= TRUNC(:fechaOperacionModificacionCapacidadCompraScopDesde)) ");
		strQuery.append("OR (TRUNC(OB.FECHA) BETWEEN TRUNC(:fechaOperacionModificacionCapacidadCompraScopDesde) AND TRUNC(:fechaOperacionModificacionCapacidadCompraScopHasta)) ");
		strQuery.append(") ");
		if(estadoCausalBloqueoCapacidadCompraScop != null && !estadoCausalBloqueoCapacidadCompraScop.equals("")){
			strQuery.append("AND CB.ESTADO = :estadoCausalBloqueoCapacidadCompraScop ");
		}
		if(estadoOperacionModificacionCapacidadCompraScop != null && !estadoOperacionModificacionCapacidadCompraScop.equals("")){
			strQuery.append("AND OB.ESTADO = :estadoOperacionModificacionCapacidadCompraScop ");
		}
		strQuery.append("ORDER BY BR.FECHA_CORTE ");
		
		return strQuery.toString();
	}
	
	private Map<String, Object> obtenerQueryParametersModificacionesCapacidadCompraScop(String codigoOsinergminUnidadSupervisada, Long idProducto, Long idCompartimiento, Date fechaCorteRegistroDiarioInventarioCombustiblesDesde, Date fechaCorteRegistroDiarioInventarioCombustiblesHasta, String tipoOperacionModificacionCapacidadCompraScop, Date fechaOperacionModificacionCapacidadCompraScopDesde, Date fechaOperacionModificacionCapacidadCompraScopHasta, String estadoCausalBloqueoCapacidadCompraScop, String estadoOperacionModificacionCapacidadCompraScop) throws Exception {
		QueryParameter parameters = QueryParameter.with("dominioTiposOperacionModificacionCapacidadCompraUo", Constantes.DOMINIO_TIPOS_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO)
				.and("dominioEstadosOperacioModificacionCapacidadCompraUo", Constantes.DOMINIO_ESTADOS_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO)
				.and("dominioEstadosCausalBloqueoCapacidadCompraUo", Constantes.DOMINIO_ESTADOS_CAUSAL_BLOQUEO_CAPACIDAD_COMPRA_UO)
				.and("estadoActivo", Constantes.ESTADO_ACTIVO);
		if(codigoOsinergminUnidadSupervisada != null && !codigoOsinergminUnidadSupervisada.equals("")){
			parameters = parameters.and("codigoOsinergminUnidadSupervisada", codigoOsinergminUnidadSupervisada);
		}
		if(idProducto != null){
			parameters = parameters.and("idProducto", idProducto);
		}
		if(idCompartimiento != null){
			parameters = parameters.and("idCompartimiento", idCompartimiento);
		}
		if(fechaCorteRegistroDiarioInventarioCombustiblesDesde != null){
			parameters = parameters.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistroDiarioInventarioCombustiblesDesde);
		}else{
			parameters = parameters.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", DateUtil.getFechaMinima());
		}
		if(fechaCorteRegistroDiarioInventarioCombustiblesHasta != null){
			parameters = parameters.and("fechaCorteRegistroDiarioInventarioCombustiblesHasta", fechaCorteRegistroDiarioInventarioCombustiblesHasta);
		}else{
			parameters = parameters.and("fechaCorteRegistroDiarioInventarioCombustiblesHasta", DateUtil.getFechaMinima());
		}
		if(tipoOperacionModificacionCapacidadCompraScop != null && !tipoOperacionModificacionCapacidadCompraScop.equals("")){
			parameters = parameters.and("tipoOperacionModificacionCapacidadCompraScop", tipoOperacionModificacionCapacidadCompraScop);
		}
		if(fechaOperacionModificacionCapacidadCompraScopDesde != null){
			parameters = parameters.and("fechaOperacionModificacionCapacidadCompraScopDesde", fechaOperacionModificacionCapacidadCompraScopDesde);
		}else{
			parameters = parameters.and("fechaOperacionModificacionCapacidadCompraScopDesde", DateUtil.getFechaMinima());
		}
		if(fechaOperacionModificacionCapacidadCompraScopHasta != null){
			parameters = parameters.and("fechaOperacionModificacionCapacidadCompraScopHasta", fechaOperacionModificacionCapacidadCompraScopHasta);
		}else{
			parameters = parameters.and("fechaOperacionModificacionCapacidadCompraScopHasta", DateUtil.getFechaMinima());
		}
		if(estadoCausalBloqueoCapacidadCompraScop != null && !estadoCausalBloqueoCapacidadCompraScop.equals("")){
			parameters = parameters.and("estadoCausalBloqueoCapacidadCompraScop", estadoCausalBloqueoCapacidadCompraScop);
		}
		if(estadoOperacionModificacionCapacidadCompraScop != null && !estadoOperacionModificacionCapacidadCompraScop.equals("")){
			parameters = parameters.and("estadoOperacionModificacionCapacidadCompraScop", estadoOperacionModificacionCapacidadCompraScop);
		}
		return parameters.parameters();
	}
	
	@Override
	public File generarListadoHistorialRegistrosDiariosInventarioCombustibles(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Consulta RIC";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para consulta utilizados",
				"C\u00f3digo Osinergmin del EVP",
				"Producto",
				"Componente de almacenamiento",
				"Periodo (desde-hasta)",
				"Fecha de corte (desde-hasta)",
				"Fecha de registro (desde-hasta)",
				"Tipo de operaci\u00f3n",
				"Usuario que realiz\u00f3 el registro",
				"Canal de registro"
		};
		
		String[] columnas = {
				"C\u00f3digo del historial",
				"EVP",
				"Producto",
				"Componente de almacenamiento",
				"Periodo",
				"Canal de registro",
				"Tipo de operaci\u00f3n",
				"Fecha y hora de corte",
				"Fecha y hora de registro",
				"Usuario que realiz\u00f3 el registro",
				"Existencias seg\u00fan inventario f\u00edsico anterior (E)",
				"Ingresos por compras (C)",
				"Salidas por ventas (V)",
				"Nueva existencia teórica (ET = E + C - V)",
				"Nueva existencia f\u00edsica seg\u00fan medici\u00f3n (EF)",
				"Diferencia entre existencia teórica y f\u00edsica (DI = ET - EF)",
				"Devoluciones (D)",
				"Observaciones",
				"N\u00famero de correciones",
				"N\u00famero de RHO",
				"Vigente",
				"Estado"
		};

		int totalCount = this.getCantidadHistorialRegistrosDiariosInventarioCombustibles(filtroConsultaRicDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ConsultaRicDTO> listConsultaRicDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String codigoOsinergminEvp = "Todos";
		String nombreProducto = "Todos";
		String nombreComponenteAlmacenamiento = "Todos";
		String periodoDesde = null;
		String periodoHasta = null;
		String periodo = "Todos";
		String fechaCorte = "Todos";
		String fechaRegistro = "Todos";
		String usuarioRegistro = "Todos";
		String canalRegistro = "Todos";
		String tipoOperacion = "Todos";
		DateFormat dateFormat = DateUtil.getDateFormatter();
		if(filtroConsultaRicDTO.getIdUnidadSupervisada() != null){
			MdiUnidadSupervisada mdiUnidadSupervisada = crud.find(filtroConsultaRicDTO.getIdUnidadSupervisada(), MdiUnidadSupervisada.class);
			codigoOsinergminEvp = mdiUnidadSupervisada.getCodigoOsinergmin();
		}else if(filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada() != null && !filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada().equals("")){
			codigoOsinergminEvp = filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada();
		}
		if(filtroConsultaRicDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroConsultaRicDTO.getIdProducto(), MdiProducto.class);
			nombreProducto = mdiProducto.getNombreLargo();
		}
		if(filtroConsultaRicDTO.getIdCompartimiento() != null){
			PghCompartimiento pghCompartimiento = crud.find(filtroConsultaRicDTO.getIdCompartimiento(), PghCompartimiento.class);
			nombreComponenteAlmacenamiento = "Tanque Nro. " + pghCompartimiento.getIdAlmacenamiento().getNumero().toString() + " Compartimiento Nro. " + pghCompartimiento.getNumero().toString() + " (" + pghCompartimiento.getCapacidad().toString() + " " + pghCompartimiento.getIdUnidMediCompartimiento().getAbreviatura() + ")";
		}
		if(!filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde().equals("") && !filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta().equals("")){
			periodoDesde = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde();
			periodoHasta = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta();
			periodo = periodoDesde.substring(4, 6) + "/" + periodoDesde.substring(0, 4) + " " + "-" + " " +  periodoHasta.substring(4, 6) + "/" + periodoHasta.substring(0, 4);
		}else if(!filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde().equals("")){
			periodoDesde = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde();
			periodo = "Desde" + " " + periodoDesde.substring(4, 6) + "/" + periodoDesde.substring(0, 4);
		}else if(!filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta().equals("")){
			periodoHasta = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta();
			periodo = "Hasta" + " " + periodoHasta.substring(4, 6) + "/" + periodoHasta.substring(0, 4);
		}
		if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde() != null && filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaCorte =  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde()) + " " + "-" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta());
		}else if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde() != null){
			fechaCorte = "Desde" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde());
		}else if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaCorte = "Hasta" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta());
		}
		if(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde() != null && filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaRegistro =  dateFormat.format(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde()) + " " + "-" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta());
		}else if(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde() != null){
			fechaRegistro = "Desde" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde());
		}else if(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaRegistro = "Hasta" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta());
		}
		if(!filtroConsultaRicDTO.getUsuarioRegistroDiarioInventarioCombustibles().equals("")){
			usuarioRegistro = filtroConsultaRicDTO.getUsuarioRegistroDiarioInventarioCombustibles();
		}
		if(filtroConsultaRicDTO.getIdTipoCanalMaestro() != null){
			MdiMaestroColumna mdiMaestroColumna = crud.find(filtroConsultaRicDTO.getIdTipoCanalMaestro(), MdiMaestroColumna.class);
			canalRegistro = mdiMaestroColumna.getDescripcion();
		}
		if(filtroConsultaRicDTO.getIdTipoOperacionMaestro() != null){
			MdiMaestroColumna mdiMaestroColumna = crud.find(filtroConsultaRicDTO.getIdTipoOperacionMaestro(), MdiMaestroColumna.class);
			tipoOperacion = mdiMaestroColumna.getDescripcion();
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(3);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroConsultaRicDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(codigoOsinergminEvp);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(nombreComponenteAlmacenamiento);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(periodo);
					cell.setCellStyle(cellStyle);
				}else if(i == 8){
					cell.setCellValue(fechaCorte);
					cell.setCellStyle(cellStyle);
				}else if(i == 9){
					cell.setCellValue(fechaRegistro);
					cell.setCellStyle(cellStyle);
				}else if(i == 10){
					cell.setCellValue(tipoOperacion);
					cell.setCellStyle(cellStyle);
				}else if(i == 11){
					cell.setCellValue(usuarioRegistro);
					cell.setCellStyle(cellStyle);
				}else if(i == 12){
					cell.setCellValue(canalRegistro);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroConsultaRicDTO.setStartPage(currentPage);
			filtroConsultaRicDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listConsultaRicDTO = this.listarHistorialRegistrosDiariosInventarioCombustibles(filtroConsultaRicDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 2:
			        case 6:
			        case 19:
			        	sheet.setColumnWidth(i, 6000);
			        	break;
			        case 5:
			        	sheet.setColumnWidth(i, 8200);
			        	break;
			        case 1:
			        	sheet.setColumnWidth(i, 12000);
			        	break;
			        case 3:
			        	sheet.setColumnWidth(i, 12000);
			        	break;
			        case 4:
			        	sheet.setColumnWidth(i, 4000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ConsultaRicDTO consultaRicDTO : listConsultaRicDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(consultaRicDTO.getIdHistorialRegistroDiarioInventarioCombustibles().toString());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(consultaRicDTO.getCodigoOsinergminUnidadSupervisada() + " - " + consultaRicDTO.getNombreUnidadSupervisada());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(consultaRicDTO.getNombreProducto());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 3);
				cell.setCellValue(consultaRicDTO.getNombreComponenteAlmacenamiento());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 4);
				cell.setCellValue(consultaRicDTO.getPeriodoRegistroDiarioInventarioCombustibles().substring(4, 6) + "/" + consultaRicDTO.getPeriodoRegistroDiarioInventarioCombustibles().substring(0, 4));
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 5);
				cell.setCellValue(consultaRicDTO.getNombreTipoCanalMaestro());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 6);
				cell.setCellValue(consultaRicDTO.getNombreTipoOperacionMaestro());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 7);
				if(consultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustibles() != null){
				    cell.setCellValue(consultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustibles());
				    cell.setCellStyle(styleCellDateTime);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 8);
				if(consultaRicDTO.getFechaRegistroDiarioInventarioCombustibles() != null){
				    cell.setCellValue(consultaRicDTO.getFechaRegistroDiarioInventarioCombustibles());
				    cell.setCellStyle(styleCellDateTime);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 9);
				cell.setCellValue(consultaRicDTO.getUsuarioRegistroDiarioInventarioCombustibles());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 10);
				cell.setCellValue(consultaRicDTO.getExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 11);
				cell.setCellValue(consultaRicDTO.getComprasRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 12);
				cell.setCellValue(consultaRicDTO.getVentasRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 13);
				cell.setCellValue(consultaRicDTO.getExistenciaTeoricaActualRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 14);
				cell.setCellValue(consultaRicDTO.getExistenciaFisicaActualRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 15);
				cell.setCellValue(consultaRicDTO.getDiferenciaExistenciasRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 16);
				cell.setCellValue(consultaRicDTO.getDevolucionesRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 17);
				cell.setCellValue(consultaRicDTO.getObservacionesHistorialRegistroDiarioInventarioCombustibles()!=null?consultaRicDTO.getObservacionesHistorialRegistroDiarioInventarioCombustibles():"");
				cell.setCellStyle(cellStyle);
						
				cell = row.createCell(startCol + 18);
				cell.setCellValue(consultaRicDTO.getNumeroCorreccionesRegistroDiarioInventarioCombustibles());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 19);
				if(consultaRicDTO.getNumeroRho() != null){
					cell.setCellValue(consultaRicDTO.getNumeroRho());
					cell.setCellStyle(cellStyleCenter);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 20);
				cell.setCellValue(consultaRicDTO.getNombreVigenteHistorialRegistroDiarioInventarioCombustibles());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 21);
				cell.setCellValue(consultaRicDTO.getNombreEstadoHistorialRegistroDiarioInventarioCombustibles());
				cell.setCellStyle(cellStyleCenter);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron Registros diarios de Inventario de Combustibles");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,6);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,6);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,2);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,3,6);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	@Override
	public File generarListadoRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Consulta RIC";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para consulta utilizados",
				"C\u00f3digo Osinergmin del EVP",
				"Producto",
				"Periodo (desde-hasta)",
				"Fecha de corte (desde-hasta)",
				"Fecha de registro (desde-hasta)"
		};
		
		String[] columnas = {
				"C\u00f3digo del registro",
				"EVP",
				"Producto",
				"Componente de almacenamiento",
				"Periodo",
				"Canal de registro",
				"Fecha y hora de corte",
				"Fecha y hora de registro",
				"Usuario que realiz\u00f3 el registro",
				"Existencias seg\u00fan inventario f\u00edsico anterior (E)",
				"Ingresos por compras (C)",
				"Salidas por ventas (V)",
				"Nueva existencia teórica (ET = E + C - V)",
				"Nueva existencia f\u00edsica seg\u00fan medici\u00f3n (EF)",
				"Diferencia entre existencia teórica y f\u00edsica (DI = ET - EF)",
				"Devoluciones (D)",
				"Observaciones",
				"N\u00famero de correciones",
				"N\u00famero de RHO"
		};

		int totalCount = this.getCantidadRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(filtroConsultaRicDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ConsultaRicDTO> listConsultaRicDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String codigoOsinergminEvp = "Todos";
		String nombreProducto = "Todos";
		String periodoDesde = null;
		String periodoHasta = null;
		String periodo = "Todos";
		String fechaCorte = "Todos";
		String fechaRegistro = "Todos";
		DateFormat dateFormat = DateUtil.getDateFormatter();
		if(filtroConsultaRicDTO.getIdUnidadSupervisada() != null){
			MdiUnidadSupervisada mdiUnidadSupervisada = crud.find(filtroConsultaRicDTO.getIdUnidadSupervisada(), MdiUnidadSupervisada.class);
			codigoOsinergminEvp = mdiUnidadSupervisada.getCodigoOsinergmin();
		}else if(filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada() != null && !filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada().equals("")){
			codigoOsinergminEvp = filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada();
		}
		if(filtroConsultaRicDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroConsultaRicDTO.getIdProducto(), MdiProducto.class);
			nombreProducto = mdiProducto.getNombreLargo();
		}
		if(!filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde().equals("") && !filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta().equals("")){
			periodoDesde = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde();
			periodoHasta = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta();
			periodo = periodoDesde.substring(4, 6) + "/" + periodoDesde.substring(0, 4) + " " + "-" + " " +  periodoHasta.substring(4, 6) + "/" + periodoHasta.substring(0, 4);
		}else if(!filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde().equals("")){
			periodoDesde = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde();
			periodo = "Desde" + " " + periodoDesde.substring(4, 6) + "/" + periodoDesde.substring(0, 4);
		}else if(!filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta().equals("")){
			periodoHasta = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta();
			periodo = "Hasta" + " " + periodoHasta.substring(4, 6) + "/" + periodoHasta.substring(0, 4);
		}
		if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde() != null && filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaCorte =  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde()) + " " + "-" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta());
		}else if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde() != null){
			fechaCorte = "Desde" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde());
		}else if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaCorte = "Hasta" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta());
		}
		if(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde() != null && filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaRegistro =  dateFormat.format(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde()) + " " + "-" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta());
		}else if(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde() != null){
			fechaRegistro = "Desde" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesDesde());
		}else if(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaRegistro = "Hasta" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaRegistroRegistroDiarioInventarioCombustiblesHasta());
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(3);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroConsultaRicDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(codigoOsinergminEvp);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(periodo);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(fechaCorte);
					cell.setCellStyle(cellStyle);
				}else if(i == 8){
					cell.setCellValue(fechaRegistro);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroConsultaRicDTO.setStartPage(currentPage);
			filtroConsultaRicDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listConsultaRicDTO = this.listarRegistrosDiariosInventarioCombustiblesHoraCorteFueraRango(filtroConsultaRicDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 2:
			        case 6:
			        case 19:
			        	sheet.setColumnWidth(i, 6000);
			        	break;
			        case 5:
			        	sheet.setColumnWidth(i, 8200);
			        	break;
			        case 1:
			        	sheet.setColumnWidth(i, 12000);
			        	break;
			        case 3:
			        	sheet.setColumnWidth(i, 12000);
			        	break;
			        case 4:
			        	sheet.setColumnWidth(i, 4000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ConsultaRicDTO consultaRicDTO : listConsultaRicDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(consultaRicDTO.getIdRegistroDiarioInventarioCombustibles().toString());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(consultaRicDTO.getCodigoOsinergminUnidadSupervisada() + " - " + consultaRicDTO.getNombreUnidadSupervisada());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(consultaRicDTO.getNombreProducto());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 3);
				cell.setCellValue(consultaRicDTO.getNombreComponenteAlmacenamiento());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 4);
				cell.setCellValue(consultaRicDTO.getPeriodoRegistroDiarioInventarioCombustibles().substring(4, 6) + "/" + consultaRicDTO.getPeriodoRegistroDiarioInventarioCombustibles().substring(0, 4));
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 5);
				cell.setCellValue(consultaRicDTO.getNombreTipoCanalMaestro());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 6);
				if(consultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustibles() != null){
				    cell.setCellValue(consultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustibles());
				    cell.setCellStyle(styleCellDateTime);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 7);
				if(consultaRicDTO.getFechaRegistroDiarioInventarioCombustibles() != null){
				    cell.setCellValue(consultaRicDTO.getFechaRegistroDiarioInventarioCombustibles());
				    cell.setCellStyle(styleCellDateTime);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 8);
				cell.setCellValue(consultaRicDTO.getUsuarioRegistroDiarioInventarioCombustibles());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 9);
				cell.setCellValue(consultaRicDTO.getExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 10);
				cell.setCellValue(consultaRicDTO.getComprasRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 11);
				cell.setCellValue(consultaRicDTO.getVentasRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 12);
				cell.setCellValue(consultaRicDTO.getExistenciaTeoricaActualRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 13);
				cell.setCellValue(consultaRicDTO.getExistenciaFisicaActualRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 14);
				cell.setCellValue(consultaRicDTO.getDiferenciaExistenciasRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 15);
				cell.setCellValue(consultaRicDTO.getDevolucionesRegistroDiarioInventarioCombustibles().doubleValue());
				cell.setCellStyle(styleCellNumber);
				
				cell = row.createCell(startCol + 16);
				cell.setCellValue(consultaRicDTO.getObservacionesHistorialRegistroDiarioInventarioCombustibles()!=null?consultaRicDTO.getObservacionesHistorialRegistroDiarioInventarioCombustibles():"");
				cell.setCellStyle(cellStyle);
						
				cell = row.createCell(startCol + 17);
				cell.setCellValue(consultaRicDTO.getNumeroCorreccionesRegistroDiarioInventarioCombustibles());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 18);
				if(consultaRicDTO.getNumeroRho() != null){
					cell.setCellValue(consultaRicDTO.getNumeroRho());
					cell.setCellStyle(cellStyleCenter);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron Registros realizados con hora de corte fuera de rango");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,6);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,6);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,2);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,3,6);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	@Override
	public File generarListadoRankingModificacionesRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Ranking Modificaciones RIC";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para consulta utilizados",
				"C\u00f3digo Osinergmin del EVP",
				"Producto",
				"Periodo (desde-hasta)",
				"Fecha de corte (desde-hasta)",
		};
		
		boolean mostrarProducto = false;
		if(filtroConsultaRicDTO.getFiltrarPorProductoRankingModificacionesRic().equals(Constantes.VALOR_SI)){
			mostrarProducto = true;
		}
		
		String[]  columnas;
		if(mostrarProducto){
			columnas = new String[3];
			columnas[0] = "EVP";
			columnas[1] = "Producto";
			columnas[2] = "N\u00famero de modificaciones";
		}else{
			columnas = new String[2];
			columnas[0] = "EVP";
			columnas[1] = "N\u00famero de modificaciones";
		}
		

		int totalCount = this.getCantidadRankingModificacionesRic(filtroConsultaRicDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ConsultaRicDTO> listConsultaRicDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String codigoOsinergminEvp = "Todos";
		String nombreProducto = "Todos";
		String periodoDesde = null;
		String periodoHasta = null;
		String periodo = "Todos";
		String fechaCorte = "Todos";
		DateFormat dateFormat = DateUtil.getDateFormatter();
		if(filtroConsultaRicDTO.getIdUnidadSupervisada() != null){
			MdiUnidadSupervisada mdiUnidadSupervisada = crud.find(filtroConsultaRicDTO.getIdUnidadSupervisada(), MdiUnidadSupervisada.class);
			codigoOsinergminEvp = mdiUnidadSupervisada.getCodigoOsinergmin();
		}else if(filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada() != null && !filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada().equals("")){
			codigoOsinergminEvp = filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada();
		}
		if(filtroConsultaRicDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroConsultaRicDTO.getIdProducto(), MdiProducto.class);
			nombreProducto = mdiProducto.getNombreLargo();
		}
		if(!filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde().equals("") && !filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta().equals("")){
			periodoDesde = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde();
			periodoHasta = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta();
			periodo = periodoDesde.substring(4, 6) + "/" + periodoDesde.substring(0, 4) + " " + "-" + " " +  periodoHasta.substring(4, 6) + "/" + periodoHasta.substring(0, 4);
		}else if(!filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde().equals("")){
			periodoDesde = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesDesde();
			periodo = "Desde" + " " + periodoDesde.substring(4, 6) + "/" + periodoDesde.substring(0, 4);
		}else if(!filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta().equals("")){
			periodoHasta = filtroConsultaRicDTO.getPeriodoRegistroDiarioInventarioCombustiblesHasta();
			periodo = "Hasta" + " " + periodoHasta.substring(4, 6) + "/" + periodoHasta.substring(0, 4);
		}
		if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde() != null && filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaCorte =  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde()) + " " + "-" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta());
		}else if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde() != null){
			fechaCorte = "Desde" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde());
		}else if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaCorte = "Hasta" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta());
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(1);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroConsultaRicDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(codigoOsinergminEvp);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(periodo);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(fechaCorte);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroConsultaRicDTO.setStartPage(currentPage);
			filtroConsultaRicDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listConsultaRicDTO = this.listarRankingModificacionesRic(filtroConsultaRicDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 1:
			        	sheet.setColumnWidth(i, 12000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
			int numeroColumna = 1;
			for(ConsultaRicDTO consultaRicDTO : listConsultaRicDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(consultaRicDTO.getCodigoOsinergminUnidadSupervisada() + " - " + consultaRicDTO.getNombreUnidadSupervisada());
				cell.setCellStyle(cellStyle);
				
				if(mostrarProducto){
					cell = row.createCell(startCol + 1);
					cell.setCellValue(consultaRicDTO.getNombreProducto());
					cell.setCellStyle(cellStyle);
					
					numeroColumna = 2;
				}
				
				cell = row.createCell(startCol + numeroColumna);
				cell.setCellValue(consultaRicDTO.getNumeroModificacionesRegistroDiarioInventarioCombustibles());
				cell.setCellStyle(cellStyle);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron registros de Ranking de modificaciones  del RIC");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,6);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,1);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	@Override
	public File generarListadoRankingMensajesConfirmacionHoraCorteRic(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Consulta RIC";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para consulta utilizados",
				"C\u00f3digo Osinergmin del EVP"
		};
		
		String[] columnas = {
				"C\u00f3digo de la confirmaci\u00f3n",
				"EVP",
				"N\u00famero actual de confirmaciones",
				"N\u00famero acumulado de confirmaciones"
		};

		int totalCount = this.getCantidadRankingMensajesConfirmacionHoraCorteRic(filtroConsultaRicDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ConsultaRicDTO> listConsultaRicDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String codigoOsinergminEvp = "Todos";
		if(filtroConsultaRicDTO.getIdUnidadSupervisada() != null){
			MdiUnidadSupervisada mdiUnidadSupervisada = crud.find(filtroConsultaRicDTO.getIdUnidadSupervisada(), MdiUnidadSupervisada.class);
			codigoOsinergminEvp = mdiUnidadSupervisada.getCodigoOsinergmin();
		}else if(filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada() != null && !filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada().equals("")){
			codigoOsinergminEvp = filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada();
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(2);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroConsultaRicDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(codigoOsinergminEvp);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroConsultaRicDTO.setStartPage(currentPage);
			filtroConsultaRicDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listConsultaRicDTO = this.listarRankingMensajesConfirmacionHoraCorteRic(filtroConsultaRicDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 1:
			        	sheet.setColumnWidth(i, 12000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ConsultaRicDTO consultaRicDTO : listConsultaRicDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(consultaRicDTO.getIdConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada().toString());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(consultaRicDTO.getCodigoOsinergminUnidadSupervisada() + " - " + consultaRicDTO.getNombreUnidadSupervisada());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(consultaRicDTO.getNumeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 3);
				cell.setCellValue(consultaRicDTO.getNumeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada());
				cell.setCellStyle(cellStyle);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron registros para el Ranking de mensajes de confirmación por hora de corte en el RIC");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,3);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,3);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,1);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,2,3);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	@Override
	public File generarListadoModificacionesCapacidadCompraScop(FiltroConsultaRicDTO filtroConsultaRicDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleRight = wb.createCellStyle();
		cellStyleRight.setFont(font);
		cellStyleRight.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleRight.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleRight.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleRight.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleRight.setAlignment(CellStyle.ALIGN_RIGHT);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Consulta RIC";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para consulta utilizados",
				"C\u00f3digo Osinergmin del EVP",
				"Producto",
				"Componente de almacenamiento",
				"Fecha de corte (desde-hasta)",
				"Tipo de operaci\u00f3n",
				"Fecha de operaci\u00f3n (desde-hasta)",
				"Estado de causal",
				"Estado de operaci\u00f3n"
		};
		
		String[] columnas = {
				"C\u00f3digo de la causal",
				"EVP",
				"Producto",
				"Componente de almacenamiento",
				"Fecha y hora de corte",
				"Tipo de operaci\u00f3n",
				"Fecha y hora de operaci\u00f3n",
				"Capacidad de compra implicada",
				"Estado de causal",
				"Estado de operaci\u00f3n"
		};

		int totalCount = this.getCantidadModificacionesCapacidadCompraScop(filtroConsultaRicDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ConsultaRicDTO> listConsultaRicDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String codigoOsinergminEvp = "Todos";
		String nombreProducto = "Todos";
		String nombreComponenteAlmacenamiento = "Todos";
		String fechaCorte = "Todos";
		String tipoOperacion = "Todos";
		String fechaOperacion = "Todos";
		String estadoCausal = "Todos";
		String estadoOperacion = "Todos";
		DateFormat dateFormat = DateUtil.getDateFormatter();
		if(filtroConsultaRicDTO.getIdUnidadSupervisada() != null){
			MdiUnidadSupervisada mdiUnidadSupervisada = crud.find(filtroConsultaRicDTO.getIdUnidadSupervisada(), MdiUnidadSupervisada.class);
			codigoOsinergminEvp = mdiUnidadSupervisada.getCodigoOsinergmin();
		}else if(filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada() != null && !filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada().equals("")){
			codigoOsinergminEvp = filtroConsultaRicDTO.getCodigoOsinergminUnidadSupervisada();
		}
		if(filtroConsultaRicDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroConsultaRicDTO.getIdProducto(), MdiProducto.class);
			nombreProducto = mdiProducto.getNombreLargo();
		}
		if(filtroConsultaRicDTO.getIdCompartimiento() != null){
			PghCompartimiento pghCompartimiento = crud.find(filtroConsultaRicDTO.getIdCompartimiento(), PghCompartimiento.class);
			nombreComponenteAlmacenamiento = "Tanque Nro. " + pghCompartimiento.getIdAlmacenamiento().getNumero().toString() + " Compartimiento Nro. " + pghCompartimiento.getNumero().toString() + " (" + pghCompartimiento.getCapacidad().toString() + " " + pghCompartimiento.getIdUnidMediCompartimiento().getAbreviatura() + ")";
		}
		if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde() != null && filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaCorte =  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde()) + " " + "-" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta());
		}else if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde() != null){
			fechaCorte = "Desde" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesDesde());
		}else if(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta() != null){
			fechaCorte = "Hasta" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesHasta());
		}
		if(!filtroConsultaRicDTO.getTipoOperacionModificacionCapacidadCompraScop().equals("")){
			MaestroColumnaDTO maestroColumnaDTO = maestroColumnaService.obtenerDatoGenericoScop(Constantes.DOMINIO_TIPOS_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO, filtroConsultaRicDTO.getTipoOperacionModificacionCapacidadCompraScop());
			if(maestroColumnaDTO != null){
				tipoOperacion = maestroColumnaDTO.getDescripcion();
			}
		}
		if(filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopDesde() != null && filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopHasta() != null){
			fechaOperacion =  dateFormat.format(filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopDesde()) + " " + "-" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopHasta());
		}else if(filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopDesde() != null){
			fechaOperacion = "Desde" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopDesde());
		}else if(filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopHasta() != null){
			fechaOperacion = "Hasta" + " " +  dateFormat.format(filtroConsultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopHasta());
		}
		if(!filtroConsultaRicDTO.getEstadoCausalBloqueoCapacidadCompraScop().equals("")){
			MaestroColumnaDTO maestroColumnaDTO = maestroColumnaService.obtenerDatoGenericoScop(Constantes.DOMINIO_ESTADOS_CAUSAL_BLOQUEO_CAPACIDAD_COMPRA_UO, filtroConsultaRicDTO.getEstadoCausalBloqueoCapacidadCompraScop());
			if(maestroColumnaDTO != null){
				estadoCausal = maestroColumnaDTO.getDescripcion();
			}
		}
		if(!filtroConsultaRicDTO.getEstadoOperacionModificacionCapacidadCompraScop().equals("")){
			MaestroColumnaDTO maestroColumnaDTO = maestroColumnaService.obtenerDatoGenericoScop(Constantes.DOMINIO_ESTADOS_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO, filtroConsultaRicDTO.getEstadoOperacionModificacionCapacidadCompraScop());
			if(maestroColumnaDTO != null){
				estadoOperacion = maestroColumnaDTO.getDescripcion();
			}
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(3);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroConsultaRicDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(codigoOsinergminEvp);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(nombreComponenteAlmacenamiento);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(fechaCorte);
					cell.setCellStyle(cellStyle);
				}else if(i == 8){
					cell.setCellValue(tipoOperacion);
					cell.setCellStyle(cellStyle);
				}else if(i == 9){
					cell.setCellValue(fechaOperacion);
					cell.setCellStyle(cellStyle);
				}else if(i == 10){
					cell.setCellValue(estadoCausal);
					cell.setCellStyle(cellStyle);
				}else if(i == 11){
					cell.setCellValue(estadoOperacion);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroConsultaRicDTO.setStartPage(currentPage);
			filtroConsultaRicDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listConsultaRicDTO = this.listarModificacionesCapacidadCompraScop(filtroConsultaRicDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 2:
			        case 5:
			        	sheet.setColumnWidth(i, 6000);
			        	break;
			        case 1:
			        	sheet.setColumnWidth(i, 12000);
			        	break;
			        case 3:
			        	sheet.setColumnWidth(i, 12000);
			        	break;
			        case 4:
			        	sheet.setColumnWidth(i, 7000);
			        	break;
			        case 6:
			        	sheet.setColumnWidth(i, 7000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ConsultaRicDTO consultaRicDTO : listConsultaRicDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(consultaRicDTO.getIdCausalBloqueoCapacidadCompraScop().toString());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(consultaRicDTO.getCodigoOsinergminUnidadSupervisada() + " - " + consultaRicDTO.getNombreUnidadSupervisada());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(consultaRicDTO.getNombreProducto());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 3);
				cell.setCellValue(consultaRicDTO.getNombreComponenteAlmacenamiento());
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 4);
				if(consultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesString() != null){
				    cell.setCellValue(consultaRicDTO.getFechaCorteRegistroDiarioInventarioCombustiblesString());
				    cell.setCellStyle(styleCellDateTime);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 5);
				cell.setCellValue(consultaRicDTO.getTipoOperacionModificacionCapacidadCompraScop());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 6);
				if(consultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopString() != null){
				    cell.setCellValue(consultaRicDTO.getFechaOperacionModificacionCapacidadCompraScopString());
				    cell.setCellStyle(styleCellDateTime);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 7);
				cell.setCellValue(consultaRicDTO.getCapacidadImplicadaOperacionModificacionCapacidadCompraScopString());
				cell.setCellStyle(cellStyleRight);
				
				cell = row.createCell(startCol + 8);
				cell.setCellValue(consultaRicDTO.getEstadoCausalBloqueoCapacidadCompraScop());
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 9);
				cell.setCellValue(consultaRicDTO.getEstadoOperacionModificacionCapacidadCompraScop());
				cell.setCellStyle(cellStyleCenter);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron Aumentos/disminuciones de capacidad de compra en el SCOP");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,5);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,5);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,2);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,3,5);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	public File generarListadoExistenciasCombustible(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		String codigoTipoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro();
		if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO)){
			return this.generarListadoExistenciasCombustiblePorDepartamento(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA)){
			return this.generarListadoExistenciasCombustiblePorProvincia(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO)){
			return this.generarListadoExistenciasCombustiblePorDistrito(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA)){
			return this.generarListadoExistenciasCombustiblePorZonaGeografica(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP)){
			return this.generarListadoExistenciasCombustiblePorEvp(filtroExistenciaCombustibleDTO);
		}else if(codigoTipoNivelExistenciaCombustibleMaestro.equals(Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO)){
			return this.generarListadoExistenciasCombustiblePorCompartimiento(filtroExistenciaCombustibleDTO);
		}else{
			return null;
		}
	}
	
	private Long getCantidadExistenciasCombustiblePorDepartamento(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorDepartamento(idDepartamento, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, true);
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorDepartamento(idDepartamento, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		//ejecución del query
		BigDecimal count = (BigDecimal)(crud.findByNativeQuery(nativeQuery, parameters, null, null).get(0));
    	return new Long(count.longValue());
	}
	
	private Long getCantidadExistenciasCombustiblePorProvincia(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		String idProvincia = filtroExistenciaCombustibleDTO.getIdProvincia();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorProvincia(idDepartamento, idProvincia, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, true);
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorProvincia(idDepartamento, idProvincia, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		//ejecución del query
		BigDecimal count = (BigDecimal)(crud.findByNativeQuery(nativeQuery, parameters, null, null).get(0));
    	return new Long(count.longValue());
	}
	
	private Long getCantidadExistenciasCombustiblePorDistrito(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		String idProvincia = filtroExistenciaCombustibleDTO.getIdProvincia();
		String idDistrito = filtroExistenciaCombustibleDTO.getIdDistrito();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorDistrito(idDepartamento, idProvincia, idDistrito, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, true);
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorDistrito(idDepartamento, idProvincia, idDistrito, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		//ejecución del query
		BigDecimal count = (BigDecimal)(crud.findByNativeQuery(nativeQuery, parameters, null, null).get(0));
    	return new Long(count.longValue());
	}
	
	private Long getCantidadExistenciasCombustiblePorZonaGeografica(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		Long idZonaGeografica = filtroExistenciaCombustibleDTO.getIdZonaGeografica();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorZonaGeografica(idZonaGeografica, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, true);
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorZonaGeografica(idZonaGeografica, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		//ejecución del query
		BigDecimal count = (BigDecimal)(crud.findByNativeQuery(nativeQuery, parameters, null, null).get(0));
    	return new Long(count.longValue());
	}
	
	private Long getCantidadExistenciasCombustiblePorEvp(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		String idProvincia = filtroExistenciaCombustibleDTO.getIdProvincia();
		String idDistrito = filtroExistenciaCombustibleDTO.getIdDistrito();
		String codigoOsinergminUnidadSupervisada = filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorEvp(idDepartamento, idProvincia, idDistrito, codigoOsinergminUnidadSupervisada, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, true);
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorEvp(idDepartamento, idProvincia, idDistrito, codigoOsinergminUnidadSupervisada, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		//ejecución del query
		BigDecimal count = (BigDecimal)(crud.findByNativeQuery(nativeQuery, parameters, null, null).get(0));
    	return new Long(count.longValue());
	}
	
	private Long getCantidadExistenciasCombustiblePorCompartimiento(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		String idProvincia = filtroExistenciaCombustibleDTO.getIdProvincia();
		String idDistrito = filtroExistenciaCombustibleDTO.getIdDistrito();
		String codigoOsinergminUnidadSupervisada = filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		Long idCompartimiento = filtroExistenciaCombustibleDTO.getIdCompartimiento();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorCompartimiento(idDepartamento, idProvincia, idDistrito, codigoOsinergminUnidadSupervisada, idProducto, idCompartimiento, codigoRiesgoNivelExistenciaCombustibleMaestro, true);
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorCompartimiento(idDepartamento, idProvincia, idDistrito, codigoOsinergminUnidadSupervisada, idProducto, idCompartimiento, codigoRiesgoNivelExistenciaCombustibleMaestro);
		//ejecución del query
		BigDecimal count = (BigDecimal)(crud.findByNativeQuery(nativeQuery, parameters, null, null).get(0));
    	return new Long(count.longValue());
	}
	
	private List<ExistenciaCombustibleDTO> listarExistenciasCombustiblePorDepartamento(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorDepartamento(idDepartamento, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, false);
		
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorDepartamento(idDepartamento, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		
		//ejecución del query
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = new ArrayList<ExistenciaCombustibleDTO>();
    	
		Integer startIndex = null;
		if(filtroExistenciaCombustibleDTO.getRowsPerPage() != null && filtroExistenciaCombustibleDTO.getStartPage() != null){
    		startIndex = new Integer(filtroExistenciaCombustibleDTO.getRowsPerPage().intValue() * (filtroExistenciaCombustibleDTO.getStartPage().intValue() - 1));
    	}
    	
    	List<Object[]> results = (List<Object[]>)crud.findByNativeQuery(nativeQuery, parameters, 
        		startIndex, filtroExistenciaCombustibleDTO.getRowsPerPage());
    	
    	if(results != null && results.size() > 0){
    		ExistenciaCombustibleDTO existenciaCombustibleDTO = null;
    		for(Object[] datos : results){
    			if(datos != null){
    				existenciaCombustibleDTO = new ExistenciaCombustibleDTO();
    				if(datos[0] != null){
    					existenciaCombustibleDTO.setDepartamento(datos[0].toString());
    				}
    				if(datos[1] != null){
    					existenciaCombustibleDTO.setProducto(datos[1].toString());
    				}
    				if(datos[2] != null){
    					existenciaCombustibleDTO.setUnidadMedida(datos[2].toString().toUpperCase());
    				}
    				if(datos[3] != null){
    					existenciaCombustibleDTO.setCapacidadTotal(new BigDecimal(datos[3].toString()));
    				}
    				if(datos[4] != null){
    					existenciaCombustibleDTO.setCapacidadOcupada(new BigDecimal(datos[4].toString()));
    				}
    				if(datos[5] != null){
    					existenciaCombustibleDTO.setCapacidadDisponible(new BigDecimal(datos[5].toString()));
    				}
    				if(datos[6] != null){
    					existenciaCombustibleDTO.setCodigoRiesgoNivelExistencia(datos[6].toString());
    				}
    				if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia() != null){
						if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO);
						}
					}
        			listExistenciaCombustibleDTO.add(existenciaCombustibleDTO);
    			}
    		}
    	}
    	return listExistenciaCombustibleDTO;	
	}
	
	private List<ExistenciaCombustibleDTO> listarExistenciasCombustiblePorProvincia(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		String idProvincia = filtroExistenciaCombustibleDTO.getIdProvincia();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorProvincia(idDepartamento, idProvincia, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, false);
		
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorProvincia(idDepartamento, idProvincia, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		
		//ejecución del query
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = new ArrayList<ExistenciaCombustibleDTO>();
    	
		Integer startIndex = null;
		if(filtroExistenciaCombustibleDTO.getRowsPerPage() != null && filtroExistenciaCombustibleDTO.getStartPage() != null){
    		startIndex = new Integer(filtroExistenciaCombustibleDTO.getRowsPerPage().intValue() * (filtroExistenciaCombustibleDTO.getStartPage().intValue() - 1));
    	}
    	
    	List<Object[]> results = (List<Object[]>)crud.findByNativeQuery(nativeQuery, parameters, 
        		startIndex, filtroExistenciaCombustibleDTO.getRowsPerPage());
    	
    	if(results != null && results.size() > 0){
    		ExistenciaCombustibleDTO existenciaCombustibleDTO = null;
    		for(Object[] datos : results){
    			if(datos != null){
    				existenciaCombustibleDTO = new ExistenciaCombustibleDTO();
    				if(datos[0] != null){
    					existenciaCombustibleDTO.setDepartamento(datos[0].toString());
    				}
    				if(datos[1] != null){
    					existenciaCombustibleDTO.setProvincia(datos[1].toString());
    				}
    				if(datos[2] != null){
    					existenciaCombustibleDTO.setProducto(datos[2].toString());
    				}
    				if(datos[3] != null){
    					existenciaCombustibleDTO.setUnidadMedida(datos[3].toString().toUpperCase());
    				}
    				if(datos[4] != null){
    					existenciaCombustibleDTO.setCapacidadTotal(new BigDecimal(datos[4].toString()));
    				}
    				if(datos[5] != null){
    					existenciaCombustibleDTO.setCapacidadOcupada(new BigDecimal(datos[5].toString()));
    				}
    				if(datos[6] != null){
    					existenciaCombustibleDTO.setCapacidadDisponible(new BigDecimal(datos[6].toString()));
    				}
    				if(datos[7] != null){
    					existenciaCombustibleDTO.setCodigoRiesgoNivelExistencia(datos[7].toString());
    				}
    				if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia() != null){
						if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO);
						}
					}
        			listExistenciaCombustibleDTO.add(existenciaCombustibleDTO);
    			}
    		}
    	}
    	return listExistenciaCombustibleDTO;	
	}
	
	private List<ExistenciaCombustibleDTO> listarExistenciasCombustiblePorDistrito(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		String idProvincia = filtroExistenciaCombustibleDTO.getIdProvincia();
		String idDistrito = filtroExistenciaCombustibleDTO.getIdDistrito();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorDistrito(idDepartamento, idProvincia, idDistrito, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, false);
		
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorDistrito(idDepartamento, idProvincia, idDistrito, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		
		//ejecución del query
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = new ArrayList<ExistenciaCombustibleDTO>();
    	
		Integer startIndex = null;
		if(filtroExistenciaCombustibleDTO.getRowsPerPage() != null && filtroExistenciaCombustibleDTO.getStartPage() != null){
    		startIndex = new Integer(filtroExistenciaCombustibleDTO.getRowsPerPage().intValue() * (filtroExistenciaCombustibleDTO.getStartPage().intValue() - 1));
    	}
    	
    	List<Object[]> results = (List<Object[]>)crud.findByNativeQuery(nativeQuery, parameters, 
        		startIndex, filtroExistenciaCombustibleDTO.getRowsPerPage());
    	
    	if(results != null && results.size() > 0){
    		ExistenciaCombustibleDTO existenciaCombustibleDTO = null;
    		for(Object[] datos : results){
    			if(datos != null){
    				existenciaCombustibleDTO = new ExistenciaCombustibleDTO();
    				if(datos[0] != null){
    					existenciaCombustibleDTO.setDepartamento(datos[0].toString());
    				}
    				if(datos[1] != null){
    					existenciaCombustibleDTO.setProvincia(datos[1].toString());
    				}
    				if(datos[2] != null){
    					existenciaCombustibleDTO.setDistrito(datos[2].toString());
    				}
    				if(datos[3] != null){
    					existenciaCombustibleDTO.setProducto(datos[3].toString());
    				}
    				if(datos[4] != null){
    					existenciaCombustibleDTO.setUnidadMedida(datos[4].toString().toUpperCase());
    				}
    				if(datos[5] != null){
    					existenciaCombustibleDTO.setCapacidadTotal(new BigDecimal(datos[5].toString()));
    				}
    				if(datos[6] != null){
    					existenciaCombustibleDTO.setCapacidadOcupada(new BigDecimal(datos[6].toString()));
    				}
    				if(datos[7] != null){
    					existenciaCombustibleDTO.setCapacidadDisponible(new BigDecimal(datos[7].toString()));
    				}
    				if(datos[8] != null){
    					existenciaCombustibleDTO.setCodigoRiesgoNivelExistencia(datos[8].toString());
    				}
    				if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia() != null){
						if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO);
						}
					}
        			listExistenciaCombustibleDTO.add(existenciaCombustibleDTO);
    			}
    		}
    	}
    	return listExistenciaCombustibleDTO;	
	}
	
	private List<ExistenciaCombustibleDTO> listarExistenciasCombustiblePorZonaGeografica(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		Long idZonaGeografica = filtroExistenciaCombustibleDTO.getIdZonaGeografica();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorZonaGeografica(idZonaGeografica, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, false);
		
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorZonaGeografica(idZonaGeografica, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		
		//ejecución del query
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = new ArrayList<ExistenciaCombustibleDTO>();
    	
		Integer startIndex = null;
		if(filtroExistenciaCombustibleDTO.getRowsPerPage() != null && filtroExistenciaCombustibleDTO.getStartPage() != null){
    		startIndex = new Integer(filtroExistenciaCombustibleDTO.getRowsPerPage().intValue() * (filtroExistenciaCombustibleDTO.getStartPage().intValue() - 1));
    	}
    	
    	List<Object[]> results = (List<Object[]>)crud.findByNativeQuery(nativeQuery, parameters, 
        		startIndex, filtroExistenciaCombustibleDTO.getRowsPerPage());
    	
    	if(results != null && results.size() > 0){
    		ExistenciaCombustibleDTO existenciaCombustibleDTO = null;
    		for(Object[] datos : results){
    			if(datos != null){
    				existenciaCombustibleDTO = new ExistenciaCombustibleDTO();
    				if(datos[0] != null){
    					existenciaCombustibleDTO.setZonaGeografica(datos[0].toString());
    				}
    				if(datos[1] != null){
    					existenciaCombustibleDTO.setProducto(datos[1].toString());
    				}
    				if(datos[2] != null){
    					existenciaCombustibleDTO.setUnidadMedida(datos[2].toString().toUpperCase());
    				}
    				if(datos[3] != null){
    					existenciaCombustibleDTO.setCapacidadTotal(new BigDecimal(datos[3].toString()));
    				}
    				if(datos[4] != null){
    					existenciaCombustibleDTO.setCapacidadOcupada(new BigDecimal(datos[4].toString()));
    				}
    				if(datos[5] != null){
    					existenciaCombustibleDTO.setCapacidadDisponible(new BigDecimal(datos[5].toString()));
    				}
    				if(datos[6] != null){
    					existenciaCombustibleDTO.setCodigoRiesgoNivelExistencia(datos[6].toString());
    				}
    				if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia() != null){
						if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO);
						}
					}
        			listExistenciaCombustibleDTO.add(existenciaCombustibleDTO);
    			}
    		}
    	}
    	return listExistenciaCombustibleDTO;	
	}
	
	private List<ExistenciaCombustibleDTO> listarExistenciasCombustiblePorEvp(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		String idProvincia = filtroExistenciaCombustibleDTO.getIdProvincia();
		String idDistrito = filtroExistenciaCombustibleDTO.getIdDistrito();
		String codigoOsinergminUnidadSupervisada = filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorEvp(idDepartamento, idProvincia, idDistrito, codigoOsinergminUnidadSupervisada, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro, false);
		
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorEvp(idDepartamento, idProvincia, idDistrito, codigoOsinergminUnidadSupervisada, idProducto, codigoRiesgoNivelExistenciaCombustibleMaestro);
		
		//ejecución del query
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = new ArrayList<ExistenciaCombustibleDTO>();
    	
		Integer startIndex = null;
		if(filtroExistenciaCombustibleDTO.getRowsPerPage() != null && filtroExistenciaCombustibleDTO.getStartPage() != null){
    		startIndex = new Integer(filtroExistenciaCombustibleDTO.getRowsPerPage().intValue() * (filtroExistenciaCombustibleDTO.getStartPage().intValue() - 1));
    	}
    	
    	List<Object[]> results = (List<Object[]>)crud.findByNativeQuery(nativeQuery, parameters, 
        		startIndex, filtroExistenciaCombustibleDTO.getRowsPerPage());
    	
    	if(results != null && results.size() > 0){
    		ExistenciaCombustibleDTO existenciaCombustibleDTO = null;
    		for(Object[] datos : results){
    			if(datos != null){
    				existenciaCombustibleDTO = new ExistenciaCombustibleDTO();
    				if(datos[0] != null){
    					existenciaCombustibleDTO.setDepartamento(datos[0].toString());
    				}
    				if(datos[1] != null){
    					existenciaCombustibleDTO.setProvincia(datos[1].toString());
    				}
    				if(datos[2] != null){
    					existenciaCombustibleDTO.setDistrito(datos[2].toString());
    				}
    				if(datos[3] != null && datos[4] != null){
    					existenciaCombustibleDTO.setEvp(datos[3].toString() + " - " + datos[4].toString());
    				}
    				if(datos[5] != null){
    					existenciaCombustibleDTO.setProducto(datos[5].toString());
    				}
    				if(datos[6] != null){
    					existenciaCombustibleDTO.setUnidadMedida(datos[6].toString().toUpperCase());
    				}
    				if(datos[7] != null){
    					existenciaCombustibleDTO.setCapacidadTotal(new BigDecimal(datos[7].toString()));
    				}
    				if(datos[8] != null){
    					existenciaCombustibleDTO.setCapacidadOcupada(new BigDecimal(datos[8].toString()));
    				}
    				if(datos[9] != null){
    					existenciaCombustibleDTO.setCapacidadDisponible(new BigDecimal(datos[9].toString()));
    				}
    				if(datos[10] != null){
    					existenciaCombustibleDTO.setCodigoRiesgoNivelExistencia(datos[10].toString());
    				}
    				if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia() != null){
						if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO);
						}
					}
        			listExistenciaCombustibleDTO.add(existenciaCombustibleDTO);
    			}
    		}
    	}
    	return listExistenciaCombustibleDTO;	
	}
	
	private List<ExistenciaCombustibleDTO> listarExistenciasCombustiblePorCompartimiento(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		//filtros a utilizar en el query
		String idDepartamento = filtroExistenciaCombustibleDTO.getIdDepartamento();
		String idProvincia = filtroExistenciaCombustibleDTO.getIdProvincia();
		String idDistrito = filtroExistenciaCombustibleDTO.getIdDistrito();
		String codigoOsinergminUnidadSupervisada = filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada();
		Long idProducto = filtroExistenciaCombustibleDTO.getIdProducto();
		Long idCompartimiento = filtroExistenciaCombustibleDTO.getIdCompartimiento();
		String codigoRiesgoNivelExistenciaCombustibleMaestro = filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro();
		
		//obtención del query en SQL nativo
		String nativeQuery = this.obtenerNativeQuerySeguimientoExistenciasCombustiblesPorCompartimiento(idDepartamento, idProvincia, idDistrito, codigoOsinergminUnidadSupervisada, idProducto, idCompartimiento, codigoRiesgoNivelExistenciaCombustibleMaestro, false);
		
		//obtención de parámetros para el query
		Map<String, Object> parameters = this.obtenerQueryParametersSeguimientoExistenciasCombustiblesPorCompartimiento(idDepartamento, idProvincia, idDistrito, codigoOsinergminUnidadSupervisada, idProducto, idCompartimiento, codigoRiesgoNivelExistenciaCombustibleMaestro);
		
		//ejecución del query
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = new ArrayList<ExistenciaCombustibleDTO>();
    	
		Integer startIndex = null;
		if(filtroExistenciaCombustibleDTO.getRowsPerPage() != null && filtroExistenciaCombustibleDTO.getStartPage() != null){
    		startIndex = new Integer(filtroExistenciaCombustibleDTO.getRowsPerPage().intValue() * (filtroExistenciaCombustibleDTO.getStartPage().intValue() - 1));
    	}
    	
    	List<Object[]> results = (List<Object[]>)crud.findByNativeQuery(nativeQuery, parameters, 
        		startIndex, filtroExistenciaCombustibleDTO.getRowsPerPage());
    	
    	if(results != null && results.size() > 0){
    		ExistenciaCombustibleDTO existenciaCombustibleDTO = null;
    		for(Object[] datos : results){
    			if(datos != null){
    				existenciaCombustibleDTO = new ExistenciaCombustibleDTO();
    				if(datos[0] != null){
    					existenciaCombustibleDTO.setDepartamento(datos[0].toString());
    				}
    				if(datos[1] != null){
    					existenciaCombustibleDTO.setProvincia(datos[1].toString());
    				}
    				if(datos[2] != null){
    					existenciaCombustibleDTO.setDistrito(datos[2].toString());
    				}
    				if(datos[3] != null && datos[4] != null){
    					existenciaCombustibleDTO.setEvp(datos[3].toString() + " - " + datos[4].toString());
    				}
    				if(datos[5] != null){
    					existenciaCombustibleDTO.setProducto(datos[5].toString());
    				}
    				if(datos[6] != null){
    					existenciaCombustibleDTO.setComponenteAlmacenamiento(datos[6].toString());
    				}
    				if(datos[7] != null){
    					existenciaCombustibleDTO.setUnidadMedida(datos[7].toString().toUpperCase());
    				}
    				if(datos[8] != null){
    					existenciaCombustibleDTO.setCapacidadTotal(new BigDecimal(datos[8].toString()));
    				}
    				if(datos[9] != null){
    					existenciaCombustibleDTO.setCapacidadOcupada(new BigDecimal(datos[9].toString()));
    				}
    				if(datos[10] != null){
    					existenciaCombustibleDTO.setCapacidadDisponible(new BigDecimal(datos[10].toString()));
    				}
    				if(datos[11] != null){
    					existenciaCombustibleDTO.setCodigoRiesgoNivelExistencia(datos[11].toString());
    				}
    				if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia() != null){
						if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
						}else if(existenciaCombustibleDTO.getCodigoRiesgoNivelExistencia().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
							existenciaCombustibleDTO.setNombreRiesgoNivelExistencia(Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO);
						}
					}
        			listExistenciaCombustibleDTO.add(existenciaCombustibleDTO);
    			}
    		}
    	}
    	return listExistenciaCombustibleDTO;	
	}
	
	private String obtenerNativeQuerySeguimientoExistenciasCombustiblesPorDepartamento(String idDepartamento, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro, boolean mostrarCuenta) throws Exception {
		StringBuilder strQuery = new StringBuilder();
		strQuery.append("SELECT ");
		if(!mostrarCuenta){
			strQuery.append("REP2.DEPARTAMENTO, REP2.PRODUCTO, REP2.UNIDAD_MEDIDA, REP2.CAPACIDAD_TOTAL, REP2.CAPACIDAD_OCUPADA, REP2.CAPACIDAD_DISPONIBLE, REP2.NIVEL_EXISTENCIA ");
		}else{
			strQuery.append("COUNT(1) ");
		}
		strQuery.append("FROM ");
		strQuery.append("( ");
		strQuery.append("	SELECT REP.DEPARTAMENTO, REP.PRODUCTO, REP.UNIDAD_MEDIDA, REP.CAPACIDAD_TOTAL, REP.CAPACIDAD_OCUPADA, "); 
		strQuery.append("	(REP.CAPACIDAD_TOTAL - REP.CAPACIDAD_OCUPADA) CAPACIDAD_DISPONIBLE, "); 
		strQuery.append("	CASE NVL(NEC.ID_NIVEL_EXISTENCIA_COMB, -1) ");
		strQuery.append("		WHEN -1 THEN ");
		strQuery.append("			CASE ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL >= 0 AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleAlto) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleAlto ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleAlto AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleMedio) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleMedio ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleMedio AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleBajo) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleBajo ");
		strQuery.append("				ELSE ");
		strQuery.append("					:codigoNivelExistenciaCombustibleAdecuado ");
		strQuery.append("			END ");
		strQuery.append("		ELSE ");
		strQuery.append("			NVL(RNEC.CODIGO, :codigoNivelExistenciaCombustibleAdecuado) ");
		strQuery.append("	END NIVEL_EXISTENCIA ");
		strQuery.append("	FROM ");
		strQuery.append("	( ");
		strQuery.append("		SELECT DUS.ID_DEPARTAMENTO, U.NOMBRE DEPARTAMENTO, RIC.ID_PRODUCTO, P.NOMBRE_LARGO PRODUCTO, UM.ABREVIATURA UNIDAD_MEDIDA, "); 
		strQuery.append("		SUM(CAP.CAPACIDAD_MAXIMA) CAPACIDAD_TOTAL, SUM(RIC.EXISTENCIA_FISICA_ACTUAL) CAPACIDAD_OCUPADA ");
		strQuery.append("		FROM MDI_UNIDAD_SUPERVISADA US ");
		strQuery.append("		INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA DUS ON (DUS.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND DUS.ID_TIPO_DIRECCION = :idTipoDireccionInstalacionMaestro AND DUS.ESTADO = :estadoActivo) ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO, SUM(RIC_COMP.EXISTENCIA_FISICA_ACTUAL) EXISTENCIA_FISICA_ACTUAL ");
		strQuery.append("			FROM ");
		strQuery.append("			( ");
		strQuery.append("				SELECT ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO, EXISTENCIA_FISICA_ACTUAL, ROW_NUMBER() OVER(PARTITION BY ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO ORDER BY FECHA_CORTE DESC) ORDEN ");
		strQuery.append("				FROM PGH_REG_DIARIO_INV_COMB ");
		strQuery.append("				WHERE ESTADO = :estadoActivo ");
		strQuery.append("			) RIC_COMP ");
		strQuery.append("			WHERE RIC_COMP.ORDEN = 1 ");
		strQuery.append("			GROUP BY RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO ");
		strQuery.append("		) RIC ON RIC.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ID_UNIDAD_MEDIDA, SUM(C.CAPACIDAD) CAPACIDAD_MAXIMA ");
		strQuery.append("			FROM PGH_PRODUCTO_X_COMPARTIMIENTO PC ");
		strQuery.append("			INNER JOIN PGH_COMPARTIMIENTO C ON C.ID_COMPARTIMIENTO = PC.ID_COMPARTIMIENTO ");
		strQuery.append("			INNER JOIN PGH_ALMACENAMIENTO A ON A.ID_ALMACENAMIENTO = C.ID_ALMACENAMIENTO ");
		strQuery.append("			WHERE PC.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND PC.ESTADO = :estadoActivo ");
		strQuery.append("			AND C.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND C.ESTADO = :estadoActivo ");
		strQuery.append("			AND A.ID_TIPO_ESTADO IN (:idEstadoTanqueClOperativoMaestro, :idEstadoTanqueClOperativoParcialMaestro) ");
		strQuery.append("			AND A.ESTADO = :estadoActivo ");
		strQuery.append("			GROUP BY A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ");
		strQuery.append("		) CAP ON (CAP.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND CAP.ID_PRODUCTO = RIC.ID_PRODUCTO) ");
		strQuery.append("		INNER JOIN MDI_PRODUCTO P ON P.ID_PRODUCTO = RIC.ID_PRODUCTO ");
		strQuery.append("		INNER JOIN MDI_UNIDAD_MEDIDA UM ON UM.ID_UNIDAD_MEDIDA = CAP.ID_UNIDAD_MEDIDA ");
		strQuery.append("		INNER JOIN MDI_UBIGEO U ON (U.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND U.ID_PROVINCIA = '00' AND U.ID_DISTRITO = '00') ");
		strQuery.append("		WHERE US.ESTADO = :estadoActivo ");
		if(idDepartamento != null && !idDepartamento.equals("")){
			strQuery.append("		AND DUS.ID_DEPARTAMENTO = :idDepartamento ");
		}
		if(idProducto != null){
			strQuery.append("		AND RIC.ID_PRODUCTO = :idProducto ");
		}
		strQuery.append("		GROUP BY DUS.ID_DEPARTAMENTO, U.NOMBRE, RIC.ID_PRODUCTO, P.NOMBRE_LARGO, UM.ABREVIATURA ");
		strQuery.append("	) REP ");
		strQuery.append("	LEFT JOIN PGH_NIVEL_EXISTENCIA_COMB NEC ON (NEC.ID_TIPO_NIV_EXIST_COMB_MAESTRO = :idTipoNivelExistenciaCombustiblePorDepartamentoMaestro AND NEC.ID_DEPARTAMENTO = REP.ID_DEPARTAMENTO AND NEC.ID_PRODUCTO = REP.ID_PRODUCTO AND NEC.ESTADO = :estadoActivo) ");
		strQuery.append("	LEFT JOIN PGH_ALERTA_NIV_EXIST_COMB ANEC ON ( ");
		strQuery.append("		ANEC.ID_NIVEL_EXISTENCIA_COMB = NEC.ID_NIVEL_EXISTENCIA_COMB "); 
		strQuery.append("		AND ( ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(REP.CAPACIDAD_OCUPADA > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND REP.CAPACIDAD_OCUPADA <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("			OR ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("		) ");
		strQuery.append("		AND ANEC.ESTADO = :estadoActivo ");
		strQuery.append("	) ");
		strQuery.append("	LEFT JOIN MDI_MAESTRO_COLUMNA RNEC ON RNEC.ID_MAESTRO_COLUMNA = ANEC.ID_RIESG_NIV_EXIS_COMB_MAESTRO ");
		strQuery.append(") REP2 ");
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			strQuery.append("WHERE REP2.NIVEL_EXISTENCIA = :codigoRiesgoNivelExistenciaCombustible ");
		}
		strQuery.append("ORDER BY REP2.DEPARTAMENTO ");
		
		return strQuery.toString();
	}
	
	private Map<String, Object> obtenerQueryParametersSeguimientoExistenciasCombustiblesPorDepartamento(String idDepartamento, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro) throws Exception {
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleAltoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleMedioMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleBajoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
		MaestroColumnaDTO tipoDireccionInstalacionMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_DIRECCION, Constantes.CODIGO_TIPO_DIRECCION_INSTALACION);
		MaestroColumnaDTO tipoNivelExistenciaCombustiblePorDepartamentoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE);
		QueryParameter parameters = QueryParameter.with("codigoRiesgoNivelExistenciaCombustibleAlto", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)
				.and("codigoRiesgoNivelExistenciaCombustibleMedio", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)
				.and("codigoRiesgoNivelExistenciaCombustibleBajo", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)
				.and("codigoNivelExistenciaCombustibleAdecuado", Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)
				.and("umbralDefaultNivelesExistenciaCombustibleAlto", new Long(umbralDefaultNivelesExistenciaCombustibleAltoMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleMedio", new Long(umbralDefaultNivelesExistenciaCombustibleMedioMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleBajo", new Long(umbralDefaultNivelesExistenciaCombustibleBajoMaestro.getDescripcion()))
				.and("idTipoDireccionInstalacionMaestro", tipoDireccionInstalacionMaestro.getIdMaestroColumna())
				.and("idEstadoProductoCompartimientoOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO))
				.and("idEstadoTanqueClOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO))
				.and("idEstadoTanqueClOperativoParcialMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL))
				.and("idTipoNivelExistenciaCombustiblePorDepartamentoMaestro", tipoNivelExistenciaCombustiblePorDepartamentoMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro", tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro", tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro.getIdMaestroColumna())
				.and("estadoActivo", Constantes.ESTADO_ACTIVO);
		if(idDepartamento != null && !idDepartamento.equals("")){
			parameters = parameters.and("idDepartamento", idDepartamento);
		}
		if(idProducto != null){
			parameters = parameters.and("idProducto", idProducto);
		}
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			parameters = parameters.and("codigoRiesgoNivelExistenciaCombustible", codigoRiesgoNivelExistenciaCombustibleMaestro);
		}
		return parameters.parameters();
	}
	
	private String obtenerNativeQuerySeguimientoExistenciasCombustiblesPorProvincia(String idDepartamento, String idProvincia, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro, boolean mostrarCuenta) throws Exception {
		StringBuilder strQuery = new StringBuilder();
		strQuery.append("SELECT ");
		if(!mostrarCuenta){
			strQuery.append("REP2.DEPARTAMENTO, REP2.PROVINCIA, REP2.PRODUCTO, REP2.UNIDAD_MEDIDA, REP2.CAPACIDAD_TOTAL, REP2.CAPACIDAD_OCUPADA, REP2.CAPACIDAD_DISPONIBLE, REP2.NIVEL_EXISTENCIA ");
		}else{
			strQuery.append("COUNT(1) ");
		}
		strQuery.append("FROM ");
		strQuery.append("( ");
		strQuery.append("	SELECT REP.DEPARTAMENTO, REP.PROVINCIA, REP.PRODUCTO, REP.UNIDAD_MEDIDA, REP.CAPACIDAD_TOTAL, REP.CAPACIDAD_OCUPADA, ");
		strQuery.append("	(REP.CAPACIDAD_TOTAL - REP.CAPACIDAD_OCUPADA) CAPACIDAD_DISPONIBLE, "); 
		strQuery.append("	CASE NVL(NEC.ID_NIVEL_EXISTENCIA_COMB, -1) ");
		strQuery.append("		WHEN -1 THEN ");
		strQuery.append("			CASE ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL >= 0 AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleAlto) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleAlto ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleAlto AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleMedio) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleMedio ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleMedio AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleBajo) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleBajo ");
		strQuery.append("				ELSE ");
		strQuery.append("					:codigoNivelExistenciaCombustibleAdecuado ");
		strQuery.append("			END ");
		strQuery.append("		ELSE ");
		strQuery.append("			NVL(RNEC.CODIGO, :codigoNivelExistenciaCombustibleAdecuado) ");
		strQuery.append("	END NIVEL_EXISTENCIA ");
		strQuery.append("	FROM ");
		strQuery.append("	( ");
		strQuery.append("		SELECT DUS.ID_DEPARTAMENTO, DUS.ID_PROVINCIA, UD.NOMBRE DEPARTAMENTO, UP.NOMBRE PROVINCIA, RIC.ID_PRODUCTO, P.NOMBRE_LARGO PRODUCTO, UM.ABREVIATURA UNIDAD_MEDIDA, "); 
		strQuery.append("		SUM(CAP.CAPACIDAD_MAXIMA) CAPACIDAD_TOTAL, SUM(RIC.EXISTENCIA_FISICA_ACTUAL) CAPACIDAD_OCUPADA ");
		strQuery.append("		FROM MDI_UNIDAD_SUPERVISADA US ");
		strQuery.append("		INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA DUS ON (DUS.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND DUS.ID_TIPO_DIRECCION = :idTipoDireccionInstalacionMaestro AND DUS.ESTADO = :estadoActivo) ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO, SUM(RIC_COMP.EXISTENCIA_FISICA_ACTUAL) EXISTENCIA_FISICA_ACTUAL ");
		strQuery.append("			FROM ");
		strQuery.append("			( ");
		strQuery.append("				SELECT ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO, EXISTENCIA_FISICA_ACTUAL, ROW_NUMBER() OVER(PARTITION BY ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO ORDER BY FECHA_CORTE DESC) ORDEN ");
		strQuery.append("				FROM PGH_REG_DIARIO_INV_COMB ");
		strQuery.append("				WHERE ESTADO = :estadoActivo ");
		strQuery.append("			) RIC_COMP ");
		strQuery.append("			WHERE RIC_COMP.ORDEN = 1 ");
		strQuery.append("			GROUP BY RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO ");
		strQuery.append("		) RIC ON RIC.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ID_UNIDAD_MEDIDA, SUM(C.CAPACIDAD) CAPACIDAD_MAXIMA ");
		strQuery.append("			FROM PGH_PRODUCTO_X_COMPARTIMIENTO PC ");
		strQuery.append("			INNER JOIN PGH_COMPARTIMIENTO C ON C.ID_COMPARTIMIENTO = PC.ID_COMPARTIMIENTO ");
		strQuery.append("			INNER JOIN PGH_ALMACENAMIENTO A ON A.ID_ALMACENAMIENTO = C.ID_ALMACENAMIENTO ");
		strQuery.append("			WHERE PC.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND PC.ESTADO = :estadoActivo ");
		strQuery.append("			AND C.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND C.ESTADO = :estadoActivo ");
		strQuery.append("			AND A.ID_TIPO_ESTADO IN (:idEstadoTanqueClOperativoMaestro, :idEstadoTanqueClOperativoParcialMaestro) ");
		strQuery.append("			AND A.ESTADO = :estadoActivo ");
		strQuery.append("			GROUP BY A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ");
		strQuery.append("		) CAP ON (CAP.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND CAP.ID_PRODUCTO = RIC.ID_PRODUCTO) ");
		strQuery.append("		INNER JOIN MDI_PRODUCTO P ON P.ID_PRODUCTO = RIC.ID_PRODUCTO ");
		strQuery.append("		INNER JOIN MDI_UNIDAD_MEDIDA UM ON UM.ID_UNIDAD_MEDIDA = CAP.ID_UNIDAD_MEDIDA ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UD ON (UD.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UD.ID_PROVINCIA = '00' AND UD.ID_DISTRITO = '00') ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UP ON (UP.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UP.ID_PROVINCIA = DUS.ID_PROVINCIA AND UP.ID_DISTRITO = '00') ");
		strQuery.append("		WHERE US.ESTADO = :estadoActivo ");
		if(idDepartamento != null && !idDepartamento.equals("")){
			strQuery.append("		AND DUS.ID_DEPARTAMENTO = :idDepartamento ");
		}
		if(idProvincia != null && !idProvincia.equals("")){
			strQuery.append("		AND DUS.ID_PROVINCIA = :idProvincia ");
		}
		if(idProducto != null){
			strQuery.append("		AND RIC.ID_PRODUCTO = :idProducto ");
		}
		strQuery.append("		GROUP BY DUS.ID_DEPARTAMENTO, DUS.ID_PROVINCIA, UD.NOMBRE, UP.NOMBRE, RIC.ID_PRODUCTO, P.NOMBRE_LARGO, UM.ABREVIATURA ");
		strQuery.append("	) REP ");
		strQuery.append("	LEFT JOIN PGH_NIVEL_EXISTENCIA_COMB NEC ON (NEC.ID_TIPO_NIV_EXIST_COMB_MAESTRO = :idTipoNivelExistenciaCombustiblePorProvinciaMaestro AND NEC.ID_DEPARTAMENTO = REP.ID_DEPARTAMENTO AND NEC.ID_PROVINCIA = REP.ID_PROVINCIA AND NEC.ID_PRODUCTO = REP.ID_PRODUCTO AND NEC.ESTADO = :estadoActivo) ");
		strQuery.append("	LEFT JOIN PGH_ALERTA_NIV_EXIST_COMB ANEC ON ( ");
		strQuery.append("		ANEC.ID_NIVEL_EXISTENCIA_COMB = NEC.ID_NIVEL_EXISTENCIA_COMB "); 
		strQuery.append("		AND ( ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(REP.CAPACIDAD_OCUPADA > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND REP.CAPACIDAD_OCUPADA <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("			OR ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("		) ");
		strQuery.append("		AND ANEC.ESTADO = :estadoActivo ");
		strQuery.append("	) ");
		strQuery.append("	LEFT JOIN MDI_MAESTRO_COLUMNA RNEC ON RNEC.ID_MAESTRO_COLUMNA = ANEC.ID_RIESG_NIV_EXIS_COMB_MAESTRO ");
		strQuery.append(") REP2 ");
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			strQuery.append("WHERE REP2.NIVEL_EXISTENCIA = :codigoRiesgoNivelExistenciaCombustible ");
		}
		strQuery.append("ORDER BY REP2.DEPARTAMENTO, REP2.PROVINCIA ");
		
		return strQuery.toString();
	}
	
	private Map<String, Object> obtenerQueryParametersSeguimientoExistenciasCombustiblesPorProvincia(String idDepartamento, String idProvincia, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro) throws Exception {
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleAltoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleMedioMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleBajoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
		MaestroColumnaDTO tipoDireccionInstalacionMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_DIRECCION, Constantes.CODIGO_TIPO_DIRECCION_INSTALACION);
		MaestroColumnaDTO tipoNivelExistenciaCombustiblePorProvinciaMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE);
		QueryParameter parameters = QueryParameter.with("codigoRiesgoNivelExistenciaCombustibleAlto", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)
				.and("codigoRiesgoNivelExistenciaCombustibleMedio", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)
				.and("codigoRiesgoNivelExistenciaCombustibleBajo", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)
				.and("codigoNivelExistenciaCombustibleAdecuado", Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)
				.and("umbralDefaultNivelesExistenciaCombustibleAlto", new Long(umbralDefaultNivelesExistenciaCombustibleAltoMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleMedio", new Long(umbralDefaultNivelesExistenciaCombustibleMedioMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleBajo", new Long(umbralDefaultNivelesExistenciaCombustibleBajoMaestro.getDescripcion()))
				.and("idTipoDireccionInstalacionMaestro", tipoDireccionInstalacionMaestro.getIdMaestroColumna())
				.and("idEstadoProductoCompartimientoOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO))
				.and("idEstadoTanqueClOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO))
				.and("idEstadoTanqueClOperativoParcialMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL))
				.and("idTipoNivelExistenciaCombustiblePorProvinciaMaestro", tipoNivelExistenciaCombustiblePorProvinciaMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro", tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro", tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro.getIdMaestroColumna())
				.and("estadoActivo", Constantes.ESTADO_ACTIVO);
		if(idDepartamento != null && !idDepartamento.equals("")){
			parameters = parameters.and("idDepartamento", idDepartamento);
		}
		if(idProvincia != null && !idProvincia.equals("")){
			parameters = parameters.and("idProvincia", idProvincia);
		}
		if(idProducto != null){
			parameters = parameters.and("idProducto", idProducto);
		}
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			parameters = parameters.and("codigoRiesgoNivelExistenciaCombustible", codigoRiesgoNivelExistenciaCombustibleMaestro);
		}
		return parameters.parameters();
	}
	
	private String obtenerNativeQuerySeguimientoExistenciasCombustiblesPorDistrito(String idDepartamento, String idProvincia, String idDistrito, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro, boolean mostrarCuenta) throws Exception {
		StringBuilder strQuery = new StringBuilder();
		strQuery.append("SELECT ");
		if(!mostrarCuenta){
			strQuery.append("REP2.DEPARTAMENTO, REP2.PROVINCIA, REP2.DISTRITO, REP2.PRODUCTO, REP2.UNIDAD_MEDIDA, REP2.CAPACIDAD_TOTAL, REP2.CAPACIDAD_OCUPADA, REP2.CAPACIDAD_DISPONIBLE, REP2.NIVEL_EXISTENCIA ");
		}else{
			strQuery.append("COUNT(1) ");
		}
		strQuery.append("FROM ");
		strQuery.append("( ");
		strQuery.append("	SELECT REP.DEPARTAMENTO, REP.PROVINCIA, REP.DISTRITO, REP.PRODUCTO, REP.UNIDAD_MEDIDA, REP.CAPACIDAD_TOTAL, REP.CAPACIDAD_OCUPADA, "); 
		strQuery.append("	(REP.CAPACIDAD_TOTAL - REP.CAPACIDAD_OCUPADA) CAPACIDAD_DISPONIBLE, "); 
		strQuery.append("	CASE NVL(NEC.ID_NIVEL_EXISTENCIA_COMB, -1) ");
		strQuery.append("		WHEN -1 THEN ");
		strQuery.append("			CASE ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL >= 0 AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleAlto) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleAlto ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleAlto AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleMedio) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleMedio ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleMedio AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleBajo) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleBajo ");
		strQuery.append("				ELSE ");
		strQuery.append("					:codigoNivelExistenciaCombustibleAdecuado ");
		strQuery.append("			END ");
		strQuery.append("		ELSE ");
		strQuery.append("			NVL(RNEC.CODIGO, :codigoNivelExistenciaCombustibleAdecuado) ");
		strQuery.append("	END NIVEL_EXISTENCIA ");
		strQuery.append("	FROM ");
		strQuery.append("	( ");
		strQuery.append("		SELECT DUS.ID_DEPARTAMENTO, DUS.ID_PROVINCIA, DUS.ID_DISTRITO, UD.NOMBRE DEPARTAMENTO, UP.NOMBRE PROVINCIA, UX.NOMBRE DISTRITO, RIC.ID_PRODUCTO, P.NOMBRE_LARGO PRODUCTO, UM.ABREVIATURA UNIDAD_MEDIDA, "); 
		strQuery.append("		SUM(CAP.CAPACIDAD_MAXIMA) CAPACIDAD_TOTAL, SUM(RIC.EXISTENCIA_FISICA_ACTUAL) CAPACIDAD_OCUPADA ");
		strQuery.append("		FROM MDI_UNIDAD_SUPERVISADA US ");
		strQuery.append("		INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA DUS ON (DUS.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND DUS.ID_TIPO_DIRECCION = :idTipoDireccionInstalacionMaestro AND DUS.ESTADO = :estadoActivo) ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO, SUM(RIC_COMP.EXISTENCIA_FISICA_ACTUAL) EXISTENCIA_FISICA_ACTUAL ");
		strQuery.append("			FROM ");
		strQuery.append("			( ");
		strQuery.append("				SELECT ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO, EXISTENCIA_FISICA_ACTUAL, ROW_NUMBER() OVER(PARTITION BY ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO ORDER BY FECHA_CORTE DESC) ORDEN ");
		strQuery.append("				FROM PGH_REG_DIARIO_INV_COMB ");
		strQuery.append("				WHERE ESTADO = :estadoActivo ");
		strQuery.append("			) RIC_COMP ");
		strQuery.append("			WHERE RIC_COMP.ORDEN = 1 ");
		strQuery.append("			GROUP BY RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO ");
		strQuery.append("		) RIC ON RIC.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ID_UNIDAD_MEDIDA, SUM(C.CAPACIDAD) CAPACIDAD_MAXIMA ");
		strQuery.append("			FROM PGH_PRODUCTO_X_COMPARTIMIENTO PC ");
		strQuery.append("			INNER JOIN PGH_COMPARTIMIENTO C ON C.ID_COMPARTIMIENTO = PC.ID_COMPARTIMIENTO ");
		strQuery.append("			INNER JOIN PGH_ALMACENAMIENTO A ON A.ID_ALMACENAMIENTO = C.ID_ALMACENAMIENTO ");
		strQuery.append("			WHERE PC.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND PC.ESTADO = :estadoActivo ");
		strQuery.append("			AND C.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND C.ESTADO = :estadoActivo ");
		strQuery.append("			AND A.ID_TIPO_ESTADO IN (:idEstadoTanqueClOperativoMaestro, :idEstadoTanqueClOperativoParcialMaestro) ");
		strQuery.append("			AND A.ESTADO = :estadoActivo ");
		strQuery.append("			GROUP BY A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ");
		strQuery.append("		) CAP ON (CAP.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND CAP.ID_PRODUCTO = RIC.ID_PRODUCTO) ");
		strQuery.append("		INNER JOIN MDI_PRODUCTO P ON P.ID_PRODUCTO = RIC.ID_PRODUCTO ");
		strQuery.append("		INNER JOIN MDI_UNIDAD_MEDIDA UM ON UM.ID_UNIDAD_MEDIDA = CAP.ID_UNIDAD_MEDIDA ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UD ON (UD.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UD.ID_PROVINCIA = '00' AND UD.ID_DISTRITO = '00') ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UP ON (UP.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UP.ID_PROVINCIA = DUS.ID_PROVINCIA AND UP.ID_DISTRITO = '00') ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UX ON (UX.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UX.ID_PROVINCIA = DUS.ID_PROVINCIA AND UX.ID_DISTRITO = DUS.ID_DISTRITO) ");
		strQuery.append("		WHERE US.ESTADO = :estadoActivo ");
		if(idDepartamento != null && !idDepartamento.equals("")){
			strQuery.append("		AND DUS.ID_DEPARTAMENTO = :idDepartamento ");
		}
		if(idProvincia != null && !idProvincia.equals("")){
			strQuery.append("		AND DUS.ID_PROVINCIA = :idProvincia ");
		}
		if(idDistrito != null && !idDistrito.equals("")){
			strQuery.append("		AND DUS.ID_DISTRITO = :idDistrito ");
		}
		if(idProducto != null){
			strQuery.append("		AND RIC.ID_PRODUCTO = :idProducto ");
		}
		strQuery.append("		GROUP BY DUS.ID_DEPARTAMENTO, DUS.ID_PROVINCIA, DUS.ID_DISTRITO, UD.NOMBRE, UP.NOMBRE, UX.NOMBRE, RIC.ID_PRODUCTO, P.NOMBRE_LARGO, UM.ABREVIATURA ");
		strQuery.append("	) REP ");
		strQuery.append("	LEFT JOIN PGH_NIVEL_EXISTENCIA_COMB NEC ON (NEC.ID_TIPO_NIV_EXIST_COMB_MAESTRO = :idTipoNivelExistenciaCombustiblePorDistritoMaestro AND NEC.ID_DEPARTAMENTO = REP.ID_DEPARTAMENTO AND NEC.ID_PROVINCIA = REP.ID_PROVINCIA AND NEC.ID_DISTRITO = REP.ID_DISTRITO AND NEC.ID_PRODUCTO = REP.ID_PRODUCTO AND NEC.ESTADO = :estadoActivo) ");
		strQuery.append("	LEFT JOIN PGH_ALERTA_NIV_EXIST_COMB ANEC ON ( ");
		strQuery.append("		ANEC.ID_NIVEL_EXISTENCIA_COMB = NEC.ID_NIVEL_EXISTENCIA_COMB "); 
		strQuery.append("		AND ( ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(REP.CAPACIDAD_OCUPADA > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND REP.CAPACIDAD_OCUPADA <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("			OR ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("		) ");
		strQuery.append("		AND ANEC.ESTADO = :estadoActivo ");
		strQuery.append("	) ");
		strQuery.append("	LEFT JOIN MDI_MAESTRO_COLUMNA RNEC ON RNEC.ID_MAESTRO_COLUMNA = ANEC.ID_RIESG_NIV_EXIS_COMB_MAESTRO ");
		strQuery.append(") REP2 ");
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			strQuery.append("WHERE REP2.NIVEL_EXISTENCIA = :codigoRiesgoNivelExistenciaCombustible ");
		}
		strQuery.append("ORDER BY REP2.DEPARTAMENTO, REP2.PROVINCIA, REP2.DISTRITO ");
		
		return strQuery.toString();
	}
	
	private Map<String, Object> obtenerQueryParametersSeguimientoExistenciasCombustiblesPorDistrito(String idDepartamento, String idProvincia, String idDistrito, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro) throws Exception {
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleAltoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleMedioMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleBajoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
		MaestroColumnaDTO tipoDireccionInstalacionMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_DIRECCION, Constantes.CODIGO_TIPO_DIRECCION_INSTALACION);
		MaestroColumnaDTO tipoNivelExistenciaCombustiblePorDistritoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE);
		QueryParameter parameters = QueryParameter.with("codigoRiesgoNivelExistenciaCombustibleAlto", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)
				.and("codigoRiesgoNivelExistenciaCombustibleMedio", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)
				.and("codigoRiesgoNivelExistenciaCombustibleBajo", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)
				.and("codigoNivelExistenciaCombustibleAdecuado", Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)
				.and("umbralDefaultNivelesExistenciaCombustibleAlto", new Long(umbralDefaultNivelesExistenciaCombustibleAltoMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleMedio", new Long(umbralDefaultNivelesExistenciaCombustibleMedioMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleBajo", new Long(umbralDefaultNivelesExistenciaCombustibleBajoMaestro.getDescripcion()))
				.and("idTipoDireccionInstalacionMaestro", tipoDireccionInstalacionMaestro.getIdMaestroColumna())
				.and("idEstadoProductoCompartimientoOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO))
				.and("idEstadoTanqueClOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO))
				.and("idEstadoTanqueClOperativoParcialMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL))
				.and("idTipoNivelExistenciaCombustiblePorDistritoMaestro", tipoNivelExistenciaCombustiblePorDistritoMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro", tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro", tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro.getIdMaestroColumna())
				.and("estadoActivo", Constantes.ESTADO_ACTIVO);
		if(idDepartamento != null && !idDepartamento.equals("")){
			parameters = parameters.and("idDepartamento", idDepartamento);
		}
		if(idProvincia != null && !idProvincia.equals("")){
			parameters = parameters.and("idProvincia", idProvincia);
		}
		if(idDistrito != null && !idDistrito.equals("")){
			parameters = parameters.and("idDistrito", idDistrito);
		}
		if(idProducto != null){
			parameters = parameters.and("idProducto", idProducto);
		}
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			parameters = parameters.and("codigoRiesgoNivelExistenciaCombustible", codigoRiesgoNivelExistenciaCombustibleMaestro);
		}
		return parameters.parameters();
	}
	
	private String obtenerNativeQuerySeguimientoExistenciasCombustiblesPorZonaGeografica(Long idZonaGeografica, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro, boolean mostrarCuenta) throws Exception {
		StringBuilder strQuery = new StringBuilder();
		strQuery.append("SELECT ");
		if(!mostrarCuenta){
			strQuery.append("REP2.ZONA_GEOGRAFICA, REP2.PRODUCTO, REP2.UNIDAD_MEDIDA, REP2.CAPACIDAD_TOTAL, REP2.CAPACIDAD_OCUPADA, REP2.CAPACIDAD_DISPONIBLE, REP2.NIVEL_EXISTENCIA ");
		}else{
			strQuery.append("COUNT(1) ");
		}
		strQuery.append("FROM ");
		strQuery.append("( ");
		strQuery.append("	SELECT REP.ZONA_GEOGRAFICA, REP.PRODUCTO, REP.UNIDAD_MEDIDA, REP.CAPACIDAD_TOTAL, REP.CAPACIDAD_OCUPADA, "); 
		strQuery.append("	(REP.CAPACIDAD_TOTAL - REP.CAPACIDAD_OCUPADA) CAPACIDAD_DISPONIBLE, "); 
		strQuery.append("	CASE NVL(NEC.ID_NIVEL_EXISTENCIA_COMB, -1) ");
		strQuery.append("		WHEN -1 THEN ");
		strQuery.append("			CASE ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL >= 0 AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleAlto) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleAlto ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleAlto AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleMedio) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleMedio ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleMedio AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleBajo) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleBajo ");
		strQuery.append("				ELSE ");
		strQuery.append("					:codigoNivelExistenciaCombustibleAdecuado ");
		strQuery.append("			END ");
		strQuery.append("		ELSE ");
		strQuery.append("			NVL(RNEC.CODIGO, :codigoNivelExistenciaCombustibleAdecuado) ");
		strQuery.append("	END NIVEL_EXISTENCIA ");
		strQuery.append("	FROM ");
		strQuery.append("	( ");
		strQuery.append("		SELECT ZG.ID_ZONA_GEOGRAFICA, ZG.NOMBRE ZONA_GEOGRAFICA, RIC.ID_PRODUCTO, P.NOMBRE_LARGO PRODUCTO, UM.ABREVIATURA UNIDAD_MEDIDA, "); 
		strQuery.append("		SUM(CAP.CAPACIDAD_MAXIMA) CAPACIDAD_TOTAL, SUM(RIC.EXISTENCIA_FISICA_ACTUAL) CAPACIDAD_OCUPADA ");
		strQuery.append("		FROM MDI_UNIDAD_SUPERVISADA US ");
		strQuery.append("		INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA DUS ON (DUS.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND DUS.ID_TIPO_DIRECCION = :idTipoDireccionInstalacionMaestro AND DUS.ESTADO = :estadoActivo) ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO, SUM(RIC_COMP.EXISTENCIA_FISICA_ACTUAL) EXISTENCIA_FISICA_ACTUAL ");
		strQuery.append("			FROM ");
		strQuery.append("			( ");
		strQuery.append("				SELECT ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO, EXISTENCIA_FISICA_ACTUAL, ROW_NUMBER() OVER(PARTITION BY ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO ORDER BY FECHA_CORTE DESC) ORDEN ");
		strQuery.append("				FROM PGH_REG_DIARIO_INV_COMB ");
		strQuery.append("				WHERE ESTADO = :estadoActivo ");
		strQuery.append("			) RIC_COMP ");
		strQuery.append("			WHERE RIC_COMP.ORDEN = 1 ");
		strQuery.append("			GROUP BY RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO ");
		strQuery.append("		) RIC ON RIC.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ID_UNIDAD_MEDIDA, SUM(C.CAPACIDAD) CAPACIDAD_MAXIMA ");
		strQuery.append("			FROM PGH_PRODUCTO_X_COMPARTIMIENTO PC ");
		strQuery.append("			INNER JOIN PGH_COMPARTIMIENTO C ON C.ID_COMPARTIMIENTO = PC.ID_COMPARTIMIENTO ");
		strQuery.append("			INNER JOIN PGH_ALMACENAMIENTO A ON A.ID_ALMACENAMIENTO = C.ID_ALMACENAMIENTO ");
		strQuery.append("			WHERE PC.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND PC.ESTADO = :estadoActivo ");
		strQuery.append("			AND C.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND C.ESTADO = :estadoActivo ");
		strQuery.append("			AND A.ID_TIPO_ESTADO IN (:idEstadoTanqueClOperativoMaestro, :idEstadoTanqueClOperativoParcialMaestro) ");
		strQuery.append("			AND A.ESTADO = :estadoActivo ");
		strQuery.append("			GROUP BY A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ");
		strQuery.append("		) CAP ON (CAP.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND CAP.ID_PRODUCTO = RIC.ID_PRODUCTO) ");
		strQuery.append("		INNER JOIN MDI_PRODUCTO P ON P.ID_PRODUCTO = RIC.ID_PRODUCTO ");
		strQuery.append("		INNER JOIN MDI_UNIDAD_MEDIDA UM ON UM.ID_UNIDAD_MEDIDA = CAP.ID_UNIDAD_MEDIDA ");
		strQuery.append("		INNER JOIN MDI_UBIGEO U ON (U.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND U.ID_PROVINCIA = '00' AND U.ID_DISTRITO = '00') ");
		strQuery.append("		INNER JOIN PGH_UBIGEO_ZONA_GEOGRAFICA UZG ON ( ");
		strQuery.append("			( ");
		strQuery.append("				( ");
		strQuery.append("					UZG.ID_PROVINCIA = '00' AND UZG.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO ");
		strQuery.append("				) ");
		strQuery.append("				OR ");
		strQuery.append("				( ");
		strQuery.append("					UZG.ID_DISTRITO = '00' AND UZG.ID_PROVINCIA <> '00' AND UZG.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UZG.ID_PROVINCIA = DUS.ID_PROVINCIA ");
		strQuery.append("				) ");
		strQuery.append("				OR ");
		strQuery.append("				( ");
		strQuery.append("					UZG.ID_DISTRITO <> '00' AND UZG.ID_PROVINCIA <> '00' AND UZG.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UZG.ID_PROVINCIA = DUS.ID_PROVINCIA AND UZG.ID_DISTRITO = DUS.ID_DISTRITO ");
		strQuery.append("				) ");
		strQuery.append("			) AND UZG.ESTADO = :estadoActivo ");
		strQuery.append("		) ");
		strQuery.append("		INNER JOIN PGH_ZONA_GEOGRAFICA ZG ON (ZG.ID_ZONA_GEOGRAFICA = UZG.ID_ZONA_GEOGRAFICA AND ZG.ESTADO = :estadoActivo) ");
		strQuery.append("		WHERE US.ESTADO = :estadoActivo ");
		if(idZonaGeografica != null){
			strQuery.append("		AND ZG.ID_ZONA_GEOGRAFICA = :idZonaGeografica ");
		}
		if(idProducto != null){
			strQuery.append("		AND RIC.ID_PRODUCTO = :idProducto ");
		}
		strQuery.append("		GROUP BY ZG.ID_ZONA_GEOGRAFICA, ZG.NOMBRE, RIC.ID_PRODUCTO, P.NOMBRE_LARGO, UM.ABREVIATURA ");
		strQuery.append("	) REP ");
		strQuery.append("	LEFT JOIN PGH_NIVEL_EXISTENCIA_COMB NEC ON (NEC.ID_TIPO_NIV_EXIST_COMB_MAESTRO = :idTipoNivelExistenciaCombustiblePorZonaGeograficaMaestro AND NEC.ID_ZONA_GEOGRAFICA = REP.ID_ZONA_GEOGRAFICA AND NEC.ID_PRODUCTO = REP.ID_PRODUCTO AND NEC.ESTADO = :estadoActivo) ");
		strQuery.append("	LEFT JOIN PGH_ALERTA_NIV_EXIST_COMB ANEC ON ( ");
		strQuery.append("		ANEC.ID_NIVEL_EXISTENCIA_COMB = NEC.ID_NIVEL_EXISTENCIA_COMB "); 
		strQuery.append("		AND ( ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(REP.CAPACIDAD_OCUPADA > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND REP.CAPACIDAD_OCUPADA <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("			OR ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("		) ");
		strQuery.append("		AND ANEC.ESTADO = :estadoActivo ");
		strQuery.append("	) ");
		strQuery.append("	LEFT JOIN MDI_MAESTRO_COLUMNA RNEC ON RNEC.ID_MAESTRO_COLUMNA = ANEC.ID_RIESG_NIV_EXIS_COMB_MAESTRO ");
		strQuery.append(") REP2 ");
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			strQuery.append("WHERE REP2.NIVEL_EXISTENCIA = :codigoRiesgoNivelExistenciaCombustible ");
		}
		strQuery.append("ORDER BY REP2.ZONA_GEOGRAFICA ");
		
		return strQuery.toString();
	}
	
	private Map<String, Object> obtenerQueryParametersSeguimientoExistenciasCombustiblesPorZonaGeografica(Long idZonaGeografica, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro) throws Exception {
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleAltoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleMedioMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleBajoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
		MaestroColumnaDTO tipoDireccionInstalacionMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_DIRECCION, Constantes.CODIGO_TIPO_DIRECCION_INSTALACION);
		MaestroColumnaDTO tipoNivelExistenciaCombustiblePorZonaGeograficaMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE);
		QueryParameter parameters = QueryParameter.with("codigoRiesgoNivelExistenciaCombustibleAlto", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)
				.and("codigoRiesgoNivelExistenciaCombustibleMedio", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)
				.and("codigoRiesgoNivelExistenciaCombustibleBajo", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)
				.and("codigoNivelExistenciaCombustibleAdecuado", Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)
				.and("umbralDefaultNivelesExistenciaCombustibleAlto", new Long(umbralDefaultNivelesExistenciaCombustibleAltoMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleMedio", new Long(umbralDefaultNivelesExistenciaCombustibleMedioMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleBajo", new Long(umbralDefaultNivelesExistenciaCombustibleBajoMaestro.getDescripcion()))
				.and("idTipoDireccionInstalacionMaestro", tipoDireccionInstalacionMaestro.getIdMaestroColumna())
				.and("idEstadoProductoCompartimientoOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO))
				.and("idEstadoTanqueClOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO))
				.and("idEstadoTanqueClOperativoParcialMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL))
				.and("idTipoNivelExistenciaCombustiblePorZonaGeograficaMaestro", tipoNivelExistenciaCombustiblePorZonaGeograficaMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro", tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro", tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro.getIdMaestroColumna())
				.and("estadoActivo", Constantes.ESTADO_ACTIVO);
		if(idZonaGeografica != null){
			parameters = parameters.and("idZonaGeografica", idZonaGeografica);
		}
		if(idProducto != null){
			parameters = parameters.and("idProducto", idProducto);
		}
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			parameters = parameters.and("codigoRiesgoNivelExistenciaCombustible", codigoRiesgoNivelExistenciaCombustibleMaestro);
		}
		return parameters.parameters();
	}
	
	private String obtenerNativeQuerySeguimientoExistenciasCombustiblesPorEvp(String idDepartamento, String idProvincia, String idDistrito, String codigoOsinergminUnidadSupervisada, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro, boolean mostrarCuenta) throws Exception {
		StringBuilder strQuery = new StringBuilder();
		strQuery.append("SELECT ");
		if(!mostrarCuenta){
			strQuery.append("REP2.DEPARTAMENTO, REP2.PROVINCIA, REP2.DISTRITO, REP2.CODIGO_OSINERGMIN_EVP, REP2.NOMBRE_EVP, REP2.PRODUCTO, REP2.UNIDAD_MEDIDA, REP2.CAPACIDAD_TOTAL, REP2.CAPACIDAD_OCUPADA, REP2.CAPACIDAD_DISPONIBLE, REP2.NIVEL_EXISTENCIA ");
		}else{
			strQuery.append("COUNT(1) ");
		}
		strQuery.append("FROM ");
		strQuery.append("( ");
		strQuery.append("	SELECT REP.DEPARTAMENTO, REP.PROVINCIA, REP.DISTRITO, REP.CODIGO_OSINERGMIN_EVP, REP.NOMBRE_EVP, REP.PRODUCTO, REP.UNIDAD_MEDIDA, REP.CAPACIDAD_TOTAL, REP.CAPACIDAD_OCUPADA, "); 
		strQuery.append("	(REP.CAPACIDAD_TOTAL - REP.CAPACIDAD_OCUPADA) CAPACIDAD_DISPONIBLE, "); 
		strQuery.append("	CASE NVL(NEC.ID_NIVEL_EXISTENCIA_COMB, -1) ");
		strQuery.append("		WHEN -1 THEN ");
		strQuery.append("			CASE ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL >= 0 AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleAlto) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleAlto ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleAlto AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleMedio) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleMedio ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleMedio AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleBajo) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleBajo ");
		strQuery.append("				ELSE ");
		strQuery.append("					:codigoNivelExistenciaCombustibleAdecuado ");
		strQuery.append("			END ");
		strQuery.append("		ELSE ");
		strQuery.append("			NVL(RNEC.CODIGO, :codigoNivelExistenciaCombustibleAdecuado) ");
		strQuery.append("	END NIVEL_EXISTENCIA ");
		strQuery.append("	FROM ");
		strQuery.append("	( ");
		strQuery.append("		SELECT DUS.ID_DEPARTAMENTO, DUS.ID_PROVINCIA, DUS.ID_DISTRITO, UD.NOMBRE DEPARTAMENTO, UP.NOMBRE PROVINCIA, UX.NOMBRE DISTRITO, "); 
		strQuery.append("		US.ID_UNIDAD_SUPERVISADA, US.CODIGO_OSINERGMIN CODIGO_OSINERGMIN_EVP, US.NOMBRE_UNIDAD NOMBRE_EVP, "); 
		strQuery.append("		RIC.ID_PRODUCTO, P.NOMBRE_LARGO PRODUCTO, UM.ABREVIATURA UNIDAD_MEDIDA, "); 
		strQuery.append("		SUM(CAP.CAPACIDAD_MAXIMA) CAPACIDAD_TOTAL, SUM(RIC.EXISTENCIA_FISICA_ACTUAL) CAPACIDAD_OCUPADA ");
		strQuery.append("		FROM MDI_UNIDAD_SUPERVISADA US ");
		strQuery.append("		INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA DUS ON (DUS.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND DUS.ID_TIPO_DIRECCION = :idTipoDireccionInstalacionMaestro AND DUS.ESTADO = :estadoActivo) ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO, SUM(RIC_COMP.EXISTENCIA_FISICA_ACTUAL) EXISTENCIA_FISICA_ACTUAL ");
		strQuery.append("			FROM ");
		strQuery.append("			( ");
		strQuery.append("				SELECT ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO, EXISTENCIA_FISICA_ACTUAL, ROW_NUMBER() OVER(PARTITION BY ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO ORDER BY FECHA_CORTE DESC) ORDEN ");
		strQuery.append("				FROM PGH_REG_DIARIO_INV_COMB ");
		strQuery.append("				WHERE ESTADO = :estadoActivo ");
		strQuery.append("			) RIC_COMP ");
		strQuery.append("			WHERE RIC_COMP.ORDEN = 1 ");
		strQuery.append("			GROUP BY RIC_COMP.ID_UNIDAD_SUPERVISADA, RIC_COMP.ID_PRODUCTO ");
		strQuery.append("		) RIC ON RIC.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ID_UNIDAD_MEDIDA, SUM(C.CAPACIDAD) CAPACIDAD_MAXIMA ");
		strQuery.append("			FROM PGH_PRODUCTO_X_COMPARTIMIENTO PC ");
		strQuery.append("			INNER JOIN PGH_COMPARTIMIENTO C ON C.ID_COMPARTIMIENTO = PC.ID_COMPARTIMIENTO ");
		strQuery.append("			INNER JOIN PGH_ALMACENAMIENTO A ON A.ID_ALMACENAMIENTO = C.ID_ALMACENAMIENTO ");
		strQuery.append("			WHERE PC.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND PC.ESTADO = :estadoActivo ");
		strQuery.append("			AND C.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND C.ESTADO = :estadoActivo ");
		strQuery.append("			AND A.ID_TIPO_ESTADO IN (:idEstadoTanqueClOperativoMaestro, :idEstadoTanqueClOperativoParcialMaestro) ");
		strQuery.append("			AND A.ESTADO = :estadoActivo ");
		strQuery.append("			GROUP BY A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, C.ID_UNID_MEDI_COMPARTIMIENTO ");
		strQuery.append("		) CAP ON (CAP.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND CAP.ID_PRODUCTO = RIC.ID_PRODUCTO) ");
		strQuery.append("		INNER JOIN MDI_PRODUCTO P ON P.ID_PRODUCTO = RIC.ID_PRODUCTO ");
		strQuery.append("		INNER JOIN MDI_UNIDAD_MEDIDA UM ON UM.ID_UNIDAD_MEDIDA = CAP.ID_UNIDAD_MEDIDA ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UD ON (UD.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UD.ID_PROVINCIA = '00' AND UD.ID_DISTRITO = '00') ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UP ON (UP.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UP.ID_PROVINCIA = DUS.ID_PROVINCIA AND UP.ID_DISTRITO = '00') ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UX ON (UX.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UX.ID_PROVINCIA = DUS.ID_PROVINCIA AND UX.ID_DISTRITO = DUS.ID_DISTRITO) ");
		strQuery.append("		WHERE US.ESTADO = :estadoActivo ");
		if(idDepartamento != null && !idDepartamento.equals("")){
			strQuery.append("		AND DUS.ID_DEPARTAMENTO = :idDepartamento ");
		}
		if(idProvincia != null && !idProvincia.equals("")){
			strQuery.append("		AND DUS.ID_PROVINCIA = :idProvincia ");
		}
		if(idDistrito != null && !idDistrito.equals("")){
			strQuery.append("		AND DUS.ID_DISTRITO = :idDistrito ");
		}
		if(codigoOsinergminUnidadSupervisada != null && !codigoOsinergminUnidadSupervisada.equals("")){
			strQuery.append("		AND US.CODIGO_OSINERGMIN = :codigoOsinergminUnidadSupervisada ");
		}
		if(idProducto != null){
			strQuery.append("		AND RIC.ID_PRODUCTO = :idProducto ");
		}
		strQuery.append("		GROUP BY DUS.ID_DEPARTAMENTO, DUS.ID_PROVINCIA, DUS.ID_DISTRITO, UD.NOMBRE, UP.NOMBRE, UX.NOMBRE, US.ID_UNIDAD_SUPERVISADA, US.CODIGO_OSINERGMIN, US.NOMBRE_UNIDAD, RIC.ID_PRODUCTO, P.NOMBRE_LARGO, UM.ABREVIATURA ");
		strQuery.append("	) REP ");
		strQuery.append("	LEFT JOIN PGH_NIVEL_EXISTENCIA_COMB NEC ON (NEC.ID_TIPO_NIV_EXIST_COMB_MAESTRO = :idTipoNivelExistenciaCombustiblePorEvpMaestro AND NEC.ID_UNIDAD_SUPERVISADA = REP.ID_UNIDAD_SUPERVISADA AND NEC.ID_PRODUCTO = REP.ID_PRODUCTO AND NEC.ESTADO = :estadoActivo) ");
		strQuery.append("	LEFT JOIN PGH_ALERTA_NIV_EXIST_COMB ANEC ON ( ");
		strQuery.append("		ANEC.ID_NIVEL_EXISTENCIA_COMB = NEC.ID_NIVEL_EXISTENCIA_COMB "); 
		strQuery.append("		AND ( ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(REP.CAPACIDAD_OCUPADA > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND REP.CAPACIDAD_OCUPADA <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("			OR ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("		) ");
		strQuery.append("		AND ANEC.ESTADO = :estadoActivo ");
		strQuery.append("	) ");
		strQuery.append("	LEFT JOIN MDI_MAESTRO_COLUMNA RNEC ON RNEC.ID_MAESTRO_COLUMNA = ANEC.ID_RIESG_NIV_EXIS_COMB_MAESTRO ");
		strQuery.append(") REP2 ");
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			strQuery.append("WHERE REP2.NIVEL_EXISTENCIA = :codigoRiesgoNivelExistenciaCombustible ");
		}
		strQuery.append("ORDER BY REP2.DEPARTAMENTO, REP2.PROVINCIA, REP2.DISTRITO, REP2.NOMBRE_EVP");
		
		return strQuery.toString();
	}
	
	private Map<String, Object> obtenerQueryParametersSeguimientoExistenciasCombustiblesPorEvp(String idDepartamento, String idProvincia, String idDistrito, String codigoOsinergminUnidadSupervisada, Long idProducto, String codigoRiesgoNivelExistenciaCombustibleMaestro) throws Exception {
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleAltoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleMedioMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleBajoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
		MaestroColumnaDTO tipoDireccionInstalacionMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_DIRECCION, Constantes.CODIGO_TIPO_DIRECCION_INSTALACION);
		MaestroColumnaDTO tipoNivelExistenciaCombustiblePorEvpMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE);
		QueryParameter parameters = QueryParameter.with("codigoRiesgoNivelExistenciaCombustibleAlto", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)
				.and("codigoRiesgoNivelExistenciaCombustibleMedio", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)
				.and("codigoRiesgoNivelExistenciaCombustibleBajo", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)
				.and("codigoNivelExistenciaCombustibleAdecuado", Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)
				.and("umbralDefaultNivelesExistenciaCombustibleAlto", new Long(umbralDefaultNivelesExistenciaCombustibleAltoMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleMedio", new Long(umbralDefaultNivelesExistenciaCombustibleMedioMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleBajo", new Long(umbralDefaultNivelesExistenciaCombustibleBajoMaestro.getDescripcion()))
				.and("idTipoDireccionInstalacionMaestro", tipoDireccionInstalacionMaestro.getIdMaestroColumna())
				.and("idEstadoProductoCompartimientoOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO))
				.and("idEstadoTanqueClOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO))
				.and("idEstadoTanqueClOperativoParcialMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL))
				.and("idTipoNivelExistenciaCombustiblePorEvpMaestro", tipoNivelExistenciaCombustiblePorEvpMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro", tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro", tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro.getIdMaestroColumna())
				.and("estadoActivo", Constantes.ESTADO_ACTIVO);
		if(idDepartamento != null && !idDepartamento.equals("")){
			parameters = parameters.and("idDepartamento", idDepartamento);
		}
		if(idProvincia != null && !idProvincia.equals("")){
			parameters = parameters.and("idProvincia", idProvincia);
		}
		if(idDistrito != null && !idDistrito.equals("")){
			parameters = parameters.and("idDistrito", idDistrito);
		}
		if(codigoOsinergminUnidadSupervisada != null && !codigoOsinergminUnidadSupervisada.equals("")){
			parameters = parameters.and("codigoOsinergminUnidadSupervisada", codigoOsinergminUnidadSupervisada);
		}
		if(idProducto != null){
			parameters = parameters.and("idProducto", idProducto);
		}
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			parameters = parameters.and("codigoRiesgoNivelExistenciaCombustible", codigoRiesgoNivelExistenciaCombustibleMaestro);
		}
		return parameters.parameters();
	}
	
	private String obtenerNativeQuerySeguimientoExistenciasCombustiblesPorCompartimiento(String idDepartamento, String idProvincia, String idDistrito, String codigoOsinergminUnidadSupervisada, Long idProducto, Long idCompartimiento, String codigoRiesgoNivelExistenciaCombustibleMaestro, boolean mostrarCuenta) throws Exception {
		StringBuilder strQuery = new StringBuilder();
		strQuery.append("SELECT ");
		if(!mostrarCuenta){
			strQuery.append("REP2.DEPARTAMENTO, REP2.PROVINCIA, REP2.DISTRITO, REP2.CODIGO_OSINERGMIN_EVP, REP2.NOMBRE_EVP, REP2.PRODUCTO, REP2.COMPONENTE_ALMACENAMIENTO, REP2.UNIDAD_MEDIDA, REP2.CAPACIDAD_TOTAL, REP2.CAPACIDAD_OCUPADA, REP2.CAPACIDAD_DISPONIBLE, REP2.NIVEL_EXISTENCIA ");
		}else{
			strQuery.append("COUNT(1) ");
		}
		strQuery.append("FROM ");
		strQuery.append("( ");
		strQuery.append("	SELECT REP.DEPARTAMENTO, REP.PROVINCIA, REP.DISTRITO, REP.CODIGO_OSINERGMIN_EVP, REP.NOMBRE_EVP, REP.PRODUCTO, "); 
		strQuery.append("	'Tanque Nro. ' || REP.NUMERO_TANQUE || ' Compartimiento Nro. ' || REP.NUMERO_COMPARTIMIENTO || ' (' || REP.CAPACIDAD_TOTAL || ' ' || REP.UNIDAD_MEDIDA || ')' COMPONENTE_ALMACENAMIENTO, "); 
		strQuery.append("	REP.UNIDAD_MEDIDA, REP.CAPACIDAD_TOTAL, REP.CAPACIDAD_OCUPADA, "); 
		strQuery.append("	(REP.CAPACIDAD_TOTAL - REP.CAPACIDAD_OCUPADA) CAPACIDAD_DISPONIBLE, "); 
		strQuery.append("	CASE NVL(NEC.ID_NIVEL_EXISTENCIA_COMB, -1) ");
		strQuery.append("		WHEN -1 THEN ");
		strQuery.append("			CASE ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL >= 0 AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleAlto) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleAlto ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleAlto AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleMedio) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleMedio ");
		strQuery.append("				WHEN (100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > :umbralDefaultNivelesExistenciaCombustibleMedio AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= :umbralDefaultNivelesExistenciaCombustibleBajo) THEN ");
		strQuery.append("					:codigoRiesgoNivelExistenciaCombustibleBajo ");
		strQuery.append("				ELSE ");
		strQuery.append("					:codigoNivelExistenciaCombustibleAdecuado ");
		strQuery.append("			END ");
		strQuery.append("		ELSE ");
		strQuery.append("			NVL(RNEC.CODIGO, :codigoNivelExistenciaCombustibleAdecuado) ");
		strQuery.append("	END NIVEL_EXISTENCIA ");
		strQuery.append("	FROM ");
		strQuery.append("	( ");
		strQuery.append("		SELECT DUS.ID_DEPARTAMENTO, DUS.ID_PROVINCIA, DUS.ID_DISTRITO, UD.NOMBRE DEPARTAMENTO, UP.NOMBRE PROVINCIA, UX.NOMBRE DISTRITO, "); 
		strQuery.append("		US.ID_UNIDAD_SUPERVISADA, US.CODIGO_OSINERGMIN CODIGO_OSINERGMIN_EVP, US.NOMBRE_UNIDAD NOMBRE_EVP, "); 
		strQuery.append("		RIC.ID_PRODUCTO, P.NOMBRE_LARGO PRODUCTO, CAP.NUMERO_TANQUE, CAP.ID_COMPARTIMIENTO, CAP.NUMERO_COMPARTIMIENTO, UM.ABREVIATURA UNIDAD_MEDIDA, "); 
		strQuery.append("		SUM(CAP.CAPACIDAD_MAXIMA) CAPACIDAD_TOTAL, SUM(RIC.EXISTENCIA_FISICA_ACTUAL) CAPACIDAD_OCUPADA ");
		strQuery.append("		FROM MDI_UNIDAD_SUPERVISADA US ");
		strQuery.append("		INNER JOIN MDI_DIRCCION_UNIDAD_SUPRVISADA DUS ON (DUS.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND DUS.ID_TIPO_DIRECCION = :idTipoDireccionInstalacionMaestro AND DUS.ESTADO = :estadoActivo) ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO, EXISTENCIA_FISICA_ACTUAL, ROW_NUMBER() OVER(PARTITION BY ID_UNIDAD_SUPERVISADA, ID_PRODUCTO, ID_COMPARTIMIENTO ORDER BY FECHA_CORTE DESC) ORDEN ");
		strQuery.append("			FROM PGH_REG_DIARIO_INV_COMB ");
		strQuery.append("			WHERE ESTADO = :estadoActivo ");
		strQuery.append("		) RIC ON (RIC.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND RIC.ORDEN = 1) ");
		strQuery.append("		INNER JOIN ( ");
		strQuery.append("			SELECT A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, A.NUMERO NUMERO_TANQUE, C.ID_COMPARTIMIENTO, C.NUMERO NUMERO_COMPARTIMIENTO, C.ID_UNID_MEDI_COMPARTIMIENTO ID_UNIDAD_MEDIDA, SUM(C.CAPACIDAD) CAPACIDAD_MAXIMA ");
		strQuery.append("			FROM PGH_PRODUCTO_X_COMPARTIMIENTO PC ");
		strQuery.append("			INNER JOIN PGH_COMPARTIMIENTO C ON C.ID_COMPARTIMIENTO = PC.ID_COMPARTIMIENTO ");
		strQuery.append("			INNER JOIN PGH_ALMACENAMIENTO A ON A.ID_ALMACENAMIENTO = C.ID_ALMACENAMIENTO ");
		strQuery.append("			WHERE PC.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND PC.ESTADO = :estadoActivo ");
		strQuery.append("			AND C.ID_TIPO_ESTADO = :idEstadoProductoCompartimientoOperativoMaestro ");
		strQuery.append("			AND C.ESTADO = :estadoActivo ");
		strQuery.append("			AND A.ID_TIPO_ESTADO IN (:idEstadoTanqueClOperativoMaestro, :idEstadoTanqueClOperativoParcialMaestro) ");
		strQuery.append("			AND A.ESTADO = :estadoActivo ");
		strQuery.append("			GROUP BY A.ID_UNIDAD_SUPERVISADA, PC.ID_PRODUCTO, A.NUMERO, C.ID_COMPARTIMIENTO, C.NUMERO, C.ID_UNID_MEDI_COMPARTIMIENTO ");
		strQuery.append("		) CAP ON (CAP.ID_UNIDAD_SUPERVISADA = US.ID_UNIDAD_SUPERVISADA AND CAP.ID_PRODUCTO = RIC.ID_PRODUCTO AND CAP.ID_COMPARTIMIENTO = RIC.ID_COMPARTIMIENTO) ");
		strQuery.append("		INNER JOIN MDI_PRODUCTO P ON P.ID_PRODUCTO = RIC.ID_PRODUCTO ");
		strQuery.append("		INNER JOIN MDI_UNIDAD_MEDIDA UM ON UM.ID_UNIDAD_MEDIDA = CAP.ID_UNIDAD_MEDIDA ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UD ON (UD.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UD.ID_PROVINCIA = '00' AND UD.ID_DISTRITO = '00') ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UP ON (UP.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UP.ID_PROVINCIA = DUS.ID_PROVINCIA AND UP.ID_DISTRITO = '00') ");
		strQuery.append("		INNER JOIN MDI_UBIGEO UX ON (UX.ID_DEPARTAMENTO = DUS.ID_DEPARTAMENTO AND UX.ID_PROVINCIA = DUS.ID_PROVINCIA AND UX.ID_DISTRITO = DUS.ID_DISTRITO) ");
		strQuery.append("		WHERE US.ESTADO = :estadoActivo ");
		if(idDepartamento != null && !idDepartamento.equals("")){
			strQuery.append("		AND DUS.ID_DEPARTAMENTO = :idDepartamento ");
		}
		if(idProvincia != null && !idProvincia.equals("")){
			strQuery.append("		AND DUS.ID_PROVINCIA = :idProvincia ");
		}
		if(idDistrito != null && !idDistrito.equals("")){
			strQuery.append("		AND DUS.ID_DISTRITO = :idDistrito ");
		}
		if(codigoOsinergminUnidadSupervisada != null && !codigoOsinergminUnidadSupervisada.equals("")){
			strQuery.append("		AND US.CODIGO_OSINERGMIN = :codigoOsinergminUnidadSupervisada ");
		}
		if(idProducto != null){
			strQuery.append("		AND RIC.ID_PRODUCTO = :idProducto ");
		}
		if(idCompartimiento != null){
			strQuery.append("		AND CAP.ID_COMPARTIMIENTO = :idCompartimiento ");
		}
		strQuery.append("		GROUP BY DUS.ID_DEPARTAMENTO, DUS.ID_PROVINCIA, DUS.ID_DISTRITO, UD.NOMBRE, UP.NOMBRE, UX.NOMBRE, US.ID_UNIDAD_SUPERVISADA, US.CODIGO_OSINERGMIN, US.NOMBRE_UNIDAD, RIC.ID_PRODUCTO, P.NOMBRE_LARGO, CAP.NUMERO_TANQUE, CAP.ID_COMPARTIMIENTO, CAP.NUMERO_COMPARTIMIENTO, UM.ABREVIATURA ");
		strQuery.append("	) REP ");
		strQuery.append("	LEFT JOIN PGH_NIVEL_EXISTENCIA_COMB NEC ON (NEC.ID_TIPO_NIV_EXIST_COMB_MAESTRO = :idTipoNivelExistenciaCombustiblePorCompartimientoMaestro AND NEC.ID_UNIDAD_SUPERVISADA = REP.ID_UNIDAD_SUPERVISADA AND NEC.ID_PRODUCTO = REP.ID_PRODUCTO AND NEC.ID_COMPARTIMIENTO = REP.ID_COMPARTIMIENTO AND NEC.ESTADO = :estadoActivo) ");
		strQuery.append("	LEFT JOIN PGH_ALERTA_NIV_EXIST_COMB ANEC ON ( ");
		strQuery.append("		ANEC.ID_NIVEL_EXISTENCIA_COMB = NEC.ID_NIVEL_EXISTENCIA_COMB "); 
		strQuery.append("		AND ( ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(REP.CAPACIDAD_OCUPADA > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND REP.CAPACIDAD_OCUPADA <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("			OR ");
		strQuery.append("			( ");
		strQuery.append("				NEC.ID_TIP_UMB_ALE_EX_COMB_MAESTRO = :idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro ");
		strQuery.append("				AND ( ");
		strQuery.append("					(100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL > ANEC.UMBRAL_INFERIOR OR REP.CAPACIDAD_OCUPADA = 0) "); 
		strQuery.append("					AND 100 * REP.CAPACIDAD_OCUPADA / REP.CAPACIDAD_TOTAL <= ANEC.UMBRAL_SUPERIOR ");
		strQuery.append("				) ");
		strQuery.append("			) ");
		strQuery.append("		) ");
		strQuery.append("		AND ANEC.ESTADO = :estadoActivo ");
		strQuery.append("	) ");
		strQuery.append("	LEFT JOIN MDI_MAESTRO_COLUMNA RNEC ON RNEC.ID_MAESTRO_COLUMNA = ANEC.ID_RIESG_NIV_EXIS_COMB_MAESTRO ");
		strQuery.append(") REP2 ");
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			strQuery.append("WHERE REP2.NIVEL_EXISTENCIA = :codigoRiesgoNivelExistenciaCombustible ");
		}
		strQuery.append("ORDER BY REP2.DEPARTAMENTO, REP2.PROVINCIA, REP2.DISTRITO, REP2.NOMBRE_EVP ");
		
		return strQuery.toString();
	}
	
	private Map<String, Object> obtenerQueryParametersSeguimientoExistenciasCombustiblesPorCompartimiento(String idDepartamento, String idProvincia, String idDistrito, String codigoOsinergminUnidadSupervisada, Long idProducto, Long idCompartimiento, String codigoRiesgoNivelExistenciaCombustibleMaestro) throws Exception {
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleAltoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleMedioMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO);
		MaestroColumnaDTO umbralDefaultNivelesExistenciaCombustibleBajoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO);
		MaestroColumnaDTO tipoDireccionInstalacionMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_DIRECCION, Constantes.CODIGO_TIPO_DIRECCION_INSTALACION);
		MaestroColumnaDTO tipoNivelExistenciaCombustiblePorCompartimientoMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO);
		MaestroColumnaDTO tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE, Constantes.CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE);
		QueryParameter parameters = QueryParameter.with("codigoRiesgoNivelExistenciaCombustibleAlto", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)
				.and("codigoRiesgoNivelExistenciaCombustibleMedio", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)
				.and("codigoRiesgoNivelExistenciaCombustibleBajo", Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)
				.and("codigoNivelExistenciaCombustibleAdecuado", Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)
				.and("umbralDefaultNivelesExistenciaCombustibleAlto", new Long(umbralDefaultNivelesExistenciaCombustibleAltoMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleMedio", new Long(umbralDefaultNivelesExistenciaCombustibleMedioMaestro.getDescripcion()))
				.and("umbralDefaultNivelesExistenciaCombustibleBajo", new Long(umbralDefaultNivelesExistenciaCombustibleBajoMaestro.getDescripcion()))
				.and("idTipoDireccionInstalacionMaestro", tipoDireccionInstalacionMaestro.getIdMaestroColumna())
				.and("idEstadoProductoCompartimientoOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO))
				.and("idEstadoTanqueClOperativoMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO))
				.and("idEstadoTanqueClOperativoParcialMaestro", new Long(Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL))
				.and("idTipoNivelExistenciaCombustiblePorCompartimientoMaestro", tipoNivelExistenciaCombustiblePorCompartimientoMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro", tipoUmbralAlertasNivelExistenciaCombustibleNumeroMaestro.getIdMaestroColumna())
				.and("idTipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro", tipoUmbralAlertasNivelExistenciaCombustiblePorcentajeMaestro.getIdMaestroColumna())
				.and("estadoActivo", Constantes.ESTADO_ACTIVO);
		if(idDepartamento != null && !idDepartamento.equals("")){
			parameters = parameters.and("idDepartamento", idDepartamento);
		}
		if(idProvincia != null && !idProvincia.equals("")){
			parameters = parameters.and("idProvincia", idProvincia);
		}
		if(idDistrito != null && !idDistrito.equals("")){
			parameters = parameters.and("idDistrito", idDistrito);
		}
		if(codigoOsinergminUnidadSupervisada != null && !codigoOsinergminUnidadSupervisada.equals("")){
			parameters = parameters.and("codigoOsinergminUnidadSupervisada", codigoOsinergminUnidadSupervisada);
		}
		if(idProducto != null){
			parameters = parameters.and("idProducto", idProducto);
		}
		if(idCompartimiento != null){
			parameters = parameters.and("idCompartimiento", idCompartimiento);
		}
		if(codigoRiesgoNivelExistenciaCombustibleMaestro != null && !codigoRiesgoNivelExistenciaCombustibleMaestro.equals("")){
			parameters = parameters.and("codigoRiesgoNivelExistenciaCombustible", codigoRiesgoNivelExistenciaCombustibleMaestro);
		}
		return parameters.parameters();
	}

	private File generarListadoExistenciasCombustiblePorDepartamento(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Existencias por departamento";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para reporte utilizados",
				"Visualizar por",
				"Departamento",
				"Producto",
				"Riesgo de nivel de existencia"
		};
		
		String[] columnas = {
				"Departamento",
				"Producto",
				"Unidad de medida",
				"Capacidad total",
				"Capacidad ocupada",
				"Capacidad disponible",
				"Riesgo de nivel de existencia"
		};

		int totalCount = this.getCantidadExistenciasCombustiblePorDepartamento(filtroExistenciaCombustibleDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String nombreTipoNivelExistenciaCombustibleMaestro = "Todos";
		String nombreDepartamento = "Todos";
		String nombreProducto = "Todos";
		String nombreRiesgoNivelExistenciaCombustibleMaestro = "Todos";
		if(filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro().equals("")){
			MaestroColumnaDTO tipoNivelExistenciaCombustibleMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro());
			if(tipoNivelExistenciaCombustibleMaestro != null){
				nombreTipoNivelExistenciaCombustibleMaestro = tipoNivelExistenciaCombustibleMaestro.getDescripcion().toUpperCase();
			}
		}
		if(filtroExistenciaCombustibleDTO.getIdDepartamento() != null && !filtroExistenciaCombustibleDTO.getIdDepartamento().equals("")){
			MdiUbigeoPK mdiUbigeoPk = new MdiUbigeoPK(filtroExistenciaCombustibleDTO.getIdDepartamento(), "00", "00");
			MdiUbigeo mdiUbigeo = crud.find(mdiUbigeoPk, MdiUbigeo.class);
			if(mdiUbigeo != null){
				nombreDepartamento = mdiUbigeo.getNombre();
			}
		}
		if(filtroExistenciaCombustibleDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroExistenciaCombustibleDTO.getIdProducto(), MdiProducto.class);
			if(mdiProducto != null){
				nombreProducto = mdiProducto.getNombreLargo();
			}
		}
		if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals("")){
			if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO;
			}
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(2);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroExistenciaCombustibleDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(nombreTipoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(nombreDepartamento);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(nombreRiesgoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroExistenciaCombustibleDTO.setStartPage(currentPage);
			filtroExistenciaCombustibleDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listExistenciaCombustibleDTO = this.listarExistenciasCombustiblePorDepartamento(filtroExistenciaCombustibleDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 1:
			        	sheet.setColumnWidth(i, 10000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ExistenciaCombustibleDTO existenciaCombustibleDTO : listExistenciaCombustibleDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(existenciaCombustibleDTO.getDepartamento()!=null?existenciaCombustibleDTO.getDepartamento():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(existenciaCombustibleDTO.getProducto()!=null?existenciaCombustibleDTO.getProducto():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(existenciaCombustibleDTO.getUnidadMedida()!=null?existenciaCombustibleDTO.getUnidadMedida():"");
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 3);
				if(existenciaCombustibleDTO.getCapacidadTotal() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadTotal().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 4);
				if(existenciaCombustibleDTO.getCapacidadOcupada() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadOcupada().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 5);
				if(existenciaCombustibleDTO.getCapacidadDisponible() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadDisponible().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 6);
				cell.setCellValue(existenciaCombustibleDTO.getNombreRiesgoNivelExistencia()!=null?existenciaCombustibleDTO.getNombreRiesgoNivelExistencia():"");
				cell.setCellStyle(cellStyle);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron registros para las Existencias de combustible por departamento");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,3);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,6);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,1);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,2,6);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	private File generarListadoExistenciasCombustiblePorProvincia(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Existencias por provincia";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para reporte utilizados",
				"Visualizar por",
				"Departamento",
				"Provincia",
				"Producto",
				"Riesgo de nivel de existencia"
		};
		
		String[] columnas = {
				"Departamento",
				"Provincia",
				"Producto",
				"Unidad de medida",
				"Capacidad total",
				"Capacidad ocupada",
				"Capacidad disponible",
				"Riesgo de nivel de existencia"
		};

		int totalCount = this.getCantidadExistenciasCombustiblePorProvincia(filtroExistenciaCombustibleDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String nombreTipoNivelExistenciaCombustibleMaestro = "Todos";
		String nombreDepartamento = "Todos";
		String nombreProvincia = "Todos";
		String nombreProducto = "Todos";
		String nombreRiesgoNivelExistenciaCombustibleMaestro = "Todos";
		if(filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro().equals("")){
			MaestroColumnaDTO tipoNivelExistenciaCombustibleMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro());
			if(tipoNivelExistenciaCombustibleMaestro != null){
				nombreTipoNivelExistenciaCombustibleMaestro = tipoNivelExistenciaCombustibleMaestro.getDescripcion().toUpperCase();
			}
		}
		if(filtroExistenciaCombustibleDTO.getIdDepartamento() != null && !filtroExistenciaCombustibleDTO.getIdDepartamento().equals("")){
			MdiUbigeoPK mdiUbigeoPk = new MdiUbigeoPK(filtroExistenciaCombustibleDTO.getIdDepartamento(), "00", "00");
			MdiUbigeo mdiUbigeo = crud.find(mdiUbigeoPk, MdiUbigeo.class);
			if(mdiUbigeo != null){
				nombreDepartamento = mdiUbigeo.getNombre();
			}
			if(filtroExistenciaCombustibleDTO.getIdProvincia() != null && !filtroExistenciaCombustibleDTO.getIdProvincia().equals("")){
				mdiUbigeoPk = new MdiUbigeoPK(filtroExistenciaCombustibleDTO.getIdDepartamento(), filtroExistenciaCombustibleDTO.getIdProvincia(), "00");
				mdiUbigeo = crud.find(mdiUbigeoPk, MdiUbigeo.class);
				if(mdiUbigeo != null){
					nombreProvincia = mdiUbigeo.getNombre();
				}
			}
		}
		if(filtroExistenciaCombustibleDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroExistenciaCombustibleDTO.getIdProducto(), MdiProducto.class);
			if(mdiProducto != null){
				nombreProducto = mdiProducto.getNombreLargo();
			}
		}
		if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals("")){
			if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO;
			}
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(2);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroExistenciaCombustibleDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(nombreTipoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(nombreDepartamento);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(nombreProvincia);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 8){
					cell.setCellValue(nombreRiesgoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroExistenciaCombustibleDTO.setStartPage(currentPage);
			filtroExistenciaCombustibleDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listExistenciaCombustibleDTO = this.listarExistenciasCombustiblePorProvincia(filtroExistenciaCombustibleDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 1:
			        case 2:
			        	sheet.setColumnWidth(i, 10000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ExistenciaCombustibleDTO existenciaCombustibleDTO : listExistenciaCombustibleDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(existenciaCombustibleDTO.getDepartamento()!=null?existenciaCombustibleDTO.getDepartamento():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(existenciaCombustibleDTO.getProvincia()!=null?existenciaCombustibleDTO.getProvincia():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(existenciaCombustibleDTO.getProducto()!=null?existenciaCombustibleDTO.getProducto():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 3);
				cell.setCellValue(existenciaCombustibleDTO.getUnidadMedida()!=null?existenciaCombustibleDTO.getUnidadMedida():"");
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 4);
				if(existenciaCombustibleDTO.getCapacidadTotal() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadTotal().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 5);
				if(existenciaCombustibleDTO.getCapacidadOcupada() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadOcupada().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 6);
				if(existenciaCombustibleDTO.getCapacidadDisponible() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadDisponible().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 7);
				cell.setCellValue(existenciaCombustibleDTO.getNombreRiesgoNivelExistencia()!=null?existenciaCombustibleDTO.getNombreRiesgoNivelExistencia():"");
				cell.setCellStyle(cellStyle);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron registros para las Existencias de combustible por provincia");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,3);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,5);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,1);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,2,5);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	private File generarListadoExistenciasCombustiblePorDistrito(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Existencias por distrito";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para reporte utilizados",
				"Visualizar por",
				"Departamento",
				"Provincia",
				"Distrito",
				"Producto",
				"Riesgo de nivel de existencia"
		};
		
		String[] columnas = {
				"Departamento",
				"Provincia",
				"Distrito",
				"Producto",
				"Unidad de medida",
				"Capacidad total",
				"Capacidad ocupada",
				"Capacidad disponible",
				"Riesgo de nivel de existencia"
		};

		int totalCount = this.getCantidadExistenciasCombustiblePorDistrito(filtroExistenciaCombustibleDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String nombreTipoNivelExistenciaCombustibleMaestro = "Todos";
		String nombreDepartamento = "Todos";
		String nombreProvincia = "Todos";
		String nombreDistrito = "Todos";
		String nombreProducto = "Todos";
		String nombreRiesgoNivelExistenciaCombustibleMaestro = "Todos";
		if(filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro().equals("")){
			MaestroColumnaDTO tipoNivelExistenciaCombustibleMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro());
			if(tipoNivelExistenciaCombustibleMaestro != null){
				nombreTipoNivelExistenciaCombustibleMaestro = tipoNivelExistenciaCombustibleMaestro.getDescripcion().toUpperCase();
			}
		}
		if(filtroExistenciaCombustibleDTO.getIdDepartamento() != null && !filtroExistenciaCombustibleDTO.getIdDepartamento().equals("")){
			MdiUbigeoPK mdiUbigeoPk = new MdiUbigeoPK(filtroExistenciaCombustibleDTO.getIdDepartamento(), "00", "00");
			MdiUbigeo mdiUbigeo = crud.find(mdiUbigeoPk, MdiUbigeo.class);
			if(mdiUbigeo != null){
				nombreDepartamento = mdiUbigeo.getNombre();
			}
			if(filtroExistenciaCombustibleDTO.getIdProvincia() != null && !filtroExistenciaCombustibleDTO.getIdProvincia().equals("")){
				mdiUbigeoPk = new MdiUbigeoPK(filtroExistenciaCombustibleDTO.getIdDepartamento(), filtroExistenciaCombustibleDTO.getIdProvincia(), "00");
				mdiUbigeo = crud.find(mdiUbigeoPk, MdiUbigeo.class);
				if(mdiUbigeo != null){
					nombreProvincia = mdiUbigeo.getNombre();
				}
				if(filtroExistenciaCombustibleDTO.getIdDistrito() != null && !filtroExistenciaCombustibleDTO.getIdDistrito().equals("")){
					mdiUbigeoPk = new MdiUbigeoPK(filtroExistenciaCombustibleDTO.getIdDepartamento(), filtroExistenciaCombustibleDTO.getIdProvincia(), filtroExistenciaCombustibleDTO.getIdDistrito());
					mdiUbigeo = crud.find(mdiUbigeoPk, MdiUbigeo.class);
					if(mdiUbigeo != null){
						nombreDistrito = mdiUbigeo.getNombre();
					}
				}
			}
		}
		if(filtroExistenciaCombustibleDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroExistenciaCombustibleDTO.getIdProducto(), MdiProducto.class);
			if(mdiProducto != null){
				nombreProducto = mdiProducto.getNombreLargo();
			}
		}
		if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals("")){
			if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO;
			}
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(2);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroExistenciaCombustibleDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(nombreTipoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(nombreDepartamento);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(nombreProvincia);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(nombreDistrito);
					cell.setCellStyle(cellStyle);
				}else if(i == 8){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 9){
					cell.setCellValue(nombreRiesgoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroExistenciaCombustibleDTO.setStartPage(currentPage);
			filtroExistenciaCombustibleDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listExistenciaCombustibleDTO = this.listarExistenciasCombustiblePorDistrito(filtroExistenciaCombustibleDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 1:
			        case 2:
			        case 3:
			        	sheet.setColumnWidth(i, 10000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ExistenciaCombustibleDTO existenciaCombustibleDTO : listExistenciaCombustibleDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(existenciaCombustibleDTO.getDepartamento()!=null?existenciaCombustibleDTO.getDepartamento():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(existenciaCombustibleDTO.getProvincia()!=null?existenciaCombustibleDTO.getProvincia():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(existenciaCombustibleDTO.getDistrito()!=null?existenciaCombustibleDTO.getDistrito():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 3);
				cell.setCellValue(existenciaCombustibleDTO.getProducto()!=null?existenciaCombustibleDTO.getProducto():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 4);
				cell.setCellValue(existenciaCombustibleDTO.getUnidadMedida()!=null?existenciaCombustibleDTO.getUnidadMedida():"");
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 5);
				if(existenciaCombustibleDTO.getCapacidadTotal() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadTotal().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 6);
				if(existenciaCombustibleDTO.getCapacidadOcupada() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadOcupada().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 7);
				if(existenciaCombustibleDTO.getCapacidadDisponible() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadDisponible().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 8);
				cell.setCellValue(existenciaCombustibleDTO.getNombreRiesgoNivelExistencia()!=null?existenciaCombustibleDTO.getNombreRiesgoNivelExistencia():"");
				cell.setCellStyle(cellStyle);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron registros para las Existencias de combustible por distrito");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,3);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,3);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,1);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,2,3);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	private File generarListadoExistenciasCombustiblePorZonaGeografica(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Existencias por zona geográfica";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para reporte utilizados",
				"Visualizar por",
				"Zona geogr\u00e1fica",
				"Producto",
				"Riesgo de nivel de existencia"
		};
		
		String[] columnas = {
				"Zona geogr\u00e1fica",
				"Producto",
				"Unidad de medida",
				"Capacidad total",
				"Capacidad ocupada",
				"Capacidad disponible",
				"Riesgo de nivel de existencia"
		};

		int totalCount = this.getCantidadExistenciasCombustiblePorZonaGeografica(filtroExistenciaCombustibleDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String nombreTipoNivelExistenciaCombustibleMaestro = "Todos";
		String nombreZonaGeografica = "Todos";
		String nombreProducto = "Todos";
		String nombreRiesgoNivelExistenciaCombustibleMaestro = "Todos";
		if(filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro().equals("")){
			MaestroColumnaDTO tipoNivelExistenciaCombustibleMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro());
			if(tipoNivelExistenciaCombustibleMaestro != null){
				nombreTipoNivelExistenciaCombustibleMaestro = tipoNivelExistenciaCombustibleMaestro.getDescripcion().toUpperCase();
			}
		}
		if(filtroExistenciaCombustibleDTO.getIdZonaGeografica() != null){
			PghZonaGeografica pghZonaGeografica = crud.find(filtroExistenciaCombustibleDTO.getIdZonaGeografica(), PghZonaGeografica.class);
			if(pghZonaGeografica != null){
				nombreZonaGeografica = pghZonaGeografica.getNombreZonaGeografica();
			}
		}
		if(filtroExistenciaCombustibleDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroExistenciaCombustibleDTO.getIdProducto(), MdiProducto.class);
			if(mdiProducto != null){
				nombreProducto = mdiProducto.getNombreLargo();
			}
		}
		if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals("")){
			if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO;
			}
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(2);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroExistenciaCombustibleDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(nombreTipoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(nombreZonaGeografica);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(nombreRiesgoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroExistenciaCombustibleDTO.setStartPage(currentPage);
			filtroExistenciaCombustibleDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listExistenciaCombustibleDTO = this.listarExistenciasCombustiblePorZonaGeografica(filtroExistenciaCombustibleDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 1:
			        	sheet.setColumnWidth(i, 10000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ExistenciaCombustibleDTO existenciaCombustibleDTO : listExistenciaCombustibleDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(existenciaCombustibleDTO.getZonaGeografica()!=null?existenciaCombustibleDTO.getZonaGeografica():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(existenciaCombustibleDTO.getProducto()!=null?existenciaCombustibleDTO.getProducto():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(existenciaCombustibleDTO.getUnidadMedida()!=null?existenciaCombustibleDTO.getUnidadMedida():"");
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 3);
				if(existenciaCombustibleDTO.getCapacidadTotal() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadTotal().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 4);
				if(existenciaCombustibleDTO.getCapacidadOcupada() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadOcupada().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 5);
				if(existenciaCombustibleDTO.getCapacidadDisponible() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadDisponible().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 6);
				cell.setCellValue(existenciaCombustibleDTO.getNombreRiesgoNivelExistencia()!=null?existenciaCombustibleDTO.getNombreRiesgoNivelExistencia():"");
				cell.setCellStyle(cellStyle);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron registros para las Existencias de combustible por zona geográfica");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,3);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,6);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,1);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,2,6);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	private File generarListadoExistenciasCombustiblePorEvp(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Existencias por EVP";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para reporte utilizados",
				"Visualizar por",
				"Departamento",
				"Provincia",
				"Distrito",
				"C\u00f3digo Osinergmin del EVP",
				"Producto",
				"Riesgo de nivel de existencia"
		};
		
		String[] columnas = {
				"Departamento",
				"Provincia",
				"Distrito",
				"EVP",
				"Producto",
				"Unidad de medida",
				"Capacidad total",
				"Capacidad ocupada",
				"Capacidad disponible",
				"Riesgo de nivel de existencia"
		};

		int totalCount = this.getCantidadExistenciasCombustiblePorEvp(filtroExistenciaCombustibleDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String nombreTipoNivelExistenciaCombustibleMaestro = "Todos";
		String nombreDepartamento = "Todos";
		String nombreProvincia = "Todos";
		String nombreDistrito = "Todos";
		String codigoOsinergminUnidadSupervisada = "Todos";
		String nombreProducto = "Todos";
		String nombreRiesgoNivelExistenciaCombustibleMaestro = "Todos";
		if(filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro().equals("")){
			MaestroColumnaDTO tipoNivelExistenciaCombustibleMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro());
			if(tipoNivelExistenciaCombustibleMaestro != null){
				nombreTipoNivelExistenciaCombustibleMaestro = tipoNivelExistenciaCombustibleMaestro.getDescripcion().toUpperCase();
			}
		}
		if(filtroExistenciaCombustibleDTO.getIdDepartamento() != null && !filtroExistenciaCombustibleDTO.getIdDepartamento().equals("")){
			MdiUbigeoPK mdiUbigeoPk = new MdiUbigeoPK(filtroExistenciaCombustibleDTO.getIdDepartamento(), "00", "00");
			MdiUbigeo mdiUbigeo = crud.find(mdiUbigeoPk, MdiUbigeo.class);
			if(mdiUbigeo != null){
				nombreDepartamento = mdiUbigeo.getNombre();
			}
			if(filtroExistenciaCombustibleDTO.getIdProvincia() != null && !filtroExistenciaCombustibleDTO.getIdProvincia().equals("")){
				mdiUbigeoPk = new MdiUbigeoPK(filtroExistenciaCombustibleDTO.getIdDepartamento(), filtroExistenciaCombustibleDTO.getIdProvincia(), "00");
				mdiUbigeo = crud.find(mdiUbigeoPk, MdiUbigeo.class);
				if(mdiUbigeo != null){
					nombreProvincia = mdiUbigeo.getNombre();
				}
				if(filtroExistenciaCombustibleDTO.getIdDistrito() != null && !filtroExistenciaCombustibleDTO.getIdDistrito().equals("")){
					mdiUbigeoPk = new MdiUbigeoPK(filtroExistenciaCombustibleDTO.getIdDepartamento(), filtroExistenciaCombustibleDTO.getIdProvincia(), filtroExistenciaCombustibleDTO.getIdDistrito());
					mdiUbigeo = crud.find(mdiUbigeoPk, MdiUbigeo.class);
					if(mdiUbigeo != null){
						nombreDistrito = mdiUbigeo.getNombre();
					}
				}
			}
		}
		if(filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada() != null && !filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada().equals("")){
			codigoOsinergminUnidadSupervisada = filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada();
		}
		if(filtroExistenciaCombustibleDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroExistenciaCombustibleDTO.getIdProducto(), MdiProducto.class);
			if(mdiProducto != null){
				nombreProducto = mdiProducto.getNombreLargo();
			}
		}
		if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals("")){
			if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO;
			}
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(2);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroExistenciaCombustibleDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(nombreTipoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(nombreDepartamento);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(nombreProvincia);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(nombreDistrito);
					cell.setCellStyle(cellStyle);
				}else if(i == 8){
					cell.setCellValue(codigoOsinergminUnidadSupervisada);
					cell.setCellStyle(cellStyle);
				}else if(i == 9){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 10){
					cell.setCellValue(nombreRiesgoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroExistenciaCombustibleDTO.setStartPage(currentPage);
			filtroExistenciaCombustibleDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listExistenciaCombustibleDTO = this.listarExistenciasCombustiblePorEvp(filtroExistenciaCombustibleDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 1:
			        case 2:
			        	sheet.setColumnWidth(i, 10000);
			        	break;
			        case 3:
			        	sheet.setColumnWidth(i, 15000);
			        	break;
			        case 4:
			        	sheet.setColumnWidth(i, 10000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ExistenciaCombustibleDTO existenciaCombustibleDTO : listExistenciaCombustibleDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(existenciaCombustibleDTO.getDepartamento()!=null?existenciaCombustibleDTO.getDepartamento():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(existenciaCombustibleDTO.getProvincia()!=null?existenciaCombustibleDTO.getProvincia():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(existenciaCombustibleDTO.getDistrito()!=null?existenciaCombustibleDTO.getDistrito():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 3);
				cell.setCellValue(existenciaCombustibleDTO.getEvp()!=null?existenciaCombustibleDTO.getEvp():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 4);
				cell.setCellValue(existenciaCombustibleDTO.getProducto()!=null?existenciaCombustibleDTO.getProducto():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 5);
				cell.setCellValue(existenciaCombustibleDTO.getUnidadMedida()!=null?existenciaCombustibleDTO.getUnidadMedida():"");
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 6);
				if(existenciaCombustibleDTO.getCapacidadTotal() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadTotal().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 7);
				if(existenciaCombustibleDTO.getCapacidadOcupada() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadOcupada().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 8);
				if(existenciaCombustibleDTO.getCapacidadDisponible() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadDisponible().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 9);
				cell.setCellValue(existenciaCombustibleDTO.getNombreRiesgoNivelExistencia()!=null?existenciaCombustibleDTO.getNombreRiesgoNivelExistencia():"");
				cell.setCellStyle(cellStyle);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron registros para las Existencias de combustible por EVP");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,3);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,3);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,1);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,2,3);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	private File generarListadoExistenciasCombustiblePorCompartimiento(FiltroExistenciaCombustibleDTO filtroExistenciaCombustibleDTO) throws Exception {
		SXSSFWorkbook wb = new SXSSFWorkbook();
		wb.setCompressTempFiles(true);

		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
        CreationHelper createHelper = wb.getCreationHelper();
        
        Font fontBold = wb.createFont();
		fontBold.setFontHeightInPoints((short) 10);
		fontBold.setFontName("Arial");
		fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		
		DataFormat format = wb.createDataFormat();

		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setFont(font);
		
		CellStyle cellStyleCenter = wb.createCellStyle();
		cellStyleCenter.setFont(font);
		cellStyleCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyleForegroundColorBoldBorder = wb.createCellStyle();
		cellStyleForegroundColorBoldBorder.setFont(fontBold);
		cellStyleForegroundColorBoldBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorder.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorder.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorder.setAlignment(CellStyle.ALIGN_LEFT);
		
		CellStyle cellStyleForegroundColorBoldBorderCenter = wb.createCellStyle();
		cellStyleForegroundColorBoldBorderCenter.setFont(fontBold);
		cellStyleForegroundColorBoldBorderCenter.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderTop(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
		cellStyleForegroundColorBoldBorderCenter.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyleForegroundColorBoldBorderCenter.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		cellStyleForegroundColorBoldBorderCenter.setFillPattern(CellStyle.SOLID_FOREGROUND);
		cellStyleForegroundColorBoldBorderCenter.setAlignment(CellStyle.ALIGN_CENTER);
		
        CellStyle styleCellNumber = wb.createCellStyle();
        styleCellNumber.setFont(font);
        styleCellNumber.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellNumber.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellNumber.setDataFormat(format.getFormat("#,##0.00"));
        styleCellNumber.setAlignment(CellStyle.ALIGN_RIGHT);
        
        CellStyle styleCellDateTime = wb.createCellStyle();
        styleCellDateTime.setFont(font);
        styleCellDateTime.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTime.setBorderRight(HSSFCellStyle.BORDER_THIN);
        styleCellDateTime.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
        styleCellDateTime.setAlignment(CellStyle.ALIGN_CENTER);
        
        CellStyle styleCellDateTimeLeft = wb.createCellStyle();
        styleCellDateTimeLeft.setFont(font);
        styleCellDateTimeLeft.setBorderBottom(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderTop(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderLeft(HSSFCellStyle.BORDER_THIN); 
        styleCellDateTimeLeft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleCellDateTimeLeft.setDataFormat(createHelper.createDataFormat().getFormat("m/d/yy h:mm"));
		styleCellDateTimeLeft.setAlignment(CellStyle.ALIGN_LEFT);
		
		String tituloExcel = "Existencias por compartimiento";
		String hojaNombre = "Hoja";
		Sheet sheet = null;
		
		String[] columnasEncabezado = {
				"Datos de la generaci\u00f3n del reporte",
				"Fecha de generaci\u00f3n del reporte",
				"Usuario generador del reporte",
				"Filtros para reporte utilizados",
				"Visualizar por",
				"C\u00f3digo Osinergmin del EVP",
				"Componente de almacenamiento",
				"Producto",
				"Riesgo de nivel de existencia"
		};
		
		String[] columnas = {
				"Departamento",
				"Provincia",
				"Distrito",
				"EVP",
				"Producto",
				"Componente de almacenamiento",
				"Unidad de medida",
				"Capacidad total",
				"Capacidad ocupada",
				"Capacidad disponible",
				"Riesgo de nivel de existencia"
		};

		int totalCount = this.getCantidadExistenciasCombustiblePorCompartimiento(filtroExistenciaCombustibleDTO).intValue();
		int numberOfPages = (totalCount / TAMANIO_PAGINA_QUERY_EXCEL) + (totalCount % TAMANIO_PAGINA_QUERY_EXCEL > 0 ? 1 : 0);
		int currentPage = 1;
		int currentRow = 0;
		int startCol = 0;
		Row row = null;
		Cell cell = null;
		List<ExistenciaCombustibleDTO> listExistenciaCombustibleDTO = null;
		
		sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
		
		//Para establecer los nombres y valores de los datos del encabezado
		String nombreTipoNivelExistenciaCombustibleMaestro = "Todos";
		String codigoOsinergminUnidadSupervisada = "Todos";
		String nombreCompartimiento = "Todos";
		String nombreProducto = "Todos";
		String nombreRiesgoNivelExistenciaCombustibleMaestro = "Todos";
		if(filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro().equals("")){
			MaestroColumnaDTO tipoNivelExistenciaCombustibleMaestro = maestroColumnaService.obtenerDatoGenerico(Constantes.APLICACION_SIGUO, Constantes.DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE, filtroExistenciaCombustibleDTO.getCodigoTipoNivelExistenciaCombustibleMaestro());
			if(tipoNivelExistenciaCombustibleMaestro != null){
				nombreTipoNivelExistenciaCombustibleMaestro = tipoNivelExistenciaCombustibleMaestro.getDescripcion().toUpperCase();
			}
		}
		if(filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada() != null && !filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada().equals("")){
			codigoOsinergminUnidadSupervisada = filtroExistenciaCombustibleDTO.getCodigoOsinergminUnidadSupervisada();
		}
		if(filtroExistenciaCombustibleDTO.getIdProducto() != null){
			MdiProducto mdiProducto = crud.find(filtroExistenciaCombustibleDTO.getIdProducto(), MdiProducto.class);
			if(mdiProducto != null){
				nombreProducto = mdiProducto.getNombreLargo();
			}
			if(filtroExistenciaCombustibleDTO.getIdCompartimiento() != null){
				PghCompartimiento pghCompartimiento = crud.find(filtroExistenciaCombustibleDTO.getIdCompartimiento(), PghCompartimiento.class);
				if(pghCompartimiento != null){
					GenericBeanDTO genericBeanDTO = pghCompartimiento.getGenericBeanDTO();
					nombreCompartimiento = genericBeanDTO.getLabel();
				}
			}
		}
		if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro() != null && !filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals("")){
			if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO;
			}else if(filtroExistenciaCombustibleDTO.getCodigoRiesgoNivelExistenciaCombustibleMaestro().equals(Constantes.CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO)){
				nombreRiesgoNivelExistenciaCombustibleMaestro = Constantes.NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO;
			}
		}
		for(int i = 0; i < columnasEncabezado.length; i++){
			row = sheet.createRow(currentRow);
			cell = row.createCell(0);
			cell.setCellValue(columnasEncabezado[i]);
			if(i != 0 && i != 3){
				cell.setCellStyle(cellStyle);
				cell = row.createCell(2);
				if(i == 1){
					cell.setCellValue(GregorianCalendar.getInstance().getTime());
					cell.setCellStyle(styleCellDateTimeLeft);
				}else if(i == 2){
					cell.setCellValue(filtroExistenciaCombustibleDTO.getUsuario());
					cell.setCellStyle(cellStyle);
				}else if(i == 4){
					cell.setCellValue(nombreTipoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}else if(i == 5){
					cell.setCellValue(codigoOsinergminUnidadSupervisada);
					cell.setCellStyle(cellStyle);
				}else if(i == 6){
					cell.setCellValue(nombreProducto);
					cell.setCellStyle(cellStyle);
				}else if(i == 7){
					cell.setCellValue(nombreCompartimiento);
					cell.setCellStyle(cellStyle);
				}else if(i == 8){
					cell.setCellValue(nombreRiesgoNivelExistenciaCombustibleMaestro);
					cell.setCellStyle(cellStyle);
				}
			}else{
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
			}
			currentRow++;
		}
		
		while(currentPage <= numberOfPages){
			filtroExistenciaCombustibleDTO.setStartPage(currentPage);
			filtroExistenciaCombustibleDTO.setRowsPerPage(TAMANIO_PAGINA_QUERY_EXCEL);
			listExistenciaCombustibleDTO = this.listarExistenciasCombustiblePorCompartimiento(filtroExistenciaCombustibleDTO);

			startCol = 0;
			cell = null;
			
			if(currentPage > 1){
				sheet = wb.createSheet(hojaNombre.concat(" ").concat(Integer.toString(currentPage)));
			}
			
			currentRow++;
			row = sheet.createRow(currentRow);
			
			for(int i = 0; i < columnas.length; i++){
				cell = row.createCell(startCol + i);
				cell.setCellValue(columnas[i]);
				cell.setCellStyle(cellStyleForegroundColorBoldBorderCenter);
				switch (i) {
			        case 0:
			        case 1:
			        case 2:
			        	sheet.setColumnWidth(i, 10000);
			        	break;
			        case 3:
			        	sheet.setColumnWidth(i, 15000);
			        	break;
			        case 4:
			        	sheet.setColumnWidth(i, 10000);
			        	break;
			        case 5:
			        	sheet.setColumnWidth(i, 15000);
			        	break;
			        default:
			        	sheet.autoSizeColumn(i);
			        	break;
				}
			}
            
			for(ExistenciaCombustibleDTO existenciaCombustibleDTO : listExistenciaCombustibleDTO){
				currentRow++;
				row = sheet.createRow(currentRow);
                
				cell = row.createCell(startCol);
				cell.setCellValue(existenciaCombustibleDTO.getDepartamento()!=null?existenciaCombustibleDTO.getDepartamento():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 1);
				cell.setCellValue(existenciaCombustibleDTO.getProvincia()!=null?existenciaCombustibleDTO.getProvincia():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 2);
				cell.setCellValue(existenciaCombustibleDTO.getDistrito()!=null?existenciaCombustibleDTO.getDistrito():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 3);
				cell.setCellValue(existenciaCombustibleDTO.getEvp()!=null?existenciaCombustibleDTO.getEvp():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 4);
				cell.setCellValue(existenciaCombustibleDTO.getProducto()!=null?existenciaCombustibleDTO.getProducto():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 5);
				cell.setCellValue(existenciaCombustibleDTO.getComponenteAlmacenamiento()!=null?existenciaCombustibleDTO.getComponenteAlmacenamiento():"");
				cell.setCellStyle(cellStyle);
				
				cell = row.createCell(startCol + 6);
				cell.setCellValue(existenciaCombustibleDTO.getUnidadMedida()!=null?existenciaCombustibleDTO.getUnidadMedida():"");
				cell.setCellStyle(cellStyleCenter);
				
				cell = row.createCell(startCol + 7);
				if(existenciaCombustibleDTO.getCapacidadTotal() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadTotal().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 8);
				if(existenciaCombustibleDTO.getCapacidadOcupada() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadOcupada().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 9);
				if(existenciaCombustibleDTO.getCapacidadDisponible() != null){
					cell.setCellValue(existenciaCombustibleDTO.getCapacidadDisponible().doubleValue());
					cell.setCellStyle(styleCellNumber);
				}else{
					cell.setCellValue("");
					cell.setCellStyle(cellStyle);
				}
				
				cell = row.createCell(startCol + 10);
				cell.setCellValue(existenciaCombustibleDTO.getNombreRiesgoNivelExistencia()!=null?existenciaCombustibleDTO.getNombreRiesgoNivelExistencia():"");
				cell.setCellStyle(cellStyle);
			}
			currentPage++;
		}
		if(totalCount == 0){
			currentRow++;
			row = sheet.createRow(currentRow);
            
			cell = row.createCell(startCol);
			cell.setCellValue("No se encontraron registros para las Existencias de combustible por compartimiento");
			cell.setCellStyle(cellStyle);
			
			CellRangeAddress cellRangeAddress1 = new CellRangeAddress(currentRow, currentRow,0,3);
	    	sheet.addMergedRegion(cellRangeAddress1);
	    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
		    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    sheet.setColumnWidth(0, 5000);
			sheet.setColumnWidth(3, 5000);
		}
		//para combinar las celdas del encabezado
	    for(int k = 0; k < columnasEncabezado.length; k++){
	    	CellRangeAddress cellRangeAddress1 = null;
	    	CellRangeAddress cellRangeAddress2 = null;
	    	if(k == 0 || k == 3){
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,3);
	    		sheet.addMergedRegion(cellRangeAddress1);
	    		RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
	    	}else{
	    		cellRangeAddress1 = new CellRangeAddress(k,k,0,1);
		    	cellRangeAddress2 = new CellRangeAddress(k,k,2,3);
		    	sheet.addMergedRegion(cellRangeAddress1);
		    	sheet.addMergedRegion(cellRangeAddress2);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress1, sheet, wb);
		    	RegionUtil.setBorderTop(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderRight(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb); 
			    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, cellRangeAddress2, sheet, wb);
	    	}
	    }
		File tempFile = File.createTempFile(tituloExcel + System.currentTimeMillis(), "." + Constantes.EXTENSION_ARCHIVO_XLSX);
		FileOutputStream fos = new FileOutputStream(tempFile);
		wb.write(fos);
		fos.close();
        
		return tempFile;
	}
	
	private String obtenerNativeQueryConsultaGetCantidadRankingModificacionesRic(Long idUnidadSupervisada, Long idProducto, String periodoRegistroDiarioInventarioCombustiblesDesde, String periodoRegistroDiarioInventarioCombustiblesHasta, Date fechaCorteRegistroDiarioInventarioCombustiblesDesde, Date fechaCorteRegistroDiarioInventarioCombustiblesHasta, Long idTipoOperacionMaestro, String filtrarPorProducto, String estadoActivo){
		StringBuilder strQuery = new StringBuilder();
		if(filtrarPorProducto != null && filtrarPorProducto.equals(Constantes.VALOR_SI)){
			strQuery.append("SELECT COUNT(ROWNUM) FROM (SELECT R.ID_UNIDAD_SUPERVISADA, R.ID_PRODUCTO ");
		}else{
			strQuery.append("SELECT COUNT(ROWNUM) FROM (SELECT R.ID_UNIDAD_SUPERVISADA ");
		}	
		strQuery.append("FROM ");
		strQuery.append("		PGH_H_REG_DIARIO_INV_COMB H ");
		strQuery.append("		LEFT JOIN PGH_REG_DIARIO_INV_COMB R  ");
		strQuery.append("		ON H.ID_REG_DIARIO_INV_COMB =  R.ID_REG_DIARIO_INV_COMB ");
		strQuery.append("		WHERE H.ESTADO = :estadoActivo ");
		if(idUnidadSupervisada != null){
			strQuery.append("		AND R.ID_UNIDAD_SUPERVISADA = :idUnidadSupervisada ");
		}
		if(idProducto != null && filtrarPorProducto != null && filtrarPorProducto.equals(Constantes.VALOR_SI)){
			strQuery.append("		AND R.ID_PRODUCTO = :idProducto ");
		}
		if(periodoRegistroDiarioInventarioCombustiblesDesde != null && !periodoRegistroDiarioInventarioCombustiblesDesde.equals("")){
			strQuery.append("		AND TO_NUMBER(R.PERIODO) >= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesDesde) ");
		}
		if(periodoRegistroDiarioInventarioCombustiblesHasta != null && !periodoRegistroDiarioInventarioCombustiblesHasta.equals("")){
			strQuery.append("		AND TO_NUMBER(R.PERIODO) <= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesHasta) ");
		}
		if(fechaCorteRegistroDiarioInventarioCombustiblesDesde != null && fechaCorteRegistroDiarioInventarioCombustiblesHasta == null){
			strQuery.append("		AND TRUNC(R.FECHA_CORTE) >= TRUNC( :fechaCorteRegistroDiarioInventarioCombustiblesDesde) ");
		}else if(fechaCorteRegistroDiarioInventarioCombustiblesDesde == null && fechaCorteRegistroDiarioInventarioCombustiblesHasta != null){
			strQuery.append("		AND TRUNC(R.FECHA_CORTE) <= TRUNC( :fechaCorteRegistroDiarioInventarioCombustiblesHasta) ");
		}else if(fechaCorteRegistroDiarioInventarioCombustiblesDesde != null && fechaCorteRegistroDiarioInventarioCombustiblesHasta != null){
			strQuery.append("		AND TRUNC(R.FECHA_CORTE) <= TRUNC( :fechaCorteRegistroDiarioInventarioCombustiblesHasta) ");
		}
		if(fechaCorteRegistroDiarioInventarioCombustiblesDesde != null){
			strQuery.append("		AND (TRUNC(R.FECHA_CORTE) BETWEEN TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) ");
		}
		if(idTipoOperacionMaestro != null){
			strQuery.append("		AND H.ID_TIPO_OPERACION_MAESTRO = :idTipoOperacionMaestro ");
		}
		if(filtrarPorProducto != null && filtrarPorProducto.equals(Constantes.VALOR_SI)){
			strQuery.append("GROUP BY  R.ID_UNIDAD_SUPERVISADA, R.ID_PRODUCTO ");
		}else{
			strQuery.append("GROUP BY  R.ID_UNIDAD_SUPERVISADA");
		}
		strQuery.append(") ");
		
		return strQuery.toString();
	}
	
	private Map<String, Object> obtenerQueryParametersConsultaGetCantidadRankingModificacionesRic(Long idUnidadSupervisada, Long idProducto, String periodoRegistroDiarioInventarioCombustiblesDesde, String periodoRegistroDiarioInventarioCombustiblesHasta, Date fechaCorteRegistroDiarioInventarioCombustiblesDesde, Date fechaCorteRegistroDiarioInventarioCombustiblesHasta, Long idTipoOperacionMaestro, String filtrarPorProducto, String estadoActivo){
		QueryParameter parameters = QueryParameter.with("estadoActivo", estadoActivo);
		if(idUnidadSupervisada != null){
			parameters = parameters.and("idUnidadSupervisada", idUnidadSupervisada);
		}
		if(idProducto != null && filtrarPorProducto != null && filtrarPorProducto.equals(Constantes.VALOR_SI)){
			parameters = parameters.and("idProducto", idProducto);
		}
		if(periodoRegistroDiarioInventarioCombustiblesDesde != null && !periodoRegistroDiarioInventarioCombustiblesDesde.equals("")){
			parameters = parameters.and("periodoRegistroDiarioInventarioCombustiblesDesde", periodoRegistroDiarioInventarioCombustiblesDesde);
		}
		if(periodoRegistroDiarioInventarioCombustiblesHasta != null && !periodoRegistroDiarioInventarioCombustiblesHasta.equals("")){
			parameters = parameters.and("periodoRegistroDiarioInventarioCombustiblesHasta", periodoRegistroDiarioInventarioCombustiblesHasta);
		}
		if(fechaCorteRegistroDiarioInventarioCombustiblesDesde != null && fechaCorteRegistroDiarioInventarioCombustiblesHasta == null){
			parameters = parameters.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistroDiarioInventarioCombustiblesDesde);
		}else if(fechaCorteRegistroDiarioInventarioCombustiblesDesde == null && fechaCorteRegistroDiarioInventarioCombustiblesHasta != null){
			parameters = parameters.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistroDiarioInventarioCombustiblesDesde);
		}else if(fechaCorteRegistroDiarioInventarioCombustiblesDesde != null && fechaCorteRegistroDiarioInventarioCombustiblesHasta != null){
			parameters = parameters.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistroDiarioInventarioCombustiblesDesde);
		}
		if(fechaCorteRegistroDiarioInventarioCombustiblesDesde != null){
			parameters = parameters.and("fechaCorteRegistroDiarioInventarioCombustiblesDesde", fechaCorteRegistroDiarioInventarioCombustiblesDesde);
		}
		if(idTipoOperacionMaestro != null){
			parameters = parameters.and("idTipoOperacionMaestro", idTipoOperacionMaestro);
		}
		return parameters.parameters();
	}
	
}
