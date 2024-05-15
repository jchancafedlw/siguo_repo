/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dao;

 
import java.util.List;

import javax.persistence.Query;

import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.SolicitudPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.service.exception.SolicitudPruebaRepruebaException;

/**
 *
 * @author jpiro
 */
public interface SolicitudPruebaRepruebaDAO {
	
    public List<SolicitudPruebaRepruebaDTO> find(SolicitudPruebaRepruebaFilter filtro) throws SolicitudPruebaRepruebaException;

	public List<SolicitudPruebaRepruebaDTO> findTanqueGLP2(SolicitudPruebaRepruebaFilter filtro) throws SolicitudPruebaRepruebaException;  //AFC

	public List<ResultadoPruebaRepruebaDTO> findByIDResultadoPrueba(Long idSolicitud)throws SolicitudPruebaRepruebaException; //AFC
	
	public List<SolicitudPruebaRepruebaDTO> findByIDSolicitudOPrueba(Long idSolicitud)throws SolicitudPruebaRepruebaException; //AFC

	public List<SolicitudPruebaRepruebaDTO> findByIDSolicitudOPruebaGLP(Long idsolicitud) throws SolicitudPruebaRepruebaException;//AFC

	public List<SolicitudPruebaRepruebaDTO> findUT(SolicitudPruebaRepruebaFilter filtro);
 
}
