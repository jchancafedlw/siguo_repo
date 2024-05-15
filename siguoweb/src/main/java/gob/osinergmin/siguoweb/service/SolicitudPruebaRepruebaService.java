/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service;


import java.util.List;

import javax.persistence.Query;


import gob.osinergmin.siguoweb.dto.ResultadoPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;
import gob.osinergmin.siguoweb.dto.filter.ResultadoPruebaRepruebaFilter;
import gob.osinergmin.siguoweb.dto.filter.SolicitudPruebaRepruebaFilter;

/**
 * @author jpiro
 */

public interface SolicitudPruebaRepruebaService {
	
    public List<SolicitudPruebaRepruebaDTO> listarSolicitudPruebaReprueba(SolicitudPruebaRepruebaFilter filtro);
	List<SolicitudPruebaRepruebaDTO> listarSolicitudPruebaRepruebaParaTanqueGLP2(SolicitudPruebaRepruebaFilter filtro); //AFC
	List<ResultadoPruebaRepruebaDTO> obtenerPruebaRepruebaParaTanqueGLPById(ResultadoPruebaRepruebaDTO dto);//AFC
	List<SolicitudPruebaRepruebaDTO> obtenerSolicitudRepruebaParaTanqueGLPById(long idsolicitud);//AFC
	public List<SolicitudPruebaRepruebaDTO> listarResultadoPruebaReprueba(SolicitudPruebaRepruebaFilter filtro);
	List<SolicitudPruebaRepruebaDTO> obtenerSolicitudRepruebaParaTanqueGLPById2(long idsolicitud);//AFC
	public List<SolicitudPruebaRepruebaDTO> listarSolicitudPruebaRepruebaUT(SolicitudPruebaRepruebaFilter filtro);

}
