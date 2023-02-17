package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoRevisionDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoRevisionFilter;


public interface ResultadoRevisionDAO {

	public List<ResultadoRevisionDTO> find(ResultadoRevisionFilter filtro);

}
