/**
* Resumen
* Objeto			: IslaService.java
* Descripción		: Objeto con las interfaces del service de Islas.
* PR de Creación	: OSINE_SFS-598-RSIS-15.
* Autor				: Cristian Gonzalez.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.IslaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.IslaFilter;
import gob.osinergmin.siguoweb.service.exception.IslaException;

import java.util.List;
import java.util.Map;

public interface IslaService {
	
	// Islas
	public List<IslaDTO> listarIslas(IslaFilter isla) throws IslaException;
	
	public Map<String, Object> guardarIsla(IslaDTO isla,UsuarioDTO usuario) throws IslaException;

	public IslaDTO eliminarIsla(Long idIsla, UsuarioDTO usuario, boolean eliminarDetalle) throws IslaException;
	
	public Map<String, Object> actualizarIsla(IslaDTO isla, UsuarioDTO usuario, boolean auxiliarTipoDespacho) throws IslaException;
	
}
