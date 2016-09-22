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

import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghAreaProceso;
import gob.osinergmin.siguoweb.domain.PghCilindroAreaProc;
import gob.osinergmin.mdicommon.domain.dto.AreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.CilindroAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;

public class CilindroAreaProcesoBuilder {
    
	public static List<CilindroAreaProcesoDTO> toListCilindroAreaProcesoDto(List<PghCilindroAreaProc> listaCilindro){
		CilindroAreaProcesoDTO cilindroDTO;
		List<CilindroAreaProcesoDTO> retorno = new ArrayList<CilindroAreaProcesoDTO>();
	    if(listaCilindro != null){
	    	for (PghCilindroAreaProc maestro : listaCilindro) {
	    		cilindroDTO = toCilindroreaProcesoDto(maestro);
                retorno.add(cilindroDTO);
            }
	    }
	    return retorno;
	}
	
	public static CilindroAreaProcesoDTO toCilindroreaProcesoDto(PghCilindroAreaProc registro) {
		CilindroAreaProcesoDTO registroDTO = new CilindroAreaProcesoDTO();
        
		registroDTO.setIdCilindroAreaProceso(registro.getIdCilindroAreaProc());
		registroDTO.setEstado(registro.getEstado());
		registroDTO.setSeleccionado(registro.getSeleccionado());
		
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
        
        if(registro.getIdProducto()!=null){
        	ProductoDTO maestroProducto=new ProductoDTO();
        	maestroProducto.setIdProducto(registro.getIdProducto().getIdProducto());
        	maestroProducto.setNombreCorto(registro.getIdProducto().getNombreCorto());
        	maestroProducto.setNombreLargo(registro.getIdProducto().getNombreLargo());
            registroDTO.setIdProducto(maestroProducto);
        }
        
        return registroDTO;
    }
	
	public static PghCilindroAreaProc getPghCilindroAreaProceso(CilindroAreaProcesoDTO registroDTO) {
		PghCilindroAreaProc registro = new PghCilindroAreaProc();
        
		registro.setIdCilindroAreaProc(registroDTO.getIdCilindroAreaProceso());
		registro.setEstado(registroDTO.getEstado());
		registro.setSeleccionado(registroDTO.getSeleccionado());
		
        if(registroDTO.getIdAreaProceso()!=null){
        	PghAreaProceso maestroArea=new PghAreaProceso();
        	maestroArea.setIdAreaProceso(registroDTO.getIdAreaProceso().getIdAreaProceso());
        	if(registroDTO.getIdAreaProceso().getIdUnidadSupervisada()!=null){
        		MdiUnidadSupervisada unidad = new MdiUnidadSupervisada();
        		unidad.setIdUnidadSupervisada(registro.getIdAreaProceso().getIdUnidadSupervisada().getIdUnidadSupervisada());
        		maestroArea.setIdUnidadSupervisada(unidad);
        	}
        	registro.setIdAreaProceso(maestroArea);
        }
        
        if(registroDTO.getIdProducto()!=null){
        	MdiProducto maestroProducto=new MdiProducto();
        	maestroProducto.setIdProducto(registroDTO.getIdProducto().getIdProducto());
        	maestroProducto.setNombreCorto(registroDTO.getIdProducto().getNombreCorto());
        	maestroProducto.setNombreLargo(registroDTO.getIdProducto().getNombreLargo());
        	registro.setIdProducto(maestroProducto);
        }
        
        return registro;
    }

}
