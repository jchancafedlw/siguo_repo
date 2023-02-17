/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dao;

 
import java.util.List;

import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.SolicitudPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.service.exception.SolicitudPruebaRepruebaException;

/**
 *
 * @author jpiro
 */
public interface SolicitudPruebaRepruebaDAO {
	
    public List<SolicitudPruebaRepruebaDTO> find(SolicitudPruebaRepruebaFilter filtro) throws SolicitudPruebaRepruebaException;
 
}
