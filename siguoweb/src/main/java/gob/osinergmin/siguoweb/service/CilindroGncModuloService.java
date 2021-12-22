package gob.osinergmin.siguoweb.service;


import gob.osinergmin.mdicommon.domain.dto.CilindroGncModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import java.util.List;
import java.util.Map;

public interface CilindroGncModuloService {
    List<CilindroGncModuloDTO> getAll(Long idUnidadSupervisada);
    CilindroGncModuloDTO getById(Long idModulo);
    Map<String, Object> create(CilindroGncModuloDTO cilindroGncModuloDto, UsuarioDTO usuarioDto);
    Map<String, Object> delete(Long idModulo, UsuarioDTO usuarioDto);
}
