package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpPlantaEnvasadoraDTO;

import java.util.List;

public interface TanqueGlpPlantaEnvasadoraService {
	
	List<TanqueGlpPlantaEnvasadoraDTO> listarTanques(TanqueGlpPlantaEnvasadoraDTO criteria);
	void guardarTanque(TanqueGlpPlantaEnvasadoraDTO tanqueDTO);
	void eliminarTanque(Long id, UsuarioDTO usuarioDto);
	TanqueGlpPlantaEnvasadoraDTO obtenerTanqueById(TanqueGlpPlantaEnvasadoraDTO dto);
	Integer obtenerNuevoNumeroTanque(Long idUnidadSupervisada);
	
	void guardarEquipamiento(TanqueEquipamientoDTO equipamientoDTO);
	void eliminarEquipamiento(Long id, UsuarioDTO usuarioDto);
	TanqueEquipamientoDTO obtenerTanqueEquipamientoById(Long idTanqueEquipamiento);
	List<TanqueAccesorioDTO> listarAccesoriosByTanque(Long idTanqueGlp);
	Integer obtenerNumeroEquipamientoByTanqueGlpPlantaEnv(Long idTanqueGlp, Long idEquipamiento);
	DocumentoAdjuntoDTO obtenerDocumentoAdjuntoById(Long idDocumentoAdjunto);
}
