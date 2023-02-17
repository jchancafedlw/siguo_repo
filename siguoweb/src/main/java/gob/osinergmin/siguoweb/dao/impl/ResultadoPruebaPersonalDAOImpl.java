package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ResultadoPruebaPersonalDAO;
import gob.osinergmin.siguoweb.domain.builder.ResultadoPruebaPersonalBuilder;
import gob.osinergmin.siguoweb.domain.builder.ResultadoPruebaPersonalVBuilder;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaPersonalDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaPersonalFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;



@Repository("ResultadoPruebaPersonalDAO")
@Transactional
public class ResultadoPruebaPersonalDAOImpl implements ResultadoPruebaPersonalDAO{
	 private static final Logger LOG = LoggerFactory.getLogger(ResultadoPruebaPersonalDAOImpl.class);

	@Inject
	private CrudDAO crud;
	
	@Override
	public List<ResultadoPruebaPersonalDTO> find2(ResultadoPruebaPersonalFilter filtro) {
		LOG.info("ResultadoPruebaPersonalDAOImpl - find2 - Inicio");
		
		List<ResultadoPruebaPersonalDTO> listado;
        
        Query query = getFindQuery2(filtro);
        listado = ResultadoPruebaPersonalVBuilder.toListResultadoPruebaPersonalVDto(query.getResultList());

	LOG.info("ResultadoPruebaPersonalDAOImpl - find2 - Fin");
        return listado;
	}
	
	private Query getFindQuery2(ResultadoPruebaPersonalFilter filtro) {
		LOG.info("ResultadoPruebaPersonalDAOImpl - getFindQuery2 - Inicio");
        
		Query query=null;
        
        try{
            if(filtro.getIdResultadoPruebaReprueba() !=null ){
            	LOG.info("IdResultadoPruebaReprueba:"+filtro.getIdResultadoPruebaReprueba());
            	query = crud.getEm().createNamedQuery("PghResultadoPruebaPersonalV.findByIdResultadoPRP");
            }

            if(filtro.getIdResultadoPruebaReprueba()!=null ){
            	LOG.info("IdResultadoPruebaReprueba:"+filtro.getIdResultadoPruebaReprueba());
                query.setParameter("idResultadoPruebaReprueba",filtro.getIdResultadoPruebaReprueba() );                	                    
            }
      
      		LOG.info("ResultadoPruebaPersonalDAOImpl - getFindQuery2 - Fin");      
        }catch(Exception e){
        	LOG.error("ResultadoPruebaPersonalDAOImpl - getFindQuery2 - Ocurrio un error ",e);
        }
        
        return query;
    }
	
	@Override
	public List<ResultadoPruebaPersonalDTO> find(ResultadoPruebaPersonalFilter filtro) {
		LOG.info("ResultadoPruebaPersonalDAOImpl - find - Inicio");
		
		List<ResultadoPruebaPersonalDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = ResultadoPruebaPersonalBuilder.toListResultadoPruebaPersonalDto(query.getResultList());

		LOG.info("ResultadoPruebaPersonalDAOImpl - find - Fin");
        return listado;
	}
	
	private Query getFindQuery(ResultadoPruebaPersonalFilter filtro) {
		LOG.info("ResultadoPruebaPersonalDAOImpl - getFindQuery - Inicio");
        
		Query query=null;
        
        try{
            if(filtro.getIdResultadoPruebaReprueba() !=null ){
            	LOG.info("IdResultadoPruebaReprueba:"+filtro.getIdResultadoPruebaReprueba());
            	query = crud.getEm().createNamedQuery("PghResultadoPruebaPersonal.findByIdResultadoPruebaReprueba");
            }

            if(filtro.getIdResultadoPruebaReprueba()!=null ){
            	LOG.info("IdResultadoPruebaReprueba:"+filtro.getIdResultadoPruebaReprueba());
                query.setParameter("idResultadoPruebaReprueba",filtro.getIdResultadoPruebaReprueba() );                	                    
            }
            LOG.info("ResultadoPruebaPersonalDAOImpl - getFindQuery - Fin");
            
        }catch(Exception e){
        	LOG.error("ResultadoPruebaPersonalDAOImpl - getFindQuery - Ocurrio un error ",e);
        }
        
        return query;
    }
	
}
