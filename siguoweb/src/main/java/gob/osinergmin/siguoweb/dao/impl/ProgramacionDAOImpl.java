package gob.osinergmin.siguoweb.dao.impl;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ProgramacionDAO;
import gob.osinergmin.siguoweb.domain.builder.ProgramacionBuilder;
import gob.osinergmin.siguoweb.dto.ProgramacionVDTO;
import gob.osinergmin.siguoweb.dto.filter.ProgramacionFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.ProgramacionException;


@Repository("ProgramacionDAO")
@Transactional
public class ProgramacionDAOImpl implements ProgramacionDAO {
	private static final Logger LOG = LoggerFactory.getLogger(ProgramacionDAOImpl.class);
   
	@Inject
    private CrudDAO crud;


	@Override
	public List<ProgramacionVDTO> findV(ProgramacionFilter filtro) throws ProgramacionException {
		  LOG.info("ProgramacionDAOImpl - findV - Inicio");
        List<ProgramacionVDTO> listado;
        
        Query query = getFindQuery(filtro);
        listado = ProgramacionBuilder.toListCompartimientoDto(query.getResultList());
      LOG.info("ProgramacionDAOImpl - findV - Fin");
        return listado;
	}
		
    private Query getFindQuery(ProgramacionFilter filtro) {
		    LOG.info("ProgramacionDAOImpl - getFindQuery - Inicio");
        Query query=null;
        try{
        	
        	if(filtro.getIdResultadoRevision()!=null && filtro.getIdResultadoRevision()!= 0){
            	
            	     query = crud.getEm().createNamedQuery("PghCompartimientoV.findByAllProgramacion"); 
            	
            } else {
            	
            	 if (filtro.getTipoRevision()!=null && !filtro.getTipoRevision().equals("")){
            		 
            		 query = crud.getEm().createNamedQuery("PghCompartimientoV.findByFilter");
            		 
            	 }else if(filtro.getNumeroProgramacion()!=null && !filtro.getNumeroProgramacion().equals("")) {
            		 
            		 query = crud.getEm().createNamedQuery("PghCompartimientoV.findByFilter");
                  		 
            	 } else if(filtro.getUnidadAlmacenamiento()!=null && filtro.getUnidadAlmacenamiento()!= 0){
                 	
             		query = crud.getEm().createNamedQuery("PghCompartimientoV.findByFilterUnidadAlmacenamiento");
             		
                 } else if(filtro.getEstado()!=null && !filtro.getEstado().equals("")) {
                	 
                	query = crud.getEm().createNamedQuery("PghCompartimientoV.findByFilter");
                	
                 } else if(filtro.getResultadoRevision()!=null && !filtro.getResultadoRevision().equals("")) {
                 	LOG.info("Entro f..."); 
                  	query = crud.getEm().createNamedQuery("PghCompartimientoV.findByFindResult");
                 
                 } else {
                	 
             		query = crud.getEm().createNamedQuery("PghCompartimientoV.findAllIdUnidadSupervisada");

                 }
            }
        	
        	
        	if(filtro.getIdResultadoRevision()!=null && filtro.getIdResultadoRevision()!= 0){
            	
	        		LOG.info("entroProg..."+filtro.getIdResultadoRevision());
	 	            query.setParameter("IdResultadoRevision",filtro.getIdResultadoRevision());
	 	            
            } else {
            	
            	 if (filtro.getTipoRevision()!=null && !filtro.getTipoRevision().equals("")){
            		 
                	 if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada()!= 0) {
                  	   LOG.info("idUnidadSupervisada..."+filtro.getIdUnidadSupervisada());
  		 	           query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());   
                  	 }
                	 
                	 /*if(filtro.getResultadoRevision()!=null && filtro.getResultadoRevision().equals("")) {
                 	   LOG.info("resultadoRevision..."+filtro.getResultadoRevision());
		 	           query.setParameter("resultadoRevision","%"+filtro.getResultadoRevision()+"%");   
                 	 } else{
   		                query.setParameter("resultadoRevision","%");
   		             }*/
            		
            		if(filtro.getTipoRevision()!=null && !filtro.getTipoRevision().equals("")){
 		            	LOG.info("tipoRevision"+filtro.getTipoRevision());
 		                query.setParameter("tipoRevision","%"+filtro.getTipoRevision().toUpperCase()+"%");
 		            }else{
 		                query.setParameter("tipoRevision","%");
 		            }
            		
            		if(filtro.getNumeroProgramacion()!=null && !filtro.getNumeroProgramacion().equals("")){
  		                query.setParameter("numeroProgramacion","%"+filtro.getNumeroProgramacion().toUpperCase()+"%");
  		            }else{
  		                query.setParameter("numeroProgramacion","%");
  		            }
            		            		 
 		            if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
 		                query.setParameter("estado","%"+filtro.getEstado().toUpperCase()+"%");
 		            }else{
 		                query.setParameter("estado","%");
 		            }
 		             		            	                    		 
            	 }else if(filtro.getNumeroProgramacion()!=null && !filtro.getNumeroProgramacion().equals("")) {
            		 
            		if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada()!= 0) {
                    	   LOG.info("idUnidadSupervisada..."+filtro.getIdUnidadSupervisada());
    		 	           query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());   
                    } 
            		
            		/*if(filtro.getResultadoRevision()!=null && filtro.getResultadoRevision().equals("")) {
                 	   LOG.info("resultadoRevision..."+filtro.getResultadoRevision());
   		 	           query.setParameter("resultadoRevision","%"+filtro.getResultadoRevision()+"%");   
            		}else{
		                query.setParameter("resultadoRevision","%");
		            }*/

            		if(filtro.getTipoRevision()!=null && !filtro.getTipoRevision().equals("")){
 		            	LOG.info("tipoRevision"+filtro.getTipoRevision());
 		                query.setParameter("tipoRevision","%"+filtro.getTipoRevision().toUpperCase()+"%");
 		            }else{
 		                query.setParameter("tipoRevision","%");
 		            }
            		
            		if(filtro.getNumeroProgramacion()!=null && !filtro.getNumeroProgramacion().equals("")){
  		                query.setParameter("numeroProgramacion","%"+filtro.getNumeroProgramacion().toUpperCase()+"%");
  		            }else{
  		                query.setParameter("numeroProgramacion","%");
  		            }
            		            		 
 		            if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
 		                query.setParameter("estado",filtro.getEstado().toUpperCase());
 		            }else{
 		                query.setParameter("estado","%");
 		            }
 		            		                        		 
            	 } else if(filtro.getUnidadAlmacenamiento()!=null && filtro.getUnidadAlmacenamiento()!= 0){
                 	
            		 if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada()!= 0) {
                    	   LOG.info("idUnidadSupervisada..."+filtro.getIdUnidadSupervisada());
    		 	           query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());   
                     } 
            		 
            		 if(filtro.getUnidadAlmacenamiento()!=null && filtro.getUnidadAlmacenamiento()!= 0){ 
            		      LOG.info("unidad Almacenamiento"+filtro.getUnidadAlmacenamiento());
 	                      query.setParameter("unidadAlmacenamiento",filtro.getUnidadAlmacenamiento());	                      
            		 }
            		 
            		 if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
  		                query.setParameter("estado",filtro.getEstado().toUpperCase());
  		             }else{
  		                query.setParameter("estado","%");
  		             }
             		
                 } else if(filtro.getEstado()!=null && !filtro.getEstado().equals("")) {
                	 
                    if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada()!= 0) {
                   	   LOG.info("idUnidadSupervisada..."+filtro.getIdUnidadSupervisada());
    		 	       query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());   
                    } 
                    
                    /*if(filtro.getResultadoRevision()!=null && filtro.getResultadoRevision().equals("")) {
                    	LOG.info("resultadoRevision..."+filtro.getResultadoRevision());
   		 	            query.setParameter("resultadoRevision","%"+filtro.getResultadoRevision()+"%");   
    		 	        
                    } else{
 		                query.setParameter("resultadoRevision","%");
 		            }*/
 		            
                    if(filtro.getTipoRevision()!=null && !filtro.getTipoRevision().equals("")){
		            	LOG.info("tipoRevision"+filtro.getTipoRevision());
		                query.setParameter("tipoRevision","%"+filtro.getTipoRevision().toUpperCase()+"%");
		            }else{
		                query.setParameter("tipoRevision","%");
		            }
           		
           		    if(filtro.getNumeroProgramacion()!=null && !filtro.getNumeroProgramacion().equals("")){
 		                query.setParameter("numeroProgramacion","%"+filtro.getNumeroProgramacion().toUpperCase()+"%");
 		            }else{
 		                query.setParameter("numeroProgramacion","%");
 		            }
           		            		 
		            if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
		                query.setParameter("estado","%"+filtro.getEstado().toUpperCase()+"%");
		            }else{
		                query.setParameter("estado","%");
		            }
		            
                 } else if(filtro.getResultadoRevision()!=null && !filtro.getResultadoRevision().equals("")) {
          		   LOG.info("Entro f..."+filtro.getResultadoRevision());
                    
                    if(filtro.getResultadoRevision()!=null && !filtro.getResultadoRevision().equals("")) {
                    	   LOG.info("resultadoRevision..."+filtro.getResultadoRevision());
    		 	           query.setParameter("resultadoRevision","%"+filtro.getResultadoRevision()+"%");   
                    }else{
 		                  query.setParameter("resultadoRevision","%");
 		              }
                    
                    if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada()!= 0) {
                       LOG.info("idUnidadSupervisada..."+filtro.getIdUnidadSupervisada());
   		 	         query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());   
                    } 
                    
                    /*if(filtro.getTipoRevision()!=null && !filtro.getTipoRevision().equals("")){
		            	 LOG.info("tipoRevision"+filtro.getTipoRevision());
		                 query.setParameter("tipoRevision","%"+filtro.getTipoRevision().toUpperCase()+"%");
		              }else{
		                 query.setParameter("tipoRevision","%");
		              }
           		
           		  	 if(filtro.getNumeroProgramacion()!=null && !filtro.getNumeroProgramacion().equals("")){
 		                  query.setParameter("numeroProgramacion","%"+filtro.getNumeroProgramacion().toUpperCase()+"%");
 		              }else{
 		                 query.setParameter("numeroProgramacion","%");
 		              }
           		            		 
		              if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
		                query.setParameter("estado","%"+filtro.getEstado().toUpperCase()+"%");
		              }else{
		                 query.setParameter("estado","%");
		              }*/
 	                        
                 } else {
                	 
                	 if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada()!= 0) {
                	   LOG.info("entro2..."+filtro.getIdUnidadSupervisada());
		 	           query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());   
                	 }
                 }
            }
        	
        	
        	
           /* if(filtro.getIdResultadoRevision()!=null && filtro.getIdResultadoRevision()!= 0){
            	
            	query = crud.getEm().createNamedQuery("PghCompartimientoV.findByAllProgramacion");
            
            } else if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada()!= 0){
            	
            	LOG.info("1..."+filtro.getIdUnidadSupervisada());
            		query = crud.getEm().createNamedQuery("PghCompartimientoV.findAllIdUnidadSupervisada");
            
            } else if (filtro.getTipoRevision()!=null && !filtro.getTipoRevision().equals("") || filtro.getNumeroProgramacion()!=null && !filtro.getNumeroProgramacion().equals("")|| filtro.getEstado()!=null && !filtro.getEstado().equals("")){
            	
            		query = crud.getEm().createNamedQuery("PghCompartimientoV.findByFilter");
            
            } else if(filtro.getUnidadAlmacenamiento()!=null && filtro.getUnidadAlmacenamiento()!= 0){
            	
            		query = crud.getEm().createNamedQuery("PghCompartimientoV.findByFilterUnidadAlmacenamiento");
            }*/
         
            /*if(filtro.getIdResultadoRevision()!=null && filtro.getIdResultadoRevision()!= 0){
            	
	            	if(filtro.getIdResultadoRevision()!=null && filtro.getIdResultadoRevision()!= 0) {
		 	            LOG.info("entroProg..."+filtro.getIdResultadoRevision());
		 	            query.setParameter("IdResultadoRevision",filtro.getIdResultadoRevision());
		            } 
            	
            } else if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada()!= 0){
            	
	            	if(filtro.getIdUnidadSupervisada()!=null && filtro.getIdUnidadSupervisada()!= 0) {
		 	            LOG.info("entro2..."+filtro.getIdUnidadSupervisada());
		 	            query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());
		            } 
        	
            } else if(filtro.getTipoRevision()!=null && !filtro.getTipoRevision().equals("") || filtro.getNumeroProgramacion()!=null && !filtro.getNumeroProgramacion().equals("")|| filtro.getEstado()!=null && !filtro.getEstado().equals("")) {
        	
		           if(filtro.getTipoRevision()!=null && !filtro.getTipoRevision().equals("")){
		            	LOG.info("motivo"+filtro.getTipoRevision());
		                query.setParameter("tipoRevision","%"+filtro.getTipoRevision().toUpperCase()+"%");
		            }else{
		                query.setParameter("tipoRevision","%");
		            }
		            
		           if(filtro.getNumeroProgramacion()!=null && !filtro.getNumeroProgramacion().equals("")){
		                query.setParameter("numeroProgramacion","%"+filtro.getNumeroProgramacion().toUpperCase()+"%");
		            }else{
		                query.setParameter("numeroProgramacion","%");
		            }
		            
		            if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
		                query.setParameter("estado","%"+filtro.getEstado().toUpperCase()+"%");
		            }else{
		                query.setParameter("estado","%");
		            }
	        
	            
	        } else {
	        	
	        	if(filtro.getUnidadAlmacenamiento()!=null && filtro.getUnidadAlmacenamiento()!= 0){
	            	LOG.info("unidad Almacenamiento"+filtro.getUnidadAlmacenamiento());
	                query.setParameter("unidadAlmacenamiento",filtro.getUnidadAlmacenamiento());
	            }
	        	
	        }*/
            LOG.info("ProgramacionDAOImpl - getFindQuery - Fin");
        }catch(Exception e){
        	LOG.error("ProgramacionDAOImpl - getFindQuery - Ocurrio un error "+e.getMessage());        
        }
        return query;
    }
    
    
	@Override
	public List<ProgramacionVDTO> findProgramacionesVencidas(ProgramacionFilter filtro) throws ProgramacionException {
        LOG.info("ProgramacionDAOImpl - findProgramacionesVencidas - Inicio");
		List<ProgramacionVDTO> listado;
        
        Query query = getFindQueryProgramacionesVencidas(filtro);
        listado = ProgramacionBuilder.toListCompartimientoDto(query.getResultList());
        LOG.info("ProgramacionDAOImpl - findProgramacionesVencidas - Fin");
        return listado;
	}
	
    private Query getFindQueryProgramacionesVencidas(ProgramacionFilter filtro) {
	    LOG.info("ProgramacionDAOImpl - getFindQueryProgramacionesVencidas - Inicio");
    Query query=null;
    try{
        if(filtro.getIdUnidadSupervisada()!=null && filtro.getFechaActual()!=null){
        	
        	LOG.info("1..."+filtro.getIdUnidadSupervisada());
        		query = crud.getEm().createNamedQuery("PghCompartimientoV.findProgramacionesVencidas");
        
        } 
     
        if(filtro.getIdUnidadSupervisada()!=null && filtro.getFechaActual()!=null){

	            LOG.info("entro2..."+filtro.getIdUnidadSupervisada());
	            LOG.info("entro2..."+filtro.getFechaActual());
	            query.setParameter("idUnidadSupervisada",filtro.getIdUnidadSupervisada());
	            query.setParameter("fechaActual",filtro.getFechaActual());
	             
        } 
        
        LOG.info("ProgramacionDAOImpl - getFindQueryProgramacionesVencidas - Fin");
    }catch(Exception e){
    	
        LOG.error("ProgramacionDAOImpl - getFindQueryProgramacionesVencidas - Ocurrio un error "+e.getMessage());           
    }
    return query;
}
    
}
