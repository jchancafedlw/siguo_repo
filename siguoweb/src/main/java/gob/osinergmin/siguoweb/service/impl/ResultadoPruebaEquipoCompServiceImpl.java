package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ResultadoPruebaEquipoCompDAO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaEquipoCompDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaEquipoCompFilter;
import gob.osinergmin.siguoweb.service.ResultadoPruebaEquipoCompService;

@Service("ResultadoPruebaEquipoCompService")
public class ResultadoPruebaEquipoCompServiceImpl implements ResultadoPruebaEquipoCompService  {
private static final Logger LOG = LoggerFactory.getLogger(ResultadoPruebaEquipoCompServiceImpl.class);
	
	@Inject
	ResultadoPruebaEquipoCompDAO resultadoPruebaEquipoCompDao;

	
	@Override
	public List<ResultadoPruebaEquipoCompDTO> consultarResultadoPruebaEquipoComp(ResultadoPruebaEquipoCompFilter filtro) {
		
		LOG.info("ResultadoPruebaEquipoCompServiceImpl - consultarResultadoPruebaEquipoComp - Inicio");
        List<ResultadoPruebaEquipoCompDTO> retorno=null;
		
        try{
        	
            retorno = resultadoPruebaEquipoCompDao.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            
            LOG.info("ResultadoPruebaEquipoCompServiceImpl - consultarResultadoPruebaEquipoComp - Fin");
        }catch(Exception ex){
        	
            LOG.error("ResultadoPruebaEquipoCompServiceImpl - consultarResultadoPruebaEquipoComp - Ocurrio un error ",ex);
            
        }
        return retorno;
	}
	

}
