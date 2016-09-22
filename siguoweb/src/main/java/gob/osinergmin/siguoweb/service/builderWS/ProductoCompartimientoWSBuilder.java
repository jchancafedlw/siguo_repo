package gob.osinergmin.siguoweb.service.builderWS;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimiento;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimientoPK;
import gob.osinergmin.siguoweb.dto.ProductoCompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;

/**
 * Convierte de PghProductoXCompartimiento a ProductoCompartimientoViewDTO
 * @author eortiz
 *
 */
public class ProductoCompartimientoWSBuilder {
	/**
	 * Convierte de PghProductoXCompartimiento a ProductoCompartimientoViewDTO
	 * @param prodComp PghProductoXCompartimiento a convertir 
	 * @return ProductoCompartimientoViewDTO convertido
	 */
	public static ProductoCompartimientoViewDTO getProductoCompartimientoBO(PghProductoXCompartimiento prodComp){
		ProductoCompartimientoViewDTO prodCompView = null;
		if(prodComp!=null){
			prodCompView = new ProductoCompartimientoViewDTO();			
			/* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
			//prodCompView.setIdCompartimiento(prodComp.getPghProductoXCompartimientoPK().getIdCompartimiento());
			/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
			ProductoViewDTO producto = new ProductoViewDTO();
			/* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
			//producto.setIdProducto(prodComp.getPghProductoXCompartimientoPK().getIdProducto());
			/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
			prodCompView.setProducto(producto);			
		}
		return prodCompView;
	}
	
	/**
	 * Convierte lista de PghProductoXCompartimiento a lista de ProductoCompartimientoViewDTO
	 * @param listaProdComp lista de PghProductoXCompartimiento a convertir
	 * @return lista de ProductoCompartimientoViewDTO convertido
	 */
	public static List<ProductoCompartimientoViewDTO> getListaProductoCompartimientoBO(List<PghProductoXCompartimiento> listaProdComp){
		List<ProductoCompartimientoViewDTO> listaProdCompView = null;
		if(!CollectionUtils.isEmpty(listaProdComp)){
			listaProdCompView = new ArrayList<ProductoCompartimientoViewDTO>();
			for(PghProductoXCompartimiento procomp : listaProdComp){
				if("1".equals(procomp.getEstado())){
					listaProdCompView.add(getProductoCompartimientoBO(procomp));
				}				
			}
		}
		return listaProdCompView;
	}
	
	/**
	 * Convierte de ProductoCompartimientoViewDTO a PghProductoXCompartimiento 
	 * @param prodComView ProductoCompartimientoViewDTO a convertir 
	 * @return PghProductoXCompartimiento convertido
	 */
	public static PghProductoXCompartimiento getPghProductoXCompartimiento(ProductoCompartimientoViewDTO prodComView){
		PghProductoXCompartimiento prodComp = null;
		if(prodComView!=null){
			prodComp = new PghProductoXCompartimiento();
			PghProductoXCompartimientoPK prodComPk = new PghProductoXCompartimientoPK();
			prodComPk.setIdCompartimiento(prodComView.getIdCompartimiento());
			if(prodComView.getProducto()!=null){
				prodComPk.setIdProducto(prodComView.getProducto().getIdProducto());
			}
			/* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
			//prodComp.setPghProductoXCompartimientoPK(prodComPk);
			/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
			prodComp.setEstado(prodComView.getEstado());
			prodComp.setCapacidad(prodComView.getCapacidad());
			
			if(prodComView.getIdCompartimiento()!=null){
				PghCompartimiento compartimiento = new PghCompartimiento();
				compartimiento.setIdCompartimiento(prodComView.getIdCompartimiento());
				/* OSINE_SFS-598 - RSIS 11 - Inicio NOPK */
				//prodComp.setPghCompartimiento(compartimiento);
				/* OSINE_SFS-598 - RSIS 11 - Fin NOPK */
			}
		}
		return prodComp;
	}
	
	/**
	 * Convierte lista de ProductoCompartimientoViewDTO a lista de PghProductoXCompartimiento
	 * @param prodComView lista de ProductoCompartimientoViewDTO
	 * @return lista de PghProductoXCompartimiento
	 */
	public static List<PghProductoXCompartimiento> getListaPghProductoXCompartimiento(List<ProductoCompartimientoViewDTO> listaProdComView){
		List<PghProductoXCompartimiento> listaPghProdCom = null;
		if(!CollectionUtils.isEmpty(listaProdComView)){
			listaPghProdCom = new ArrayList<PghProductoXCompartimiento>();
			for(ProductoCompartimientoViewDTO proComViewItem : listaProdComView){
				listaPghProdCom.add(getPghProductoXCompartimiento(proComViewItem));
			}
		}
		return listaPghProdCom;
	}
}
