package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.EmpresaCompletaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.dto.filter.FiltroEmSupViewDTO;
import gob.osinergmin.siguoweb.service.exception.EmpresaSupervisadaException;
import java.util.Map;

/**
 * Servicio web en el cliente.
 * @author Erick Ortiz
 *
 */
public interface EmpresaSupervisadaService {
	/**
	 * Busca Empresa Supervisada segun filtro 
	 * @param filtro Filtro de busqueda
	 * @return mapa con contador y lista de empresas
	 * @throws EmpresaSupervisadaException 
	 */
    public Map<String, Object> buscarEmpresaSupervisada(FiltroEmSupViewDTO filtro) throws EmpresaSupervisadaException;
    /**
     * Busca una empresa supervisada con direcciones y representantes
     * @param idEmpresaSupervisada id de empresa supervisada
     * @return empresa supervisada, lista de direcciones, lista de representantes
      * @throws EmpresaSupervisadaException
     */
    public Map<String, Object> obtenerEmpresaSupervisadaPorId(Long idEmpresaSupervisada) throws EmpresaSupervisadaException;
    
    /**
     * Crea un registro de empresa supervisada
     * @param empresa Empresa supervisada a registrar
     * @param usuario Usuario operador
     * @return Id de empresa supervisada creada
     * @throws EmpresaSupervisadaException 
     */
    public Long crearEmpresaSupervisada(EmpresaSupViewDTO empresa, UsuarioViewDTO usuario) throws EmpresaSupervisadaException;
    
    /**
     * Edita un registro de empresa supervisada
     * @param empresa Empresa supervisada a registrar
     * @param usuario Usuario operador
     * @return Id de empresa supervisada editada
     * @throws EmpresaSupervisadaException
     */
    public Long editarEmpresaSupervisada(EmpresaSupViewDTO empresa, UsuarioViewDTO usuario) throws EmpresaSupervisadaException;
    
    /**
     * Crea una empresa con direcciones y representantes (usado con impartacion desde sunat)
     * @param empresa Empresa con direcciones y representes
     * @param usuario operador
     * @return Empresa completa con ids 
     * @throws EmpresaSupervisadaException
     */
    public EmpresaCompletaViewDTO crearEmpresaCompleta(EmpresaCompletaViewDTO empresa, UsuarioViewDTO usuario) throws EmpresaSupervisadaException;
    
    //llama varias veces a los servicios
    public EmpresaCompletaViewDTO crearEmpresaCompleta2(EmpresaCompletaViewDTO empresa, UsuarioViewDTO usuario) throws EmpresaSupervisadaException;
}
