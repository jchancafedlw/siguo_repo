package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.PghResultadoPruebaDocumentoV;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaDocumentoVDTO;


public class ResultadoPruebaDocumentoBuilder {
	
   public static List<ResultadoPruebaDocumentoVDTO> toListResultadoPruebaDocumentoDto(List<PghResultadoPruebaDocumentoV> lista) {
		
    	ResultadoPruebaDocumentoVDTO registroDTO;
	        
		List<ResultadoPruebaDocumentoVDTO> retorno = new ArrayList<ResultadoPruebaDocumentoVDTO>();
	        if (lista != null) {
	            for (PghResultadoPruebaDocumentoV maestro : lista) {
	                registroDTO = toPghResultadoPruebaDocumentoV(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        
	   return retorno;
	}
    
  public static ResultadoPruebaDocumentoVDTO toPghResultadoPruebaDocumentoV(PghResultadoPruebaDocumentoV registro) {
		
	    ResultadoPruebaDocumentoVDTO registroDTO = new ResultadoPruebaDocumentoVDTO();

	    registroDTO.setIdResultadoPruebaDocumento(registro.getIdResultadoPruebaDocumento());
	    registroDTO.setIdDocumentoAdjunto(registro.getIdDocumentoAdjunto());
	    registroDTO.setIdResultadoPruebaReprueba(registro.getIdResultadoPruebaReprueba());
	    registroDTO.setNombreDocumento(registro.getNombreDocumento());
	    registroDTO.setDescripcionDocumento(registro.getDescripcionDocumento());
	    registroDTO.setArchivoAdjunto(registro.getArchivoAdjunto());
	    		
		return registroDTO;
	}
  
}
