/**
* Resumen                        
* Objeto                 : EquipoContraIncendioService.java
* Descripción			 : Objeto con las interfaces del service de EquipoContraIncendio.
* Fecha de Creación      : 26/08/2016.
* PR de Creación		 : OSINE_SFS-598 - RSIS24
* Autor                  : Victoria Ubaldo
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
package gob.osinergmin.siguoweb.service;
import gob.osinergmin.mdicommon.domain.dto.EquipoContraIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.EquipoContraIncendioFilter;
import gob.osinergmin.siguoweb.service.exception.EquipoContraIncendioException;
import java.util.List;
public interface EquipoContraIncendioService {
	public EquipoContraIncendioDTO guardarEquipoContraIncendio(EquipoContraIncendioDTO equipoContraIncendioDTO, UsuarioDTO usuarioDTO) throws EquipoContraIncendioException;
	public EquipoContraIncendioDTO actualizarEquipoContraIncendio(EquipoContraIncendioDTO equipoContraIncendioDTO, UsuarioDTO usuarioDTO) throws EquipoContraIncendioException;
	public List<EquipoContraIncendioDTO> buscarEquipoContraIncendio(Long idUnidadSupervisada) throws EquipoContraIncendioException;
	public List<EquipoContraIncendioDTO> findEquipoContraIncendio(EquipoContraIncendioFilter filtro) throws EquipoContraIncendioException;
}
