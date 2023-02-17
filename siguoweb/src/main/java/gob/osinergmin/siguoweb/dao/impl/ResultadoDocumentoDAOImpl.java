package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ResultadoDocumentoDAO;
import gob.osinergmin.siguoweb.domain.builder.ResultadoDocumentoBuilder;
import gob.osinergmin.siguoweb.dto.ResultadoDocumentoDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoDocumentoFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.ResultadoDocumentoException;


@Repository("ResultadoDocumentoDAO")
@Transactional
public class ResultadoDocumentoDAOImpl implements ResultadoDocumentoDAO{
	private static final Logger LOG = LoggerFactory.getLogger(ResultadoDocumentoDAOImpl.class);
	 @Inject
	 private CrudDAO crud;
	 
	@Override
	public List<ResultadoDocumentoDTO> find(ResultadoDocumentoFilter filtro) throws ResultadoDocumentoException {
	LOG.info("ResultadoDocumentoDAOImpl - find - Inicio");
	   List<ResultadoDocumentoDTO> listado;
       
       Query query = getFindQuery(filtro);
       listado = ResultadoDocumentoBuilder.toListDocumentoDto(query.getResultList());
       LOG.info("ResultadoDocumentoDAOImpl - find - Fin");

       return listado;
	}
	
	private Query getFindQuery(ResultadoDocumentoFilter filtro) {
		LOG.info("ResultadoDocumentoDAOImpl - getFindQuery - Inicio");
        Query query=null;
        try{
            if(filtro.getIdResultadoDocumento() !=null){
            	LOG.error("Error Buscara por ID RD: " + filtro.getIdResultadoDocumento());
                query = crud.getEm().createNamedQuery("PghResultadoDocumentoV.findById");
            }else if(filtro.getIdResultadoRevision() !=0){
            	LOG.error("Buscara por Filter: " +  filtro.getIdResultadoRevision() );
                query = crud.getEm().createNamedQuery("PghResultadoDocumentoV.findByFilter");
            }
            
            if(filtro.getIdResultadoRevision()!=null){
            	//LOG.error("IDRPN null: " + filtro.getIdResultadoRevision() + " - " + filtro.getIdResultadoDocumento());            	
                if(filtro.getIdResultadoRevision()!=null && !(filtro.getIdResultadoRevision()+"").equals("") ){
                	LOG.error("Entro idRR" );
                    query.setParameter("idResultadoRevision", filtro.getIdResultadoRevision());
                }
                
            }else if(filtro.getIdResultadoDocumento()!=null){
                query.setParameter("idResultadoDocumento",filtro.getIdResultadoDocumento());
            }
            LOG.info("ResultadoDocumentoDAOImpl - getFindQuery - Fin");
            //query.setParameter("idPersonal",filtro.getIdPersonal());
        }catch(Exception e){
        	LOG.error("ResultadoDocumentoDAOImpl - getFindQuery - Ocurrio un error ",e);
        }
        return query;
    }


}
