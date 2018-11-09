package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dao.ExportarPHInspectoresDAO;
import gob.osinergmin.siguoweb.dao.ExportarRepruebaGnvDAO;
import gob.osinergmin.siguoweb.dto.ExportarPHInspectoresDTO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.ExportarPHInspectoresService;
import gob.osinergmin.siguoweb.service.ExportarRepruebaGnvService;

@Service("ExportarPHInspectoresService")
public class ExportarPHInspectoresServiceImpl implements ExportarPHInspectoresService{
	private static final Logger LOG = LoggerFactory.getLogger(ExportarPHInspectoresServiceImpl.class);
    @Inject
    private ExportarPHInspectoresDAO exportarPHInspectoresDAO;
	
    @Override
	public List<ExportarPHInspectoresDTO> ListarPHInspectores(FiltroUnidadSupervisada filtro) {

    	 LOG.info("Listar Inspectores de Prueb. Herm.");
         
    	 List<ExportarPHInspectoresDTO> retorno=null;
         
    	 try{
    		 retorno = exportarPHInspectoresDAO.FindPHInspectores(filtro);
    		 LOG.info("cuenta -size: "+retorno.size());
    		 
         }catch(Exception ex){
             LOG.error("",ex);
         }
         return retorno;
	}
	
}
