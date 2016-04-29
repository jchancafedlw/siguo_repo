package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroSuspenHabiliViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.RhoException;

import java.util.List;

/**
 * Servicio web en el cliente.
 * @author eortiz
 *
 */
public interface RhoService {
    	
    	public List<RegistroHidrocarburoViewDTO> buscarRegistroHidrocarburo(Long idUnidadSupervisada);
    	
    	/**
	 * Crea un registro de hidrocarburos
	 * @param rhoView rho a registrar
	 * @param usuario operador
	 * @return id de rho registrado
	 * @throws RhoException
	 */
	public Long crearRho(RegistroHidrocarburoViewDTO rhoView, UsuarioViewDTO usuario) throws RhoException;
	/**
	 * edita un rho
	 * @param rhoView rho a editar
	 * @param usuario operador
	 * @return id de rho editado
	 * @throws RhoException
	 */
	public Long editarRho(RegistroHidrocarburoViewDTO rhoView, UsuarioViewDTO usuario) throws RhoException;
	/**
	 * elimina un rho
	 * @param rhoView rho a elminar
	 * @param usuario operador
	 * @return id de rho eliminado
	 * @throws RhoException
	 */
	public Long elminarRho(Long idRho, UsuarioViewDTO usuario) throws RhoException;
	
	public RegistroSuspenHabiliViewDTO obtenerRegistroSuspencionConfiguracion (Long idRegistroHidrocarburo);
	
	public List<RegistroSuspenHabiliViewDTO> buscarRegistroSuspencion(Long idRegistroHidrocarburo);
	
	public List<RegistroSuspenHabiliViewDTO> obtenerRegistroSuspencion(Long idRegistroHidrocarburo);
	
	public Long crearInicioRegistroSuspencion(RegistroSuspenHabiliViewDTO registroSuspenHabiliView, UsuarioViewDTO usuario) throws RhoException;
	
	public Long crearFinRegistroSuspencion(RegistroSuspenHabiliViewDTO registroSuspenHabiliView, RegistroHidrocarburoViewDTO rhoView, UsuarioViewDTO usuario) throws RhoException;
	
}
