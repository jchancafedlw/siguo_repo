/**
* Resumen
* Objeto			: EmpresaBanderaService.java
* Descripción		: Objeto con las interfaces del service de EmpresaBanderaService.
* PR de Creación	: OSINE_SFS-598 - RSIS 07.
* Autor				: mdiosesf.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.service;
import java.util.List;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.EmpresaBanderaFilter;
import gob.osinergmin.siguoweb.dto.EmpresaBanderaDTO;
import gob.osinergmin.siguoweb.service.exception.EmpresaBanderaException;

public interface EmpresaBanderaService {	
	public EmpresaBanderaDTO guardarEmpresaBandera(EmpresaBanderaDTO empresa, UsuarioDTO usuarioDTO) throws EmpresaBanderaException;
	public EmpresaBanderaDTO actualizarEmpresaBandera(EmpresaBanderaDTO empresa, UsuarioDTO usuario) throws EmpresaBanderaException;
	public List<EmpresaBanderaDTO> findEmpresaBandera(EmpresaBanderaFilter empresaFilter) throws EmpresaBanderaException;
}
