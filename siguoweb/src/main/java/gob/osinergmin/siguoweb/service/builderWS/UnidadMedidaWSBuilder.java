package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class UnidadMedidaWSBuilder {

    public static UnidadMedidaViewDTO getUnidadMedidaView(UnidadMedidaDTO unidadMedidaDTO) {
	UnidadMedidaViewDTO unidadMedidaView = null;
	if (unidadMedidaDTO != null) {
	    unidadMedidaView = new UnidadMedidaViewDTO();
	    unidadMedidaView.setCodigo(unidadMedidaDTO.getCodigo());
	    unidadMedidaView.setEstado(unidadMedidaDTO.getEstado());
	    unidadMedidaView.setIdUnidadMedida(unidadMedidaDTO.getIdUnidadMedida());
	    unidadMedidaView.setNombreCorto(unidadMedidaDTO.getNombreCorto());
	    unidadMedidaView.setNombreLargo(unidadMedidaDTO.getNombreLargo());
	}
	return unidadMedidaView;
    }

    public static List<UnidadMedidaViewDTO> getListaUnidadMedidaView(List<UnidadMedidaDTO> listaUnidadMedidaDTO) {
	List<UnidadMedidaViewDTO> listaUnidadMedidaView = null;
	if (!CollectionUtils.isEmpty(listaUnidadMedidaDTO)) {
	    listaUnidadMedidaView = new ArrayList<UnidadMedidaViewDTO>();
	    UnidadMedidaViewDTO unidadMedidaView = null;
	    for (UnidadMedidaDTO UnidadMedidaDTO : listaUnidadMedidaDTO) {
		unidadMedidaView = getUnidadMedidaView(UnidadMedidaDTO);
		listaUnidadMedidaView.add(unidadMedidaView);
	    }
	}
	return listaUnidadMedidaView;
    }

}
