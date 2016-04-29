package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.EmpresaContactoException;

/**
 * Servicio web en el cliente.
 * @author Erick Ortiz
 *
 */
public interface EmpresaContactoService {	
	/**
	 * Crea un registro de un contacto de empresa (representante legal)
	 * @param contacto contacto registrado
	 * @param usuario operador
	 * @return id de usuario creaco
	 * @throws EmpresaContactoException
	 */
	public Long crearEmpresaContacto(EmpresaContactoViewDTO contacto, UsuarioViewDTO usuario) throws EmpresaContactoException;
	
	/**
	 * Edita un registro de un contacto de empresa (representante legal)
	 * @param contacto id de contacto a editar
	 * @param usuario operador
	 * @return id de usuario editado
	 * @throws EmpresaContactoException
	 */
	public Long editarEmpresaContacto(EmpresaContactoViewDTO contacto, UsuarioViewDTO usuario) throws EmpresaContactoException;
	
	/**
	 * Elimina logicamente un registro de empresa contacto
	 * @param idEmpresaContacto id de contactoa a eliminar
	 * @param usuario operador
	 * @return id de empresa eliminado
	 * @throws EmpresaContactoException
	 */
	public Long eliminarEmpresaContacto(Long idEmpresaContacto, UsuarioViewDTO usuario) throws EmpresaContactoException;
}
