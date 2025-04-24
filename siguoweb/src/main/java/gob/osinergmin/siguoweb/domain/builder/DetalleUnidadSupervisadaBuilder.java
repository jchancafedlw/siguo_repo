package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dao.UnidadSupervisadaDAO;
import gob.osinergmin.siguoweb.domain.PghDetalleUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghUnidadActividadV;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaActividadViewDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

public class DetalleUnidadSupervisadaBuilder {

    public static List<DetalleUnidadSupervisadaDTO> getDetalleUnidadeSupervisadaDTO(List<PghDetalleUnidadSupervisada> listaDetalleUnidadSupervisada) {
	List<DetalleUnidadSupervisadaDTO> listaUnidadSupervisdaDTO = new ArrayList<DetalleUnidadSupervisadaDTO>();

	if (!CollectionUtils.isEmpty(listaDetalleUnidadSupervisada)) {
	    DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO = new DetalleUnidadSupervisadaDTO();
	    for (PghDetalleUnidadSupervisada detalleUnidadSupervisada : listaDetalleUnidadSupervisada) {
		detalleUnidadSupervisadaDTO = getDetalleUnidadSupervisadaDTO(detalleUnidadSupervisada);
		listaUnidadSupervisdaDTO.add(detalleUnidadSupervisadaDTO);
	    }
	}
	return listaUnidadSupervisdaDTO;

    }

    public static DetalleUnidadSupervisadaDTO getDetalleUnidadSupervisadaDTO(PghDetalleUnidadSupervisada detalleUnidadSupervisada) {
	DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO = null;

	if (detalleUnidadSupervisada != null) {
	    detalleUnidadSupervisadaDTO = new DetalleUnidadSupervisadaDTO();
	    detalleUnidadSupervisadaDTO.setIdUnidadSupervisada(detalleUnidadSupervisada.getIdUnidadSupervisada());
	    detalleUnidadSupervisadaDTO.setCapacidad(detalleUnidadSupervisada.getCapacidad());
	    detalleUnidadSupervisadaDTO.setDiferenciada(detalleUnidadSupervisada.getDiferenciada());
	    detalleUnidadSupervisadaDTO.setEsEstrategica(detalleUnidadSupervisada.getEsEstrategica());
	    detalleUnidadSupervisadaDTO.setEstado(detalleUnidadSupervisada.getEstado());
	    detalleUnidadSupervisadaDTO.setFechaInformeTecnico(detalleUnidadSupervisada.getFechaInformeTecnico());
	    detalleUnidadSupervisadaDTO.setFechaResolucionDicapi(detalleUnidadSupervisada.getFechaResolucionDicapi());
	    detalleUnidadSupervisadaDTO.setIdDetalleUnidadSupervisada(detalleUnidadSupervisada.getIdDetalleUnidadSupervisada());
	    detalleUnidadSupervisadaDTO.setIdUnidadMedida(detalleUnidadSupervisada.getIdUnidadMedida());
	    detalleUnidadSupervisadaDTO.setNumeroInformeTecnico(detalleUnidadSupervisada.getNumeroInformeTecnico());
	    detalleUnidadSupervisadaDTO.setNumeroResolucionDicapi(detalleUnidadSupervisada.getNumeroResolucionDicapi());
	    detalleUnidadSupervisadaDTO.setPuntoTransferencia(detalleUnidadSupervisada.getNumeroResolucionDicapi());
	    detalleUnidadSupervisadaDTO.setSistemaEnfriamiento(detalleUnidadSupervisada.getSistemaEnfriamiento());
	    detalleUnidadSupervisadaDTO.setTipoDespachoGnv(detalleUnidadSupervisada.getTipoDespachoGnv());
	    detalleUnidadSupervisadaDTO.setTipoTransporte(detalleUnidadSupervisada.getTipoTransporte());
	    detalleUnidadSupervisadaDTO.setUbicacionBocasLlenado(detalleUnidadSupervisada.getUbicacionBocasLlenado());
	    detalleUnidadSupervisadaDTO.setUbicacionEquipoDespacho(detalleUnidadSupervisada.getUbicacionEquipoDespacho());
	    
	    detalleUnidadSupervisadaDTO.setFechaCreacion(detalleUnidadSupervisada.getFechaCreacion());
	    detalleUnidadSupervisadaDTO.setUsuarioCreacion(detalleUnidadSupervisada.getUsuarioCreacion());
	}
	return detalleUnidadSupervisadaDTO;

    }
    
    public static PghDetalleUnidadSupervisada getDetalleUnidadSupervisada(DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO) {
	PghDetalleUnidadSupervisada detalleUnidadSupervisada = null;

	if (detalleUnidadSupervisadaDTO != null) {
	    detalleUnidadSupervisada = new PghDetalleUnidadSupervisada();
	    detalleUnidadSupervisada.setIdUnidadSupervisada(detalleUnidadSupervisadaDTO.getIdUnidadSupervisada());
	    detalleUnidadSupervisada.setCapacidad(detalleUnidadSupervisadaDTO.getCapacidad());
	    detalleUnidadSupervisada.setDiferenciada(detalleUnidadSupervisadaDTO.getDiferenciada());
	    detalleUnidadSupervisada.setEsEstrategica(detalleUnidadSupervisadaDTO.getEsEstrategica());
	    detalleUnidadSupervisada.setEstado(detalleUnidadSupervisadaDTO.getEstado());
	    detalleUnidadSupervisada.setFechaInformeTecnico(detalleUnidadSupervisadaDTO.getFechaInformeTecnico());
	    detalleUnidadSupervisada.setFechaResolucionDicapi(detalleUnidadSupervisadaDTO.getFechaResolucionDicapi());
	    detalleUnidadSupervisada.setIdDetalleUnidadSupervisada(detalleUnidadSupervisadaDTO.getIdDetalleUnidadSupervisada());
	    detalleUnidadSupervisada.setIdUnidadMedida(detalleUnidadSupervisadaDTO.getIdUnidadMedida());
	    detalleUnidadSupervisada.setNumeroInformeTecnico(detalleUnidadSupervisadaDTO.getNumeroInformeTecnico());
	    detalleUnidadSupervisada.setNumeroResolucionDicapi(detalleUnidadSupervisadaDTO.getNumeroResolucionDicapi());
	    detalleUnidadSupervisada.setPuntoTransferencia(detalleUnidadSupervisadaDTO.getNumeroResolucionDicapi());
	    detalleUnidadSupervisada.setSistemaEnfriamiento(detalleUnidadSupervisadaDTO.getSistemaEnfriamiento());
	    detalleUnidadSupervisada.setTipoDespachoGnv(detalleUnidadSupervisadaDTO.getTipoDespachoGnv());
	    detalleUnidadSupervisada.setTipoTransporte(detalleUnidadSupervisadaDTO.getTipoTransporte());
	    detalleUnidadSupervisada.setUbicacionBocasLlenado(detalleUnidadSupervisadaDTO.getUbicacionBocasLlenado());
	    detalleUnidadSupervisada.setUbicacionEquipoDespacho(detalleUnidadSupervisadaDTO.getUbicacionEquipoDespacho());
	}
	return detalleUnidadSupervisada;

    }

	
	
	public static List<UnidadSupervisadaActividadViewDTO> getUnidadeSupervisadaActividadDTO(List<PghUnidadActividadV> listaDetalleUnidadSupevisada) {
		List<UnidadSupervisadaActividadViewDTO> listaUnidadSupervisdaDTO = new ArrayList<UnidadSupervisadaActividadViewDTO>();

		if (!CollectionUtils.isEmpty(listaDetalleUnidadSupevisada)) {
			UnidadSupervisadaActividadViewDTO detalleUnidadSupervisadaDTO = new UnidadSupervisadaActividadViewDTO();
		    for (PghUnidadActividadV detalleUnidadSupervisada : listaDetalleUnidadSupevisada) {
			detalleUnidadSupervisadaDTO = getUnidadSupervisadaActividadDTO(detalleUnidadSupervisada);
			listaUnidadSupervisdaDTO.add(detalleUnidadSupervisadaDTO);
		    }
		}
		return listaUnidadSupervisdaDTO;
	}
	
	 @SuppressWarnings("unused")
	public static UnidadSupervisadaActividadViewDTO getUnidadSupervisadaActividadDTO(PghUnidadActividadV unidadSupervisada) {
		 UnidadSupervisadaActividadViewDTO uniidadSupervisadaDTO = null;

			if (unidadSupervisada != null) {
				uniidadSupervisadaDTO = new UnidadSupervisadaActividadViewDTO();
				uniidadSupervisadaDTO.setCodOsinergmin(unidadSupervisada.getCodOsinergmin());
				uniidadSupervisadaDTO.setActividad(unidadSupervisada.getActividad());
				uniidadSupervisadaDTO.setCodActividad(unidadSupervisada.getCodActividad());
				uniidadSupervisadaDTO.setEstado(unidadSupervisada.getEstado());
				uniidadSupervisadaDTO.setDireccion(unidadSupervisada.getDireccion());
				uniidadSupervisadaDTO.setRuc(unidadSupervisada.getRuc());
				uniidadSupervisadaDTO.setNroRegistro(unidadSupervisada.getNroRegistro());
				uniidadSupervisadaDTO.setUbigeo(unidadSupervisada.getUbigeo());
				uniidadSupervisadaDTO.setRazonSocial(unidadSupervisada.getRazonSocial());
				//uniidadSupervisadaDTO.setIdUniSupervisada();
				uniidadSupervisadaDTO.setIdActividad(unidadSupervisada.getIdActividad());
				uniidadSupervisadaDTO.setIdActividadPadre(unidadSupervisada.getIdActividadPadre());
				uniidadSupervisadaDTO.setIdEstado(unidadSupervisada.getIdEstado());
				
			}
			return uniidadSupervisadaDTO;

		    }
		    

	 
}
