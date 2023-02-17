package gob.osinergmin.siguoweb.service.impl;

import java.util.List;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import gob.osinergmin.siguoweb.dao.ResultadoPruebaDocumentoDAO;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaDocumentoVDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaDocumentoFilter;
import gob.osinergmin.siguoweb.service.ResultadoPruebaDocumentoService;


@Service("ResultadoPruebaDocumentoService")
public class ResultadoPruebaDocumentoServiceImpl implements ResultadoPruebaDocumentoService{
	private static final Logger LOG = LoggerFactory.getLogger(ResultadoPruebaDocumentoServiceImpl.class);

	@Inject
	ResultadoPruebaDocumentoDAO resultadoPruebaDocumentoDao;


	@Override
	public List<ResultadoPruebaDocumentoVDTO> listarResultadoPruebaDocumento(ResultadoPruebaDocumentoFilter filtro) {
LOG.info("ResultadoPruebaDocumentoServiceImpl - listarResultadoPruebaDocumento - Inicio");
       List<ResultadoPruebaDocumentoVDTO> retorno=null;
		
        try{
        	
            retorno = resultadoPruebaDocumentoDao.find(filtro);
            LOG.info("cuenta -size: "+retorno.size());
            LOG.info("ResultadoPruebaDocumentoServiceImpl - listarResultadoPruebaDocumento - Fin");
        }catch(Exception ex){
        	
            LOG.error("ResultadoPruebaDocumentoServiceImpl - listarResultadoPruebaDocumento - Ocurrio un error ",ex);
            
        }
        return retorno;
	}

}
