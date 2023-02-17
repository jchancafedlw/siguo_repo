package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ProgramacionDAO;
import gob.osinergmin.siguoweb.dto.ProgramacionVDTO;
import gob.osinergmin.siguoweb.dto.filter.ProgramacionFilter;
import gob.osinergmin.siguoweb.service.ProgramacionService;


@Service("programacionService")
public class ProgramacionServiceImpl implements  ProgramacionService{
	
	 private static final Logger LOG = LoggerFactory.getLogger(ProgramacionServiceImpl.class);
	    
	    @Inject
	    ProgramacionDAO programacionDAO;


		@Override
		@Transactional(readOnly = true)
		public List<ProgramacionVDTO> ListarProgramacion(ProgramacionFilter filtro) {
			LOG.info("ProgramacionServiceImpl - ListarProgramacion - Inicio");
			List<ProgramacionVDTO> retorno=null;
	        try{
	            retorno = programacionDAO.findV(filtro);
	            LOG.info("cuenta -size: "+retorno.size());
	            LOG.info("ProgramacionServiceImpl - ListarProgramacion - Fin");
	        }catch(Exception ex){
	            LOG.error("ProgramacionServiceImpl - ListarProgramacion - Ocurrio un error ",ex);
	        }
	        return retorno;
		}
		
		@Override
		public List<ProgramacionVDTO> ProgramacionesVencidas(ProgramacionFilter filtro) {
			LOG.info("ProgramacionServiceImpl - ProgramacionesVencidas - Inicio");
			List<ProgramacionVDTO> retorno=null;
	        try{
	            retorno = programacionDAO.findProgramacionesVencidas(filtro);
	            LOG.info("cuenta -size: "+retorno.size());
	            LOG.info("ProgramacionServiceImpl - ProgramacionesVencidas - Fin");
	        }catch(Exception ex){
	            LOG.error("ProgramacionServiceImpl - ProgramacionesVencidas - Ocurrio un error ",ex);
	        }
	        return retorno;
		}

}
