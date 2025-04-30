package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.domain.PghAlmacenamientoHermTemp;
import gob.osinergmin.siguoweb.domain.PghAlmacenamientoTemp;
import gob.osinergmin.siguoweb.domain.PghCilindroGnc;
import gob.osinergmin.siguoweb.domain.PghCilindroGncTmp;
import gob.osinergmin.siguoweb.domain.PghCompartimiento;
import gob.osinergmin.siguoweb.domain.PghCompartimientoHermTemp;
import gob.osinergmin.siguoweb.domain.PghCompartimientoTemp;
import gob.osinergmin.siguoweb.dto.AlmacenamientoHerTempDTO;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

/**
 * Convierte de PghAlmacenamiento a AlmacenamientoViewDTO y viceversa
 * @author eortiz
 *
 */
public class AlmacenamientoBuilder {
	
	private static final Logger log = LoggerFactory.getLogger(AlmacenamientoBuilder.class);
	
	/* OSINE_SFS-598 - RSIS 11 - Inicio */
	public static List<AlmacenamientoDTO> toListAlmacenamientoDto(List<PghAlmacenamiento> listaAlmacenamiento){
		AlmacenamientoDTO almacenamientoDTO;
		List<AlmacenamientoDTO> retorno = new ArrayList<AlmacenamientoDTO>();
	    if(listaAlmacenamiento != null){
	    	for (PghAlmacenamiento maestro : listaAlmacenamiento) {
	    		almacenamientoDTO = toAlmacenamientoDto(maestro);
                retorno.add(almacenamientoDTO);
            }
	    }
	    return retorno;
	}
	
	public static List<AlmacenamientoHerTempDTO> toListAlmacenamientoTempDto(List<PghAlmacenamientoHermTemp> listaAlmacenamiento){
		AlmacenamientoHerTempDTO almacenamientoTempDTO;
		List<AlmacenamientoHerTempDTO> retorno = new ArrayList<AlmacenamientoHerTempDTO>();
	    if(listaAlmacenamiento != null){
	    	for (PghAlmacenamientoHermTemp maestro : listaAlmacenamiento) {
	    		almacenamientoTempDTO = toAlmacenamientoTempDto(maestro);
                retorno.add(almacenamientoTempDTO);
            }
	    }
	    return retorno;
	}
	
	public static AlmacenamientoDTO toAlmacenamientoDto(PghAlmacenamiento almacenamientoPgh){
		AlmacenamientoDTO almacenamiento = null;
		if(almacenamientoPgh!=null){
			almacenamiento = new AlmacenamientoDTO();
			almacenamiento.setIdAlmacenamiento(almacenamientoPgh.getIdAlmacenamiento());
			almacenamiento.setCapacidad(almacenamientoPgh.getCapacidad());
			almacenamiento.setNumero(almacenamientoPgh.getNumero());
			almacenamiento.setSistemaRecVapores(almacenamientoPgh.getSistemaRecVapores());			
			almacenamiento.setIdUnidadSupervisada(almacenamientoPgh.getIdUnidadSupervisada());
			almacenamiento.setAnioFabricacion(almacenamientoPgh.getAnioFabricacion());
			almacenamiento.setNumeroSerie(almacenamientoPgh.getNumeroSerie());
			almacenamiento.setObservaciones(almacenamientoPgh.getObservaciones());
			almacenamiento.setEstado(almacenamientoPgh.getEstado());
			almacenamiento.setTipo(almacenamientoPgh.getTipo());
			if(almacenamientoPgh.getIdMesFabricacion()!=null){
				MaestroColumnaDTO maestro = new MaestroColumnaDTO();
				maestro.setIdMaestroColumna(almacenamientoPgh.getIdMesFabricacion().getIdMaestroColumna());
				maestro.setDescripcion(almacenamientoPgh.getIdMesFabricacion().getDescripcion());
				maestro.setCodigo(almacenamientoPgh.getIdMesFabricacion().getCodigo());
				maestro.setDominio(almacenamientoPgh.getIdMesFabricacion().getDominio());
				almacenamiento.setIdMesFabricacion(maestro);
			}
			almacenamiento.setLongitud(almacenamientoPgh.getLongitud());
			almacenamiento.setIdUnidadMedidaLongitud(almacenamientoPgh.getIdUnidadMedidaLongitud());
			almacenamiento.setDiametro(almacenamientoPgh.getDiametro());
			almacenamiento.setIdUnidadMedidaDiametro(almacenamientoPgh.getIdUnidadMedidaDiametro());
			almacenamiento.setIdUbicacionTanque(almacenamientoPgh.getIdUbicacionTanque());

			if(almacenamientoPgh.getPghCompartimientoList()!=null && almacenamientoPgh.getPghCompartimientoList().size()>0){
				long contador=0L;
				String abreviatura = "";
				for(PghCompartimiento compartimientoPgh :  almacenamientoPgh.getPghCompartimientoList()){
					if(compartimientoPgh.getEstado().equals(Constantes.CONSTANTE_ACTIVO) && compartimientoPgh.getCapacidad()!=null){
						if(contador==0L){
							abreviatura=compartimientoPgh.getIdUnidMediCompartimiento().getAbreviatura();
						}
						contador++;
					}
				}
				almacenamiento.setCantidadCompartimientos(contador);
				almacenamiento.setCapacidadAlmacenamientoGrilla(almacenamientoPgh.getCapacidad()+" "+abreviatura);
			}else{
				almacenamiento.setCantidadCompartimientos(0L);
				almacenamiento.setCapacidadAlmacenamientoGrilla("0");
			}
			almacenamiento.setCapacidad(almacenamientoPgh.getCapacidad());
			
			// REQF-002 - BITMINDS - Inicio
			almacenamiento.setFechaInstalacion(almacenamientoPgh.getFechaInstalacion());
			almacenamiento.setNombreFabricante(almacenamientoPgh.getNombreFabricante());
			almacenamiento.setIdTipoTanque(almacenamientoPgh.getIdTipoTanque());
			almacenamiento.setEjeMayor(almacenamientoPgh.getEjeMayor());
			almacenamiento.setIdUnidadEjeMayor(almacenamientoPgh.getIdUnidadEjeMayor());
			almacenamiento.setEjeMenor(almacenamientoPgh.getEjeMenor());
			almacenamiento.setIdUnidadEjeMenor(almacenamientoPgh.getIdUnidadEjeMenor());
			almacenamiento.setProfundidad(almacenamientoPgh.getProfundidad());
			almacenamiento.setIdUnidadProfundidad(almacenamientoPgh.getIdUnidadProfundidad());
			almacenamiento.setLado(almacenamientoPgh.getLado());
			almacenamiento.setIdUnidadLado(almacenamientoPgh.getIdUnidadLado());
			almacenamiento.setAlto(almacenamientoPgh.getAlto());
			almacenamiento.setIdUnidadAlto(almacenamientoPgh.getIdUnidadAlto());
			almacenamiento.setAncho(almacenamientoPgh.getAncho());
			almacenamiento.setIdUnidadAncho(almacenamientoPgh.getIdUnidadAncho());
			almacenamiento.setIdMaterial(almacenamientoPgh.getIdMaterial());
			almacenamiento.setEspesor(almacenamientoPgh.getEspesor());
			almacenamiento.setIdUnidadEspesor(almacenamientoPgh.getIdUnidadEspesor());
			almacenamiento.setIdPared(almacenamientoPgh.getIdPared());
			almacenamiento.setProteccionPintura(almacenamientoPgh.getProteccionPintura());
			almacenamiento.setProteccionCatodica(almacenamientoPgh.getProteccionCatodica());
			almacenamiento.setProteccionRevestimiento(almacenamientoPgh.getProteccionRevestimiento());
			almacenamiento.setTuberiaEnterrada(almacenamientoPgh.getTuberiaEnterrada());
			if (almacenamiento.getIdMesFabricacion() != null && almacenamiento.getAnioFabricacion() != null) {
                almacenamiento.setMesAnioFabricacion(almacenamiento.getIdMesFabricacion().getCodigo() + " - " + almacenamiento.getAnioFabricacion());
            }
            if (almacenamientoPgh.getIdTipoEstado() != null) {
				MaestroColumnaDTO maestroColumnaDto01 = new MaestroColumnaDTO();
				maestroColumnaDto01.setIdMaestroColumna(almacenamientoPgh.getIdTipoEstado().getIdMaestroColumna());
				maestroColumnaDto01.setCodigo(almacenamientoPgh.getIdTipoEstado().getCodigo());
				maestroColumnaDto01.setDescripcion(almacenamientoPgh.getIdTipoEstado().getDescripcion());
				maestroColumnaDto01.setDominio(almacenamientoPgh.getIdTipoEstado().getDominio());
				almacenamiento.setIdTipoEstado(maestroColumnaDto01);
			}
			// REQF-002 - BITMINDS - Fin
		}
		return almacenamiento;
	}
	
	public static AlmacenamientoHerTempDTO toAlmacenamientoTempDto(PghAlmacenamientoHermTemp almacenamientoPgh){
		AlmacenamientoHerTempDTO almacenamiento = null;
		if(almacenamientoPgh!=null){
			almacenamiento = new AlmacenamientoHerTempDTO();
			almacenamiento.setIdItem(almacenamientoPgh.getIdItem());
			almacenamiento.setIdAlmacenamiento(almacenamientoPgh.getIdAlmacenamiento());
			almacenamiento.setCapacidad(almacenamientoPgh.getCapacidad());
			almacenamiento.setNumero(almacenamientoPgh.getNumero());
			//almacenamiento.setSistemaRecVapores(almacenamientoPgh.getSistemaRecVapores());			
			almacenamiento.setIdUnidadSupervisadaTemp(almacenamientoPgh.getIdUnidadSupervisada());
			almacenamiento.setAnioFabricacion(almacenamientoPgh.getAnioFabricacion());
			almacenamiento.setNumeroSerie(almacenamientoPgh.getNumeroSerie());
			//almacenamiento.setObservaciones(almacenamientoPgh.getObservaciones());
			almacenamiento.setEstado(almacenamientoPgh.getEstado());
			almacenamiento.setTipoTanque(almacenamientoPgh.getTipo());
			if(almacenamientoPgh.getIdMesFabricacion()!=null){
				MaestroColumnaDTO maestro = new MaestroColumnaDTO();
				maestro.setIdMaestroColumna(almacenamientoPgh.getIdMesFabricacion().getIdMaestroColumna());
				maestro.setDescripcion(almacenamientoPgh.getIdMesFabricacion().getDescripcion());
				maestro.setCodigo(almacenamientoPgh.getIdMesFabricacion().getCodigo());
				maestro.setDominio(almacenamientoPgh.getIdMesFabricacion().getDominio());
				almacenamiento.setIdMesFabricacion(maestro);
			}
			almacenamiento.setLongitud(almacenamientoPgh.getLongitud());
			almacenamiento.setIdUnidadMedidaLongitud(almacenamientoPgh.getIdUnidadMedidaLongitud());
			almacenamiento.setDiametro(almacenamientoPgh.getDiametro());
			almacenamiento.setIdUnidadMedidaDiametro(almacenamientoPgh.getIdUnidadMedidaDiametro());
			almacenamiento.setIdUbicacionTanque(almacenamientoPgh.getIdUbicacionTanque());

			if(almacenamientoPgh.getPghCompartimientoListTemp()!=null && almacenamientoPgh.getPghCompartimientoListTemp().size()>0){
				long contador=0L;
				String abreviatura = "";
				
				for(PghCompartimientoHermTemp compartimientoPgh :  almacenamientoPgh.getPghCompartimientoListTemp()){
					if(compartimientoPgh.getEstado().equals(Constantes.CONSTANTE_ESTADO_ACTIVO) && compartimientoPgh.getCapacidad()!=null){
						if(contador==0L){
							abreviatura=compartimientoPgh.getIdUnidMediCompartimiento().getAbreviatura();
						}
						contador++;
					}
				}
				almacenamiento.setTotalCompartimiento((int) contador);
				almacenamiento.setCapacidadAlmacenamientoGrilla(almacenamientoPgh.getCapacidad()+" "+abreviatura);
			}else{
				almacenamiento.setTotalCompartimiento((int) 0L);
				almacenamiento.setCapacidadAlmacenamientoGrilla("0");
			}
			almacenamiento.setCapacidadTotal(almacenamientoPgh.getCapacidad());
			
			// REQF-002 - BITMINDS - Inicio
			almacenamiento.setFechaInstalacion(almacenamientoPgh.getFechaInstalacion());
			almacenamiento.setNombreFabricante(almacenamientoPgh.getNombreFabricante());
			almacenamiento.setIdTipoTanque(almacenamientoPgh.getIdTipoTanque());
			almacenamiento.setEjeMayor(almacenamientoPgh.getEjeMayor());
			almacenamiento.setIdUnidadEjeMayor(almacenamientoPgh.getIdUnidadEjeMayor());
			almacenamiento.setEjeMenor(almacenamientoPgh.getEjeMenor());
			almacenamiento.setIdUnidadEjeMenor(almacenamientoPgh.getIdUnidadEjeMenor());
			almacenamiento.setProfundidad(almacenamientoPgh.getProfundidad());
			almacenamiento.setIdUnidadProfundidad(almacenamientoPgh.getIdUnidadProfundidad());
			almacenamiento.setLado(almacenamientoPgh.getLado());
			almacenamiento.setIdUnidadLado(almacenamientoPgh.getIdUnidadLado());
			almacenamiento.setAlto(almacenamientoPgh.getAlto());
			almacenamiento.setIdUnidadAlto(almacenamientoPgh.getIdUnidadAlto());
			almacenamiento.setAncho(almacenamientoPgh.getAncho());
			almacenamiento.setIdUnidadAncho(almacenamientoPgh.getIdUnidadAncho());
			almacenamiento.setIdMaterial(almacenamientoPgh.getIdMaterial());
			almacenamiento.setEspesor(almacenamientoPgh.getEspesor());
			almacenamiento.setIdUnidadEspesor(almacenamientoPgh.getIdUnidadEspesor());
			almacenamiento.setIdPared(almacenamientoPgh.getIdPared());
			almacenamiento.setProteccionPintura(almacenamientoPgh.getProteccionPintura());
			almacenamiento.setProteccionCatodica(almacenamientoPgh.getProteccionCatodica());
			almacenamiento.setProteccionRevestimiento(almacenamientoPgh.getProteccionRevestimiento());
			almacenamiento.setTuberiaEnterrada(almacenamientoPgh.getTuberiaEnterrada());
			if (almacenamiento.getIdMesFabricacion() != null && almacenamiento.getAnioFabricacion() != null) {
                almacenamiento.setMesFabricacion(almacenamiento.getIdMesFabricacion().getCodigo() + " - " + almacenamiento.getAnioFabricacion());
            }
            if (almacenamientoPgh.getIdTipoEstado() != null) {
				MdiMaestroColumna maestroColumnaDto01 = new MdiMaestroColumna();
				maestroColumnaDto01.setIdMaestroColumna(almacenamientoPgh.getIdTipoEstado().getIdMaestroColumna());
				maestroColumnaDto01.setCodigo(almacenamientoPgh.getIdTipoEstado().getCodigo());
				maestroColumnaDto01.setDescripcion(almacenamientoPgh.getIdTipoEstado().getDescripcion());
				maestroColumnaDto01.setDominio(almacenamientoPgh.getIdTipoEstado().getDominio());
				almacenamiento.setIdTipoEstado(maestroColumnaDto01);
			}
			// REQF-002 - BITMINDS - Fin
		}
		return almacenamiento;
	}
	
	public static PghAlmacenamiento getPghAlmacenamientoUptTemp(AlmacenamientoHerTempDTO almacenamientoDTO){
		PghAlmacenamiento almacenamiento = null;
		if(almacenamientoDTO!=null){
			almacenamiento = new PghAlmacenamiento();

			if (almacenamientoDTO.getIdAlmacenamiento() != null) {
				almacenamiento.setIdAlmacenamiento(almacenamientoDTO.getIdAlmacenamiento());
			}
			almacenamiento.setCapacidad(almacenamientoDTO.getCapacidad());
			if (almacenamientoDTO.getNumero() != null) {
				almacenamiento.setNumero(almacenamientoDTO.getNumero());
			}
			if (almacenamientoDTO.getSistemaRecVapores() != null) {
				almacenamiento.setSistemaRecVapores(almacenamientoDTO.getSistemaRecVapores());
			}
			almacenamiento.setIdUnidadSupervisada(almacenamientoDTO.getIdUnidadSupervisada());
			if (almacenamientoDTO.getAnioFabricacion() != null) {
				almacenamiento.setAnioFabricacion(almacenamientoDTO.getAnioFabricacion());
			}
			if (almacenamientoDTO.getObservaciones() != null) {
				almacenamiento.setObservaciones(almacenamientoDTO.getObservaciones());
			}
			almacenamiento.setEstado(almacenamientoDTO.getEstado());
			if (almacenamientoDTO.getTipo() != null) {
				almacenamiento.setTipo(almacenamientoDTO.getTipo());
			}
			if(almacenamientoDTO.getIdMesFabricacion().getIdMaestroColumna() != null) {
				MdiMaestroColumna maestro = new MdiMaestroColumna();
				maestro.setIdMaestroColumna(almacenamientoDTO.getIdMesFabricacion().getIdMaestroColumna());
				maestro.setDescripcion(almacenamientoDTO.getIdMesFabricacion().getDescripcion());
				maestro.setCodigo(almacenamientoDTO.getIdMesFabricacion().getCodigo());
				maestro.setDominio(almacenamientoDTO.getIdMesFabricacion().getDominio());
				almacenamiento.setIdMesFabricacion(maestro);
			}
			if (almacenamientoDTO.getLongitud() != null) {
				almacenamiento.setLongitud(almacenamientoDTO.getLongitud());
			}
			if (almacenamientoDTO.getIdUnidadMedidaLongitud() != null) {
				almacenamiento.setIdUnidadMedidaLongitud(almacenamientoDTO.getIdUnidadMedidaLongitud());
			}
			if (almacenamientoDTO.getDiametro() != null) {
				almacenamiento.setDiametro(almacenamientoDTO.getDiametro());
			}
			if (almacenamientoDTO.getIdUnidadMedidaDiametro() != null) {
				almacenamiento.setIdUnidadMedidaDiametro(almacenamientoDTO.getIdUnidadMedidaDiametro());
			}
			if (almacenamientoDTO.getIdUbicacionTanque() != null) {
				almacenamiento.setIdUbicacionTanque(almacenamientoDTO.getIdUbicacionTanque());
			}
			// REQF-002 - BITMINDS - Inicio
			if (almacenamientoDTO.getNumeroSerie() != null) {
				almacenamiento.setNumeroSerie(almacenamientoDTO.getNumeroSerie());
			}
			if (almacenamientoDTO.getFechaInstalacion() != null) {
				almacenamiento.setFechaInstalacion(almacenamientoDTO.getFechaInstalacion());
			}
			if (almacenamientoDTO.getNombreFabricante() != null) {
				almacenamiento.setNombreFabricante(almacenamientoDTO.getNombreFabricante());
			}
			almacenamiento.setIdTipoTanque(almacenamientoDTO.getIdTipoTanque());
			if (almacenamientoDTO.getEjeMayor() != null) {
				almacenamiento.setEjeMayor(almacenamientoDTO.getEjeMayor());
			}
			if (almacenamientoDTO.getIdUnidadEjeMayor() != null) {
				almacenamiento.setIdUnidadEjeMayor(almacenamientoDTO.getIdUnidadEjeMayor());
			}
			if (almacenamientoDTO.getEjeMenor() != null) {
				almacenamiento.setEjeMenor(almacenamientoDTO.getEjeMenor());
			}
			if (almacenamientoDTO.getIdUnidadEjeMenor() != null) {
				almacenamiento.setIdUnidadEjeMenor(almacenamientoDTO.getIdUnidadEjeMenor());
			}
			if (almacenamientoDTO.getProfundidad() != null) {
				almacenamiento.setProfundidad(almacenamientoDTO.getProfundidad());
			}
			if (almacenamientoDTO.getIdUnidadProfundidad() != null) {
				almacenamiento.setIdUnidadProfundidad(almacenamientoDTO.getIdUnidadProfundidad());
			}
			if (almacenamientoDTO.getLado() != null) {
				almacenamiento.setLado(almacenamientoDTO.getLado());
			}
			if (almacenamientoDTO.getIdUnidadLado() != null) {
				almacenamiento.setIdUnidadLado(almacenamientoDTO.getIdUnidadLado());
			}
			if (almacenamientoDTO.getAlto() != null) {
				almacenamiento.setAlto(almacenamientoDTO.getAlto());
			}
			if (almacenamientoDTO.getIdUnidadAlto() != null) {
				almacenamiento.setIdUnidadAlto(almacenamientoDTO.getIdUnidadAlto());
			}
			if (almacenamientoDTO.getAncho() != null) {
				almacenamiento.setAncho(almacenamientoDTO.getAncho());
			}
			if (almacenamientoDTO.getIdUnidadAncho() != null) {
				almacenamiento.setIdUnidadAncho(almacenamientoDTO.getIdUnidadAncho());
			}
			if (almacenamientoDTO.getIdMaterial() != null) {
				almacenamiento.setIdMaterial(almacenamientoDTO.getIdMaterial());
			}
			if (almacenamientoDTO.getEspesor() != null) {
				almacenamiento.setEspesor(almacenamientoDTO.getEspesor());
			}
			if (almacenamientoDTO.getIdUnidadEspesor() != null) {
				almacenamiento.setIdUnidadEspesor(almacenamientoDTO.getIdUnidadEspesor());
			}
			if (almacenamientoDTO.getIdPared() != null) {
				almacenamiento.setIdPared(almacenamientoDTO.getIdPared());
			}
			if (almacenamientoDTO.getProteccionPintura() != null) {
				almacenamiento.setProteccionPintura(almacenamientoDTO.getProteccionPintura());
			}
			if (almacenamientoDTO.getProteccionCatodica() != null) {
				almacenamiento.setProteccionCatodica(almacenamientoDTO.getProteccionCatodica());
			}
			if (almacenamientoDTO.getProteccionRevestimiento() != null) {
				almacenamiento.setProteccionRevestimiento(almacenamientoDTO.getProteccionRevestimiento());
			}
			
			if (almacenamientoDTO.getTuberiaEnterrada() != null) {
				almacenamiento.setTuberiaEnterrada(almacenamientoDTO.getTuberiaEnterrada());
			}
			
            if (almacenamientoDTO.getIdTipoEstado() != null) {
				almacenamiento.setIdTipoEstado(almacenamientoDTO.getIdTipoEstado());

			}
            if (almacenamientoDTO.getNumero() != null) {
				almacenamiento.setNumero(almacenamientoDTO.getNumero());

			}
            
            if (almacenamientoDTO.getIdTipoEstado() != null) {
				MdiMaestroColumna maestroColumnaDto01 = new MdiMaestroColumna();
				maestroColumnaDto01.setIdMaestroColumna(almacenamientoDTO.getIdTipoEstado().getIdMaestroColumna());
				maestroColumnaDto01.setCodigo(almacenamientoDTO.getIdTipoEstado().getCodigo());
				maestroColumnaDto01.setDescripcion(almacenamientoDTO.getIdTipoEstado().getDescripcion());
				maestroColumnaDto01.setDominio(almacenamientoDTO.getIdTipoEstado().getDominio());
				almacenamiento.setIdTipoEstado(maestroColumnaDto01);
			}
			// REQF-002 - BITMINDS - Fin
		}
		return almacenamiento;
	}
	
	public static PghAlmacenamientoHermTemp getPghAlmacenamientoTemp(AlmacenamientoHerTempDTO almacenamientoDTO){
		PghAlmacenamientoHermTemp almacenamiento = null;
		if(almacenamientoDTO!=null){
			almacenamiento = new PghAlmacenamientoHermTemp();
			if (almacenamientoDTO.getIdItem() != null) {
				almacenamiento.setIdItem(almacenamientoDTO.getIdItem());
			}
			if (almacenamientoDTO.getIdAlmacenamiento() != null) {
				almacenamiento.setIdAlmacenamiento(almacenamientoDTO.getIdAlmacenamiento());
			}
			almacenamiento.setCapacidad(almacenamientoDTO.getCapacidad());
			if (almacenamientoDTO.getNumero() != null) {
				almacenamiento.setNumero(almacenamientoDTO.getNumero());
			}
			if (almacenamientoDTO.getSistemaRecVapores() != null) {
				almacenamiento.setSistemaRecVapores(almacenamientoDTO.getSistemaRecVapores());
			}
			almacenamiento.setIdUnidadSupervisada(almacenamientoDTO.getIdUnidadSupervisada());
			if (almacenamientoDTO.getAnioFabricacion() != null) {
				almacenamiento.setAnioFabricacion(almacenamientoDTO.getAnioFabricacion());
			}
			if (almacenamientoDTO.getObservaciones() != null) {
				almacenamiento.setObservaciones(almacenamientoDTO.getObservaciones());
			}
			almacenamiento.setEstado(almacenamientoDTO.getEstado());
			if (almacenamientoDTO.getTipo() != null) {
				almacenamiento.setTipo(almacenamientoDTO.getTipo());
			}
			if(almacenamientoDTO.getIdMesFabricacion().getIdMaestroColumna() != null) {
				MdiMaestroColumna maestro = new MdiMaestroColumna();
				maestro.setIdMaestroColumna(almacenamientoDTO.getIdMesFabricacion().getIdMaestroColumna());
				maestro.setDescripcion(almacenamientoDTO.getIdMesFabricacion().getDescripcion());
				maestro.setCodigo(almacenamientoDTO.getIdMesFabricacion().getCodigo());
				maestro.setDominio(almacenamientoDTO.getIdMesFabricacion().getDominio());
				almacenamiento.setIdMesFabricacion(maestro);
			}
			if (almacenamientoDTO.getLongitud() != null) {
				almacenamiento.setLongitud(almacenamientoDTO.getLongitud());
			}
			if (almacenamientoDTO.getIdUnidadMedidaLongitud() != null) {
				almacenamiento.setIdUnidadMedidaLongitud(almacenamientoDTO.getIdUnidadMedidaLongitud());
			}
			if (almacenamientoDTO.getDiametro() != null) {
				almacenamiento.setDiametro(almacenamientoDTO.getDiametro());
			}
			if (almacenamientoDTO.getIdUnidadMedidaDiametro() != null) {
				almacenamiento.setIdUnidadMedidaDiametro(almacenamientoDTO.getIdUnidadMedidaDiametro());
			}
			if (almacenamientoDTO.getIdUbicacionTanque() != null) {
				almacenamiento.setIdUbicacionTanque(almacenamientoDTO.getIdUbicacionTanque());
			}
			// REQF-002 - BITMINDS - Inicio
			almacenamiento.setNumeroSerie(almacenamientoDTO.getNumeroSerie().toUpperCase());
			if (almacenamientoDTO.getFechaInstalacion() != null) {
				almacenamiento.setFechaInstalacion(almacenamientoDTO.getFechaInstalacion());
			}
			if (almacenamientoDTO.getNombreFabricante() != null) {
				almacenamiento.setNombreFabricante(almacenamientoDTO.getNombreFabricante());
			}
			almacenamiento.setIdTipoTanque(almacenamientoDTO.getIdTipoTanque());
			if (almacenamientoDTO.getEjeMayor() != null) {
				almacenamiento.setEjeMayor(almacenamientoDTO.getEjeMayor());
			}
			if (almacenamientoDTO.getIdUnidadEjeMayor() != null) {
				almacenamiento.setIdUnidadEjeMayor(almacenamientoDTO.getIdUnidadEjeMayor());
			}
			if (almacenamientoDTO.getEjeMenor() != null) {
				almacenamiento.setEjeMenor(almacenamientoDTO.getEjeMenor());
			}
			if (almacenamientoDTO.getIdUnidadEjeMenor() != null) {
				almacenamiento.setIdUnidadEjeMenor(almacenamientoDTO.getIdUnidadEjeMenor());
			}
			if (almacenamientoDTO.getProfundidad() != null) {
				almacenamiento.setProfundidad(almacenamientoDTO.getProfundidad());
			}
			if (almacenamientoDTO.getIdUnidadProfundidad() != null) {
				almacenamiento.setIdUnidadProfundidad(almacenamientoDTO.getIdUnidadProfundidad());
			}
			if (almacenamientoDTO.getLado() != null) {
				almacenamiento.setLado(almacenamientoDTO.getLado());
			}
			if (almacenamientoDTO.getIdUnidadLado() != null) {
				almacenamiento.setIdUnidadLado(almacenamientoDTO.getIdUnidadLado());
			}
			if (almacenamientoDTO.getAlto() != null) {
				almacenamiento.setAlto(almacenamientoDTO.getAlto());
			}
			if (almacenamientoDTO.getIdUnidadAlto() != null) {
				almacenamiento.setIdUnidadAlto(almacenamientoDTO.getIdUnidadAlto());
			}
			if (almacenamientoDTO.getAncho() != null) {
				almacenamiento.setAncho(almacenamientoDTO.getAncho());
			}
			if (almacenamientoDTO.getIdUnidadAncho() != null) {
				almacenamiento.setIdUnidadAncho(almacenamientoDTO.getIdUnidadAncho());
			}
			if (almacenamientoDTO.getIdMaterial() != null) {
				almacenamiento.setIdMaterial(almacenamientoDTO.getIdMaterial());
			}
			if (almacenamientoDTO.getEspesor() != null) {
				almacenamiento.setEspesor(almacenamientoDTO.getEspesor());
			}
			if (almacenamientoDTO.getIdUnidadEspesor() != null) {
				almacenamiento.setIdUnidadEspesor(almacenamientoDTO.getIdUnidadEspesor());
			}
			if (almacenamientoDTO.getIdPared() != null) {
				almacenamiento.setIdPared(almacenamientoDTO.getIdPared());
			}
			if (almacenamientoDTO.getProteccionPintura() != null) {
				almacenamiento.setProteccionPintura(almacenamientoDTO.getProteccionPintura());
			}
			if (almacenamientoDTO.getProteccionCatodica() != null) {
				almacenamiento.setProteccionCatodica(almacenamientoDTO.getProteccionCatodica());
			}
			if (almacenamientoDTO.getProteccionRevestimiento() != null) {
				almacenamiento.setProteccionRevestimiento(almacenamientoDTO.getProteccionRevestimiento());
			}
			
			if (almacenamientoDTO.getTuberiaEnterrada() != null) {
				almacenamiento.setTuberiaEnterrada(almacenamientoDTO.getTuberiaEnterrada());
			}
			
			// REQF-002 - BITMINDS - Fin
		}
		return almacenamiento;
	}
	
	public static PghAlmacenamiento getPghAlmacenamiento(AlmacenamientoDTO almacenamientoDTO){
		PghAlmacenamiento almacenamiento = null;
		if(almacenamientoDTO!=null){
			almacenamiento = new PghAlmacenamiento();
			if (almacenamientoDTO.getIdAlmacenamiento() != null) {
				almacenamiento.setIdAlmacenamiento(almacenamientoDTO.getIdAlmacenamiento());
			}
			almacenamiento.setCapacidad(almacenamientoDTO.getCapacidad());
			if (almacenamientoDTO.getNumero() != null) {
				almacenamiento.setNumero(almacenamientoDTO.getNumero());
			}
			if (almacenamientoDTO.getSistemaRecVapores() != null) {
				almacenamiento.setSistemaRecVapores(almacenamientoDTO.getSistemaRecVapores());
			}
			almacenamiento.setIdUnidadSupervisada(almacenamientoDTO.getIdUnidadSupervisada());
			if (almacenamientoDTO.getAnioFabricacion() != null) {
				almacenamiento.setAnioFabricacion(almacenamientoDTO.getAnioFabricacion());
			}
			if (almacenamientoDTO.getObservaciones() != null) {
				almacenamiento.setObservaciones(almacenamientoDTO.getObservaciones());
			}
			almacenamiento.setEstado(almacenamientoDTO.getEstado());
			if (almacenamientoDTO.getTipo() != null) {
				almacenamiento.setTipo(almacenamientoDTO.getTipo());
			}
			if(almacenamientoDTO.getIdMesFabricacion().getIdMaestroColumna() != null) {
				MdiMaestroColumna maestro = new MdiMaestroColumna();
				maestro.setIdMaestroColumna(almacenamientoDTO.getIdMesFabricacion().getIdMaestroColumna());
				maestro.setDescripcion(almacenamientoDTO.getIdMesFabricacion().getDescripcion());
				maestro.setCodigo(almacenamientoDTO.getIdMesFabricacion().getCodigo());
				maestro.setDominio(almacenamientoDTO.getIdMesFabricacion().getDominio());
				almacenamiento.setIdMesFabricacion(maestro);
			}
			if (almacenamientoDTO.getLongitud() != null) {
				almacenamiento.setLongitud(almacenamientoDTO.getLongitud());
			}
			if (almacenamientoDTO.getIdUnidadMedidaLongitud() != null) {
				almacenamiento.setIdUnidadMedidaLongitud(almacenamientoDTO.getIdUnidadMedidaLongitud());
			}
			if (almacenamientoDTO.getDiametro() != null) {
				almacenamiento.setDiametro(almacenamientoDTO.getDiametro());
			}
			if (almacenamientoDTO.getIdUnidadMedidaDiametro() != null) {
				almacenamiento.setIdUnidadMedidaDiametro(almacenamientoDTO.getIdUnidadMedidaDiametro());
			}
			if (almacenamientoDTO.getIdUbicacionTanque() != null) {
				almacenamiento.setIdUbicacionTanque(almacenamientoDTO.getIdUbicacionTanque());
			}
			// REQF-002 - BITMINDS - Inicio
			if (almacenamientoDTO.getNumeroSerie() != null) {
				almacenamiento.setNumeroSerie(almacenamientoDTO.getNumeroSerie());
			}
			if (almacenamientoDTO.getFechaInstalacion() != null) {
				almacenamiento.setFechaInstalacion(almacenamientoDTO.getFechaInstalacion());
			}
			if (almacenamientoDTO.getNombreFabricante() != null) {
				almacenamiento.setNombreFabricante(almacenamientoDTO.getNombreFabricante());
			}
			almacenamiento.setIdTipoTanque(almacenamientoDTO.getIdTipoTanque());
			if (almacenamientoDTO.getEjeMayor() != null) {
				almacenamiento.setEjeMayor(almacenamientoDTO.getEjeMayor());
			}
			if (almacenamientoDTO.getIdUnidadEjeMayor() != null) {
				almacenamiento.setIdUnidadEjeMayor(almacenamientoDTO.getIdUnidadEjeMayor());
			}
			if (almacenamientoDTO.getEjeMenor() != null) {
				almacenamiento.setEjeMenor(almacenamientoDTO.getEjeMenor());
			}
			if (almacenamientoDTO.getIdUnidadEjeMenor() != null) {
				almacenamiento.setIdUnidadEjeMenor(almacenamientoDTO.getIdUnidadEjeMenor());
			}
			if (almacenamientoDTO.getProfundidad() != null) {
				almacenamiento.setProfundidad(almacenamientoDTO.getProfundidad());
			}
			if (almacenamientoDTO.getIdUnidadProfundidad() != null) {
				almacenamiento.setIdUnidadProfundidad(almacenamientoDTO.getIdUnidadProfundidad());
			}
			if (almacenamientoDTO.getLado() != null) {
				almacenamiento.setLado(almacenamientoDTO.getLado());
			}
			if (almacenamientoDTO.getIdUnidadLado() != null) {
				almacenamiento.setIdUnidadLado(almacenamientoDTO.getIdUnidadLado());
			}
			if (almacenamientoDTO.getAlto() != null) {
				almacenamiento.setAlto(almacenamientoDTO.getAlto());
			}
			if (almacenamientoDTO.getIdUnidadAlto() != null) {
				almacenamiento.setIdUnidadAlto(almacenamientoDTO.getIdUnidadAlto());
			}
			if (almacenamientoDTO.getAncho() != null) {
				almacenamiento.setAncho(almacenamientoDTO.getAncho());
			}
			if (almacenamientoDTO.getIdUnidadAncho() != null) {
				almacenamiento.setIdUnidadAncho(almacenamientoDTO.getIdUnidadAncho());
			}
			if (almacenamientoDTO.getIdMaterial() != null) {
				almacenamiento.setIdMaterial(almacenamientoDTO.getIdMaterial());
			}
			if (almacenamientoDTO.getEspesor() != null) {
				almacenamiento.setEspesor(almacenamientoDTO.getEspesor());
			}
			if (almacenamientoDTO.getIdUnidadEspesor() != null) {
				almacenamiento.setIdUnidadEspesor(almacenamientoDTO.getIdUnidadEspesor());
			}
			if (almacenamientoDTO.getIdPared() != null) {
				almacenamiento.setIdPared(almacenamientoDTO.getIdPared());
			}
			if (almacenamientoDTO.getProteccionPintura() != null) {
				almacenamiento.setProteccionPintura(almacenamientoDTO.getProteccionPintura());
			}
			if (almacenamientoDTO.getProteccionCatodica() != null) {
				almacenamiento.setProteccionCatodica(almacenamientoDTO.getProteccionCatodica());
			}
			if (almacenamientoDTO.getProteccionRevestimiento() != null) {
				almacenamiento.setProteccionRevestimiento(almacenamientoDTO.getProteccionRevestimiento());
			}
			
			if (almacenamientoDTO.getTuberiaEnterrada() != null) {
				almacenamiento.setTuberiaEnterrada(almacenamientoDTO.getTuberiaEnterrada());
			}
			
			// REQF-002 - BITMINDS - Fin
		}
		return almacenamiento;
	}
	/* OSINE_SFS-598 - RSIS 11 - Fin */
	
	/**
	 * Convierte de PghAlmacenamiento a AlmacenamientoViewDTO
	 * @param pghAlm PghAlmacenamiento a convertir
	 * @return AlmacenamientoViewDTO convertido
	 */
	public static AlmacenamientoViewDTO getAlmacenamientoBO(PghAlmacenamiento pghAlm){
		AlmacenamientoViewDTO almView = null;
		if(pghAlm!=null){
			almView = new AlmacenamientoViewDTO();
			almView.setIdAlmacenamiento(pghAlm.getIdAlmacenamiento());
			almView.setCapacidadTotal(pghAlm.getCapacidad());
			almView.setNumero(pghAlm.getNumero());
			almView.setSistemaRecVapores(pghAlm.getSistemaRecVapores());			
			almView.setIdUnidadSupervisada(pghAlm.getIdUnidadSupervisada());
			if(pghAlm.getIdUnidadMedida()!=null){
				UnidadMedidaViewDTO um = new UnidadMedidaViewDTO();
				um.setIdUnidadMedida(pghAlm.getIdUnidadMedida());
				almView.setUnidadMedida(um);
			}			
			almView.setAnioFabricacion(pghAlm.getAnioFabricacion());
			almView.setNumeroSerie(pghAlm.getNumeroSerie());
			almView.setObservacion(pghAlm.getObservaciones());
			almView.setEstado(pghAlm.getEstado());
			if(pghAlm.getTipo()!=null){
				MaestroColumnaViewDTO tipoView = new MaestroColumnaViewDTO();
				tipoView.setIdMaestroColumna(pghAlm.getTipo());
				almView.setTipo(tipoView);
			}
			almView.setFechaCreacion(pghAlm.getFechaCreacion());
			almView.setUsuarioCreacion(pghAlm.getUsuarioCreacion());
			//compartimientos										
		}
		return almView;
	}
	
	/**
	 * Convierte lista de PghAlmacenamiento a lista de AlmacenamientoViewDTO
	 * @param listaPlgAlm lista de PghAlmacenamiento a convertir
	 * @return lista de AlmacenamientoViewDTO convertida
	 */
	public static List<AlmacenamientoViewDTO> getListaAlmacenamientoBO(List<PghAlmacenamiento> listaPlgAlm){
		List<AlmacenamientoViewDTO> listaAlmView = new ArrayList<AlmacenamientoViewDTO>();
		if(!CollectionUtils.isEmpty(listaPlgAlm)){
			listaAlmView = new ArrayList<AlmacenamientoViewDTO>();
			AlmacenamientoViewDTO almView = null;
			int index = 0;
			for(PghAlmacenamiento almItem : listaPlgAlm){
				almView = getAlmacenamientoBO(almItem);
				almView.setIndex(index);
				listaAlmView.add(almView);
				index++;
			}
		}
		return listaAlmView;
	}
	
	
	/**
	 * Convierte de AlmacenamientoViewDTO a PghAlmacenamiento
	 * @param almView AlmacenamientoViewDTO a convertir 
	 * @return PghAlmacenamiento convertido
	 */
	public static PghAlmacenamiento getPghAlmacenamiento(AlmacenamientoViewDTO almView){
		PghAlmacenamiento pghAlm = null;
		if(almView!=null){
			pghAlm = new PghAlmacenamiento();
			pghAlm.setIdAlmacenamiento(almView.getIdAlmacenamiento());
			pghAlm.setCapacidad(almView.getCapacidadTotal());
			pghAlm.setNumero(almView.getNumero());
			pghAlm.setSistemaRecVapores(almView.getSistemaRecVapores());
			pghAlm.setIdUnidadSupervisada(almView.getIdUnidadSupervisada());
			if(almView.getUnidadMedida()!=null ){
				pghAlm.setIdUnidadMedida(almView.getUnidadMedida().getIdUnidadMedida());
			}
			pghAlm.setAnioFabricacion(almView.getAnioFabricacion());
			pghAlm.setNumeroSerie(almView.getNumeroSerie());
			pghAlm.setObservaciones(almView.getObservacion());
			pghAlm.setEstado(almView.getEstado());
			if(almView.getTipo()!=null){
				pghAlm.setTipo(almView.getTipo().getIdMaestroColumna());
			}								
		}
		return pghAlm;
	}
	
	/**
	 * Convierte de AlmacenamientoViewDTO y combina con  PghAlmacenamiento a PghAlmacenamiento
	 * @param almView AlmacenamientoViewDTO a conbinar
	 * @param pghAlm PghAlmacenamiento fuente
	 * @return PghAlmacenamiento combinado
	 */
	public static PghAlmacenamiento getPghAlmacenamientoMerged(AlmacenamientoViewDTO almView, PghAlmacenamiento pghAlm){		
		if(almView!=null){			
			pghAlm.setIdAlmacenamiento(almView.getIdAlmacenamiento());
			if(almView.getCapacidadTotal()!=null)
				pghAlm.setCapacidad(almView.getCapacidadTotal());
			if(almView.getNumero()!=null)
				pghAlm.setNumero(almView.getNumero());
			if(almView.getSistemaRecVapores()!=null)
				pghAlm.setSistemaRecVapores(almView.getSistemaRecVapores());
			pghAlm.setIdUnidadSupervisada(almView.getIdUnidadSupervisada());
			if(almView.getUnidadMedida()!=null ){
				pghAlm.setIdUnidadMedida(almView.getUnidadMedida().getIdUnidadMedida());
			}
			pghAlm.setAnioFabricacion(almView.getAnioFabricacion());
			pghAlm.setNumeroSerie(almView.getNumeroSerie());
			pghAlm.setObservaciones(almView.getObservacion());
			pghAlm.setEstado(almView.getEstado());
			if(almView.getTipo()!=null){
				pghAlm.setTipo(almView.getTipo().getIdMaestroColumna());
			}								
		}
		return pghAlm;
	}
	
    public static PghAlmacenamientoTemp getPghAlmacenamientoTemp(PghAlmacenamiento domain) {
    	PghAlmacenamientoTemp result = new PghAlmacenamientoTemp();
    	BeanUtils.copyProperties(domain, result);
    	return result;
    }
    
    public static PghAlmacenamientoTemp refreshPghAlmacenamientoTemp(PghAlmacenamientoTemp target, PghAlmacenamiento domain) {
    	BeanUtils.copyProperties(domain, target, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
    	return target;
    }
        public static PghAlmacenamientoHermTemp refreshPghAlmacenamientoUptTemp(PghAlmacenamientoHermTemp pghAlmacenamientoHermTemp, PghAlmacenamiento domain) {
        	pghAlmacenamientoHermTemp.setPghCompartimientoListTemp(new ArrayList<PghCompartimientoHermTemp>(pghAlmacenamientoHermTemp.getPghCompartimientoListTemp()));

        	BeanUtils.copyProperties(domain, pghAlmacenamientoHermTemp, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
    	return pghAlmacenamientoHermTemp;
    }
}
