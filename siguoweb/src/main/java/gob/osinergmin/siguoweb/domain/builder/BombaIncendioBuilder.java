/**
* Resumen
* Objeto			: BombaIncendioBuilder.java
* Descripción		: Objeto que transmite datos del domain al DTO.
* PR de Creación	: OSINE_SFS-598-RSIS24.
* Autor				: Víctor Rojas Barboza
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.BombaIncendioDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadMedidaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiUnidadMedida;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghBombaIncendio;
import gob.osinergmin.siguoweb.util.Constantes;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class BombaIncendioBuilder {

	/**
     * Convierte lista PghBombaIncendio a lista de BombaIncendioDTO
     * @param mdiPlacas lista de PghBombaIncendio a convertir
     * @return lista BombaIncendioDTO convertido
     */
	public static List<BombaIncendioDTO> toListBombaDTO(List<PghBombaIncendio> listaBomba){
		BombaIncendioDTO bombaDTO;
		List<BombaIncendioDTO> listaBombaIncendioDTO = new ArrayList<BombaIncendioDTO>();
		if( listaBomba != null  && listaBomba.size() > 0){
			for (PghBombaIncendio bomba : listaBomba) {
				bombaDTO = toBombaDTO(bomba);
				listaBombaIncendioDTO.add(bombaDTO);
			}
		}
		return listaBombaIncendioDTO;
	}
	
	
	public static BombaIncendioDTO toBombaDTO(PghBombaIncendio bomba){
		BombaIncendioDTO bombaIncendioDTO = new BombaIncendioDTO();
		
		bombaIncendioDTO.setIdBombaIncendio(bomba.getIdBombaIncendio());
		bombaIncendioDTO.setCaudalNominal(bomba.getCaudalNominal());
		BigDecimal potencia = bomba.getPotenciaMotor().setScale(2, bomba.getPotenciaMotor().ROUND_CEILING);
		bombaIncendioDTO.setPotenciaMotor(potencia);
		bombaIncendioDTO.setPresionNominal(bomba.getPresionNominal());
		bombaIncendioDTO.setVelocidadMotor(bomba.getVelocidadMotor());
		bombaIncendioDTO.setIdUnidadMedidaCaudal(bomba.getIdUnidadMedidaCaudal());
		bombaIncendioDTO.setIdUnidadMedidaPresion(bomba.getIdUnidadMedidaPresion());
		bombaIncendioDTO.setIdUnidadMedidaVelocidad(bomba.getIdUnidadMedidaVelocidad());
		bombaIncendioDTO.setMarcaMotor(bomba.getMarcaMotor());
		bombaIncendioDTO.setCertificacionMotor(bomba.getCertificacionMotor());
		bombaIncendioDTO.setMarcaBomba(bomba.getMarcaBomba());
		bombaIncendioDTO.setCertificacionBomba(bomba.getCertificacionBomba());
		
		if( bomba.getIdUnidadMedidaPotencia() != null ){
			UnidadMedidaDTO unidadMedidaDTO = new UnidadMedidaDTO();
			unidadMedidaDTO.setNombreCorto(bomba.getIdUnidadMedidaPotencia().getAbreviatura());
			unidadMedidaDTO.setNombreLargo(bomba.getIdUnidadMedidaPotencia().getDescripcion());
			unidadMedidaDTO.setEstado(bomba.getIdUnidadMedidaPotencia().getEstado());
			unidadMedidaDTO.setIdUnidadMedida(bomba.getIdUnidadMedidaPotencia().getIdUnidadMedida());
			
			bombaIncendioDTO.setIdUnidadMedidaPotencia(unidadMedidaDTO);
		}
		
		if( bomba.getPotenciaMotor()!=null && bomba.getIdUnidadMedidaPotencia()!=null ){
			potencia = bomba.getPotenciaMotor().setScale(2, bomba.getPotenciaMotor().ROUND_CEILING);
			bombaIncendioDTO.setPotenciaMotorUnidad(potencia + Constantes.ESPACIO +bomba.getIdUnidadMedidaPotencia().getAbreviatura());
		}
		
		if( bomba.getIdTipoBomba()!=null){
			MaestroColumnaDTO maestroColumnaTB = new MaestroColumnaDTO();
			maestroColumnaTB.setIdMaestroColumna(bomba.getIdTipoBomba().getIdMaestroColumna());
			maestroColumnaTB.setCodigo(bomba.getIdTipoBomba().getCodigo());
			maestroColumnaTB.setDescripcion(bomba.getIdTipoBomba().getDescripcion());
			maestroColumnaTB.setDominio(bomba.getIdTipoBomba().getDominio());
			maestroColumnaTB.setAplicacion(bomba.getIdTipoBomba().getAplicacion());
			
			bombaIncendioDTO.setIdTipoBomba(maestroColumnaTB);
		}
		if( bomba.getIdTipoMotor() != null){
			MaestroColumnaDTO maestroColumnaTM = new MaestroColumnaDTO();
			maestroColumnaTM.setIdMaestroColumna(bomba.getIdTipoMotor().getIdMaestroColumna());
			maestroColumnaTM.setCodigo(bomba.getIdTipoMotor().getCodigo());
			maestroColumnaTM.setDescripcion(bomba.getIdTipoMotor().getDescripcion());
			maestroColumnaTM.setDominio(bomba.getIdTipoMotor().getDominio());
			maestroColumnaTM.setAplicacion(bomba.getIdTipoMotor().getAplicacion());
			
			bombaIncendioDTO.setIdTipoMotor(maestroColumnaTM);
		}
		
		if(bomba.getIdUnidadSupervisada()!=null){
			UnidadSupervisadaDTO maestroUnidad = new UnidadSupervisadaDTO();
			maestroUnidad.setIdUnidadSupervisada(bomba.getIdUnidadSupervisada().getIdUnidadSupervisada());
			maestroUnidad.setNombreUnidad(bomba.getIdUnidadSupervisada().getNombreUnidad());
			maestroUnidad.setIdTipoActividad(bomba.getIdUnidadSupervisada().getIdUnidadSupervisada());
			
			bombaIncendioDTO.setIdUnidadSupervisada(maestroUnidad);
		}
		
		return bombaIncendioDTO;
	}
	
	
	/**
     * Convierte PghBombaIncendio a BombaIncendioDTO
     * @param pghBombaIncendio PghBombaIncendio a convertir
     * @return BombaIncendioDTO convertido
     */
	public static PghBombaIncendio toPghBomba( BombaIncendioDTO bomba){
		PghBombaIncendio bombaIncendio =  new PghBombaIncendio();
		BigDecimal potencia = bomba.getPotenciaMotor().setScale(2, bomba.getPotenciaMotor().ROUND_CEILING);
		if( bomba != null){
			bombaIncendio.setIdBombaIncendio(bomba.getIdBombaIncendio());
			bombaIncendio.setCaudalNominal(bomba.getCaudalNominal());
			bombaIncendio.setPresionNominal(bomba.getPresionNominal());
			bombaIncendio.setVelocidadMotor(bomba.getVelocidadMotor());
			bombaIncendio.setPotenciaMotor(potencia);
			bombaIncendio.setEstado(bomba.getEstado());
			bombaIncendio.setMarcaBomba(bomba.getMarcaBomba());
			bombaIncendio.setCertificacionBomba(bomba.getCertificacionBomba());
			bombaIncendio.setMarcaMotor(bomba.getMarcaMotor());
			bombaIncendio.setCertificacionMotor(bomba.getCertificacionMotor());
			
			if(bomba.getIdTipoBomba()!=null){
				MdiMaestroColumna maestroColumna = new MdiMaestroColumna();
				maestroColumna.setIdMaestroColumna(bomba.getIdTipoBomba().getIdMaestroColumna());
				maestroColumna.setCodigo(bomba.getIdTipoBomba().getCodigo());
				maestroColumna.setDescripcion(bomba.getIdTipoBomba().getDescripcion());
				maestroColumna.setDominio(bomba.getIdTipoBomba().getDominio());
				maestroColumna.setAplicacion(bomba.getIdTipoBomba().getAplicacion());
				
				bombaIncendio.setIdTipoBomba(maestroColumna);
			}
			if (bomba.getIdTipoMotor()!= null) {
				MdiMaestroColumna maestroColumna = new MdiMaestroColumna();
				maestroColumna.setIdMaestroColumna(bomba.getIdTipoMotor().getIdMaestroColumna());
				maestroColumna.setCodigo(bomba.getIdTipoMotor().getCodigo());
				maestroColumna.setDescripcion(bomba.getIdTipoMotor().getDescripcion());
				maestroColumna.setDominio(bomba.getIdTipoMotor().getDominio());
				maestroColumna.setAplicacion(bomba.getIdTipoMotor().getAplicacion());
				
				bombaIncendio.setIdTipoMotor(maestroColumna);
			}
			
			if (bomba.getIdUnidadMedidaPotencia()!=null) {
				MdiUnidadMedida unidadMedida = new MdiUnidadMedida();
				unidadMedida.setIdUnidadMedida(bomba.getIdUnidadMedidaPotencia().getIdUnidadMedida());
				unidadMedida.setAbreviatura(bomba.getIdUnidadMedidaPotencia().getNombreCorto());
				unidadMedida.setDescripcion(bomba.getIdUnidadMedidaPotencia().getNombreLargo());
				unidadMedida.setEstado(bomba.getIdUnidadMedidaPotencia().getEstado());
				
				bombaIncendio.setIdUnidadMedidaPotencia(unidadMedida);
			}
			
			  if(bomba.getIdUnidadSupervisada()!=null){
		            MdiUnidadSupervisada maestroUnidad=new MdiUnidadSupervisada();
		            maestroUnidad.setIdUnidadSupervisada(bomba.getIdUnidadSupervisada().getIdUnidadSupervisada());
		            maestroUnidad.setNombreUnidad(bomba.getIdUnidadSupervisada().getNombreUnidad());
		            maestroUnidad.setIdTipoActividad(bomba.getIdUnidadSupervisada().getIdTipoActividad());
		            
		            bombaIncendio.setIdUnidadSupervisada(maestroUnidad);
		        }
		}
		return bombaIncendio;
	}

}
