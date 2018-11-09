package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dao.ExportarPruebaHermeticidadDAO;
import gob.osinergmin.siguoweb.dto.ExportarPruebaHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.service.ExportarPruebaHermeticidadService;

@Service("ExportarPruebaHermeticidadService")
public class ExportarPruebaHermeticidadServiceImpl implements ExportarPruebaHermeticidadService{
	private static final Logger LOG = LoggerFactory.getLogger(ExportarPruebaHermeticidadServiceImpl.class);

	@Inject
	ExportarPruebaHermeticidadDAO exportarPruebaHermeticidadDAO;

	@Override
	public List<ExportarPruebaHermeticidadDTO> listarPruebaHermeticidad(FiltroUnidadSupervisada filtro) {
		List<ExportarPruebaHermeticidadDTO> retorno=null;
		
        try{        	
            retorno = exportarPruebaHermeticidadDAO.find(filtro);
            LOG.info("retorno size: "+retorno.size());
            
        }catch(Exception ex){
        	
            LOG.error("Error en listar Prueba Tanque GLP: ",ex);
            
        }
        return retorno;
	}

}
