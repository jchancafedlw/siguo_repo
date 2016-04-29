package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.RegistroHidrocarburoDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

/**
 * convertidor de RegistroHidrocarburoDTO a RegistroHidrocarburoViewDTO y vicerversa
 * @author eortiz
 */
public class RhoWSBuilder {

    /**
     * convierte de RegistroHidrocarburoDTO a RegistroHidrocarburoViewDTO
     * @param rhoDto
     * @return
     */
    public static RegistroHidrocarburoViewDTO getRegistroHidrocarburoBO(RegistroHidrocarburoDTO rhoDto) {
	RegistroHidrocarburoViewDTO rhoView = null;
	if (rhoDto != null) {
	    rhoView = new RegistroHidrocarburoViewDTO();
	    rhoView.setIdRegistroHidrocarburo(rhoDto.getIdRegistroHidrocarburo());
	    rhoView.setNumeroRegistroHidrocarburo(rhoDto.getNumeroRegistroHidrocarburo());
	    rhoView.setFechaEmision(rhoDto.getFechaEmision());
	    rhoView.setFechaAprobacion(rhoDto.getFechaAprobacion());
	    rhoView.setIdEstadoProceso(rhoDto.getEstadoProceso().getIdMaestroColumna());
	    rhoView.setEstadoProcesoDescripcion(rhoDto.getEstadoProceso().getDescripcion());
	    rhoView.setEstado(rhoDto.getEstado());
	    rhoView.setIdUnidadSupervisada(rhoDto.getIdUnidadSupervisada());
	    rhoView.setNroExpedienteSiged(rhoDto.getNroExpedienteSiged());
	    
	    rhoView.setUsuarioCreacion(rhoDto.getUsuarioCreacion());
	    rhoView.setFechaCreacion(rhoDto.getFechaCreacion());
	}
	return rhoView;
    }

    /**
     * Convierte lista de RegistroHidrocarburoDTO a lista de RegistroHidrocarburoViewDTO
     * @param listaRhodto lista de RegistroHidrocarburoDTO a convertir
     * @return lista de RegistroHidrocarburoViewDTO convertida
     */
    public static List<RegistroHidrocarburoViewDTO> getListaRegistroHidrocarburoViewDTO(List<RegistroHidrocarburoDTO> listaRhodto) {
	List<RegistroHidrocarburoViewDTO> listaRhoView = new ArrayList<RegistroHidrocarburoViewDTO>();
	if (!CollectionUtils.isEmpty(listaRhodto)) {
	    for (RegistroHidrocarburoDTO rhoDto : listaRhodto) {
		RegistroHidrocarburoViewDTO rthoView = getRegistroHidrocarburoBO(rhoDto);
		listaRhoView.add(rthoView);
	    }
	}
	return listaRhoView;
    }

    /**
     * convierte de RegistroHidrocarburoViewDTO a RegistroHidrocarburoDTO
     * @param rhoView RegistroHidrocarburoViewDTO a convertir
     * @return RegistroHidrocarburoDTO convertido
     */
    public static RegistroHidrocarburoDTO getRegistroHidrocarburoDTO(RegistroHidrocarburoViewDTO rhoView) {
	RegistroHidrocarburoDTO rhoDto = null;
	if (rhoView != null) {
	    rhoDto = new RegistroHidrocarburoDTO();
	    rhoDto.setIdRegistroHidrocarburo(rhoView.getIdRegistroHidrocarburo());
	    rhoDto.setNumeroRegistroHidrocarburo(rhoView.getNumeroRegistroHidrocarburo());
	    rhoDto.setFechaEmision(rhoView.getFechaEmision());
	    rhoDto.setFechaAprobacion(rhoView.getFechaAprobacion());
	    
	    MaestroColumnaDTO estadoProceso = new MaestroColumnaDTO();
	    estadoProceso.setIdMaestroColumna(rhoView.getIdEstadoProceso());
	    
	    rhoDto.setEstadoProceso(estadoProceso);
	    rhoDto.setEstado(rhoView.getEstado());
	    rhoDto.setIdUnidadSupervisada(rhoView.getIdUnidadSupervisada());
	    rhoDto.setNroExpedienteSiged(rhoView.getNroExpedienteSiged());
	}
	return rhoDto;
    }
}
