package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

/**
 * Convierte de PghAlmacenamiento a AlmacenamientoViewDTO y viceversa
 * @author eortiz
 *
 */
public class AlmacenamientoBuilder {
	
	/* OSINE_SFS-598 - RSIS 11 - Inicio */
	public static List<AlmacenamientoDTO> toListAlmacenamientoDto(List<PghAlmacenamiento> listaAlmacenamiento){
		AlmacenamientoDTO almacenamientoDTO;
		List<AlmacenamientoDTO> retorno = new ArrayList<AlmacenamientoDTO>();
	    if(listaAlmacenamiento != null){
	    	for (PghAlmacenamiento maestro : listaAlmacenamiento) {
	    		almacenamientoDTO = toAlmacenamientoDto(maestro);
                retorno.add(almacenamientoDTO);
            }
	    }
	    return retorno;
	}
	
	public static AlmacenamientoDTO toAlmacenamientoDto(PghAlmacenamiento almacenamientoPgh){
		AlmacenamientoDTO almacenamiento = null;
		if(almacenamientoPgh!=null){
			almacenamiento = new AlmacenamientoDTO();
			almacenamiento.setIdAlmacenamiento(almacenamientoPgh.getIdAlmacenamiento());
			almacenamiento.setCapacidad(almacenamientoPgh.getCapacidad());
			almacenamiento.setNumero(almacenamientoPgh.getNumero());
			almacenamiento.setSistemaRecVapores(almacenamientoPgh.getSistemaRecVapores());			
			almacenamiento.setIdUnidadSupervisada(almacenamientoPgh.getIdUnidadSupervisada());
			almacenamiento.setAnioFabricacion(almacenamientoPgh.getAnioFabricacion());
			almacenamiento.setNumeroSerie(almacenamientoPgh.getNumeroSerie());
			almacenamiento.setObservaciones(almacenamientoPgh.getObservaciones());
			almacenamiento.setEstado(almacenamientoPgh.getEstado());
			almacenamiento.setTipo(almacenamientoPgh.getTipo());
			if(almacenamientoPgh.getIdMesFabricacion()!=null){
				MaestroColumnaDTO maestro = new MaestroColumnaDTO();
				maestro.setIdMaestroColumna(almacenamientoPgh.getIdMesFabricacion().getIdMaestroColumna());
				maestro.setDescripcion(almacenamientoPgh.getIdMesFabricacion().getDescripcion());
				maestro.setCodigo(almacenamientoPgh.getIdMesFabricacion().getCodigo());
				maestro.setDominio(almacenamientoPgh.getIdMesFabricacion().getDominio());
				almacenamiento.setIdMesFabricacion(maestro);
			}
			almacenamiento.setLongitud(almacenamientoPgh.getLongitud());
			almacenamiento.setIdUnidadMedidaLongitud(almacenamientoPgh.getIdUnidadMedidaLongitud());
			almacenamiento.setDiametro(almacenamientoPgh.getDiametro());
			almacenamiento.setIdUnidadMedidaDiametro(almacenamientoPgh.getIdUnidadMedidaDiametro());
			almacenamiento.setIdUbicacionTanque(almacenamientoPgh.getIdUbicacionTanque());
			
			if(almacenamientoPgh.getPghCompartimientoList()!=null && almacenamientoPgh.getPghCompartimientoList().size()>0){
				long contador=0L;
				String abreviatura = "";
				for(PghCompartimiento compartimientoPgh :  almacenamientoPgh.getPghCompartimientoList()){
					if(compartimientoPgh.getEstado().equals(Constantes.CONSTANTE_ACTIVO) && compartimientoPgh.getCapacidad()!=null){
						if(contador==0L){
							abreviatura=compartimientoPgh.getIdUnidMediCompartimiento().getAbreviatura();
						}
						contador++;
					}
					
				}
				almacenamiento.setCantidadCompartimientos(contador);
				almacenamiento.setCapacidadAlmacenamientoGrilla(almacenamientoPgh.getCapacidad()+" "+abreviatura);
			}else{
				almacenamiento.setCantidadCompartimientos(0L);
				almacenamiento.setCapacidadAlmacenamientoGrilla("0");
			}
			
			almacenamiento.setCapacidad(almacenamientoPgh.getCapacidad());
			
		}
		return almacenamiento;
	}
	
	public static PghAlmacenamiento getPghAlmacenamiento(AlmacenamientoDTO almacenamientoDTO){
		PghAlmacenamiento almacenamiento = null;
		if(almacenamientoDTO!=null){
			almacenamiento = new PghAlmacenamiento();
			almacenamiento.setIdAlmacenamiento(almacenamientoDTO.getIdAlmacenamiento());
			almacenamiento.setCapacidad(almacenamientoDTO.getCapacidad());
			almacenamiento.setNumero(almacenamientoDTO.getNumero());
			almacenamiento.setSistemaRecVapores(almacenamientoDTO.getSistemaRecVapores());			
			almacenamiento.setIdUnidadSupervisada(almacenamientoDTO.getIdUnidadSupervisada());
			
			almacenamiento.setAnioFabricacion(almacenamientoDTO.getAnioFabricacion());
			almacenamiento.setNumeroSerie(almacenamientoDTO.getNumeroSerie());
			almacenamiento.setObservaciones(almacenamientoDTO.getObservaciones());
			almacenamiento.setEstado(almacenamientoDTO.getEstado());
			almacenamiento.setTipo(almacenamientoDTO.getTipo());
			
			if(almacenamientoDTO.getIdMesFabricacion()!=null){
				MdiMaestroColumna maestro = new MdiMaestroColumna();
				maestro.setIdMaestroColumna(almacenamientoDTO.getIdMesFabricacion().getIdMaestroColumna());
				maestro.setDescripcion(almacenamientoDTO.getIdMesFabricacion().getDescripcion());
				maestro.setCodigo(almacenamientoDTO.getIdMesFabricacion().getCodigo());
				maestro.setDominio(almacenamientoDTO.getIdMesFabricacion().getDominio());
				almacenamiento.setIdMesFabricacion(maestro);
			}
			almacenamiento.setLongitud(almacenamientoDTO.getLongitud());
			almacenamiento.setIdUnidadMedidaLongitud(almacenamientoDTO.getIdUnidadMedidaLongitud());
			almacenamiento.setDiametro(almacenamientoDTO.getDiametro());
			almacenamiento.setIdUnidadMedidaDiametro(almacenamientoDTO.getIdUnidadMedidaDiametro());
			almacenamiento.setIdUbicacionTanque(almacenamientoDTO.getIdUbicacionTanque());
					
		}
		return almacenamiento;
	}
	/* OSINE_SFS-598 - RSIS 11 - Fin */
	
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
