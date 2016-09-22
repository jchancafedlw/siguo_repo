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
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghIsla;

import java.util.ArrayList;
import java.util.List;

public class IslaBuilder {
    
	/*Convierte Lista PghIsla a Lista de islaDTO*/
	public static List<IslaDTO> toListIslaDTO(List<PghIsla> listaIsla){
		IslaDTO islaDTO;
		List<IslaDTO> listaIslaDTO = new ArrayList<IslaDTO>();
		if (listaIsla !=null && listaIsla.size() >0){
			for(PghIsla isla :listaIsla){
				islaDTO = toIslaDTO(isla);
				listaIslaDTO.add(islaDTO);
			}
		}
		return listaIslaDTO;
	}

	/*Convierte PGH y retorna a DTO*/
	public static IslaDTO toIslaDTO(PghIsla isla){
		IslaDTO islaDTO = new IslaDTO();
		if(isla!=null){
			islaDTO.setIdIsla(isla.getIdIsla());
			islaDTO.setNroSurtidores(isla.getNroSurtidores());
			islaDTO.setNroDispensadores(isla.getNroDispensadores());
			islaDTO.setNroMangueras(isla.getNroMangueras());
			islaDTO.setAtiende(isla.getAtiende());
			islaDTO.setEstado(isla.getEstado());
			if (isla.getRadioGiroLado1() !=null && isla.getRadioGiroLado1().getIdMaestroColumna()!=null){
				MaestroColumnaDTO maestroColumnaTM = new MaestroColumnaDTO();
				maestroColumnaTM.setIdMaestroColumna(isla.getRadioGiroLado1().getIdMaestroColumna());
				maestroColumnaTM.setCodigo(isla.getRadioGiroLado1().getCodigo());
				maestroColumnaTM.setDescripcion(isla.getRadioGiroLado1().getDescripcion());
				maestroColumnaTM.setDominio(isla.getRadioGiroLado1().getDominio());
				maestroColumnaTM.setAplicacion(isla.getRadioGiroLado1().getAplicacion());
				islaDTO.setRadioGiroLado1(maestroColumnaTM);
			}
			if (isla.getIdUnidadMedidaRadLad1() !=null && isla.getIdUnidadMedidaRadLad1().getIdUnidadMedida()!=null){
				UnidadMedidaDTO unidadMedidaDTO = new UnidadMedidaDTO();
				unidadMedidaDTO.setIdUnidadMedida(isla.getIdUnidadMedidaRadLad1().getIdUnidadMedida());
				unidadMedidaDTO.setNombreCorto(isla.getIdUnidadMedidaRadLad1().getAbreviatura());
				unidadMedidaDTO.setNombreLargo(isla.getIdUnidadMedidaRadLad1().getDescripcion());
				unidadMedidaDTO.setEstado(isla.getIdUnidadMedidaRadLad1().getEstado());
				islaDTO.setIdUnidadMedidaRadLad1(unidadMedidaDTO);
			}
			if (isla.getRadioGiroLado2() !=null && isla.getRadioGiroLado2().getIdMaestroColumna()!=null){
				MaestroColumnaDTO maestroColumnaTM = new MaestroColumnaDTO();
				maestroColumnaTM.setIdMaestroColumna(isla.getRadioGiroLado2().getIdMaestroColumna());
				maestroColumnaTM.setCodigo(isla.getRadioGiroLado2().getCodigo());
				maestroColumnaTM.setDescripcion(isla.getRadioGiroLado2().getDescripcion());
				maestroColumnaTM.setDominio(isla.getRadioGiroLado2().getDominio());
				maestroColumnaTM.setAplicacion(isla.getRadioGiroLado2().getAplicacion());
				islaDTO.setRadioGiroLado2(maestroColumnaTM);
			}
			if (isla.getIdUnidadMedidaRadLad2() !=null && isla.getIdUnidadMedidaRadLad2().getIdUnidadMedida()!=null){
				UnidadMedidaDTO unidadMedidaDTO = new UnidadMedidaDTO();
				unidadMedidaDTO.setIdUnidadMedida(isla.getIdUnidadMedidaRadLad2().getIdUnidadMedida());
				unidadMedidaDTO.setNombreCorto(isla.getIdUnidadMedidaRadLad2().getAbreviatura());
				unidadMedidaDTO.setNombreLargo(isla.getIdUnidadMedidaRadLad2().getDescripcion());
				unidadMedidaDTO.setEstado(isla.getIdUnidadMedidaRadLad2().getEstado());
				islaDTO.setIdUnidadMedidaRadLad2(unidadMedidaDTO);
			}
			if(isla.getIdUnidadSupervisada()!=null){
				UnidadSupervisadaDTO unidadDTO = new UnidadSupervisadaDTO();
				unidadDTO.setIdUnidadSupervisada(isla.getIdUnidadSupervisada().getIdUnidadSupervisada());
				unidadDTO.setNombreUnidad(isla.getIdUnidadSupervisada().getNombreUnidad());
				unidadDTO.setIdTipoActividad(isla.getIdUnidadSupervisada().getIdUnidadSupervisada());
				islaDTO.setIdUnidadSupervisada(unidadDTO);
			}
		}
		
		return islaDTO;
	}
	
	/*convierte DTO y retorna PGH*/
	public static PghIsla getPghIsla( IslaDTO isladt){
		PghIsla pgisla = new PghIsla();
		if(isladt!=null){
			pgisla.setIdIsla(isladt.getIdIsla());
			pgisla.setNroSurtidores(isladt.getNroSurtidores());
			pgisla.setNroDispensadores(isladt.getNroDispensadores());
			pgisla.setNroMangueras(isladt.getNroMangueras());
			pgisla.setAtiende(isladt.getAtiende());
			pgisla.setEstado(isladt.getEstado());
			
			if (isladt.getRadioGiroLado1()!=null && isladt.getRadioGiroLado1().getIdMaestroColumna()!=null){
				MdiMaestroColumna maestroColumna = new MdiMaestroColumna();
				maestroColumna.setIdMaestroColumna(isladt.getRadioGiroLado1().getIdMaestroColumna());
				pgisla.setRadioGiroLado1(maestroColumna);
			}
			if (isladt.getIdUnidadMedidaRadLad1()!=null){
				MdiUnidadMedida unidadMedida = new MdiUnidadMedida();
				unidadMedida.setIdUnidadMedida(isladt.getIdUnidadMedidaRadLad1().getIdUnidadMedida());
				pgisla.setIdUnidadMedidaRadLad1(unidadMedida);
			}
			if (isladt.getRadioGiroLado2()!=null && isladt.getRadioGiroLado2().getIdMaestroColumna()!=null){
				MdiMaestroColumna maestroColumna = new MdiMaestroColumna();
				maestroColumna.setIdMaestroColumna(isladt.getRadioGiroLado2().getIdMaestroColumna());
				pgisla.setRadioGiroLado2(maestroColumna);
			}
			if (isladt.getIdUnidadMedidaRadLad2()!=null){
				MdiUnidadMedida unidadMedida = new MdiUnidadMedida();
				unidadMedida.setIdUnidadMedida(isladt.getIdUnidadMedidaRadLad2().getIdUnidadMedida());
				pgisla.setIdUnidadMedidaRadLad2(unidadMedida);
			}
			if (isladt.getIdUnidadSupervisada()!=null){
				MdiUnidadSupervisada mdiunidad = new MdiUnidadSupervisada();
				mdiunidad.setIdUnidadSupervisada(isladt.getIdUnidadSupervisada().getIdUnidadSupervisada());
				mdiunidad.setNombreUnidad(isladt.getIdUnidadSupervisada().getNombreUnidad());
				mdiunidad.setIdTipoActividad(isladt.getIdUnidadSupervisada().getIdTipoActividad());
				pgisla.setIdUnidadSupervisada(mdiunidad);
			}
		}
		
		return pgisla;
	}
	
}