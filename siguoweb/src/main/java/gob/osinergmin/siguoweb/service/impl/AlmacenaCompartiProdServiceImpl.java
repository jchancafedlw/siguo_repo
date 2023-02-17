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

import gob.osinergmin.siguoweb.dao.AlmacenaCompartiProdDAO;
import gob.osinergmin.siguoweb.dto.AlmacenaCompartiProdDTO;
import gob.osinergmin.siguoweb.dto.filter.AlmacenaCompartiProdFilter;
import gob.osinergmin.siguoweb.service.AlmacenaCompartiProdService;

/**
 *
 * @author jpiro
 */
@Service("almacenacompartiprodService")
public class AlmacenaCompartiProdServiceImpl implements AlmacenaCompartiProdService{
    private static final Logger LOG = LoggerFactory.getLogger(AlmacenaCompartiProdServiceImpl.class);
    
    @Inject
    AlmacenaCompartiProdDAO almacenacompartiprodDAO;
    
    @Override
    @Transactional(readOnly = true)
    public List<AlmacenaCompartiProdDTO> listarAlmacenaCompartiProd(AlmacenaCompartiProdFilter filtro){
        LOG.info("AlmacenaCompartiProdServiceImpl - listarAlmacenaCompartiProd - Inicio"); 
        List<AlmacenaCompartiProdDTO> retorno=null;
        try{
            LOG.info("AlmacenaCompartiProdServiceImpl - listarAlmacenaCompartiProd - Fin"); 
            retorno = almacenacompartiprodDAO.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
        }catch(Exception ex){
            LOG.error("AlmacenaCompartiProdServiceImpl - listarAlmacenaCompartiProd - Ocurrio un error ",ex);
        }
        return retorno;
    }
    
}
