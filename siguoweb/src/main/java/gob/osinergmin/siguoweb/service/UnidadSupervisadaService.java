package gob.osinergmin.siguoweb.service;
import gob.osinergmin.mdicommon.domain.dto.ExportarExcelDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.busqueda.BusquedaUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.domain.MdiRegistroHidrocarburo;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisadaDireccion;
import gob.osinergmin.siguoweb.domain.Mdi_Unidad_Supervisada;
import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.BusquedaUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaActividadViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.UnidadSupervisadaException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;


@Service
public interface UnidadSupervisadaService {
	/* OSINE_SFS-598 - RSIS 04 - Inicio */
	//public List<BusquedaUnidadSupervisadaViewDTO> buscarUnidadSupervisada(FiltroUnidadSupervisada filtroUnidad);
	/* OSINE_SFS-598 - RSIS 04 - Fin */
	public List<PlacaViewDTO> buscarPlacaxUnidadSupervisada(FiltroUnidadSupervisada unidadSupervisada);	
	public List<BusquedaUnidadSupervisadaDTO> obtenerDatosUnidadSupervisada(List<BusquedaUnidadSupervisadaViewDTO> listaUnidadSupervisadaViewDTO ,List<PlacaViewDTO> listaPlacaDTO);
	public List<DocuUnidadSupervisadaViewDTO>buscarDocxUnidadSupervisada(FiltroUnidadSupervisada filtroUnidad);
	public List<DetalleUnidadSupervisadaDTO>buscarDetalleUnidadSupervisada(FiltroUnidadSupervisada filtroUnidad);
	
	public List<UnidadSupervisadaActividadViewDTO>buscarUnidadSupervisadaActividad(String codOsi);

	
	
	public UnidadSupervisadaViewDTO guardarUnidadSupervisada(UnidadSupervisadaViewDTO unidadSupervisada, List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisada, UsuarioViewDTO usuario);
	public UnidadSupervisadaViewDTO actualizarUnidadSupervisada(UnidadSupervisadaViewDTO unidadSupervisada, UsuarioViewDTO usuario);
	public List<DireccionUnidadSupervisadaViewDTO> obtenerDireccionUnidadSupervisada(Long idUnidadSupervisada);
	public Long guardarDireccionUnidadUsupervisada(DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaView, UsuarioViewDTO usuario);
	public Long actualizarDireccionUnidadUsupervisada(DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaView, UsuarioViewDTO usuario);
	public void eliminarDireccionUnidadSupervisada(Long idDireccionUnidadSupervisada, UsuarioViewDTO usuarioView);
	public Long guardarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario);
	public Long actualizarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario);
	/*
	 * devuelve los datos de la unidad supervisada 
	 */
	public Map<String, Object> getDatosUnidad(Long idUnidadSupervisada) throws UnidadSupervisadaException;
	public ActividadConfiguracionDTO obtenerActividadConfiguracion(Long idActividad) throws UnidadSupervisadaException;
	
	/* OSINE_SFS-598 - RSIS 04 - Inicio */
	public List<BusquedaUnidadSupervisadaViewDTO> buscarUnidadSupervisada(FiltroUnidadSupervisada filtroUnidad, int[] cuenta, HttpServletRequest request);
	/* OSINE_SFS-598 - RSIS 04 - Fin */

	// REQF-007 - BITMINDS - Inicio
	ExportarExcelDTO busquedaExportarExcel(FiltroUnidadSupervisada filtroUnidad, int[] cuenta, int exportarExcel);
	// REQF-007 - BITMINDS- Fin
	
	//FABIAN
	ExportarExcelDTO busquedaExportarExcelLocal(FiltroUnidadSupervisada filtroUnidad, int[] cuenta, int exportarExcel, String[] ListaExportaciones, String tipoRevisionSolicitud);
	
	List<gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO> ListarUnidadSupervisada(gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter filtro);
	Mdi_Unidad_Supervisada guardarUnidadSupervisadaActividad(UnidadSupervisadaActividadViewDTO unidadSupervisada, UsuarioViewDTO usuario);
	MdiRegistroHidrocarburo guardarRegistroHidrocarburo(UnidadSupervisadaActividadViewDTO unidadSupervisada,UsuarioViewDTO usuario);
	MdiUnidadSupervisadaDireccion guardarUnidadSupervisadaDireccion(UnidadSupervisadaActividadViewDTO unidadSupervisada,UsuarioViewDTO usuario);
	Long obtenerIdUniSupervisada(String codigo);
	public void eliminarRegistroHidrocarburo(RegistroHidrocarburoViewDTO rHO, UsuarioViewDTO usuarioViewDTO);
	public RegistroHidrocarburoViewDTO actualizarRegistroHidrocarburo(RegistroHidrocarburoViewDTO rHO,	UsuarioViewDTO usuarioViewDTO);
	public List<RegistroHidrocarburoViewDTO>buscarRegistroHidrocarburo(Long idUnisupervisada);

}
