package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ResultadoPruebaPersonalDAO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaPersonalDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaPersonalFilter;
import gob.osinergmin.siguoweb.service.ResultadoPruebaPersonalService;


@Service("ResultadoPruebaPersonalService")
public class ResultadoPruebaPersonalServiceImpl implements ResultadoPruebaPersonalService{
	private static final Logger LOG = LoggerFactory.getLogger(ResultadoPruebaPersonalServiceImpl.class);

	@Inject
	ResultadoPruebaPersonalDAO resultadoPruebaPersonalDao;

	@Override
	public List<ResultadoPruebaPersonalDTO> consultarResultadoPruebaPersonalV(ResultadoPruebaPersonalFilter filtro) {
		LOG.info("ResultadoPruebaPersonalServiceImpl - consultarResultadoPruebaPersonalV - Inicio");
        List<ResultadoPruebaPersonalDTO> retorno=null;
		
        try{
        	
            retorno = resultadoPruebaPersonalDao.find2(filtro);
           LOG.info("ResultadoPruebaPersonalServiceImpl - consultarResultadoPruebaPersonalV - Fin"); LOG.info("cuenta -size: "+retorno.size());
            
        }catch(Exception ex){
        	
            LOG.error("ResultadoPruebaPersonalServiceImpl - consultarResultadoPruebaPersonalV - Ocurrio un error ",ex);
            
        }
        return retorno;
	}
	
	@Override
	public List<ResultadoPruebaPersonalDTO> consultarResultadoPruebaPersonal(ResultadoPruebaPersonalFilter filtro) {
		LOG.info("ResultadoPruebaPersonalServiceImpl - consultarResultadoPruebaPersonal - Inicio");
        List<ResultadoPruebaPersonalDTO> retorno=null;
		
        try{
        	
            retorno = resultadoPruebaPersonalDao.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("ResultadoPruebaPersonalServiceImpl - consultarResultadoPruebaPersonal - Fin");
        }catch(Exception ex){
        	
            LOG.error("ResultadoPruebaPersonalServiceImpl - consultarResultadoPruebaPersonal - Ocurrio un error ",ex);
            
        }
        return retorno;
	}
	
}
