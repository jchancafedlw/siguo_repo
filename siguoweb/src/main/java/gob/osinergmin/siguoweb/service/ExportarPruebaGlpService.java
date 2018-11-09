package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ExportarPruebaGlpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarPruebaGlpService {
	public List<ExportarPruebaGlpDTO> ListarPruebaGlp(FiltroUnidadSupervisada filtro);
}
