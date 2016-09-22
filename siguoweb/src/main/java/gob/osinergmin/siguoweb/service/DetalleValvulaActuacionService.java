/**
* Resumen                        
* Objeto              : DetalleValvulaActuacionService.java
* Descripción         : Clase Service de la entidad DetalleValvulaActuacion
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
import gob.osinergmin.mdicommon.domain.dto.DetalleValvulaActuacionDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleValvulaActuacionFilter;
import gob.osinergmin.siguoweb.service.exception.DetalleValvulaActuacionException;

public interface DetalleValvulaActuacionService { 
	public DetalleValvulaActuacionDTO guardarDetalleValvulaActuacion(DetalleValvulaActuacionDTO detalleValvulaActuacionDTO, UsuarioDTO usuarioDTO) throws DetalleValvulaActuacionException;
	public List<DetalleValvulaActuacionDTO> findDetalleValvulaActuacion(DetalleValvulaActuacionFilter filtro) throws DetalleValvulaActuacionException;
	public Boolean eliminarDetalleValvulaActuacion(Long idDetalleValvulaActuacion, UsuarioDTO usuario) throws DetalleValvulaActuacionException;
	public List<DetalleValvulaActuacionDTO> findTanqueDetalleValvulaActuacion(DetalleValvulaActuacionFilter filtro) throws DetalleValvulaActuacionException;
	public DetalleValvulaActuacionDTO actualizarDetalleValvulaActuacion(DetalleValvulaActuacionDTO detalle, UsuarioDTO usuario) throws DetalleValvulaActuacionException;
}
