package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghDocuUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class DocuUnidadSupervisadaBuilder {

    public static List<DocuUnidadSupervisadaViewDTO> getDocuUnidadSupervisadaDTO(List<PghDocuUnidadSupervisada> listaDocuUnidadSupervisada) {
	List<DocuUnidadSupervisadaViewDTO> listaDocuUnidadSupervisadaDTO = new ArrayList<DocuUnidadSupervisadaViewDTO>();
	if (!CollectionUtils.isEmpty(listaDocuUnidadSupervisada)) {
	    listaDocuUnidadSupervisadaDTO = new ArrayList<DocuUnidadSupervisadaViewDTO>();
	    DocuUnidadSupervisadaViewDTO docuUnidadSupervisadaDTO = new DocuUnidadSupervisadaViewDTO();
	    for (PghDocuUnidadSupervisada docuUnidadSupervisada : listaDocuUnidadSupervisada) {
		docuUnidadSupervisadaDTO = getDocuUnidadSupervisada(docuUnidadSupervisada);
		listaDocuUnidadSupervisadaDTO.add(docuUnidadSupervisadaDTO);
	    }
	}
	return listaDocuUnidadSupervisadaDTO;

    }

    public static DocuUnidadSupervisadaViewDTO getDocuUnidadSupervisada(PghDocuUnidadSupervisada docuUnidadSupervisada) {
	DocuUnidadSupervisadaViewDTO docuUnidadSupervisadaDTO = null;
	if (docuUnidadSupervisada != null) {
	    MaestroColumnaViewDTO proceso = new MaestroColumnaViewDTO();
	    proceso.setIdMaestroColumna(docuUnidadSupervisada.getProceso());
	    
	    docuUnidadSupervisadaDTO = new DocuUnidadSupervisadaViewDTO();
	    docuUnidadSupervisadaDTO.setIdDocuUnidadSup(docuUnidadSupervisada.getIdDocuUnidadSup());
	    docuUnidadSupervisadaDTO.setIdUnidadSupervisada(docuUnidadSupervisada.getIdUnidadSupervisada());
	    docuUnidadSupervisadaDTO.setNumero(docuUnidadSupervisada.getNumero());
	    docuUnidadSupervisadaDTO.setUsuarioCreacion(docuUnidadSupervisada.getUsuarioCreacion());
	    docuUnidadSupervisadaDTO.setFechaCreacion(docuUnidadSupervisada.getFechaCreacion());
	    docuUnidadSupervisadaDTO.setProceso(proceso);
	}
	return docuUnidadSupervisadaDTO;
    }

}
