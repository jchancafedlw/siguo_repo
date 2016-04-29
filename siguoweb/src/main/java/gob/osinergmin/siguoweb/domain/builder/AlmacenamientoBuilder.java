package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;
import org.springframework.util.CollectionUtils;
import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;

/**
 * Convierte de PghAlmacenamiento a AlmacenamientoViewDTO y viceversa
 * @author eortiz
 *
 */
public class AlmacenamientoBuilder {
	
	/**
	 * Convierte de PghAlmacenamiento a AlmacenamientoViewDTO
	 * @param pghAlm PghAlmacenamiento a convertir
	 * @return AlmacenamientoViewDTO convertido
	 */
	public static AlmacenamientoViewDTO getAlmacenamientoBO(PghAlmacenamiento pghAlm){
		AlmacenamientoViewDTO almView = null;
		if(pghAlm!=null){
			almView = new AlmacenamientoViewDTO();
			almView.setIdAlmacenamiento(pghAlm.getIdAlmacenamiento());
			almView.setCapacidadTotal(pghAlm.getCapacidad());
			almView.setNumero(pghAlm.getNumero());
			almView.setSistemaRecVapores(pghAlm.getSistemaRecVapores());			
			almView.setIdUnidadSupervisada(pghAlm.getIdUnidadSupervisada());
			if(pghAlm.getIdUnidadMedida()!=null){
				UnidadMedidaViewDTO um = new UnidadMedidaViewDTO();
				um.setIdUnidadMedida(pghAlm.getIdUnidadMedida());
				almView.setUnidadMedida(um);
			}			
			almView.setAnioFabricacion(pghAlm.getAnioFabricacion());
			almView.setNumeroSerie(pghAlm.getNumeroSerie());
			almView.setObservacion(pghAlm.getObservaciones());
			almView.setEstado(pghAlm.getEstado());
			if(pghAlm.getTipo()!=null){
				MaestroColumnaViewDTO tipoView = new MaestroColumnaViewDTO();
				tipoView.setIdMaestroColumna(pghAlm.getTipo());
				almView.setTipo(tipoView);
			}
			almView.setFechaCreacion(pghAlm.getFechaCreacion());
			almView.setUsuarioCreacion(pghAlm.getUsuarioCreacion());
			//compartimientos										
		}
		return almView;
	}
	
	/**
	 * Convierte lista de PghAlmacenamiento a lista de AlmacenamientoViewDTO
	 * @param listaPlgAlm lista de PghAlmacenamiento a convertir
	 * @return lista de AlmacenamientoViewDTO convertida
	 */
	public static List<AlmacenamientoViewDTO> getListaAlmacenamientoBO(List<PghAlmacenamiento> listaPlgAlm){
		List<AlmacenamientoViewDTO> listaAlmView = new ArrayList<AlmacenamientoViewDTO>();
		if(!CollectionUtils.isEmpty(listaPlgAlm)){
			listaAlmView = new ArrayList<AlmacenamientoViewDTO>();
			AlmacenamientoViewDTO almView = null;
			int index = 0;
			for(PghAlmacenamiento almItem : listaPlgAlm){
				almView = getAlmacenamientoBO(almItem);
				almView.setIndex(index);
				listaAlmView.add(almView);
				index++;
			}
		}
		return listaAlmView;
	}
	
	
	/**
	 * Convierte de AlmacenamientoViewDTO a PghAlmacenamiento
	 * @param almView AlmacenamientoViewDTO a convertir 
	 * @return PghAlmacenamiento convertido
	 */
	public static PghAlmacenamiento getPghAlmacenamiento(AlmacenamientoViewDTO almView){
		PghAlmacenamiento pghAlm = null;
		if(almView!=null){
			pghAlm = new PghAlmacenamiento();
			pghAlm.setIdAlmacenamiento(almView.getIdAlmacenamiento());
			pghAlm.setCapacidad(almView.getCapacidadTotal());
			pghAlm.setNumero(almView.getNumero());
			pghAlm.setSistemaRecVapores(almView.getSistemaRecVapores());
			pghAlm.setIdUnidadSupervisada(almView.getIdUnidadSupervisada());
			if(almView.getUnidadMedida()!=null ){
				pghAlm.setIdUnidadMedida(almView.getUnidadMedida().getIdUnidadMedida());
			}
			pghAlm.setAnioFabricacion(almView.getAnioFabricacion());
			pghAlm.setNumeroSerie(almView.getNumeroSerie());
			pghAlm.setObservaciones(almView.getObservacion());
			pghAlm.setEstado(almView.getEstado());
			if(almView.getTipo()!=null){
				pghAlm.setTipo(almView.getTipo().getIdMaestroColumna());
			}								
		}
		return pghAlm;
	}
	
	/**
	 * Convierte de AlmacenamientoViewDTO y combina con  PghAlmacenamiento a PghAlmacenamiento
	 * @param almView AlmacenamientoViewDTO a conbinar
	 * @param pghAlm PghAlmacenamiento fuente
	 * @return PghAlmacenamiento combinado
	 */
	public static PghAlmacenamiento getPghAlmacenamientoMerged(AlmacenamientoViewDTO almView, PghAlmacenamiento pghAlm){		
		if(almView!=null){			
			pghAlm.setIdAlmacenamiento(almView.getIdAlmacenamiento());
			if(almView.getCapacidadTotal()!=null)
				pghAlm.setCapacidad(almView.getCapacidadTotal());
			if(almView.getNumero()!=null)
				pghAlm.setNumero(almView.getNumero());
			if(almView.getSistemaRecVapores()!=null)
				pghAlm.setSistemaRecVapores(almView.getSistemaRecVapores());
			pghAlm.setIdUnidadSupervisada(almView.getIdUnidadSupervisada());
			if(almView.getUnidadMedida()!=null ){
				pghAlm.setIdUnidadMedida(almView.getUnidadMedida().getIdUnidadMedida());
			}
			pghAlm.setAnioFabricacion(almView.getAnioFabricacion());
			pghAlm.setNumeroSerie(almView.getNumeroSerie());
			pghAlm.setObservaciones(almView.getObservacion());
			pghAlm.setEstado(almView.getEstado());
			if(almView.getTipo()!=null){
				pghAlm.setTipo(almView.getTipo().getIdMaestroColumna());
			}								
		}
		return pghAlm;
	}
}
