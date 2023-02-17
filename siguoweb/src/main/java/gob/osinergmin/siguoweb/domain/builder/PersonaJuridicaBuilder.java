/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain.builder;
import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.MdiPersonaJuridica;
import gob.osinergmin.siguoweb.dto.PersonaJuridicaDTO;

/**
 *
 * @author jpiro
 */
public class PersonaJuridicaBuilder {
	
    public static List<PersonaJuridicaDTO> toListPersonaJuridicaDto(List<MdiPersonaJuridica> lista) {
        PersonaJuridicaDTO registroDTO;
        List<PersonaJuridicaDTO> retorno = new ArrayList<PersonaJuridicaDTO>();
        if (lista != null) {
            for (MdiPersonaJuridica maestro : lista) {
                registroDTO = toPersonaJuridicaDto(maestro);
                retorno.add(registroDTO);
            }
        }
        return retorno;
    } 
    
    
    public static PersonaJuridicaDTO toPersonaJuridicaDto(MdiPersonaJuridica registro) {
        PersonaJuridicaDTO registroDTO = new PersonaJuridicaDTO();
        
        registroDTO.setIdPersonaJuridica(registro.getIdPersonaJuridica());
        registroDTO.setRuc(registro.getRuc());
        registroDTO.setRazonSocial(registro.getRazonSocial());
        registroDTO.setDireccion(registro.getDireccion());
        registroDTO.setDepartamento(registro.getDepartamento());
        registroDTO.setProvincia(registro.getProvincia());
        registroDTO.setDistrito(registro.getDistrito());
        registroDTO.setTelefono(registro.getTelefono());
        registroDTO.setEmail(registro.getEmail());
        registroDTO.setWeb(registro.getWeb());
        
        return registroDTO;
    }
    
}
