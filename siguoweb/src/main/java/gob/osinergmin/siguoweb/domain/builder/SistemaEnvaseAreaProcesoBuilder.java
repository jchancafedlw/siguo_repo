/**
* Resumen
* Objeto			: SistemaEnvaseAreaProcesoBuilder.java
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

import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghAreaProceso;
import gob.osinergmin.siguoweb.domain.PghSistEnvaAreaProc;
import gob.osinergmin.mdicommon.domain.dto.AreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.SistemaEnvaseAreaProcesoDTO;

public class SistemaEnvaseAreaProcesoBuilder {
    
	public static List<SistemaEnvaseAreaProcesoDTO> toListSistemaEnvaseAreaProcesoDto(List<PghSistEnvaAreaProc> listaEnvase){
		SistemaEnvaseAreaProcesoDTO envaseDTO;
		List<SistemaEnvaseAreaProcesoDTO> retorno = new ArrayList<SistemaEnvaseAreaProcesoDTO>();
	    if(listaEnvase != null){
	    	for (PghSistEnvaAreaProc maestro : listaEnvase) {
	    		envaseDTO = toSistemaEnvaseAreaProcesoDto(maestro);
                retorno.add(envaseDTO);
            }
	    }
	    return retorno;
	}
	
	public static SistemaEnvaseAreaProcesoDTO toSistemaEnvaseAreaProcesoDto(PghSistEnvaAreaProc registro) {
		SistemaEnvaseAreaProcesoDTO registroDTO = new SistemaEnvaseAreaProcesoDTO();
        
		registroDTO.setIdSistemaEnvasado(registro.getIdSistemaEnvasado());
		if(registro.getIdTipoSistemaEnvasado()!=null){
			MaestroColumnaDTO maestro = new MaestroColumnaDTO();
			maestro.setIdMaestroColumna(registro.getIdTipoSistemaEnvasado().getIdMaestroColumna());
			maestro.setDescripcion(registro.getIdTipoSistemaEnvasado().getDescripcion());
			maestro.setCodigo(registro.getIdTipoSistemaEnvasado().getCodigo());
			maestro.setDominio(registro.getIdTipoSistemaEnvasado().getDominio());
			registroDTO.setIdTipoSistemaEnvasado(maestro);
			
		}
		registroDTO.setCantidadBalanzas(registro.getCantidadBalanzas());
		registroDTO.setEstado(registro.getEstado());
		
        if(registro.getIdAreaProceso()!=null){
        	AreaProcesoDTO maestroArea=new AreaProcesoDTO();
        	maestroArea.setIdAreaProceso(registro.getIdAreaProceso().getIdAreaProceso());
            registroDTO.setIdAreaProceso(maestroArea);
        }
        
        return registroDTO;
    }
	
	public static PghSistEnvaAreaProc getPghSistemaEvaseAreaProceso(SistemaEnvaseAreaProcesoDTO registroDTO) {
		PghSistEnvaAreaProc registro = new PghSistEnvaAreaProc();
        
		registro.setIdSistemaEnvasado(registroDTO.getIdSistemaEnvasado());
		if(registroDTO.getIdTipoSistemaEnvasado()!=null){
			MdiMaestroColumna maestro = new MdiMaestroColumna();
			maestro.setIdMaestroColumna(registroDTO.getIdTipoSistemaEnvasado().getIdMaestroColumna());
			maestro.setDescripcion(registroDTO.getIdTipoSistemaEnvasado().getDescripcion());
			maestro.setCodigo(registroDTO.getIdTipoSistemaEnvasado().getCodigo());
			maestro.setDominio(registroDTO.getIdTipoSistemaEnvasado().getDominio());
			registro.setIdTipoSistemaEnvasado(maestro);
			
		}
		
		registro.setCantidadBalanzas(registroDTO.getCantidadBalanzas());
		registro.setEstado(registroDTO.getEstado());
		
		
        if(registroDTO.getIdAreaProceso()!=null){
        	PghAreaProceso maestroArea=new PghAreaProceso();
        	maestroArea.setIdAreaProceso(registroDTO.getIdAreaProceso().getIdAreaProceso());
            registro.setIdAreaProceso(maestroArea);
        }
        
        return registro;
    }

}
