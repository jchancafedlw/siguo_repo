package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.CilindroGnvDTO;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;

public interface CilindroGnvService {
    List<CilindroGnvDTO> getAll(Long idUnidadSupervisada);
    CilindroGnvDTO getById(CilindroGnvDTO cilindroGnvDto);
    Map<String, Object> create(CilindroGnvDTO cilindroGnvDto, UsuarioDTO usuarioDto);
    Map<String, Object> update(CilindroGnvDTO cilindroGnvDto, UsuarioDTO usuarioDto);
    Map<String, Object> delete(Long idCilindroGnv, UsuarioDTO usuarioDto);
    BigInteger obtenerNuevoNumero(Long idUnidadSupervisada);
    List<Long> obtenerUnidadesSupervisadasCilindrosGnv();
}
