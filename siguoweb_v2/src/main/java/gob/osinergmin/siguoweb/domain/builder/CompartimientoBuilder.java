package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;
import org.springframework.util.CollectionUtils;

import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimiento;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoCompartimientoViewDTO;
import gob.osinergmin.siguoweb.service.builderWS.ProductoCompartimientoWSBuilder;

/**
 * Convierte de PghCompartimiento a CompartimientoViewDTO y viceversa
 * @author eortiz
 *
 */
public class CompartimientoBuilder {
	
	/**
	 * Convierte de PghCompartimiento a CompartimientoViewDTO
	 * @param pghComp PghCompartimiento a convertir
	 * @return CompartimientoViewDTO convertido
	 */
	public static CompartimientoViewDTO getCompartimientoBO(PghCompartimiento pghComp){		
		CompartimientoViewDTO compView = null;	
		if(pghComp!=null){
			compView = new CompartimientoViewDTO();
			compView.setIdCompartimiento(pghComp.getIdCompartimiento());
			compView.setNumero(pghComp.getNumero());
			compView.setExclusivo(pghComp.getExclusivo());
			compView.setSrv(pghComp.getSistemaRecVapores());
			compView.setCapacidad(pghComp.getCapacidad());
			compView.setEstado(pghComp.getEstado());
			compView.setPosicion(pghComp.getPosicion());
			if(pghComp.getIdAlmacenamiento()!=null){
				compView.setIdAlmacenamiento(pghComp.getIdAlmacenamiento().getIdAlmacenamiento());
			}
			compView.setFechaCreacion(pghComp.getFechaCreacion());
			compView.setFechaActualizacion(pghComp.getFechaActualizacion());
			compView.setUsuarioActualizacion(pghComp.getUsuarioActualizacion());
			compView.setUsuarioCreacion(pghComp.getUsuarioCreacion());
		}
		return compView;
	}
	
	/**
	 * Convierte lista de PghCompartimiento a lista de CompartimientoViewDTO 
	 * @param listaPghComp lista de PghCompartimiento a convertir
	 * @return lista de CompartimientoViewDTO convertida
	 */
	public static List<CompartimientoViewDTO> getListaCompartimientoBO(List<PghCompartimiento> listaPghComp){
		List<CompartimientoViewDTO> listaCompView = null;
		if(!CollectionUtils.isEmpty(listaPghComp)){
			listaCompView = new ArrayList<CompartimientoViewDTO>();
			CompartimientoViewDTO compView = null;
			int index = 0;
			for(PghCompartimiento pghCom : listaPghComp){
				compView = getCompartimientoBO(pghCom);
				compView.setIndex(index);
				listaCompView.add(compView);
				index++;				
			}
		}
		return listaCompView;
	}
	
	/**
	 * Convierte CompartimientoViewDTO a PghCompartimiento sin sus productos
	 * @param compView CompartimientoViewDTO a convertir
	 * @return PghCompartimiento convertido
	 */
	public static PghCompartimiento getPghCompartimiento(CompartimientoViewDTO compView){
		PghCompartimiento pgComp = null;
		if(compView!=null){
			pgComp = new PghCompartimiento();
			pgComp.setIdCompartimiento(compView.getIdCompartimiento());
			pgComp.setNumero(compView.getNumero());
			pgComp.setExclusivo(compView.getExclusivo());
			pgComp.setSistemaRecVapores(compView.getSrv());
			pgComp.setCapacidad(compView.getCapacidad());
			pgComp.setEstado(compView.getEstado());
			pgComp.setPosicion(compView.getPosicion());
			if(compView.getIdAlmacenamiento()!=null){
				PghAlmacenamiento pghAlm = new PghAlmacenamiento();
				pghAlm.setIdAlmacenamiento(compView.getIdAlmacenamiento());
				pgComp.setIdAlmacenamiento(pghAlm);
			}					
		}
		return pgComp;
	}
}
