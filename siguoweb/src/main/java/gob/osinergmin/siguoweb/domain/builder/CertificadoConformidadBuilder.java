package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.siguoweb.domain.PghCertificadoConformidad;
import gob.osinergmin.siguoweb.dto.CertificadoConformidadViewDTO;

import java.util.ArrayList;
import java.util.List;

public class CertificadoConformidadBuilder {

    public static PghCertificadoConformidad getCertificadoConformidad(CertificadoConformidadViewDTO certificadoConformidadView) {
	PghCertificadoConformidad certificadoConformidad = new PghCertificadoConformidad();
	if (certificadoConformidadView != null) {
	    certificadoConformidad.setIdCertificadoConformidad(certificadoConformidadView.getIdCertificadoConformidad());
	    certificadoConformidad.setCodigoCertificado(certificadoConformidadView.getCodigoCertificado());
	    certificadoConformidad.setFechaVencimiento(certificadoConformidadView.getFechaVencimiento());
	    certificadoConformidad.setFechaEmision(certificadoConformidadView.getFechaEmision());
	    certificadoConformidad.setIdUnidadSupervisada(certificadoConformidadView.getIdUnidadSupervisada());
	    certificadoConformidad.setEstado(certificadoConformidadView.getEstado());
	    certificadoConformidad.setIdPlanta(certificadoConformidadView.getIdPlanta());
	    certificadoConformidad.setCapacidadTotal(certificadoConformidadView.getCapacidadTotal());
	    certificadoConformidad.setNombreFirmante(certificadoConformidadView.getNombreFirmante());
	    certificadoConformidad.setDniFirmante(certificadoConformidadView.getDniFirmante());
	    certificadoConformidad.setDescripcion(certificadoConformidadView.getDescripcion());
	}
	return certificadoConformidad;
    }

    public static CertificadoConformidadViewDTO getCertificadoConformidadView(PghCertificadoConformidad certificadoConformidad) {

	CertificadoConformidadViewDTO certificadoConformidadView = new CertificadoConformidadViewDTO();
	if (certificadoConformidad != null) {
	    certificadoConformidadView.setIdCertificadoConformidad(certificadoConformidad.getIdCertificadoConformidad());
	    certificadoConformidadView.setCodigoCertificado(certificadoConformidad.getCodigoCertificado());
	    certificadoConformidadView.setFechaVencimiento(certificadoConformidad.getFechaVencimiento());
	    certificadoConformidadView.setFechaEmision(certificadoConformidad.getFechaEmision());
	    certificadoConformidadView.setIdUnidadSupervisada(certificadoConformidad.getIdUnidadSupervisada());
	    certificadoConformidadView.setEstado(certificadoConformidad.getEstado());
	    certificadoConformidadView.setIdPlanta(certificadoConformidad.getIdPlanta());
	    certificadoConformidadView.setCapacidadTotal(certificadoConformidad.getCapacidadTotal());
	    certificadoConformidadView.setNombreFirmante(certificadoConformidad.getNombreFirmante());
	    certificadoConformidadView.setDniFirmante(certificadoConformidad.getDniFirmante());
	    certificadoConformidadView.setDescripcion(certificadoConformidad.getDescripcion());
	    
	    certificadoConformidadView.setFechaCreacion(certificadoConformidad.getFechaCreacion());
	    certificadoConformidadView.setUsuarioCreacion(certificadoConformidad.getUsuarioCreacion());
	}
	return certificadoConformidadView;
    }

    public static List<CertificadoConformidadViewDTO> getListCertificadoConformidadView(List<PghCertificadoConformidad> listaCertificadoConformidad) {
	List<CertificadoConformidadViewDTO> listaCertificadoConformidadView = new ArrayList<CertificadoConformidadViewDTO>();
	if (listaCertificadoConformidad != null) {
	    for (PghCertificadoConformidad certificadoConformidad : listaCertificadoConformidad) {
		CertificadoConformidadViewDTO certificadoConformidadView = getCertificadoConformidadView(certificadoConformidad);
		listaCertificadoConformidadView.add(certificadoConformidadView);
	    }
	}
	return listaCertificadoConformidadView;

    }
}
