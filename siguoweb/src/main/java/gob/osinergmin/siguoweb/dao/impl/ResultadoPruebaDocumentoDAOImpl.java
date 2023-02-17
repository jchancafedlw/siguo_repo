package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.domain.builder.ResultadoPruebaDocumentoBuilder;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaDocumentoVDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaDocumentoFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;


@Repository("ResultadoPruebaDocumentoDAO")
@Transactional
public class ResultadoPruebaDocumentoDAOImpl implements gob.osinergmin.siguoweb.dao.ResultadoPruebaDocumentoDAO{
	private static final Logger LOG = LoggerFactory.getLogger(ResultadoPruebaDocumentoDAOImpl.class);

	@Inject
	private CrudDAO crud;


	@Override
	public List<ResultadoPruebaDocumentoVDTO> find(ResultadoPruebaDocumentoFilter filtro) {
		LOG.info("ResultadoPruebaDocumentoDAOImpl - find - Inicio");
		
		 List<ResultadoPruebaDocumentoVDTO> listado;
	        
	        Query query = getFindQuery(filtro);
	        listado = ResultadoPruebaDocumentoBuilder.toListResultadoPruebaDocumentoDto(query.getResultList());
		LOG.info("ResultadoPruebaDocumentoDAOImpl - find - Fin");
	        return listado;
	}
	
	private Query getFindQuery(ResultadoPruebaDocumentoFilter filtro) {
		LOG.info("ResultadoPruebaDocumentoDAOImpl - getFindQuery - Inicio");
        Query query=null;
        
        try{
            if(filtro.getDescripcionDocumento() !=null ){
            	
            	query = crud.getEm().createNamedQuery("PghResultadoPruebaDocumentoV.findByFilter");
                
            }else {
            	query = crud.getEm().createNamedQuery("PghResultadoPruebaDocumentoV.findByIdResultadoPruebaReprueba");
            }

            if(filtro.getDescripcionDocumento()==null ){
            	
                query.setParameter("idResultadoPruebaReprueba",filtro.getIdResultadoPruebaReprueba() );
                	                    
              }else {
            	  query.setParameter("descripcionDocumento",filtro.getDescripcionDocumento() );
            	  query.setParameter("idResultadoPruebaReprueba",filtro.getIdResultadoPruebaReprueba() );
              }
              LOG.info("ResultadoPruebaDocumentoDAOImpl - getFindQuery - Fin");
            
        }catch(Exception e){
        	LOG.error("ResultadoPruebaDocumentoDAOImpl - getFindQuery - Ocurrio un error ",e);
        }
        return query;
    }

	
}
