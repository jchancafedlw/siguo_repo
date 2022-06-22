package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.siguoweb.dao.FiltroTipoSolicitudDAO;
import gob.osinergmin.siguoweb.dto.FiltroInspMantLimpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.FiltroTipoSolicitudService;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("FiltroTipoSolicitudService")
public class FiltroTipoSolicitudServiceImpl implements FiltroTipoSolicitudService{
	private static final Logger LOG = LoggerFactory.getLogger(FiltroTipoSolicitudServiceImpl.class);
    @Inject
    private FiltroTipoSolicitudDAO filtroTipoSolicitudDAO;
	
    @Override
	public List<FiltroInspMantLimpDTO> ListarXTipoSolicitud(FiltroUnidadSupervisada filtro) {

    	 LOG.info("ListarXTipoSolicitud");
         
    	 List<FiltroInspMantLimpDTO> retorno=null;
         
    	 try{
    		 retorno = filtroTipoSolicitudDAO.FindXTipoSolicitud(filtro);

    		 LOG.info("cuenta -size: "+retorno.size());
    		 
         }catch(Exception ex){
             LOG.error("",ex);
         }
         return retorno;
	}

	@Override
	public List<FiltroInspMantLimpDTO> ListarTipoSolicitudXEstado(FiltroUnidadSupervisada filtro) {
	
		 LOG.info("ListarTipoSolicitudXEstado");
        
	   	 List<FiltroInspMantLimpDTO> retorno=null;
	        
	   	 try{
	   		 retorno = filtroTipoSolicitudDAO.FindTipoSolicitudXEstado(filtro);
	   		 LOG.info("cuenta -size: "+retorno.size());
	   		 
	        }catch(Exception ex){
	            LOG.error("",ex);
	        }
	        return retorno;
	}

	@Override
	public List<FiltroInspMantLimpDTO> ListarTipoSolicitudXFecInicioResultado(FiltroUnidadSupervisada filtro) {
		
		LOG.info("ListarTipoSolicitudXFecInicioResultado");
        
	   	 List<FiltroInspMantLimpDTO> retorno=null;
	        
	   	 try{
	   		 retorno = filtroTipoSolicitudDAO.FindTipoSolicitudXFecInicioResultado(filtro);
	   		 LOG.info("cuenta -size: "+retorno.size());
	   		 
	        }catch(Exception ex){
	            LOG.error("",ex);
	        }
	        return retorno;
	}

	@Override
	public List<FiltroInspMantLimpDTO> ListarTipoSolicitudXEstado2(FiltroUnidadSupervisada filtro) {
		 LOG.info("ListarTipoSolicitudXEstado2");
        
	   	 List<FiltroInspMantLimpDTO> retorno=null;
	        
	   	 try{
	   		 retorno = filtroTipoSolicitudDAO.FindTipoSolicitudXEstado2(filtro);
	   		 LOG.info("cuenta -size: "+retorno.size());
	   		 
	        }catch(Exception ex){
	            LOG.error("",ex);
	        }
	        return retorno;
	}

	@Override
	public List<FiltroInspMantLimpDTO> ListarMdiwsSiguo(FiltroUnidadSupervisada filtro) {
		 LOG.info("ListarMdiwsSiguo");
        
	   	 List<FiltroInspMantLimpDTO> retorno=null;
	        
	   	 try{
	   		 retorno = filtroTipoSolicitudDAO.FindMdiwsSiguo(filtro);
	   		 LOG.info("cuenta -size: "+retorno.size());
	   		 
	        }catch(Exception ex){
	            LOG.error("",ex);
	        }
	        return retorno;
	} 
}
