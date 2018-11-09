package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarIMLInspectoresDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarIMLInspectoresDAO {

	 public List<ExportarIMLInspectoresDTO> FindIMLInspectores(FiltroUnidadSupervisada filtro);

}
