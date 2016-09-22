package gob.osinergmin.siguoweb.domain.builder;


import gob.osinergmin.mdicommon.domain.dto.BalonesGLPDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.PghBalon;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.ArrayList;
import java.util.List;

public class ProductoBuilder {
	
	public static List<ProductoDTO> toListProductoDto(List<MdiProducto> listaProductos){
		ProductoDTO productoDTO;
		List<ProductoDTO> retorno = new ArrayList<ProductoDTO>();
	    if(listaProductos != null){
	    	for (MdiProducto maestro : listaProductos) {
	    		productoDTO = toProductoDto(maestro);
                retorno.add(productoDTO);
            }
	    }
	    return retorno;
	}
	
	public static ProductoDTO toProductoDto(MdiProducto registro) {
		ProductoDTO registroDTO = new ProductoDTO();
        
		registroDTO.setIdProducto(registro.getIdProducto());
		registroDTO.setEstado(registro.getEstado());
		registroDTO.setDedicado(registro.getDedicado());
		registroDTO.setNombreLargo(registro.getNombreLargo());
		registroDTO.setNombreCorto(registro.getNombreCorto());
		registroDTO.setCodigo(registro.getCodigo());
		registroDTO.setIdentificador(registro.getIdentificador());
		
		return registroDTO;
	}
        
	public static List<BalonesGLPDTO> getListAlmacenamientoBalonesGLPDTO(List<PghBalon> listPghBalon)
	{
		List<BalonesGLPDTO> listAlmacenamientoBalonesGLPDTO = new ArrayList<BalonesGLPDTO>();
		try {
			String ESTADO_ACTIVO = Constantes.ESTADO_ACTIVO;
			String ACTIVO = Constantes.ACTIVO;
			String INACTIVO = Constantes.INACTIVO;
			
 		for (PghBalon PghBalon: listPghBalon) 
 		{
				BalonesGLPDTO almacenamientoBalonDTO  = new BalonesGLPDTO();
				almacenamientoBalonDTO.setIdBalon(PghBalon.getIdBalon());
				almacenamientoBalonDTO.setNumeroRack(PghBalon.getNumeroRack());
				listAlmacenamientoBalonesGLPDTO.add(almacenamientoBalonDTO);
		}
 		
		} catch (Exception ex){
			ex.printStackTrace();
		}
		return listAlmacenamientoBalonesGLPDTO;
	}

	
    public static List<ProductoDTO> listMdiProducto(List<MdiProducto> listaMdiProducto) {
    	List<ProductoDTO> listTipoCilindro= new ArrayList<ProductoDTO>();
    	for (MdiProducto mdiProducto: listaMdiProducto){
    		 ProductoDTO productoDTO = new ProductoDTO();
    		 productoDTO .setIdProducto(mdiProducto.getIdProducto());
    		 productoDTO .setNombreLargo(mdiProducto.getNombreLargo());
    		 listTipoCilindro.add(productoDTO);
    	 }
        return listTipoCilindro;
    }

    
}
