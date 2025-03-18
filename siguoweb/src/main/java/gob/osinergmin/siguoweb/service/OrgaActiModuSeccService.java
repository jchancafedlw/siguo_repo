/**
* Resumen		
* Objeto			: OrgaActiModuSeccService.java
* Descripción		: Clase Service OrgaActiModuSeccService
* Fecha de Creación	: 25/07/2016
* PR de Creación	: 
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service;
import gob.osinergmin.mdicommon.domain.ui.OrgaActiModuSeccFilter;
import gob.osinergmin.siguoweb.dto.BusquedaUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.SeccionDTO;
import gob.osinergmin.siguoweb.service.exception.OrgaActiModuSeccException;
import java.util.List;

public interface OrgaActiModuSeccService {
	public List<OrgaActiModuSeccDTO> listarModulosSeccion(OrgaActiModuSeccFilter filtro) throws OrgaActiModuSeccException;
	public List<OrgaActiModuSeccDTO> findOrgaActiModuSecc(OrgaActiModuSeccFilter filtro) throws OrgaActiModuSeccException;
	// REQF-007 - BITMINDS - Inicio
	List<OrgaActiModuSeccDTO> getByIdSeccion(SeccionDTO seccionDto);
	// REQF-007 - BITMINDS - Fin
	public List<BusquedaUnidadSupervisadaViewDTO> getByIdCodigoOsi(Long idUnidadSupervisada, Long cod);
}
