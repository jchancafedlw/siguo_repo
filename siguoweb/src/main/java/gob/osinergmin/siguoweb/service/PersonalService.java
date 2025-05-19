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
import gob.osinergmin.siguoweb.dto.ModuloSeccionDTO;
import gob.osinergmin.siguoweb.dto.PersonalModuloSeccionDTO;
import gob.osinergmin.siguoweb.service.exception.PersonalException;
import gob.osinergmin.mdicommon.domain.dto.PersonalDTO;
import gob.osinergmin.mdicommon.domain.dto.RolDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import java.util.List;

public interface PersonalService {
    public List<PersonalDTO> findPersonal(PersonalFilter filtro) throws PersonalException;

	public List<PersonalDTO> findPersonalList() throws PersonalException;
	public List<RolDTO> findRolesList() throws PersonalException;

	public List<ModuloSeccionDTO> findRolPermisosList() throws PersonalException;

	public PersonalDTO actualizarRol(Long idPersonal, Long idRol, UsuarioDTO usuarioDTO);

	public List<PersonalModuloSeccionDTO> findPersonalModulo(Long idPersonal, Long idRol);

	public List<PersonalModuloSeccionDTO> findPersonalModuloAll();

	public List<PersonalModuloSeccionDTO> findPersonalModuloTrue(PersonalModuloSeccionDTO personalModuloSeccionDTO);

	public PersonalModuloSeccionDTO create(PersonalModuloSeccionDTO personalModuloSeccionDTO,UsuarioDTO usuarioDTO);

	public PersonalModuloSeccionDTO update(PersonalModuloSeccionDTO personalModuloSeccionDTO,UsuarioDTO usuarioDTO);

}
