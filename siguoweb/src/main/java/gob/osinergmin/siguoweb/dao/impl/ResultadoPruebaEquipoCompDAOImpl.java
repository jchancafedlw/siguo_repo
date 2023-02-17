package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.domain.builder.ResultadoPruebaEquipoCompBuilder;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaEquipoCompDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaEquipoCompFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;


@Repository("ResultadoPruebaEquipoCompDAO")
@Transactional
public class ResultadoPruebaEquipoCompDAOImpl implements gob.osinergmin.siguoweb.dao.ResultadoPruebaEquipoCompDAO{
 private static final Logger LOG = LoggerFactory.getLogger(ResultadoPruebaEquipoCompDAOImpl.class);
	 
	@Inject
	private CrudDAO crud;

	@Override
	public List<ResultadoPruebaEquipoCompDTO> find(ResultadoPruebaEquipoCompFilter filtro) {
		LOG.info("ResultadoPruebaEquipoCompDAOImpl - find - Inicio");
		
		List<ResultadoPruebaEquipoCompDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = ResultadoPruebaEquipoCompBuilder.toListResultadoPruebaEquipoCompVDto(query.getResultList());

		LOG.info("ResultadoPruebaEquipoCompDAOImpl - find - Fin");
        return listado;
	}
	
	private Query getFindQuery(ResultadoPruebaEquipoCompFilter filtro) {
		LOG.info("ResultadoPruebaEquipoCompDAOImpl - getFindQuery - Inicio");
        
		Query query=null;
        
        try{
            if(filtro.getIdResultadoPruebaReprueba() !=null ){
            	LOG.info("IdResultadoPruebaReprueba:"+filtro.getIdResultadoPruebaReprueba());
            	query = crud.getEm().createNamedQuery("PghResultadoPruebaEquipoCompV.findByIdResultadoPRE");
            }

            if(filtro.getIdResultadoPruebaReprueba()!=null ){
            	LOG.info("IdResultadoPruebaReprueba:"+filtro.getIdResultadoPruebaReprueba());
                query.setParameter("idResultadoPruebaReprueba",filtro.getIdResultadoPruebaReprueba() );                	                    
            }
            LOG.info("ResultadoPruebaEquipoCompDAOImpl - getFindQuery - Fin");
            
        }catch(Exception e){
        	LOG.error("ResultadoPruebaEquipoCompDAOImpl - getFindQuery - Ocurrio un error ",e);
        }
        
        return query;
    } 

}
