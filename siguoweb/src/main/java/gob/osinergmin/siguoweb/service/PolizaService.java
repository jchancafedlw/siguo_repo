package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.PolizaException;

public interface PolizaService {
	/**
	 * Guarda un poliza en base de datos
	 * @param poliza poliza a crear
	 * @param usuario operador
	 * @return id poliza creada
	 * @throws PolizaException 
	 */
	public Long crearPoliza(PolizaViewDTO poliza, UsuarioViewDTO usuario) throws PolizaException;
	/**
	 * Edita un poliza en base de datos
	 * @param poliza poliza a editar
	 * @param usuario operador
	 * @return id poliza editada
	 * @throws PolizaException
	 */
	public Long editarPoliza(PolizaViewDTO poliza, UsuarioViewDTO usuario) throws PolizaException;
	/**
	 * Eliminar un poliza en base de datos
	 * @param idPoliza id poliza a eliminar 
	 * @param usuario operador
	 * @return id poliza eliminada
	 * @throws PolizaException
	 */
	public Long eliminarPoliza(Long idPoliza, UsuarioViewDTO usuario) throws PolizaException;
}
