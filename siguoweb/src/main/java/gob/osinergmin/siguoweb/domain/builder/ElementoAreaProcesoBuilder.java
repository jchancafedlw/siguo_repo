/**
* Resumen
* Objeto			: ElementoAreaProcesoBuilder.java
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
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghAreaProceso;
import gob.osinergmin.siguoweb.domain.PghElemAreaProc;
import gob.osinergmin.mdicommon.domain.dto.AreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.ElementoAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;

public class ElementoAreaProcesoBuilder {
    
	public static List<ElementoAreaProcesoDTO> toListElementoAreaProcesoDto(List<PghElemAreaProc> listaElemento){
		ElementoAreaProcesoDTO elementoDTO;
		List<ElementoAreaProcesoDTO> retorno = new ArrayList<ElementoAreaProcesoDTO>();
	    if(listaElemento != null){
	    	for (PghElemAreaProc maestro : listaElemento) {
	    		elementoDTO = toElementoAreaProcesoDto(maestro);
                retorno.add(elementoDTO);
            }
	    }
	    return retorno;
	}
	
	public static ElementoAreaProcesoDTO toElementoAreaProcesoDto(PghElemAreaProc registro) {
		ElementoAreaProcesoDTO registroDTO = new ElementoAreaProcesoDTO();
        
		registroDTO.setIdElementoAreaProceso(registro.getIdElemAreProc());
		
		if(registro.getIdTipoElementoAreaProc()!=null){
        	MaestroColumnaDTO maestroColumna=new MaestroColumnaDTO();
        	maestroColumna.setIdMaestroColumna(registro.getIdTipoElementoAreaProc().getIdMaestroColumna());
        	maestroColumna.setCodigo(registro.getIdTipoElementoAreaProc().getCodigo());
            maestroColumna.setDescripcion(registro.getIdTipoElementoAreaProc().getDescripcion());
            maestroColumna.setDominio(registro.getIdTipoElementoAreaProc().getDominio());
            maestroColumna.setAplicacion(registro.getIdTipoElementoAreaProc().getAplicacion());
            registroDTO.setIdTipoElementoAreaProceso(maestroColumna);
        }
		
		
		registroDTO.setEstado(registro.getEstado());
		registroDTO.setMarca(registro.getMarca());
		registroDTO.setModelo(registro.getModelo());
		registroDTO.setSerie(registro.getSerie());
		
        if(registro.getIdAreaProceso()!=null){
        	AreaProcesoDTO maestroArea=new AreaProcesoDTO();
        	maestroArea.setIdAreaProceso(registro.getIdAreaProceso().getIdAreaProceso());
        	if(registro.getIdAreaProceso().getIdUnidadSupervisada()!=null){
        		UnidadSupervisadaDTO unidad = new UnidadSupervisadaDTO();
        		unidad.setIdUnidadSupervisada(registro.getIdAreaProceso().getIdUnidadSupervisada().getIdUnidadSupervisada());
        		maestroArea.setIdUnidadSupervisada(unidad);
        	}
            registroDTO.setIdAreaProceso(maestroArea);
        }
        
        return registroDTO;
    }
	
	public static PghElemAreaProc getPghAreaProceso(ElementoAreaProcesoDTO registroDTO) {
		PghElemAreaProc registro = new PghElemAreaProc();
        
		registro.setIdElemAreProc(registroDTO.getIdElementoAreaProceso());
		
		if(registroDTO.getIdTipoElementoAreaProceso()!=null){
        	MdiMaestroColumna maestroColumna=new MdiMaestroColumna();
        	maestroColumna.setIdMaestroColumna(registroDTO.getIdTipoElementoAreaProceso().getIdMaestroColumna());
        	maestroColumna.setCodigo(registroDTO.getIdTipoElementoAreaProceso().getCodigo());
            maestroColumna.setDescripcion(registroDTO.getIdTipoElementoAreaProceso().getDescripcion());
            maestroColumna.setDominio(registroDTO.getIdTipoElementoAreaProceso().getDominio());
            maestroColumna.setAplicacion(registroDTO.getIdTipoElementoAreaProceso().getAplicacion());
            registro.setIdTipoElementoAreaProc(maestroColumna);
        }		
		
		registro.setEstado(registroDTO.getEstado());
		registro.setMarca(registroDTO.getMarca());
		registro.setModelo(registroDTO.getModelo());
		registro.setSerie(registroDTO.getSerie());
		
        if(registroDTO.getIdAreaProceso()!=null){
        	PghAreaProceso maestroArea=new PghAreaProceso();
        	maestroArea.setIdAreaProceso(registroDTO.getIdAreaProceso().getIdAreaProceso());
        	if(registroDTO.getIdAreaProceso().getIdUnidadSupervisada()!=null){
        		MdiUnidadSupervisada unidadSupervisada=new MdiUnidadSupervisada();
        		unidadSupervisada.setIdUnidadSupervisada(registroDTO.getIdAreaProceso().getIdUnidadSupervisada().getIdUnidadSupervisada());
        		maestroArea.setIdUnidadSupervisada(unidadSupervisada);
        	}
        	
            registro.setIdAreaProceso(maestroArea);
        }
        
        return registro;
    }

}
