package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaRepruebaFilter;



public interface ResultadoPruebaRepruebaDAO {

	public List<ResultadoPruebaRepruebaDTO> find(ResultadoPruebaRepruebaFilter filtro);
}
