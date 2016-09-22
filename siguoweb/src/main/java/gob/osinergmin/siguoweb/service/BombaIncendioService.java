/**
* Resumen
* Objeto			: BombaIncendioService.java
* Descripción		: Objeto con las interfaces del service de BombaIncendioService.
* PR de Creación	: OSINE_SFS-598-RSIS-18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.service;

import java.util.List;
import java.util.Map;

import gob.osinergmin.mdicommon.domain.dto.BombaIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.BombaFilter;

import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.BombaIncendioException;

public interface BombaIncendioService {
	
	public Map<String, Object> guardarBomba( BombaIncendioDTO bomba, UsuarioDTO usuario) throws BombaIncendioException;
	
	public BombaIncendioDTO eliminarBomba( Long  idbomba, UsuarioDTO usuario) throws BombaIncendioException;
	
	public List<BombaIncendioDTO> listarBomba(BombaFilter bombaFilter) throws BombaIncendioException;

	public Map<String, Object> actualizarBomba(BombaIncendioDTO bomba, UsuarioDTO usuario) throws BombaIncendioException;
	
}
