package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.dto.ExportarPruebaHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;


public interface ExportarPruebaHermeticidadDAO {
	public List<ExportarPruebaHermeticidadDTO> find(FiltroUnidadSupervisada filtro);
}
