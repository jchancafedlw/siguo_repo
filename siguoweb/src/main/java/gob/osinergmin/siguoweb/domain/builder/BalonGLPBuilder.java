package gob.osinergmin.siguoweb.domain.builder;


import gob.osinergmin.mdicommon.domain.dto.BalonesGLPDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.ValvulaActuacionDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghBalon;
import gob.osinergmin.siguoweb.domain.PghValvulaActuacion;
import gob.osinergmin.siguoweb.util.Constantes;



import java.util.ArrayList;
import java.util.List;


public class BalonGLPBuilder {
	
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
				
				if(PghBalon.getIdProducto()!=null){
					
				ProductoDTO producto=new ProductoDTO();
				producto.setIdProducto(PghBalon.getIdProducto().getIdProducto());
				producto.setNombreLargo(PghBalon.getIdProducto().getNombreLargo());
				almacenamientoBalonDTO.setIdProducto(producto);
				}
				almacenamientoBalonDTO.setCantidadBalones(PghBalon.getCantidadBalones());
				almacenamientoBalonDTO.setCapacidad(PghBalon.getCapacidad());
				almacenamientoBalonDTO.setFechaCreacion(PghBalon.getFechaCreacion());
				almacenamientoBalonDTO.setTerminalCreacion(PghBalon.getTerminalCreacion());
				almacenamientoBalonDTO.setUsuarioActualizacion(PghBalon.getUsuarioActualizacion());
				almacenamientoBalonDTO.setFechaActualizacion(PghBalon.getFechaActualizacion());
				almacenamientoBalonDTO.setTerminalActualizacion(PghBalon.getTerminalActualizacion());
				almacenamientoBalonDTO.setUsuarioActualizacion(PghBalon.getUsuarioActualizacion());
				
				almacenamientoBalonDTO.setEstado(PghBalon.getEstado());
				if(PghBalon.getEstado()!=null)
				{
					if(PghBalon.getEstado().equals(ESTADO_ACTIVO))
					{
						almacenamientoBalonDTO.setEstado(ACTIVO);
					} else 
					{
						almacenamientoBalonDTO.setEstado(INACTIVO);
					}
				}
				// REQF-003 - BITMINDS - Inicio
				almacenamientoBalonDTO.setNombreMarca(PghBalon.getNombreMarca());
				// REQF-003 - BITMINDS - Fin
				listAlmacenamientoBalonesGLPDTO.add(almacenamientoBalonDTO);
		}
 		
		} catch (Exception ex){
			ex.printStackTrace();
		}
		
		return listAlmacenamientoBalonesGLPDTO;
	}
	
	public static PghBalon getPghBalon(BalonesGLPDTO balonDTO){
		PghBalon balon =new PghBalon();
		balon.setIdBalon(balonDTO.getIdBalon());
		balon.setNumeroRack(balonDTO.getNumeroRack());
		MdiProducto producto =new MdiProducto();
		producto.setIdProducto(balonDTO.getIdProducto().getIdProducto());
		balon.setIdProducto(producto);
		balon.setCantidadBalones(balonDTO.getCantidadBalones());
		balon.setCapacidad(balonDTO.getCapacidad());
		MdiUnidadSupervisada uo =new MdiUnidadSupervisada();
		uo.setIdUnidadSupervisada(balonDTO.getIdUnidadSupervisada().getIdUnidadSupervisada());
		balon.setIdUnidadSupervisada(uo);
		// REQF-003 - BITMINDS - Incio
		balon.setNombreMarca(balonDTO.getNombreMarca());
		// REQF-003 - BITMINDS - Fin
		return balon;
		
	}
	
	public static BalonesGLPDTO getBalonGLPDTO(PghBalon balon){
		BalonesGLPDTO balonDTO = new BalonesGLPDTO();
		balonDTO.setIdBalon(balon.getIdBalon());
		balonDTO.setNumeroRack(balon.getNumeroRack());
		ProductoDTO producto =new ProductoDTO();
		producto.setIdProducto(balon.getIdProducto().getIdProducto());
		balonDTO.setIdProducto(producto);
		balonDTO.setCantidadBalones(balon.getCantidadBalones());
		
        if(balon.getIdUnidadSupervisada()!=null){
            UnidadSupervisadaDTO unidad=new UnidadSupervisadaDTO();
            unidad.setIdUnidadSupervisada(balon.getIdUnidadSupervisada().getIdUnidadSupervisada());
            balonDTO.setIdUnidadSupervisada(unidad);
        }
		balonDTO.setCapacidad(balon.getCapacidad());
		// REQF-003 - BITMINDS - Inicio
		balonDTO.setNombreMarca(balon.getNombreMarca());
		// REQF-003 - BITMINDS - Fin
		return balonDTO;
		
	}

}
