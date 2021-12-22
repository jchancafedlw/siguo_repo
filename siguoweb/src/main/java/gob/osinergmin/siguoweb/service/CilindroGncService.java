package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.CilindroGncDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import java.util.List;
import java.util.Map;

public interface CilindroGncService {
    List<CilindroGncDTO> getAll(Long idUnidadSupervisada);
    CilindroGncDTO getById(CilindroGncDTO cilindroGncDto);
    Map<String, Object> create(CilindroGncDTO cilindroGncDto, UsuarioDTO usuarioDto);
    Map<String, Object> update(CilindroGncDTO cilindroGncDto, UsuarioDTO usuarioDto);
    Map<String, Object> delete(Long idCilindroGnc, UsuarioDTO usuarioDto);
}
