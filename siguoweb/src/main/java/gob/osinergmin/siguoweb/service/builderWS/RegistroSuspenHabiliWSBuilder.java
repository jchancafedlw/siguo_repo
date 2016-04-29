package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.RegistroHidrocarburoDTO;
import gob.osinergmin.mdicommon.domain.dto.RegistroSuspenHabiliDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroSuspenHabiliViewDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class RegistroSuspenHabiliWSBuilder {

    public static RegistroSuspenHabiliViewDTO getRegistroSuspenHabiliView(RegistroSuspenHabiliDTO registroSuspenHabiliDTO) {
	RegistroSuspenHabiliViewDTO registroSuspenHabiliView = null;
	if (registroSuspenHabiliDTO != null) {
	    RegistroHidrocarburoViewDTO registroHidrocarburoViewDTO = new RegistroHidrocarburoViewDTO();
	    registroHidrocarburoViewDTO.setIdRegistroHidrocarburo(registroSuspenHabiliDTO.getIdRegistroHidrocarburo().getIdRegistroHidrocarburo());

	    registroSuspenHabiliView = new RegistroSuspenHabiliViewDTO();
	    registroSuspenHabiliView.setIdRegistroSuspenHabil(registroSuspenHabiliDTO.getIdRegistroSuspenHabil());
	    registroSuspenHabiliView.setEstado(registroSuspenHabiliDTO.getEstado());
	    registroSuspenHabiliView.setFechaRealizacion(registroSuspenHabiliDTO.getFechaRealizacion());
	    registroSuspenHabiliView.setIdRegistroHidrocarburo(registroHidrocarburoViewDTO);
	    registroSuspenHabiliView.setObservacion(registroSuspenHabiliDTO.getObservacion());
	    registroSuspenHabiliView.setProceso(registroSuspenHabiliDTO.getProceso());
	    registroSuspenHabiliView.setAccion(registroSuspenHabiliDTO.getAccion());
	}
	return registroSuspenHabiliView;
    }

    public static List<RegistroSuspenHabiliViewDTO> getListaRegistroSuspenHabiliViewDTO(List<RegistroSuspenHabiliDTO> listaRegistroSuspenHabiliDTO) {
	List<RegistroSuspenHabiliViewDTO> listaRegistroSuspenHabiliView = new ArrayList<RegistroSuspenHabiliViewDTO>();
	if (!CollectionUtils.isEmpty(listaRegistroSuspenHabiliDTO)) {
	    for (RegistroSuspenHabiliDTO registroSuspenHabiliDTO : listaRegistroSuspenHabiliDTO) {
		RegistroSuspenHabiliViewDTO registroSuspenHabiliViewDTO = getRegistroSuspenHabiliView(registroSuspenHabiliDTO);
		listaRegistroSuspenHabiliView.add(registroSuspenHabiliViewDTO);
	    }
	}
	return listaRegistroSuspenHabiliView;
    }
    
    public static RegistroSuspenHabiliDTO getRegistroSuspenHabiliDTO(RegistroSuspenHabiliViewDTO registroSuspenHabiliView) {
	RegistroSuspenHabiliDTO registroSuspenHabiliDTO = null;
	if (registroSuspenHabiliView != null) {
	    RegistroHidrocarburoDTO registroHidrocarburoDTO = new RegistroHidrocarburoDTO();
	    registroHidrocarburoDTO.setIdRegistroHidrocarburo(registroSuspenHabiliView.getIdRegistroHidrocarburo().getIdRegistroHidrocarburo());

	    registroSuspenHabiliDTO = new RegistroSuspenHabiliDTO();
	    registroSuspenHabiliDTO.setIdRegistroSuspenHabil(registroSuspenHabiliView.getIdRegistroSuspenHabil());
	    registroSuspenHabiliDTO.setEstado(registroSuspenHabiliView.getEstado());
	    registroSuspenHabiliDTO.setFechaRealizacion(registroSuspenHabiliView.getFechaRealizacion());
	    registroSuspenHabiliDTO.setIdRegistroHidrocarburo(registroHidrocarburoDTO);
	    registroSuspenHabiliDTO.setObservacion(registroSuspenHabiliView.getObservacion());
	    registroSuspenHabiliDTO.setProceso(registroSuspenHabiliView.getProceso());
	    registroSuspenHabiliDTO.setAccion(registroSuspenHabiliView.getAccion());
	}
	return registroSuspenHabiliDTO;
    }
}
