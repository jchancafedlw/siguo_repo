package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarPHInspectoresDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarPHInspectoresService {
	
	 public List<ExportarPHInspectoresDTO> ListarPHInspectores(FiltroUnidadSupervisada filtro);
}
