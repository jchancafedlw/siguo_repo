package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghPlaca;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class PlacaBuilder {

    /**
     * Convierte de PlacaViewDTO a PghPlaca
     * @param placaView PlacaViewDTO a convertir
     * @return PghPlaca convertido
     */
    public static PghPlaca getPghPlaca(PlacaViewDTO placaView) {
	PghPlaca pghPlaca = null;
	if (placaView != null) {
	    pghPlaca = new PghPlaca();
	    pghPlaca.setIdPlaca(placaView.getIdPlaca());
	    pghPlaca.setNombre(placaView.getNombre());
	    pghPlaca.setNumeroPlaca(placaView.getNumeroPlaca());
	    pghPlaca.setIdUnidadSupervisada(placaView.getIdUnidadSupervisada());
	    pghPlaca.setEstado(placaView.getEstado());
	    pghPlaca.setPrincipal(placaView.getPrincipal());
	    pghPlaca.setFechaRegistro(placaView.getFechaRegistro());
	    if (placaView.getTipoPlaca() != null)
		pghPlaca.setTipoPlaca(placaView.getTipoPlaca().getIdMaestroColumna());
	}
	return pghPlaca;
    }

    /**
     * Convierte PghPlaca a PlacaViewDTO
     * @param mdiPlaca PghPlaca a convertir
     * @return PlacaViewDTO convertido
     */
    public static PlacaViewDTO getPlacaViewDTO(PghPlaca mdiPlaca) {
	PlacaViewDTO placaView = null;
	if (mdiPlaca != null) {
	    placaView = new PlacaViewDTO();
	    placaView.setIdPlaca(mdiPlaca.getIdPlaca());
	    placaView.setNombre(mdiPlaca.getNombre());
	    placaView.setNumeroPlaca(mdiPlaca.getNumeroPlaca());
	    placaView.setIdUnidadSupervisada(mdiPlaca.getIdUnidadSupervisada());
	    placaView.setEstado(mdiPlaca.getEstado());
	    placaView.setFechaRegistro(mdiPlaca.getFechaRegistro());
	    placaView.setPrincipal(mdiPlaca.getPrincipal());
	    if (mdiPlaca.getTipoPlaca() != null) {
		MaestroColumnaViewDTO tipoPlaca = new MaestroColumnaViewDTO();
		tipoPlaca.setIdMaestroColumna(mdiPlaca.getTipoPlaca());
		placaView.setTipoPlaca(tipoPlaca);
	    }
	    placaView.setFechaCreacion(mdiPlaca.getFechaCreacion());
	    placaView.setUsuarioCreacion(mdiPlaca.getUsuarioCreacion());
	}
	return placaView;
    }

    /**
     * Convierte lista PghPlaca a lista de PlacaViewDTO
     * @param mdiPlacas lista de PghPlaca a convertir
     * @return lista PlacaViewDTO convertido
     */
    public static List<PlacaViewDTO> getListPlacaViewDTO(List<PghPlaca> mdiPlacas) {
	List<PlacaViewDTO> listaPlacaView = new ArrayList<PlacaViewDTO>() ;
	if (!CollectionUtils.isEmpty(mdiPlacas)) {
	    listaPlacaView = new ArrayList<PlacaViewDTO>();
	    int index = 0;
	    PlacaViewDTO placaView = null;
	    for (PghPlaca pdgPlaca : mdiPlacas) {
		placaView = getPlacaViewDTO(pdgPlaca);
		placaView.setIndex(index);
		listaPlacaView.add(placaView);
		index++;
	    }
	}
	return listaPlacaView;
    }
}
