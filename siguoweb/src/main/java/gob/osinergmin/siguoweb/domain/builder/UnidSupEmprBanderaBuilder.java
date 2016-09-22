/**
* Resumen		
* Objeto			: UnidSupeEmprBanderaBuilder.java
* Descripción		: Clase Builder UnidSupeEmprBanderaBuilder
* Fecha de Creación	: 13/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 05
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
import gob.osinergmin.siguoweb.domain.PghEmpresaBandera;
import gob.osinergmin.siguoweb.domain.PghUnidSupEmprBandera;
import gob.osinergmin.siguoweb.dto.EmpresaBanderaDTO;
import gob.osinergmin.siguoweb.dto.UnidSupEmprBanderaDTO;

public class UnidSupEmprBanderaBuilder {
	public static List<UnidSupEmprBanderaDTO> toListUnidSupeEmprBanderaDto(List<PghUnidSupEmprBandera> lista) {
		List<UnidSupEmprBanderaDTO> retorno=new ArrayList<UnidSupEmprBanderaDTO>();
		if (lista != null) {
            for (PghUnidSupEmprBandera registro : lista) {
                retorno.add(toUnidSupeEmprBanderaDto(registro));
            }
        }
		return retorno;
	}
	
	public static UnidSupEmprBanderaDTO toUnidSupeEmprBanderaDto(PghUnidSupEmprBandera registro) {
		UnidSupEmprBanderaDTO registroDTO=new UnidSupEmprBanderaDTO();
		if(registro!=null){
			registroDTO.setIdUnidSupEmprBandera(registro.getIdUnidSupEmprBandera());
			registroDTO.setEstado(registro.getEstado());			
			if(registro.getIdEmpresaBandera()!=null && registro.getIdEmpresaBandera().getIdEmpresaBandera()!=null){
				EmpresaBanderaDTO registroEmpreDTO=EmpresaBanderaBuilder.toEmpresaBanderaDto(registro.getIdEmpresaBandera());
				registroDTO.setIdEmpresaBandera(registroEmpreDTO);				
			}
			if(registro.getIdUnidadSupervisada()!=null){
				registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
			}
		}		
        return registroDTO;
    }

	public static PghUnidSupEmprBandera getPghUnidSupeEmprBandera(UnidSupEmprBanderaDTO registro){
		PghUnidSupEmprBandera registroPGH=new PghUnidSupEmprBandera();
		if(registro!=null){
			registroPGH.setIdUnidSupEmprBandera(registro.getIdUnidSupEmprBandera());
			registroPGH.setEstado(registro.getEstado());
			if(registro.getIdEmpresaBandera()!=null && registro.getIdEmpresaBandera().getIdEmpresaBandera()!=null){
				PghEmpresaBandera pghEmpresaBandera=EmpresaBanderaBuilder.getPghEmpresaBandera(registro.getIdEmpresaBandera());
				registroPGH.setIdEmpresaBandera(pghEmpresaBandera);				
			}
			registroPGH.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
		}
		return registroPGH;
	}
}
