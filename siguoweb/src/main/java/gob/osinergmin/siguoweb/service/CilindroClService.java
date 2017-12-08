package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.CilindroClDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import java.util.List;
import java.util.Map;

public interface CilindroClService {
    List<CilindroClDTO> getAll(Long idUnidadSupervisada);

    CilindroClDTO getById(CilindroClDTO cilindroClDto);

    Map<String, Object> create(CilindroClDTO cilindroClDto, UsuarioDTO usuarioDto);

    Map<String, Object> update(CilindroClDTO cilindroClDto, UsuarioDTO usuarioDto);

    Map<String, Object> delete(Long idCilindroCl, UsuarioDTO usuarioDto);
}
