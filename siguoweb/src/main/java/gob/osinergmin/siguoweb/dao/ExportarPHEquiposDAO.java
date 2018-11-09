package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarPHEquiposDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarPHEquiposDAO {

	 public List<ExportarPHEquiposDTO> FindPHEquipos(FiltroUnidadSupervisada filtro);

}
