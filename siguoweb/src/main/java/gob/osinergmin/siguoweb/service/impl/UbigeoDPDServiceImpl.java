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

import gob.osinergmin.siguoweb.dao.UbigeodpdDAO;
import gob.osinergmin.siguoweb.dto.UbigeodpdDTO;
import gob.osinergmin.siguoweb.dto.filter.UbigeoDPDFilter;
import gob.osinergmin.siguoweb.service.UbigeoDPDService;

/**
 *
 * @author jpiro
 */
@Service("ubigeodpdService")
public class UbigeoDPDServiceImpl implements UbigeoDPDService{
    private static final Logger LOG = LoggerFactory.getLogger(UbigeoDPDServiceImpl.class);
    
    @Inject
    UbigeodpdDAO ubigeodpdDAO;
    
    @Override
    @Transactional(readOnly = true)
    public List<UbigeodpdDTO> listarUbigeoDPD (UbigeoDPDFilter filtro){
        LOG.info("UbigeoDPDServiceImpl - listarUbigeoDPD - Inicio");
        List<UbigeodpdDTO> retorno=null;
        try{
            retorno = ubigeodpdDAO.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("UbigeoDPDServiceImpl - listarUbigeoDPD - Fin");
        }catch(Exception ex){
            LOG.error("UbigeoDPDServiceImpl - listarUbigeoDPD - Ocurrio un erorr ",ex);
        }
        return retorno;
    }
    
}
