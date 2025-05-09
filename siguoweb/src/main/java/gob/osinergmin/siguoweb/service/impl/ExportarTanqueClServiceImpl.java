package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ExportarTanqueClDAO;
import gob.osinergmin.siguoweb.dto.ExportarExcelTanquesClDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.ExportarTanqueClService;

@Service("ExportarTanqueClService")
public class ExportarTanqueClServiceImpl implements ExportarTanqueClService{
	private static final Logger LOG = LoggerFactory.getLogger(ExportarTanqueClServiceImpl.class);
    @Inject
    private ExportarTanqueClDAO exportarTanqueCl;

	@Override
	public List<ExportarExcelTanquesClDTO> ListarTanqueCl(FiltroUnidadSupervisada filtro) {
		LOG.info("Listar Tanque Cl.");
        
   	 List<ExportarExcelTanquesClDTO> retorno=null;
        
   	 try{
   		 retorno = exportarTanqueCl.FindTanquesCl(filtro);
   		 LOG.info("cuenta -size: "+retorno.size());
   		 
        }catch(Exception ex){
            LOG.error("",ex);
        }
        return retorno;
	}

}
