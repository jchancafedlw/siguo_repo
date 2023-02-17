package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ResultadoPruebaRepruebaDAO;
import gob.osinergmin.siguoweb.domain.builder.ResultadoPruebaRepruebaBuilder;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;


@Repository("ResultadoPruebaRepruebaDAO")
@Transactional
public class ResultadoPruebaRepruebaDAOImpl implements ResultadoPruebaRepruebaDAO{
	 private static final Logger LOG = LoggerFactory.getLogger(ResultadoPruebaRepruebaDAOImpl.class);

	@Inject
	private CrudDAO crud;

	
	@Override
	public List<ResultadoPruebaRepruebaDTO> find(ResultadoPruebaRepruebaFilter filtro) {
		LOG.info("ResultadoPruebaRepruebaDAOImpl - find - Inicio");
		
        List<ResultadoPruebaRepruebaDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = ResultadoPruebaRepruebaBuilder.toListResultadoPruebaRepruebaDto(query.getResultList());

		LOG.info("ResultadoPruebaRepruebaDAOImpl - find - Fin");
        return listado;
	}
	
	private Query getFindQuery(ResultadoPruebaRepruebaFilter filtro) {
		LOG.info("ResultadoPruebaRepruebaDAOImpl - getFindQuery - Inicio");
        Query query=null;
        
        try{
            if(filtro.getIdResultadoPruebaReprueba() !=null ){
            	
            	LOG.info("IdResultadoPruebaReprueba: "+filtro.getIdResultadoPruebaReprueba());
            	query = crud.getEm().createNamedQuery("PghResultadoPruebaReprueba.findByIdPruebaReprueba");                
            }

            if(filtro.getIdResultadoPruebaReprueba()!=null ){
            	
            	LOG.info("IdResultadoPruebaReprueba: "+filtro.getIdResultadoPruebaReprueba());
                query.setParameter("idResultadoPruebaReprueba",filtro.getIdResultadoPruebaReprueba() );               	                    
            }
            
            LOG.info("ResultadoPruebaRepruebaDAOImpl - getFindQuery - Fin");
        }catch(Exception e){
        	LOG.error("ResultadoPruebaRepruebaDAOImpl - getFindQuery - Ocurrio un error ",e);
        }
        return query;
    }

}
