/**
* Resumen
* Objeto			: RociadorBuilder.java
* Descripción		: Clase Builder RociadorBuilder
* Fecha de Creación : 16/08/2016.
* PR de Creación	: OSINE_SFS-598.
* Autor				: Víctor Rojas Barboza
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.domain.builder;
import java.util.ArrayList;
import java.util.List;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.RociadorDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghRociador;

public  class RociadorBuilder {
	
	public static RociadorDTO toRociadorTDO(PghRociador pghRociador){
		RociadorDTO rociadorDTO = new RociadorDTO();		
		if(pghRociador!=null){
			rociadorDTO.setCantidad(pghRociador.getCantidad());
			rociadorDTO.setFactorK(pghRociador.getFactorK());
			rociadorDTO.setEstado(pghRociador.getEstado());
			rociadorDTO.setEstadoUbicacion(pghRociador.getEstadoUbicacion());
			rociadorDTO.setTemperatura(pghRociador.getTemperatura());
			rociadorDTO.setMarca(pghRociador.getMarca());
			rociadorDTO.setIdRociador(pghRociador.getIdRociador());
			rociadorDTO.setIdUnidadMedidaTemperatura(pghRociador.getIdUnidadMedidaTemperatura());
			
			if (pghRociador.getIdUnidadSupervisada()!=null && pghRociador.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null) {
				UnidadSupervisadaDTO unidadSupervisada = new UnidadSupervisadaDTO();
				unidadSupervisada.setIdUnidadSupervisada(pghRociador.getIdUnidadSupervisada().getIdUnidadSupervisada());
				rociadorDTO.setIdUnidadSupervisada(unidadSupervisada);
			}
			if (pghRociador.getIdTipoUbicacionRociador()!=null && pghRociador.getIdTipoUbicacionRociador().getIdMaestroColumna()!=null) {
				MaestroColumnaDTO maestroColumna1 = new MaestroColumnaDTO();
				maestroColumna1.setIdMaestroColumna(pghRociador.getIdTipoUbicacionRociador().getIdMaestroColumna());
				maestroColumna1.setDescripcion(pghRociador.getIdTipoUbicacionRociador().getDescripcion());
				maestroColumna1.setCodigo(pghRociador.getIdTipoUbicacionRociador().getCodigo());
				rociadorDTO.setIdTipoUbicacionRociador(maestroColumna1);
				
			}
			if(pghRociador.getIdColorBulbo()!=null && pghRociador.getIdColorBulbo().getIdMaestroColumna()!=null){
				MaestroColumnaDTO maestroColumna2 = new MaestroColumnaDTO();
				maestroColumna2.setIdMaestroColumna(pghRociador.getIdColorBulbo().getIdMaestroColumna());
				maestroColumna2.setDescripcion(pghRociador.getIdColorBulbo().getDescripcion());
				maestroColumna2.setCodigo(pghRociador.getIdColorBulbo().getCodigo());
				rociadorDTO.setIdColorBulbo(maestroColumna2);
			}
		}
		return rociadorDTO;
	}
	
	public static List<PghRociador> toPghRociadorFromUnidadSupervisada(UnidadSupervisadaDTO unidadSupervisadaDTO){
		List<PghRociador> listaRociador = new ArrayList<PghRociador>();
		if(unidadSupervisadaDTO.getRociadorlist()!=null){
			for (RociadorDTO rociadorDTO : unidadSupervisadaDTO.getRociadorlist()) {
				PghRociador pghRociador = new PghRociador();
				pghRociador.setCantidad(rociadorDTO.getCantidad());
				pghRociador.setFactorK(rociadorDTO.getFactorK());
				pghRociador.setEstado(rociadorDTO.getEstado());
				pghRociador.setMarca(rociadorDTO.getMarca());
				pghRociador.setTemperatura(rociadorDTO.getTemperatura());
				pghRociador.setEstadoUbicacion(rociadorDTO.getEstadoUbicacion());
				pghRociador.setIdRociador(rociadorDTO.getIdRociador());
				pghRociador.setIdUnidadMedidaTemperatura(rociadorDTO.getIdUnidadMedidaTemperatura());
				if(rociadorDTO.getIdUnidadSupervisada()!=null && rociadorDTO.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null){
					MdiUnidadSupervisada mdiUnidadSupervisada = new MdiUnidadSupervisada();
					mdiUnidadSupervisada.setIdUnidadSupervisada(rociadorDTO.getIdUnidadSupervisada().getIdUnidadSupervisada());
					pghRociador.setIdUnidadSupervisada(mdiUnidadSupervisada);
				}
				if(rociadorDTO.getIdColorBulbo()!=null && rociadorDTO.getIdColorBulbo().getIdMaestroColumna()!=null){
					MdiMaestroColumna mdiMaestroColumna = new MdiMaestroColumna();
					mdiMaestroColumna.setIdMaestroColumna(rociadorDTO.getIdColorBulbo().getIdMaestroColumna());
					pghRociador.setIdColorBulbo(mdiMaestroColumna);
				}
				listaRociador.add(pghRociador);
			}		
		}
		return listaRociador;
	}
	
	
	
	public static PghRociador toPghRociador(RociadorDTO rociadorDTO){
		PghRociador pghRociador = new PghRociador();
		if(rociadorDTO!=null){
			pghRociador.setCantidad(rociadorDTO.getCantidad());
			pghRociador.setFactorK(rociadorDTO.getFactorK());
			pghRociador.setEstado(rociadorDTO.getEstado());
			pghRociador.setMarca(rociadorDTO.getMarca());
			pghRociador.setTemperatura(rociadorDTO.getTemperatura());
			pghRociador.setEstadoUbicacion(rociadorDTO.getEstadoUbicacion());
			pghRociador.setIdRociador(rociadorDTO.getIdRociador());
			pghRociador.setIdUnidadMedidaTemperatura(rociadorDTO.getIdUnidadMedidaTemperatura());
			
			if(rociadorDTO.getIdColorBulbo()!=null && rociadorDTO.getIdColorBulbo().getIdMaestroColumna()!=null){
				MdiMaestroColumna maestroColumna = new MdiMaestroColumna();
				maestroColumna.setIdMaestroColumna(rociadorDTO.getIdColorBulbo().getIdMaestroColumna());
				maestroColumna.setDescripcion(rociadorDTO.getIdColorBulbo().getDescripcion());
				pghRociador.setIdColorBulbo(maestroColumna);
			}
			if(rociadorDTO.getIdTipoUbicacionRociador()!=null && rociadorDTO.getIdTipoUbicacionRociador().getIdMaestroColumna()!=null){
				MdiMaestroColumna maestroColumna = new MdiMaestroColumna();
				maestroColumna.setIdMaestroColumna(rociadorDTO.getIdTipoUbicacionRociador().getIdMaestroColumna());
				maestroColumna.setDescripcion(rociadorDTO.getIdTipoUbicacionRociador().getDescripcion());
				pghRociador.setIdTipoUbicacionRociador(maestroColumna);
			}
			if (rociadorDTO.getIdUnidadSupervisada()!=null && rociadorDTO.getIdUnidadSupervisada().getIdUnidadSupervisada()!=null) {
				MdiUnidadSupervisada unidadSupervisada = new MdiUnidadSupervisada();
				unidadSupervisada.setIdUnidadSupervisada(rociadorDTO.getIdUnidadSupervisada().getIdUnidadSupervisada());
				pghRociador.setIdUnidadSupervisada(unidadSupervisada);
			}
		}
		return pghRociador;
	}
	
	public static List<RociadorDTO> toListRociadorDTO(List<PghRociador> listaRociador){
		List<RociadorDTO> listaRociadorDTOs = new ArrayList<RociadorDTO>();
		RociadorDTO rociadorDTO;
		if(listaRociador!= null){
			for (PghRociador rociador : listaRociador) {
				rociadorDTO = toRociadorTDO(rociador);
				listaRociadorDTOs.add(rociadorDTO);
			}
		}
		return listaRociadorDTOs; 
	}
}
