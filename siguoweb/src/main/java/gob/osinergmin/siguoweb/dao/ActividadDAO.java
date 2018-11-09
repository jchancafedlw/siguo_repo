/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.siguoweb.dto.ActividadDTO2;
import gob.osinergmin.siguoweb.dto.filter.ActividadFilter;
import gob.osinergmin.siguoweb.service.exception.ActividadException;

/**
 *
 * @author jpiro
 */
public interface ActividadDAO {
    
	public List<ActividadDTO2> find(ActividadFilter filtro) throws ActividadException;
    public Long count(ActividadFilter filtro) throws ActividadException;
      
}
