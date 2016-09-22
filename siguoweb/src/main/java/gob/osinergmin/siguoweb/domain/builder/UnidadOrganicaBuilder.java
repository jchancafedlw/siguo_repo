/**
* Resumen		
* Objeto			: UnidadOrganicaBuilder.java
* Descripción		: Clase Builder UnidadOrganicaBuilder
* Fecha de Creación	: 26/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 024
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain.builder;
import gob.osinergmin.mdicommon.domain.dto.UnidadOrganicaDTO;
import gob.osinergmin.siguoweb.domain.MdiUnidadOrganica;
import java.util.ArrayList;
import java.util.List;

public class UnidadOrganicaBuilder {
    
    public static List<UnidadOrganicaDTO> toListUnidadOrganicaDto(List<MdiUnidadOrganica> lista) {
      UnidadOrganicaDTO unidadOrganicaDTO;
        List<UnidadOrganicaDTO> listaUnidadOrganicaDTO = new ArrayList<UnidadOrganicaDTO>();
        if (lista != null) {
            for (MdiUnidadOrganica maestro : lista) {
                unidadOrganicaDTO = toUnidadOrganicaDto(maestro); 
                listaUnidadOrganicaDTO.add(unidadOrganicaDTO);
            }
        }
        return listaUnidadOrganicaDTO;
    }
    
    public static UnidadOrganicaDTO toUnidadOrganicaDto(MdiUnidadOrganica unidadOrganica) {
        UnidadOrganicaDTO unidadOrganicaDTO = new UnidadOrganicaDTO();
        unidadOrganicaDTO.setIdUnidadOrganica(unidadOrganica.getIdUnidadOrganica());
        unidadOrganicaDTO.setIdUnidadOrganicaSuperior(unidadOrganica.getIdUnidadOrganicaSuperior());
        unidadOrganicaDTO.setDescripcion(unidadOrganica.getDescripcion());
        unidadOrganicaDTO.setSigla(unidadOrganica.getSigla());
        unidadOrganicaDTO.setEstado(unidadOrganica.getEstado());
        
        return  unidadOrganicaDTO;
    }       
}
