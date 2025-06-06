/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain.builder;

 

import java.util.ArrayList;
import java.util.List;

import org.jfree.util.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.siguoweb.domain.PghSolicitudPruebaRepruebaInspeccionPE;
import gob.osinergmin.siguoweb.domain.PghSolicitudPruebaRepruebaUTV;
import gob.osinergmin.siguoweb.domain.PghSolicitudPruebaRepruebaV;
import gob.osinergmin.siguoweb.dto.SolicitudPruebaRepruebaDTO;

/**
 *
 * @author jpiro
 */
 public class SolicitudPruebaRepruebaBuilder {
	 
	 private static final Logger LOG = LoggerFactory.getLogger(SolicitudPruebaRepruebaBuilder.class);
	
  public static List<SolicitudPruebaRepruebaDTO> toListSolicitudPruebaRepruebaDto(List<PghSolicitudPruebaRepruebaV> lista) {
	  SolicitudPruebaRepruebaDTO registroDTO;
        List<SolicitudPruebaRepruebaDTO> retorno = new ArrayList<SolicitudPruebaRepruebaDTO>();
        if (lista != null) {
            for (PghSolicitudPruebaRepruebaV maestro : lista) {
                registroDTO = toSolicitudPruebaRepruebaDto(maestro);
                retorno.add(registroDTO);
            }
        }
        return retorno;
    }
  
  public static List<SolicitudPruebaRepruebaDTO> toListSolicitudPruebaRepruebaDto2(List<PghSolicitudPruebaRepruebaInspeccionPE> lista) {
      SolicitudPruebaRepruebaDTO registroDTO;
        List<SolicitudPruebaRepruebaDTO> retorno = new ArrayList<SolicitudPruebaRepruebaDTO>();
        if (lista != null) {
            for (PghSolicitudPruebaRepruebaInspeccionPE maestro : lista) {
                registroDTO = toSolicitudPruebaRepruebaDto2(maestro);
                retorno.add(registroDTO);
            }
        }
        return retorno;
    } 
  
  
  public static SolicitudPruebaRepruebaDTO toSolicitudPruebaRepruebaDto(PghSolicitudPruebaRepruebaV registro) {
  	SolicitudPruebaRepruebaDTO registroDTO = new SolicitudPruebaRepruebaDTO();
  	
      registroDTO.setIdSolicitudPruebaReprueba(registro.getIdSolicitudPruebaReprueba());
      registroDTO.setIdTanqueGLP(registro.getIdTanqueGLP());
      registroDTO.setNroSolicitudUnidadSupervisa(registro.getNroSolicitudUnidadSupervisa());
      registroDTO.setIdUnidadSupervisadaGLP(registro.getIdUnidadSupervisadaGLP());
      registroDTO.setIdTipoPrueba(registro.getIdTipoPrueba());
      registroDTO.setTipoPrueba(registro.getTipoPrueba());
      registroDTO.setIdEmpresaAcreditada(registro.getIdEmpresaAcreditada());
      registroDTO.setEmpresaAcreditada(registro.getEmpresaAcreditada());
      registroDTO.setIdUnidSupervTanque(registro.getIdUnidSupervTanque());
      registroDTO.setEmpresaUOTanque(registro.getEmpresaUOTanque());
      registroDTO.setIdUnidSupervModulo(registro.getIdUnidSupervModulo());
      registroDTO.setFlagInspeccion(registro.getFlagInspeccion());
      registroDTO.setNumeroSerieGLP(registro.getNumeroSerieGLP());
      registroDTO.setIdCompartimiento(registro.getIdCompartimiento());
      registroDTO.setNumeroCompartimiento(registro.getNumeroCompartimiento());
      registroDTO.setIdAlmacenamiento(registro.getIdAlmacenamiento());
      registroDTO.setNumeroTanque(registro.getNumeroTanque());
      registroDTO.setNumeroTanqueHermeticidad(registro.getNumeroTanqueHermeticidad());
      registroDTO.setEstado(registro.getEstado());
      registroDTO.setFechaSolicitud(registro.getFechaSolicitud());
      registroDTO.setFechaCreacion(registro.getFechaCreacion());
      registroDTO.setIdResultadoPruebaReprueba(registro.getIdResultadoPruebaReprueba());
      registroDTO.setFechaInicio(registro.getFechaInicio());
      registroDTO.setResultadoPrueba(registro.getResultadoPrueba());
      registroDTO.setFechaProxPrueba(registro.getFechaProxPrueba());
      registroDTO.setFechaFin(registro.getFechaFin());
      registroDTO.setFechaEmisionCertificado(registro.getFechaEmisionCertificado());
     
      registroDTO.setNumeroCertificado(registro.getNumeroCertificado());
      registroDTO.setNumeroInforme(registro.getNumeroInforme());
      registroDTO.setFlagInformeIndiceRiesgo(registro.getFlagInformeIndiceRiesgo());
      registroDTO.setNumeroSerie(registro.getNumeroSerie());
      
      registroDTO.setIdModulo(registro.getIdModulo());
      registroDTO.setIdCilindroGNV(registro.getIdCilindroGNV());
      registroDTO.setModulo(registro.getModulo());
      registroDTO.setCilindro(registro.getCilindro());
      registroDTO.setIdCilindroGNC(registro.getIdCilindroGNC());
      registroDTO.setRealizadoPor(registro.getRealizadoPor());
      
      if(registro.getEstadoTanqueGLP()!= null) {
          registroDTO.setEstadoTanqueGLP(registro.getEstadoTanqueGLP());
      }

      
      
      return registroDTO;
  }
    
  
  public static SolicitudPruebaRepruebaDTO toSolicitudPruebaRepruebaDto2(PghSolicitudPruebaRepruebaInspeccionPE registro) {
      SolicitudPruebaRepruebaDTO registroDTO = new SolicitudPruebaRepruebaDTO();
      
      registroDTO.setIdSolicitudPruebaReprueba(registro.getIdSolicitudPruebaReprueba());
      registroDTO.setIdTanqueGLP(registro.getIdTanqueGLP());
      registroDTO.setNroSolicitudUnidadSupervisa(registro.getNroSolicitudUnidadSupervisa());
      registroDTO.setIdUnidadSupervisadaGLP(registro.getIdUnidadSupervisadaGLP());
      registroDTO.setIdTipoPrueba(registro.getIdTipoPrueba());
      registroDTO.setTipoPrueba(registro.getTipoPrueba());
      registroDTO.setIdEmpresaAcreditada(registro.getIdEmpresaAcreditada());
      registroDTO.setEmpresaAcreditada(registro.getEmpresaAcreditada());
      registroDTO.setIdUnidSupervTanque(registro.getIdUnidSupervTanque());
      registroDTO.setEmpresaUOTanque(registro.getEmpresaUOTanque());
      registroDTO.setIdUnidSupervModulo(registro.getIdUnidSupervModulo());
      registroDTO.setFlagInspeccion(registro.getFlagInspeccion());
      registroDTO.setNumeroSerieGLP(registro.getNumeroSerieGLP());
      registroDTO.setIdCompartimiento(registro.getIdCompartimiento());
      registroDTO.setNumeroCompartimiento(registro.getNumeroCompartimiento());
      registroDTO.setIdAlmacenamiento(registro.getIdAlmacenamiento());
      registroDTO.setNumeroTanque(registro.getNumeroTanque());
      registroDTO.setEstado(registro.getEstado());
      registroDTO.setFechaSolicitud(registro.getFechaSolicitud());
      registroDTO.setFechaCreacion(registro.getFechaCreacion());
      registroDTO.setIdResultadoPruebaReprueba(registro.getIdResultadoPruebaReprueba());
      registroDTO.setFechaInicio(registro.getFechaInicio());
      registroDTO.setResultadoPrueba(registro.getResultadoPrueba());
      registroDTO.setFechaProxPrueba(registro.getFechaProxPrueba());
      registroDTO.setFechaFin(registro.getFechaFin());
      registroDTO.setFechaEmisionCertificado(registro.getFechaEmisionCertificado());
     
      registroDTO.setNumeroCertificado(registro.getNumeroCertificado());
      registroDTO.setNumeroInforme(registro.getNumeroInforme());
      registroDTO.setFlagInformeIndiceRiesgo(registro.getFlagInformeIndiceRiesgo());
      registroDTO.setNumeroSerie(registro.getNumeroSerie());
      
      registroDTO.setIdModulo(registro.getIdModulo());
      registroDTO.setIdCilindroGNV(registro.getIdCilindroGNV());
      registroDTO.setModulo(registro.getModulo());
      registroDTO.setCilindro(registro.getCilindro());
      registroDTO.setIdCilindroGNC(registro.getIdCilindroGNC());
      registroDTO.setFechaExterna(registro.getFechaExterna());
      
      return registroDTO;
  }
  
  public static List<SolicitudPruebaRepruebaDTO> toListSolicitudPruebaRepruebaUTDto(List<PghSolicitudPruebaRepruebaUTV> lista) {
	  SolicitudPruebaRepruebaDTO registroDTO;
        List<SolicitudPruebaRepruebaDTO> retorno = new ArrayList<SolicitudPruebaRepruebaDTO>();
        if (lista != null) {
            for (PghSolicitudPruebaRepruebaUTV maestro : lista) {
                registroDTO = toSolicitudPruebaRepruebaUTDto(maestro);
                retorno.add(registroDTO);
            }
        }
        return retorno;
    }
  
  public static SolicitudPruebaRepruebaDTO toSolicitudPruebaRepruebaUTDto(PghSolicitudPruebaRepruebaUTV registro) {
	  	SolicitudPruebaRepruebaDTO registroDTO = new SolicitudPruebaRepruebaDTO();
	  	
	      registroDTO.setIdSolicitudPruebaReprueba(registro.getIdSolicitudPruebaReprueba());
	      registroDTO.setIdTanqueGLP(registro.getIdTanqueGLP());
	      registroDTO.setNroSolicitudUnidadSupervisa(registro.getNroSolicitudUnidadSupervisa());
	      registroDTO.setIdUnidadSupervisadaGLP(registro.getIdUnidadSupervisadaGLP());
	      registroDTO.setIdTipoPrueba(registro.getIdTipoPrueba());
	      registroDTO.setTipoPrueba(registro.getTipoPrueba());
	      registroDTO.setIdEmpresaAcreditada(registro.getIdEmpresaAcreditada());
	      registroDTO.setEmpresaAcreditada(registro.getEmpresaAcreditada());
	      registroDTO.setIdUnidSupervTanque(registro.getIdUnidSupervTanque());
	      registroDTO.setEmpresaUOTanque(registro.getEmpresaUOTanque());
	      registroDTO.setIdUnidSupervModulo(registro.getIdUnidSupervModulo());
	      registroDTO.setFlagInspeccion(registro.getFlagInspeccion());
	      registroDTO.setNumeroSerieGLP(registro.getNumeroSerieGLP());
	      registroDTO.setIdCompartimiento(registro.getIdCompartimiento());
	      registroDTO.setNumeroCompartimiento(registro.getNumeroCompartimiento());
	      registroDTO.setIdAlmacenamiento(registro.getIdAlmacenamiento());
	      registroDTO.setNumeroTanque(registro.getNumeroTanque());
	      registroDTO.setEstado(registro.getEstado());
	      registroDTO.setFechaSolicitud(registro.getFechaSolicitud());
	      registroDTO.setFechaCreacion(registro.getFechaCreacion());
	      registroDTO.setIdResultadoPruebaReprueba(registro.getIdResultadoPruebaReprueba());
	      registroDTO.setFechaInicio(registro.getFechaInicio());
	      registroDTO.setResultadoPrueba(registro.getResultadoPrueba());
	      registroDTO.setFechaProxPrueba(registro.getFechaProxPrueba());
	      registroDTO.setFechaFin(registro.getFechaFin());
	      registroDTO.setFechaEmisionCertificado(registro.getFechaEmisionCertificado());
	     
	      registroDTO.setNumeroCertificado(registro.getNumeroCertificado());
	      registroDTO.setNumeroInforme(registro.getNumeroInforme());
	      registroDTO.setFlagInformeIndiceRiesgo(registro.getFlagInformeIndiceRiesgo());
	      registroDTO.setNumeroSerie(registro.getNumeroSerie());
	      
	      registroDTO.setIdModulo(registro.getIdModulo());
	      registroDTO.setIdCilindroGNV(registro.getIdCilindroGNV());
	      registroDTO.setModulo(registro.getModulo());
	      registroDTO.setCilindro(registro.getCilindro());
	      registroDTO.setIdCilindroGNC(registro.getIdCilindroGNC());
	      registroDTO.setRealizadoPor(registro.getRealizadoPor());
	      
	      return registroDTO;
	  }
}
