package gob.osinergmin.siguoweb.dto;

import java.math.BigDecimal;

public class ConfiguracionDTO {

	private Long idActividad;
	private Long idUnidadMedida;
	private String flagDatosArtefactoNaval;
	private String flagDatosSolidario;
	private String flagDatosTransporte;
	private String flagDatosGnv;
	private BigDecimal maximaCapacidad;
	private BigDecimal minimaCapacidad;
	private Long version;

	public Long getIdActividad() {
		return idActividad;
	}

	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}

	public Long getIdUnidadMedida() {
		return idUnidadMedida;
	}

	public void setIdUnidadMedida(Long idUnidadMedida) {
		this.idUnidadMedida = idUnidadMedida;
	}

	public String getFlagDatosArtefactoNaval() {
		return flagDatosArtefactoNaval;
	}

	public void setFlagDatosArtefactoNaval(String flagDatosArtefactoNaval) {
		this.flagDatosArtefactoNaval = flagDatosArtefactoNaval;
	}

	public String getFlagDatosSolidario() {
		return flagDatosSolidario;
	}

	public void setFlagDatosSolidario(String flagDatosSolidario) {
		this.flagDatosSolidario = flagDatosSolidario;
	}

	public String getFlagDatosTransporte() {
		return flagDatosTransporte;
	}

	public void setFlagDatosTransporte(String flagDatosTransporte) {
		this.flagDatosTransporte = flagDatosTransporte;
	}

	public String getFlagDatosGnv() {
		return flagDatosGnv;
	}

	public void setFlagDatosGnv(String flagDatosGnv) {
		this.flagDatosGnv = flagDatosGnv;
	}

	public BigDecimal getMaximaCapacidad() {
		return maximaCapacidad;
	}

	public void setMaximaCapacidad(BigDecimal maximaCapacidad) {
		this.maximaCapacidad = maximaCapacidad;
	}

	public BigDecimal getMinimaCapacidad() {
		return minimaCapacidad;
	}

	public void setMinimaCapacidad(BigDecimal minimaCapacidad) {
		this.minimaCapacidad = minimaCapacidad;
	}

	public Long getVersion() {
		return version;
	}

	public void setVersion(Long version) {
		this.version = version;
	}

}
