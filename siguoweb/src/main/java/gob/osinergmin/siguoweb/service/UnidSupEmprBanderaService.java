/**
* Resumen		
* Objeto			: UnidSupEmprBanderaService.java
* Descripción		: Clase Service UnidSupEmprBanderaService
* Fecha de Creación	: 13/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 05
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service;
import java.util.List;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.UnidSupEmprBanderaFilter;
import gob.osinergmin.siguoweb.dto.UnidSupEmprBanderaDTO;
import gob.osinergmin.siguoweb.service.exception.UnidSupEmprBanderaException;

public interface UnidSupEmprBanderaService {
	public UnidSupEmprBanderaDTO guardarUnidSupeEmprBandera(UnidSupEmprBanderaDTO unidadDTO, UsuarioDTO usuarioDTO) throws UnidSupEmprBanderaException;
	public UnidSupEmprBanderaDTO actualizarUnidSupeEmprBandera(UnidSupEmprBanderaDTO unidadDTO, UsuarioDTO usuario) throws UnidSupEmprBanderaException;
	public List<UnidSupEmprBanderaDTO> findUnidSupeEmprBandera(UnidSupEmprBanderaFilter unidadFilter) throws UnidSupEmprBanderaException;
}
