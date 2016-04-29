package gob.osinergmin.siguoweb.service.builderWS;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;

/**
 * Convertidor de CoordenadaDTO a CoordenadaViewDTO
 * @author eortiz
 *
 */
public class CoordenadaWSBuilder {

	/**
	 * Convierte de CoordenadaDTO a CoordenadaViewDTO
	 * @param coordenadaDto
	 * @return
	 */
	public static CoordenadaViewDTO getCoordenadaBO(CoordenadaDTO coordenadaDto){
		CoordenadaViewDTO coordenadaView = null;
		if(coordenadaDto!=null){
			coordenadaView = new CoordenadaViewDTO();
			coordenadaView.setIdCoordenada(coordenadaDto.getIdCoordenada());
			coordenadaView.setBanda(coordenadaDto.getBanda());
			coordenadaView.setEstado(coordenadaDto.getEstado());
			coordenadaView.setTipoCoordenada(MaestroColumnaWSBuilder.getMaestroColumnaBO(coordenadaDto.getTipoCoordenada()));
			coordenadaView.setListaPuntos(PuntoWSBuilder.getListaPuntoBO(coordenadaDto.getListaPuntos(), coordenadaView.getIdCoordenada()));
			coordenadaView.setIdDireccionEmpSup(coordenadaDto.getIdDireccionEmpSup());
			coordenadaView.setIdDireccionRegion(coordenadaDto.getIdDireccionRegion());
			coordenadaView.setIdDireccionUniSup(coordenadaDto.getIdDireccionUniSup());			
		}
		return coordenadaView;
	}
	
	/**
	 * Convierte lista de CoordenadaDTO a lista de CoordenadaViewDTO
	 * @param listaCoordenadaDto lista de CoordenadaDTO  a convertir
	 * @return lista de CoordenadaViewDTO convertida
	 */
	public static List<CoordenadaViewDTO> getListCoordenadaBO(List<CoordenadaDTO> listaCoordenadaDto){
		List<CoordenadaViewDTO> listaCoordenadaView = null;
		if(!CollectionUtils.isEmpty(listaCoordenadaDto)){
			listaCoordenadaView = new ArrayList<CoordenadaViewDTO>();
			for(CoordenadaDTO coordenadaDto : listaCoordenadaDto){
				listaCoordenadaView.add(getCoordenadaBO(coordenadaDto));
			}
		}
		return listaCoordenadaView;
	}
	
	/**
	 * Convierte de CoordenadaViewDTO a CoordenadaDTO
	 * @param coordenadaView CoordenadaViewDTO a convertir
	 * @return CoordenadaDTO convertido
	 */
	public static CoordenadaDTO getCoordenadaDTO(CoordenadaViewDTO coordenadaView){
		CoordenadaDTO coordenadaDto = null;
		if(coordenadaView!=null){
			coordenadaDto = new CoordenadaDTO();
			coordenadaDto.setIdCoordenada(coordenadaView.getIdCoordenada());
			coordenadaDto.setBanda(coordenadaView.getBanda());
			coordenadaDto.setEstado(coordenadaView.getEstado());
			coordenadaDto.setTipoCoordenada(MaestroColumnaWSBuilder.getMaestroColumnaDTO(coordenadaView.getTipoCoordenada()));
			coordenadaDto.setListaPuntos(PuntoWSBuilder.getListaPuntoDTO(coordenadaView.getListaPuntos()));
			coordenadaDto.setIdDireccionEmpSup(coordenadaView.getIdDireccionEmpSup());
			coordenadaDto.setIdDireccionRegion(coordenadaView.getIdDireccionRegion());
			coordenadaDto.setIdDireccionUniSup(coordenadaView.getIdDireccionUniSup());
		}
		return coordenadaDto;
	}
	
	/**
	 * Convierte lista de CoordenadaViewDTO a lista de CoordenadaDTO
	 * @param listaCoordenadaView lista de CoordenadaViewDTO a convertir
	 * @return lista de CoordenadaDTO convertida
	 */
	public static List<CoordenadaDTO> getListaCoordenadaDTO(List<CoordenadaViewDTO> listaCoordenadaView){
		List<CoordenadaDTO> listaCoordenadaDto = null;
		if(!CollectionUtils.isEmpty(listaCoordenadaView)){
			listaCoordenadaDto = new ArrayList<CoordenadaDTO>();
			for(CoordenadaViewDTO coordenadaView : listaCoordenadaView){
				listaCoordenadaDto.add(getCoordenadaDTO(coordenadaView));
			}
		}
		return listaCoordenadaDto;		
	}
}
