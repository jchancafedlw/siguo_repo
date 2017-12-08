package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.ActividadDTO;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.ModuloXActividadViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.service.exception.ActividadException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public interface ActividadService {	
	public List<ActividadViewDTO> listarActividadPadre();
	public List<ActividadViewDTO> listarActividadHijo();
	public ActividadViewDTO getActividad(Long idActividad);
	/**
	 * Busca los modulos 
	 * @param idActividad id de actividad
	 * @param tipoBusqueda tipo de busqueda
	 * @return Lista de modulos por actividad y tipo de busqueda
	 */
	public List<ModuloXActividadViewDTO> listarModulosActividad(Long idActividad, String tipoBusqueda) throws ActividadException;
	
	/**
	 * Busca los productos asociados a una actividad particular
	 * @param idActividad id de actividad a buscar
	 * @param exclusivo indicar de exclusividad
	 * @return lista de productos exclusivos o no exclusivos por actividad
	 * @throws ActividadException
	 */
	public List<ProductoViewDTO> buscarProductosCompartimiento(Long idActividad, String exclusivo) throws ActividadException;

	// REQF-007 - BITMINDS - Inicio
	List<ActividadDTO> getAllById(ActividadDTO actividadDto);
	// REQF-007 - BITMINDS - Fin
	
}
