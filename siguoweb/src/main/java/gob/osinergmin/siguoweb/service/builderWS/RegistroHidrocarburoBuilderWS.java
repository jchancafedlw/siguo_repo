/**
* Resumen		
* Objeto			: RegistroHidrocarburoBuilderWS.java
* Descripción		: Clase Builder RegistroHidrocarburoBuilderWS
* Fecha de Creación	: 09/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 06
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service.builderWS;
import java.util.ArrayList;
import java.util.List;
import org.springframework.util.CollectionUtils;
import gob.osinergmin.mdicommon.domain.dto.RegistroHidrocarburoDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;

public class RegistroHidrocarburoBuilderWS {
	public static List<RegistroHidrocarburoViewDTO> getListaRegistroHidrocarburoDTO(List<RegistroHidrocarburoDTO> listaRegistroHidrocarburo) {
		List<RegistroHidrocarburoViewDTO> listaRHODTO = null;
		if (!CollectionUtils.isEmpty(listaRegistroHidrocarburo)) {
			listaRHODTO = new ArrayList<RegistroHidrocarburoViewDTO>();
		    for (RegistroHidrocarburoDTO registroHidrocarburo : listaRegistroHidrocarburo) {
		    	RegistroHidrocarburoViewDTO registroHidrocarburoDTO = getRegistroHidrocarburo(registroHidrocarburo);
		    	listaRHODTO.add(registroHidrocarburoDTO);
		    }
		}
		return listaRHODTO;
	}
	
	public static RegistroHidrocarburoViewDTO getRegistroHidrocarburo(RegistroHidrocarburoDTO registroHidrocarburo) {
		RegistroHidrocarburoViewDTO registroHidrocarburoDTO = new RegistroHidrocarburoViewDTO();
		if (registroHidrocarburo != null) {
		    registroHidrocarburoDTO.setIdRegistroHidrocarburo(registroHidrocarburo.getIdRegistroHidrocarburo());
		    registroHidrocarburoDTO.setNumeroRegistroHidrocarburo(registroHidrocarburo.getNumeroRegistroHidrocarburo());
		    registroHidrocarburoDTO.setFechaEmision(registroHidrocarburo.getFechaEmision());
		    registroHidrocarburoDTO.setFechaAprobacion(registroHidrocarburo.getFechaAprobacion());
		    if(registroHidrocarburo.getEstadoProceso()!=null && registroHidrocarburo.getEstadoProceso().getIdMaestroColumna()!=null){
		    	registroHidrocarburoDTO.setIdEstadoProceso(registroHidrocarburo.getEstadoProceso().getIdMaestroColumna());
		    	registroHidrocarburoDTO.setEstadoProcesoDescripcion(registroHidrocarburo.getEstadoProceso().getDescripcion());
		    }		    
		    registroHidrocarburoDTO.setEstado(registroHidrocarburo.getEstado());
		    registroHidrocarburoDTO.setIdUnidadSupervisada(registroHidrocarburo.getIdRegistroHidrocarburo());
		    registroHidrocarburoDTO.setNroExpedienteSiged(registroHidrocarburo.getNroExpedienteSiged());
		}
		return registroHidrocarburoDTO;
	}
}
