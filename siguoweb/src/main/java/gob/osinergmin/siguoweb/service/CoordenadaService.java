/**
* Resumen		
* Objeto			: CoordenadaService.java
* Descripción		: Clase del modelo de dominio CoordenadaService
* Fecha de Creación	: 01/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 09
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service;
import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.CoordenadaFilter;
import gob.osinergmin.siguoweb.service.exception.CoordenadaException;

import java.util.List;

public interface CoordenadaService {
	public CoordenadaDTO guardarCoordenada(CoordenadaDTO coordenadaDTO, UsuarioDTO usuarioDTO) throws CoordenadaException;
	public CoordenadaDTO actualizarCoordenada(CoordenadaDTO coordenadaDTO, UsuarioDTO usuarioDTO) throws CoordenadaException;
	public Boolean eliminarCoordenada(Long idCoordenada, UsuarioDTO usuario) throws CoordenadaException;
	public List<CoordenadaDTO> findCoordenada(CoordenadaFilter filtro) throws CoordenadaException;
}
