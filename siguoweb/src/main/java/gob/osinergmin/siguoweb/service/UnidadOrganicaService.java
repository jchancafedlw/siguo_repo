/**
* Resumen		
* Objeto			: UnidadOrganicaService.java
* Descripción		: Clase Service UnidadOrganicaService
* Fecha de Creación	: 26/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 02
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service;
import gob.osinergmin.mdicommon.domain.dto.UnidadOrganicaDTO;
import gob.osinergmin.mdicommon.domain.ui.UnidadOrganicaFilter;
import gob.osinergmin.siguoweb.service.exception.UnidadOrganicaException;
import java.util.List;

public interface UnidadOrganicaService {
    public List<UnidadOrganicaDTO> obtenerListadoUnidadOrganica(UnidadOrganicaFilter filtro) throws UnidadOrganicaException;
    public Long obtenerIdUnidadOrganicaByIdEntidad(Long idEntidad) throws UnidadOrganicaException;
    public List<UnidadOrganicaDTO> findUnidadOrganica(UnidadOrganicaFilter filtro) throws UnidadOrganicaException;
}
