
package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ExportarPruebaGlpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarPruebaGlpDAO {
	
	public List<ExportarPruebaGlpDTO> FindPruebaGlp(FiltroUnidadSupervisada filtro);
	
}
