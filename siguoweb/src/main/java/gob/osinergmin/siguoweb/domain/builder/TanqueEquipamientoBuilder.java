package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghTanqueAccesorio;
import gob.osinergmin.siguoweb.domain.PghTanqueAccesorioTmp;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamiento;
import gob.osinergmin.siguoweb.domain.PghTanqueEquipamientoTmp;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;

import org.springframework.beans.BeanUtils;

public class TanqueEquipamientoBuilder {
    
	public static TanqueEquipamientoDTO getDtoTanqueEquipamiento(PghTanqueEquipamiento domain){
		TanqueEquipamientoDTO dto = new TanqueEquipamientoDTO();
		BeanUtils.copyProperties(domain, dto);
		return dto;
	}
	
	public static PghTanqueEquipamiento getDominioTanqueEquipamiento(TanqueEquipamientoDTO dto){
		PghTanqueEquipamiento domain = new PghTanqueEquipamiento();
		BeanUtils.copyProperties(dto, domain);
		return domain;
	}
	
    public static PghTanqueEquipamientoTmp getDominioPghTanqueEquipamientoTmp(PghTanqueEquipamiento domain) {
    	PghTanqueEquipamientoTmp result = new PghTanqueEquipamientoTmp();
    	BeanUtils.copyProperties(domain, result);
    	return result;
    }
    
    public static PghTanqueEquipamientoTmp refreshPghTanqueEquipamientoTmp(PghTanqueEquipamientoTmp target, PghTanqueEquipamiento domain) {
    	BeanUtils.copyProperties(domain, target, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
    	return target;
    }

    public static PghTanqueEquipamientoTmp getDominioTanqueEquipamientoTmp(PghTanqueEquipamiento domain) {
    	PghTanqueEquipamientoTmp result = new PghTanqueEquipamientoTmp();
    	BeanUtils.copyProperties(domain, result);
    	return result;
    }
    
	public static TanqueAccesorioDTO getDtoTanqueAccesorio(PghTanqueAccesorio domain){
		TanqueAccesorioDTO dto = new TanqueAccesorioDTO();
		BeanUtils.copyProperties(domain, dto);
		if( domain.getIdDocumentoAdjunto() != null ){
			DocumentoAdjuntoDTO documentoAdjuntoDTO = new DocumentoAdjuntoDTO();
			documentoAdjuntoDTO.setIdDocumentoAdjunto(domain.getIdDocumentoAdjunto());
			dto.setDocumentoAdjunto(documentoAdjuntoDTO);
		}
		return dto;
	}
	
	public static PghTanqueAccesorio getDominioTanqueAccesorio(TanqueAccesorioDTO dto){
		PghTanqueAccesorio domain = new PghTanqueAccesorio();
		BeanUtils.copyProperties(dto, domain);
		return domain;
	}

    public static PghTanqueAccesorioTmp refreshPghTanqueAccesorioTmp(PghTanqueAccesorioTmp target, PghTanqueAccesorio domain) {
	 	BeanUtils.copyProperties(domain, target, new String[]{"usuarioCreacion", "fechaCreacion", "terminalCreacion", "usuarioActualizacion", "fechaActualizacion", "terminalActualizacion"});
	 	return target;
    }
	 
    public static PghTanqueAccesorioTmp getDominioTanqueAccesorioTmp(PghTanqueAccesorio domain) {
	 	PghTanqueAccesorioTmp result = new PghTanqueAccesorioTmp();
	 	BeanUtils.copyProperties(domain, result);
	 	return result;
    }
}
