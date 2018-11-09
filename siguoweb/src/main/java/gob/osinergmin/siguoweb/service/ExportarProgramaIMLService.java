package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarProgramaIMLDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarProgramaIMLService {
	
	 public List<ExportarProgramaIMLDTO> ListarProgramaIML(FiltroUnidadSupervisada filtro);
}
