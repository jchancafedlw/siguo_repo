package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPruebaEquipoCompDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaEquipoCompFilter;


public interface ResultadoPruebaEquipoCompService {
	
	public List<ResultadoPruebaEquipoCompDTO> consultarResultadoPruebaEquipoComp(ResultadoPruebaEquipoCompFilter filtro);
	
}
