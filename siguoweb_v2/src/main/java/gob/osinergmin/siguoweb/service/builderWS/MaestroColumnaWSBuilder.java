package gob.osinergmin.siguoweb.service.builderWS;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;

/**
 * Convierte de MaestroColumnaDTO a MaestroColumnaViewDTO y viceversa
 * @author eortiz
 *
 */
public class MaestroColumnaWSBuilder {

	/**
	 * Convierte MaestroColumnaDTO a  MaestroColumnaViewDTO
	 * @param maestroColumnaDto MaestroColumnaDTO a convertir
	 * @return MaestroColumnaViewDTO convertido
	 */
	public static MaestroColumnaViewDTO getMaestroColumnaBO(MaestroColumnaDTO maestroColumnaDto){
		MaestroColumnaViewDTO maestroColumna = null;
		if(maestroColumnaDto!=null){
			maestroColumna = new MaestroColumnaViewDTO();
			maestroColumna.setIdMaestroColumna(maestroColumnaDto.getIdMaestroColumna());
			maestroColumna.setActivo(maestroColumnaDto.getEstado());
			maestroColumna.setAplicacion(maestroColumnaDto.getAplicacion());
			maestroColumna.setCodigo(maestroColumnaDto.getCodigo());
			maestroColumna.setDescripcion(maestroColumnaDto.getDescripcion());
			maestroColumna.setDominio(maestroColumnaDto.getDominio());
		}		
		return maestroColumna;
	}
	
	/**
	 * convierte lista de MaestroColumnaDTO a lista de MaestroColumnaViewDTO
	 * @param listaMaestroColumnaWS lista de MaestroColumnaDTO a convertir
	 * @return lista MaestroColumnaViewDTO convertida
	 */
	public static List<MaestroColumnaViewDTO> getListMaestroColumnaBO(List<MaestroColumnaDTO> listaMaestroColumnaWS){
		List<MaestroColumnaViewDTO> listaMaestroColumnaBO = null;
		if(!CollectionUtils.isEmpty(listaMaestroColumnaWS)){
			listaMaestroColumnaBO = new ArrayList<MaestroColumnaViewDTO>();
			for (MaestroColumnaDTO maestroColumnaWSDTO : listaMaestroColumnaWS) {
				MaestroColumnaViewDTO maestroColumna = getMaestroColumnaBO(maestroColumnaWSDTO);
				listaMaestroColumnaBO.add(maestroColumna);
			}
		}					
		return listaMaestroColumnaBO;
	}
	
	/**
	 * Convierte de MaestroColumnaViewDTO a MaestroColumnaDTO
	 * @param maestroColumnaView MaestroColumnaViewDTO a convertir
	 * @return MaestroColumnaDTO convertido
	 */
	public static MaestroColumnaDTO getMaestroColumnaDTO(MaestroColumnaViewDTO maestroColumnaView){
		MaestroColumnaDTO maestroColumnaDto = null;
		if(maestroColumnaView!=null){
			maestroColumnaDto = new MaestroColumnaDTO();
			maestroColumnaDto.setIdMaestroColumna(maestroColumnaView.getIdMaestroColumna());
			maestroColumnaDto.setEstado(maestroColumnaView.getActivo());
			maestroColumnaDto.setAplicacion(maestroColumnaView.getAplicacion());
			maestroColumnaDto.setCodigo(maestroColumnaView.getCodigo());
			maestroColumnaDto.setDescripcion(maestroColumnaView.getDescripcion());
			maestroColumnaDto.setDominio(maestroColumnaView.getDominio());			
		}		
		return maestroColumnaDto;
	}	
	
	
}
