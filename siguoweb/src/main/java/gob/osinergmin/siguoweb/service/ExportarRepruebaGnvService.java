package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarRepruebaGnvService {
	
	 public List<ExportarRepruebaGnvDTO> ListarRepruebaGnv(FiltroUnidadSupervisada filtro);
}
