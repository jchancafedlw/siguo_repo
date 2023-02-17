/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.PersonaJuridicaDAO;
import gob.osinergmin.siguoweb.domain.builder.PersonaJuridicaBuilder;
import gob.osinergmin.siguoweb.dto.PersonaJuridicaDTO;
import gob.osinergmin.siguoweb.dto.filter.PersonaJuridicaFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.PersonaJuridicaException;

/**
 *
 */
//@Service("personajuridicaDAO")
@Repository("PersonaJuridicaDAO")
@Transactional
public class PersonaJuridicaDAOImpl implements PersonaJuridicaDAO {
    private static final Logger LOG = LoggerFactory.getLogger(PersonaJuridicaDAOImpl.class);
    @Inject
    private CrudDAO crud;
    
    @Override
    public List<PersonaJuridicaDTO> find(PersonaJuridicaFilter filtro) throws PersonaJuridicaException {
        
        LOG.info("PersonaJuridicaDAOImpl - find - Inicio");
        List<PersonaJuridicaDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = PersonaJuridicaBuilder.toListPersonaJuridicaDto(query.getResultList());
		LOG.info("PersonaJuridicaDAOImpl - find - Fin");
        return listado;
    }
    
    private Query getFindQuery(PersonaJuridicaFilter filtro) {
    	LOG.info("PersonaJuridicaDAOImpl - getFindQuery - Inicio");
        Query query=null;
        try{
            if(filtro.getIdPersonaJuridica()!=null){
                query = crud.getEm().createNamedQuery("MdiPersonaJuridica.findByIdPersonaJ");
            }else{
                query = crud.getEm().createNamedQuery("MdiPersonaJuridica.findByFilter");
            }
            
            if(filtro.getIdPersonaJuridica()==null){
                if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
                    query.setParameter("ruc",filtro.getRuc().toUpperCase());
                }else{
                    query.setParameter("ruc","%");
                }
            }else{
                query.setParameter("idPersonaJuridica",filtro.getIdPersonaJuridica());
            }
            //query.setParameter("idPersonal",filtro.getIdPersonal());
            LOG.info("PersonaJuridicaDAOImpl - getFindQuery - Fin");
        }catch(Exception e){
            LOG.error("PersonaJuridicaDAOImpl - getFindQuery - Ocurrio un error "+e.getMessage());
        }
        return query;
    }
    
}
