/**
* Resumen                        
* Objeto                 : AlmacenamientoAguaBuilder.java
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de AlmacenamientoAgua.
* Fecha de Creación      : 15/08/2016.
* PR de Creación         : OSINE_SFS-598. RSIS28
* Autor                  : Víctor Rojas
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
package gob.osinergmin.siguoweb.domain.builder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoAguaDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghAlmacenamientoAgua;

public class AlmacenamientoAguaBuilder {
	
	private final static Logger LOG = LoggerFactory.getLogger(AlmacenamientoAguaBuilder.class);

	public static AlmacenamientoAguaDTO toAlmacenamientoAguaDTO(PghAlmacenamientoAgua pghAlmacenamientoAgua){
		AlmacenamientoAguaDTO almacenamientoAguaDTO = new AlmacenamientoAguaDTO();
		try {
			BigDecimal capacidad = pghAlmacenamientoAgua.getCapacidadAlmacenamiento().setScale(2,pghAlmacenamientoAgua.getCapacidadAlmacenamiento().ROUND_CEILING);
			almacenamientoAguaDTO.setCapacidadAlmacenamiento(capacidad);
			almacenamientoAguaDTO.setEstado(pghAlmacenamientoAgua.getEstado());
			almacenamientoAguaDTO.setIdAlmacenamientoAgua(pghAlmacenamientoAgua.getIdAlmacenamientoAgua());
			almacenamientoAguaDTO.setIdUnidadMedidaAlmaAgua(pghAlmacenamientoAgua.getIdUnidadMedidaAlmaAgua());
			
			if(pghAlmacenamientoAgua.getIdTipoMaterial()!=  null){
				MaestroColumnaDTO  maestroColumna = new MaestroColumnaDTO();
				maestroColumna.setCodigo(pghAlmacenamientoAgua.getIdTipoMaterial().getCodigo());
				maestroColumna.setAplicacion(pghAlmacenamientoAgua.getIdTipoMaterial().getAplicacion());
				maestroColumna.setDescripcion(pghAlmacenamientoAgua.getIdTipoMaterial().getDescripcion());
				maestroColumna.setDominio(pghAlmacenamientoAgua.getIdTipoMaterial().getDominio());
				maestroColumna.setIdMaestroColumna(pghAlmacenamientoAgua.getIdTipoMaterial().getIdMaestroColumna());
			    
				almacenamientoAguaDTO.setIdTipoMaterial(maestroColumna);
				
			}
				
			if ( pghAlmacenamientoAgua.getIdUnidadSupervisada() != null) {
				UnidadSupervisadaDTO unidadSupervisadaDTO = new UnidadSupervisadaDTO();
				unidadSupervisadaDTO.setIdUnidadSupervisada(pghAlmacenamientoAgua.getIdUnidadSupervisada().getIdUnidadSupervisada());
			
				almacenamientoAguaDTO.setIdUnidadSupervisada(unidadSupervisadaDTO);
			}
		} catch (Exception e) {
			LOG.error("Error en toAlmacenamientoAguaDTO ", e.getMessage());
		}
		
		
		return almacenamientoAguaDTO;
	}
	
	public static PghAlmacenamientoAgua toAlmacenamientoPgh(AlmacenamientoAguaDTO almacenamientoAguaDTO){
		PghAlmacenamientoAgua pghAlmacenamientoAgua = new PghAlmacenamientoAgua();
		
		pghAlmacenamientoAgua.setIdAlmacenamientoAgua(almacenamientoAguaDTO.getIdAlmacenamientoAgua());
		pghAlmacenamientoAgua.setEstado(almacenamientoAguaDTO.getEstado());
		pghAlmacenamientoAgua.setCapacidadAlmacenamiento(almacenamientoAguaDTO.getCapacidadAlmacenamiento());
		pghAlmacenamientoAgua.setIdUnidadMedidaAlmaAgua(almacenamientoAguaDTO.getIdUnidadMedidaAlmaAgua());
		
		if( almacenamientoAguaDTO.getIdTipoMaterial()!=null){
			MdiMaestroColumna maestroColumna = new MdiMaestroColumna();
			maestroColumna.setAplicacion(almacenamientoAguaDTO.getIdTipoMaterial().getAplicacion());
			maestroColumna.setDescripcion(almacenamientoAguaDTO.getIdTipoMaterial().getDescripcion());
			maestroColumna.setDominio(almacenamientoAguaDTO.getIdTipoMaterial().getDominio());
			maestroColumna.setEstado(almacenamientoAguaDTO.getIdTipoMaterial().getEstado());
			maestroColumna.setCodigo(almacenamientoAguaDTO.getIdTipoMaterial().getCodigo());
			maestroColumna.setIdMaestroColumna(almacenamientoAguaDTO.getIdTipoMaterial().getIdMaestroColumna());
			
			pghAlmacenamientoAgua.setIdTipoMaterial(maestroColumna);
		}
		
		if ( almacenamientoAguaDTO.getIdUnidadSupervisada()!=null) {
			MdiUnidadSupervisada mdiUnidadSupervisada = new MdiUnidadSupervisada();
			mdiUnidadSupervisada.setIdUnidadSupervisada(almacenamientoAguaDTO.getIdUnidadSupervisada().getIdUnidadSupervisada());
			pghAlmacenamientoAgua.setIdUnidadSupervisada(mdiUnidadSupervisada);
		}
		
		return pghAlmacenamientoAgua;
	}
	
	
	public static List<AlmacenamientoAguaDTO> toListAlmacenamientoDTO(List<PghAlmacenamientoAgua> listaAlmacenamientoAgua){
		List<AlmacenamientoAguaDTO> listaAlmacenamientoAguaDTO = new ArrayList<AlmacenamientoAguaDTO>();
		AlmacenamientoAguaDTO almacenamientoAguaDTO;
		if( listaAlmacenamientoAgua != null && listaAlmacenamientoAgua.size()>0){
			for (PghAlmacenamientoAgua pghAlmacenamientoAgua : listaAlmacenamientoAgua) {
				almacenamientoAguaDTO = toAlmacenamientoAguaDTO(pghAlmacenamientoAgua);
				listaAlmacenamientoAguaDTO.add(almacenamientoAguaDTO);
			}	
		}
		return listaAlmacenamientoAguaDTO;
	}
	
}
