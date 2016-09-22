/**
* Resumen                        
* Objeto                 : AlmacenamientoAguaService.java
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de AlmacenamientoAgua.
* Fecha de Creación      : 15/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Víctor Rojas
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
package gob.osinergmin.siguoweb.service;

import java.util.List;
import java.util.Map;

import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoAguaDTO;
import gob.osinergmin.mdicommon.domain.dto.BombaIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.AlmacenamientoAguaFilter;
import gob.osinergmin.siguoweb.service.exception.AlmacenamientoAguaException;

public interface AlmacenamientoAguaService {
	public Map<String, Object> guardarAlmacenamientoAgua(AlmacenamientoAguaDTO almacenamientoAguaDTO, UsuarioDTO usuarioDTO) throws AlmacenamientoAguaException;
	public List<AlmacenamientoAguaDTO> listarAlmacenamientoAgua(AlmacenamientoAguaFilter almacenamientoFilter ) throws AlmacenamientoAguaException;
	public Map<String, Object> actualizarAlmacenamiento(AlmacenamientoAguaDTO almacenamientoAguaDTO, UsuarioDTO usuarioDTO) throws AlmacenamientoAguaException;
	public AlmacenamientoAguaDTO eliminarAlmacenamientoAgua(Long idAlmacenamientoAguaDTO, UsuarioDTO usuarioDTO) throws AlmacenamientoAguaException;
}
