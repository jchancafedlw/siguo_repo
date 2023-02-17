package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ResultadoRevisionDAO;
import gob.osinergmin.siguoweb.dto.ResultadoRevisionDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoRevisionFilter;
import gob.osinergmin.siguoweb.service.ResultadoRevisionService;


@Service("ResultadoRevisionService")
public class ResultadoRevisionServiceImpl implements ResultadoRevisionService{
	private static final Logger LOG = LoggerFactory.getLogger(ResultadoRevisionServiceImpl.class);
	
	@Inject
	ResultadoRevisionDAO resultadoRevDao;


	@Override
	public List<ResultadoRevisionDTO> listarResultadoRevision(ResultadoRevisionFilter filtro) {
		
		LOG.info("ResultadoRevisionServiceImpl - listarResultadoRevision - Inicio");
		List<ResultadoRevisionDTO> retorno=null;
        try{
            retorno = resultadoRevDao.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("ResultadoRevisionServiceImpl - listarResultadoRevision - Fin");
        }catch(Exception ex){
            LOG.error("ResultadoRevisionServiceImpl - listarResultadoRevision - Ocurrio un error ",ex);
        }
        return retorno;
	}

}
