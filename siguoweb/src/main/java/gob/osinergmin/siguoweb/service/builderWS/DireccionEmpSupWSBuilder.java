package gob.osinergmin.siguoweb.service.builderWS;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

import gob.osinergmin.mdicommon.domain.dto.DireccionEmpSupDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.util_old.Constantes;

/**
 * Convertidor de DireccionEmpSupDTO a DireccionEmpSupViewDTO y viceversa
 * @author Erick Ortiz
 *
 */
public class DireccionEmpSupWSBuilder {

	/**
	 * Convierte DireccionEmpSupDTO a DireccionEmpSupViewDTO
	 * @param direccionDTO DireccionEmpSupDTO a convertir
	 * @return DireccionEmpSupViewDTO convertido
	 */
	public static DireccionEmpSupViewDTO getDireccionEmpSupBO(DireccionEmpSupDTO direccionDTO){
		DireccionEmpSupViewDTO direccionView = null;
		if(direccionDTO!=null){
			direccionView = new DireccionEmpSupViewDTO();
			direccionView.setIdDireccion(direccionDTO.getIdDireccionEmpresaSup());
			direccionView.setNumeroVia(direccionDTO.getNumeroVia());
			direccionView.setNumeroDepartamento(direccionDTO.getNumeroDepartamento());
			direccionView.setManzana(direccionDTO.getManzana());
			direccionView.setLote(direccionDTO.getLote());
			direccionView.setKilometro(direccionDTO.getKilometro());
			direccionView.setInterior(direccionDTO.getInterior());
			direccionView.setEtapa(direccionDTO.getEtapa());
			direccionView.setReferencia(direccionDTO.getReferencia());
			direccionView.setUrbanizacion(direccionDTO.getUrbanizacion());
			direccionView.setBlockChalet(direccionDTO.getBlockChalet());
			direccionView.setDireccionCompleta(direccionDTO.getDireccionCompleta());
			direccionView.setDescripcionVia(direccionDTO.getDescripcionVia());
			direccionView.setEstado(direccionDTO.getEstado());
			direccionView.setIdEmpresaSupervisada(direccionDTO.getIdEmpresaSupervisada());
			direccionView.setTipoDireccion(MaestroColumnaWSBuilder.getMaestroColumnaBO(direccionDTO.getTipoDireccion()));
			direccionView.setTipoVia(MaestroColumnaWSBuilder.getMaestroColumnaBO(direccionDTO.getTipoVia()));
			direccionView.setDepartamento(UbigeoWSBuilder.getUbigeoBO(direccionDTO.getDepartamento()));
			direccionView.setProvincia(UbigeoWSBuilder.getUbigeoBO(direccionDTO.getProvincia()));
			direccionView.setDistrito(UbigeoWSBuilder.getUbigeoBO(direccionDTO.getDistrito()));
			direccionView.setListaCoordenadas(CoordenadaWSBuilder.getListCoordenadaBO(direccionDTO.getListaCoordenadas()));
			
			direccionView.setFechaCreacion(direccionDTO.getFechaCreacion());
			direccionView.setUsuarioCreacion(direccionDTO.getUsuarioCreacion());
		}
		return direccionView;
	}
	
	/**
	 * Convierte lista de DireccionEmpSupDTO a lista de DireccionEmpSupViewDTO
	 * @param listaDireccionDto lista de DireccionEmpSupDTO a convertir
	 * @return lista de DireccionEmpSupViewDTO convertida
	 */
	public static List<DireccionEmpSupViewDTO> getListaDireccionEmpSupBO(List<DireccionEmpSupDTO> listaDireccionDto){
		List<DireccionEmpSupViewDTO> listaDireccionView = null;
		if(!CollectionUtils.isEmpty(listaDireccionDto)){
			listaDireccionView = new ArrayList<DireccionEmpSupViewDTO>();
			int index = 0;
			for(DireccionEmpSupDTO direccionDto : listaDireccionDto){
				if(Constantes.CONSTANTE_BOOLEANO_TRUE.equals(direccionDto.getEstado())){
					DireccionEmpSupViewDTO direccionView = getDireccionEmpSupBO(direccionDto);
					direccionView.setIndex(index);
					listaDireccionView.add(direccionView);
					index++;
				}						
			}
		}
		return listaDireccionView;
	}
	
	/**
	 * Convierte DireccionEmpSupViewDTO a DireccionEmpSupDTO
	 * @param direccionView DireccionEmpSupViewDTO a convertir
	 * @return DireccionEmpSupDTO convertida
	 */
	public static DireccionEmpSupDTO getDireccionEmpSupDTO(DireccionEmpSupViewDTO direccionView){
		DireccionEmpSupDTO direccionDto = null;
		if(direccionView!=null){
			direccionDto = new DireccionEmpSupDTO();
			direccionDto.setIdDireccionEmpresaSup(direccionView.getIdDireccion());
			direccionDto.setIdEmpresaSupervisada(direccionView.getIdEmpresaSupervisada());
			direccionDto.setNumeroVia(direccionView.getNumeroVia());
			direccionDto.setNumeroDepartamento(direccionView.getNumeroDepartamento());
			direccionDto.setManzana(direccionView.getManzana());
			direccionDto.setLote(direccionView.getLote());
			direccionDto.setKilometro(direccionView.getKilometro());
			direccionDto.setInterior(direccionView.getInterior());
			direccionDto.setEtapa(direccionView.getEtapa());
			direccionDto.setReferencia(direccionView.getReferencia());
			direccionDto.setUrbanizacion(direccionView.getUrbanizacion());
			direccionDto.setBlockChalet(direccionView.getBlockChalet());
			direccionDto.setDescripcionVia(direccionView.getDescripcionVia());			
			direccionDto.setEstado(direccionView.getEstado());
			direccionDto.setTipoDireccion(MaestroColumnaWSBuilder.getMaestroColumnaDTO(direccionView.getTipoDireccion()));
			direccionDto.setTipoVia(MaestroColumnaWSBuilder.getMaestroColumnaDTO(direccionView.getTipoVia()));
			direccionDto.setDepartamento(UbigeoWSBuilder.getUbigeoDTO(direccionView.getDepartamento()));
			direccionDto.setProvincia(UbigeoWSBuilder.getUbigeoDTO(direccionView.getProvincia()));
			direccionDto.setDistrito(UbigeoWSBuilder.getUbigeoDTO(direccionView.getDistrito()));
			direccionDto.setListaCoordenadas(CoordenadaWSBuilder.getListaCoordenadaDTO(direccionView.getListaCoordenadas()));
			direccionDto.setDireccionCompleta(direccionView.getDireccionCompleta());
		}
		return direccionDto;
	}
	
	/**
	 * Convierte lista de DireccionEmpSupViewDTO a lista de DireccionEmpSupDTO 
	 * @param listaDireccionesView lista de DireccionEmpSupViewDTO a convertir
	 * @return lista de DireccionEmpSupDTO convertida
	 */
	public static List<DireccionEmpSupDTO> getListaDireccionEmpSupDTO(List<DireccionEmpSupViewDTO> listaDireccionesView){
		List<DireccionEmpSupDTO> listaDireccionesDto = null;
		if(!CollectionUtils.isEmpty(listaDireccionesView)){
			listaDireccionesDto = new ArrayList<DireccionEmpSupDTO>();
			for(DireccionEmpSupViewDTO direccionView : listaDireccionesView){
				listaDireccionesDto.add(getDireccionEmpSupDTO(direccionView));
			}
		}
		return listaDireccionesDto;
	}
	
}
