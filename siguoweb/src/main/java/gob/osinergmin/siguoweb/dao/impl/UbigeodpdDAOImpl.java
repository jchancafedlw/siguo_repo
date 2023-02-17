/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dao.impl;


import java.util.List;
import javax.inject.Inject;
import javax.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.UbigeodpdDAO;
import gob.osinergmin.siguoweb.domain.builder.UbigeoDPDBuilder;
import gob.osinergmin.siguoweb.dto.UbigeodpdDTO;
import gob.osinergmin.siguoweb.dto.filter.UbigeoDPDFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.UbigeoDPDException;

/**
 *
 * @author jpiro
 */
@Service("ubigeodpdDAO")
public class UbigeodpdDAOImpl implements UbigeodpdDAO {
    private static final Logger LOG = LoggerFactory.getLogger(UbigeodpdDAOImpl.class);
    @Inject
    private CrudDAO crud;
    
    @Override
    public List<UbigeodpdDTO> find(UbigeoDPDFilter filtro) throws UbigeoDPDException {
        LOG.info("UbigeodpdDAOImpl - find - Inicio");
        List<UbigeodpdDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = UbigeoDPDBuilder.toListUbigeoDPDDto(query.getResultList());
        LOG.info("UbigeodpdDAOImpl - find - Fin");
        LOG.info("UbigeodpdDAOImpl - find - Fin");
        return listado;
    }
    
    private Query getFindQuery(UbigeoDPDFilter filtro) {
        LOG.info("UbigeodpdDAOImpl - find - Fin");
        Query query=null;
        try{
            
            //------
        	
            if(filtro.getIdDepartamento()==null){
                query = crud.getEm().createNamedQuery("MdiUbigeoDPD.findByFilterDPTO");
            }
            
            if(filtro.getIdProvincia()==null){
                query = crud.getEm().createNamedQuery("MdiUbigeoDPD.findByFilterPROV");
            }
            
            if(filtro.getIdDistrito()==null){
                query = crud.getEm().createNamedQuery("MdiUbigeoDPD.findByFilterDIST");
            }
            
            //--------
            
            if(filtro.getIdDepartamento()==null){
            	
                if(filtro.getIdProvincia()!=null){
                    query.setParameter("idProvincia","%"+filtro.getIdProvincia()+"%");
                }else{
                    query.setParameter("idProvincia","%");
                }
                if(filtro.getIdDistrito()!=null){
                    query.setParameter("idDistrito","%"+filtro.getIdDistrito()+"%");
                }else{
                    query.setParameter("idDistrito","%");
                }
            }
            
            if(filtro.getIdProvincia()==null){
            	
            	if(filtro.getIdDepartamento()!=null){
                    query.setParameter("idDepartamento","%"+filtro.getIdDepartamento()+"%");
                }else{
                    query.setParameter("idDepartamento","%");
                }
            	
            	if(filtro.getIdDistrito()!=null){
                    query.setParameter("idDistrito","%"+filtro.getIdDistrito()+"%");
                }else{
                    query.setParameter("idDistrito","%");
                }
            }
            
            if(filtro.getIdDistrito()==null) {
            	
	            if(filtro.getIdDepartamento()!=null){
	                query.setParameter("idDepartamento","%"+filtro.getIdDepartamento()+"%");
	            }else{
	                query.setParameter("idDepartamento","%");
	            }
	        	
	        	if(filtro.getIdProvincia()!=null){
	                query.setParameter("idProvincia","%"+filtro.getIdProvincia()+"%");
	            }else{
	                query.setParameter("idProvincia","%");
	            }
	        	
            }
            
            //query.setParameter("idPersonal",filtro.getIdPersonal());
            LOG.info("UbigeodpdDAOImpl - find - Fin");
        }catch(Exception e){
            LOG.error("UbigeodpdDAOImpl - find - Ocurrio un error ",e);
        }
        return query;
    }
}
