package gob.osinergmin.siguoweb.domain.builder;


import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.PghResultadoPruebaPersonalV;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaPersonalDTO;


public class ResultadoPruebaPersonalVBuilder {
	
	public static List<ResultadoPruebaPersonalDTO> toListResultadoPruebaPersonalVDto(List<PghResultadoPruebaPersonalV> lista) {
		    
		    ResultadoPruebaPersonalDTO registroDTO;
		    
	        List<ResultadoPruebaPersonalDTO> retorno = new ArrayList<ResultadoPruebaPersonalDTO>();
	        if (lista != null) {
	            for (PghResultadoPruebaPersonalV maestro : lista) {
	                registroDTO = toPghResultadoPruebaPersonalV(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        return retorno;
	} 
	
	
    public static ResultadoPruebaPersonalDTO toPghResultadoPruebaPersonalV(PghResultadoPruebaPersonalV registro) {
		
    	ResultadoPruebaPersonalDTO registroDTO = new ResultadoPruebaPersonalDTO();
	    
	    registroDTO.setIdResultadoPruebaPersonal(registro.getIdResultadoPruebaPersonal());
	    registroDTO.setIdResultadoPruebaReprueba(registro.getIdResultadoPruebaReprueba());
	    registroDTO.setIdSedePersonalAutorizado(registro.getIdSedePersonalAutorizado());
	    registroDTO.setTipoDocumento(registro.getTipoDocumento());
	    registroDTO.setNumeroDocumento(registro.getNumeroDocumento());
	    registroDTO.setNombre(registro.getNombre());
	    registroDTO.setApellidoPaterno(registro.getApellidoPaterno());
	    registroDTO.setApellidoMaterno(registro.getApellidoMaterno());
	    		
		return registroDTO;
	}
}
