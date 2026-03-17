package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.ExportarFichaTecnicaAccesorioTanquesGlp;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaAccesorioTanqueGlpDTO;

public class ExportarFichaTecnicaAccesorioTanqueGlpBuilder {
	
	public static List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> toDTO(List<ExportarFichaTecnicaAccesorioTanquesGlp> listaDomain) {
		List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> listDTO = new ArrayList<ExportarFichaTecnicaAccesorioTanqueGlpDTO>();
		for(ExportarFichaTecnicaAccesorioTanquesGlp item :listaDomain) {
			listDTO.add(toDTO(item));	
		}
		return listDTO;
	}
	
	public static ExportarFichaTecnicaAccesorioTanqueGlpDTO toDTO(ExportarFichaTecnicaAccesorioTanquesGlp domain) {
		ExportarFichaTecnicaAccesorioTanqueGlpDTO dto = new ExportarFichaTecnicaAccesorioTanqueGlpDTO();
		dto.setIdItem(domain.getIdItem());
		dto.setIdUnidadSupervisada(domain.getIdUnidadSupervisada());
		dto.setCodigoOsinergmin(domain.getCodigoOsinergmin());
		dto.setRegistroHidrocarburo(domain.getRegistroHidrocarburo());
		dto.setEstadoRHO(domain.getEstadoRHO());
		dto.setRazonSocial(domain.getRazonSocial());
		dto.setIdAgenteActividad(domain.getIdAgenteActividad());
		dto.setDescripcionAccesorio(domain.getDescripcionAccesorio());
		dto.setDescripcionAgenteActividad(domain.getDescripcionAgenteActividad());
		dto.setNumeroTanque(domain.getNumeroTanque());
		dto.setNumeroSerieTanque(domain.getNumeroSerieTanque());
		dto.setDescripcionServicio(domain.getDescripcionServicio());
		dto.setDescripcionAgenteActividad(domain.getDescripcionAgenteActividad());
		dto.setDescripcionArchivoAdjunto(domain.getDescripcionArchivoAdjunto());
		dto.setMarca(domain.getMarca());
		dto.setModelo(domain.getModelo());
		dto.setDatosFabricacion(domain.getDatosFabricacion());
		dto.setInformacionEnviada(domain.getInformacionEnviada());
		return dto;
	}
}
