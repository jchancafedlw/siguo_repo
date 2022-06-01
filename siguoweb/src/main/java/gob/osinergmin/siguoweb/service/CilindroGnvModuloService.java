package gob.osinergmin.siguoweb.service;


import gob.osinergmin.mdicommon.domain.dto.CilindroGnvModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;

public interface CilindroGnvModuloService {
    List<CilindroGnvModuloDTO> getAll(Long idUnidadSupervisada);
    CilindroGnvModuloDTO getById(Long idModulo);
    Map<String, Object> create(CilindroGnvModuloDTO cilindroGnvModuloDto, UsuarioDTO usuarioDto);
    Map<String, Object> delete(Long idModulo, UsuarioDTO usuarioDto);
    BigInteger obtenerNuevoNumero(Long idUnidadSupervisada);
}
