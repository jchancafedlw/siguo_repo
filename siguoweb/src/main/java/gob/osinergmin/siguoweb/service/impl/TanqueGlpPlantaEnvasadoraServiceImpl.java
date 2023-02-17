package gob.osinergmin.siguoweb.service.impl;

import static gob.osinergmin.siguoweb.util.UtilComunes.isEmptyCollection;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghDocumentoAdjunto;
import gob.osinergmin.siguoweb.domain.PghTanqueAccesorio;
import gob.osinergmin.siguoweb.domain.PghTanqueAccesorioTmp;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamiento;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamientoTmp;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpPlantaEnvasadora;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpPlantaEnvasadoraTmp;
import gob.osinergmin.siguoweb.domain.builder.DocumentoAdjuntoBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueEquipamientoBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpPlantaEnvasadoraBuilder;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpPlantaEnvasadoraDTO;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.TanqueGlpPlantaEnvasadoraService;
import gob.osinergmin.siguoweb.service.business.TanqueGlpPlantaEnvConfigBusiness;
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
public class TanqueGlpPlantaEnvasadoraServiceImpl implements TanqueGlpPlantaEnvasadoraService{
	
	private static final Logger LOG = LoggerFactory.getLogger(TanqueGlpPlantaEnvasadoraServiceImpl.class);
	
	@Inject
	private CrudService crudService;

	@Override
	@Transactional(readOnly = true)
	public List<TanqueGlpPlantaEnvasadoraDTO> listarTanques(TanqueGlpPlantaEnvasadoraDTO criteria) {
		List<TanqueGlpPlantaEnvasadoraDTO> result = new ArrayList<TanqueGlpPlantaEnvasadoraDTO>();
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("idUnidadSupervisada", criteria.getIdUnidadSupervisada());
		parametros.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		List<PghTanqueGlpPlantaEnvasadora> domains = crudService.findByNamedQuery("PghTanqueGlpPlantaEnvasadora.findByUnidadSupervisada", parametros);
		for( PghTanqueGlpPlantaEnvasadora domain: domains ){
			TanqueGlpPlantaEnvasadoraDTO dto = TanqueGlpPlantaEnvasadoraBuilder.getDtoTanqueGlpPlantaEnvasadora(domain);
			dto.setMesFabricacion(getDescripcionMaestroColumna(domain.getIdMesFabricacion()));
			dto.setEstadoTanque(getDescripcionMaestroColumna(domain.getIdEstadoTanque()));
			result.add(dto);
		}
		return result;
	}

	@Override
	@Transactional(readOnly = false)
	public void guardarTanque(TanqueGlpPlantaEnvasadoraDTO dto) {
		LOG.info("TanqueGlpPlantaEnvasadoraServiceImpl - guardarTanque - Inicio");
		
		PghTanqueGlpPlantaEnvasadora domain = TanqueGlpPlantaEnvasadoraBuilder.getDominioTanqueGlpPlantaEnvasadora(dto);
		boolean update = domain.getIdTanqueGlpPlantaEnv() != null;
		if( update ){
	        PghTanqueGlpPlantaEnvasadora pghTanqueGlp = TanqueGlpPlantaEnvasadoraBuilder.getDominioTanqueGlpPlantaEnvasadora(dto);
	        pghTanqueGlp.setEstadoRegistro(Constantes.CONSTANTE_ACTIVO);
	        crudService.update(pghTanqueGlp);
			
	        guardarTanqueTemporal(pghTanqueGlp, update);
		}else{
	        PghTanqueGlpPlantaEnvasadora pghTanqueGlp = TanqueGlpPlantaEnvasadoraBuilder.getDominioTanqueGlpPlantaEnvasadora(dto);
	        pghTanqueGlp.setEstadoRegistro(Constantes.CONSTANTE_ACTIVO);
	        pghTanqueGlp.setNumero(obtenerNuevoNumeroTanque(dto.getIdUnidadSupervisada()));
	        crudService.create(pghTanqueGlp);
	        
	        guardarTanqueTemporal(pghTanqueGlp, update);
		}
		
		LOG.info("TanqueGlpPlantaEnvasadoraServiceImpl - guardarTanque - Fin");
	}

    private void guardarTanqueTemporal(PghTanqueGlpPlantaEnvasadora pghTanqueGlp, boolean update) {
        LOG.info("TanqueGlpPlantaEnvasadoraServiceImpl - guardarTemporal - Inicio");

        if( !update ){
        PghTanqueGlpPlantaEnvasadoraTmp pghTanqueGlpTmp = TanqueGlpPlantaEnvasadoraBuilder.getDominioTanqueGlpPlantaEnvasadoraTmp(pghTanqueGlp);
        pghTanqueGlpTmp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghTanqueGlpPlantaEnvasadoraTmp.getNuevoItem"));
        pghTanqueGlpTmp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
        pghTanqueGlpTmp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
        pghTanqueGlpTmp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
        crudService.create(pghTanqueGlpTmp);
        }else{
    		List<PghTanqueGlpPlantaEnvasadoraTmp> temporales = obtenerUltimoTemporalByTanqueGlpPlantaEnv(pghTanqueGlp.getIdTanqueGlpPlantaEnv());
		if( !temporales.isEmpty() ){
    			PghTanqueGlpPlantaEnvasadoraTmp pghPlantaGlpTmp = TanqueGlpPlantaEnvasadoraBuilder.refreshPghPlantaEnvasadoraTemp(temporales.get(0), pghTanqueGlp);
    			pghPlantaGlpTmp.setUsuarioActualizacion(pghTanqueGlp.getUsuarioActualizacion());
    			pghPlantaGlpTmp.setFechaActualizacion(pghTanqueGlp.getFechaActualizacion());
    			pghPlantaGlpTmp.setIpActualizacion(pghTanqueGlp.getIpActualizacion());
    			crudService.update(pghPlantaGlpTmp);
		}else{
			PghTanqueGlpPlantaEnvasadoraTmp pghPlantaGlpTmp = TanqueGlpPlantaEnvasadoraBuilder.getDominioTanqueGlpPlantaEnvasadoraTmp(pghTanqueGlp);
	        pghPlantaGlpTmp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghTanqueGlpPlantaEnvasadoraTmp.getNuevoItem"));
	        pghPlantaGlpTmp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
	        pghPlantaGlpTmp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
	        pghPlantaGlpTmp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
	        crudService.create(pghPlantaGlpTmp);
		}
        }
		
        LOG.info("TanqueGlpPlantaEnvasadoraServiceImpl - guardarTemporal - Fin");
    }

	@Override
	@Transactional(readOnly = false)
	public void eliminarTanque(Long idTanqueGlp, UsuarioDTO usuarioDto) {
		PghTanqueGlpPlantaEnvasadora domain = crudService.find(idTanqueGlp, PghTanqueGlpPlantaEnvasadora.class);
		domain.setUsuarioActualizacion(usuarioDto.getCodigo());
		domain.setIpActualizacion(usuarioDto.getTerminal());
		domain.setFechaActualizacion(new Date());
		domain.setEstadoRegistro(Constantes.CONSTANTE_INACTIVO);
			crudService.update(domain);
        
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGlpPlantaEnvasadora", idTanqueGlp);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		
		List<PghTanqueEquipamiento> domains = crudService.findByNamedQuery("PghTanqueEquipamiento.findByTanqueGlpPlantaEnv", parameters);
		for( PghTanqueEquipamiento equipamientoDomain: domains){
			equipamientoDomain.setUsuarioActualizacion(usuarioDto.getCodigo());
			equipamientoDomain.setIpActualizacion(usuarioDto.getTerminal());
			equipamientoDomain.setFechaActualizacion(new Date());
			equipamientoDomain.setEstadoRegistro(Constantes.CONSTANTE_INACTIVO);
	        crudService.update(equipamientoDomain);
		}

		List<PghTanqueGlpPlantaEnvasadoraTmp> temporales = obtenerUltimoTemporalByTanqueGlpPlantaEnv(idTanqueGlp);
        if( !temporales.isEmpty() ){
        	PghTanqueGlpPlantaEnvasadoraTmp temporal = temporales.get(0);
			temporal.setEstadoRegistro(Constantes.CONSTANTE_INACTIVO);
			crudService.update(temporal);
		}
	}
	
	private List<PghTanqueGlpPlantaEnvasadoraTmp> obtenerUltimoTemporalByTanqueGlpPlantaEnv(Long idTanqueGlpPlantaEnv){
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGlpPlantaEnv", idTanqueGlpPlantaEnv);
		parameters.put("flagUltimaVersion", Constantes.FLAG_ULTIMA_VERSION);
		
		return crudService.findByNamedQuery("PghTanqueGlpPlantaEnvasadoraTmp.findUltimoByIdTanqueGlpPlantaEnv", parameters);
	}

	@Override
	@Transactional(readOnly = false)
	public void guardarEquipamiento(TanqueEquipamientoDTO equipamientoDTO) {
		LOG.info("TanqueGlpPlantaEnvasadoraServiceImpl - guardarEquipamiento - Inicio");
		
		PghTanqueEquipamiento equipamientoDomain = TanqueEquipamientoBuilder.getDominioTanqueEquipamiento(equipamientoDTO);
		boolean update = equipamientoDomain.getIdTanqueEquipamiento() != null;
		if( !update ){
			equipamientoDomain.setNumeroEquipamiento(obtenerNumeroEquipamientoByTanqueGlpPlantaEnv(equipamientoDTO.getIdTanqueGlpPlantaEnvasadora(), equipamientoDTO.getIdEquipamiento()));
		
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
			if ( TanqueGlpPlantaEnvConfigBusiness.hasCombinacion(maestroEquipamiento.getCodigo())) {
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
		
		LOG.info("TanqueGlpPlantaEnvasadoraServiceImpl - guardarEquipamiento - Fin");
		}
		
	private PghTanqueEquipamientoTmp guardarEquipamientoTemporal(PghTanqueEquipamiento equipamientoDomain, List<TanqueAccesorioDTO> accesoriosDTO, boolean update){
		PghTanqueEquipamientoTmp equipamientoDomainTemp = null;
		List<PghTanqueGlpPlantaEnvasadoraTmp> tanquesGlpPlantaEnvasadoraTmp = obtenerUltimoTemporalByTanqueGlpPlantaEnv(equipamientoDomain.getIdTanqueGlpPlantaEnvasadora());
		PghTanqueGlpPlantaEnvasadoraTmp tanqueGlpPlantaEnvasadoraTmp = tanquesGlpPlantaEnvasadoraTmp.get(0);
		
		if( !update ){
			equipamientoDomainTemp = TanqueEquipamientoBuilder.getDominioPghTanqueEquipamientoTmp(equipamientoDomain);
			equipamientoDomainTemp.setIdItem((Long) crudService.findByNamedQuerySingleResult("PghTanqueEquipamientoTmp.getNuevoItem"));
			equipamientoDomainTemp.setIdTanqueGlpPlantaEnvasadoraTemp(tanqueGlpPlantaEnvasadoraTmp.getIdItem());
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
    	        equipamientoDomainTemp.setIdTanqueGlpPlantaEnvasadoraTemp(tanqueGlpPlantaEnvasadoraTmp.getIdItem());
    	        equipamientoDomainTemp.setFlagFinalizado(Constantes.FLAG_REGISTRO_FINALIZADO.toString());
    	        equipamientoDomainTemp.setFlagUltimaVersion(Constantes.FLAG_ULTIMA_VERSION);
    	        equipamientoDomainTemp.setFlagSincronizado(Constantes.FLAG_SINCRONIZADO_SI); 
    	        crudService.create(equipamientoDomainTemp);
    		}
		}
		return equipamientoDomainTemp;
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
	@Transactional(readOnly = false)
	public void eliminarEquipamiento(Long id, UsuarioDTO usuarioDto) {
		PghTanqueEquipamiento domain = crudService.find(id, PghTanqueEquipamiento.class);
		domain.setUsuarioActualizacion(usuarioDto.getCodigo());
		domain.setIpActualizacion(usuarioDto.getTerminal());
		domain.setFechaActualizacion(new Date());
		domain.setEstadoRegistro(Constantes.CONSTANTE_INACTIVO);
        crudService.update(domain);
	}

	@Override
	@Transactional(readOnly = true)
	public TanqueGlpPlantaEnvasadoraDTO obtenerTanqueById(TanqueGlpPlantaEnvasadoraDTO dto) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("idTanqueGlpPlantaEnvasadora", dto.getIdTanqueGlpPlantaEnv());
		
		List<PghTanqueGlpPlantaEnvasadora> domains = crudService.findByNamedQuery("PghTanqueGlpPlantaEnvasadora.findById", parametros);
		if( isEmptyCollection(domains) ){
			throw new BusinessException("El Tanque de GLP no existe");
		}
		
		TanqueGlpPlantaEnvasadoraDTO result = TanqueGlpPlantaEnvasadoraBuilder.getDtoTanqueGlpPlantaEnvasadora(domains.get(0));
		result.setEstadoTanque(getDescripcionMaestroColumna(result.getIdEstadoTanque()));
		return result;
	}
	
	@Override
	@Transactional(readOnly = true)
	public Integer obtenerNuevoNumeroTanque(Long idUnidadSupervisada) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idUnidadSupervisada", idUnidadSupervisada);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		return (Integer) crudService.findByNamedQuerySingleResult("PghTanqueGlpPlantaEnvasadora.getNuevoNumero", parameters);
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
				if( !TanqueGlpPlantaEnvConfigBusiness.hasCombinacion(equipamiento.getCodigoEquipamiento()) ){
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
	
	private List<TanqueEquipamientoDTO> listarEquipamientosByTanque(Long idTanqueGlp){
		List<TanqueEquipamientoDTO> result = new ArrayList<TanqueEquipamientoDTO>();
		
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGlpPlantaEnvasadora", idTanqueGlp);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		
		List<PghTanqueEquipamiento> domains = crudService.findByNamedQuery("PghTanqueEquipamiento.findByTanqueGlpPlantaEnv", parameters);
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

//	@Override
//	public List<TanqueEquipamientoDTO> listarTipoEquipamientos(Long idTanqueGlp, Long idEquipamiento) {
//		Map<String, Object> parameters = new HashMap<String, Object>();
//		parameters.put("idTanqueGlpPlantaEnvasadora", idTanqueGlp);
//		parameters.put("idEquipamiento", idEquipamiento);
//		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
//		
//		List<TanqueEquipamientoDTO> result = new ArrayList<TanqueEquipamientoDTO>();
//		List<PghTanqueEquipamiento> domains = crudService.findByNamedQuery("PghTanqueEquipamiento.findByTanqueGlpPlantaEnvAndEquipamiento", parameters);
//		for( PghTanqueEquipamiento domain: domains){
//			TanqueEquipamientoDTO dto = TanqueGlpPlantaEnvasadoraBuilder.getDtoTanqueEquipamiento(domain);
//			dto.setEquipamiento(getDescripcionMaestroColumna(domain.getIdEquipamiento()));
//			result.add(dto);
//		}
//		return result;
//	}

	@Override
	public Integer obtenerNumeroEquipamientoByTanqueGlpPlantaEnv(Long idTanqueGlp, Long idEquipamiento) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("idTanqueGlpPlantaEnvasadora", idTanqueGlp);
		parameters.put("idEquipamiento", idEquipamiento);
		parameters.put("estadoRegistro", Constantes.ESTADO_ACTIVO);
		Integer numeroEquipamiento = (Integer) crudService.findByNamedQuerySingleResult("PghTanqueEquipamiento.getNumeroByTanqueGlpPlantaEnv", parameters);
		return numeroEquipamiento + 1;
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

	@Override
	@Transactional(readOnly = true)
	public DocumentoAdjuntoDTO obtenerDocumentoAdjuntoById(Long idDocumentoAdjunto) {
		PghDocumentoAdjunto domain = crudService.find(idDocumentoAdjunto, PghDocumentoAdjunto.class);
		DocumentoAdjuntoDTO result = DocumentoAdjuntoBuilder.getDto(domain);
		return result;
	}

}
