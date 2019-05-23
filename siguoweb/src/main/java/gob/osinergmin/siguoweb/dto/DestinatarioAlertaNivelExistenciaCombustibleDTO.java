package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;

public class DestinatarioAlertaNivelExistenciaCombustibleDTO implements Serializable {
	
	private static final long serialVersionUID = 20180921006L;
	
	private Long idDestinatarioAlertaNivelExistenciaCombustible;
	private Long idAlertaNivelExistenciaCombustible;
	private String emailDestinatarioAlertaNivelExistenciaCombustible;
	private String estadoDestinatarioAlertaNivelExistenciaCombustible;
	private String usuario;
	private String terminal;
	private Boolean anular;

	public Long getIdDestinatarioAlertaNivelExistenciaCombustible() {
		return idDestinatarioAlertaNivelExistenciaCombustible;
	}

	public void setIdDestinatarioAlertaNivelExistenciaCombustible(
			Long idDestinatarioAlertaNivelExistenciaCombustible) {
		this.idDestinatarioAlertaNivelExistenciaCombustible = idDestinatarioAlertaNivelExistenciaCombustible;
	}

	public Long getIdAlertaNivelExistenciaCombustible() {
		return idAlertaNivelExistenciaCombustible;
	}

	public void setIdAlertaNivelExistenciaCombustible(
			Long idAlertaNivelExistenciaCombustible) {
		this.idAlertaNivelExistenciaCombustible = idAlertaNivelExistenciaCombustible;
	}

	public String getEmailDestinatarioAlertaNivelExistenciaCombustible() {
		return emailDestinatarioAlertaNivelExistenciaCombustible;
	}

	public void setEmailDestinatarioAlertaNivelExistenciaCombustible(
			String emailDestinatarioAlertaNivelExistenciaCombustible) {
		this.emailDestinatarioAlertaNivelExistenciaCombustible = emailDestinatarioAlertaNivelExistenciaCombustible;
	}

	public String getEstadoDestinatarioAlertaNivelExistenciaCombustible() {
		return estadoDestinatarioAlertaNivelExistenciaCombustible;
	}

	public void setEstadoDestinatarioAlertaNivelExistenciaCombustible(
			String estadoDestinatarioAlertaNivelExistenciaCombustible) {
		this.estadoDestinatarioAlertaNivelExistenciaCombustible = estadoDestinatarioAlertaNivelExistenciaCombustible;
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
    public boolean equals(Object object){
        if(!(object instanceof DestinatarioAlertaNivelExistenciaCombustibleDTO)){
            return false;
        }
        DestinatarioAlertaNivelExistenciaCombustibleDTO other = (DestinatarioAlertaNivelExistenciaCombustibleDTO)object;
        if((this.idDestinatarioAlertaNivelExistenciaCombustible == null && other.idDestinatarioAlertaNivelExistenciaCombustible != null) || (this.idDestinatarioAlertaNivelExistenciaCombustible != null && !this.idDestinatarioAlertaNivelExistenciaCombustible.equals(other.idDestinatarioAlertaNivelExistenciaCombustible))){
            return false;
        }
        return true;
    }
	
	@Override
    public String toString() {
        return "DestinatarioAlertaNivelExistenciaCombustibleDTO{" + "idDestinatarioAlertaNivelExistenciaCombustible=" + idDestinatarioAlertaNivelExistenciaCombustible + '}';
    }
	
}
