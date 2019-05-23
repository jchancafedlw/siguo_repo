package gob.osinergmin.siguoweb.dto.filter;

import java.io.Serializable;

import gob.osinergmin.siguoweb.enums.ListNivelExistenciaCombustibleSortFieldEnum;
import gob.osinergmin.siguoweb.enums.SortOrder;

public class FiltroNivelExistenciaCombustibleDTO implements Serializable {
	
	private static final long serialVersionUID = 20180922002L;
	
	private Long idNivelExistenciaCombustible;
	private Long idTipoNivelExistenciaCombustibleMaestro;
	private String idDepartamento;
	private String idProvincia;
	private String idDistrito;
	private Long idZonaGeografica;
	private Long idUnidadSupervisada;
	private String codigoNombreUnidadSupervisada;
	private Long idProducto;
	private Long idAlmacenamiento;
	private Long idCompartimiento;
	private String nombreComponenteAlmacenamiento;
	private Long idTipoUmbralAlertasNivelExistenciaCombustibleMaestro;
	private String nombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro;
	private String estadoNivelExistenciaCombustible;
	private Integer idNivelExistenciaCombustibleModificar;
    private Integer idNivelExistenciaCombustibleAnular;

    private SortOrder sortOrder;
    private ListNivelExistenciaCombustibleSortFieldEnum sortField;
    
    private Integer rowsPerPage;
    private Integer startPage;   
    
    private String busquedaRealizada;

	public Long getIdNivelExistenciaCombustible() {
		return idNivelExistenciaCombustible;
	}

	public void setIdNivelExistenciaCombustible(Long idNivelExistenciaCombustible) {
		this.idNivelExistenciaCombustible = idNivelExistenciaCombustible;
	}

	public Long getIdTipoNivelExistenciaCombustibleMaestro() {
		return idTipoNivelExistenciaCombustibleMaestro;
	}

	public void setIdTipoNivelExistenciaCombustibleMaestro(
			Long idTipoNivelExistenciaCombustibleMaestro) {
		this.idTipoNivelExistenciaCombustibleMaestro = idTipoNivelExistenciaCombustibleMaestro;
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

	public String getCodigoNombreUnidadSupervisada() {
		return codigoNombreUnidadSupervisada;
	}

	public void setCodigoNombreUnidadSupervisada(
			String codigoNombreUnidadSupervisada) {
		this.codigoNombreUnidadSupervisada = codigoNombreUnidadSupervisada;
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

	public String getNombreComponenteAlmacenamiento() {
		return nombreComponenteAlmacenamiento;
	}

	public void setNombreComponenteAlmacenamiento(
			String nombreComponenteAlmacenamiento) {
		this.nombreComponenteAlmacenamiento = nombreComponenteAlmacenamiento;
	}

	public Long getIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro() {
		return idTipoUmbralAlertasNivelExistenciaCombustibleMaestro;
	}

	public void setIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro(
			Long idTipoUmbralAlertasNivelExistenciaCombustibleMaestro) {
		this.idTipoUmbralAlertasNivelExistenciaCombustibleMaestro = idTipoUmbralAlertasNivelExistenciaCombustibleMaestro;
	}

	public String getNombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro() {
		return nombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro;
	}

	public void setNombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro(
			String nombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro) {
		this.nombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro = nombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro;
	}

	public String getEstadoNivelExistenciaCombustible() {
		return estadoNivelExistenciaCombustible;
	}

	public void setEstadoNivelExistenciaCombustible(
			String estadoNivelExistenciaCombustible) {
		this.estadoNivelExistenciaCombustible = estadoNivelExistenciaCombustible;
	}

	public Integer getIdNivelExistenciaCombustibleModificar() {
		return idNivelExistenciaCombustibleModificar;
	}

	public void setIdNivelExistenciaCombustibleModificar(
			Integer idNivelExistenciaCombustibleModificar) {
		this.idNivelExistenciaCombustibleModificar = idNivelExistenciaCombustibleModificar;
	}

	public Integer getIdNivelExistenciaCombustibleAnular() {
		return idNivelExistenciaCombustibleAnular;
	}

	public void setIdNivelExistenciaCombustibleAnular(
			Integer idNivelExistenciaCombustibleAnular) {
		this.idNivelExistenciaCombustibleAnular = idNivelExistenciaCombustibleAnular;
	}

	public SortOrder getSortOrder() {
		return sortOrder;
	}

	public void setSortOrder(SortOrder sortOrder) {
		this.sortOrder = sortOrder;
	}

	public ListNivelExistenciaCombustibleSortFieldEnum getSortField() {
		return sortField;
	}

	public void setSortField(ListNivelExistenciaCombustibleSortFieldEnum sortField) {
		this.sortField = sortField;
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
		return "FiltroNivelExistenciaCombustibleDTO [idNivelExistenciaCombustible="
				+ idNivelExistenciaCombustible
				+ ", idTipoNivelExistenciaCombustibleMaestro="
				+ idTipoNivelExistenciaCombustibleMaestro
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
				+ ", codigoNombreUnidadSupervisada="
				+ codigoNombreUnidadSupervisada
				+ ", idProducto="
				+ idProducto
				+ ", idAlmacenamiento="
				+ idAlmacenamiento
				+ ", idCompartimiento="
				+ idCompartimiento
				+ ", nombreComponenteAlmacenamiento="
				+ nombreComponenteAlmacenamiento
				+ ", idTipoUmbralAlertasNivelExistenciaCombustibleMaestro="
				+ idTipoUmbralAlertasNivelExistenciaCombustibleMaestro
				+ ", nombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro="
				+ nombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro
				+ ", estadoNivelExistenciaCombustible="
				+ estadoNivelExistenciaCombustible
				+ ", idNivelExistenciaCombustibleModificar="
				+ idNivelExistenciaCombustibleModificar
				+ ", idNivelExistenciaCombustibleAnular="
				+ idNivelExistenciaCombustibleAnular
				+ ", sortOrder="
				+ sortOrder
				+ ", sortField="
				+ sortField
				+ ", rowsPerPage="
				+ rowsPerPage
				+ ", startPage="
				+ startPage
				+ ", busquedaRealizada=" + busquedaRealizada + "]";
	}

}
