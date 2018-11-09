package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;

import gob.osinergmin.siguoweb.dto.ExportarPruebaHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarPruebaHermeticidadService {
	public List<ExportarPruebaHermeticidadDTO> listarPruebaHermeticidad(FiltroUnidadSupervisada filtro);
}
