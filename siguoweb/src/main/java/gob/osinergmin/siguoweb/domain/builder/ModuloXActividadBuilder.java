package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghModuloXActividad;
import gob.osinergmin.siguoweb.dto.ModuloXActividadViewDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class ModuloXActividadBuilder {

	/**
	 * Convierte PghModuloXActividad a ModuloActividadDTO
	 * @param maestroColumna Objeto Dominio a convertir
	 * @return DTO convertido.
	 */
	public static ModuloXActividadViewDTO getModuloActividadDTO(PghModuloXActividad moduloXActividad) {
		ModuloXActividadViewDTO moduloActividadDTO = null;
		if(moduloXActividad!=null) {
			moduloActividadDTO = new ModuloXActividadViewDTO();
			moduloActividadDTO.setIdActividad(moduloXActividad.getPghModuloXActividadPK().getIdActividad());
			moduloActividadDTO.setIdModulo(moduloXActividad.getPghModuloXActividadPK().getIdModulo());
			moduloActividadDTO.setOrdenCreacion(moduloXActividad.getOrdenCreacion());
			moduloActividadDTO.setOrdenEdicion(moduloXActividad.getOrdenEdicion());
			moduloActividadDTO.setOrdenDetalle(moduloXActividad.getOrdenDetalle());
			moduloActividadDTO.setTrazabilidad(moduloXActividad.getTrazabilidad());
			moduloActividadDTO.setDescripcion(moduloXActividad.getDescripcion());
			moduloActividadDTO.setDescripcionModulo(moduloXActividad.getPghModulo().getDescripcion());
			moduloActividadDTO.setRutaModulo(moduloXActividad.getPghModulo().getRuta());
		}
		return moduloActividadDTO;
	}
	
	/**
	 * Convierte lista de PghModuloXActividad a ModuloActividadDTO
	 * @param listaModuloXActividad lista PghModuloXActividad
	 * @return lista ModuloActividadDTO convertida
	 */
	public static List<ModuloXActividadViewDTO> getListModuloActividadDTO(List<PghModuloXActividad> listaModuloXActividad) {
		List<ModuloXActividadViewDTO> listaModuloActividadDTO = new ArrayList<ModuloXActividadViewDTO>();;
		ModuloXActividadViewDTO moduloActividadDTO = null;
		for(PghModuloXActividad moduloXActividad : listaModuloXActividad) {
			moduloActividadDTO = getModuloActividadDTO(moduloXActividad);
			listaModuloActividadDTO.add(moduloActividadDTO);
		}
		return listaModuloActividadDTO;
	}
	
}
