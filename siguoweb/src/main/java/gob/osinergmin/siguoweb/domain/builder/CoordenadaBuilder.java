package gob.osinergmin.siguoweb.domain.builder;
import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.domain.MdiCoordenada;
import gob.osinergmin.siguoweb.domain.MdiDirccionUnidadSuprvisada;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import java.util.ArrayList;
import java.util.List;

public class CoordenadaBuilder {
	
	public static List<CoordenadaDTO> toListCoordenadaDTO(List<MdiCoordenada> listMdi){
		List<CoordenadaDTO> listDTO = new ArrayList<CoordenadaDTO>();		
		if(listMdi!=null){
			for (MdiCoordenada mdiCoordenada : listMdi) {				
				CoordenadaDTO dtoCoordenada = toCoordenadaDTO(mdiCoordenada);				
				listDTO.add(dtoCoordenada);
			}
		}
		return listDTO;
	}
	
	public static CoordenadaDTO toCoordenadaDTO(MdiCoordenada mdiCoordenada){
		CoordenadaDTO dtoCoordenada = new CoordenadaDTO();
		MaestroColumnaDTO maestroDTO = new MaestroColumnaDTO();
		if(mdiCoordenada!=null){
			if(mdiCoordenada.getIdDirccionUnidadSuprvisada()!=null && mdiCoordenada.getIdDirccionUnidadSuprvisada().getIdDirccionUnidadSuprvisada()!=null){
				dtoCoordenada.setIdDireccionUniSup(mdiCoordenada.getIdDirccionUnidadSuprvisada().getIdDirccionUnidadSuprvisada());
			}
			dtoCoordenada.setIdCoordenada(mdiCoordenada.getIdCoordenada());
			dtoCoordenada.setEstado(mdiCoordenada.getEstado());
			dtoCoordenada.setBanda(mdiCoordenada.getBanda());			
			if(mdiCoordenada.getTipoCoordenada()!=null && mdiCoordenada.getTipoCoordenada().getIdMaestroColumna()!=null){
				maestroDTO.setIdMaestroColumna(mdiCoordenada.getTipoCoordenada().getIdMaestroColumna());
				maestroDTO.setDescripcion(mdiCoordenada.getTipoCoordenada().getDescripcion());
				maestroDTO.setCodigo(mdiCoordenada.getTipoCoordenada().getCodigo());
				dtoCoordenada.setTipoCoordenada(maestroDTO);
			}
			if(mdiCoordenada.getMdiPuntoSet()!=null){
				dtoCoordenada.setListaPuntos(PuntoBuilder.toListPuntoDTO(mdiCoordenada.getMdiPuntoSet()));
			}
		}
		return dtoCoordenada;
	}
	
	public static MdiCoordenada getMdiCoordenada(CoordenadaDTO dto){
		MdiCoordenada mdiCoordenada =  new MdiCoordenada();
		if(dto!=null){
			mdiCoordenada.setIdCoordenada(dto.getIdCoordenada());
			mdiCoordenada.setBanda(dto.getBanda());
			if(dto.getIdDireccionUniSup()!=null){
				MdiDirccionUnidadSuprvisada mdiDirccionUnidadSuprvisada=new MdiDirccionUnidadSuprvisada();
				mdiDirccionUnidadSuprvisada.setIdDirccionUnidadSuprvisada(dto.getIdDireccionUniSup());
				mdiCoordenada.setIdDirccionUnidadSuprvisada(mdiDirccionUnidadSuprvisada);
			}
			mdiCoordenada.setEstado(dto.getEstado());
			if(dto.getTipoCoordenada()!=null){
				MdiMaestroColumna mdiMaestro = MaestroColumnaBuilder.getMdiMaestroColumna(dto.getTipoCoordenada());
				mdiCoordenada.setTipoCoordenada(mdiMaestro);
			}
		}
		return mdiCoordenada;
	}
}
