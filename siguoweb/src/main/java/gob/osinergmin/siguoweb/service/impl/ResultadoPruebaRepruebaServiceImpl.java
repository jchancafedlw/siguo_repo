package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ResultadoPruebaRepruebaDAO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.service.ResultadoPruebaRepruebaService;



@Service("ResultadoPruebaRepruebaService")
public class ResultadoPruebaRepruebaServiceImpl implements ResultadoPruebaRepruebaService  {
	private static final Logger LOG = LoggerFactory.getLogger(ResultadoPruebaRepruebaServiceImpl.class);

	@Inject
	ResultadoPruebaRepruebaDAO resultadoPruebaRepruebaDao;

 
	@Override
	public List<ResultadoPruebaRepruebaDTO> listarResultadoPruebaReprueba(ResultadoPruebaRepruebaFilter filtro) {
		LOG.info("ResultadoPruebaRepruebaServiceImpl - listarResultadoPruebaReprueba - Inicio");
		List<ResultadoPruebaRepruebaDTO> retorno=null;
		
        try{
        	
            retorno = resultadoPruebaRepruebaDao.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
           LOG.info("ResultadoPruebaRepruebaServiceImpl - listarResultadoPruebaReprueba - Fin"); 
        }catch(Exception ex){
        	
            LOG.error("ResultadoPruebaRepruebaServiceImpl - listarResultadoPruebaReprueba - ",ex);
            
        }
        return retorno;
	}
}
