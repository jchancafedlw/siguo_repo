package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.UnidadSupervisadaDAO;
import gob.osinergmin.siguoweb.domain.builder.UnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.UnidadSupervisadaException;



@Repository("UnidadSupervisadaDAO")
@Transactional
public class UnidadSupervisadaDAOImpl implements UnidadSupervisadaDAO{
	private static final Logger LOG = LoggerFactory.getLogger(UnidadSupervisadaDAOImpl.class);
    @Inject
    private CrudDAO crud;
	@Override
	public List<UnidadSupervisadaDTO> find(UnidadSupervisadaFilter filtro) throws UnidadSupervisadaException {
		
        LOG.info("UnidadSupervisadaDAOImpl - find - Inicio");
        List<UnidadSupervisadaDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = UnidadSupervisadaBuilder.toListUnidadSupervisadaDto(query.getResultList());
         LOG.info("UnidadSupervisadaDAOImpl - find - Fin");
        return listado;
	}
	
	private Query getFindQuery(UnidadSupervisadaFilter filtro) {
         LOG.info("UnidadSupervisadaDAOImpl - getFindQuery - Fin");
        Query query=null;
        try{
        	if(filtro.getIdUnidadSupervisada()!=null){
        			query = crud.getEm().createNamedQuery("Mdi_Unidad_Supervisada.findById");
        	} else {	
	            if(filtro.getCodigoOsinergmin()!=null){
	            	query = crud.getEm().createNamedQuery("Mdi_Unidad_Supervisada.findByCodigoOsinergmin");
	            }
        	}
        	
        	if(filtro.getIdUnidadSupervisada()==null){
	            if(filtro.getCodigoOsinergmin()!=null){
	                query.setParameter("codigoOsinergmin",filtro.getCodigoOsinergmin());
	            }else {
	            	query.setParameter("codigoOsinergmin","");
	            }
        	}else {
        		query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());
        	}
             LOG.info("UnidadSupervisadaDAOImpl - getFindQuery - Fin");
        }catch(Exception e){
             LOG.error("UnidadSupervisadaDAOImpl - getFindQuery - Ocurrio un error ",e);
            
        }
        return query;
    }

}
