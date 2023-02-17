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

import gob.osinergmin.siguoweb.dao.PersonaJuridicaDAO;
import gob.osinergmin.siguoweb.dto.PersonaJuridicaDTO;
import gob.osinergmin.siguoweb.dto.filter.PersonaJuridicaFilter;
import gob.osinergmin.siguoweb.service.PersonaJuridicaService;

/**
 *
 * @author jpiro
 */
@Service("personajuridicaService")
public class PersonaJuridicaServiceImpl implements PersonaJuridicaService{
    private static final Logger LOG = LoggerFactory.getLogger(PersonaJuridicaServiceImpl.class);
    
    @Inject
    PersonaJuridicaDAO personajuridicaDAO;
    
    @Override
    @Transactional(readOnly = true)
    public List<PersonaJuridicaDTO> listarPersonaJuridica (PersonaJuridicaFilter filtro){
    	LOG.info("PersonaJuridicaServiceImpl - listarPersonaJuridica - Inicio");
        List<PersonaJuridicaDTO> retorno=null;
        try{
            retorno = personajuridicaDAO.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("PersonaJuridicaServiceImpl - listarPersonaJuridica - Fin");
        }catch(Exception ex){
            LOG.error("PersonaJuridicaServiceImpl - listarPersonaJuridica - Ocurrio un error ",ex);
        }
        return retorno;
    }
    
}
