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

import gob.osinergmin.mdicommon.domain.dto.DetalleIslaProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.IslaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import gob.osinergmin.siguoweb.domain.PghDetalleIsla;
import gob.osinergmin.siguoweb.service.exception.DetalleIslaException;
import gob.osinergmin.siguoweb.service.exception.DetalleIslaProductoException;
import gob.osinergmin.siguoweb.service.exception.IslaException;

import gob.osinergmin.mdicommon.domain.dto.DetalleIslaDTO;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaFilter;
import gob.osinergmin.mdicommon.domain.ui.DetalleIslaProductoFilter;

import java.util.List;
//import java.util.Map;
import java.util.Map;

public interface DetalleIslaProductoService {
	
	public List<DetalleIslaProductoDTO> findDetalleIslaProducto(DetalleIslaProductoFilter detalleislaproductoFilter) throws DetalleIslaProductoException;
	public Map<String,Object> guardarDetalleIslaProducto(DetalleIslaProductoDTO detalleIslaProductoDTO, UsuarioDTO usuarioDTO) throws DetalleIslaProductoException;
	public DetalleIslaProductoDTO eliminarProducto(Long idProducto, UsuarioDTO usuario) throws DetalleIslaProductoException;

	
}
