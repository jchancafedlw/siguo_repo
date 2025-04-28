package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ExportarExcelTanquesClDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarTanqueClService {
	public List<ExportarExcelTanquesClDTO> ListarTanqueCl(FiltroUnidadSupervisada filtro);
}
