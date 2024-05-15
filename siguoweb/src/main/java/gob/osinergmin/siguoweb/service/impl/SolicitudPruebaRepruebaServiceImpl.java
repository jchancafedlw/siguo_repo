/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service.impl;

 

import static gob.osinergmin.siguoweb.util.UtilComunes.isEmptyCollection;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.SolicitudPruebaRepruebaDAO;
import gob.osinergmin.siguoweb.domain.PghResultadoPruebaReprueba;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpPlantaEnvasadora;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpPlantaEnvasadoraBuilder;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpPlantaEnvasadoraDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.dto.filter.SolicitudPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.exception.BusinessException;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.SolicitudPruebaRepruebaService;
import gob.osinergmin.siguoweb.service.exception.SolicitudPruebaRepruebaException;

/**
 *
 * @author jpiro
 */
@Service("solicitudpruebarepruebaService")
public class SolicitudPruebaRepruebaServiceImpl implements SolicitudPruebaRepruebaService{
    private static final Logger LOG = LoggerFactory.getLogger(SolicitudPruebaRepruebaServiceImpl.class);
    
    @Inject
    SolicitudPruebaRepruebaDAO solicitudpruebarepruebaDAO;
    
	@Inject
	private CrudService crudService;
    
    @Override
    @Transactional(readOnly = true)
    public List<SolicitudPruebaRepruebaDTO> listarSolicitudPruebaReprueba(SolicitudPruebaRepruebaFilter filtro){
        
        LOG.info("SolicitudPruebaRepruebaServiceImpl - listarSolicitudPruebaReprueba - Inicio");
        List<SolicitudPruebaRepruebaDTO> retorno=null;
        try{
            retorno = solicitudpruebarepruebaDAO.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("SolicitudPruebaRepruebaServiceImpl - listarSolicitudPruebaReprueba - Fin");
        }catch(Exception ex){
            LOG.error("SolicitudPruebaRepruebaServiceImpl - listarSolicitudPruebaReprueba - Ocurrio un error ",ex);
        }
        return retorno;
    }
    
    //AFC
    @Override
    @Transactional(readOnly = true)
    public List<SolicitudPruebaRepruebaDTO> listarSolicitudPruebaRepruebaParaTanqueGLP2(SolicitudPruebaRepruebaFilter filtro) {
        
        LOG.info("SolicitudPruebaRepruebaServiceImpl - listarSolicitudPruebaRepruebaParaTanqueGLP - Inicio");
        LOG.info("IdUnidadSupervisadaGLP"+filtro.getIdUnidadSupervisadaGLP());

        List<SolicitudPruebaRepruebaDTO> retorno=null;
        try{
            retorno = solicitudpruebarepruebaDAO.findTanqueGLP2(filtro);
            
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("SolicitudPruebaRepruebaServiceImpl - listarSolicitudPruebaRepruebaParaTanqueGLP - Fin");
        }catch(Exception ex){
            LOG.error("SolicitudPruebaRepruebaServiceImpl - listarSolicitudPruebaRepruebaParaTanqueGLP - Ocurrio un error ",ex);
        }
        return retorno;
    }
    

	@Override
	public List<ResultadoPruebaRepruebaDTO> obtenerPruebaRepruebaParaTanqueGLPById(ResultadoPruebaRepruebaDTO dto) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("idResultadoPruebaReprueba", dto.getIdResultadoPruebaReprueba());
		
        List<ResultadoPruebaRepruebaDTO> retorno=null;

		try {
			
			retorno = solicitudpruebarepruebaDAO.findByIDResultadoPrueba(dto.getIdResultadoPruebaReprueba());		
			
		} catch (SolicitudPruebaRepruebaException e) {
			
			throw new BusinessException("El Tanque de GLP no existe");
		}
		
		return retorno;
	}
	//AFC 

	@Override
	public List<SolicitudPruebaRepruebaDTO> obtenerSolicitudRepruebaParaTanqueGLPById(long idsolicitud) {
		
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("IdSolicitudPruebaReprueba", idsolicitud);
		
        List<SolicitudPruebaRepruebaDTO> retorno=null;

		try {
			
			retorno = solicitudpruebarepruebaDAO.findByIDSolicitudOPrueba(idsolicitud);		
			
		} catch (SolicitudPruebaRepruebaException e) {
			
			throw new BusinessException("El Tanque de GLP no existe");
		}
		
		return retorno;
	}

	@Override
	public List<SolicitudPruebaRepruebaDTO> listarResultadoPruebaReprueba(SolicitudPruebaRepruebaFilter filtro) {
		LOG.info("SolicitudPruebaRepruebaServiceImpl - listarResultadoPruebaReprueba - Inicio");
        List<SolicitudPruebaRepruebaDTO> retorno=null;
        try{
            retorno = solicitudpruebarepruebaDAO.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("SolicitudPruebaRepruebaServiceImpl - listarResultadoPruebaReprueba - Fin");
        }catch(Exception ex){
            LOG.error("SolicitudPruebaRepruebaServiceImpl - listarResultadoPruebaReprueba - Ocurrio un error ",ex);
        }
        return retorno;
	}

	@Override
	public List<SolicitudPruebaRepruebaDTO> obtenerSolicitudRepruebaParaTanqueGLPById2(long idsolicitud) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("IdSolicitudPruebaReprueba", idsolicitud);
		
        List<SolicitudPruebaRepruebaDTO> retorno=null;

		try {
			
			retorno = solicitudpruebarepruebaDAO.findByIDSolicitudOPruebaGLP(idsolicitud);		
			
		} catch (SolicitudPruebaRepruebaException e) {
			
			throw new BusinessException("El Tanque de GLP no existe");
		}
		
		return retorno;
	}

	@Override
	public List<SolicitudPruebaRepruebaDTO> listarSolicitudPruebaRepruebaUT(SolicitudPruebaRepruebaFilter filtro) {
		LOG.info("SolicitudPruebaRepruebaServiceImpl - listarSolicitudPruebaReprueba - Inicio");
        List<SolicitudPruebaRepruebaDTO> retorno=null;
        try{
            retorno = solicitudpruebarepruebaDAO.findUT(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("SolicitudPruebaRepruebaServiceImpl - listarSolicitudPruebaReprueba - Fin");
        }catch(Exception ex){
            LOG.error("SolicitudPruebaRepruebaServiceImpl - listarSolicitudPruebaReprueba - Ocurrio un error ",ex);
        }
        return retorno;
	}

	
}
