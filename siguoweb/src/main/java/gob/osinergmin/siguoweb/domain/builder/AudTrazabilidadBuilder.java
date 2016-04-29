package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.AudTrazabilidad;
import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;

import java.util.ArrayList;
import java.util.List;

public class AudTrazabilidadBuilder {

    public static AudTrazabilidadDTO getAudTrazabilidad(AudTrazabilidad audTrazabilidad) {

	AudTrazabilidadDTO audTrazabilidadDTO = new AudTrazabilidadDTO();
	if (audTrazabilidad != null) {
	    audTrazabilidadDTO.setDatoActual(audTrazabilidad.getDatoActual());
	    audTrazabilidadDTO.setDatoAnterior(audTrazabilidad.getDatoAnterior());
	    audTrazabilidadDTO.setFechaModificacion(audTrazabilidad.getFechaModificacion());
	    audTrazabilidadDTO.setIdTrazabilidad(audTrazabilidad.getIdTrazabilidad());
	    audTrazabilidadDTO.setNomColumna(audTrazabilidad.getNomColumna());

	    audTrazabilidadDTO.setNomTabla(audTrazabilidad.getNomTabla());
	    audTrazabilidadDTO.setRefId(audTrazabilidad.getRefId());
	    audTrazabilidadDTO.setTipoCambio(audTrazabilidad.getTipoCambio());
	    audTrazabilidadDTO.setUsuarioModificador(audTrazabilidad.getUsuarioModificador());
	}
	return audTrazabilidadDTO;
    }

    public static List<AudTrazabilidadDTO> getListAudTrazabilidad(List<AudTrazabilidad> listaAudTrazabilidad) {
	List<AudTrazabilidadDTO> listaAudTrazabilidadDTO = new ArrayList<AudTrazabilidadDTO>();
	if (listaAudTrazabilidad != null) {
	    for (AudTrazabilidad audTrazabilidad : listaAudTrazabilidad) {
		AudTrazabilidadDTO audTrazabilidadDTO = getAudTrazabilidad(audTrazabilidad);
		listaAudTrazabilidadDTO.add(audTrazabilidadDTO);
	    }
	}
	return listaAudTrazabilidadDTO;

    }

}
