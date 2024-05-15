package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisadaV;
import gob.osinergmin.siguoweb.domain.Mdi_Unidad_Supervisada;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaVDTO;


public class UnidadSupervisadaBuilder {
	
	public static List<UnidadSupervisadaVDTO> toListUnidadSupervisadaVDto(List<MdiUnidadSupervisadaV> lista) {
		UnidadSupervisadaVDTO registroDTO;
	        List<UnidadSupervisadaVDTO> retorno = new ArrayList<UnidadSupervisadaVDTO>();
	        if (lista != null) {
	            for (MdiUnidadSupervisadaV valor : lista) {
	                registroDTO = toUnidadSupervisadaVDto(valor);
	                retorno.add(registroDTO);
	            }
	        }
	        return retorno;
	} 
	
	public static UnidadSupervisadaVDTO toUnidadSupervisadaVDto(MdiUnidadSupervisadaV registro) {
    	
		    UnidadSupervisadaVDTO registroDTO = new UnidadSupervisadaVDTO();
	        
		    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
		    registroDTO.setRuc(registro.getRuc());
		    registroDTO.setNombreUnidad(registro.getNombreUnidad());
		    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
		    registroDTO.setDireccion(registro.getDireccion());
		    registroDTO.setNroRegistroHidrocarburo(registro.getNroRegistroHidrocarburo());
		    registroDTO.setIdEmpresaSupervisada(registro.getIdEmpresaSupervisada());
		    registroDTO.setRazonSocial(registro.getRazonSocial());
		    registroDTO.setNumeroIdentificacion(registro.getNumeroIdentificacion());
		    registroDTO.setIdActividad(registro.getIdActividad());
		    registroDTO.setActivarScopGlp(registro.getActivarScopGlp());
		    registroDTO.setCodigo(registro.getCodigo());
	        return registroDTO;
	}
	
	public static List<UnidadSupervisadaDTO> toListUnidadSupervisadaDto(List<Mdi_Unidad_Supervisada> lista) {
		UnidadSupervisadaDTO registroDTO;
	        List<UnidadSupervisadaDTO> retorno = new ArrayList<UnidadSupervisadaDTO>();
	        if (lista != null) {
	            for (Mdi_Unidad_Supervisada valor : lista) {
	                registroDTO = toUnidadSupervisadaDto(valor);
	                retorno.add(registroDTO);
	            }
	        }
	        return retorno;
	} 
	
	public static UnidadSupervisadaDTO toUnidadSupervisadaDto(Mdi_Unidad_Supervisada registro) {
	    	
		UnidadSupervisadaDTO registroDTO = new UnidadSupervisadaDTO();
	        
		    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
		    registroDTO.setEstadoUnidadSupervisada(registro.getEstado());
		    registroDTO.setCodigoOsinergminUnidadSupervisada(registro.getCodigoOsinergmin());
		   
	        return registroDTO;
	}

}
