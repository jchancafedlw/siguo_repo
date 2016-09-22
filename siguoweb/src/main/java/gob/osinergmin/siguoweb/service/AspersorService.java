/**
* Resumen                        
* Objeto              : AspersorService.java
* Descripción         : Clase Service de la entidad AspersorService
* Fecha de Creación   : 21/08/2016
* PR de Creación      : RSIS 27
* Autor               : mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                   Fecha           Nombre                            Descripción
* ---------------------------------------------------------------------------------------------------      
*
*/
package gob.osinergmin.siguoweb.service;
import java.util.List;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.dto.AspersorDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.ui.AspersorFilter;
import gob.osinergmin.siguoweb.service.exception.AspersorException;
import gob.osinergmin.siguoweb.service.exception.MaestroColumnaException;
import gob.osinergmin.siguoweb.service.exception.TanqueException;

public interface AspersorService {
	public List<AspersorDTO> findAspersor(AspersorFilter filtro) throws AspersorException;
	public AspersorDTO guardarAspersor(AspersorDTO AspersorDTO, UsuarioDTO usuario) throws AspersorException;
	public Boolean eliminarAspersor(Long idAspersor, UsuarioDTO usuario) throws AspersorException;
	public AspersorDTO actualizarAspersor(AspersorDTO AspersorDTO, UsuarioDTO usuario) throws AspersorException;
	public List<AspersorDTO> findTanqueAspersor(AspersorFilter filtro) throws AspersorException;

	public List<MaestroColumnaDTO> getTipoUbicacionDisponibles(Long idUnidadSupervisada) throws MaestroColumnaException, AspersorException;
	public List<AspersorDTO> getListaTipoTanqueDisponible(AspersorFilter aspersorFilter) throws AspersorException, TanqueException;
	boolean estaEnListaTipoTanque(AspersorFilter filtro) throws AspersorException;
	public List<AspersorDTO> findAspersorActivos(AspersorFilter filtro) throws AspersorException;
	boolean estaEnListaUbicacionAlmacenada(AspersorFilter filtro) throws AspersorException;
}
