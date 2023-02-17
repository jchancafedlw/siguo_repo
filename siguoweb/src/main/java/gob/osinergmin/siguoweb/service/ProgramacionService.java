package gob.osinergmin.siguoweb.service;


import java.util.List;

import gob.osinergmin.siguoweb.dto.ProgramacionVDTO;
import gob.osinergmin.siguoweb.dto.filter.ProgramacionFilter;



public interface ProgramacionService {
	
	 public List<ProgramacionVDTO> ListarProgramacion(ProgramacionFilter filtro);
	 public List<ProgramacionVDTO> ProgramacionesVencidas(ProgramacionFilter filtro);
}
