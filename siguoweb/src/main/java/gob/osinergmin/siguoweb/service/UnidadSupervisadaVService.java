package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.UnidadSupervisadaVDTO;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;


public interface UnidadSupervisadaVService {

	public List<UnidadSupervisadaVDTO> ListarUnidadSupervisada(UnidadSupervisadaFilter filtro);
}
