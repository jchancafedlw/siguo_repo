package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.PersAutPorTipoPruebaDAO;
import gob.osinergmin.siguoweb.domain.builder.PersAutPorTipoPruebaBuilder;
import gob.osinergmin.siguoweb.dto.PersAutPorTipoPruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.PersAutPorTipoPruebaFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.PersAutPorTipoPruebaException;

@Repository("PersAutPorTipoPruebaDAO")
@Transactional
public class PersAutPorTipoPruebaDAOImpl implements PersAutPorTipoPruebaDAO{
	private static final Logger LOG = LoggerFactory.getLogger(PersAutPorTipoPruebaDAOImpl.class);
    @Inject
    private CrudDAO crud;
	
    @Override
	public List<PersAutPorTipoPruebaDTO> find(PersAutPorTipoPruebaFilter filtro) throws PersAutPorTipoPruebaException {
		LOG.info("PersAutPorTipoPruebaDAOImpl - find - Inicio");
        List<PersAutPorTipoPruebaDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = PersAutPorTipoPruebaBuilder.toListersAutPorTipoPruebaDto(query.getResultList());
        LOG.info("PersAutPorTipoPruebaDAOImpl - find - Fin");
        return listado;
	}
    
    private Query getFindQuery(PersAutPorTipoPruebaFilter filtro) {
        LOG.info("PersAutPorTipoPruebaDAOImpl - getFindQuery - Inicio");
        Query query=null;
        try{
        	if(filtro.getIdEmpresaAcreditada()!=null){
        			query = crud.getEm().createNamedQuery("PersonalAutorizadoPorTipoPruebaV.findIdEmpAcreditada");
        	} 
        	
        	if(filtro.getIdEmpresaAcreditada()!=null){

        		query.setParameter("idEmpresaAcreditada",filtro.getIdEmpresaAcreditada());
        		query.setParameter("tipoPrueba",filtro.getTipoPrueba());
        		
        		if(filtro.getFlagSedePersonalAutoriazado()!=null && !filtro.getFlagSedePersonalAutoriazado().equals("")){
                    query.setParameter("flagSedePersonalAutoriazado",filtro.getFlagSedePersonalAutoriazado().toUpperCase());
                }else{
                    query.setParameter("flagSedePersonalAutoriazado","%");
                }
        	}
        	
            LOG.info("PersAutPorTipoPruebaDAOImpl - getFindQuery - Fin");
        }catch(Exception e){
        	
            LOG.error("PersAutPorTipoPruebaDAOImpl - getFindQuery - Ocurrio un error "+e.getMessage());
            
        }
        return query;
    }
}
