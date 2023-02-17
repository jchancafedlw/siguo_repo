package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.UnidadSupervisadaVDAO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaVDTO;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaVService;


@Service("unidadSupervisadaServiceV")
public class UnidadSupervisadaVServiceImpl implements UnidadSupervisadaVService{

	private static final Logger LOG = LoggerFactory.getLogger(UnidadSupervisadaServiceImpl.class);

	@Inject 
	UnidadSupervisadaVDAO unidadSupervisadaVDAO;

	@Override
	@Transactional(readOnly = true)
	public List<UnidadSupervisadaVDTO> ListarUnidadSupervisada(UnidadSupervisadaFilter filtro) {
		LOG.info("UnidadSupervisadaVServiceImpl - ListarUnidadSupervisada - Inicio");
		 List<UnidadSupervisadaVDTO> retorno=null;
	        try{
	            retorno = unidadSupervisadaVDAO.find(filtro);
	            LOG.info("cuenta -size: "+retorno.size());

	            LOG.info("UnidadSupervisadaVServiceImpl - ListarUnidadSupervisada - Fin");
	        }catch(Exception ex){
	        	LOG.error("UnidadSupervisadaVServiceImpl - ListarUnidadSupervisada - Ocurrio un error ",ex);
	            LOG.error("Error en listar UnidadSupervisadaV",ex);
	        }
	        return retorno;
	}
	
}
