/**
* Resumen
* Objeto			: IslaBuilder.java
* Descripción		: Objeto que transmite datos del domain al DTO.
* PR de Creación	: OSINE_SFS-598-RSIS15.
* Autor				: Walter Albites Azarte.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.IslaDTO;
import gob.osinergmin.mdicommon.domain.dto.DetalleIslaDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghIsla;
import gob.osinergmin.siguoweb.domain.PghDetalleIsla;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class DetalleIslaBuilder {
    
	/*convierte a Lista DTO */
	public static List<DetalleIslaDTO> getDetalleIslaDTOList(List<PghDetalleIsla> listadetalle) {
        List<DetalleIslaDTO> listaDetalleIslaDTO = new ArrayList<DetalleIslaDTO>();
        if(!CollectionUtils.isEmpty(listadetalle)) {
            DetalleIslaDTO detalleIslaDTO = null;
            for(PghDetalleIsla detalle : listadetalle) {
            	detalleIslaDTO = toDetalleIslaDTO(detalle);
            	listaDetalleIslaDTO.add(detalleIslaDTO);
            }
        }
        return listaDetalleIslaDTO;
    }
	
	
	
	/*Convierte Lista PghIsla a Lista de islaDTO*/
	public static List<DetalleIslaDTO> toListDetalleIslaDTO(List<PghDetalleIsla> listaDetalle){
		DetalleIslaDTO detalleislaDTO;
		List<DetalleIslaDTO> listaDetalleIslaDTO = new ArrayList<DetalleIslaDTO>();
		if(listaDetalle!=null){
			if (listaDetalle !=null && listaDetalle.size() >0){
				for(PghDetalleIsla detalle :listaDetalle){
					detalleislaDTO = toDetalleIslaDTO(detalle);
					listaDetalleIslaDTO.add(detalleislaDTO);
				}
			}
		}
		return listaDetalleIslaDTO;
	}

	/*Convierte PGH y retorna a DTO*/
	public static DetalleIslaDTO toDetalleIslaDTO(PghDetalleIsla detalle){
		DetalleIslaDTO detalleislaDTO = new DetalleIslaDTO();
		if(detalle!=null){
				if(detalle.getIdDetalleIsla()!=null){
					detalleislaDTO.setIdDetalleIsla(detalle.getIdDetalleIsla());
				}
				detalleislaDTO.setIdDetalleIsla(detalle.getIdDetalleIsla());
				detalleislaDTO.setEstadoElectrico(detalle.getEstadoElectrico());
				detalleislaDTO.setEstadoMecanico(detalle.getEstadoMecanico());
				detalleislaDTO.setEstado(detalle.getEstado());
				detalleislaDTO.setNroManguerasLado1(detalle.getNroManguerasLado1());
				detalleislaDTO.setNroManguerasLado2(detalle.getNroManguerasLado2());
				detalleislaDTO.setNumero(detalle.getNumero());
				detalleislaDTO.setModelo(detalle.getModelo());
				detalleislaDTO.setSerie(detalle.getSerie());
				detalleislaDTO.setMarca(detalle.getMarca());
				if(detalle.getIdIsla() !=null && detalle.getIdIsla().getIdIsla() !=null){
					IslaDTO islaDTOTM = new IslaDTO();
					islaDTOTM.setIdIsla(detalle.getIdIsla().getIdIsla());
					detalleislaDTO.setIdIsla(islaDTOTM);
				}
				if(detalle.getTipoDespacho() !=null && detalle.getTipoDespacho().getIdMaestroColumna()!=null){
					MaestroColumnaDTO maestroTM = new MaestroColumnaDTO();
					maestroTM.setIdMaestroColumna(detalle.getTipoDespacho().getIdMaestroColumna());
					maestroTM.setDescripcion(detalle.getTipoDespacho().getDescripcion());
					detalleislaDTO.setTipoDespacho(maestroTM);
				}
		}
		return detalleislaDTO;
	}
	
	/*convierte DTO y retorna PGH*/
	public static PghDetalleIsla getPghDetalleIsla(DetalleIslaDTO detalleisladt){
		PghDetalleIsla pgdetalleisla = new PghDetalleIsla();
		if(detalleisladt!=null){
			pgdetalleisla.setIdDetalleIsla(detalleisladt.getIdDetalleIsla());
			pgdetalleisla.setEstadoElectrico(detalleisladt.getEstadoElectrico());
			pgdetalleisla.setEstadoMecanico(detalleisladt.getEstadoMecanico());
			if(detalleisladt.getNroManguerasLado1()!=null){
				pgdetalleisla.setNroManguerasLado1(detalleisladt.getNroManguerasLado1());
			}else{
				pgdetalleisla.setNroManguerasLado1(new Long(0));
			}
			if(detalleisladt.getNroManguerasLado2()!=null){
				pgdetalleisla.setNroManguerasLado2(detalleisladt.getNroManguerasLado2());
			}else{
				pgdetalleisla.setNroManguerasLado2(new Long(0));
			}
			
			pgdetalleisla.setEstado(detalleisladt.getEstado());
			pgdetalleisla.setNumero(detalleisladt.getNumero());
			if(detalleisladt.getIdIsla()!=null && detalleisladt.getIdIsla().getIdIsla()!=null){
				PghIsla isla = new PghIsla();
				isla.setIdIsla(detalleisladt.getIdIsla().getIdIsla());
				pgdetalleisla.setIdIsla(isla);
			}
			if(detalleisladt.getTipoDespacho()!=null && detalleisladt.getTipoDespacho().getIdMaestroColumna()!=null){
				MdiMaestroColumna maestro = new MdiMaestroColumna();
				maestro.setIdMaestroColumna(detalleisladt.getTipoDespacho().getIdMaestroColumna());
				maestro.setDescripcion(detalleisladt.getTipoDespacho().getDescripcion());
				pgdetalleisla.setTipoDespacho(maestro);
			}
			pgdetalleisla.setModelo(detalleisladt.getModelo());
			pgdetalleisla.setSerie(detalleisladt.getSerie());
			pgdetalleisla.setMarca(detalleisladt.getMarca());
		}
		return pgdetalleisla;
	}
	
}