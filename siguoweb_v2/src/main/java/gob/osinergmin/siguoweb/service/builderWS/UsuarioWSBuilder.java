package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;

/**
 * Convertidor de UsuarioDTO a UsuarioViewDTO y viceversa
 * @author eortiz
 *
 */
public class UsuarioWSBuilder {
	/**
	 * Convierte UsuarioDTO en UsuarioViewDTO 
	 * @param usuarioDto UsuarioDTO a convertir
	 * @return UsuarioViewDTO convertido
	 */
	public static UsuarioViewDTO getUsuarioBO(UsuarioDTO usuarioDto){
		UsuarioViewDTO usuarioView = null;
		if(usuarioDto!=null){
			usuarioView = new UsuarioViewDTO();
			usuarioView.setCodigo(usuarioDto.getCodigo());
			usuarioView.setTerminal(usuarioDto.getTerminal());
		}
		return usuarioView;
	}
	
	/**
	 * Convierte de  UsuarioViewDTO a  UsuarioDTO
	 * @param usuarioView UsuarioViewDTO a covnertir
	 * @return UsuarioDTO convertido
	 */
	public static UsuarioDTO getUsuarioDTO(UsuarioViewDTO usuarioView){
		UsuarioDTO usuarioDto = null;
		if(usuarioView!=null){
			usuarioDto = new UsuarioDTO();
			usuarioDto.setCodigo(usuarioView.getCodigo());
			usuarioDto.setTerminal(usuarioView.getTerminal());
		}
		return usuarioDto;
	}
}
