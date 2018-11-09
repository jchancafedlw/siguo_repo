package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarIMLInspectoresDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarIMLInspectoresService {
	
	 public List<ExportarIMLInspectoresDTO> ListarIMLInspectores (FiltroUnidadSupervisada filtro);
}
