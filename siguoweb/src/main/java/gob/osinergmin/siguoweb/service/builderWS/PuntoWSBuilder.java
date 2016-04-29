package gob.osinergmin.siguoweb.service.builderWS;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

import gob.osinergmin.mdicommon.domain.dto.PuntoDTO;
import gob.osinergmin.siguoweb.dto.PuntoViewDTO;

/**
 * Covertidor de PuntoDTO a PuntoViewDTO y viceversa
 * @author eortiz
 *
 */
public class PuntoWSBuilder {
	/**
	 * convierte de PuntoDTO a PuntoViewDTO
	 * @param puntoDto PuntoDTO a convertir
	 * @return PuntoViewDTO convertido
	 */
	public static PuntoViewDTO getPuntoBO(PuntoDTO puntoDto, Long idCoordenada){
		PuntoViewDTO puntoView = null;
		if(puntoDto!=null){
			puntoView = new PuntoViewDTO();			
			puntoView.setIdPunto(puntoDto.getIdPunto());
			puntoView.setCoordenadaX(puntoDto.getCoordenadaX());
			puntoView.setCoordenadaY(puntoDto.getCoordenadaY());
			puntoView.setEstado(puntoDto.getEstado());
			if(idCoordenada!=null)
				puntoView.setIdCoordenada(idCoordenada);
			else
				puntoView.setIdCoordenada(puntoDto.getIdCoordenada());
		}
		return puntoView;
	}
	
	/**
	 * Convierte lista de PuntoDTO a lista de PuntoViewDTO
	 * @param listaPuntoDto lista de PuntoDTO a convertir
	 * @return lista de PuntoViewDTO convertida
	 */
	public static List<PuntoViewDTO> getListaPuntoBO(List<PuntoDTO> listaPuntoDto, Long idCoordenada){
		List<PuntoViewDTO> listaPuntoview = null;
		if(!CollectionUtils.isEmpty(listaPuntoDto)){
			listaPuntoview = new ArrayList<PuntoViewDTO>();
			PuntoViewDTO puntoView = null;
			for(PuntoDTO puntoDto : listaPuntoDto){
				puntoView = getPuntoBO(puntoDto,idCoordenada);					
				listaPuntoview.add(puntoView);
			}
		}
		return listaPuntoview;
	}
	
	/**
	 * convierte de PuntoViewDTO a PuntoDTO
	 * @param puntoView PuntoViewDTO a convertir
	 * @return PuntoDTO convertido
	 */
	public static PuntoDTO getPuntoDTO(PuntoViewDTO puntoView){
		PuntoDTO puntoDto = null;
		if(puntoView!=null){
			puntoDto = new PuntoDTO();
			puntoDto.setIdPunto(puntoView.getIdPunto());
			puntoDto.setCoordenadaX(puntoView.getCoordenadaX());
			puntoDto.setCoordenadaY(puntoView.getCoordenadaY());
			puntoDto.setEstado(puntoView.getEstado());
			puntoDto.setIdCoordenada(puntoView.getIdCoordenada());
		}
		return puntoDto;
	}
	
	/**
	 * Convierte lista de PuntoViewDTO a lista de PuntoDTO
	 * @param listaPuntoView lista PuntoViewDTO a convertir
	 * @return lista PuntoDTO convertido
	 */
	public static List<PuntoDTO> getListaPuntoDTO(List<PuntoViewDTO> listaPuntoView){
		List<PuntoDTO>  listaPuntoDto = null;
		if(!CollectionUtils.isEmpty(listaPuntoView)){
			listaPuntoDto = new ArrayList<PuntoDTO>();
			for(PuntoViewDTO puntoView : listaPuntoView){
				listaPuntoDto.add(getPuntoDTO(puntoView));
			}
		}
		return listaPuntoDto;
	}
	
}
