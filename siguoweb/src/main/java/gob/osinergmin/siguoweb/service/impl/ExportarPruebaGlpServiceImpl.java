package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ExportarPruebaGlpDAO;
import gob.osinergmin.siguoweb.dto.ExportarPruebaGlpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.ExportarPruebaGlpService;

@Service("ExportarPruebaGlpService")
public class ExportarPruebaGlpServiceImpl implements ExportarPruebaGlpService{
	private static final Logger LOG = LoggerFactory.getLogger(ExportarPruebaGlpServiceImpl.class);
    @Inject
    private ExportarPruebaGlpDAO exportarPruebaGlp;

	@Override
	public List<ExportarPruebaGlpDTO> ListarPruebaGlp(FiltroUnidadSupervisada filtro) {
		LOG.info("Listar Inspectores de Prueb. Herm.");
         
    	 List<ExportarPruebaGlpDTO> retorno=null;
         
    	 try{
    		 retorno = exportarPruebaGlp.FindPruebaGlp(filtro);
    		 LOG.info("cuenta -size: "+retorno.size());
    		 
         }catch(Exception ex){
             LOG.error("",ex);
         }
         return retorno;
	}

}
