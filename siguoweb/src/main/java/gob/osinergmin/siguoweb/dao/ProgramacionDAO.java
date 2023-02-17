package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ProgramacionVDTO;
import gob.osinergmin.siguoweb.dto.filter.ProgramacionFilter;
import gob.osinergmin.siguoweb.service.exception.ProgramacionException;


public interface ProgramacionDAO {

	public List<ProgramacionVDTO> findV(ProgramacionFilter filtro) throws ProgramacionException;
	public List<ProgramacionVDTO> findProgramacionesVencidas(ProgramacionFilter filtro) throws ProgramacionException;

}
