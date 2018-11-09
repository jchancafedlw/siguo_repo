package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarPHEquiposDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarPHEquiposService {
	
	 public List<ExportarPHEquiposDTO> ListarPHEquipos(FiltroUnidadSupervisada filtro);
}
