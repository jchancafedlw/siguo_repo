package gob.osinergmin.siguoweb.dao.impl;

import gob.osinergmin.siguoweb.dao.ExportarInspeccionTanqueGnlDAO;
import gob.osinergmin.siguoweb.dao.FiltroTipoSolicitudDAO;
import gob.osinergmin.siguoweb.domain.builder.ExportarInspeccionTanqueGnlBuilder;
import gob.osinergmin.siguoweb.domain.builder.FiltroTipoSolicitudBuilder;
import gob.osinergmin.siguoweb.dto.ExportarInspeccionTanqueGnlDTO;
import gob.osinergmin.siguoweb.dto.FiltroInspMantLimpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

import java.util.List;

import javax.inject.Inject;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository("FiltroTipoSolicitudDAO")
@Transactional
public class FiltroTipoSolicitudDAOImpl extends BaseDAOImpl implements FiltroTipoSolicitudDAO{
    private static final Logger LOG = LoggerFactory.getLogger(FiltroTipoSolicitudDAOImpl.class);
    
    @Inject 
    private ExportarInspeccionTanqueGnlDAO exportarInspeccionTanqueGnlDAO;
	
	@Override
	public List<FiltroInspMantLimpDTO> FindXTipoSolicitud(FiltroUnidadSupervisada filtro) {
		
		 List<FiltroInspMantLimpDTO>  listado;
		 
		 Query query = getFindQuery(filtro);
	        
	     LOG.info(query.toString());
	     
	     if(filtro.getTipoRevisionSolicitud().equals("IML")){  
	    	 listado = FiltroTipoSolicitudBuilder.toFiltroXTipoSolInspMantLimpDto(query.getResultList());
	     }else if(filtro.getTipoRevisionSolicitud().equals("INSPECCIONES_TANQUE_GNL")){  
			 List<ExportarInspeccionTanqueGnlDTO> data = exportarInspeccionTanqueGnlDAO.listarInspecciones(filtro);
			 List<FiltroInspMantLimpDTO> dataList = ExportarInspeccionTanqueGnlBuilder.convert(data);
			 listado = FiltroTipoSolicitudBuilder.distinct(dataList);
	     }else{ 
	    	 
	    	 listado = FiltroTipoSolicitudBuilder.toFiltroXTipoSolPhGnvGlpDto(query.getResultList());
	     }
	     
	     return listado;
	}
	
	@Override
	public List<FiltroInspMantLimpDTO> FindTipoSolicitudXEstado(FiltroUnidadSupervisada filtro) {
		
         List<FiltroInspMantLimpDTO>  listado;
		 
		 Query query = getFindEstadoQuery(filtro);
	        
	     LOG.info(query.toString());
	     
	     if(filtro.getTipoRevisionSolicitud().equals("IML")){   
	    	 listado = FiltroTipoSolicitudBuilder.toFiltroXEstadoTipoSolInspMantLimpDto(query.getResultList());
	     }else if(filtro.getTipoRevisionSolicitud().equals("INSPECCIONES_TANQUE_GNL")){  
			 List<ExportarInspeccionTanqueGnlDTO> data = exportarInspeccionTanqueGnlDAO.listarInspecciones(filtro);
			 List<FiltroInspMantLimpDTO> dataList = ExportarInspeccionTanqueGnlBuilder.convert(data);
			 listado = FiltroTipoSolicitudBuilder.distinct(dataList);
	     } else {
	    	 
	    	 listado = FiltroTipoSolicitudBuilder.toFiltroXEstadoTipoSolDto(query.getResultList());		     
	     }
	     
	     return listado;
	}
	
	@Override
	public List<FiltroInspMantLimpDTO> FindTipoSolicitudXFecInicioResultado(FiltroUnidadSupervisada filtro) {
		
		 List<FiltroInspMantLimpDTO>  listado;
		 
		 Query query = getFindXFecIniResultQuery(filtro);
	        
	     LOG.info(query.toString());
	
	     listado = FiltroTipoSolicitudBuilder.toFiltroTipoSolXFecIniResultDto(query.getResultList());
	     
	     return listado;
	}
	
	@Override
	public List<FiltroInspMantLimpDTO> FindTipoSolicitudXEstado2(FiltroUnidadSupervisada filtro) {
		
		 List<FiltroInspMantLimpDTO>  listado = null;
		 
		 Query query = getFindEstado2Query(filtro);
	        
	     LOG.info(query.toString());

	     if(filtro.getFecD()!= null){
	    	 
		     if(filtro.getEstado2().equals("FP")){   
		       	
		    		  if(filtro.getFecD().equals("PRUEBA DE HERMETICIDAD") || filtro.getFecD().equals("REPRUEBA CILINDRO GNV") || filtro.getFecD().equals("PRUEBA TANQUE GLP")){ 
		    			  
		    			  listado = FiltroTipoSolicitudBuilder.toFiltroXFueraPlazoDto(query.getResultList());
		    		  }else {
		    			  listado = FiltroTipoSolicitudBuilder.toFiltroTipoSolInspMantLimpDto(query.getResultList());
		    		  }
	    		  
		       } else if(filtro.getEstado2().equals("SSA")) { 
		    	   
		    		  if(filtro.getFecD().equals("PRUEBA DE HERMETICIDAD") || filtro.getFecD().equals("REPRUEBA CILINDRO GNV") || filtro.getFecD().equals("PRUEBA TANQUE GLP")){ 
		    		   
		    			  listado = FiltroTipoSolicitudBuilder.toFiltroSolicitudesNoAsocDto(query.getResultList());
		    	      }else {
		    			  listado = FiltroTipoSolicitudBuilder.toFiltroTipoSolInspMantLimpNoAsocDto(query.getResultList());
		    		  }
		       }
	     }

	     return listado;
	}
	
    private Query getFindQuery(FiltroUnidadSupervisada filtro) {
        
		Query query=null;
        
        if(filtro.getTipoRevisionSolicitud().equals("IML")){
        	
        	query = getEm().createNamedQuery("FiltroTipoSolicitudInspMantLimp.findByFilterAll");
        	
        }else { 
        	
        	query = getEm().createNamedQuery("FiltroTipoSolicitudPhGnvGlp.findByFilterAll");  
        	query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud()); 
        }
        
		return query;
        
	}
    
    private Query getFindEstadoQuery(FiltroUnidadSupervisada filtro) {
        
		Query query=null;
        
        if(filtro.getTipoRevisionSolicitud().equals("IML")){
        	
        	query = getEm().createNamedQuery("FiltroTipoSolicitudXEstadoInspMantLimp.findByFilterXEstado");
        	query.setParameter("estado",filtro.getEstado());
        	
        }else { 
        	
        	query = getEm().createNamedQuery("FiltroTipoSolicitudXEstadoPhGnvGlp.findByFilterXEstado");
        	query.setParameter("estado",filtro.getEstado());
        	query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud());      		
        }
        
		return query;
        
   }

   private Query getFindXFecIniResultQuery(FiltroUnidadSupervisada filtro) {
        
		Query query=null;
        
        if(filtro.getTipoRevisionSolicitud() !=null){
        	
        	query = getEm().createNamedQuery("FiltroXFecInicioResultado.findByFilterAll");
        	query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud());      		
        }
        
		return query;
        
	}

   private Query getFindEstado2Query(FiltroUnidadSupervisada filtro) {
       
		Query query=null;
       
       if(filtro.getFecD()!= null){
       	
    	  if(filtro.getEstado2().equals("FP")){   
	       	
	    		  if(filtro.getFecD().equals("PRUEBA DE HERMETICIDAD") || filtro.getFecD().equals("REPRUEBA CILINDRO GNV") || filtro.getFecD().equals("PRUEBA TANQUE GLP")){ 
	    			  
		    		  query = getEm().createNamedQuery("FiltroXFueraPlazo.findByFilterAll");
			       	  query.setParameter("fecD",filtro.getFecD());  
	    		  }else {
	    			  query = getEm().createNamedQuery("FiltroTipoSolInspMantLimpXFueraPlazo.findByFilterAll");			       	 
	    		  }
    		  
	       } else if(filtro.getEstado2().equals("SSA")) { 
	    	   
	    		  if(filtro.getFecD().equals("PRUEBA DE HERMETICIDAD") || filtro.getFecD().equals("REPRUEBA CILINDRO GNV") || filtro.getFecD().equals("PRUEBA TANQUE GLP")){ 
	    		   
			       	  query = getEm().createNamedQuery("FiltroSolicitudesNoAsoc.findByFilterAll");
			       	  query.setParameter("fecD",filtro.getFecD());
	    	      }else {
	    	    	  query = getEm().createNamedQuery("FiltroTipoSolInspMantLimpNoAsoc.findByFilterAll"); 
	    		  }
	       }
       
       }
       
	   return query;
       
  }

  @Override
  public List<FiltroInspMantLimpDTO> FindMdiwsSiguo(FiltroUnidadSupervisada filtro) {
		
	     List<FiltroInspMantLimpDTO>  listado = null;
		 
		 Query query = getFindMdiwsSiguoQuery(filtro);
	        
	     LOG.info(query.toString());
	     
	     if(filtro.getTipoRevisionSolicitud()!= null){
 		      LOG.info("------------- Selecciono Tipo de Revision/Solicitud Builder--------------");

			 if(filtro.getEstado2().equals("off")) {
				 
				 if(!filtro.getEstado().equals("0")){
		    		  LOG.info("-----------------Selecciono Estado-----------------------");
                    
		    		  if(filtro.getTipoRevisionSolicitud().equals("PRUEBA DE HERMETICIDAD") || filtro.getTipoRevisionSolicitud().equals("REPRUEBA CILINDRO GNV") || filtro.getTipoRevisionSolicitud().equals("PRUEBA TANQUE GLP")){ 
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP con Estado---------------------------------");  	    		  
			    		  LOG.info("********************Tipo de solicitud PH, GNV y GLP con estado********************");
				    	  listado = FiltroTipoSolicitudBuilder.toFiltroXEstadoTipoSolDto(query.getResultList());
		    		  }else {
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud IML con Estado---------------------------------"); 
			    		  LOG.info("********************Tipo de solicitud IML con estado*************************");
				    	  listado = FiltroTipoSolicitudBuilder.toFiltroXEstadoTipoSolInspMantLimpDto(query.getResultList());
		    		  }
				 }
				 
				 if(filtro.getEstado().equals("0")){
		    		  LOG.info("-------------------No Selecciono Estado------------------");
		    		  
		    		//if(filtro.getFecD().equals("off")) {
		    		  
			    		  if(filtro.getTipoRevisionSolicitud().equals("PRUEBA DE HERMETICIDAD") || filtro.getTipoRevisionSolicitud().equals("REPRUEBA CILINDRO GNV") || filtro.getTipoRevisionSolicitud().equals("PRUEBA TANQUE GLP")){ 
		       	    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP sin Estado---------------------------------");  	    		  
		       	    		  LOG.info("********************Tipo de solicitud PH, GNV y GLP sin estado********************");
				    		  listado = FiltroTipoSolicitudBuilder.toFiltroXTipoSolPhGnvGlpDto(query.getResultList());
			    		  }else {
				    		  LOG.info("--------------------------Selecciono Tipo de solicitud IML sin Estado---------------------------------"); 
				    		  LOG.info("********************Tipo de solicitud IML sin estado*************************");  
					          listado = FiltroTipoSolicitudBuilder.toFiltroXTipoSolInspMantLimpDto(query.getResultList());
		
			    		  }
			    		  
//                    } else {
//                    	
//                    	if(filtro.getFecD().equals("on")) {
//                    	 LOG.info("----------Selecciono fecha de--------------");
//           				 
//           				    if(filtro.getTipoRevisionSolicitud().equals("PRUEBA DE HERMETICIDAD") || filtro.getTipoRevisionSolicitud().equals("REPRUEBA CILINDRO GNV") || filtro.getTipoRevisionSolicitud().equals("PRUEBA TANQUE GLP")){ 
//           		    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP con Estado Sin Solicitud");
//           		    		  
//           		    		       listado = FiltroTipoSolicitudBuilder.toFiltroXFechaResultadoDto(query.getResultList());
//           				     }
//           			 	}
//                    }
				 }
			 }
			 
			 if(filtro.getEstado().equals("off")) {
		 	 
				 if(filtro.getEstado2().equals("FP")){  
					 LOG.info("-------------------Selecciono Estado Fuera de Plazo-------------------");
					 
					  if(filtro.getFecD().equals("PRUEBA DE HERMETICIDAD") || filtro.getFecD().equals("REPRUEBA CILINDRO GNV") || filtro.getFecD().equals("PRUEBA TANQUE GLP")){ 
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP con estado Fuera de Plazo---------------------------------");  	    		  
			    		  LOG.info("********************Tipo de solicitud PH, GNV y GLP con estado Fuera de Plazo********************");
	                	  listado = FiltroTipoSolicitudBuilder.toFiltroXFueraPlazoDto(query.getResultList());
		    		  }else {
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud IML con Estado Fuera de Plazo---------------------------------");  	    		  
			    		  LOG.info("********************Tipo de solicitud IML con estado IML Fuera de Plazo*************");
			    		  listado = FiltroTipoSolicitudBuilder.toFiltroTipoSolInspMantLimpDto(query.getResultList());
		    		  }
				 }
				 
				 if(filtro.getEstado2().equals("SSA")) {
					 LOG.info("------------------Selecciono Estado Sin Solicitud Asociada-------------"); 
					 
					  if(filtro.getFecD().equals("PRUEBA DE HERMETICIDAD") || filtro.getFecD().equals("REPRUEBA CILINDRO GNV") || filtro.getFecD().equals("PRUEBA TANQUE GLP")){ 
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP con Estado Sin Solicitud Asociada---------------------------------");  	    		  
			    		  LOG.info("********************Tipo de solicitud PH, GNV y GLP con estado Sin Solicitud Asociada********************");
			    		  listado = FiltroTipoSolicitudBuilder.toFiltroSolicitudesNoAsocDto(query.getResultList());
		    		  }else {
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud IML con Estado Sin Solicitud Asociada---------------------------------");  	    		  
			    		  LOG.info("********************Tipo de solicitud IML con estado Sin Solicitud Asociada********************");
			    		  listado = FiltroTipoSolicitudBuilder.toFiltroTipoSolInspMantLimpNoAsocDto(query.getResultList());
		    		  }
				 }
			 }
			 			 
		 }
	     
	     return listado;
  }
  
  private Query getFindMdiwsSiguoQuery(FiltroUnidadSupervisada filtro) {
      
		Query query=null;
		
		 if(filtro.getTipoRevisionSolicitud()!= null){
   		      LOG.info("------------- Selecciono Tipo de Revision/Solicitud--------------");

			 if(filtro.getEstado2().equals("off")) {
				 
				 if(!filtro.getEstado().equals("0")){
		    		  LOG.info("-----------------Selecciono Estado-----------------------");
                      
		    		  if(filtro.getTipoRevisionSolicitud().equals("PRUEBA DE HERMETICIDAD") || filtro.getTipoRevisionSolicitud().equals("REPRUEBA CILINDRO GNV") || filtro.getTipoRevisionSolicitud().equals("PRUEBA TANQUE GLP")){ 
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP con Estado---------------------------------"); 
			    		  
			    		  if(filtro.getIdAgenteInstalacion() != null){
				    		  LOG.info("----------Selecciono Actividad--------------");

			    			  query = getEm().createNamedQuery("FiltroTipoSolicitudXEstadoPhGnvGlp.findByFilterIdActividad"); 
				    		  
				    		  if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
					    		   query.setParameter("estado",filtro.getEstado().toUpperCase());
					    		   LOG.info("estado: "+filtro.getEstado());				    		    
					          } 
				    		  
				    		  if(filtro.getTipoRevisionSolicitud()!=null && !filtro.getTipoRevisionSolicitud().equals("")){
				    			  query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud().toUpperCase());	
				    			  LOG.info("tipoRevisionSolicitud: "+filtro.getTipoRevisionSolicitud());
					          } 
				    		  
				    		  if(filtro.getIdAgenteInstalacion()!=null){
				    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());
				    			  LOG.info("tipoRevisionSolicitud: "+filtro.getTipoRevisionSolicitud());
					          } 
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase()+"%");
					    		   LOG.info("CodigoOsinerg: "+filtro.getCodigoOsinerg());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					    		   LOG.info("CodigoOsinerg: "+filtro.getCodigoOsinerg());
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase()+"%");
					    		   LOG.info("Ruc: "+filtro.getRuc());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					    		   LOG.info("Ruc: "+filtro.getRuc());
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase()+"%");
					    		   LOG.info("nombreUnidad: "+filtro.getNombreUnidad());

					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					    		   LOG.info("nombreUnidad: "+filtro.getNombreUnidad());
					          }
				    		  				    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		   LOG.info("registroHidrocarburos: "+filtro.getRegistroHidrocarburos());

					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					    		   LOG.info("registroHidrocarburos: "+filtro.getRegistroHidrocarburos());
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }

				    		  
			    		  } else {
				    		  LOG.info("----------No selecciono Actividad--------------");

			    			  query = getEm().createNamedQuery("FiltroTipoSolicitudXEstadoPhGnvGlp.findByFilterUnidSup");
				    		  
				    		  if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
					    		   query.setParameter("estado",filtro.getEstado().toUpperCase());
					    		    
					          } 
				    		  
				    		  if(filtro.getTipoRevisionSolicitud()!=null && !filtro.getTipoRevisionSolicitud().equals("")){
				    			  query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud().toUpperCase());							    		    
					          } 
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  				    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
			    			  
			    		  }
 
		    		  }else {
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud IML con Estado---------------------------------");  	
			    		  
			    		  if(filtro.getIdAgenteInstalacion() != null){
				    		  LOG.info("----------Selecciono Actividad--------------");
				    		  
				    		  query = getEm().createNamedQuery("FiltroTipoSolicitudXEstadoInspMantLimp.findByFilterIdActividad"); 
				    		  
				    		  if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
					    		   query.setParameter("estado",filtro.getEstado().toUpperCase());				    		    
					          }
				    		  
				    		  if(filtro.getIdAgenteInstalacion()!=null && !filtro.getIdAgenteInstalacion().equals("")){
				    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());			    		    
					          } 
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  		    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
				    		  
			    		  } else {
			    			  
			    			  LOG.info("----------No selecciono Actividad--------------");
			    			  
			    			  query = getEm().createNamedQuery("FiltroTipoSolicitudXEstadoInspMantLimp.findByFilterUnidSup");
				    		  
				    		  if(filtro.getEstado()!=null && !filtro.getEstado().equals("")){
					    		   query.setParameter("estado",filtro.getEstado().toUpperCase());					    		    
					          } 
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  			    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
			    		  }

		    		  }
				 }
				 
				if(filtro.getEstado().equals("0")){
		    		  LOG.info("-------------------No Selecciono Estado------------------");
		    		  
//		    		  if(filtro.getFecD().equals("off")) {
		    		  
                      if(filtro.getTipoRevisionSolicitud().equals("PRUEBA DE HERMETICIDAD") || filtro.getTipoRevisionSolicitud().equals("REPRUEBA CILINDRO GNV") || filtro.getTipoRevisionSolicitud().equals("PRUEBA TANQUE GLP")){ 
        	    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP sin Estado---------------------------------");  
        	    		  
        	    		  if(filtro.getIdAgenteInstalacion() != null){
				    		  LOG.info("----------Selecciono Actividad--------------");
				    		  
				    		  query = getEm().createNamedQuery("FiltroTipoSolicitudPhGnvGlp.findByFilterIdActividad");
				    		  
				    		  if(filtro.getTipoRevisionSolicitud()!=null && !filtro.getTipoRevisionSolicitud().equals("")){
				    			  query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud().toUpperCase());							    		    
					          } 
				    		  if(filtro.getIdAgenteInstalacion()!=null && !filtro.getIdAgenteInstalacion().equals("")){
				    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());				    		    
					          } 
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  				    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }

				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
				    		  
        	    		  } else {
        	    			  LOG.info("----------No selecciono Actividad--------------");
        	    			  
    			    		  query = getEm().createNamedQuery("FiltroTipoSolicitudPhGnvGlp.findByFilterUnidSup");

    			    		  if(filtro.getTipoRevisionSolicitud()!=null && !filtro.getTipoRevisionSolicitud().equals("")){
    			    			  query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud().toUpperCase());							    		    
    				          } 
    			    		  
    			    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
    				    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
    				    		    
    				          } else {				            	
    				               query.setParameter("codigoOsinerg","%");
    				          }
    			    		  
    			    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
    				    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
    				    		    
    				          } else {				            	
    				               query.setParameter("ruc","%");
    				          }
    			    		  
    			    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
    				    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
    				    		    
    				          } else {				            	
    				               query.setParameter("nombreUnidad","%");
    				          }
    			    		  			    		 
    			    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
    				    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
    				    		    
    				          } else {				            	
    				               query.setParameter("registroHidrocarburos","%");
    				          }
    			    		  
    			    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
        	    		  }

		    		  } else {
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud IML sin Estado---------------------------------");  	    		  

			    		  if(filtro.getIdAgenteInstalacion() != null){
				    		  LOG.info("----------Selecciono Actividad--------------");
				    		  
				    		  query = getEm().createNamedQuery("FiltroTipoSolicitudInspMantLimp.findByFilterIdActividad"); 
				    		  
				    		  if(filtro.getIdAgenteInstalacion()!=null && !filtro.getIdAgenteInstalacion().equals("")){
				    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());			    		    
					          } 
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  
				    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
				    		  
        	    		  } else {
        	    			  LOG.info("----------No selecciono Actividad--------------");
        	    			  
        	    			  query = getEm().createNamedQuery("FiltroTipoSolicitudInspMantLimp.findByFilterUnidSup");
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }				    		  
				    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
        	    		  }
		    		  }
//                      
//		    		  } else {
//		    			  
//		    			 //Agregado Nuevo
//						 if(filtro.getFecD().equals("on")) {
//							 LOG.info("----------Selecciono fecha de--------------");
//							 
//							 if(filtro.getTipoRevisionSolicitud().equals("PRUEBA DE HERMETICIDAD") || filtro.getTipoRevisionSolicitud().equals("REPRUEBA CILINDRO GNV") || filtro.getTipoRevisionSolicitud().equals("PRUEBA TANQUE GLP")){ 
//					    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP con Estado Sin Solicitud Asociada---------------------------------");  	    		  
//	
//					    		  if(filtro.getIdAgenteInstalacion() != null){
//						    		  LOG.info("----------Selecciono Actividad--------------");
//						    		  
//						    		  query = getEm().createNamedQuery("FiltroXFecInicioResultado.findByFilterIdActividad"); 
//				  		    		  
//						    		  if(filtro.getTipoRevisionSolicitud()!=null && !filtro.getTipoRevisionSolicitud().equals("")){
//						    			  query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud().toUpperCase());							    		    
//							          }
//						    		  
//						    		  if(filtro.getIdAgenteInstalacion()!=null && !filtro.getIdAgenteInstalacion().equals("")){
//						    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());			    		    
//							          } 
//						    		  
//						    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
//							    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
//							    		    
//							          } else {				            	
//							               query.setParameter("codigoOsinerg","%");
//							          }
//						    		  
//						    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
//							    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
//							    		    
//							          } else {				            	
//							               query.setParameter("ruc","%");
//							          }
//						    		  
//						    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
//							    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
//							    		    
//							          } else {				            	
//							               query.setParameter("nombreUnidad","%");
//							          }
//						    		  		    		 
//						    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
//							    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
//							    		    
//							          } else {				            	
//							               query.setParameter("registroHidrocarburos","%");
//							          }
//						    		  
//						    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
//							    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
//							    		   LOG.info("provincia: "+filtro.getProvincia());
//							    		    
//							          } else {				            	
//							               query.setParameter("provincia","%");
//							    		   LOG.info("provincia: "+filtro.getProvincia());
//							          }
//						    		  
//						    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
//							    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
//							    		   LOG.info("distrito: "+filtro.getDistrito());
//							    		    
//							          } else {				            	
//							               query.setParameter("distrito","%");
//							    		   LOG.info("distrito: "+filtro.getDistrito());
//							          }
//						    		  
//						    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
//							    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
//							    		   LOG.info("departamento: "+filtro.getDepartamento());
//							    		    
//							          } else {				            	
//							               query.setParameter("departamento","%");
//							    		   LOG.info("departamento: "+filtro.getDepartamento());
//							          }
//						    		  
//						    		  
//			   	    		  } else {
//			   	    			     LOG.info("----------No selecciono Actividad--------------");
//			   	    			  
//			   	    			     query = getEm().createNamedQuery("FiltroXFecInicioResultado.findByFilterUnidSup");						    		  
//						    		  
//			   	    			     if(filtro.getTipoRevisionSolicitud()!=null && !filtro.getTipoRevisionSolicitud().equals("")){
//						    			  query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud().toUpperCase());							    		    
//							          }
//			   	    			  
//						    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
//							    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
//							    		    
//							          } else {				            	
//							               query.setParameter("codigoOsinerg","%");
//							          }
//						    		  
//						    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
//							    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
//							    		    
//							          } else {				            	
//							               query.setParameter("ruc","%");
//							          }
//						    		  
//						    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
//							    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
//							    		    
//							          } else {				            	
//							               query.setParameter("nombreUnidad","%");
//							          }
//						    		  						    		 
//						    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
//							    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
//							    		    
//							          } else {				            	
//							               query.setParameter("registroHidrocarburos","%");
//							          }
//						    		  
//						    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
//							    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
//							    		   LOG.info("provincia: "+filtro.getProvincia());
//							    		    
//							          } else {				            	
//							               query.setParameter("provincia","%");
//							    		   LOG.info("provincia: "+filtro.getProvincia());
//							          }
//						    		  
//						    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
//							    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
//							    		   LOG.info("distrito: "+filtro.getDistrito());
//							    		    
//							          } else {				            	
//							               query.setParameter("distrito","%");
//							    		   LOG.info("distrito: "+filtro.getDistrito());
//							          }
//						    		  
//						    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
//							    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
//							    		   LOG.info("departamento: "+filtro.getDepartamento());
//							    		    
//							          } else {				            	
//							               query.setParameter("departamento","%");
//							    		   LOG.info("departamento: "+filtro.getDepartamento());
//							          }
//			   	    		     }
//			   	    		  }
//						 }
//						 //Fin agregado nuevo
//		    			  
//		    		  }
				 } 
			 }
			 
			if(filtro.getEstado().equals("off")) {
		 	 
				 if(filtro.getEstado2().equals("FP")){  
					 LOG.info("-------------------Selecciono Estado Fuera de Plazo-------------------");
					 
					  if(filtro.getFecD().equals("PRUEBA DE HERMETICIDAD") || filtro.getFecD().equals("REPRUEBA CILINDRO GNV") || filtro.getFecD().equals("PRUEBA TANQUE GLP")){ 
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP con estado Fuera de Plazo---------------------------------");  	    		  
			    		 
			    		  if(filtro.getIdAgenteInstalacion() != null){
				    		  LOG.info("----------Selecciono Actividad--------------");
				    		  
				    		  query = getEm().createNamedQuery("FiltroXFueraPlazo.findByFilterIdActividad"); 
		  		    		  
				    		  if(filtro.getIdAgenteInstalacion()!=null && !filtro.getIdAgenteInstalacion().equals("")){
				    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());			    		    
					          } 
				    		 
				    		  if(filtro.getFecD()!=null && !filtro.getFecD().equals("")){
				    			  query.setParameter("fecD",filtro.getFecD().toUpperCase());							    		    
					          }
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  		    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
				    		  
        	    		  } else {
        	    			  LOG.info("----------No selecciono Actividad--------------");
        	    			  
        	    			  query = getEm().createNamedQuery("FiltroXFueraPlazo.findByFilterUnidSup");						    		  
				    		  
        	    			  if(filtro.getFecD()!=null && !filtro.getFecD().equals("")){
				    			  query.setParameter("fecD",filtro.getFecD().toUpperCase());							    		    
					          }
        	    			  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  				    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
        	    		  }
			    		  
		    		  }else {
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud IML con Estado Estado Fuera de Plazo---------------------------------");  	    		  

			    		  if(filtro.getIdAgenteInstalacion() != null){
				    		  LOG.info("----------Selecciono Actividad--------------");
				    		  
				    		  query = getEm().createNamedQuery("FiltroTipoSolInspMantLimpXFueraPlazo.findByFilterIdActividad"); 
		  		    		  
				    		  if(filtro.getIdAgenteInstalacion()!=null && !filtro.getIdAgenteInstalacion().equals("")){
				    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());			    		    
					          } 
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  		    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
				    		  
        	    		  } else {
        	    			  LOG.info("----------No selecciono Actividad--------------");
        	    			  
    			    		  query = getEm().createNamedQuery("FiltroTipoSolInspMantLimpXFueraPlazo.findByFilterUnidSup");

    			    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
    				    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
    				    		    
    				          } else {				            	
    				               query.setParameter("codigoOsinerg","%");
    				          }
    			    		  
    			    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
    				    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
    				    		    
    				          } else {				            	
    				               query.setParameter("ruc","%");
    				          }
    			    		  
    			    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
    				    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
    				    		    
    				          } else {				            	
    				               query.setParameter("nombreUnidad","%");
    				          }
    			    		  			    		 
    			    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
    				    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
    				    		    
    				          } else {				            	
    				               query.setParameter("registroHidrocarburos","%");
    				          }
    			    		  
    			    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
        	    			  
        	    		  }
		    		  }
				 }
				 
				 
				 if(filtro.getEstado2().equals("SSA")) {
					 LOG.info("------------------Selecciono Estado Sin Solicitud Asociada-------------"); 
					 
					  if(filtro.getFecD().equals("PRUEBA DE HERMETICIDAD") || filtro.getFecD().equals("REPRUEBA CILINDRO GNV") || filtro.getFecD().equals("PRUEBA TANQUE GLP")){ 
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP con Estado Sin Solicitud Asociada---------------------------------");  	    		  

			    		  if(filtro.getIdAgenteInstalacion() != null){
				    		  LOG.info("----------Selecciono Actividad--------------");
				    		  
				    		  query = getEm().createNamedQuery("FiltroSolicitudesNoAsoc.findByFilterIdActividad"); 
		  		    		  
				    		  if(filtro.getFecD()!=null && !filtro.getFecD().equals("")){
				    			  query.setParameter("fecD",filtro.getFecD().toUpperCase());							    		    
					          }
				    		  
				    		  if(filtro.getIdAgenteInstalacion()!=null && !filtro.getIdAgenteInstalacion().equals("")){
				    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());			    		    
					          } 
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  		    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  
        	    		  } else {
        	    			  LOG.info("----------No selecciono Actividad--------------");
        	    			  
        	    			  query = getEm().createNamedQuery("FiltroSolicitudesNoAsoc.findByFilterUnidSup");						    		  
				    		  
        	    			  if(filtro.getFecD()!=null && !filtro.getFecD().equals("")){
				    			  query.setParameter("fecD",filtro.getFecD().toUpperCase());							    		    
					          }
        	    			  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  						    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
        	    		  }
			    		  
		    		  }else {
			    		  LOG.info("--------------------------Selecciono Tipo de solicitud IML con Estado Sin Solicitud Asociada---------------------------------");  	    		  

			    		  if(filtro.getIdAgenteInstalacion() != null){
				    		  LOG.info("----------Selecciono Actividad--------------");
				    		  
				    		  query = getEm().createNamedQuery("FiltroTipoSolInspMantLimpNoAsoc.findByFilterIdActividad"); 
		  		    		  
				    		  if(filtro.getIdAgenteInstalacion()!=null && !filtro.getIdAgenteInstalacion().equals("")){
				    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());			    		    
					          } 
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }
				    		  		    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }	
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
				    		  
        	    		  } else {
        	    			  LOG.info("----------No selecciono Actividad--------------");
        	    			  
        	    			  query = getEm().createNamedQuery("FiltroTipoSolInspMantLimpNoAsoc.findByFilterUnidSup");						    		  
				    		  
				    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
					    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("codigoOsinerg","%");
					          }
				    		  
				    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
					    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("ruc","%");
					          }
				    		  
				    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
					    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("nombreUnidad","%");
					          }				    		  
				    		 
				    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
					    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
					    		    
					          } else {				            	
					               query.setParameter("registroHidrocarburos","%");
					          }
				    		  
				    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
					    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					    		    
					          } else {				            	
					               query.setParameter("provincia","%");
					    		   LOG.info("provincia: "+filtro.getProvincia());
					          }
				    		  
				    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
					    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					    		    
					          } else {				            	
					               query.setParameter("distrito","%");
					    		   LOG.info("distrito: "+filtro.getDistrito());
					          }
				    		  
				    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
					    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					    		    
					          } else {				            	
					               query.setParameter("departamento","%");
					    		   LOG.info("departamento: "+filtro.getDepartamento());
					          }
        	    		  }
		    		  }
				 }
			 }
			
//			 if(filtro.getFecD().equals("on")) {
//				 LOG.info("----------Selecciono fecha de--------------");
//				 
//				 if(filtro.getTipoRevisionSolicitud().equals("PRUEBA DE HERMETICIDAD") || filtro.getTipoRevisionSolicitud().equals("REPRUEBA CILINDRO GNV") || filtro.getTipoRevisionSolicitud().equals("PRUEBA TANQUE GLP")){ 
//		    		  LOG.info("--------------------------Selecciono Tipo de solicitud PH,GNV y GLP con Estado Sin Solicitud Asociada---------------------------------");  	    		  
//
//		    		  if(filtro.getIdAgenteInstalacion() != null){
//			    		  LOG.info("----------Selecciono Actividad--------------");
//			    		  
//			    		  query = getEm().createNamedQuery("FiltroXFecInicioResultado.findByFilterIdActividad"); 
//	  		    		  
//			    		  if(filtro.getTipoRevisionSolicitud()!=null && !filtro.getTipoRevisionSolicitud().equals("")){
//			    			  query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud().toUpperCase());							    		    
//				          }
//			    		  
//			    		  if(filtro.getIdAgenteInstalacion()!=null && !filtro.getIdAgenteInstalacion().equals("")){
//			    			  query.setParameter("idAgenteInstalacion",filtro.getIdAgenteInstalacion());			    		    
//				          } 
//			    		  
//			    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
//				    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
//				    		    
//				          } else {				            	
//				               query.setParameter("codigoOsinerg","%");
//				          }
//			    		  
//			    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
//				    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
//				    		    
//				          } else {				            	
//				               query.setParameter("ruc","%");
//				          }
//			    		  
//			    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
//				    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
//				    		    
//				          } else {				            	
//				               query.setParameter("nombreUnidad","%");
//				          }
//			    		  		    		 
//			    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
//				    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
//				    		    
//				          } else {				            	
//				               query.setParameter("registroHidrocarburos","%");
//				          }
//			    		  
//			    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
//				    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
//				    		   LOG.info("provincia: "+filtro.getProvincia());
//				    		    
//				          } else {				            	
//				               query.setParameter("provincia","%");
//				    		   LOG.info("provincia: "+filtro.getProvincia());
//				          }
//			    		  
//			    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
//				    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
//				    		   LOG.info("distrito: "+filtro.getDistrito());
//				    		    
//				          } else {				            	
//				               query.setParameter("distrito","%");
//				    		   LOG.info("distrito: "+filtro.getDistrito());
//				          }
//			    		  
//			    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
//				    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
//				    		   LOG.info("departamento: "+filtro.getDepartamento());
//				    		    
//				          } else {				            	
//				               query.setParameter("departamento","%");
//				    		   LOG.info("departamento: "+filtro.getDepartamento());
//				          }
//			    		  
//			    		  
//   	    		  } else {
//   	    			     LOG.info("----------No selecciono Actividad--------------");
//   	    			  
//   	    			     query = getEm().createNamedQuery("FiltroXFecInicioResultado.findByFilterUnidSup");						    		  
//			    		  
//   	    			     if(filtro.getTipoRevisionSolicitud()!=null && !filtro.getTipoRevisionSolicitud().equals("")){
//			    			  query.setParameter("tipoRevisionSolicitud",filtro.getTipoRevisionSolicitud().toUpperCase());							    		    
//				          }
//   	    			  
//			    		  if(filtro.getCodigoOsinerg()!=null && !filtro.getCodigoOsinerg().equals("")){
//				    		   query.setParameter("codigoOsinerg","%"+filtro.getCodigoOsinerg().toUpperCase());
//				    		    
//				          } else {				            	
//				               query.setParameter("codigoOsinerg","%");
//				          }
//			    		  
//			    		  if(filtro.getRuc()!=null && !filtro.getRuc().equals("")){
//				    		   query.setParameter("ruc","%"+filtro.getRuc().toUpperCase());
//				    		    
//				          } else {				            	
//				               query.setParameter("ruc","%");
//				          }
//			    		  
//			    		  if(filtro.getNombreUnidad()!=null && !filtro.getNombreUnidad().equals("")){
//				    		   query.setParameter("nombreUnidad","%"+filtro.getNombreUnidad().toUpperCase());
//				    		    
//				          } else {				            	
//				               query.setParameter("nombreUnidad","%");
//				          }
//			    		  						    		 
//			    		  if(filtro.getRegistroHidrocarburos()!=null && !filtro.getRegistroHidrocarburos().equals("")){
//				    		   query.setParameter("registroHidrocarburos","%"+filtro.getRegistroHidrocarburos().toUpperCase());
//				    		    
//				          } else {				            	
//				               query.setParameter("registroHidrocarburos","%");
//				          }
//			    		  
//			    		  if(filtro.getProvincia()!=null && !filtro.getProvincia().equals("")){
//				    		   query.setParameter("provincia","%"+filtro.getProvincia().toUpperCase()+"%");
//				    		   LOG.info("provincia: "+filtro.getProvincia());
//				    		    
//				          } else {				            	
//				               query.setParameter("provincia","%");
//				    		   LOG.info("provincia: "+filtro.getProvincia());
//				          }
//			    		  
//			    		  if(filtro.getDistrito()!=null && !filtro.getDistrito().equals("")){
//				    		   query.setParameter("distrito","%"+filtro.getDistrito().toUpperCase()+"%");
//				    		   LOG.info("distrito: "+filtro.getDistrito());
//				    		    
//				          } else {				            	
//				               query.setParameter("distrito","%");
//				    		   LOG.info("distrito: "+filtro.getDistrito());
//				          }
//			    		  
//			    		  if(filtro.getDepartamento()!=null && !filtro.getDepartamento().equals("")){
//				    		   query.setParameter("departamento","%"+filtro.getDepartamento().toUpperCase()+"%");
//				    		   LOG.info("departamento: "+filtro.getDepartamento());
//				    		    
//				          } else {				            	
//				               query.setParameter("departamento","%");
//				    		   LOG.info("departamento: "+filtro.getDepartamento());
//				          }
//   	    		     }
//   	    		  }
//			 }
			 			 
		 }
		
	    return query;
	       
   }

}
