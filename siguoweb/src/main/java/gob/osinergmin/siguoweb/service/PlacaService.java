package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.PlacaException;

public interface PlacaService {
	/**
	 * Guarda una placa
	 * @param placa Placa a guardar
	 * @param usuario operador
	 * @return Placa guardada
	 */
	public Long crearPlaca(PlacaViewDTO placa, UsuarioViewDTO usuario) throws PlacaException;
	/**
	 * Edita una placa
	 * @param placa placa a editar
	 * @param usuario operador
	 * @return id de placa editada
	 */
	public Long editarPlaca(PlacaViewDTO placa, UsuarioViewDTO usuario) throws PlacaException;
	/**
	 * Elimina logicamente una placa
	 * @param idPlaca id de placa a eliminar
	 * @param usuario operador
	 * @return id de placa eliminada
	 */
	public Long eliminarPlaca(Long idPlaca, UsuarioViewDTO usuario) throws PlacaException;
}
