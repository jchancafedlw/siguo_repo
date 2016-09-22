/**
* Resumen                        
* Objeto              : ValvulaActuacionService.java
* Descripción         : Clase Service de la entidad ValvulaActuacionService
* Fecha de Creación   : 22/07/2016
* PR de Creación      : RSIS26
* Autor               : Kevin Pérez Marcelo
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                   Fecha           Nombre                            Descripción
* ---------------------------------------------------------------------------------------------------
* RSIS26            	   25/07/2016      Kevin Pérez Marcelo              
*
*/
package gob.osinergmin.siguoweb.service;
import java.util.List;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.ui.ValvulaActuacionFilter;
import gob.osinergmin.siguoweb.service.exception.ValvulaActuacionException;

public interface ValvulaActuacionService {
	public List<ValvulaActuacionDTO> findValvulaActuacion(ValvulaActuacionFilter filtro) throws ValvulaActuacionException;
	public ValvulaActuacionDTO guardarValvulaActuacion(ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO usuario) throws ValvulaActuacionException;
	public ValvulaActuacionDTO guardarValvulaActuacionSistemaApertura(ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO UsuarioDTO) throws ValvulaActuacionException;
	public Boolean eliminarValvulaActuacion(Long idValvula, UsuarioDTO usuario) throws ValvulaActuacionException;
	public ValvulaActuacionDTO actualizarValvulaActuacion(ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO usuario) throws ValvulaActuacionException;
	public ValvulaActuacionDTO actualizarValvulaActuacionSistemaApertura(ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO usuario) throws ValvulaActuacionException;
	public ValvulaActuacionDTO actualizarCabeceraDetalleValvulaActuacion(String accion, ValvulaActuacionDTO valvulaActuacionDTO, UsuarioDTO usuarioDTO) throws ValvulaActuacionException;
}
