package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.TanqueGlpDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;

import java.util.List;
import java.util.Map;

/**
 * Clase de servicio local para almacenamiento
 * @author BitMinds Consultors SAC
 *
 */

public interface TanqueGlpService {
	
	public List<TanqueGlpDTO> listarTanquesGlp(TanqueGlpDTO tanqueGlpDTO);
	
	public TanqueGlpDTO getTanqueGlpById(TanqueGlpDTO tanqueGlpDto);
	
	public Map<String, Object> guardarTanqueGlp(TanqueGlpDTO tanqueGlpDTO, UsuarioDTO usuarioDTO);
	
	public Map<String, Object> updateTanqueGlp(TanqueGlpDTO tanqueGlpDto, UsuarioDTO usuarioDto);
	
	public TanqueGlpDTO deleteTanqueGlp(Long idTanqueGlp, String estado, UsuarioDTO usuarioDto);

	public List<GenericBeanDTO> getListadoEmpresasAcreditadosPorInacal(Long idMaestroColumnaPruebaTanqueGlp);
	
}
