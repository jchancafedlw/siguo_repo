package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.ExportarRepruebaGncDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

import java.util.List;

public interface ExportarRepruebaGncService {
	 List<ExportarRepruebaGncDTO> listarRepruebasGnc(FiltroUnidadSupervisada filtro);
}
