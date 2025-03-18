package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.DepartamentoDTO;
import gob.osinergmin.mdicommon.domain.dto.DireccionUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.busqueda.BusquedaUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.PghSolicitudPruebaRepruebaV;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpConsumidorDirecto;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpPlantaEnvasadora;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpUnidadTransporte;
import gob.osinergmin.siguoweb.dto.BusquedaUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UbigeoViewDTO;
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
	/* OSINE_SFS-598 - RSIS 04 - Inicio */
    busquedaUnidadSupervisadaViewDTO.setIdActividad(busquedaUnidadSupervisada.getIdActividad());
    /* OSINE_SFS-598 - RSIS 04 - Fin */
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
	    /* OSINE_SFS-598 - RSIS 04 - Inicio */
	    busquedaUnidadSupervisadaViewDTO.setIdActividad(busquedaUnidadSupervisada.getIdActividad());
	    busquedaUnidadSupervisadaViewDTO.setRuc(busquedaUnidadSupervisada.getRuc());
	    DireccionUnidadSupervisadaViewDTO direccionView=new DireccionUnidadSupervisadaViewDTO();
	    DireccionUnidadSupervisadaDTO direccionDTO=busquedaUnidadSupervisada.getDireccionUnidadsupervisada();
	    if(direccionDTO!=null){
		    direccionView.setIdDireccion(direccionDTO.getIdDirccionUnidadSuprvisada());
		    if(direccionDTO.getDepartamento()!=null && direccionDTO.getDepartamento().getIdDepartamento()!=null){
		    	UbigeoViewDTO departamentoView=new UbigeoViewDTO();
		    	departamentoView.setIdDepartamento(direccionDTO.getDepartamento().getIdDepartamento());
		    	departamentoView.setNombre(direccionDTO.getDepartamento().getNombre());
		    	direccionView.setDepartamento(departamentoView);
		    }
		    if(direccionDTO.getProvincia()!=null && direccionDTO.getProvincia().getIdProvincia()!=null){
		    	UbigeoViewDTO pronviciaView=new UbigeoViewDTO();
		    	pronviciaView.setIdProvincia(direccionDTO.getProvincia().getIdProvincia());
		    	pronviciaView.setNombre(direccionDTO.getProvincia().getNombre());
		    	direccionView.setProvincia(pronviciaView);
		    }
		    if(direccionDTO.getDistrito()!=null && direccionDTO.getDistrito().getIdDistrito()!=null){
		    	UbigeoViewDTO distritoView=new UbigeoViewDTO();
		    	distritoView.setIdDistrito(direccionDTO.getDistrito().getIdDistrito());
		    	distritoView.setNombre(direccionDTO.getDistrito().getNombre());
		    	direccionView.setDistrito(distritoView);
		    }
		    busquedaUnidadSupervisadaViewDTO.setDireccionUnidadsupervisada(direccionView);
		    // REQF-001 - BITMINDS - Inicio
		    busquedaUnidadSupervisadaViewDTO.setActividadPadre(busquedaUnidadSupervisada.getActividadPadre());
		    // REQF-001 - BITMINDS - Fin
	    }
	    /* OSINE_SFS-598 - RSIS 04 - Fin */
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

	public static List<BusquedaUnidadSupervisadaViewDTO> listTanqueGlpPlantaEnvasadoraDTOFilter(List<PghTanqueGlpPlantaEnvasadora> pghTanqueGlpPlantaEnvasadora) {
		List<BusquedaUnidadSupervisadaViewDTO> busquedaUnidadSupervisadaViewDTO = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
		for (PghTanqueGlpPlantaEnvasadora solicitudPruebaReprueba : pghTanqueGlpPlantaEnvasadora) {
			BusquedaUnidadSupervisadaViewDTO unidadSupervisadaViewDTO = new BusquedaUnidadSupervisadaViewDTO();
			unidadSupervisadaViewDTO.setIdUnidadSupervisada(solicitudPruebaReprueba.getIdUnidadSupervisada());
			busquedaUnidadSupervisadaViewDTO.add(unidadSupervisadaViewDTO);
		}
	
		return busquedaUnidadSupervisadaViewDTO;
	}
	
	public static List<BusquedaUnidadSupervisadaViewDTO> listaTanqueGlpUnidadTransporteDTOFilter(List<PghTanqueGlpUnidadTransporte> pghTanqueGlpUnidadTransporte) {
		List<BusquedaUnidadSupervisadaViewDTO> busquedaUnidadSupervisadaViewDTO = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
		for (PghTanqueGlpUnidadTransporte solicitudPruebaReprueba : pghTanqueGlpUnidadTransporte) {
			BusquedaUnidadSupervisadaViewDTO unidadSupervisadaViewDTO = new BusquedaUnidadSupervisadaViewDTO();
			unidadSupervisadaViewDTO.setIdUnidadSupervisada(solicitudPruebaReprueba.getIdUnidadSupervisada());
			busquedaUnidadSupervisadaViewDTO.add(unidadSupervisadaViewDTO);
		}
	
		return busquedaUnidadSupervisadaViewDTO;
	}
	
	public static List<BusquedaUnidadSupervisadaViewDTO> listaTanqueGlpConsumidorDirectoDTOFilter(List<PghTanqueGlpConsumidorDirecto> pghTanqueGlpConsumidorDirecto) {
		List<BusquedaUnidadSupervisadaViewDTO> busquedaUnidadSupervisadaViewDTO = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
		for (PghTanqueGlpConsumidorDirecto solicitudPruebaReprueba : pghTanqueGlpConsumidorDirecto) {
			BusquedaUnidadSupervisadaViewDTO unidadSupervisadaViewDTO = new BusquedaUnidadSupervisadaViewDTO();
			unidadSupervisadaViewDTO.setIdUnidadSupervisada(solicitudPruebaReprueba.getIdUnidadSupervisada());
			busquedaUnidadSupervisadaViewDTO.add(unidadSupervisadaViewDTO);
		}
	
		return busquedaUnidadSupervisadaViewDTO;
	}
}
