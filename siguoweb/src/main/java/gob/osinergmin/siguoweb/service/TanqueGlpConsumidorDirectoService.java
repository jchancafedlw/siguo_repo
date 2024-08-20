package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpConsumidorDirectoDTO;

import java.util.List;

public interface TanqueGlpConsumidorDirectoService {
	
	List<TanqueGlpConsumidorDirectoDTO> listarTanques(TanqueGlpConsumidorDirectoDTO criteria);
	void guardarTanque(TanqueGlpConsumidorDirectoDTO tanqueDTO);
	void eliminarTanque(Long id, UsuarioDTO usuarioDto);
	TanqueGlpConsumidorDirectoDTO obtenerTanqueById(TanqueGlpConsumidorDirectoDTO dto);
	Integer obtenerNuevoNumeroTanque(Long idUnidadSupervisada);
	
	void guardarEquipamiento(TanqueEquipamientoDTO equipamientoDTO);
	void eliminarEquipamiento(Long id, UsuarioDTO usuarioDto);
	TanqueEquipamientoDTO obtenerTanqueEquipamientoById(Long idTanqueEquipamiento);
	List<TanqueAccesorioDTO> listarAccesoriosByTanque(Long idTanqueGlp);
	Integer obtenerNumeroEquipamientoByTanqueGlpConsumidorDir(Long idTanqueGlp, Long idEquipamiento);
	DocumentoAdjuntoDTO obtenerDocumentoAdjuntoById(Long idDocumentoAdjunto);
}
