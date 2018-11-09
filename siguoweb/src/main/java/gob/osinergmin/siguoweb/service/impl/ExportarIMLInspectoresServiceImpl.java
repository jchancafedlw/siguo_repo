package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dao.ExportarIMLInspectoresDAO;
import gob.osinergmin.siguoweb.dao.ExportarPHInspectoresDAO;
import gob.osinergmin.siguoweb.dao.ExportarProgramaIMLDAO;
import gob.osinergmin.siguoweb.dao.ExportarRepruebaGnvDAO;
import gob.osinergmin.siguoweb.dto.ExportarIMLInspectoresDTO;
import gob.osinergmin.siguoweb.dto.ExportarPHInspectoresDTO;
import gob.osinergmin.siguoweb.dto.ExportarProgramaIMLDTO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.ExportarIMLInspectoresService;
import gob.osinergmin.siguoweb.service.ExportarPHInspectoresService;
import gob.osinergmin.siguoweb.service.ExportarProgramaIMLService;
import gob.osinergmin.siguoweb.service.ExportarRepruebaGnvService;

@Service("ExportarIMLInspectoresService")
public class ExportarIMLInspectoresServiceImpl implements ExportarIMLInspectoresService{
	private static final Logger LOG = LoggerFactory.getLogger(ExportarIMLInspectoresServiceImpl.class);
    @Inject
    private ExportarIMLInspectoresDAO exportarIMLInspectoresDAO;
	
    @Override
	public List<ExportarIMLInspectoresDTO> ListarIMLInspectores(FiltroUnidadSupervisada filtro) {

    	 LOG.info("Listar Inspectores de IML.");
         
    	 List<ExportarIMLInspectoresDTO> retorno=null;
         
    	 try{
    		 retorno = exportarIMLInspectoresDAO.FindIMLInspectores(filtro);
    		 LOG.info("cuenta -size: "+retorno.size());
    		 
         }catch(Exception ex){
             LOG.error("",ex);
         }
         return retorno;
	}
	
}
