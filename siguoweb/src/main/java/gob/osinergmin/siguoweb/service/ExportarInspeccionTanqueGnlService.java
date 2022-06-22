package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.ExportarInspeccionTanqueGnlDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

import java.util.List;

public interface ExportarInspeccionTanqueGnlService {
	 List<ExportarInspeccionTanqueGnlDTO> listarInspecciones(FiltroUnidadSupervisada filtro);
}
