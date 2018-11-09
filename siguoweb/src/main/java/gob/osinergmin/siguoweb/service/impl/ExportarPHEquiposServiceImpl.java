package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dao.ExportarPHEquiposDAO;
import gob.osinergmin.siguoweb.dao.ExportarPHInspectoresDAO;
import gob.osinergmin.siguoweb.dao.ExportarRepruebaGnvDAO;
import gob.osinergmin.siguoweb.dto.ExportarPHEquiposDTO;
import gob.osinergmin.siguoweb.dto.ExportarPHInspectoresDTO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.ExportarPHEquiposService;
import gob.osinergmin.siguoweb.service.ExportarPHInspectoresService;
import gob.osinergmin.siguoweb.service.ExportarRepruebaGnvService;

@Service("ExportarPHEquiposService")
public class ExportarPHEquiposServiceImpl implements ExportarPHEquiposService{
	private static final Logger LOG = LoggerFactory.getLogger(ExportarPHEquiposServiceImpl.class);
    @Inject
    private ExportarPHEquiposDAO exportarPHEquiposDAO;
	
    @Override
	public List<ExportarPHEquiposDTO> ListarPHEquipos(FiltroUnidadSupervisada filtro) {

    	 LOG.info("Listar Equipos de Prueb. Herm.");
         
    	 List<ExportarPHEquiposDTO> retorno=null;
    	         
    	 try{
    		 retorno = exportarPHEquiposDAO.FindPHEquipos(filtro);
    		 LOG.info("cuenta -size: "+retorno.size());
    		 
         }catch(Exception ex){
             LOG.error("ERROR ExportarPHEquiposServiceImpl: ",ex.getMessage());
         }
         return retorno;
	}
	
}
