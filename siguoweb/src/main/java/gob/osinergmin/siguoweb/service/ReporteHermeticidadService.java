package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.FiltroReporteHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.ReporteRf03DTO;
import gob.osinergmin.siguoweb.dto.ReporteRf04DTO;

public interface ReporteHermeticidadService {

    List<ReporteRf03DTO> generarRf03(FiltroReporteHermeticidadDTO filtro);

    List<ReporteRf04DTO> generarRf04(FiltroReporteHermeticidadDTO filtro);
}
