package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.UnidadSupervisadaVDAO;
import gob.osinergmin.siguoweb.domain.builder.UnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaVDTO;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.UnidadSupervisadaException;


@Repository("UnidadSupervisadaVDAO")
@Transactional
public class UnidadSupervisadaVDAOImpl implements UnidadSupervisadaVDAO{
	private static final Logger LOG = LoggerFactory.getLogger(UnidadSupervisadaVDAOImpl.class);
    @Inject
    private CrudDAO crud;
    
	@Override
	public List<UnidadSupervisadaVDTO> find(UnidadSupervisadaFilter filtro) throws UnidadSupervisadaException {
		LOG.info("UnidadSupervisadaVDAOImpl - find - Inicio");
        List<UnidadSupervisadaVDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = UnidadSupervisadaBuilder.toListUnidadSupervisadaVDto(query.getResultList());
        LOG.info("UnidadSupervisadaVDAOImpl - find - Fin");
        return listado;
	}
	
	private Query getFindQuery(UnidadSupervisadaFilter filtro) {
        LOG.info("UnidadSupervisadaVDAOImpl - getFindQuery - Fin");
        Query query=null;
        try{
        	if(filtro.getIdUnidadSupervisada()!=null){
        			query = crud.getEm().createNamedQuery("MdiUnidadSupervisadaV.findAll");
        	} 
        	
        	if(filtro.getIdUnidadSupervisada()!=null){

        		query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());
        	}
        	
            LOG.info("UnidadSupervisadaVDAOImpl - getFindQuery - Fin");
        }catch(Exception e){
            LOG.error("UnidadSupervisadaVDAOImpl - getFindQuery - Ocurrio un error ",e);
            
        }
        return query;
    }

}
