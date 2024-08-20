package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.common.util.DateUtil;
import gob.osinergmin.siguoweb.domain.PghTanqueAccesorio;
import gob.osinergmin.siguoweb.domain.PghTanqueAccesorioTmp;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamiento;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamientoTmp;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpUnidadTransporte;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpUnidadTransporteTmp;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpUnidadTransporteDTO;

import org.springframework.beans.BeanUtils;

public class TanqueGlpUnidadTransporteBuilder {
		
	public static PghTanqueGlpUnidadTransporte getDominioTanqueGlpUnidadTransporte(TanqueGlpUnidadTransporteDTO dto){
		PghTanqueGlpUnidadTransporte domain = new PghTanqueGlpUnidadTransporte();
		BeanUtils.copyProperties(dto, domain, new String[] {"fechaMontaje", "fechaCertificacion", "fechaInspeccionReporteDatos", "fechaUltimaCertificacionCuerpo" ,"fechaCertificacionCI","fechaInspeccionExternaCI","fechaInspeccionInternaCI"});
		domain.setFechaMontaje(DateUtil.stringToDate(dto.getFechaMontaje()));
		domain.setFechaCertificacion(DateUtil.stringToDate(dto.getFechaCertificacion()));
		domain.setFechaInspeccionReporteDatos(DateUtil.stringToDate(dto.getFechaInspeccionReporteDatos()));
		domain.setFechaUltimaCertificacionCuerpo(DateUtil.stringToDate(dto.getFechaUltimaCertificacionCuerpo()));
		domain.setFechaCertificacionCI(DateUtil.stringToDate(dto.getFechaCertificacionCI()));
		domain.setFechaInspeccionExternaCI(DateUtil.stringToDate(dto.getFechaInspeccionExternaCI()));
		domain.setFechaInspeccionInternaCI(DateUtil.stringToDate(dto.getFechaInspeccionInternaCI()));
		return domain;
	}
	
	public static TanqueGlpUnidadTransporteDTO getDtoTanqueGlpUnidadTransporte(PghTanqueGlpUnidadTransporte domain){
		TanqueGlpUnidadTransporteDTO dto = new TanqueGlpUnidadTransporteDTO();
		BeanUtils.copyProperties(domain, dto, new String[] {"fechaMontaje", "fechaCertificacion", "fechaInspeccionReporteDatos", "fechaUltimaCertificacionCuerpo", "fechaCertificacionCI","fechaInspeccionExternaCI","fechaInspeccionInternaCI"});
		dto.setFechaMontaje(DateUtil.convertirFechaString(domain.getFechaMontaje()));
		dto.setFechaCertificacion(DateUtil.convertirFechaString(domain.getFechaCertificacion()));
		dto.setFechaInspeccionReporteDatos(DateUtil.convertirFechaString(domain.getFechaInspeccionReporteDatos()));
		dto.setFechaUltimaCertificacionCuerpo(DateUtil.convertirFechaString(domain.getFechaUltimaCertificacionCuerpo()));
		dto.setFechaCertificacionCI(DateUtil.convertirFechaString(domain.getFechaCertificacionCI()));
		dto.setFechaInspeccionExternaCI(DateUtil.convertirFechaString(domain.getFechaInspeccionExternaCI()));
		dto.setFechaInspeccionInternaCI(DateUtil.convertirFechaString(domain.getFechaInspeccionInternaCI()));
		return dto;
	}
    
    public static PghTanqueGlpUnidadTransporteTmp getDominioTanqueGlpUnidadTransporteTmp(PghTanqueGlpUnidadTransporte domain) {
    	PghTanqueGlpUnidadTransporteTmp result = new PghTanqueGlpUnidadTransporteTmp();
    	BeanUtils.copyProperties(domain, result);
    	return result;
    }
    
    public static PghTanqueGlpUnidadTransporteTmp refreshPghUnidadTransporteTemp(PghTanqueGlpUnidadTransporteTmp target, PghTanqueGlpUnidadTransporte domain) {
    	BeanUtils.copyProperties(domain, target, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
    	return target;
    }  

}
