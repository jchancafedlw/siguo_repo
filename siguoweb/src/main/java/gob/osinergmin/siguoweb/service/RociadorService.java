/**
* Resumen
* Objeto			: RociadorService.java
* Descripción		: Clase Service RociadorService
* Fecha de Creación : 16/08/2016.
* PR de Creación	: OSINE_SFS-598.
* Autor				: Víctor Rojas Barboza
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.service;
import gob.osinergmin.mdicommon.domain.dto.RociadorDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.RociadorFilter;
import gob.osinergmin.siguoweb.service.exception.RociadorException;
import java.util.List;
import java.util.Map;

public interface RociadorService {
	public Map<String, Object> guardarRociador(RociadorDTO rociadorDTO, UsuarioDTO usuarioDTO, String ubicacion) throws RociadorException;
	public Map<String, Object> actualizarRociador(RociadorDTO rociadorDTO,  UsuarioDTO usuarioDTO) throws RociadorException;
	public RociadorDTO eliminarRociador(Long idRociador,  UsuarioDTO usuarioDTO) throws RociadorException; 
	public List<RociadorDTO> listarRociador(RociadorFilter rociadorFilter ) throws RociadorException;
	public List<RociadorDTO> findRociador(RociadorFilter rociadorFilter ) throws RociadorException;
}
