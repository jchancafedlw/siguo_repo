/**
* Resumen		
* Objeto			: UbigeoBuilder.java
* Descripción		: Clase Builder UbigeoBuilder
* Fecha de Creación	: 02/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 09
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
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.siguoweb.domain.MdiUbigeo;

public class UbigeoBuilder {
	
	public static List<UbigeoDTO> toListUbigeoDto(List<MdiUbigeo> lista) {
		List<UbigeoDTO> retorno=new ArrayList<UbigeoDTO>();
		if (lista != null) {
            for (MdiUbigeo registro : lista) {
                retorno.add(getUbigeoDTO(registro));
            }
        }
		return retorno;
	}
	
	public static UbigeoDTO getUbigeoDTO(MdiUbigeo ubigeo){
		UbigeoDTO ubigeoDTO = null;
		if(ubigeo!=null && ubigeo.getMdiUbigeoPK()!=null){
			ubigeoDTO = new UbigeoDTO();
			ubigeoDTO.setEstado(ubigeo.getEstado());
			ubigeoDTO.setIdDepartamento(ubigeo.getMdiUbigeoPK().getIdDepartamento());
			ubigeoDTO.setIdProvincia(ubigeo.getMdiUbigeoPK().getIdProvincia());
			ubigeoDTO.setIdDistrito(ubigeo.getMdiUbigeoPK().getIdDistrito());
			ubigeoDTO.setNombre(ubigeo.getNombre());
		}
		return ubigeoDTO;
	}
}
