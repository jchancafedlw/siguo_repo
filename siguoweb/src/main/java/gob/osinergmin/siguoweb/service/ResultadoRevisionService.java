package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ResultadoRevisionDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoRevisionFilter;


public interface ResultadoRevisionService {
	public List<ResultadoRevisionDTO> listarResultadoRevision(ResultadoRevisionFilter filtro);

}
