package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.siguoweb.dao.ResultadoDocumentoDAO;
import gob.osinergmin.siguoweb.dto.ResultadoDocumentoDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoDocumentoFilter;
import gob.osinergmin.siguoweb.service.ResultadoDocumentoService;

@Service("ResultadoDocumentoService")
public class ResultadoDocumentoServiceImpl implements ResultadoDocumentoService{
	private static final Logger LOG = LoggerFactory.getLogger(ResultadoDocumentoServiceImpl.class);
	
	@Inject
	ResultadoDocumentoDAO resultadoDocDao;
	
	@Override
	@Transactional(readOnly = true)
	public List<ResultadoDocumentoDTO> listarResultadoDocumento(ResultadoDocumentoFilter filtro) {
		LOG.info("ResultadoDocumentoServiceImpl - listarResultadoDocumento - Inicio");
		List<ResultadoDocumentoDTO> retorno=null;
        try{
            retorno = resultadoDocDao.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("ResultadoDocumentoServiceImpl - listarResultadoDocumento - Fin");
        }catch(Exception e){
            LOG.error("ResultadoDocumentoServiceImpl - listarResultadoDocumento - Ocurrio un error ",e);
        }
        return retorno;
	}


}
