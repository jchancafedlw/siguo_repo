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

import gob.osinergmin.siguoweb.dao.SolicitudPruebaRepruebaDAO;
import gob.osinergmin.siguoweb.domain.builder.ResultadoPruebaRepruebaBuilder;
import gob.osinergmin.siguoweb.domain.builder.SolicitudPruebaRepruebaBuilder;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.SolicitudPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.service.CrudDAO;
import gob.osinergmin.siguoweb.service.exception.SolicitudPruebaRepruebaException;

/**
 *
 * @author jpiro
 */
//@Service("empacredDAO")
@Repository("SolicitudPruebaRepruebaDAO")
@Transactional
public class SolicitudPruebaRepruebaDAOImpl implements SolicitudPruebaRepruebaDAO {
    private static final Logger LOG = LoggerFactory.getLogger(SolicitudPruebaRepruebaDAOImpl.class);
    @Inject
    private CrudDAO crud;
    
    @Override
    public List<SolicitudPruebaRepruebaDTO> find(SolicitudPruebaRepruebaFilter filtro) throws SolicitudPruebaRepruebaException {
       LOG.info("SolicitudPruebaRepruebaDAOImpl - find - Inicio");
    	List<SolicitudPruebaRepruebaDTO> listado;
        
        Query query = getFindQuery(filtro);
        
        LOG.info(query.toString());
        
        listado = SolicitudPruebaRepruebaBuilder.toListSolicitudPruebaRepruebaDto(query.getResultList());

        LOG.info("SolicitudPruebaRepruebaDAOImpl - find - Fin");
        return listado;
    }
    
    
  //UITLIZADO CON FIND
    private Query getFindQuery(SolicitudPruebaRepruebaFilter filtro) {
    	LOG.info("SolicitudPruebaRepruebaDAOImpl - getFindQuery - Inicio");

        Query query=null;
        
        try{
        	
        	if(filtro.getIdSolicitudPruebaReprueba()!=null){       	  
        		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySolicitudGeneral");
        	} else {   			
        		if(filtro.getFlagInformeIndiceRiesgo()!=null && !filtro.getFlagInformeIndiceRiesgo().equals("")){       	  
            		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySolicitudFilterNoInfo");
            	} else {   			
        			if(filtro.getNumeroTanque()!=null && !filtro.getNumeroTanque().equals("")){
                		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findByUltimoRESNI");
                	} else {
                		if(filtro.getNumeroCompartimiento()!=null){
                    		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findByUltimoRESNC");
                    	} else {
                    		if(filtro.getIdEmpresaAcreditada()!=null){
                        		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySolicitudFilterCompXEmp");
                        	} else {
                	        	if(filtro.getIdTipoPrueba()!=null){
                	        		LOG.info("EXISTE ID TIPO PRUEBA - BUSCARA SOLICITUDES PENDIENTES");
                	        		if(filtro.getEstado().equals("P")){	            	        			
                	            		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySolicitudFilterPEND");	
                	            	} else {
                	            		if(filtro.getEstado().equals("F")){	
                	            			LOG.info("EXISTE ID TIPO PRUEBA - BUSCARA SOLICITUDES ATENDIDAS");
                	                		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySolicitudFilterATEND");	
                	                	}
                	            	}
                	        	} else {
                		            if(filtro.getTipoPrueba()!=null){
                		            	LOG.info("EXISTE TIPO PRUEBA - BUSCARA ULTIMA SOLICITUD");
                		            	query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findByUltimoSOL");
                		            }else{		            		            	 
                		            	/*if(filtro.getResultadoPrueba()!=null && !filtro.getResultadoPrueba().equals("")){	            		            		
                		            		LOG.info("BUSCARA POR RESULTADO DE PRUEBA "+filtro.getResultadoPrueba());
                		            		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySoloResultado");	
                		            	} else {*/		            		            		  
                		            		if(filtro.getFechaProxPrueba()!=null){
                		            			     LOG.info("BUSCARA POR FECHA PROX. PRUEBA --> "+filtro.getFechaProxPrueba());
                		                		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findByFechaProximaPrueba");
                    		            	} else {
                    		            		if(filtro.getIdUnidadSupervisadaGLP() != null){	
                    		            			if(filtro.getResultadoPrueba()!=null && !filtro.getResultadoPrueba().equals("")){	            		            		
                            		            		LOG.info("BUSCARA POR RESULTADO DE PRUEBA "+filtro.getResultadoPrueba());
                            		            		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySoloResultadoPH");	
                            		            	} else {
                            		            		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySoloResultadoGLP");
                            		            	}        		
                    		                	}else if(filtro.getIdUnidSupervModulo() != null){
        											if(filtro.getResultadoPrueba()!=null && !filtro.getResultadoPrueba().equals("")){	            		            		
                            		            		LOG.info("BUSCARA POR RESULTADO DE PRUEBA "+filtro.getResultadoPrueba());
                            		            		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySoloResultadoGNV");	
                            		            	} else {
                            		            		query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findBySolicitudFilter2");
                            		            	}
        										}	
                    		            	}	
                		            	//}
                		            }
                	            }
                        	}
                    	}
                	}	        	
        		}	        	
    		}
	     	
    	
			    	    
	        if(filtro.getIdSolicitudPruebaReprueba()==null){
	        	
	        	if(filtro.getFlagInformeIndiceRiesgo()==null || filtro.getFlagInformeIndiceRiesgo().equals("")){
		        	
		            if(filtro.getNumeroTanque()==null || filtro.getNumeroTanque().equals("")){
		
		            		if(filtro.getNumeroCompartimiento()==null){
		
		                		if(filtro.getIdEmpresaAcreditada()==null){
		
		            	        	if(filtro.getIdTipoPrueba()==null){
		
		            		           if(filtro.getTipoPrueba()==null){
		
		            		        	  // if(filtro.getResultadoPrueba()==null || filtro.getResultadoPrueba().equals("")){
		
		            		        		   if(filtro.getFechaProxPrueba()==null || filtro.getFechaProxPrueba().equals("")){
		
		            		        			   if(filtro.getIdUnidadSupervisadaGLP()==null){
		
		                    		        		   if(filtro.getIdUnidSupervModulo()!=null && (filtro.getResultadoPrueba()==null || filtro.getResultadoPrueba().equals(""))){
		                    		        			   
		                    		        			   	query.setParameter("idUnidSupervModulo",filtro.getIdUnidSupervModulo());
		                    			        		   
			                    				            if(filtro.getNroSolicitudUnidadSupervisa()!=null && !filtro.getNroSolicitudUnidadSupervisa().equals("")){
			                    				                query.setParameter("nroSolicitudUnidadSupervisa","%"+filtro.getNroSolicitudUnidadSupervisa().toUpperCase()+"%");
			                    				            }else{
			                    				                query.setParameter("nroSolicitudUnidadSupervisa","%");
			                    				            }
			                    				            if(filtro.getEmpresaAcreditada()!=null && !filtro.getEmpresaAcreditada().equals("")){
			                    				                query.setParameter("empresaAcreditada","%"+filtro.getEmpresaAcreditada().toUpperCase()+"%");
			                    				            }else{
			                    				                query.setParameter("empresaAcreditada","%");
			                    				            }
			                    				            if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
			                    				            	
			                    				                query.setParameter("estado",filtro.getEstado());
			                    				            }else{
			                    				                query.setParameter("estado","%");
			                    				            }
			                    				            
		            		        			   		}else{
		                    		        			   	query.setParameter("idUnidadSupervisadaGLP",filtro.getIdUnidadSupervisadaGLP());
		            		        			   			
//		            		        			   			query.setParameter("resultadoPrueba",filtro.getResultadoPrueba());
//		                    		        				query.setParameter("idUnidSupervModulo",filtro.getIdUnidSupervModulo());
		            		        			   			
		            		        			   		}
	                    				            	/*if(filtro.getResultadoPrueba()!=null && !filtro.getResultadoPrueba().equals("")){
		                    				            	
		                    				                query.setParameter("resultadoPrueba",filtro.getResultadoPrueba());
		                    				            }else{
		                    				                query.setParameter("resultadoPrueba","%");
		                    				            }*/
		                    				            	                    				            
		                    		        	   } else { 
		                    			        	   if(filtro.getIdUnidSupervTanque()!=null && (filtro.getResultadoPrueba()==null || filtro.getResultadoPrueba().equals(""))){
		                    			        		   LOG.info("Existe Id Unidad Supervisada");
		                    			        		   query.setParameter("idUnidadSupervisadaGLP",filtro.getIdUnidadSupervisadaGLP());
		                    			        		   
			                    				            if(filtro.getNroSolicitudUnidadSupervisa()!=null && !filtro.getNroSolicitudUnidadSupervisa().equals("")){
			                    				            	LOG.info("Existe Nro Solicitud");
			                    				                query.setParameter("nroSolicitudUnidadSupervisa","%"+filtro.getNroSolicitudUnidadSupervisa().toUpperCase()+"%");
			                    				            }else{
			                    				            	LOG.info("No existe Nro Solicitud");
			                    				                query.setParameter("nroSolicitudUnidadSupervisa","%");
			                    				            }
			                    				            if(filtro.getEmpresaAcreditada()!=null && !filtro.getEmpresaAcreditada().equals("")){
			                    				                query.setParameter("empresaAcreditada","%"+filtro.getEmpresaAcreditada().toUpperCase()+"%");
			                    				            }else{
			                    				                query.setParameter("empresaAcreditada","%");
			                    				            }
			                    				            if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
			                    				            	
			                    				                query.setParameter("estado",filtro.getEstado());
			                    				            }else{
			                    				                query.setParameter("estado","%");
			                    				            }
			                    				            
		                    		        	   		}else{
		                    		        	   		
		                    		        	   			//query.setParameter("resultadoPrueba",filtro.getResultadoPrueba());
		                    		        				//query.setParameter("idUnidSupervTanque",filtro.getIdUnidSupervTanque());
		                    		        			   	query.setParameter("idUnidadSupervisadaGLP",filtro.getIdUnidadSupervisadaGLP());
		                    		    					if (filtro.getFlagInspeccion() != null && !filtro.getFlagInspeccion().equals("")) {
		                    		    						query.setParameter("flagInspeccion", "%" + filtro.getFlagInspeccion().toUpperCase() + "%");
		                    		    					} else {
		                    		    						query.setParameter("flagInspeccion", null);
		                    		    					}	
	
		                    		        	   			
		                    		        	   		}
	                    				            	/*if(filtro.getResultadoPrueba()!=null && !filtro.getResultadoPrueba().equals("")){
		                    				            	
		                    				                query.setParameter("resultadoPrueba",filtro.getResultadoPrueba());
		                    				            }else{
		                    				                query.setParameter("resultadoPrueba","%");
		                    				            }*/
		                    		        	   	}
		                		        	   } else { 
		                		        		   query.setParameter("fechaProxPrueba",filtro.getFechaProxPrueba());
		                		        	   	}
		            		        	   /*} else {
		            		        		   
		            		        		   query.setParameter("resultadoPrueba",filtro.getResultadoPrueba());
		            		        		   query.setParameter("idUnidSupervTanque",filtro.getIdUnidSupervTanque());
		            		        	   	}*/
		            		            }else{
		
		            		                query.setParameter("tipoPrueba",filtro.getTipoPrueba());
		            		            	query.setParameter("idUnidSupervTanque",filtro.getIdUnidSupervTanque());
		            		            	query.setParameter("idUnidSupervModulo",filtro.getIdUnidSupervModulo());
		            			            query.setParameter("idUnidadSupervisadaGLP",filtro.getIdUnidadSupervisadaGLP());
		
		            		            }
		            	        }else{
		            	        	
		            	        	query.setParameter("estado",filtro.getEstado());
		            	            //query.setParameter("idTipoPrueba",filtro.getIdTipoPrueba());
		            	            
		            	            if(filtro.getNroSolicitudUnidadSupervisa()!=null && !filtro.getNroSolicitudUnidadSupervisa().equals("")){
		            	                query.setParameter("idUnidSupervTanque",Long.valueOf(filtro.getNroSolicitudUnidadSupervisa()));
		            	            }else{
		            	                query.setParameter("nroSolicitudUnidadSupervisa","%");
		            	            }
		            	            if(filtro.getEmpresaAcreditada()!=null && !filtro.getEmpresaAcreditada().equals("")){
		            	                query.setParameter("empresaAcreditada",filtro.getEmpresaAcreditada().toUpperCase());
		            	            }else{
		            	                query.setParameter("empresaAcreditada","");
		            	            }
		            	            if(filtro.getEmpresaUOTanque()!=null && !filtro.getEmpresaUOTanque().equals("")){
		            	                query.setParameter("empresaUOTanque","%"+filtro.getEmpresaUOTanque().toUpperCase()+"%");
		            	            }else{
		            	                query.setParameter("empresaUOTanque","%");
		            	            }
		            	        }
		            	        	
		                    }else{
		                    	query.setParameter("idEmpresaAcreditada",filtro.getIdEmpresaAcreditada());
		                        query.setParameter("tipoPrueba",filtro.getTipoPrueba());
		                    }
		        	        	
		                }else{
		                	query.setParameter("resultadoPrueba",filtro.getResultadoPrueba());
		                    query.setParameter("tipoPrueba",filtro.getTipoPrueba());
		                    query.setParameter("idUnidSupervTanque",filtro.getIdUnidSupervTanque());
    			            query.setParameter("idUnidadSupervisadaGLP",filtro.getIdUnidadSupervisadaGLP());
		                }
		    	        	
		            }else{
		                query.setParameter("tipoPrueba",filtro.getTipoPrueba());
		                query.setParameter("idUnidSupervTanque",filtro.getIdUnidSupervTanque());
			            query.setParameter("idUnidadSupervisadaGLP",filtro.getIdUnidadSupervisadaGLP());
		            }

		        }else{	
		        	query.setParameter("flagInformeIndiceRiesgo",filtro.getFlagInformeIndiceRiesgo());
		        }

	        }else{	
	        	query.setParameter("idSolicitudPruebaReprueba",filtro.getIdSolicitudPruebaReprueba());
	        }
			      
			      LOG.info("SolicitudPruebaRepruebaDAOImpl - getFindQuery - Fin");     
	        }catch(Exception e){
	        	LOG.error("SolicitudPruebaRepruebaDAOImpl - getFindQuery - Ocurrio un error ",e);
	            
	        }
	        return query;
	    }  
    
    //AFC
    @Override
    public List<SolicitudPruebaRepruebaDTO> findTanqueGLP2(SolicitudPruebaRepruebaFilter filtro)throws SolicitudPruebaRepruebaException {
        
        LOG.info("SolicitudPruebaRepruebaDAOImpl - findTanqueGLP2 - Inicio");
        List<SolicitudPruebaRepruebaDTO> listado;
        
        Query query = getFindQueryPruebaTanqueGLP2(filtro);
        
        LOG.info(query.toString());
        
        listado = SolicitudPruebaRepruebaBuilder.toListSolicitudPruebaRepruebaDto2(query.getResultList());

        LOG.info("SolicitudPruebaRepruebaDAOImpl - findTanqueGLP2 - Fin");
        return listado;
    }
    
    private Query getFindQueryPruebaTanqueGLP2(SolicitudPruebaRepruebaFilter filtro) {
        LOG.info("SolicitudPruebaRepruebaDAOImpl - getFindQueryPruebaTanqueGLP2 - Inicio");

        Query query=null;
        try{
                    
			if (filtro.getIdUnidadSupervisadaGLP() != null) {
				LOG.info("Existe idUnidadSupervisadaGLP");

				query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaInspeccionPE.findByAllTanqueGLP");
				query.setParameter("estado", "%" + "F" + "%");
				query.setParameter("idUnidadSupervisadaGLP", filtro.getIdUnidadSupervisadaGLP());
			}
             
            LOG.info("SolicitudPruebaRepruebaDAOImpl - getFindQueryPruebaTanqueGLP2 - Fin");
            }catch(Exception e){
                LOG.error("SolicitudPruebaRepruebaDAOImpl - getFindQueryPruebaTanqueGLP2 - Ocurrio un error ",e);
                
            }
            return query;
        }

    private Query getFindQueryPruebaTanqueGLP(SolicitudPruebaRepruebaFilter filtro) {
        LOG.info("SolicitudPruebaRepruebaDAOImpl - getFindQueryPruebaTanqueGLP - Inicio");

        Query query=null;
        try{
                    
			if (filtro.getIdUnidadSupervisadaGLP() != null) {
				LOG.info("Existe idUnidadSupervisadaGLP");
				
				
				query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findByAllTanqueGLPByEstate");
				
				if (filtro.getFlagInspeccion() != null && !filtro.getFlagInspeccion().equals("")) {
					query.setParameter("flagInspeccion", "%" + filtro.getFlagInspeccion().toUpperCase() + "%");
				} else {
					query.setParameter("flagInspeccion", null);
				}
				query.setParameter("estado", "%" + "F" + "%");
				
				query.setParameter("idUnidadSupervisadaGLP", filtro.getIdUnidadSupervisadaGLP());
			}
             
            LOG.info("SolicitudPruebaRepruebaDAOImpl - getFindQueryPruebaTanqueGLP - Fin");
            }catch(Exception e){
                LOG.error("SolicitudPruebaRepruebaDAOImpl - getFindQueryPruebaTanqueGLP - Ocurrio un error ",e);
                
            }
            return query;
        }

	@SuppressWarnings("unchecked")
	@Override
	public List<ResultadoPruebaRepruebaDTO> findByIDResultadoPrueba(Long idSolicitud){
	LOG.info("SolicitudPruebaRepruebaDAOImpl - findByIDSolicitudOPrueba - Inicio");

    Query query=null;
	List<ResultadoPruebaRepruebaDTO> listado = null;
	
    try{

		if (idSolicitud != null) {
			LOG.info("Existe idSolicitudPruebaReprueba");

			query = crud.getEm().createNamedQuery("PghResultadoPruebaReprueba.findByIdPruebaReprueba");
			query.setParameter("idResultadoPruebaReprueba", idSolicitud);
		}
         
		
        listado = ResultadoPruebaRepruebaBuilder.toListResultadoPruebaRepruebaDto(query.getResultList());

        LOG.info("SolicitudPruebaRepruebaDAOImpl - findByIDSolicitudOPrueba - Fin");
        }catch(Exception e){
            LOG.error("SolicitudPruebaRepruebaDAOImpl - findByIDSolicitudOPrueba - Ocurrio un error ",e);
            
        }
    
        return listado;
	}


	@Override
	public List<SolicitudPruebaRepruebaDTO> findByIDSolicitudOPrueba(Long idSolicitud){
	LOG.info("SolicitudPruebaRepruebaDAOImpl - findByIDSolicitudOPrueba - Inicio");

    Query query=null;
	List<SolicitudPruebaRepruebaDTO> listado = null;
	
    try{

		if (idSolicitud != null) {
			LOG.info("Existe idSolicitudPruebaReprueba");

			query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaInspeccionPE.findByIDSolicitudOPrueba");
			query.setParameter("idSolicitudPruebaReprueba", idSolicitud);
		}
         
		
        listado = SolicitudPruebaRepruebaBuilder.toListSolicitudPruebaRepruebaDto2(query.getResultList());

        LOG.info("SolicitudPruebaRepruebaDAOImpl - findByIDSolicitudOPrueba - Fin");
        }catch(Exception e){
            LOG.error("SolicitudPruebaRepruebaDAOImpl - findByIDSolicitudOPrueba - Ocurrio un error ",e);
            
        }
    
        return listado;
	}


	@Override
	public List<SolicitudPruebaRepruebaDTO> findByIDSolicitudOPruebaGLP(Long idsolicitud) {
		LOG.info("SolicitudPruebaRepruebaDAOImpl - findByIDSolicitudOPruebaGLP - Inicio");

	    Query query=null;
		List<SolicitudPruebaRepruebaDTO> listado = null;
		
	    try{

			if (idsolicitud != null) {
				LOG.info("Existe idSolicitudPruebaReprueba");

				query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaV.findByIDSolicitudOPruebaGLP");
				query.setParameter("idSolicitudPruebaReprueba", idsolicitud);
			}
	         
			
	        listado = SolicitudPruebaRepruebaBuilder.toListSolicitudPruebaRepruebaDto(query.getResultList());

	        LOG.info("SolicitudPruebaRepruebaDAOImpl - findByIDSolicitudOPruebaGLP - Fin");
	        }catch(Exception e){
	            LOG.error("SolicitudPruebaRepruebaDAOImpl - findByIDSolicitudOPrueba - Ocurrio un error ",e);
	            
	        }
	    
	        return listado;
	}


	@Override
	public List<SolicitudPruebaRepruebaDTO> findUT(SolicitudPruebaRepruebaFilter filtro) {
		LOG.info("SolicitudPruebaRepruebaDAOImpl - findUT - Inicio");
    	List<SolicitudPruebaRepruebaDTO> listado;
        
        Query query = getFindQueryPruebaTanqueGLPUT(filtro);
        
        LOG.info(query.toString());
        
        listado = SolicitudPruebaRepruebaBuilder.toListSolicitudPruebaRepruebaUTDto(query.getResultList());

        LOG.info("SolicitudPruebaRepruebaDAOImpl - findUT - Fin");
        return listado;
	}
    
	  private Query getFindQueryPruebaTanqueGLPUT(SolicitudPruebaRepruebaFilter filtro) {
	        LOG.info("SolicitudPruebaRepruebaDAOImpl - getFindQueryPruebaTanqueGLPUT - Inicio");

	        Query query=null;
	        try{
	                    
				if (filtro.getIdUnidadSupervisadaGLP() != null) {
					LOG.info("Existe idUnidadSupervisadaGLP");
					
					
					query = crud.getEm().createNamedQuery("PghSolicitudPruebaRepruebaUTV.findByAllTanqueGLPByEstate");
    
					if (filtro.getFlagInspeccion() != null && !filtro.getFlagInspeccion().equals("")) {
						query.setParameter("flagInspeccion", "%" + filtro.getFlagInspeccion().toUpperCase() + "%");
					} else {
						query.setParameter("flagInspeccion", null);
					}
//					query.setParameter("estado", "%" + "F" + "%");
					
					query.setParameter("idUnidadSupervisadaGLP", filtro.getIdUnidadSupervisadaGLP());
				}
	             
	            LOG.info("SolicitudPruebaRepruebaDAOImpl - getFindQueryPruebaTanqueGLPUT - Fin");
	            }catch(Exception e){
	                LOG.error("SolicitudPruebaRepruebaDAOImpl - getFindQueryPruebaTanqueGLPUT - Ocurrio un error ",e);
	
	            }
	            return query;
	        }
	
    
    //AFC
    
}
