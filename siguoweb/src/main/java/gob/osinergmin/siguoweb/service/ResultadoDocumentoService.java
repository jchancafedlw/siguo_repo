package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoDocumentoDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoDocumentoFilter;


public interface ResultadoDocumentoService {
	public List<ResultadoDocumentoDTO> listarResultadoDocumento(ResultadoDocumentoFilter filtro);

}
