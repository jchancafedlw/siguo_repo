package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.GrupoCilindroClDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghGrupoCilindroCl;

import java.util.ArrayList;
import java.util.List;

public class GrupoCilindroClBuilder {
	
	public static List<GrupoCilindroClDTO> getGrupoCilindroClDtoLst(List<PghGrupoCilindroCl> pghGrupoCilindroClLst) {
		List<GrupoCilindroClDTO> grupoCilindroClDTOLst = new ArrayList<GrupoCilindroClDTO>();
		GrupoCilindroClDTO grupoCilindroClDTO = null;
		for(PghGrupoCilindroCl pghGrupoCilindroCl : pghGrupoCilindroClLst){
			grupoCilindroClDTO = new GrupoCilindroClDTO();
			grupoCilindroClDTO = getGrupoCilindroClDto(pghGrupoCilindroCl);
			grupoCilindroClDTOLst.add(grupoCilindroClDTO);
		}
		return grupoCilindroClDTOLst;
	}
	
    public static GrupoCilindroClDTO getGrupoCilindroClDto(PghGrupoCilindroCl pghGrupoCilindroCl) {
    	GrupoCilindroClDTO grupoCilindroClDTO = null;
        
    	if(pghGrupoCilindroCl != null){
    		grupoCilindroClDTO = new GrupoCilindroClDTO();
    		grupoCilindroClDTO.setIdGrupoCilindroCl(pghGrupoCilindroCl.getIdGrupoCilindroCl());
    		grupoCilindroClDTO.setCantidad(pghGrupoCilindroCl.getCantidad());
    		grupoCilindroClDTO.setCapacidad(pghGrupoCilindroCl.getCapacidad());
    		grupoCilindroClDTO.setCapacidadTotal(pghGrupoCilindroCl.getCapacidadTotal());
    		if(pghGrupoCilindroCl.getIdProducto() != null && pghGrupoCilindroCl.getIdProducto().getIdProducto() != null){
    			ProductoDTO productoDTO = new  ProductoDTO();
    			productoDTO.setIdProducto(pghGrupoCilindroCl.getIdProducto().getIdProducto());
    			productoDTO.setNombreCorto(pghGrupoCilindroCl.getIdProducto().getNombreCorto());
    			productoDTO.setNombreLargo(pghGrupoCilindroCl.getIdProducto().getNombreLargo());
    			grupoCilindroClDTO.setIdProducto(productoDTO);
    		}
    		if(pghGrupoCilindroCl.getIdUnidadSupervisada() != null && pghGrupoCilindroCl.getIdUnidadSupervisada().getIdUnidadSupervisada() != null){
    			UnidadSupervisadaDTO unidadSupervisadaDTO = new UnidadSupervisadaDTO();
    			unidadSupervisadaDTO.setIdUnidadSupervisada(pghGrupoCilindroCl.getIdUnidadSupervisada().getIdUnidadSupervisada());
    			grupoCilindroClDTO.setIdUnidadSupervisada(unidadSupervisadaDTO);
    		}
    		grupoCilindroClDTO.setEstado(pghGrupoCilindroCl.getEstado());
    	}
        return grupoCilindroClDTO;
    }
    
    public static PghGrupoCilindroCl getPghGrupoCilindroCl(GrupoCilindroClDTO grupoCilindroClDTO) {
    	PghGrupoCilindroCl pghGrupoCilindroCl = null;
        if (grupoCilindroClDTO != null) {
        	pghGrupoCilindroCl = new PghGrupoCilindroCl();
        	pghGrupoCilindroCl.setIdGrupoCilindroCl(grupoCilindroClDTO.getIdGrupoCilindroCl());
        	pghGrupoCilindroCl.setIdUnidadSupervisada(new MdiUnidadSupervisada(grupoCilindroClDTO.getIdUnidadSupervisada().getIdUnidadSupervisada()));
        	pghGrupoCilindroCl.setCapacidad(grupoCilindroClDTO.getCapacidad());
        	pghGrupoCilindroCl.setCantidad(grupoCilindroClDTO.getCantidad());
        	pghGrupoCilindroCl.setCapacidadTotal(grupoCilindroClDTO.getCapacidadTotal());
        	pghGrupoCilindroCl.setIdProducto(new MdiProducto(grupoCilindroClDTO.getIdProducto().getIdProducto()));
        	pghGrupoCilindroCl.setEstado(grupoCilindroClDTO.getEstado());
        }
        return pghGrupoCilindroCl;
    }
    
}
