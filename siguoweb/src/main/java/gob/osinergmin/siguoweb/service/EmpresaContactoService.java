/**
* Resumen
* Objeto			: EmpresaContactoService.java
* Descripción		: Objeto con las interfaces del service de Contactos de la Empresa.
* PR de Creación	: 
* Autor				: 
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* SFS-598			24/08/2016		Daniel Cuse					Se crea el método listarDatosContactoTipoRepresentante()
* 																que lista Datos de Contacto por tipo de Contacto.
*/
package gob.osinergmin.siguoweb.service;

import java.util.List;
import java.util.Map;

import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.EmpresaContactoException;

import gob.osinergmin.mdicommon.domain.dto.EmpresaContactoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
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
	public Long eliminarEmpresaContacto(Long EmpresaContactoViewDTO, UsuarioViewDTO usuario) throws EmpresaContactoException;
	
	
	public List<EmpresaContactoDTO> listarDatosContacto (Long idUnidadSupervisada) throws EmpresaContactoException;
	
	public Map<String, Object> gabarEmpresaContacto(EmpresaContactoDTO contacto, UsuarioDTO usuario) throws EmpresaContactoException;

	Map<String, Object> actualizarEmpresaContacto(EmpresaContactoDTO empresaContactoDTO, UsuarioDTO usuario) throws EmpresaContactoException;

	Map<String, Object> eliminarEmpresaContacto(EmpresaContactoDTO empresaContactoDTO, UsuarioDTO usuario) throws EmpresaContactoException;
	/* OSINE_SFS-598 - RSIS 8 - Inicio */
	public List<EmpresaContactoDTO> listarDatosContactoTipoRepresentante(Long idUnidadSupervisada, Long idTipoContacto) throws EmpresaContactoException;
	/* OSINE_SFS-598 - RSIS 8 - Fin */
}
