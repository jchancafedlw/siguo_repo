package gob.osinergmin.siguoweb.dao;

import gob.osinergmin.siguoweb.dto.ExportarRepruebaGncDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

import java.util.List;

public interface ExportarRepruebaGncDAO {

	 List<ExportarRepruebaGncDTO> listarRepruebasGnc(FiltroUnidadSupervisada filtro);

}
