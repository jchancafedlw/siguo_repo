package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.ActividadDTO;
import gob.osinergmin.siguoweb.domain.PghModuloXActividad;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.ModuloXActividadViewDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class ActividadWSBuilder {

	/**
	 * convierte de ActividadDTO a ActividadViewDTO 
	 * @param actividadDTO ActividadDTO a convertir 
	 * @return ActividadViewDTO convertido
	 */
    public static ActividadViewDTO getActividadViewDTO(ActividadDTO actividadDTO) {
    	ActividadViewDTO actividadViewDTO = null;
    	if(actividadDTO!=null){
    		actividadViewDTO = new ActividadViewDTO();
    		actividadViewDTO.setIdActividad(actividadDTO.getIdActividad());
    		actividadViewDTO.setIdActividadPadre(actividadDTO.getIdActividadPadre());
    		actividadViewDTO.setCodigo(actividadDTO.getCodigo());
    		actividadViewDTO.setNombre(actividadDTO.getNombre());
    		// REQF-001 - BITMINDS - Inicio
    		actividadViewDTO.setNombreActividadPadre(actividadDTO.getNombreActividadPadre());
    		// REQF-001 - BITMINDS - Fin
    	}		 		
		return actividadViewDTO;
    }

    public static List<ActividadViewDTO> listaActividadViewDTO(List<ActividadDTO> listaActividadDTO) {
    	List<ActividadViewDTO> listaActividadViewDTO = new ArrayList<ActividadViewDTO>();
		for (ActividadDTO actividadDTO : listaActividadDTO) {
		    ActividadViewDTO actividadViewDTO = new ActividadViewDTO();
		    actividadViewDTO.setIdActividad(actividadDTO.getIdActividad());
		    actividadViewDTO.setIdActividadPadre(actividadDTO.getIdActividadPadre());
		    actividadViewDTO.setNombre(actividadDTO.getNombre());
		    actividadViewDTO.setCodigo(actividadDTO.getCodigo());
		    listaActividadViewDTO.add(actividadViewDTO);
		}
		return listaActividadViewDTO;
    }
    
    /**
     * Retorna la lista de modulos por actividad
     * @param moduloActividad PghModuloXActividad a convertir
     * @return ModuloXActividadViewDTO convertido 
     */
    public static ModuloXActividadViewDTO getModuloXActividadViewDTO(PghModuloXActividad moduloActividad){
    	ModuloXActividadViewDTO moduloActividadView = null;
    	if(moduloActividad!=null){
    		moduloActividadView = new ModuloXActividadViewDTO();
    		if(moduloActividad.getPghModuloXActividadPK()!=null){
    			moduloActividadView.setIdActividad(moduloActividad.getPghModuloXActividadPK().getIdActividad());
    			moduloActividadView.setIdModulo(moduloActividad.getPghModuloXActividadPK().getIdModulo());    			
    		}
    		moduloActividadView.setOrdenCreacion(moduloActividad.getOrdenCreacion());
    		moduloActividadView.setOrdenEdicion(moduloActividad.getOrdenEdicion());
    		moduloActividadView.setOrdenDetalle(moduloActividad.getOrdenDetalle());
    		moduloActividadView.setTrazabilidad(moduloActividad.getTrazabilidad());
    		moduloActividadView.setDescripcion(moduloActividad.getDescripcion());
    		if(moduloActividad.getPghModulo()!=null){
    			moduloActividadView.setRutaModulo(moduloActividad.getPghModulo().getRuta());
    			moduloActividadView.setDescripcionModulo(moduloActividad.getPghModulo().getDescripcion());
    		}    			    	
    	}
    	return moduloActividadView;
    }
    
    /**
     * convierte de lista PghModuloXActividad a lista de ModuloXActividadViewDTO
     * @param listaPghModuloActividad lista PghModuloXActividad a convertir
     * @return lista ModuloXActividadViewDTO convertida
     */
    public static List<ModuloXActividadViewDTO> getListaModuloXActividadViewDTO(List<PghModuloXActividad> listaPghModuloActividad){
    	List<ModuloXActividadViewDTO> listaModuloActividadView = null;
    	if(!CollectionUtils.isEmpty(listaPghModuloActividad)){
    		listaModuloActividadView = new ArrayList<ModuloXActividadViewDTO>();
    		for(PghModuloXActividad modulo : listaPghModuloActividad){
    			listaModuloActividadView.add(getModuloXActividadViewDTO(modulo));
    		}
    	}
    	return listaModuloActividadView;    	
    }
    
    
    
    
}
