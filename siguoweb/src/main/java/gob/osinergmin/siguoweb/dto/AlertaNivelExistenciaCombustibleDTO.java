package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

public class AlertaNivelExistenciaCombustibleDTO implements Serializable {
	
	private static final long serialVersionUID = 20180921006L;
	
	private Long idAlertaNivelExistenciaCombustible;
	private Long idNivelExistenciaCombustible;
	private Long idRiesgoNivelExistenciaCombustibleMaestro;
	private String envioActivoEmailsAlertaNivelExistenciaCombustible;
	private Long idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro;
	private String nombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro;
	private BigDecimal umbralSuperiorAlertaNivelExistenciaCombustible;
	private BigDecimal umbralInferiorAlertaNivelExistenciaCombustible;
	private String asuntoEmailAlertaNivelExistenciaCombustible;
	private String cuerpoEmailAlertaNivelExistenciaCombustible;
	private String estadoAlertaNivelExistenciaCombustible;
	private List<DestinatarioAlertaNivelExistenciaCombustibleDTO> destinatarios;
	private String usuario;
	private String terminal;
	private Boolean anular;
	
	public Long getIdAlertaNivelExistenciaCombustible() {
		return idAlertaNivelExistenciaCombustible;
	}

	public void setIdAlertaNivelExistenciaCombustible(
			Long idAlertaNivelExistenciaCombustible) {
		this.idAlertaNivelExistenciaCombustible = idAlertaNivelExistenciaCombustible;
	}

	public Long getIdNivelExistenciaCombustible() {
		return idNivelExistenciaCombustible;
	}

	public void setIdNivelExistenciaCombustible(Long idNivelExistenciaCombustible) {
		this.idNivelExistenciaCombustible = idNivelExistenciaCombustible;
	}

	public Long getIdRiesgoNivelExistenciaCombustibleMaestro() {
		return idRiesgoNivelExistenciaCombustibleMaestro;
	}

	public void setIdRiesgoNivelExistenciaCombustibleMaestro(
			Long idRiesgoNivelExistenciaCombustibleMaestro) {
		this.idRiesgoNivelExistenciaCombustibleMaestro = idRiesgoNivelExistenciaCombustibleMaestro;
	}

	public String getEnvioActivoEmailsAlertaNivelExistenciaCombustible() {
		return envioActivoEmailsAlertaNivelExistenciaCombustible;
	}

	public void setEnvioActivoEmailsAlertaNivelExistenciaCombustible(
			String envioActivoEmailsAlertaNivelExistenciaCombustible) {
		this.envioActivoEmailsAlertaNivelExistenciaCombustible = envioActivoEmailsAlertaNivelExistenciaCombustible;
	}

	public Long getIdFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro() {
		return idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro;
	}

	public void setIdFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro(
			Long idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro) {
		this.idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro = idFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro;
	}

	public String getNombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro() {
		return nombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro;
	}

	public void setNombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro(
			String nombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro) {
		this.nombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro = nombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro;
	}

	public BigDecimal getUmbralSuperiorAlertaNivelExistenciaCombustible() {
		return umbralSuperiorAlertaNivelExistenciaCombustible;
	}

	public void setUmbralSuperiorAlertaNivelExistenciaCombustible(
			BigDecimal umbralSuperiorAlertaNivelExistenciaCombustible) {
		this.umbralSuperiorAlertaNivelExistenciaCombustible = umbralSuperiorAlertaNivelExistenciaCombustible;
	}

	public BigDecimal getUmbralInferiorAlertaNivelExistenciaCombustible() {
		return umbralInferiorAlertaNivelExistenciaCombustible;
	}

	public void setUmbralInferiorAlertaNivelExistenciaCombustible(
			BigDecimal umbralInferiorAlertaNivelExistenciaCombustible) {
		this.umbralInferiorAlertaNivelExistenciaCombustible = umbralInferiorAlertaNivelExistenciaCombustible;
	}

	public String getAsuntoEmailAlertaNivelExistenciaCombustible() {
		return asuntoEmailAlertaNivelExistenciaCombustible;
	}

	public void setAsuntoEmailAlertaNivelExistenciaCombustible(
			String asuntoEmailAlertaNivelExistenciaCombustible) {
		this.asuntoEmailAlertaNivelExistenciaCombustible = asuntoEmailAlertaNivelExistenciaCombustible;
	}

	public String getCuerpoEmailAlertaNivelExistenciaCombustible() {
		return cuerpoEmailAlertaNivelExistenciaCombustible;
	}

	public void setCuerpoEmailAlertaNivelExistenciaCombustible(
			String cuerpoEmailAlertaNivelExistenciaCombustible) {
		this.cuerpoEmailAlertaNivelExistenciaCombustible = cuerpoEmailAlertaNivelExistenciaCombustible;
	}

	public String getEstadoAlertaNivelExistenciaCombustible() {
		return estadoAlertaNivelExistenciaCombustible;
	}

	public void setEstadoAlertaNivelExistenciaCombustible(
			String estadoAlertaNivelExistenciaCombustible) {
		this.estadoAlertaNivelExistenciaCombustible = estadoAlertaNivelExistenciaCombustible;
	}

	public List<DestinatarioAlertaNivelExistenciaCombustibleDTO> getDestinatarios() {
		return destinatarios;
	}

	public void setDestinatarios(
			List<DestinatarioAlertaNivelExistenciaCombustibleDTO> destinatarios) {
		this.destinatarios = destinatarios;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getTerminal() {
		return terminal;
	}

	public void setTerminal(String terminal) {
		this.terminal = terminal;
	}

	public Boolean getAnular() {
		return anular;
	}

	public void setAnular(Boolean anular) {
		this.anular = anular;
	}
	
	@Override
    public String toString() {
        return "AlertaNivelExistenciaCombustibleDTO{" + "idAlertaNivelExistenciaCombustible=" + idAlertaNivelExistenciaCombustible + '}';
    }
	
}
