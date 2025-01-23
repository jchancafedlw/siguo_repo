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
import gob.osinergmin.siguoweb.domain.PghCompartimientoHermTemp;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimiento;
import gob.osinergmin.siguoweb.domain.PghProductoXCompartimientoTemp;
import gob.osinergmin.siguoweb.dto.CompartimientoTempDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoXCompartimientoTempDTO;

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
	
	public static List<ProductoXCompartimientoTempDTO> toListProductosXCompartimientoDtoTemp(List<PghProductoXCompartimientoTemp> listaProductoXCompartimiento){
		ProductoXCompartimientoTempDTO productoXCompartimientoDTODTO;
		List<ProductoXCompartimientoTempDTO> retorno = new ArrayList<ProductoXCompartimientoTempDTO>();
	    if(listaProductoXCompartimiento != null){
	    	for (PghProductoXCompartimientoTemp maestro : listaProductoXCompartimiento) {
	    		productoXCompartimientoDTODTO = toProductoXCompartimientoDtoTemp(maestro);
                retorno.add(productoXCompartimientoDTODTO);
            }
	    }
	    return retorno;
	}
	
	public static ProductoXCompartimientoTempDTO toListProductosXCompartimientoUptDtoTemp(PghProductoXCompartimientoTemp listaProductoXCompartimiento){
		ProductoXCompartimientoTempDTO productoXCompartimientoDTODTO = null;
	    if(listaProductoXCompartimiento != null){
	    	//for (PghProductoXCompartimientoTemp maestro : listaProductoXCompartimiento) {
	    		productoXCompartimientoDTODTO = toProductoXCompartimientoDtoTemp(listaProductoXCompartimiento);
           // }
	    }
	    return productoXCompartimientoDTODTO;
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
	
	
	public static ProductoXCompartimientoTempDTO toProductoXCompartimientoDtoTemp(PghProductoXCompartimientoTemp pghProductoXCompartimientoPgh){
		ProductoXCompartimientoTempDTO pghProductoXCompartimientoDTO = null;
		if(pghProductoXCompartimientoPgh!=null){
			pghProductoXCompartimientoDTO=new ProductoXCompartimientoTempDTO();
			pghProductoXCompartimientoDTO.setIdProductoXCompartimiento(pghProductoXCompartimientoPgh.getIdProductoXCompartimiento());
			if(pghProductoXCompartimientoPgh.getIdCompartimientoItem()!=null){
				CompartimientoTempDTO compartimiento = new CompartimientoTempDTO();
				compartimiento.setIdItem(pghProductoXCompartimientoPgh.getIdCompartimientoItem());
				pghProductoXCompartimientoDTO.setCompartimiento(compartimiento);
			}
			
			if(pghProductoXCompartimientoPgh.getIdProducto()!=null){
				ProductoViewDTO producto = new ProductoViewDTO();
				producto.setIdProducto(pghProductoXCompartimientoPgh.getIdProducto().getIdProducto());
				producto.setCodigo(pghProductoXCompartimientoPgh.getIdProducto().getCodigo());
				producto.setNombreCorto(pghProductoXCompartimientoPgh.getIdProducto().getNombreCorto());
				producto.setNombreLargo(pghProductoXCompartimientoPgh.getIdProducto().getNombreLargo());
				pghProductoXCompartimientoDTO.setProducto(producto);
			}
			// REQF-002 - BITMINDS - Inicio
			pghProductoXCompartimientoDTO.setIdItem(pghProductoXCompartimientoPgh.getIdItem());
			pghProductoXCompartimientoDTO.setIdTipoEstado(pghProductoXCompartimientoPgh.getIdTipoEstado());
			// REQF-002 - BITMINDS - Fin
			
		}
		
		return pghProductoXCompartimientoDTO;
	}
	
	public static PghProductoXCompartimiento getPghProductoXCompartimiento(ProductoXCompartimientoDTO productoXCompartimiento){
		PghProductoXCompartimiento productoXCompartimientoPgh = null;
		if(productoXCompartimiento!=null){
			productoXCompartimientoPgh=new PghProductoXCompartimiento();
			productoXCompartimientoPgh.setIdProductoXCompartimiento(productoXCompartimiento.getIdProductoXCompartimiento());
			
			if(productoXCompartimiento.getIdCompartimiento()!=null){
				PghCompartimiento compartimientoPgh = new PghCompartimiento();
				
				compartimientoPgh.setIdCompartimiento(productoXCompartimiento.getIdCompartimiento());
				productoXCompartimientoPgh.setIdCompartimiento(compartimientoPgh);
			}
			
			if(productoXCompartimiento.getIdProducto()!=null){
				MdiProducto productoMdi = new MdiProducto();
				
				productoMdi.setIdProducto(productoXCompartimiento.getIdProducto());
				productoXCompartimientoPgh.setIdProducto(productoMdi);
			}
			
		}
		
		return productoXCompartimientoPgh;
	}

	public static PghProductoXCompartimiento getPghProductoXCompartimientoTemp(ProductoXCompartimientoTempDTO prod){
		PghProductoXCompartimiento productoXCompartimientoPgh = null;
		if(prod!=null){
			productoXCompartimientoPgh=new PghProductoXCompartimiento();
			productoXCompartimientoPgh.setIdProductoXCompartimiento(prod.getIdProductoXCompartimiento());
			
			if(prod.getIdCompartimiento()!=null){
				PghCompartimiento compartimientoPgh = new PghCompartimiento();
				
				compartimientoPgh.setIdCompartimiento(prod.getIdCompartimiento());
				productoXCompartimientoPgh.setIdCompartimiento(compartimientoPgh);
			}
			
			if(prod.getIdProducto()!=null){
				MdiProducto productoMdi = new MdiProducto();
				
				productoMdi.setIdProducto(prod.getIdProducto());
				productoXCompartimientoPgh.setIdProducto(productoMdi);
			}
			
		}
		
		return productoXCompartimientoPgh;
	}
	

}
