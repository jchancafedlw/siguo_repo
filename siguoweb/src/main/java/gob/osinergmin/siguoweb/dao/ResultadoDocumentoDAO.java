package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoDocumentoDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoDocumentoFilter;
import gob.osinergmin.siguoweb.service.exception.ResultadoDocumentoException;


public interface ResultadoDocumentoDAO {
	public List<ResultadoDocumentoDTO> find(ResultadoDocumentoFilter filtro)throws ResultadoDocumentoException;

}
