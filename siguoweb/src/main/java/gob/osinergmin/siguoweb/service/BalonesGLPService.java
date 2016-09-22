package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.BalonesGLPDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.TanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;

import java.util.List;
import java.util.Map;



public interface BalonesGLPService {
	List<ProductoDTO> getTipoCilindro();
	public Map<String, Object> guardarBalonGLP(BalonesGLPDTO balonGLPDTO, UsuarioDTO usuario);
	List<BalonesGLPDTO> listar(Long idUnidadSupervisada);
	public Map<String, Object> actualizarBalonGLP(BalonesGLPDTO balonGLPDTO, UsuarioDTO usuario);
	public Map<String, Object> eliminarBalonGLP(Long idBalon, UsuarioDTO usuario);
	
}
