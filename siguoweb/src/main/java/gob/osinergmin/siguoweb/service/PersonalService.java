/**
* Resumen		
* Objeto			: PersonalServiceNeg.java
* Descripción		: Clase Service PersonalServiceNeg
* Fecha de Creación	: 25/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 02
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.service;
import gob.osinergmin.mdicommon.domain.ui.PersonalFilter;
import gob.osinergmin.siguoweb.service.exception.PersonalException;
import gob.osinergmin.mdicommon.domain.dto.PersonalDTO;
import java.util.List;

public interface PersonalService {
    public List<PersonalDTO> findPersonal(PersonalFilter filtro) throws PersonalException;
}
