package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarFichaTecnicaTanqueGlpDAO {
	
	List<ExportarFichaTecnicaTanqueGlpDTO> listar(FiltroUnidadSupervisada filtro);

}
