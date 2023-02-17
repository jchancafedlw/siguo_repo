/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.PersonaJuridicaDTO;
import gob.osinergmin.siguoweb.dto.filter.PersonaJuridicaFilter;
import gob.osinergmin.siguoweb.service.exception.PersonaJuridicaException;

/**
 *
 * @author jpiro
 */
public interface PersonaJuridicaDAO {
    public List<PersonaJuridicaDTO> find(PersonaJuridicaFilter filtro) throws PersonaJuridicaException;
}
