/**
* Resumen
* Objeto			: ProductoXCompartimientoBuilder.java
* Descripción		: Objeto que transmite datos del domain al DTO.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernan Torres Saenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.CompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoXCompartimientoDTO;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimiento;

import java.util.ArrayList;
import java.util.List;

public class ProductoXCompartimientoBuilder {
	
	public static List<ProductoXCompartimientoDTO> toListProductosXCompartimientoDto(List<PghProductoXCompartimiento> listaProductoXCompartimiento){
		ProductoXCompartimientoDTO productoXCompartimientoDTODTO;
		List<ProductoXCompartimientoDTO> retorno = new ArrayList<ProductoXCompartimientoDTO>();
	    if(listaProductoXCompartimiento != null){
	    	for (PghProductoXCompartimiento maestro : listaProductoXCompartimiento) {
	    		productoXCompartimientoDTODTO = toProductoXCompartimientoDto(maestro);
                retorno.add(productoXCompartimientoDTODTO);
            }
	    }
	    return retorno;
	}
	
	public static ProductoXCompartimientoDTO toProductoXCompartimientoDto(PghProductoXCompartimiento pghProductoXCompartimientoPgh){
		ProductoXCompartimientoDTO pghProductoXCompartimientoDTO = null;
		if(pghProductoXCompartimientoPgh!=null){
			pghProductoXCompartimientoDTO=new ProductoXCompartimientoDTO();
			pghProductoXCompartimientoDTO.setIdProductoXCompartimiento(pghProductoXCompartimientoPgh.getIdProductoXCompartimiento());
			if(pghProductoXCompartimientoPgh.getIdCompartimiento()!=null){
				CompartimientoDTO compartimiento = new CompartimientoDTO();
				compartimiento.setIdCompartimiento(pghProductoXCompartimientoPgh.getIdCompartimiento().getIdCompartimiento());
				pghProductoXCompartimientoDTO.setCompartimiento(compartimiento);
			}
			
			if(pghProductoXCompartimientoPgh.getIdProducto()!=null){
				ProductoDTO producto = new ProductoDTO();
				producto.setIdProducto(pghProductoXCompartimientoPgh.getIdProducto().getIdProducto());
				producto.setCodigo(pghProductoXCompartimientoPgh.getIdProducto().getCodigo());
				producto.setNombreCorto(pghProductoXCompartimientoPgh.getIdProducto().getNombreCorto());
				producto.setNombreLargo(pghProductoXCompartimientoPgh.getIdProducto().getNombreLargo());
				pghProductoXCompartimientoDTO.setProducto(producto);
			}
			// REQF-002 - BITMINDS - Inicio
			pghProductoXCompartimientoDTO.setIdTipoEstado(pghProductoXCompartimientoPgh.getIdTipoEstado());
			// REQF-002 - BITMINDS - Fin
			
		}
		
		return pghProductoXCompartimientoDTO;
	}
	
	public static PghProductoXCompartimiento getPghProductoXCompartimiento(ProductoXCompartimientoDTO productoXCompartimientoDTO){
		PghProductoXCompartimiento productoXCompartimientoPgh = null;
		if(productoXCompartimientoDTO!=null){
			productoXCompartimientoPgh=new PghProductoXCompartimiento();
			productoXCompartimientoPgh.setIdProductoXCompartimiento(productoXCompartimientoDTO.getIdProductoXCompartimiento());
			
			if(productoXCompartimientoDTO.getIdCompartimiento()!=null){
				PghCompartimiento compartimientoPgh = new PghCompartimiento();
				
				compartimientoPgh.setIdCompartimiento(productoXCompartimientoDTO.getIdCompartimiento());
				productoXCompartimientoPgh.setIdCompartimiento(compartimientoPgh);
			}
			
			if(productoXCompartimientoDTO.getIdProducto()!=null){
				MdiProducto productoMdi = new MdiProducto();
				
				productoMdi.setIdProducto(productoXCompartimientoDTO.getIdProducto());
				productoXCompartimientoPgh.setIdProducto(productoMdi);
			}
			
		}
		
		return productoXCompartimientoPgh;
	}
}
