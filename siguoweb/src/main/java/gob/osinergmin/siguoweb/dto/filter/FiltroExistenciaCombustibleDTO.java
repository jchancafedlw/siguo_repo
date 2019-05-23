package gob.osinergmin.siguoweb.dto.filter;

import java.io.Serializable;

public class FiltroExistenciaCombustibleDTO implements Serializable {
	
	private static final long serialVersionUID = 20190304001L;
	
	private String codigoTipoNivelExistenciaCombustibleMaestro;
	private String idDepartamento;
	private String idProvincia;
	private String idDistrito;
	private Long idZonaGeografica;
	private Long idUnidadSupervisada;
	private String codigoOsinergminUnidadSupervisada;
	private Long idProducto;
	private Long idAlmacenamiento;
	private Long idCompartimiento;
	private String codigoRiesgoNivelExistenciaCombustibleMaestro;
	private String usuario;
    
    private Integer rowsPerPage;
    private Integer startPage;   
    
    private String busquedaRealizada;

	public String getCodigoTipoNivelExistenciaCombustibleMaestro() {
		return codigoTipoNivelExistenciaCombustibleMaestro;
	}

	public void setCodigoTipoNivelExistenciaCombustibleMaestro(
			String codigoTipoNivelExistenciaCombustibleMaestro) {
		this.codigoTipoNivelExistenciaCombustibleMaestro = codigoTipoNivelExistenciaCombustibleMaestro;
	}

	public String getIdDepartamento() {
		return idDepartamento;
	}

	public void setIdDepartamento(String idDepartamento) {
		this.idDepartamento = idDepartamento;
	}

	public String getIdProvincia() {
		return idProvincia;
	}

	public void setIdProvincia(String idProvincia) {
		this.idProvincia = idProvincia;
	}

	public String getIdDistrito() {
		return idDistrito;
	}

	public void setIdDistrito(String idDistrito) {
		this.idDistrito = idDistrito;
	}

	public Long getIdZonaGeografica() {
		return idZonaGeografica;
	}

	public void setIdZonaGeografica(Long idZonaGeografica) {
		this.idZonaGeografica = idZonaGeografica;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public String getCodigoOsinergminUnidadSupervisada() {
		return codigoOsinergminUnidadSupervisada;
	}

	public void setCodigoOsinergminUnidadSupervisada(
			String codigoOsinergminUnidadSupervisada) {
		this.codigoOsinergminUnidadSupervisada = codigoOsinergminUnidadSupervisada;
	}

	public Long getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(Long idProducto) {
		this.idProducto = idProducto;
	}

	public Long getIdAlmacenamiento() {
		return idAlmacenamiento;
	}

	public void setIdAlmacenamiento(Long idAlmacenamiento) {
		this.idAlmacenamiento = idAlmacenamiento;
	}

	public Long getIdCompartimiento() {
		return idCompartimiento;
	}

	public void setIdCompartimiento(Long idCompartimiento) {
		this.idCompartimiento = idCompartimiento;
	}

	public String getCodigoRiesgoNivelExistenciaCombustibleMaestro() {
		return codigoRiesgoNivelExistenciaCombustibleMaestro;
	}

	public void setCodigoRiesgoNivelExistenciaCombustibleMaestro(
			String codigoRiesgoNivelExistenciaCombustibleMaestro) {
		this.codigoRiesgoNivelExistenciaCombustibleMaestro = codigoRiesgoNivelExistenciaCombustibleMaestro;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Integer getRowsPerPage() {
		return rowsPerPage;
	}

	public void setRowsPerPage(Integer rowsPerPage) {
		this.rowsPerPage = rowsPerPage;
	}

	public Integer getStartPage() {
		return startPage;
	}

	public void setStartPage(Integer startPage) {
		this.startPage = startPage;
	}

	public String getBusquedaRealizada() {
		return busquedaRealizada;
	}

	public void setBusquedaRealizada(String busquedaRealizada) {
		this.busquedaRealizada = busquedaRealizada;
	}

	@Override
	public String toString() {
		return "FiltroExistenciaCombustibleDTO [codigoTipoNivelExistenciaCombustibleMaestro="
				+ codigoTipoNivelExistenciaCombustibleMaestro
				+ ", idDepartamento="
				+ idDepartamento
				+ ", idProvincia="
				+ idProvincia
				+ ", idDistrito="
				+ idDistrito
				+ ", idZonaGeografica="
				+ idZonaGeografica
				+ ", idUnidadSupervisada="
				+ idUnidadSupervisada
				+ ", codigoOsinergminUnidadSupervisada="
				+ codigoOsinergminUnidadSupervisada
				+ ", idProducto="
				+ idProducto
				+ ", idAlmacenamiento="
				+ idAlmacenamiento
				+ ", idCompartimiento="
				+ idCompartimiento
				+ ", codigoRiesgoNivelExistenciaCombustibleMaestro="
				+ codigoRiesgoNivelExistenciaCombustibleMaestro
				+ ", usuario="
				+ usuario
				+ ", rowsPerPage="
				+ rowsPerPage
				+ ", startPage="
				+ startPage + ", busquedaRealizada=" + busquedaRealizada + "]";
	}

}
