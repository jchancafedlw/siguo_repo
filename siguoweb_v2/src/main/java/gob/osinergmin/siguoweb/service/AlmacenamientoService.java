package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.AlmacenamientoException;

/**
 * Clase de servicio local para almacenamiento
 * @author eortiz
 *
 */
public interface AlmacenamientoService {
	
	/**
	 * Guarda un registro de almacenamiento
	 * @param almacenamiento almacenamiento a registrar
	 * @param usuario operador
	 * @return id de almacenamiento registrado
	 * @throws AlmacenamientoException
	 */
	public Long guardarAlmacenamiento(AlmacenamientoViewDTO almacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Editar un registro de almacenamiento
	 * @param almacenamiento almacenamiento a editar
	 * @param usuario operador
	 * @return id de almacenamietno editado
	 * @throws AlmacenamientoException
	 */
	public Long editarAlmacenamiento(AlmacenamientoViewDTO almacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Elminar un registro de almacenamiento
	 * @param almacenamiento almacenamiento a eliminar
	 * @param usuario operador
	 * @return id de almacenamiento a eliminar
	 * @throws AlmacenamientoException 
	 */
	public Long eliminarAlmacenamiento(Long idAlmacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Crea un compartimiento con su lista de productos iniciales
	 * @param compartimiento compartimiento a guardar
	 * @param usuario operador
	 * @return comartimiento guardado
	 * @throws AlmacenamientoException
	 */
	public CompartimientoViewDTO guardarCompartimiento(CompartimientoViewDTO compartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Editar un compartimiento con su lista de productos iniciales
	 * @param compartimiento compartimiento a editar
	 * @param usuario operador
	 * @return compartimeinto editado
	 * @throws AlmacenamientoException
	 */
	public CompartimientoViewDTO editarCompartimiento(CompartimientoViewDTO compartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Elimina logicamente un compartimiento y sus productos
	 * @param idCompartimiento id compartimiento a eliminar
	 * @param usuario operador
	 * @return id compartimiento eliminado
	 * @throws AlmacenamientoException
	 */
	public Long eliminarCompartimiento(Long idCompartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	

}
