package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ResultadoPersonaNaturalDAO;
import gob.osinergmin.siguoweb.dto.ResultadoPersonaNaturalDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPersonaNaturalFilter;
import gob.osinergmin.siguoweb.service.ResultadoPersonaNaturalService;


@Service("ResultadoPersonaNaturalService")
public class ResultadoPersonaNaturalServiceImpl implements ResultadoPersonaNaturalService {
	private static final Logger LOG = LoggerFactory.getLogger(ResultadoPersonaNaturalServiceImpl.class);
	
	@Inject
	ResultadoPersonaNaturalDAO resultadoPsnaNtalDao;
	
	@Override
	@Transactional(readOnly = true)
	public List<ResultadoPersonaNaturalDTO> listarResultadoPersonaNatural(ResultadoPersonaNaturalFilter filtro) {
		LOG.info("ResultadoPersonaNaturalServiceImpl - listarResultadoPersonaNatural - Inicio");
		List<ResultadoPersonaNaturalDTO> retorno=null;
        try{
            retorno = resultadoPsnaNtalDao.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("ResultadoPersonaNaturalServiceImpl - listarResultadoPersonaNatural - Fin");
        }catch(Exception ex){
            LOG.error("ResultadoPersonaNaturalServiceImpl - listarResultadoPersonaNatural - Ocurrio un error ",ex);
        }
        return retorno;
	}
}
