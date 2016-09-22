/**
* Resumen		
* Objeto			: ValvulaSistemaAperturaService.java
* Descripción		: Clase Service ValvulaSistemaAperturaService
* Fecha de Creación	: 17/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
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
import gob.osinergmin.mdicommon.domain.dto.ValvulaSistemaAperturaDTO;
import gob.osinergmin.mdicommon.domain.ui.ValvulaSistemaAperturaFilter;
import gob.osinergmin.siguoweb.service.exception.ValvulaSistemaAperturaException;

public interface ValvulaSistemaAperturaService {
	public List<ValvulaSistemaAperturaDTO> findValvulaSistemaApertura(ValvulaSistemaAperturaFilter filtro) throws ValvulaSistemaAperturaException;
	public ValvulaSistemaAperturaDTO guardarValvulaSistemaApertura(ValvulaSistemaAperturaDTO valvulaSistemaAperturaDTO, UsuarioDTO usuario) throws ValvulaSistemaAperturaException;
	public ValvulaSistemaAperturaDTO actualizarValvulaSistemaApertura(ValvulaSistemaAperturaDTO valvulaSistemaAperturaDTO, UsuarioDTO usuario) throws ValvulaSistemaAperturaException;
}
