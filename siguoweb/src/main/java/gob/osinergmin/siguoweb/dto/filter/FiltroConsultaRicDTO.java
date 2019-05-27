package gob.osinergmin.siguoweb.dto.filter;

import java.io.Serializable;
import java.util.Date;

import gob.osinergmin.siguoweb.enums.ListConsultaRicSortFieldEnum;
import gob.osinergmin.siguoweb.enums.SortOrder;

public class FiltroConsultaRicDTO implements Serializable {
	
	private static final long serialVersionUID = 20190222001L;
	
	private Long idTipoReporteRicMaestro;
	private String idDepartamento;
	private String idProvincia;
	private String idDistrito;
	private Long idZonaGeografica;
	private Long idUnidadSupervisada;
	private String codigoOsinergminUnidadSupervisada;
	private Long idProducto;
	private Long idCompartimiento;
	private String periodoRegistroDiarioInventarioCombustiblesDesde;
	private String periodoRegistroDiarioInventarioCombustiblesHasta;
	private Date fechaCorteRegistroDiarioInventarioCombustiblesDesde;
	private Date fechaCorteRegistroDiarioInventarioCombustiblesHasta;
	private Date fechaRegistroRegistroDiarioInventarioCombustiblesDesde;
	private Date fechaRegistroRegistroDiarioInventarioCombustiblesHasta;
	private String usuarioRegistroDiarioInventarioCombustibles;
	private Long idTipoCanalMaestro;
    private Long idTipoOperacionMaestro;
    private String vigenteHistorialRegistroDiarioInventarioCombustibles;
    private String filtrarPorProductoRankingModificacionesRic;
    private String tipoOperacionModificacionCapacidadCompraScop;
    private Date fechaOperacionModificacionCapacidadCompraScopDesde;
    private Date fechaOperacionModificacionCapacidadCompraScopHasta;
    private String estadoCausalBloqueoCapacidadCompraScop;
    private String estadoOperacionModificacionCapacidadCompraScop;
    private String usuario;

    private SortOrder sortOrder;
    private ListConsultaRicSortFieldEnum sortField;
    
    private Integer rowsPerPage;
    private Integer startPage;   
    
    private String busquedaRealizada;

	public Long getIdTipoReporteRicMaestro() {
		return idTipoReporteRicMaestro;
	}

	public void setIdTipoReporteRicMaestro(Long idTipoReporteRicMaestro) {
		this.idTipoReporteRicMaestro = idTipoReporteRicMaestro;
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

	public Long getIdCompartimiento() {
		return idCompartimiento;
	}

	public void setIdCompartimiento(Long idCompartimiento) {
		this.idCompartimiento = idCompartimiento;
	}

	public String getPeriodoRegistroDiarioInventarioCombustiblesDesde() {
		return periodoRegistroDiarioInventarioCombustiblesDesde;
	}

	public void setPeriodoRegistroDiarioInventarioCombustiblesDesde(
			String periodoRegistroDiarioInventarioCombustiblesDesde) {
		this.periodoRegistroDiarioInventarioCombustiblesDesde = periodoRegistroDiarioInventarioCombustiblesDesde;
	}

	public String getPeriodoRegistroDiarioInventarioCombustiblesHasta() {
		return periodoRegistroDiarioInventarioCombustiblesHasta;
	}

	public void setPeriodoRegistroDiarioInventarioCombustiblesHasta(
			String periodoRegistroDiarioInventarioCombustiblesHasta) {
		this.periodoRegistroDiarioInventarioCombustiblesHasta = periodoRegistroDiarioInventarioCombustiblesHasta;
	}

	public Date getFechaCorteRegistroDiarioInventarioCombustiblesDesde() {
		return fechaCorteRegistroDiarioInventarioCombustiblesDesde;
	}

	public void setFechaCorteRegistroDiarioInventarioCombustiblesDesde(
			Date fechaCorteRegistroDiarioInventarioCombustiblesDesde) {
		this.fechaCorteRegistroDiarioInventarioCombustiblesDesde = fechaCorteRegistroDiarioInventarioCombustiblesDesde;
	}

	public Date getFechaCorteRegistroDiarioInventarioCombustiblesHasta() {
		return fechaCorteRegistroDiarioInventarioCombustiblesHasta;
	}

	public void setFechaCorteRegistroDiarioInventarioCombustiblesHasta(
			Date fechaCorteRegistroDiarioInventarioCombustiblesHasta) {
		this.fechaCorteRegistroDiarioInventarioCombustiblesHasta = fechaCorteRegistroDiarioInventarioCombustiblesHasta;
	}

	public Date getFechaRegistroRegistroDiarioInventarioCombustiblesDesde() {
		return fechaRegistroRegistroDiarioInventarioCombustiblesDesde;
	}

	public void setFechaRegistroRegistroDiarioInventarioCombustiblesDesde(
			Date fechaRegistroRegistroDiarioInventarioCombustiblesDesde) {
		this.fechaRegistroRegistroDiarioInventarioCombustiblesDesde = fechaRegistroRegistroDiarioInventarioCombustiblesDesde;
	}

	public Date getFechaRegistroRegistroDiarioInventarioCombustiblesHasta() {
		return fechaRegistroRegistroDiarioInventarioCombustiblesHasta;
	}

	public void setFechaRegistroRegistroDiarioInventarioCombustiblesHasta(
			Date fechaRegistroRegistroDiarioInventarioCombustiblesHasta) {
		this.fechaRegistroRegistroDiarioInventarioCombustiblesHasta = fechaRegistroRegistroDiarioInventarioCombustiblesHasta;
	}

	public String getUsuarioRegistroDiarioInventarioCombustibles() {
		return usuarioRegistroDiarioInventarioCombustibles;
	}

	public void setUsuarioRegistroDiarioInventarioCombustibles(
			String usuarioRegistroDiarioInventarioCombustibles) {
		this.usuarioRegistroDiarioInventarioCombustibles = usuarioRegistroDiarioInventarioCombustibles;
	}

	public Long getIdTipoCanalMaestro() {
		return idTipoCanalMaestro;
	}

	public void setIdTipoCanalMaestro(Long idTipoCanalMaestro) {
		this.idTipoCanalMaestro = idTipoCanalMaestro;
	}

	public Long getIdTipoOperacionMaestro() {
		return idTipoOperacionMaestro;
	}

	public void setIdTipoOperacionMaestro(Long idTipoOperacionMaestro) {
		this.idTipoOperacionMaestro = idTipoOperacionMaestro;
	}

	public String getVigenteHistorialRegistroDiarioInventarioCombustibles() {
		return vigenteHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setVigenteHistorialRegistroDiarioInventarioCombustibles(
			String vigenteHistorialRegistroDiarioInventarioCombustibles) {
		this.vigenteHistorialRegistroDiarioInventarioCombustibles = vigenteHistorialRegistroDiarioInventarioCombustibles;
	}
	
	public String getFiltrarPorProductoRankingModificacionesRic() {
		return filtrarPorProductoRankingModificacionesRic;
	}

	public void setFiltrarPorProductoRankingModificacionesRic(
			String filtrarPorProductoRankingModificacionesRic) {
		this.filtrarPorProductoRankingModificacionesRic = filtrarPorProductoRankingModificacionesRic;
	}
	
	public String getTipoOperacionModificacionCapacidadCompraScop() {
		return tipoOperacionModificacionCapacidadCompraScop;
	}

	public void setTipoOperacionModificacionCapacidadCompraScop(
			String tipoOperacionModificacionCapacidadCompraScop) {
		this.tipoOperacionModificacionCapacidadCompraScop = tipoOperacionModificacionCapacidadCompraScop;
	}

	public Date getFechaOperacionModificacionCapacidadCompraScopDesde() {
		return fechaOperacionModificacionCapacidadCompraScopDesde;
	}

	public void setFechaOperacionModificacionCapacidadCompraScopDesde(
			Date fechaOperacionModificacionCapacidadCompraScopDesde) {
		this.fechaOperacionModificacionCapacidadCompraScopDesde = fechaOperacionModificacionCapacidadCompraScopDesde;
	}

	public Date getFechaOperacionModificacionCapacidadCompraScopHasta() {
		return fechaOperacionModificacionCapacidadCompraScopHasta;
	}

	public void setFechaOperacionModificacionCapacidadCompraScopHasta(
			Date fechaOperacionModificacionCapacidadCompraScopHasta) {
		this.fechaOperacionModificacionCapacidadCompraScopHasta = fechaOperacionModificacionCapacidadCompraScopHasta;
	}

	public String getEstadoCausalBloqueoCapacidadCompraScop() {
		return estadoCausalBloqueoCapacidadCompraScop;
	}

	public void setEstadoCausalBloqueoCapacidadCompraScop(
			String estadoCausalBloqueoCapacidadCompraScop) {
		this.estadoCausalBloqueoCapacidadCompraScop = estadoCausalBloqueoCapacidadCompraScop;
	}

	public String getEstadoOperacionModificacionCapacidadCompraScop() {
		return estadoOperacionModificacionCapacidadCompraScop;
	}

	public void setEstadoOperacionModificacionCapacidadCompraScop(
			String estadoOperacionModificacionCapacidadCompraScop) {
		this.estadoOperacionModificacionCapacidadCompraScop = estadoOperacionModificacionCapacidadCompraScop;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public SortOrder getSortOrder() {
		return sortOrder;
	}

	public void setSortOrder(SortOrder sortOrder) {
		this.sortOrder = sortOrder;
	}

	public ListConsultaRicSortFieldEnum getSortField() {
		return sortField;
	}

	public void setSortField(ListConsultaRicSortFieldEnum sortField) {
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
		return "FiltroConsultaRicDTO [idTipoReporteRicMaestro="
				+ idTipoReporteRicMaestro + ", idDepartamento="
				+ idDepartamento + ", idProvincia=" + idProvincia
				+ ", idDistrito=" + idDistrito + ", idZonaGeografica="
				+ idZonaGeografica + ", idUnidadSupervisada="
				+ idUnidadSupervisada + ", codigoOsinergminUnidadSupervisada="
				+ codigoOsinergminUnidadSupervisada + ", idProducto="
				+ idProducto + ", idCompartimiento=" + idCompartimiento
				+ ", periodoRegistroDiarioInventarioCombustiblesDesde="
				+ periodoRegistroDiarioInventarioCombustiblesDesde
				+ ", periodoRegistroDiarioInventarioCombustiblesHasta="
				+ periodoRegistroDiarioInventarioCombustiblesHasta
				+ ", fechaCorteRegistroDiarioInventarioCombustiblesDesde="
				+ fechaCorteRegistroDiarioInventarioCombustiblesDesde
				+ ", fechaCorteRegistroDiarioInventarioCombustiblesHasta="
				+ fechaCorteRegistroDiarioInventarioCombustiblesHasta
				+ ", fechaRegistroRegistroDiarioInventarioCombustiblesDesde="
				+ fechaRegistroRegistroDiarioInventarioCombustiblesDesde
				+ ", fechaRegistroRegistroDiarioInventarioCombustiblesHasta="
				+ fechaRegistroRegistroDiarioInventarioCombustiblesHasta
				+ ", usuarioRegistroDiarioInventarioCombustibles="
				+ usuarioRegistroDiarioInventarioCombustibles
				+ ", idTipoCanalMaestro=" + idTipoCanalMaestro
				+ ", idTipoOperacionMaestro=" + idTipoOperacionMaestro
				+ ", vigenteHistorialRegistroDiarioInventarioCombustibles="
				+ vigenteHistorialRegistroDiarioInventarioCombustibles
				+ ", filtrarPorProductoRankingModificacionesRic="
				+ filtrarPorProductoRankingModificacionesRic
				+ ", tipoOperacionModificacionCapacidadCompraScop="
				+ tipoOperacionModificacionCapacidadCompraScop
				+ ", fechaOperacionModificacionCapacidadCompraScopDesde="
				+ fechaOperacionModificacionCapacidadCompraScopDesde
				+ ", fechaOperacionModificacionCapacidadCompraScopHasta="
				+ fechaOperacionModificacionCapacidadCompraScopHasta
				+ ", estadoCausalBloqueoCapacidadCompraScop="
				+ estadoCausalBloqueoCapacidadCompraScop
				+ ", estadoOperacionModificacionCapacidadCompraScop="
				+ estadoOperacionModificacionCapacidadCompraScop + ", usuario="
				+ usuario + ", sortOrder=" + sortOrder + ", sortField="
				+ sortField + ", rowsPerPage=" + rowsPerPage + ", startPage="
				+ startPage + ", busquedaRealizada=" + busquedaRealizada + "]";
	}

}
