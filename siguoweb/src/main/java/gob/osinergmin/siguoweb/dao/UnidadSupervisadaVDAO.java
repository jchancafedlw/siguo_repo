package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.UnidadSupervisadaVDTO;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.service.exception.UnidadSupervisadaException;


public interface UnidadSupervisadaVDAO {
	public List<UnidadSupervisadaVDTO> find(UnidadSupervisadaFilter filtro) throws UnidadSupervisadaException;

}
