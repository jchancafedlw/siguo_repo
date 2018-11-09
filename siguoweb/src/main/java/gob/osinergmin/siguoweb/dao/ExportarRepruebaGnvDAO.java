package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarRepruebaGnvDAO {

	 public List<ExportarRepruebaGnvDTO> FindRepruebaGnv(FiltroUnidadSupervisada filtro);

}
