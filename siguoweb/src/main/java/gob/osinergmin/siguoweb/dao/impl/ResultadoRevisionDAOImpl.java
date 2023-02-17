package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ResultadoRevisionDAO;
import gob.osinergmin.siguoweb.domain.builder.ResultadoRevisionBuilder;
import gob.osinergmin.siguoweb.dto.ResultadoRevisionDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoRevisionFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;



@Repository("ResultadoRevisionDAO")
@Transactional
public class ResultadoRevisionDAOImpl implements ResultadoRevisionDAO{
	 private static final Logger LOG = LoggerFactory.getLogger(ResultadoRevisionDAOImpl.class);
	 
	 @Inject
	 private CrudDAO crud;


	@Override
	public List<ResultadoRevisionDTO> find(ResultadoRevisionFilter filtro) {
		LOG.info("ResultadoRevisionDAOImpl - find - Inicio");
       
		List<ResultadoRevisionDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = ResultadoRevisionBuilder.toListResultadoRevisionDto(query.getResultList());
        LOG.info("ResultadoRevisionDAOImpl - find - Fin");
        return listado;
	}
	
	private Query getFindQuery(ResultadoRevisionFilter filtro) {
		LOG.info("ResultadoRevisionDAOImpl - getFindQuery - Inicio");
        Query query=null;
        
        try{
            if(filtro.getIdResultadoRevision() !=null && !(filtro.getIdResultadoRevision()+"").equals("")){
            	LOG.info("1 and.."+filtro.getIdResultadoRevision());
            	query = crud.getEm().createNamedQuery("PghResultadoRevision.findByIdResultado");
                
            }

            if(filtro.getIdResultadoRevision()!=null && !(filtro.getIdResultadoRevision()+"").equals("") ){
            	LOG.info("2 and.."+filtro.getIdResultadoRevision());
                	query.setParameter("idResultadoRevision",filtro.getIdResultadoRevision() );
                	                    
              }
              LOG.info("ResultadoRevisionDAOImpl - getFindQuery - Fin");
            
        }catch(Exception e){
        	LOG.error("ResultadoRevisionDAOImpl - getFindQuery - Ocurrio un error ",e);
        }
        return query;
    }

}
