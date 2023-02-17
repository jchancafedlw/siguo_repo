/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service.impl;

 

import java.util.List;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.SolicitudPruebaRepruebaDAO;
import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.SolicitudPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.service.SolicitudPruebaRepruebaService;

/**
 *
 * @author jpiro
 */
@Service("solicitudpruebarepruebaService")
public class SolicitudPruebaRepruebaServiceImpl implements SolicitudPruebaRepruebaService{
    private static final Logger LOG = LoggerFactory.getLogger(SolicitudPruebaRepruebaServiceImpl.class);
    
    @Inject
    SolicitudPruebaRepruebaDAO solicitudpruebarepruebaDAO;
    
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
    }}
