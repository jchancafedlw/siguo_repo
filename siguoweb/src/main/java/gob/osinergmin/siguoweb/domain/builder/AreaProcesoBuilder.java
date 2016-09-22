/**
* Resumen
* Objeto			: AreaProcesoBuilder.java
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

import gob.osinergmin.mdicommon.domain.dto.AreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghAreaProceso;

import java.util.ArrayList;
import java.util.List;

public class AreaProcesoBuilder {
    	
	public static List<AreaProcesoDTO> toListAreaProcesoDto(List<PghAreaProceso> listaAreas){
		AreaProcesoDTO areaDTO;
		List<AreaProcesoDTO> retorno = new ArrayList<AreaProcesoDTO>();
	    if(listaAreas != null){
	    	for (PghAreaProceso maestro : listaAreas) {
	    		areaDTO = toAreaProcesoDto(maestro);
                retorno.add(areaDTO);
            }
	    }
	    return retorno;
	}
	
	public static AreaProcesoDTO toAreaProcesoDto(PghAreaProceso registro) {
		AreaProcesoDTO registroDTO = new AreaProcesoDTO();
        
		registroDTO.setIdAreaProceso(registro.getIdAreaProceso());
		registroDTO.setCantidadZonasGlp(registro.getCantidadZonasGlp());
		registroDTO.setAreaPlataforma(registro.getAreaPlataforma());
		registroDTO.setAreaNoPlataforma(registro.getAreaNoPlataforma());
		registroDTO.setCantCilindrosPlataforma(registro.getCantCilindrosPlataforma());
		registroDTO.setCantCilindrosNoPlataforma(registro.getCantCilindrosNoPlataforma());
		registroDTO.setIdUnidadMedidaAreaPlataforma(registro.getIdUnidadMedidaAreaPlat());
		registroDTO.setIdUnidadMedidaAreaNoPlataforma(registro.getIdUnidadMedidaAreaNoPlat());
		registroDTO.setEstado(registro.getEstado());
        
        if(registro.getIdUnidadSupervisada()!=null){
        	UnidadSupervisadaDTO maestroUnidad=new UnidadSupervisadaDTO();
            maestroUnidad.setIdUnidadSupervisada(registro.getIdUnidadSupervisada().getIdUnidadSupervisada());
            maestroUnidad.setCodigoOsinergmin(registro.getIdUnidadSupervisada().getCodigoOsinergmin());
            maestroUnidad.setNombreUnidad(registro.getIdUnidadSupervisada().getNombreUnidad());
            registroDTO.setIdUnidadSupervisada(maestroUnidad);
        }
        
        return registroDTO;
    }
	
	public static PghAreaProceso getPghAreaProceso(AreaProcesoDTO registroDTO) {
		PghAreaProceso registro = new PghAreaProceso();
        
		registro.setIdAreaProceso(registroDTO.getIdAreaProceso());
		registro.setCantidadZonasGlp(registroDTO.getCantidadZonasGlp());
		registro.setAreaPlataforma(registroDTO.getAreaPlataforma());
		registro.setAreaNoPlataforma(registroDTO.getAreaNoPlataforma());
		registro.setCantCilindrosPlataforma(registroDTO.getCantCilindrosPlataforma());
		registro.setCantCilindrosNoPlataforma(registroDTO.getCantCilindrosNoPlataforma());
		registro.setIdUnidadMedidaAreaPlat(registroDTO.getIdUnidadMedidaAreaPlataforma());
		registro.setIdUnidadMedidaAreaNoPlat(registroDTO.getIdUnidadMedidaAreaNoPlataforma());
		registro.setEstado(registroDTO.getEstado());
		
        if(registroDTO.getIdUnidadSupervisada()!=null){
        	MdiUnidadSupervisada maestroUnidad=new MdiUnidadSupervisada();
            maestroUnidad.setIdUnidadSupervisada(registroDTO.getIdUnidadSupervisada().getIdUnidadSupervisada());
            maestroUnidad.setCodigoOsinergmin(registroDTO.getIdUnidadSupervisada().getCodigoOsinergmin());
            maestroUnidad.setNombreUnidad(registroDTO.getIdUnidadSupervisada().getNombreUnidad());
            registro.setIdUnidadSupervisada(maestroUnidad);
        }
        
        return registro;
    }

}
