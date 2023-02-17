/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service;


import java.util.List;

import gob.osinergmin.siguoweb.dto.PersonaJuridicaDTO;
import gob.osinergmin.siguoweb.dto.filter.PersonaJuridicaFilter;

/**
 *
 * @author jpiro
 */
public interface PersonaJuridicaService {
    public List<PersonaJuridicaDTO> listarPersonaJuridica(PersonaJuridicaFilter filtro);

}
