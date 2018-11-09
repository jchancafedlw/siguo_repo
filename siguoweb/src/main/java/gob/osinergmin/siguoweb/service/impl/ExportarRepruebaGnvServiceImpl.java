package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dao.ExportarRepruebaGnvDAO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.ExportarRepruebaGnvService;

@Service("ExportarRepruebaGnvService")
public class ExportarRepruebaGnvServiceImpl implements ExportarRepruebaGnvService{
	private static final Logger LOG = LoggerFactory.getLogger(ExportarRepruebaGnvServiceImpl.class);
    @Inject
    private ExportarRepruebaGnvDAO exportarRepruebaGnvDAO;
	
    @Override
	public List<ExportarRepruebaGnvDTO> ListarRepruebaGnv(FiltroUnidadSupervisada filtro) {

    	 LOG.info("Listar Reprueba Gnv");
         
    	 List<ExportarRepruebaGnvDTO> retorno=null;
         
    	 try{
    		 retorno = exportarRepruebaGnvDAO.FindRepruebaGnv(filtro);
    		 LOG.info("cuenta -size: "+retorno.size());
    		 
         }catch(Exception ex){
             LOG.error("",ex);
         }
         return retorno;
	}
	
}
