package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.CilindroGncModuloDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import java.math.BigInteger;
import java.util.List;

public interface CilindroGncModuloService {
    List<CilindroGncModuloDTO> getAll(Long idUnidadSupervisada);
    CilindroGncModuloDTO getById(Long idModulo);
    void create(CilindroGncModuloDTO cilindroGncModuloDto, UsuarioDTO usuarioDto);
    void delete(Long idModulo, UsuarioDTO usuarioDto);
    BigInteger obtenerNuevoNumero(Long idUnidadSupervisada);
    boolean existeModuloVacio(Long idUnidadSupervisada);
}
