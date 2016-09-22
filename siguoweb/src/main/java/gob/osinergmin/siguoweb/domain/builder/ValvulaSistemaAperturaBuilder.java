/**
* Resumen		
* Objeto			: ValvulaSistemaAperturaBuilder.java
* Descripción		: Clase Builder ValvulaSistemaAperturaBuilder
* Fecha de Creación	: 16/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain.builder;
import java.util.ArrayList;
import java.util.List;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaSistemaAperturaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghValvulaSistemaApertura;
import gob.osinergmin.siguoweb.domain.PghValvulaActuacion;

public class ValvulaSistemaAperturaBuilder {
	
	public static List<ValvulaSistemaAperturaDTO> toListValvulaSistemaAperturaDTO(List<PghValvulaSistemaApertura> lista) {
		List<ValvulaSistemaAperturaDTO> retorno=new ArrayList<ValvulaSistemaAperturaDTO>();
		if (lista != null) {
            for (PghValvulaSistemaApertura registro : lista) {
                retorno.add(toValvulaSistemaAperturaDTO(registro));
            }
        }
		return retorno;
	}
	
	public static ValvulaSistemaAperturaDTO toValvulaSistemaAperturaDTO(PghValvulaSistemaApertura registro) {
		ValvulaSistemaAperturaDTO registroDTO=new ValvulaSistemaAperturaDTO();
		if(registro!=null){
			registroDTO.setIdValvSistAper(registro.getIdValvSistAper());
			registroDTO.setEstado(registro.getEstado());					
			if(registro.getIdTipoApertura()!=null && registro.getIdTipoApertura().getIdMaestroColumna()!=null){
				MaestroColumnaDTO tipoApertura=new MaestroColumnaDTO();
				tipoApertura.setIdMaestroColumna(registro.getIdTipoApertura().getIdMaestroColumna());
				tipoApertura.setDescripcion(registro.getIdTipoApertura().getDescripcion());
				tipoApertura.setCodigo(registro.getIdTipoApertura().getCodigo());			
				registroDTO.setTipoApertura(tipoApertura);
			}
			if(registro.getIdValvulaActuacion()!=null && registro.getIdValvulaActuacion().getIdValvulaActuacion()!=null){
				ValvulaActuacionDTO valvula=new ValvulaActuacionDTO();
				valvula.setIdValvulaActuacion(registro.getIdValvulaActuacion().getIdValvulaActuacion());
				registroDTO.setValvulaActuacion(valvula);
			}	
		}
        return registroDTO;
    }
	
	public static PghValvulaSistemaApertura getPghValvulaSistemaApertura(ValvulaSistemaAperturaDTO registro){
		PghValvulaSistemaApertura registroPGH=new PghValvulaSistemaApertura();
		if(registro!=null){		
			registroPGH.setIdValvSistAper(registro.getIdValvSistAper());
			registroPGH.setEstado(registro.getEstado());					
			if(registro.getTipoApertura()!=null && registro.getTipoApertura().getIdMaestroColumna()!=null){
				MdiMaestroColumna tipoApertura=new MdiMaestroColumna();
				tipoApertura.setIdMaestroColumna(registro.getTipoApertura().getIdMaestroColumna());
				tipoApertura.setDescripcion(registro.getTipoApertura().getDescripcion());
				registroPGH.setIdTipoApertura(tipoApertura);
			}
			if(registro.getValvulaActuacion()!=null && registro.getValvulaActuacion().getIdValvulaActuacion()!=null){
				PghValvulaActuacion valvula=new PghValvulaActuacion();
				valvula.setIdValvulaActuacion(registro.getValvulaActuacion().getIdValvulaActuacion());
				registroPGH.setIdValvulaActuacion(valvula);
			}	
		}
		return registroPGH;
	}
}
