package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.CilindroGncDTO;

import java.math.BigInteger;
import java.util.List;

public interface CilindroGncService {
    List<CilindroGncDTO> getAll(Long idUnidadSupervisada);
    CilindroGncDTO getById(CilindroGncDTO cilindroGncDto);
    void create(CilindroGncDTO cilindroGncDto, UsuarioDTO usuarioDto);
    void update(CilindroGncDTO cilindroGncDto, UsuarioDTO usuarioDto);
    void delete(Long idCilindroGnc, UsuarioDTO usuarioDto);
    BigInteger obtenerNuevoNumeroCilindro(Long idUnidadSupervisada);
    List<Long> obtenerUnidadesSupervisadasCilindrosGnc();
}
