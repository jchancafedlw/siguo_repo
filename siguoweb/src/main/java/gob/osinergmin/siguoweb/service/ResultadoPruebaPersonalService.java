package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPruebaPersonalDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaPersonalFilter;


public interface ResultadoPruebaPersonalService {

	public List<ResultadoPruebaPersonalDTO> consultarResultadoPruebaPersonalV(ResultadoPruebaPersonalFilter filtro);
	public List<ResultadoPruebaPersonalDTO> consultarResultadoPruebaPersonal(ResultadoPruebaPersonalFilter filtro);
}
