/**
* Resumen
* Objeto			: AreaProcesoService.java
* Descripción		: Objeto con las interfaces del service de Areas de Proceso, sus Elementos, Envases y Cilindros.
* PR de Creación	: OSINE_SFS-598-RSIS-18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.AreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.CilindroAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.ElementoAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.SistemaEnvaseAreaProcesoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.service.exception.ElementoAreaProcesoException;

import java.util.List;
import java.util.Map;

public interface AreaProcesoService {
	
	// Elementos del Area de Proceso
	public List<ElementoAreaProcesoDTO> listarElementos(ElementoAreaProcesoDTO elemento) throws ElementoAreaProcesoException;

    public Map<String, Object> guardarElemento(ElementoAreaProcesoDTO elemento, UsuarioDTO usuario);
    
    public Map<String, Object> actualizarElemento(ElementoAreaProcesoDTO elemento, UsuarioDTO usuario);
    
    public ElementoAreaProcesoDTO eliminarElemento(Long idElemento, String estado, UsuarioDTO usuario);
    
    // Area Proceso
    public List<AreaProcesoDTO> listarAreasProceso(AreaProcesoDTO areaProceso);
    
    public Map<String, Object> guardarAreaProceso(AreaProcesoDTO areaProceso, UsuarioDTO usuario);
    
    public Map<String, Object> actualizarAreaProceso(AreaProcesoDTO areaProceso, UsuarioDTO usuario);
    
    
    // Sistema de Envasado
    public List<SistemaEnvaseAreaProcesoDTO> listarSistemasEnvasado(SistemaEnvaseAreaProcesoDTO sistema);
    
    public Map<String, Object> gestionarEnvases (List<SistemaEnvaseAreaProcesoDTO> listaSistemasInsertar, 
    		List<SistemaEnvaseAreaProcesoDTO> listaSistemasActualizar, UsuarioDTO usuario);
    
    // Cilindros
    public List<CilindroAreaProcesoDTO> listarCilindros(CilindroAreaProcesoDTO cilindro);
    
    public Map<String, Object> gestionarCilindros (List<CilindroAreaProcesoDTO> listaCilindrosInsertar, 
    		List<CilindroAreaProcesoDTO> listaCilindrosActualizar, UsuarioDTO usuario);
	
}
