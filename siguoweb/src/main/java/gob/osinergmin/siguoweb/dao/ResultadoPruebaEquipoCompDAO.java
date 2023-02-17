package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPruebaEquipoCompDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaEquipoCompFilter;

public interface ResultadoPruebaEquipoCompDAO {
	
	public List<ResultadoPruebaEquipoCompDTO> find(ResultadoPruebaEquipoCompFilter filtro);
	
}
