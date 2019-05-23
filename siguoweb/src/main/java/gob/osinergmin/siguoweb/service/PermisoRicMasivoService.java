package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.ExportarExcelPermisoEvpDTO;
import gob.osinergmin.siguoweb.dto.FiltroPermisoRicMasivo;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.PermisoRicMasivoDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO;

import java.util.List;

public interface PermisoRicMasivoService {
	
	public List<PermisoRicMasivoDTO> obtenerDatosPermisoRicMasivo(FiltroPermisoRicMasivo filtro);
	public PermisoRicMasivoDTO inactivar (PermisoRicMasivoDTO permisoRicMasivoDTO, UsuarioDTO usuarioDTO) throws Exception;
	public List<UnidadSupervisadaDTO> listarUnidadSupervisada(FiltroPermisoRicMasivo filtro);
	public List<GenericBeanDTO> listarUnidadSupervisadaPermiso(String nombreUnidadSupervisadaLike);
	public PermisoRicMasivoDTO nuevo(PermisoRicMasivoDTO permisoRicMasivoDTO,UsuarioDTO usuarioDTO) throws Exception;
	public ExportarExcelPermisoEvpDTO busquedaExportarExcel(FiltroPermisoRicMasivo filtro)  throws Exception;
	
}
