package gob.osinergmin.siguoweb.dto;

import java.math.BigDecimal;

public class CilindroGnvDTO extends gob.osinergmin.mdicommon.domain.dto.CilindroGnvDTO{
	private String nombreFabricante;
	private BigDecimal presionTrabajo;
	private Long idUnidadPresionTrabajo;
	private String nroExpedienteIngreso;
	
	public BigDecimal getPresionTrabajo() {
		return presionTrabajo;
	}

	public void setPresionTrabajo(BigDecimal presionTrabajo) {
		this.presionTrabajo = presionTrabajo;
	}

	public String getNombreFabricante() {
		return nombreFabricante;
	}

	public void setNombreFabricante(String nombreFabricante) {
		this.nombreFabricante = nombreFabricante;
	}

	public Long getIdUnidadPresionTrabajo() {
		return idUnidadPresionTrabajo;
	}

	public void setIdUnidadPresionTrabajo(Long idUnidadPresionTrabajo) {
		this.idUnidadPresionTrabajo = idUnidadPresionTrabajo;
	}

	public String getNroExpedienteIngreso() {
		return nroExpedienteIngreso;
	}

	public void setNroExpedienteIngreso(String nroExpedienteIngreso) {
		this.nroExpedienteIngreso = nroExpedienteIngreso;
	}
	
}
