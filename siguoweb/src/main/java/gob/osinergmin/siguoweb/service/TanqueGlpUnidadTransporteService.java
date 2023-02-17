package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpUnidadTransporteDTO;

import java.util.List;

public interface TanqueGlpUnidadTransporteService {
	
	List<TanqueGlpUnidadTransporteDTO> listarTanques(TanqueGlpUnidadTransporteDTO criteria);
	void guardarTanque(TanqueGlpUnidadTransporteDTO tanqueDTO);
	void eliminarTanque(Long id, UsuarioDTO usuarioDto);
	TanqueGlpUnidadTransporteDTO obtenerTanqueById(TanqueGlpUnidadTransporteDTO dto);
	Integer obtenerNuevoNumeroTanque(Long idUnidadSupervisada);
	
	void guardarEquipamiento(TanqueEquipamientoDTO equipamientoDTO);
	void eliminarEquipamiento(Long id, UsuarioDTO usuarioDto);
	TanqueEquipamientoDTO obtenerTanqueEquipamientoById(Long idTanqueEquipamiento);
	List<TanqueAccesorioDTO> listarAccesoriosByTanque(Long idTanqueGlp);
	Integer obtenerNumeroEquipamientoByTanqueGlpUnidadTran(Long idTanqueGlp, Long idEquipamiento);
	DocumentoAdjuntoDTO obtenerDocumentoAdjuntoById(Long idDocumentoAdjunto);
}
