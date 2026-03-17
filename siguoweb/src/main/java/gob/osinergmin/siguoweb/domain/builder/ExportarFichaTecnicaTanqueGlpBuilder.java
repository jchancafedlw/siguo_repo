package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.ExportarFichaTecnicaTanquesGlp;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaTanqueGlpDTO;

public class ExportarFichaTecnicaTanqueGlpBuilder {
	
	public static List<ExportarFichaTecnicaTanqueGlpDTO> toDTO(List<ExportarFichaTecnicaTanquesGlp> listaDomain) {
		List<ExportarFichaTecnicaTanqueGlpDTO> listDTO = new ArrayList<ExportarFichaTecnicaTanqueGlpDTO>();
		for(ExportarFichaTecnicaTanquesGlp item :listaDomain) {
			listDTO.add(toDTO(item));	
		}
		return listDTO;
	}
	
	public static ExportarFichaTecnicaTanqueGlpDTO toDTO(ExportarFichaTecnicaTanquesGlp domain) {
		ExportarFichaTecnicaTanqueGlpDTO dto = new ExportarFichaTecnicaTanqueGlpDTO();
		dto.setIdItem(domain.getIdItem());
		dto.setIdUnidadSupervisada(domain.getIdUnidadSupervisada());
		dto.setCodigoOsinergmin(domain.getCodigoOsinergmin());
		dto.setRegistroHidrocarburo(domain.getRegistroHidrocarburo());
		dto.setEstadoRHO(domain.getEstadoRHO());
		dto.setRazonSocial(domain.getRazonSocial());
		dto.setIdAgenteActividad(domain.getIdAgenteActividad());
		dto.setDescripcionAgenteActividad(domain.getDescripcionAgenteActividad());
		dto.setNumeroTanque(domain.getNumeroTanque());
		dto.setNumeroSerieTanque(domain.getNumeroSerieTanque());
		dto.setEstadoTanque(domain.getEstadoTanque());
		dto.setMesFabricacionTanque(domain.getMesFabricacionTanque());
		dto.setAnioFabricacionTanque(domain.getAnioFabricacionTanque());
		dto.setNombreFabricanteTanque(domain.getNombreFabricanteTanque());
		dto.setFechaInstalacionTanque(domain.getFechaInstalacionTanque());
		dto.setCuentaSistemaRedundanteTanque(domain.getCuentaSistemaRedundanteTanque());
		dto.setFormaMontajeTanque(domain.getFormaMontajeTanque());
		dto.setPropietarioTanque(domain.getPropietarioTanque());
		dto.setCodigoAsmeSeccionDivisionEdicion(domain.getCodigoAsmeSeccionDivisionEdicion());
		dto.setCapacidadTanqueFabricacion(domain.getCapacidadTanqueFabricacion());
		dto.setTipoTanqueFabricacion(domain.getTipoTanqueFabricacion());
		dto.setMaximoPresionTrabajoAdmisible(domain.getMaximoPresionTrabajoAdmisible());
		dto.setPresionPruebaHidrostatica(domain.getPresionPruebaHidrostatica());
		dto.setMaterialCuerpo(domain.getMaterialCuerpo());
		dto.setEspesorNominalCuerpo(domain.getEspesorNominalCuerpo());
		dto.setLongitudTotalCuerpo(domain.getLongitudTotalCuerpo());
		dto.setDiametroInteriorCuerpo(domain.getDiametroInteriorCuerpo());
		dto.setMaterialCabezal(domain.getMaterialCabezal());
		dto.setEspesorNominalCabezal(domain.getEspesorNominalCabezal());
		dto.setNumeroCertificadoCertConformidad(domain.getNumeroCertificadoCertConformidad());
		dto.setOrganismoCertConformidad(domain.getOrganismoCertConformidad());
		dto.setFechaCertConformidad(domain.getFechaCertConformidad());
		dto.setNumeroCertificadoAutorizacionFabricanteReporteDato(domain.getNumeroCerticadoAutorizacionFabricanteReporteDato());
		dto.setAgenciaAutorizadaNationaBoardReporteDato(domain.getAgenciaAutorizadaNationaBoardReporteDato());
		dto.setInspeccionAutorizadoReporteDato(domain.getInspeccionAutorizadoReporteDato());
		dto.setFechaInspeccionReporteDato(domain.getFechaInspeccionReporteDato());
		dto.setNumeroCertificadoInspeccion(domain.getNumeroCertificadoInspeccion());
		dto.setOrganismoInspeccionCertificadoInspeccion(domain.getOrganismoInspeccionCertificadoInspeccion());
		dto.setCodigoInspeccionCertificadoInspeccion(domain.getCodigoInspeccionCertificadoInspeccion());
		dto.setFechaCertificacionCertificadoInspeccion(domain.getFechaCertificacionCertificadoInspeccion());
		dto.setVidaRemanenteCertificadoInspeccion(domain.getVidaRemanenteCertificadoInspeccion());
		dto.setFechaProximaInspeccionExternaCertificadoInspeccion(domain.getFechaProximaInspeccionExternaCertificadoInspeccion());
		dto.setFechaProximaInspeccionInternaCertificadoInspeccion(domain.getFechaProximaInspeccionInternaCertificadoInspeccion());
		dto.setInformacionEnviada(domain.getInformacionEnviada());
		return dto;
	}
}
