package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.common.util.DateUtil;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpConsumidorDirecto;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpConsumidorDirectoTmp;
import gob.osinergmin.siguoweb.dto.TanqueGlpConsumidorDirectoDTO;

import org.springframework.beans.BeanUtils;


public class TanqueGlpConsumidorDirectoBuilder {
		
	public static PghTanqueGlpConsumidorDirecto getDominioTanqueGlpConsumidorDirecto(TanqueGlpConsumidorDirectoDTO dto){
		PghTanqueGlpConsumidorDirecto domain = new PghTanqueGlpConsumidorDirecto();
		BeanUtils.copyProperties(dto, domain, new String[] {"fechaInstalacion", "fechaCertificacion", "fechaInspeccionReporteDatos", "fechaCertificacionCI","fechaInspeccionExternaCI","fechaInspeccionInternaCI"});
		domain.setFechaInstalacion(DateUtil.stringToDate(dto.getFechaInstalacion()));
		domain.setFechaCertificacion(DateUtil.stringToDate(dto.getFechaCertificacion()));
		domain.setFechaInspeccionReporteDatos(DateUtil.stringToDate(dto.getFechaInspeccionReporteDatos()));
		domain.setFechaCertificacionCI(DateUtil.stringToDate(dto.getFechaCertificacionCI()));
		domain.setFechaInspeccionExternaCI(DateUtil.stringToDate(dto.getFechaInspeccionExternaCI()));
		domain.setFechaInspeccionInternaCI(DateUtil.stringToDate(dto.getFechaInspeccionInternaCI()));
		return domain;
	}
	
	public static TanqueGlpConsumidorDirectoDTO getDtoTanqueGlpConsumidorDirecto(PghTanqueGlpConsumidorDirecto domain){
		TanqueGlpConsumidorDirectoDTO dto = new TanqueGlpConsumidorDirectoDTO();
		BeanUtils.copyProperties(domain, dto, new String[] {"fechaInstalacion", "fechaCertificacion", "fechaInspeccionReporteDatos", "fechaCertificacionCI","fechaInspeccionExternaCI","fechaInspeccionInternaCI"});
		dto.setFechaInstalacion(DateUtil.convertirFechaString(domain.getFechaInstalacion()));
		dto.setFechaCertificacion(DateUtil.convertirFechaString(domain.getFechaCertificacion()));
		dto.setFechaInspeccionReporteDatos(DateUtil.convertirFechaString(domain.getFechaInspeccionReporteDatos()));
		dto.setFechaCertificacionCI(DateUtil.convertirFechaString(domain.getFechaCertificacionCI()));
		dto.setFechaInspeccionExternaCI(DateUtil.convertirFechaString(domain.getFechaInspeccionExternaCI()));
		dto.setFechaInspeccionInternaCI(DateUtil.convertirFechaString(domain.getFechaInspeccionInternaCI()));
		return dto;
	}
    
    public static PghTanqueGlpConsumidorDirectoTmp getDominioTanqueGlpConsumidorDirectoTmp(PghTanqueGlpConsumidorDirecto domain) {
    	PghTanqueGlpConsumidorDirectoTmp result = new PghTanqueGlpConsumidorDirectoTmp();
    	BeanUtils.copyProperties(domain, result);
    	return result;
    }
    
    public static PghTanqueGlpConsumidorDirectoTmp refreshPghConsumidorDirectoTemp(PghTanqueGlpConsumidorDirectoTmp target, PghTanqueGlpConsumidorDirecto domain) {
    	BeanUtils.copyProperties(domain, target, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
    	return target;
    }

}
