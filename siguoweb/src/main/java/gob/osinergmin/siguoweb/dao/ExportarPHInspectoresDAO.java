package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarPHInspectoresDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarPHInspectoresDAO {

	 public List<ExportarPHInspectoresDTO> FindPHInspectores(FiltroUnidadSupervisada filtro);

}
