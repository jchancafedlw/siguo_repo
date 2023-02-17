package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ResultadoPersonaNaturalDAO;
import gob.osinergmin.siguoweb.domain.builder.ResultadoPersonaNaturalBuilder;
import gob.osinergmin.siguoweb.dto.ResultadoPersonaNaturalDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPersonaNaturalFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.ResultadoPersonaNaturalException;

@Repository("ResultadoPersonaNaturalDAO")
@Transactional
public class ResultadoPersonaNaturalDAOImpl implements ResultadoPersonaNaturalDAO{
	 private static final Logger LOG = LoggerFactory.getLogger(ResultadoPersonaNaturalDAOImpl.class);
	 @Inject
	 private CrudDAO crud;
	 
	@Override
	public List<ResultadoPersonaNaturalDTO> find(ResultadoPersonaNaturalFilter filtro) throws ResultadoPersonaNaturalException {
		LOG.info("ResultadoPersonaNaturalDAOImpl - find - Inicio");
		List<ResultadoPersonaNaturalDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = ResultadoPersonaNaturalBuilder.toListPersonaNaturalDto(query.getResultList());
		LOG.info("ResultadoPersonaNaturalDAOImpl - find - Fin");
        return listado;
	}
	
	private Query getFindQuery(ResultadoPersonaNaturalFilter filtro) {
		LOG.info("ResultadoPersonaNaturalDAOImpl - getFindQuery - Inicio");
        Query query=null;
        try{
            if(filtro.getIdResultadoPersonaNatural() !=null){
            	LOG.error("Error Buscara por ID RPN: " + filtro.getIdResultadoPersonaNatural());
                query = crud.getEm().createNamedQuery("PghResultadoPersonaNaturalV.findById");
                
            }else if(filtro.getNumeroDocumento()!=null && !filtro.getNumeroDocumento().equals("")){
            	LOG.error("F: " + filtro.getNumeroDocumento());
            	query = crud.getEm().createNamedQuery("PghResultadoPersonaNaturalV.findByDocumento");
            }else{
            	LOG.error("Buscara por Filter: " +  filtro.getIdResultadoRevision() + " - " + filtro.getNumeroDocumento());
                query = crud.getEm().createNamedQuery("PghResultadoPersonaNaturalV.findByFilter");
            }
            
            if(filtro.getIdResultadoPersonaNatural()==null){
            	LOG.error("IDRPN: " + filtro.getIdResultadoRevision() + " - " + filtro.getNumeroDocumento());
            	
                if(filtro.getIdResultadoRevision()!=null && !(filtro.getIdResultadoRevision()+"").equals("") ){
                	LOG.error("Entro idRR" );
                    query.setParameter("idResultadoRevision",filtro.getIdResultadoRevision() );
                }
                
                if(filtro.getNumeroDocumento()!=null && !(filtro.getNumeroDocumento()).equals("") ){
                	LOG.error("Entro nroDoc" );
                    query.setParameter("numeroDocumento", "%" + filtro.getNumeroDocumento() +"%" );
                }else{
                    query.setParameter("numeroDocumento","%");
                }
                
            }else {
                query.setParameter("idResultadoPersonaNatural",filtro.getIdResultadoPersonaNatural());
            }
            //query.setParameter("idPersonal",filtro.getIdPersonal());
            LOG.info("ResultadoPersonaNaturalDAOImpl - getFindQuery - Fin");
        }catch(Exception e){
        	LOG.error("ResultadoPersonaNaturalDAOImpl - getFindQuery - Ocurrio un error ",e);
        }
        return query;
    }

}
