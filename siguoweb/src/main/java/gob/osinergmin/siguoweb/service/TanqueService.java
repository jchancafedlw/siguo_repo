/**
* Resumen
* Objeto			: TanqueService.java
* Descripción		: Objeto con las interfaces del service de Tanques y sus Certificados.
* PR de Creación	: OSINE_SFS-598-RSIS-18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.CertificadoTanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.ui.CertificadoTanqueFilter;
import gob.osinergmin.mdicommon.domain.ui.TanqueFilter;
import gob.osinergmin.siguoweb.service.exception.TanqueException;

import java.util.List;
import java.util.Map;

public interface TanqueService {
	
	// Tanques
	public List<TanqueDTO> listarTanques(TanqueFilter tanque) throws TanqueException;

    public Map<String, Object> guardarTanque(TanqueDTO tanque, UsuarioDTO usuario);
    
    public Map<String, Object> actualizarTanque(TanqueDTO tanque, UsuarioDTO usuario);
    
    public TanqueDTO eliminarTanque(Long tanque, String estado, UsuarioDTO usuario, boolean eliminarCertificado);
    
    // Certificados Conformidad e Inspección.
    public List<CertificadoTanqueDTO> listarCertificadosTanque(CertificadoTanqueFilter certificadoTtanque);
    
    public Map<String, Object> guardarCertificado(CertificadoTanqueDTO tanque, UsuarioDTO usuario, String tipoCertificado);
    
    public Map<String, Object> actualizarCertificado(CertificadoTanqueDTO tanque, UsuarioDTO usuario, String tipoCertificado);
    
    public CertificadoTanqueDTO eliminarCertificado(Long tanque, String estado, UsuarioDTO usuario);
	
}
