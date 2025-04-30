
package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ExportarExcelTanquesClDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface ExportarTanqueClDAO {
	
	public List<ExportarExcelTanquesClDTO> FindTanquesCl(FiltroUnidadSupervisada filtro);
	
}
