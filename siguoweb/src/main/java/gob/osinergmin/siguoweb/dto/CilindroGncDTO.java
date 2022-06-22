package gob.osinergmin.siguoweb.dto;

import java.math.BigDecimal;

public class CilindroGncDTO extends gob.osinergmin.mdicommon.domain.dto.CilindroGncDTO{
	private String nombreFabricante;
	private BigDecimal presionTrabajo;
	private Long idUnidadPresionTrabajo;
	private String nroExpedienteIngreso;

	public String getNombreFabricante() {
		return nombreFabricante;
	}

	public void setNombreFabricante(String nombreFabricante) {
		this.nombreFabricante = nombreFabricante;
	}

	public BigDecimal getPresionTrabajo() {
		return presionTrabajo;
	}

	public void setPresionTrabajo(BigDecimal presionTrabajo) {
		this.presionTrabajo = presionTrabajo;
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
