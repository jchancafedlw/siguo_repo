package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.TanqueGnlDTO;

import java.util.List;

public interface TanqueGnlService {
	
	List<TanqueGnlDTO> listarTanquesGnl(TanqueGnlDTO criteria);
	void guardarTanqueGnl(TanqueGnlDTO tanqueGnlDTO);
	void eliminarTanqueGnl(Long id, UsuarioDTO usuarioDto);
	TanqueGnlDTO obtenerTanqueGnlById(TanqueGnlDTO dto);
	Integer obtenerNuevoNumeroTanqueGnl(Long idUnidadSupervisada, String tipoTanque);
	List<Long> obtenerUnidadesSupervisadasTanquesGnl();
}
