package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaRepruebaFilter;


public interface ResultadoPruebaRepruebaService {

	public List<ResultadoPruebaRepruebaDTO> listarResultadoPruebaReprueba(ResultadoPruebaRepruebaFilter filtro);

}
