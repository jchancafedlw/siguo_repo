package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;

public class NivelExistenciaCombustibleDTO implements Serializable {
	
	private static final long serialVersionUID = 20180921006L;
	
	private Long idNivelExistenciaCombustible;
	private Long idTipoNivelExistenciaCombustibleMaestro;
	private String codigoTipoNivelExistenciaCombustibleMaestro;
	private String nombreTipoNivelExistenciaCombustibleMaestro;
	private String idDepartamento;
	private String nombreDepartamento;
	private String idProvincia;
	private String nombreProvincia;
	private String idDistrito;
	private String nombreDistrito;
	private String nombreUbigeo;
	private Long idZonaGeografica;
	private String nombreZonaGeografica;
	private Long idUnidadSupervisada;
	private String codigoOsinergminUnidadSupervisada;
	private String codigoNombreUnidadSupervisada;
	private Long idProducto;
	private String nombreProducto;
	private Long idAlmacenamiento;
	private Long idCompartimiento;
	private String nombreComponenteAlmacenamiento;
	private Long idTipoUmbralAlertasNivelExistenciaCombustibleMaestro;
	private String nombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro;
	private String estadoNivelExistenciaCombustible;
	private String nombreEstadoNivelExistenciaCombustible;
	private ZonaGeograficaDTO zonaGeografica;
	private AlertaNivelExistenciaCombustibleDTO alertaRiesgoAlto;
	private AlertaNivelExistenciaCombustibleDTO alertaRiesgoMedio;
	private AlertaNivelExistenciaCombustibleDTO alertaRiesgoBajo;
	private String usuario;
	private String terminal;
	private Boolean anular;
	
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

	public String getCodigoTipoNivelExistenciaCombustibleMaestro() {
		return codigoTipoNivelExistenciaCombustibleMaestro;
	}

	public void setCodigoTipoNivelExistenciaCombustibleMaestro(
			String codigoTipoNivelExistenciaCombustibleMaestro) {
		this.codigoTipoNivelExistenciaCombustibleMaestro = codigoTipoNivelExistenciaCombustibleMaestro;
	}

	public String getNombreTipoNivelExistenciaCombustibleMaestro() {
		return nombreTipoNivelExistenciaCombustibleMaestro;
	}

	public void setNombreTipoNivelExistenciaCombustibleMaestro(
			String nombreTipoNivelExistenciaCombustibleMaestro) {
		this.nombreTipoNivelExistenciaCombustibleMaestro = nombreTipoNivelExistenciaCombustibleMaestro;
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

	public String getNombreUbigeo() {
		return nombreUbigeo;
	}

	public void setNombreUbigeo(String nombreUbigeo) {
		this.nombreUbigeo = nombreUbigeo;
	}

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

	public String getNombreProducto() {
		return nombreProducto;
	}

	public void setNombreProducto(String nombreProducto) {
		this.nombreProducto = nombreProducto;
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

	public String getNombreEstadoNivelExistenciaCombustible() {
		return nombreEstadoNivelExistenciaCombustible;
	}

	public void setNombreEstadoNivelExistenciaCombustible(
			String nombreEstadoNivelExistenciaCombustible) {
		this.nombreEstadoNivelExistenciaCombustible = nombreEstadoNivelExistenciaCombustible;
	}

	public ZonaGeograficaDTO getZonaGeografica() {
		return zonaGeografica;
	}

	public void setZonaGeografica(ZonaGeograficaDTO zonaGeografica) {
		this.zonaGeografica = zonaGeografica;
	}

	public AlertaNivelExistenciaCombustibleDTO getAlertaRiesgoAlto() {
		return alertaRiesgoAlto;
	}

	public void setAlertaRiesgoAlto(
			AlertaNivelExistenciaCombustibleDTO alertaRiesgoAlto) {
		this.alertaRiesgoAlto = alertaRiesgoAlto;
	}

	public AlertaNivelExistenciaCombustibleDTO getAlertaRiesgoMedio() {
		return alertaRiesgoMedio;
	}

	public void setAlertaRiesgoMedio(
			AlertaNivelExistenciaCombustibleDTO alertaRiesgoMedio) {
		this.alertaRiesgoMedio = alertaRiesgoMedio;
	}

	public AlertaNivelExistenciaCombustibleDTO getAlertaRiesgoBajo() {
		return alertaRiesgoBajo;
	}

	public void setAlertaRiesgoBajo(
			AlertaNivelExistenciaCombustibleDTO alertaRiesgoBajo) {
		this.alertaRiesgoBajo = alertaRiesgoBajo;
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
        return "NivelExistenciaCombustibleDTO{" + "idNivelExistenciaCombustible=" + idNivelExistenciaCombustible + '}';
    }
	
}
