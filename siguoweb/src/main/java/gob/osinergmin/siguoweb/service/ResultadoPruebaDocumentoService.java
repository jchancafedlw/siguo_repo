package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPruebaDocumentoVDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaDocumentoFilter;



public interface ResultadoPruebaDocumentoService {

	public List<ResultadoPruebaDocumentoVDTO> listarResultadoPruebaDocumento(ResultadoPruebaDocumentoFilter filtro);
}
