package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.mdicommon.domain.dto.CompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.DetalleIslaDTO;
import gob.osinergmin.mdicommon.domain.dto.DetalleIslaProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghDetalleIsla;
import gob.osinergmin.siguoweb.domain.PghDetalleIslaXProducto;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;

public class DetalleIslaProductoBuilder {

	public static DetalleIslaProductoDTO toDetalleIslaProductoDTO(PghDetalleIslaXProducto pghDetalleIslaXProducto){
		DetalleIslaProductoDTO detalleIslaProductoDTO = new DetalleIslaProductoDTO();
		if(pghDetalleIslaXProducto != null){
			detalleIslaProductoDTO.setIdDetalleIslaXProducto(pghDetalleIslaXProducto.getIdDetalleIslaXProducto());
			if(pghDetalleIslaXProducto.getIdLado()!=null){
			  MaestroColumnaDTO   maestroColumnaDTO = new MaestroColumnaDTO();
			  maestroColumnaDTO.setIdMaestroColumna(pghDetalleIslaXProducto.getIdLado().getIdMaestroColumna());
			  maestroColumnaDTO.setDescripcion(pghDetalleIslaXProducto.getIdLado().getDescripcion());
			  detalleIslaProductoDTO.setLado(maestroColumnaDTO);
			}
			
			if(pghDetalleIslaXProducto.getIdProducto()!=null){
				ProductoDTO productoDTO = new ProductoDTO();
				productoDTO.setIdProducto(pghDetalleIslaXProducto.getIdProducto().getIdProducto());
				productoDTO.setCodigo(pghDetalleIslaXProducto.getIdProducto().getCodigo());
				productoDTO.setNombreCorto(pghDetalleIslaXProducto.getIdProducto().getNombreCorto());
				productoDTO.setNombreLargo(pghDetalleIslaXProducto.getIdProducto().getNombreLargo());
				detalleIslaProductoDTO.setProductoDTO(productoDTO);
			}
			if(pghDetalleIslaXProducto.getIdDetalleIsla()!=null && pghDetalleIslaXProducto.getIdDetalleIsla().getIdDetalleIsla()!=null){
				DetalleIslaDTO detalleIslaDTO = new DetalleIslaDTO();
				detalleIslaDTO.setIdDetalleIsla(pghDetalleIslaXProducto.getIdDetalleIsla().getIdDetalleIsla());
				detalleIslaProductoDTO.setIdDetalleIsla(detalleIslaDTO);
			}
			if(pghDetalleIslaXProducto.getIdCompartimientoManguera() != null){
				CompartimientoDTO compartimientoDTO = new CompartimientoDTO();
				compartimientoDTO.setIdCompartimiento(pghDetalleIslaXProducto.getIdCompartimientoManguera().getIdCompartimiento());
				GenericBeanDTO genericBeanDTO = pghDetalleIslaXProducto.getIdCompartimientoManguera().getGenericBeanDTO();
				detalleIslaProductoDTO.setComponenteAlmacenamientoManguera(genericBeanDTO.getLabel());
			}
			detalleIslaProductoDTO.setValorActualTotalizadorVentas(pghDetalleIslaXProducto.getValorActualTotalizadorVentas());
			detalleIslaProductoDTO.setValorInicialTotalizadorVentas(pghDetalleIslaXProducto.getValorInicialTotalizadorVentas());
			if(pghDetalleIslaXProducto.getValorActualTotalizadorVentas()!= null){
				detalleIslaProductoDTO.setValorActualTotalizadorVentasCadena(pghDetalleIslaXProducto.getValorActualTotalizadorVentas().toString());
			}
			if(pghDetalleIslaXProducto.getValorInicialTotalizadorVentas() != null){
				detalleIslaProductoDTO.setValorInicialTotalizadorVentasCadena(pghDetalleIslaXProducto.getValorInicialTotalizadorVentas().toString());
			}
		}
		return detalleIslaProductoDTO;
	}
	
	public static List<DetalleIslaProductoDTO> toListDetalleIslaProductoDTOs(List<PghDetalleIslaXProducto> lisPghDetalleIslaXProductos){
		List<DetalleIslaProductoDTO> lista = new ArrayList<DetalleIslaProductoDTO>();
		for (PghDetalleIslaXProducto detalleIslaXProducto : lisPghDetalleIslaXProductos) {
			DetalleIslaProductoDTO detalleIslaProductoDTO = toDetalleIslaProductoDTO(detalleIslaXProducto);
			lista.add(detalleIslaProductoDTO);
		}
		return lista;
	}
	
	
	public static PghDetalleIslaXProducto toPghDetalleIslaProductoDTO(DetalleIslaProductoDTO detalleIslaProductoDTO){
		PghDetalleIslaXProducto pghDetalleIslaXProducto = new PghDetalleIslaXProducto();
		pghDetalleIslaXProducto.setIdDetalleIslaXProducto(detalleIslaProductoDTO.getIdDetalleIslaXProducto());
		if(detalleIslaProductoDTO != null){
			if( detalleIslaProductoDTO.getIdDetalleIsla()!=null ){
				PghDetalleIsla pghDetalleIsla = new PghDetalleIsla();
				pghDetalleIsla.setIdDetalleIsla(detalleIslaProductoDTO.getIdDetalleIsla().getIdDetalleIsla());
				pghDetalleIslaXProducto.setIdDetalleIsla(pghDetalleIsla);
			}
			if( detalleIslaProductoDTO.getLado()!=null){
				MdiMaestroColumna mdiMaestroColumna = new MdiMaestroColumna();
				mdiMaestroColumna.setIdMaestroColumna(detalleIslaProductoDTO.getLado().getIdMaestroColumna());
				mdiMaestroColumna.setDescripcion(detalleIslaProductoDTO.getLado().getDescripcion());
				pghDetalleIslaXProducto.setIdLado(mdiMaestroColumna);				
			}
			if(detalleIslaProductoDTO.getProductoDTO()!=null){
				MdiProducto mdiProducto = new MdiProducto();
				mdiProducto.setIdProducto(detalleIslaProductoDTO.getProductoDTO().getIdProducto());
				mdiProducto.setCodigo(detalleIslaProductoDTO.getProductoDTO().getCodigo());
				mdiProducto.setNombreCorto(detalleIslaProductoDTO.getProductoDTO().getNombreCorto());
				mdiProducto.setNombreLargo(detalleIslaProductoDTO.getProductoDTO().getNombreLargo());
				pghDetalleIslaXProducto.setIdProducto(mdiProducto);
			}
			if(detalleIslaProductoDTO.getIdCompartimientoManguera() != null){
				PghCompartimiento pghCompartimiento = new PghCompartimiento();
				pghCompartimiento.setIdCompartimiento(detalleIslaProductoDTO.getIdCompartimientoManguera().getIdCompartimiento());
				pghDetalleIslaXProducto.setIdCompartimientoManguera(pghCompartimiento);
			}
			pghDetalleIslaXProducto.setValorActualTotalizadorVentas(detalleIslaProductoDTO.getValorActualTotalizadorVentas());
			pghDetalleIslaXProducto.setValorInicialTotalizadorVentas(detalleIslaProductoDTO.getValorInicialTotalizadorVentas());
		}
		return pghDetalleIslaXProducto;
	}
	
}
