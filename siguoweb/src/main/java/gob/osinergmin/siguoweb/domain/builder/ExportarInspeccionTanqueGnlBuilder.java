package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.ExportarInspeccionTanqueGnl;
import gob.osinergmin.siguoweb.dto.ExportarInspeccionTanqueGnlDTO;
import gob.osinergmin.siguoweb.dto.FiltroInspMantLimpDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;

public class ExportarInspeccionTanqueGnlBuilder {
	
	public static List<ExportarInspeccionTanqueGnlDTO> toDto(List<ExportarInspeccionTanqueGnl> domains) {
        List<ExportarInspeccionTanqueGnlDTO> result = new ArrayList<ExportarInspeccionTanqueGnlDTO>();
        for (ExportarInspeccionTanqueGnl domain : domains) {
        	ExportarInspeccionTanqueGnlDTO bean = toDto(domain);
            result.add(bean);
        }
        return result;
    } 
	
	public static ExportarInspeccionTanqueGnlDTO toDto(ExportarInspeccionTanqueGnl domain) {   
		ExportarInspeccionTanqueGnlDTO result = new ExportarInspeccionTanqueGnlDTO();
		BeanUtils.copyProperties(domain, result);
        return result;
	}
	
	public static List<FiltroInspMantLimpDTO> convert(List<ExportarInspeccionTanqueGnlDTO> dataExportacion) {
        List<FiltroInspMantLimpDTO> result = new ArrayList<FiltroInspMantLimpDTO>();
        for (ExportarInspeccionTanqueGnlDTO e: dataExportacion) {
        	FiltroInspMantLimpDTO f = new FiltroInspMantLimpDTO();
        	f.setIdUnidadSupervisada(e.getIdUnidadSupervisada());
        	f.setCodigoOsinergmin(e.getCodigoOsinergmin());
        	f.setNroRegistroHidrocarburo(e.getRegistroHidrocarburo());
        	f.setActividadPadre(e.getActividad());
        	f.setActividad(e.getAgenteInstalacion());
        	f.setDireccion(e.getDireccionOperativa());
        	f.setRuc(e.getRuc());
        	f.setNombreUnidad(e.getRazonSocial());
        	f.setDistrito(e.getDistrito());
        	f.setProvincia(e.getProvincia());
        	f.setDepartamento(e.getDepartamento());
        	result.add(f);
        }
        return result;
    } 
	
}
