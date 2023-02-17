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
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.AlmacenaCompartiProdDAO;
import gob.osinergmin.siguoweb.domain.builder.AlmacenaCompartiProdBuilder;
import gob.osinergmin.siguoweb.dto.AlmacenaCompartiProdDTO;
import gob.osinergmin.siguoweb.dto.filter.AlmacenaCompartiProdFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.AlmacenaCompartiProdException;

/**
 *
 * @author jpiro
 */
//@Service("empacredDAO")
@Repository("AlmacenaCompartiProdDAO")
@Transactional
public class AlmacenaCompartiProdDAOImpl implements AlmacenaCompartiProdDAO {
    private static final Logger LOG = LoggerFactory.getLogger(AlmacenaCompartiProdDAOImpl.class);
    @Inject
    private CrudDAO crud;
    
    @Override
    public List<AlmacenaCompartiProdDTO> find(AlmacenaCompartiProdFilter filtro) throws AlmacenaCompartiProdException {
        LOG.info("AlertaAgenteServiceImpl - find - Inicio");
        List<AlmacenaCompartiProdDTO> listado;
        
        Query query = getFindQuery(filtro);
        
        LOG.info(query.toString());
        
        listado = AlmacenaCompartiProdBuilder.toListAlmacenaCompartiProdDto(query.getResultList());
        LOG.info("AlertaAgenteServiceImpl - find - Fin");
        return listado;
    }
    
    //UITLIZADO CON FIND
    private Query getFindQuery(AlmacenaCompartiProdFilter filtro) {
        LOG.info("AlertaAgenteServiceImpl - getFindQuery - Inicio");
        Query query=null;
        try{
            if(filtro.getFechaProxPruebaCompart()!=null){
            	
            	query = crud.getEm().createNamedQuery("PghAlmacenaCompartiProdV.findByFechaProxPrueba");
            	
            }else{
            	if(filtro.getIdCompartimiento()!=null){
                	
                	query = crud.getEm().createNamedQuery("PghAlmacenaCompartiProdV.findByACPFilter");
                	
                }else{
                	
                	if(filtro.getIdAlmacenamiento()!=null){
                    	
                    	query = crud.getEm().createNamedQuery("PghAlmacenaCompartiProdV.findByIdAlmacenamiento");
                    	
                    }else{
                    	
                    	query = crud.getEm().createNamedQuery("PghAlmacenaCompartiProdV.findByAlmComPro");
                    	
                    }
                	
                }
            	
            }
                    	   
           if(filtro.getFechaProxPruebaCompart()==null){
        	   
        	   if(filtro.getIdCompartimiento()==null){
            	   
            	   if(filtro.getIdAlmacenamiento()==null){
            		   
            		   if(filtro.getIdUnidSupervTanque()!=null){
                    	   
                		   query.setParameter("idUnidSupervTanque",filtro.getIdUnidSupervTanque());
                		   
                    	}
            		   
            	   } else {
                      	
            		   query.setParameter("idAlmacenamiento",filtro.getIdAlmacenamiento());
                   
                   }
            	   
               } else {
            	   
                    query.setParameter("idCompartimiento",filtro.getIdCompartimiento());
                    
                }
        	   
           } else {
        	   
                query.setParameter("fechaProxPruebaCompart",filtro.getFechaProxPruebaCompart());
                
            }
            LOG.info("AlertaAgenteServiceImpl - getFindQuery - Fin");
        }catch(Exception e){
        	
            LOG.error("AlertaAgenteServiceImpl - getFindQuery - Ocurrio un error "+e.getMessage());
            
        }
        return query;
    }
    
}
