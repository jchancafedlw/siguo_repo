package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaAccesorioTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarFichaTecnicaAccesorioTanqueGlpDAO {
	
	List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> listar(FiltroUnidadSupervisada filtro);

}
