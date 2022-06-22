package gob.osinergmin.siguoweb.dao;

import gob.osinergmin.siguoweb.dto.ExportarInspeccionTanqueGnlDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

import java.util.List;

public interface ExportarInspeccionTanqueGnlDAO {

	List<ExportarInspeccionTanqueGnlDTO> listarInspecciones(FiltroUnidadSupervisada filtro);

}
