/*
* Resumen		
* Objeto			: DireccionUnidadSupervisadaService.java
* Descripción		: clase service DireccionUnidadSupervisada
* Fecha de Creación	: 16/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS9
* Autor				: kperezm
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/
package gob.osinergmin.siguoweb.service;
import java.util.List;
import gob.osinergmin.mdicommon.domain.dto.DireccionUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.DireccionUnidadSupervisadaFilter;
import gob.osinergmin.siguoweb.service.exception.DireccionUnidadSupervisadaException;

public interface DireccionUnidadSupervisadaService {
	public List<DireccionUnidadSupervisadaDTO> findDireccionUnidadSupervisada(DireccionUnidadSupervisadaFilter filtro) throws DireccionUnidadSupervisadaException;
	public DireccionUnidadSupervisadaDTO guardarDireccionUnidadSupervisada(DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO, UsuarioDTO usuarioDTO) throws DireccionUnidadSupervisadaException;
	public DireccionUnidadSupervisadaDTO actualizarDireccionUnidadSupervisada(DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO, UsuarioDTO usuarioDTO) throws DireccionUnidadSupervisadaException;
	public Boolean eliminarDireccionUnidadSupervisada(Long idDirccionUnidadSuprvisada, UsuarioDTO usuario) throws DireccionUnidadSupervisadaException;
	public DireccionUnidadSupervisadaDTO actualizarDireccionUnidadSupervisadaAll(String accion, DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO, UsuarioDTO usuarioDTO) throws DireccionUnidadSupervisadaException;
	public Boolean eliminarDireccionUnidadSupervisadaAll(Long idDirccionUnidadSuprvisada, UsuarioDTO usuario) throws DireccionUnidadSupervisadaException;
}
