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

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import gob.osinergmin.siguoweb.domain.PghDetalleIsla;
import gob.osinergmin.siguoweb.service.exception.DetalleIslaException;

import gob.osinergmin.mdicommon.domain.dto.DetalleIslaDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaFilter;

import java.util.List;
import java.util.Map;

public interface DetalleIslaService {
	
	public Map<String, Object> guardarDetalleIsla(DetalleIslaDTO detalle, UsuarioDTO usuario) throws DetalleIslaException;
	
	public List<DetalleIslaDTO> findDetalleIsla(DetalleIslaFilter detalleislaFilter) throws DetalleIslaException;
	
	public Map<String, Object> actualizarDetalleIsla(DetalleIslaDTO detalle, UsuarioDTO usuario) throws DetalleIslaException;
	
	public Long findCantidadMangueras_TipoDespachoActivos(PghDetalleIsla pghdetalle, String descripcion_tipodespacho, String aplicacion, String dominio) throws DetalleIslaException;
		
	public Long findCantidadTipoDespachoActivos(PghDetalleIsla pghdetalle, String descripcion_tipodespacho, String aplicacion, String dominio)throws DetalleIslaException;
	
	public DetalleIslaDTO eliminarDetalleIsla(Long idDetalleIsla, UsuarioDTO usuario) throws DetalleIslaException;
	
}