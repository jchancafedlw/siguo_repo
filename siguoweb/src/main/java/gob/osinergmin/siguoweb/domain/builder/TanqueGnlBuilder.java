package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.common.util.DateUtil;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamiento;
import gob.osinergmin.siguoweb.domain.PghTanqueGnl;
import gob.osinergmin.siguoweb.dto.TanqueGnlDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;

public class TanqueGnlBuilder {
		
	public static PghTanqueGnl getDominioTanqueGnl(TanqueGnlDTO dto){
		PghTanqueGnl domain = new PghTanqueGnl();
		BeanUtils.copyProperties(dto, domain, new String[] {"fechaInstalacion", "fechaCertificacionTanque", "recipienteIntFechaCertificacion", "equipamientoTanqueEstacionario", "equipamientoTanqueMovil"});
		domain.setFechaInstalacion(DateUtil.stringToDate(dto.getFechaInstalacion()));
		domain.setFechaCertificacionTanque(DateUtil.stringToDate(dto.getFechaCertificacionTanque()));
		domain.setRecipienteIntFechaCertificacion(DateUtil.stringToDate(dto.getRecipienteIntFechaCertificacion()));
		return domain;
	}
	
	public static TanqueGnlDTO getDtoTanqueGnl(PghTanqueGnl domain){
		TanqueGnlDTO dto = new TanqueGnlDTO();
		BeanUtils.copyProperties(domain, dto, new String[] {"fechaInstalacion", "fechaCertificacionTanque", "recipienteIntFechaCertificacion"});
		dto.setFechaInstalacion(DateUtil.convertirFechaString(domain.getFechaInstalacion()));
		dto.setFechaCertificacionTanque(DateUtil.convertirFechaString(domain.getFechaCertificacionTanque()));
		dto.setRecipienteIntFechaCertificacion(DateUtil.convertirFechaString(domain.getRecipienteIntFechaCertificacion()));
		return dto;
	}
	
	public static List<PghTanqueEquipamiento> getDominioTanqueEquipamiento(PghTanqueGnl domain, boolean update, String tipo, List<String> equipamiento){
		List<PghTanqueEquipamiento> result = new ArrayList<PghTanqueEquipamiento>();
		for( String idEquipamiento: equipamiento ){
			PghTanqueEquipamiento domainEquipamiento = new PghTanqueEquipamiento();
			domainEquipamiento.setIdTanqueGnl(domain.getIdTanqueGnl());
			domainEquipamiento.setIdEquipamiento(Long.valueOf(idEquipamiento));
			domainEquipamiento.setTipoEquipamiento(tipo);
			if( !update ){
				domainEquipamiento.setUsuarioCreacion(domain.getUsuarioCreacion());
				domainEquipamiento.setFechaCreacion(domain.getFechaCreacion());
				domainEquipamiento.setIpCreacion(domain.getIpCreacion());
			}else{
				domainEquipamiento.setUsuarioCreacion(domain.getUsuarioActualizacion());
				domainEquipamiento.setFechaCreacion(domain.getFechaActualizacion());
				domainEquipamiento.setIpCreacion(domain.getIpActualizacion());
			}
			result.add(domainEquipamiento);
		}
		return result;
		
	}
}
