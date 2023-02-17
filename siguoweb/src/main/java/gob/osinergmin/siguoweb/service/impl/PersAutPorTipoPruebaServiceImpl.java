package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.PersAutPorTipoPruebaDAO;
import gob.osinergmin.siguoweb.dto.PersAutPorTipoPruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.PersAutPorTipoPruebaFilter;
import gob.osinergmin.siguoweb.service.PersAutPorTipoPruebaService;



@Service("persAutPorTipoPruebaService")
public class PersAutPorTipoPruebaServiceImpl implements PersAutPorTipoPruebaService{
	private static final Logger LOG = LoggerFactory.getLogger(PersAutPorTipoPruebaServiceImpl.class);

	@Inject 
	PersAutPorTipoPruebaDAO persAutPorTipoPruebaDAO;

	@Override
	@Transactional(readOnly = true)
	public List<PersAutPorTipoPruebaDTO> ListarPersonalAutorizado(PersAutPorTipoPruebaFilter filtro) {
		
		LOG.info("PersAutPorTipoPruebaServiceImpl - ListarPersonalAutorizado - Inicio");
		 List<PersAutPorTipoPruebaDTO> retorno=null;
	        
		 try{
            retorno = persAutPorTipoPruebaDAO.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("PersAutPorTipoPruebaServiceImpl - ListarPersonalAutorizado - Fin");
        }catch(Exception ex){
            LOG.error("PersAutPorTipoPruebaServiceImpl - ListarPersonalAutorizado - Ocurrio un error ",ex);
        }
		 
	        return retorno;
	}
}
