package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.busqueda.BusquedaUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.BusquedaUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.util.ArrayList;
import java.util.List;

public class BusquedaUnidadSupervisadaWSBuilder {

    public static BusquedaUnidadSupervisadaViewDTO getUnidadSupervisada(BusquedaUnidadSupervisadaDTO busquedaUnidadSupervisada) {
	BusquedaUnidadSupervisadaViewDTO busquedaUnidadSupervisadaViewDTO = new BusquedaUnidadSupervisadaViewDTO();

	busquedaUnidadSupervisadaViewDTO.setCodigoOsinergmin(busquedaUnidadSupervisada.getCodigoOsinergmin());
	busquedaUnidadSupervisadaViewDTO.setDireccion(busquedaUnidadSupervisada.getDireccion());
	busquedaUnidadSupervisadaViewDTO.setRazonSocial(busquedaUnidadSupervisada.getRazonSocial());
	busquedaUnidadSupervisadaViewDTO.setIdUnidadSupervisada(busquedaUnidadSupervisada.getIdUnidadSupervisada());
	busquedaUnidadSupervisadaViewDTO.setNombreUnidad(busquedaUnidadSupervisada.getNombreUnidad());
	busquedaUnidadSupervisadaViewDTO.setNroRegistroHidrocarburo(busquedaUnidadSupervisada.getNroRegistroHidrocarburo());
	busquedaUnidadSupervisadaViewDTO.setActividad(busquedaUnidadSupervisada.getActividad());
	return busquedaUnidadSupervisadaViewDTO;
    }

    public static List<BusquedaUnidadSupervisadaViewDTO> listaUnidadSupervisadaViewDTO(List<BusquedaUnidadSupervisadaDTO> listaUnidadSupervisada) {

	List<BusquedaUnidadSupervisadaViewDTO> listaBusquedaUnidadSupervisadaViewDTO = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();

	for (BusquedaUnidadSupervisadaDTO busquedaUnidadSupervisada : listaUnidadSupervisada) {
	    BusquedaUnidadSupervisadaViewDTO busquedaUnidadSupervisadaViewDTO = new BusquedaUnidadSupervisadaViewDTO();
	    busquedaUnidadSupervisadaViewDTO.setCodigoOsinergmin(busquedaUnidadSupervisada.getCodigoOsinergmin());
	    busquedaUnidadSupervisadaViewDTO.setDireccion(busquedaUnidadSupervisada.getDireccion());
	    busquedaUnidadSupervisadaViewDTO.setRazonSocial(busquedaUnidadSupervisada.getRazonSocial());
	    busquedaUnidadSupervisadaViewDTO.setIdUnidadSupervisada(busquedaUnidadSupervisada.getIdUnidadSupervisada());
	    busquedaUnidadSupervisadaViewDTO.setNombreUnidad(busquedaUnidadSupervisada.getNombreUnidad());
	    busquedaUnidadSupervisadaViewDTO.setNroRegistroHidrocarburo(busquedaUnidadSupervisada.getNroRegistroHidrocarburo());
	    busquedaUnidadSupervisadaViewDTO.setActividad(busquedaUnidadSupervisada.getActividad());
	    listaBusquedaUnidadSupervisadaViewDTO.add(busquedaUnidadSupervisadaViewDTO);
	}
	return listaBusquedaUnidadSupervisadaViewDTO;
    }
    
    public static List<UnidadSupervisadaViewDTO> listaUnidadSupervisadaViewEmpresaDTO(List<UnidadSupervisadaDTO> listaUnidadSupervisada) {
	List<UnidadSupervisadaViewDTO> listaUnidadSupervisadaViewDTO = new ArrayList<UnidadSupervisadaViewDTO>();
	for (UnidadSupervisadaDTO unidadSupervisada : listaUnidadSupervisada) {
	    UnidadSupervisadaViewDTO unidadSupervisadaViewDTO = new UnidadSupervisadaViewDTO();
	    unidadSupervisadaViewDTO.setIdUnidadSupervisada(unidadSupervisada.getIdUnidadSupervisada());
	    unidadSupervisadaViewDTO.setCodigoOsinergmin(unidadSupervisada.getCodigoOsinergmin());
	    unidadSupervisadaViewDTO.setNombreActividad(unidadSupervisada.getActividad().getNombre());
	    if(unidadSupervisada.getActividad().getEstado().equals(Constantes.CONSTANTE_BOOLEANO_TRUE)){
		unidadSupervisadaViewDTO.setEstado("Habilitado");
	    }else{
		unidadSupervisadaViewDTO.setEstado("Deshabilitado");
	    }
	    unidadSupervisadaViewDTO.setFechaCreacion(unidadSupervisada.getFechaCreacion());
	    unidadSupervisadaViewDTO.setUsuarioCreacion(unidadSupervisada.getUsuarioCreacion());
	    listaUnidadSupervisadaViewDTO.add(unidadSupervisadaViewDTO);
	}
	return listaUnidadSupervisadaViewDTO;
    }
}
