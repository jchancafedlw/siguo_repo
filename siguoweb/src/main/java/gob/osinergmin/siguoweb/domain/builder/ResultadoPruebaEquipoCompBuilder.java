package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.PghResultadoPruebaEquipoCompV;
import gob.osinergmin.siguoweb.dto.ResultadoPruebaEquipoCompDTO;


public class ResultadoPruebaEquipoCompBuilder {
	
	
	public static List<ResultadoPruebaEquipoCompDTO> toListResultadoPruebaEquipoCompVDto(List<PghResultadoPruebaEquipoCompV> lista) {
		    
	    ResultadoPruebaEquipoCompDTO registroDTO;
	    
        List<ResultadoPruebaEquipoCompDTO> retorno = new ArrayList<ResultadoPruebaEquipoCompDTO>();
        if (lista != null) {
            for (PghResultadoPruebaEquipoCompV maestro : lista) {
                registroDTO = toPghResultadoPruebaEquipoCompV(maestro);
                retorno.add(registroDTO);
            }
        }
        return retorno;
	}
	
public static ResultadoPruebaEquipoCompDTO toPghResultadoPruebaEquipoCompV(PghResultadoPruebaEquipoCompV registro) {
		
		ResultadoPruebaEquipoCompDTO registroDTO = new ResultadoPruebaEquipoCompDTO();
	    
		registroDTO.setIdResultadoPruebaEquipoComp(registro.getIdResultadoPruebaEquipoComp());
		registroDTO.setIdResultadoPruebaReprueba(registro.getIdResultadoPruebaReprueba());
		registroDTO.setIdEquipoComponente(registro.getIdEquipoComponente());
		
        registroDTO.setTipoEquipo(registro.getTipoEquipo());
        registroDTO.setDescripcionEquipo(registro.getDescripcionEquipo());
        registroDTO.setComponenteTanque(registro.getComponenteTanque());
	    		
		return registroDTO;
	}
    
	
	
}
