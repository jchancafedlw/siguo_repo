package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPruebaDocumentoVDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaDocumentoFilter;


public interface ResultadoPruebaDocumentoDAO {

	public List<ResultadoPruebaDocumentoVDTO> find(ResultadoPruebaDocumentoFilter filtro);

}
