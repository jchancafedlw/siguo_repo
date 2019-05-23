package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.GrupoCilindroClDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import java.util.List;
import java.util.Map;

public interface GrupoCilindroClService {

	public List<GrupoCilindroClDTO> getAll(Long idUnidadSupervisada);
	public GrupoCilindroClDTO getById(GrupoCilindroClDTO grupoCilindroClDto);
	public Map<String, Object> create(GrupoCilindroClDTO grupoCilindroClDTO, UsuarioDTO usuarioDto);
	public Map<String, Object> update(GrupoCilindroClDTO grupoCilindroClDto, UsuarioDTO usuarioDto);
	public Map<String, Object> delete(Long idCilindroCl, UsuarioDTO usuarioDto);

}
