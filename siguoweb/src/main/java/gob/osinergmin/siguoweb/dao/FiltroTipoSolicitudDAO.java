package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.FiltroInspMantLimpDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;

public interface FiltroTipoSolicitudDAO {

	 public List<FiltroInspMantLimpDTO> FindXTipoSolicitud(FiltroUnidadSupervisada filtro);
	 public List<FiltroInspMantLimpDTO> FindTipoSolicitudXEstado(FiltroUnidadSupervisada filtro);
	 public List<FiltroInspMantLimpDTO> FindTipoSolicitudXEstado2(FiltroUnidadSupervisada filtro);
	 public List<FiltroInspMantLimpDTO> FindTipoSolicitudXFecInicioResultado(FiltroUnidadSupervisada filtro);
	 public List<FiltroInspMantLimpDTO> FindMdiwsSiguo(FiltroUnidadSupervisada filtro);

}
