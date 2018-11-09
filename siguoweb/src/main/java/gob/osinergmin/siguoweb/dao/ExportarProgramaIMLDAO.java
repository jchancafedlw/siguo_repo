package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarProgramaIMLDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarProgramaIMLDAO {

	 public List<ExportarProgramaIMLDTO> FindProgramaIML(FiltroUnidadSupervisada filtro);

}
