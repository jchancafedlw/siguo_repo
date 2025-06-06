package gob.osinergmin.siguoweb.service.impl;

import static gob.osinergmin.siguoweb.util.UtilComunes.isEmptyCollection;
import gob.osinergmin.mdicommon.domain.dto.EquipamientoTanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghDocumentoAdjunto;
import gob.osinergmin.siguoweb.domain.PghTanqueAccesorio;
import gob.osinergmin.siguoweb.domain.PghTanqueAccesorioTmp;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamiento;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamientoTmp;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpUnidadTransporteTmp;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpUnidadTransporte;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpUnidadTransporteTmp;
import gob.osinergmin.siguoweb.domain.builder.DocumentoAdjuntoBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueEquipamientoBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpUnidadTransporteBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpUnidadTransporteBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpUnidadTransporteBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpUnidadTransporteBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpUnidadTransporteBuilder;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpUnidadTransporteDTO;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.TanqueGlpUnidadTransporteService;
import gob.osinergmin.siguoweb.service.business.TanqueGlpConsumidorDirConfigBusiness;
import gob.osinergmin.siguoweb.service.business.TanqueGlpUnidadTranConfigBusiness;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TanqueGlpUnidadTransporteServiceImpl implements TanqueGlpUnidadTransporteService{
	
	private static final Logger LOG = LoggerFactory.getLogger(TanqueGlpUnidadTransporteServiceImpl.class);
	
	@Inject
	private CrudService crudService;

	@Override
	@Transactional(readOnly = true)
	public List<TanqueGlpUnidadTransporteDTO> listarTanques(TanqueGlpUnidadTransporteDTO criteria) {
		List<TanqueGlpUnidadTransporteDTO> result = new ArrayList<TanqueGlpUnidadTransporteDTO>();
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("idUnidadSupervisada", criteria.getIdUnidadSupervisada());
		parametros.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		List<PghTanqueGlpUnidadTransporte> domains = crudService.findByNamedQuery("PghTanqueGlpUnidadTransporte.findByUnidadSupervisada", parametros);
		for( PghTanqueGlpUnidadTransporte domain: domains ){
			TanqueGlpUnidadTransporteDTO dto = TanqueGlpUnidadTransporteBuilder.getDtoTanqueGlpUnidadTransporte(domain);
			dto.setMesFabricacion(getDescripcionMaestroColumna(domain.getIdMesFabricacion()));
			dto.setEstadoTanque(getDescripcionMaestroColumna(domain.getIdEstadoTanque()));
			result.add(dto);
		}
		return result;
	}

	@Override
	@Transactional(readOnly = false)
	public void guardarTanque(TanqueGlpUnidadTransporteDTO dto) {
		LOG.info("TanqueGlpUnidadTransporteServiceImpl - guardarTanque - Inicio");
		
		PghTanqueGlpUnidadTransporte domain = TanqueGlpUnidadTransporteBuilder.getDominioTanqueGlpUnidadTransporte(dto);
		if( domain.getIdTanqueGlpUnidadTran() != null ){
			update(dto);
		}else{
			create(dto);
		}
		
		LOG.info("TanqueGlpUnidadTransporteServiceImpl - guardarTanque - Fin");
	}

    private void create(TanqueGlpUnidadTransporteDTO dto) {
        LOG.info("TanqueGlpUnidadTransporteServiceImpl - create - Inicio");
        
        PghTanqueGlpUnidadTransporte pghTanqueGlp = TanqueGlpUnidadTransporteBuilder.getDominioTanqueGlpUnidadTransporte(dto);
        pghTanqueGlp.setEstadoRegistro(Constantes.CONSTANTE_ACTIVO);
        pghTanqueGlp.setNumero(obtenerNuevoNumeroTanque(dto.getIdUnidadSupervisada()));
        crudService.create(pghTanqueGlp);
        
        PghTanqueGlpUnidadTransporteTmp pghTanqueGlpTmp = TanqueGlpUnidadTransporteBuilder.getDominioTanqueGlpUnidadTransporteTmp(pghTanqueGlp);
        pghTanqueGlpTmp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghTanqueGlpUnidadTransporteTmp.getNuevoItem"));
        pghTanqueGlpTmp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
        pghTanqueGlpTmp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
        pghTanqueGlpTmp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
        crudService.create(pghTanqueGlpTmp);
        
        LOG.info("TanqueGlpUnidadTransporteServiceImpl - create - Fin");
    }

    public void update(TanqueGlpUnidadTransporteDTO dto) {
        LOG.info("TanqueGlpUnidadTransporteServiceImpl - update - Inicio");

        PghTanqueGlpUnidadTransporte pghTanqueGlp = TanqueGlpUnidadTransporteBuilder.getDominioTanqueGlpUnidadTransporte(dto);
        pghTanqueGlp.setEstadoRegistro(Constantes.CONSTANTE_ACTIVO);
        crudService.update(pghTanqueGlp);
        
		List<PghTanqueGlpUnidadTransporteTmp> temporales = obtenerUltimoTemporalByTanqueGlpUnidadTran(dto.getIdTanqueGlpUnidadTran());
		if( !temporales.isEmpty() ){
			PghTanqueGlpUnidadTransporteTmp temporal = TanqueGlpUnidadTransporteBuilder.refreshPghUnidadTransporteTemp(temporales.get(0), pghTanqueGlp);
			temporal.setUsuarioActualizacion(dto.getUsuarioActualizacion());
			temporal.setFechaActualizacion(dto.getFechaActualizacion());
			temporal.setIpActualizacion(dto.getIpActualizacion());
			crudService.update(temporal);
		}else{
			PghTanqueGlpUnidadTransporteTmp pghPlantaGlpTmp = TanqueGlpUnidadTransporteBuilder.getDominioTanqueGlpUnidadTransporteTmp(pghTanqueGlp);
	        pghPlantaGlpTmp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghTanqueGlpUnidadTransporteTmp.getNuevoItem"));
	        pghPlantaGlpTmp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
	        pghPlantaGlpTmp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
	        pghPlantaGlpTmp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
	        crudService.create(pghPlantaGlpTmp);
		}
		
        LOG.info("TanqueGlpUnidadTransporteServiceImpl - update - Fin");
    }

	@Override
	@Transactional(readOnly = false)
	public void eliminarTanque(Long idTanqueGlp, UsuarioDTO usuarioDto) {
		PghTanqueGlpUnidadTransporte domain = crudService.find(idTanqueGlp, PghTanqueGlpUnidadTransporte.class);
		domain.setUsuarioActualizacion(usuarioDto.getCodigo());
		domain.setIpActualizacion(usuarioDto.getTerminal());
		domain.setFechaActualizacion(new Date());
		domain.setEstadoRegistro(Constantes.CONSTANTE_INACTIVO);
        crudService.update(domain);
        
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGlpUnidadTransporte", idTanqueGlp);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		
		List<PghTanqueEquipamiento> domains = crudService.findByNamedQuery("PghTanqueEquipamiento.findByTanqueGlpUnidadTran", parameters);
		for( PghTanqueEquipamiento equipamientoDomain: domains){
			equipamientoDomain.setUsuarioActualizacion(usuarioDto.getCodigo());
			equipamientoDomain.setIpActualizacion(usuarioDto.getTerminal());
			equipamientoDomain.setFechaActualizacion(new Date());
			equipamientoDomain.setEstadoRegistro(Constantes.CONSTANTE_INACTIVO);
	        crudService.update(equipamientoDomain);
		}

		List<PghTanqueGlpUnidadTransporteTmp> temporales = obtenerUltimoTemporalByTanqueGlpUnidadTran(idTanqueGlp);
        if( !temporales.isEmpty() ){
        	PghTanqueGlpUnidadTransporteTmp temporal = temporales.get(0);
			temporal.setEstadoRegistro(Constantes.CONSTANTE_INACTIVO);
			crudService.update(temporal);
		}
	}
	
	private List<PghTanqueGlpUnidadTransporteTmp> obtenerUltimoTemporalByTanqueGlpUnidadTran(Long idTanqueGlpUnidadTran){
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGlpUnidadTran", idTanqueGlpUnidadTran);
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		
		return crudService.findByNamedQuery("PghTanqueGlpUnidadTransporteTmp.findUltimoByIdTanqueGlpUnidadTran", parameters);
	}

//	@Override
//	@Transactional(readOnly = false)
//	public void guardarEquipamiento(EquipamientoTanqueDTO equipamientoDTO) {
//		LOG.info("TanqueGlpUnidadTransporteServiceImpl - guardarEquipamiento - Inicio");
//		
//		PghTanqueEquipamiento domain = TanqueGlpUnidadTransporteBuilder.getDominioAccesorioTanqueEquipamiento(equipamientoDTO);
//		boolean update = domain.getIdTanqueEquipamiento() != null;
//		
//		// Si se trata de un accesorio
//		if( !equipamientoDTO.getFlagSubaccesorio() && !update ){
//			domain.setNumeroEquipamiento(obtenerNumeroEquipamientoTanqueGlpUnidadTran(domain.getIdTanqueGlpUnidadTransporte(), domain.getIdEquipamiento()));	
//		}else if( !equipamientoDTO.getFlagSubaccesorio() && update ){
//			domain.setNumeroEquipamiento(crudService.find(domain.getIdTanqueEquipamiento(), PghTanqueEquipamiento.class).getNumeroEquipamiento());
//		}else if( equipamientoDTO.getFlagSubaccesorio() && !update && equipamientoDTO.getIdTanqueEquipamientoPadre() == null ){
//			PghTanqueEquipamiento domainPadre = guardarEquipamientoPadre(equipamientoDTO);
//			domain.setIdTanqueEquipamientoPadre(domainPadre.getIdTanqueEquipamiento());
//		}
//		
//		if( !update ){
//			crudService.create(domain);
//			equipamientoDTO.setIdTanqueEquipamiento(domain.getIdTanqueEquipamiento());
//		}else{
//			crudService.update(domain);
//		}
//		
//		LOG.info("TanqueGlpUnidadTransporteServiceImpl - guardarEquipamiento - Fin");
//	}
	
//	private PghTanqueEquipamiento guardarEquipamientoPadre(EquipamientoTanqueDTO equipamientoDTO){
//		int numeroEquipamiento = obtenerNumeroEquipamientoTanqueGlpUnidadTran(equipamientoDTO.getIdTanqueGlpUnidadTransporte(), equipamientoDTO.getIdEquipamiento()) ;
//		
//		PghTanqueEquipamiento domainPadre = new PghTanqueEquipamiento();
//		domainPadre.setIdEquipamiento(equipamientoDTO.getIdEquipamiento());
//		domainPadre.setIdTanqueGlpUnidadTransporte(equipamientoDTO.getIdTanqueGlpUnidadTransporte());
//		domainPadre.setNumeroEquipamiento(numeroEquipamiento);
//		domainPadre.setTipoEquipamiento(Constantes.TIPO_EQUIPAMIENTO_TANQUE_GLP_PLANT_ENV);
//		domainPadre.setEstadoRegistro(Constantes.CONSTANTE_ACTIVO);
//		domainPadre.setUsuarioCreacion(equipamientoDTO.getUsuarioCreacion());
//		domainPadre.setFechaCreacion(equipamientoDTO.getFechaCreacion());
//		domainPadre.setIpCreacion(equipamientoDTO.getIpCreacion());
//		crudService.create(domainPadre);
//		
//		return domainPadre;
//	}

	@Override
	@Transactional(readOnly = true)
	public TanqueGlpUnidadTransporteDTO obtenerTanqueById(TanqueGlpUnidadTransporteDTO dto) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("idTanqueGlpUnidadTran", dto.getIdTanqueGlpUnidadTran());
		
		List<PghTanqueGlpUnidadTransporte> domains = crudService.findByNamedQuery("PghTanqueGlpUnidadTransporte.findById", parametros);
		if( isEmptyCollection(domains) ){
			throw new BusinessException("El Tanque de GLP no existe");
		}
		
		TanqueGlpUnidadTransporteDTO result = TanqueGlpUnidadTransporteBuilder.getDtoTanqueGlpUnidadTransporte(domains.get(0));
		result.setEstadoTanque(getDescripcionMaestroColumna(result.getIdEstadoTanque()));
		return result;
	}
	
	@Override
	@Transactional(readOnly = true)
	public Integer obtenerNuevoNumeroTanque(Long idUnidadSupervisada) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idUnidadSupervisada", idUnidadSupervisada);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		return (Integer) crudService.findByNamedQuerySingleResult("PghTanqueGlpUnidadTransporte.getNuevoNumero", parameters);
	}
	
	@Override
	@Transactional(readOnly = false)
	public void guardarEquipamiento(TanqueEquipamientoDTO equipamientoDTO) {
		LOG.info("TanqueGlpUnidadTransporteServiceImpl - guardarEquipamiento - Inicio");
		
		PghTanqueEquipamiento equipamientoDomain = TanqueEquipamientoBuilder.getDominioTanqueEquipamiento(equipamientoDTO);
		boolean update = equipamientoDomain.getIdTanqueEquipamiento() != null;
		if( !update ){
			equipamientoDomain.setNumeroEquipamiento(obtenerNumeroEquipamientoByTanqueGlpUnidadTran(equipamientoDTO.getIdTanqueGlpUnidadTransporte(), equipamientoDTO.getIdEquipamiento()));
			
			crudService.create(equipamientoDomain);
			PghTanqueEquipamientoTmp equipamientoDomainTmp = guardarEquipamientoTemporal(equipamientoDomain, equipamientoDTO.getAccesorios(), update);
			guardarAccesorios(equipamientoDomainTmp, equipamientoDTO.getAccesorios());
			equipamientoDTO.setIdTanqueEquipamiento(equipamientoDomain.getIdTanqueEquipamiento());
		}else{
			PghTanqueEquipamiento equipamientoDomainOld = crudService.find(equipamientoDomain.getIdTanqueEquipamiento(), PghTanqueEquipamiento.class);
			equipamientoDomain.setNumeroEquipamiento(equipamientoDomainOld.getNumeroEquipamiento());
			equipamientoDomain.setUsuarioCreacion(equipamientoDomainOld.getUsuarioCreacion());
			equipamientoDomain.setFechaCreacion(equipamientoDomainOld.getFechaCreacion());
			equipamientoDomain.setIpCreacion(equipamientoDomainOld.getIpCreacion());
			equipamientoDomain.setUsuarioActualizacion(equipamientoDTO.getUsuarioActualizacion());
			equipamientoDomain.setFechaActualizacion(equipamientoDTO.getFechaActualizacion());
			equipamientoDomain.setIpActualizacion(equipamientoDTO.getIpActualizacion());
			
			MdiMaestroColumna maestroEquipamiento = crudService.find(equipamientoDomain.getIdEquipamiento(), MdiMaestroColumna.class);
			if ( TanqueGlpUnidadTranConfigBusiness.hasCombinacion(maestroEquipamiento.getCodigo())) {
				if( equipamientoDomainOld.getCombinacionValvula().equalsIgnoreCase(equipamientoDomain.getCombinacionValvula()) ){
					crudService.update(equipamientoDomain);
					PghTanqueEquipamientoTmp equipamientoDomainTmp = guardarEquipamientoTemporal(equipamientoDomain, equipamientoDTO.getAccesorios(), update);
					guardarAccesorios(equipamientoDomainTmp, equipamientoDTO.getAccesorios());
				}else{
					equipamientoDomain.setIdTanqueEquipamiento(null);
					equipamientoDomain.setNumeroEquipamiento(equipamientoDomainOld.getNumeroEquipamiento());
					
					crudService.create(equipamientoDomain);
					PghTanqueEquipamientoTmp equipamientoDomainTmp = guardarEquipamientoTemporal(equipamientoDomain, equipamientoDTO.getAccesorios(), update);
					guardarAccesorios(equipamientoDomainTmp, equipamientoDTO.getAccesorios());
					equipamientoDTO.setIdTanqueEquipamiento(equipamientoDomain.getIdTanqueEquipamiento());
				}
			}else{
				crudService.update(equipamientoDomain);
				PghTanqueEquipamientoTmp equipamientoDomainTmp = guardarEquipamientoTemporal(equipamientoDomain, equipamientoDTO.getAccesorios(), update);
				guardarAccesorios(equipamientoDomainTmp, equipamientoDTO.getAccesorios());
			}
		}
		
		LOG.info("TanqueGlpUnidadTransporteServiceImpl - guardarEquipamiento - Fin");
	}
	
	private void guardarAccesorios(PghTanqueEquipamientoTmp equipamientoDomainTemp, List<TanqueAccesorioDTO> accesoriosDTO){
		for( TanqueAccesorioDTO accesorioDTO: accesoriosDTO ){
			PghTanqueAccesorio accesorioDomain = TanqueEquipamientoBuilder.getDominioTanqueAccesorio(accesorioDTO);
			accesorioDomain.setEstadoRegistro(Constantes.CONSTANTE_ACTIVO);
			accesorioDomain.setIdTanqueEquipamiento(equipamientoDomainTemp.getIdTanqueEquipamiento());
			
			boolean update = accesorioDomain.getIdTanqueAccesorio() != null;
			if( accesorioDomain.getIdTanqueAccesorio() == null ){
				accesorioDomain.setUsuarioCreacion(accesorioDTO.getUsuarioCreacion());
				accesorioDomain.setFechaCreacion(accesorioDTO.getFechaCreacion());
				accesorioDomain.setIpCreacion(accesorioDTO.getIpCreacion());
				
				crudService.create(accesorioDomain);
				guardarDocumentoAdjunto(accesorioDomain, accesorioDTO.getDocumentoAdjunto());
				guardarAccesorioTemporal(equipamientoDomainTemp, accesorioDomain, update);
				accesorioDTO.setIdTanqueAccesorio(accesorioDomain.getIdTanqueEquipamiento());
			}else{
				PghTanqueAccesorio accesorioDomainOld = crudService.find(accesorioDomain.getIdTanqueAccesorio(), PghTanqueAccesorio.class);
				accesorioDomain.setIdDocumentoAdjunto(accesorioDTO.getDocumentoAdjunto() == null? null: accesorioDTO.getDocumentoAdjunto().getIdDocumentoAdjunto());
				accesorioDomain.setUsuarioCreacion(accesorioDomainOld.getUsuarioCreacion());
				accesorioDomain.setFechaCreacion(accesorioDomainOld.getFechaCreacion());
				accesorioDomain.setIpCreacion(accesorioDomainOld.getIpCreacion());
				accesorioDomain.setUsuarioActualizacion(accesorioDTO.getUsuarioActualizacion());
				accesorioDomain.setFechaActualizacion(accesorioDTO.getFechaActualizacion());
				accesorioDomain.setIpActualizacion(accesorioDTO.getIpActualizacion());
				
				crudService.update(accesorioDomain);
				guardarDocumentoAdjunto(accesorioDomain, accesorioDTO.getDocumentoAdjunto());
				guardarAccesorioTemporal(equipamientoDomainTemp, accesorioDomain, update);
			}
		}
	}
	
	private PghTanqueEquipamientoTmp guardarEquipamientoTemporal(PghTanqueEquipamiento equipamientoDomain, List<TanqueAccesorioDTO> accesoriosDTO, boolean update){
		PghTanqueEquipamientoTmp equipamientoDomainTemp = null;
		List<PghTanqueGlpUnidadTransporteTmp> tanquesGlpUnidadTransporteTmp = obtenerUltimoTemporalByTanqueGlpUnidadTran(equipamientoDomain.getIdTanqueGlpUnidadTransporte());
		PghTanqueGlpUnidadTransporteTmp tanqueGlpUnidadTransporteTmp = tanquesGlpUnidadTransporteTmp.get(0);
		
		if( !update ){
			equipamientoDomainTemp = TanqueEquipamientoBuilder.getDominioPghTanqueEquipamientoTmp(equipamientoDomain);
			equipamientoDomainTemp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghTanqueEquipamientoTmp.getNuevoItem"));
			equipamientoDomainTemp.setIdTanqueGlpUnidadTransporteTemp(tanqueGlpUnidadTransporteTmp.getIdItem());
			equipamientoDomainTemp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
			equipamientoDomainTemp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
			equipamientoDomainTemp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI);
			crudService.create(equipamientoDomainTemp);
		}else{
    		List<PghTanqueEquipamientoTmp> equipamientosDomainTemp = obtenerUltimoTemporalByTanqueEquipamiento(equipamientoDomain.getIdTanqueEquipamiento());
    		if( !equipamientosDomainTemp.isEmpty() ){
    			equipamientoDomainTemp = TanqueEquipamientoBuilder.refreshPghTanqueEquipamientoTmp(equipamientosDomainTemp.get(0), equipamientoDomain);
    			equipamientoDomainTemp.setUsuarioActualizacion(equipamientoDomain.getUsuarioActualizacion());
    			equipamientoDomainTemp.setFechaActualizacion(equipamientoDomain.getFechaActualizacion());
    			equipamientoDomainTemp.setIpActualizacion(equipamientoDomain.getIpActualizacion());
    			crudService.update(equipamientoDomainTemp);
    		}else{
    			equipamientoDomainTemp = TanqueEquipamientoBuilder.getDominioTanqueEquipamientoTmp(equipamientoDomain);
    	        equipamientoDomainTemp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghTanqueEquipamientoTmp.getNuevoItem"));
    	        equipamientoDomainTemp.setIdTanqueGlpUnidadTransporteTemp(tanqueGlpUnidadTransporteTmp.getIdItem());
    	        equipamientoDomainTemp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
    	        equipamientoDomainTemp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
    	        equipamientoDomainTemp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
    	        crudService.create(equipamientoDomainTemp);
    		}
		}
		return equipamientoDomainTemp;
	}
	
	private void guardarAccesorioTemporal(PghTanqueEquipamientoTmp equipamientoDomainTemp, PghTanqueAccesorio accesorioDomain, boolean update){
		if( !update ){
			PghTanqueAccesorioTmp accesorioDomainTemp = TanqueEquipamientoBuilder.getDominioTanqueAccesorioTmp(accesorioDomain);
			accesorioDomainTemp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghTanqueAccesorioTmp.getNuevoItem"));
			accesorioDomainTemp.setIdTanqueEquipamientoTemp(equipamientoDomainTemp.getIdItem());
			accesorioDomainTemp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
			accesorioDomainTemp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
			accesorioDomainTemp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI);
			crudService.create(accesorioDomainTemp);
		}else{
    		List<PghTanqueAccesorioTmp> temporales = obtenerUltimoTemporalByTanqueAccesorio(accesorioDomain.getIdTanqueAccesorio());
    		if( !temporales.isEmpty() ){
    			PghTanqueAccesorioTmp accesorioDomainTemp = TanqueEquipamientoBuilder.refreshPghTanqueAccesorioTmp(temporales.get(0), accesorioDomain);
    			accesorioDomainTemp.setUsuarioActualizacion(accesorioDomain.getUsuarioActualizacion());
    			accesorioDomainTemp.setFechaActualizacion(accesorioDomain.getFechaActualizacion());
    			accesorioDomainTemp.setIpActualizacion(accesorioDomain.getIpActualizacion());
    			crudService.update(accesorioDomainTemp);
    		}else{
    			PghTanqueAccesorioTmp accesorioDomainTemp = TanqueEquipamientoBuilder.getDominioTanqueAccesorioTmp(accesorioDomain);
    	        accesorioDomainTemp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghTanqueAccesorioTmp.getNuevoItem"));
    	        accesorioDomainTemp.setIdTanqueEquipamientoTemp(equipamientoDomainTemp.getIdItem());
    	        accesorioDomainTemp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
    	        accesorioDomainTemp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
    	        accesorioDomainTemp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
    	        crudService.create(accesorioDomainTemp);
    		}
		}
	}

	@Override
	@Transactional(readOnly = false)
	public void eliminarEquipamiento(Long id, UsuarioDTO usuarioDto) {
		PghTanqueEquipamiento domain = crudService.find(id, PghTanqueEquipamiento.class);
		domain.setUsuarioActualizacion(usuarioDto.getCodigo());
		domain.setIpActualizacion(usuarioDto.getTerminal());
		domain.setFechaActualizacion(new Date());
		domain.setEstadoRegistro(Constantes.CONSTANTE_INACTIVO);
        crudService.update(domain);
	}

	private List<PghTanqueEquipamientoTmp> obtenerUltimoTemporalByTanqueEquipamiento(Long idTanqueEquipamiento){
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueEquipamiento", idTanqueEquipamiento);
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		
		return crudService.findByNamedQuery("PghTanqueEquipamientoTmp.findUltimoByIdTanqueEquipamiento", parameters);
	}
	
	private List<PghTanqueAccesorioTmp> obtenerUltimoTemporalByTanqueAccesorio(Long idTanqueAccesorio){
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueAccesorio", idTanqueAccesorio);
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		
		return crudService.findByNamedQuery("PghTanqueAccesorioTmp.findUltimoByIdTanqueAccesorio", parameters);
	}
	
	private void guardarDocumentoAdjunto(PghTanqueAccesorio accesorioDomain, DocumentoAdjuntoDTO documentoAdjuntoDTO){
		if( documentoAdjuntoDTO == null || StringUtils.isBlank(documentoAdjuntoDTO.getNombreTemporalDocumento()) ){
			return;
		}
		
		PghDocumentoAdjunto documentoAdjuntoDomain = DocumentoAdjuntoBuilder.getDominio(documentoAdjuntoDTO);
		documentoAdjuntoDomain.setNombreDocumento(documentoAdjuntoDTO.getNombreDocumento());
		documentoAdjuntoDomain.setArchivoAdjunto(documentoAdjuntoDTO.getArchivoAdjunto());
		documentoAdjuntoDomain.setEstadoDocumento(Constantes.CONSTANTE_ESTADO_ACTIVO);
		documentoAdjuntoDomain.setUsuarioCreacion(accesorioDomain.getUsuarioCreacion());
		documentoAdjuntoDomain.setTerminalCreacion(accesorioDomain.getIpCreacion());
		documentoAdjuntoDomain.setFechaCreacion(accesorioDomain.getFechaCreacion());
		crudService.create(documentoAdjuntoDomain);
		
		accesorioDomain.setIdDocumentoAdjunto(documentoAdjuntoDomain.getIdDocumentoAdjunto());
		crudService.update(accesorioDomain);
	}
	
	@Override
	@Transactional(readOnly = true)
	public TanqueEquipamientoDTO obtenerTanqueEquipamientoById(Long idTanqueEquipamiento) {
		PghTanqueEquipamiento domain = crudService.find(idTanqueEquipamiento, PghTanqueEquipamiento.class);
		TanqueEquipamientoDTO result = TanqueEquipamientoBuilder.getDtoTanqueEquipamiento(domain);
		return result;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<TanqueAccesorioDTO> listarAccesoriosByTanque(Long idTanqueGlp) {
		List<TanqueAccesorioDTO> result = new ArrayList<TanqueAccesorioDTO>();
		List<TanqueEquipamientoDTO> equipamientos = listarEquipamientosByTanque(idTanqueGlp);
		for( TanqueEquipamientoDTO equipamiento: equipamientos ){
			MdiMaestroColumna maestroEquipamiento = crudService.find(equipamiento.getIdEquipamiento(), MdiMaestroColumna.class);
			equipamiento.setCodigoEquipamiento(maestroEquipamiento.getCodigo());
			equipamiento.setEquipamiento(maestroEquipamiento.getDescripcion());
			
			List<TanqueAccesorioDTO> accesorios = listarAccesoriosByEquipamiento(equipamiento.getIdTanqueEquipamiento());
			for( TanqueAccesorioDTO accesorio: accesorios ){
				accesorio.setAccesorio(getDescripcionMaestroColumna(accesorio.getIdAccesorio()));
				accesorio.setMesFabricacion(getDescripcionMaestroColumna(accesorio.getIdMesFabricacion()));
				accesorio.setTanqueEquipamiento(equipamiento);
				//accesorio.getTanqueEquipamiento().setEquipamiento(findByCodigo(TanqueGlpConsumidorDirConfigBusiness.getCodigoPadreEquipamiento(maestroEquipamiento.getCodigo())).getDescripcion());

				if( !TanqueGlpUnidadTranConfigBusiness.hasCombinacion(equipamiento.getCodigoEquipamiento()) ){
					accesorio.setAccesorio(null);
				}

				DocumentoAdjuntoDTO documentoAdjuntoDTO = accesorio.getDocumentoAdjunto();
				if( documentoAdjuntoDTO != null && documentoAdjuntoDTO.getIdDocumentoAdjunto() != null ){
//					PghDocumentoAdjunto documentoDomain = crudService.find(documentoAdjuntoDTO.getIdDocumentoAdjunto(), PghDocumentoAdjunto.class);
//					documentoAdjuntoDTO.setNombreDocumento(nombreDocumento);
					
					documentoAdjuntoDTO = obtenerDocumentoAdjuntoById(documentoAdjuntoDTO.getIdDocumentoAdjunto());
					accesorio.setDocumentoAdjunto(documentoAdjuntoDTO);
				}
				result.add(accesorio);
			}
		}
		return result;
	}
	
	
	public MdiMaestroColumna findByCodigo(String codigo) {
		try {
			MdiMaestroColumna maestroEquipamiento = crudService.getEm()
					.createQuery("SELECT mc FROM MdiMaestroColumna mc WHERE mc.codigo = :codigo", MdiMaestroColumna.class)
					.setParameter("codigo", codigo)
					.getSingleResult();
			return maestroEquipamiento;
		} catch (Exception e) {
			return null; // Manejo del caso donde no hay resultados
		}
	}
	private List<TanqueEquipamientoDTO> listarEquipamientosByTanque(Long idTanqueGlp){
		List<TanqueEquipamientoDTO> result = new ArrayList<TanqueEquipamientoDTO>();
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGlpUnidadTransporte", idTanqueGlp);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		
		List<PghTanqueEquipamiento> domains = crudService.findByNamedQuery("PghTanqueEquipamiento.findByTanqueGlpUnidadTran", parameters);
		for(PghTanqueEquipamiento domain: domains ){
			TanqueEquipamientoDTO dto = TanqueEquipamientoBuilder.getDtoTanqueEquipamiento(domain);
			result.add(dto);
		}
		return result;
	}
	
	private List<TanqueAccesorioDTO> listarAccesoriosByEquipamiento(Long idTanqueEquipamiento){
		List<TanqueAccesorioDTO> result = new ArrayList<TanqueAccesorioDTO>();
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueEquipamiento", idTanqueEquipamiento);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		
		List<PghTanqueAccesorio> domains = crudService.findByNamedQuery("PghTanqueAccesorio.findByEquipamiento", parameters);
		for(PghTanqueAccesorio domain: domains ){
			TanqueAccesorioDTO dto = TanqueEquipamientoBuilder.getDtoTanqueAccesorio(domain);
			result.add(dto);
		}
		return result;
	}
	
	@Override
	public Integer obtenerNumeroEquipamientoByTanqueGlpUnidadTran(Long idTanqueGlp, Long idEquipamiento) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGlpUnidadTransporte", idTanqueGlp);
		parameters.put("idEquipamiento", idEquipamiento);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		Integer numeroEquipamiento = (Integer) crudService.findByNamedQuerySingleResult("PghTanqueEquipamiento.getNumeroByTanqueGlpUnidadTran", parameters);
		return numeroEquipamiento + 1;
	}
	

	@Override
	@Transactional(readOnly = true)
	public DocumentoAdjuntoDTO obtenerDocumentoAdjuntoById(Long idDocumentoAdjunto) {
		PghDocumentoAdjunto domain = crudService.find(idDocumentoAdjunto, PghDocumentoAdjunto.class);
		DocumentoAdjuntoDTO result = DocumentoAdjuntoBuilder.getDto(domain);
		return result;
	}

	private String getDescripcionMaestroColumna(Long id){
		if( id == null ){
			return null;
		}

		MdiMaestroColumna domain = (MdiMaestroColumna) crudService.find(id, MdiMaestroColumna.class);
		if( domain == null ){
			return null;
		}
		return domain.getDescripcion();
	}

}
