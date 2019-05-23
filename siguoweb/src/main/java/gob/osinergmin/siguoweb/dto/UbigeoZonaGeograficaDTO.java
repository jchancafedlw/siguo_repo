package gob.osinergmin.siguoweb.dto;

public class UbigeoZonaGeograficaDTO {
	private Long idUbigeoZonaGeografica;
	private Long idZonaGeografica;
	private String idDepartamento;
	private String nombreDepartamento;
	private String idProvincia;
	private String nombreProvincia;
	private String idDistrito;
	private String nombreDistrito;
	private String estadoUbigeoZonaGeografica;
	private String usuario;
	private String terminal;
	private Boolean anular;
	
	public Long getIdUbigeoZonaGeografica() {
		return idUbigeoZonaGeografica;
	}
	
	public void setIdUbigeoZonaGeografica(Long idUbigeoZonaGeografica) {
		this.idUbigeoZonaGeografica = idUbigeoZonaGeografica;
	}
	
	public Long getIdZonaGeografica() {
		return idZonaGeografica;
	}
	
	public void setIdZonaGeografica(Long idZonaGeografica) {
		this.idZonaGeografica = idZonaGeografica;
	}
	
	public String getIdDepartamento() {
		return idDepartamento;
	}
	
	public void setIdDepartamento(String idDepartamento) {
		this.idDepartamento = idDepartamento;
	}
	
	public String getNombreDepartamento() {
		return nombreDepartamento;
	}
	
	public void setNombreDepartamento(String nombreDepartamento) {
		this.nombreDepartamento = nombreDepartamento;
	}
	
	public String getIdProvincia() {
		return idProvincia;
	}
	
	public void setIdProvincia(String idProvincia) {
		this.idProvincia = idProvincia;
	}
	
	public String getNombreProvincia() {
		return nombreProvincia;
	}
	
	public void setNombreProvincia(String nombreProvincia) {
		this.nombreProvincia = nombreProvincia;
	}
	
	public String getIdDistrito() {
		return idDistrito;
	}
	
	public void setIdDistrito(String idDistrito) {
		this.idDistrito = idDistrito;
	}
	
	public String getNombreDistrito() {
		return nombreDistrito;
	}
	
	public void setNombreDistrito(String nombreDistrito) {
		this.nombreDistrito = nombreDistrito;
	}
	
	public String getEstadoUbigeoZonaGeografica() {
		return estadoUbigeoZonaGeografica;
	}
	
	public void setEstadoUbigeoZonaGeografica(String estadoUbigeoZonaGeografica) {
		this.estadoUbigeoZonaGeografica = estadoUbigeoZonaGeografica;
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
        if(!(object instanceof UbigeoZonaGeograficaDTO)){
            return false;
        }
        UbigeoZonaGeograficaDTO other = (UbigeoZonaGeograficaDTO)object;
        if((this.idUbigeoZonaGeografica == null && other.idUbigeoZonaGeografica != null) || (this.idUbigeoZonaGeografica != null && !this.idUbigeoZonaGeografica.equals(other.idUbigeoZonaGeografica))){
            return false;
        }
        return true;
    }
	
	@Override
    public String toString() {
        return "UbigeoZonaGeograficaDTO{" + "idUbigeoZonaGeografica=" + idUbigeoZonaGeografica + '}';
    }
	
}
