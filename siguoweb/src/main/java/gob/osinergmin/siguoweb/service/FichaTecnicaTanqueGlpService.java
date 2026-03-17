package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaAccesorioTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface FichaTecnicaTanqueGlpService {
	
	List<ExportarFichaTecnicaTanqueGlpDTO> exportarFichaTecnicaTanqueGlpDTO(FiltroUnidadSupervisada filtro);
	List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> exportarFichaTecnicaAccesorioTanqueGlpDTO(FiltroUnidadSupervisada filtro);

}
