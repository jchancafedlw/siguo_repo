/**
* Resumen
* Objeto			: UnidadMedidaBuilder.java
* Descripción		: Objeto que transmite datos del domain al DTO.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernan Torres Saenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;

public class UnidadMedidaBuilder {
    
	public static List<UnidadMedidaDTO> toListUnidadMedidaDto(List<MdiUnidadMedida> listaUnidadMedida){
		UnidadMedidaDTO unidadMedidaDTO;
		List<UnidadMedidaDTO> retorno = new ArrayList<UnidadMedidaDTO>();
	    if(listaUnidadMedida != null){
	    	for (MdiUnidadMedida maestro : listaUnidadMedida) {
	    		unidadMedidaDTO = toUnidadMedidaDto(maestro);
                retorno.add(unidadMedidaDTO);
            }
	    }
	    return retorno;
	}
	
	public static UnidadMedidaDTO toUnidadMedidaDto(MdiUnidadMedida registro) {
		UnidadMedidaDTO registroDTO = new UnidadMedidaDTO();
        
		registroDTO.setIdUnidadMedida(registro.getIdUnidadMedida());
		registroDTO.setNombreLargo(registro.getDescripcion());
		registroDTO.setNombreCorto(registro.getAbreviatura());
		registroDTO.setEstado(registro.getEstado());
        return registroDTO;
    }
	
}
