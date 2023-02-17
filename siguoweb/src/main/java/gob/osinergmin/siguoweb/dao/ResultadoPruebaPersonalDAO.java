package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPruebaPersonalDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaPersonalFilter;


public interface ResultadoPruebaPersonalDAO {
	
	public List<ResultadoPruebaPersonalDTO> find2(ResultadoPruebaPersonalFilter filtro);
	public List<ResultadoPruebaPersonalDTO> find(ResultadoPruebaPersonalFilter filtro);

}
