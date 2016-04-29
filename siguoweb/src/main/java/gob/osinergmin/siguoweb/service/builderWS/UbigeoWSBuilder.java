package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.DepartamentoDTO;
import gob.osinergmin.mdicommon.domain.dto.DistritoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProvinciaDTO;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.dto.UbigeoViewDTO;

import java.util.ArrayList;
import java.util.List;

public class UbigeoWSBuilder {

    public static DepartamentoViewDTO getDepartamentoDTO(DepartamentoDTO departamento) {
	DepartamentoViewDTO departamentoViewDTO = new DepartamentoViewDTO();
	departamentoViewDTO.setIdDepartamento(departamento.getIdDepartamento());
	departamentoViewDTO.setNombre(departamento.getNombre());
	return departamentoViewDTO;

    }

    public static List<DepartamentoViewDTO> listaDepartamentoViewDTO(List<DepartamentoDTO> listaDepartamentoDTO) {
	List<DepartamentoViewDTO> listaDepartamentoViewDTO = new ArrayList<DepartamentoViewDTO>();
	for (DepartamentoDTO departamentoDTO : listaDepartamentoDTO) {
	    DepartamentoViewDTO departamentoViewDTO = new DepartamentoViewDTO();
	    departamentoViewDTO.setIdDepartamento(departamentoDTO.getIdDepartamento());
	    departamentoViewDTO.setNombre(departamentoDTO.getNombre());
	    listaDepartamentoViewDTO.add(departamentoViewDTO);
	}
	return listaDepartamentoViewDTO;
    }

    public static ProvinciaViewDTO getProvinciaDTO(ProvinciaDTO provincia) {
	ProvinciaViewDTO provinciaViewDTO = new ProvinciaViewDTO();
	provinciaViewDTO.setIdDepartamento(provincia.getIdDepartamento());
	provinciaViewDTO.setIdProvincia(provincia.getIdProvincia());
	provinciaViewDTO.setNombre(provincia.getNombre());
	return provinciaViewDTO;

    }

    public static List<ProvinciaViewDTO> listaProvinciaViewDTO(List<ProvinciaDTO> listaProvinciaDTO) {
	List<ProvinciaViewDTO> listaProvinciaViewDTO = new ArrayList<ProvinciaViewDTO>();
	for (ProvinciaDTO provinciaDTO : listaProvinciaDTO) {
	    ProvinciaViewDTO provinciaViewDTO = new ProvinciaViewDTO();
	    provinciaViewDTO.setIdDepartamento(provinciaDTO.getIdDepartamento());
	    provinciaViewDTO.setIdProvincia(provinciaDTO.getIdProvincia());
	    provinciaViewDTO.setNombre(provinciaDTO.getNombre());
	    listaProvinciaViewDTO.add(provinciaViewDTO);
	}
	return listaProvinciaViewDTO;

    }

    public static DistritoViewDTO getDistritoViewDTO(DistritoDTO distrito) {
	DistritoViewDTO distritoViewDTO = new DistritoViewDTO();
	distritoViewDTO.setIdDepartamento(distrito.getIdDepartamento());
	distritoViewDTO.setIdDistrito(distrito.getIdDistrito());
	distritoViewDTO.setIdProvincia(distrito.getIdProvincia());
	distritoViewDTO.setNombre(distrito.getNombre());
	return distritoViewDTO;
    }

    public static List<DistritoViewDTO> listaDistritoViewDTO(List<DistritoDTO> listaDistrito) {
	List<DistritoViewDTO> listaDistritoViewDTO = new ArrayList<DistritoViewDTO>();
	for (DistritoDTO distritoDTO : listaDistrito) {
	    DistritoViewDTO distritoViewDTO = new DistritoViewDTO();
	    distritoViewDTO.setIdDepartamento(distritoDTO.getIdDepartamento());
	    distritoViewDTO.setIdDistrito(distritoDTO.getIdDistrito());
	    distritoViewDTO.setIdProvincia(distritoDTO.getIdProvincia());
	    distritoViewDTO.setNombre(distritoDTO.getNombre());
	    listaDistritoViewDTO.add(distritoViewDTO);
	}
	return listaDistritoViewDTO;
    }
    
    /**
	 * convierte de UbigeoDTO a UbigeoViewDTO
	 * @param ubigeoDto  UbigeoDTO a convertir
	 * @return UbigeoViewDTO convertido
	 */
	public static UbigeoViewDTO getUbigeoBO(UbigeoDTO ubigeoDto){
		UbigeoViewDTO ubigeoView = null;
		if(ubigeoDto!=null){
			ubigeoView = new UbigeoViewDTO();
			ubigeoView.setNombre(ubigeoDto.getNombre());
			ubigeoView.setEstado(ubigeoDto.getEstado());
			ubigeoView.setIdDepartamento(ubigeoDto.getIdDepartamento());
			ubigeoView.setIdProvincia(ubigeoDto.getIdProvincia());
			ubigeoView.setIdDistrito(ubigeoDto.getIdDistrito());
		}
		return ubigeoView;
	}
	
	/**
	 * convierte de UbigeoViewDTO a UbigeoDTO
	 * @param ubigeoView UbigeoViewDTO a convertir
	 * @return UbigeoDTO convertido
	 */
	public static UbigeoDTO getUbigeoDTO(UbigeoViewDTO ubigeoView){
		UbigeoDTO ubigeoDto = null;
		if(ubigeoView!=null){
			ubigeoDto = new UbigeoDTO();
			ubigeoDto.setNombre(ubigeoView.getNombre());
			ubigeoDto.setEstado(ubigeoView.getEstado());
			ubigeoDto.setIdDepartamento(ubigeoView.getIdDepartamento());
			ubigeoDto.setIdProvincia(ubigeoView.getIdProvincia());
			ubigeoDto.setIdDistrito(ubigeoView.getIdDistrito());
		}
		return ubigeoDto;
	}

}
