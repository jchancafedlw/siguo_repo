package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.FiltroInspMantLimpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface FiltroTipoSolicitudService {
	
	 public List<FiltroInspMantLimpDTO> ListarXTipoSolicitud(FiltroUnidadSupervisada filtro);
	 public List<FiltroInspMantLimpDTO> ListarTipoSolicitudXEstado(FiltroUnidadSupervisada filtro);
	 public List<FiltroInspMantLimpDTO> ListarTipoSolicitudXEstado2(FiltroUnidadSupervisada filtro);
	 public List<FiltroInspMantLimpDTO> ListarTipoSolicitudXFecInicioResultado(FiltroUnidadSupervisada filtro);
	 public List<FiltroInspMantLimpDTO> ListarMdiwsSiguo(FiltroUnidadSupervisada filtro);
}
