package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.CoordenadaDireccionEmpresaSupException;
import gob.osinergmin.siguoweb.service.exception.DireccionEmpresaSupException;

/**
 * Servicio web en el cliente.
 * @author Erick Ortiz
 *
 */
public interface DireccionEmpresaSupService {
	/**
	 * Crea un registro de direccion empresa 
	 * @param direccion direccion a registrar
 	 * @param usuario operador
	 * @return id de direccion creada
	 * @throws DireccionEmpresaSupException
	 */
	public Long crearDireccionEmpresa(DireccionEmpSupViewDTO direccion, UsuarioViewDTO usuario) throws DireccionEmpresaSupException;
	/**
	 * Edita un registro de direccion empresa
	 * @param direccion direccion a editar
	 * @param usuario operador
	 * @return id de direccion editada
	 * @throws DireccionEmpresaSupException
	 */
	public Long editarDireccionEmpresa(DireccionEmpSupViewDTO direccion, UsuarioViewDTO usuario) throws DireccionEmpresaSupException;
	/**
	 * Elimina logicamente un registro de direccion empresa
	 * @param idDireccionEmpresa id de direccion a eliminar 
	 * @param usuario operador
 	 * @return id de direccion eliminada
	 * @throws DireccionEmpresaSupException
	 */
	public Long eliminarDireccionEmpresa(Long idDireccionEmpresa, UsuarioViewDTO usuario) throws DireccionEmpresaSupException;
	
	/**
	 * Guarda un registro de coordenada de direccion de empresa
	 * @return Coordenada y puntos guardados
	 * @throws CoordenadaDireccionEmpresaSupException
	 */
	public CoordenadaViewDTO guardarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario) throws CoordenadaDireccionEmpresaSupException;
	
	/**
	 * Editar un registro de coordenada de direccion de empresa
	 * @return Coordenada y puntos editar
	 * @throws CoordenadaDireccionEmpresaSupException
	 */
	public CoordenadaViewDTO editarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario) throws CoordenadaDireccionEmpresaSupException;
}
