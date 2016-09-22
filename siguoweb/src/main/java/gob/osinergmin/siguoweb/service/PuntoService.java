/**
* Resumen		
* Objeto			: PuntoService.java
* Descripción		: Clase Service PuntoService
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
import java.util.List;

import gob.osinergmin.mdicommon.domain.dto.PuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.PuntoFilter;
import gob.osinergmin.siguoweb.service.exception.PuntoException;

public interface PuntoService {
	public PuntoDTO guardarPunto(PuntoDTO puntoDTO, UsuarioDTO usuarioDTO) throws PuntoException;
	public PuntoDTO actualizarPunto(PuntoDTO puntoDTO, UsuarioDTO usuarioDTO) throws PuntoException;
	public Boolean eliminarPunto(Long idPunto, UsuarioDTO usuarioDTO) throws PuntoException;
	public List<PuntoDTO> findPunto(PuntoFilter filtro) throws PuntoException;
}
