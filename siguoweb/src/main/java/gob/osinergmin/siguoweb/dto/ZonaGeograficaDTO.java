package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.util.List;


public class ZonaGeograficaDTO implements Serializable {
	
	private static final long serialVersionUID = 20180921006L;

	private Long idZonaGeografica;
	private String nombreZonaGeografica;
	private String estadoZonaGeografica;
	private String nombreEstadoZonaGeografica;
	private List<UbigeoZonaGeograficaDTO> ubigeos;
	private String usuario;
	private String terminal;
	private Boolean anular;
	
	public Long getIdZonaGeografica() {
		return idZonaGeografica;
	}
	
	public void setIdZonaGeografica(Long idZonaGeografica) {
		this.idZonaGeografica = idZonaGeografica;
	}
	
	public String getNombreZonaGeografica() {
		return nombreZonaGeografica;
	}
	
	public void setNombreZonaGeografica(String nombreZonaGeografica) {
		this.nombreZonaGeografica = nombreZonaGeografica;
	}
	
	public String getEstadoZonaGeografica() {
		return estadoZonaGeografica;
	}
	
	public void setEstadoZonaGeografica(String estadoZonaGeografica) {
		this.estadoZonaGeografica = estadoZonaGeografica;
	}

	public String getNombreEstadoZonaGeografica() {
		return nombreEstadoZonaGeografica;
	}

	public void setNombreEstadoZonaGeografica(String nombreEstadoZonaGeografica) {
		this.nombreEstadoZonaGeografica = nombreEstadoZonaGeografica;
	}

	public List<UbigeoZonaGeograficaDTO> getUbigeos() {
		return ubigeos;
	}

	public void setUbigeos(List<UbigeoZonaGeograficaDTO> ubigeos) {
		this.ubigeos = ubigeos;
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
        return "ZonaGeograficaDTO{" + "idZonaGeografica=" + idZonaGeografica + '}';
    }
	
}
