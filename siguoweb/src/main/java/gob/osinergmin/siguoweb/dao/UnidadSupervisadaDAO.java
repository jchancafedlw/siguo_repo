package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.service.exception.UnidadSupervisadaException;


public interface UnidadSupervisadaDAO {

	public List<UnidadSupervisadaDTO> find(UnidadSupervisadaFilter filtro) throws UnidadSupervisadaException;
}
