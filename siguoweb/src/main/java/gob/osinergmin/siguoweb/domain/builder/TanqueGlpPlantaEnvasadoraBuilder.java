package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.common.util.DateUtil;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpPlantaEnvasadora;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpPlantaEnvasadoraTmp;
import gob.osinergmin.siguoweb.dto.TanqueGlpPlantaEnvasadoraDTO;

import org.springframework.beans.BeanUtils;

public class TanqueGlpPlantaEnvasadoraBuilder {
		
	public static PghTanqueGlpPlantaEnvasadora getDominioTanqueGlpPlantaEnvasadora(TanqueGlpPlantaEnvasadoraDTO dto){
		PghTanqueGlpPlantaEnvasadora domain = new PghTanqueGlpPlantaEnvasadora();
		BeanUtils.copyProperties(dto, domain, new String[] {"fechaInstalacion", "fechaCertificacion"});
		domain.setFechaInstalacion(DateUtil.stringToDate(dto.getFechaInstalacion()));
		domain.setFechaCertificacion(DateUtil.stringToDate(dto.getFechaCertificacion()));
		return domain;
	}
	
	public static TanqueGlpPlantaEnvasadoraDTO getDtoTanqueGlpPlantaEnvasadora(PghTanqueGlpPlantaEnvasadora domain){
		TanqueGlpPlantaEnvasadoraDTO dto = new TanqueGlpPlantaEnvasadoraDTO();
		BeanUtils.copyProperties(domain, dto, new String[] {"fechaInstalacion", "fechaCertificacion"});
		dto.setFechaInstalacion(DateUtil.convertirFechaString(domain.getFechaInstalacion()));
		dto.setFechaCertificacion(DateUtil.convertirFechaString(domain.getFechaCertificacion()));
		return dto;
	}
	
    public static PghTanqueGlpPlantaEnvasadoraTmp getDominioTanqueGlpPlantaEnvasadoraTmp(PghTanqueGlpPlantaEnvasadora domain) {
    	PghTanqueGlpPlantaEnvasadoraTmp result = new PghTanqueGlpPlantaEnvasadoraTmp();
    	BeanUtils.copyProperties(domain, result);
    	return result;
    }
    
    public static PghTanqueGlpPlantaEnvasadoraTmp refreshPghPlantaEnvasadoraTemp(PghTanqueGlpPlantaEnvasadoraTmp target, PghTanqueGlpPlantaEnvasadora domain) {
    	BeanUtils.copyProperties(domain, target, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
    	return target;
    }

}
