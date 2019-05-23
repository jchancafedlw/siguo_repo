package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class ExistenciaCombustibleDTO implements Serializable {
	
	private static final long serialVersionUID = 20190304002L;
	
	private String departamento;
	private String provincia;
	private String distrito;
	private String zonaGeografica;
	private String evp;
	private String producto;
	private String componenteAlmacenamiento;
	private String unidadMedida;
	private BigDecimal capacidadTotal;
	private BigDecimal capacidadOcupada;
	private BigDecimal capacidadDisponible;
	private String codigoRiesgoNivelExistencia;
	private String nombreRiesgoNivelExistencia;
	
	public String getDepartamento() {
		return departamento;
	}
	
	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}
	
	public String getProvincia() {
		return provincia;
	}
	
	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}
	
	public String getDistrito() {
		return distrito;
	}
	
	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}
	
	public String getZonaGeografica() {
		return zonaGeografica;
	}
	
	public void setZonaGeografica(String zonaGeografica) {
		this.zonaGeografica = zonaGeografica;
	}
	
	public String getEvp() {
		return evp;
	}
	
	public void setEvp(String evp) {
		this.evp = evp;
	}
	
	public String getProducto() {
		return producto;
	}
	
	public void setProducto(String producto) {
		this.producto = producto;
	}
	
	public String getComponenteAlmacenamiento() {
		return componenteAlmacenamiento;
	}
	
	public void setComponenteAlmacenamiento(String componenteAlmacenamiento) {
		this.componenteAlmacenamiento = componenteAlmacenamiento;
	}
	
	public String getUnidadMedida() {
		return unidadMedida;
	}

	public void setUnidadMedida(String unidadMedida) {
		this.unidadMedida = unidadMedida;
	}

	public BigDecimal getCapacidadTotal() {
		return capacidadTotal;
	}
	
	public void setCapacidadTotal(BigDecimal capacidadTotal) {
		this.capacidadTotal = capacidadTotal;
	}
	
	public BigDecimal getCapacidadOcupada() {
		return capacidadOcupada;
	}
	
	public void setCapacidadOcupada(BigDecimal capacidadOcupada) {
		this.capacidadOcupada = capacidadOcupada;
	}
	
	public BigDecimal getCapacidadDisponible() {
		return capacidadDisponible;
	}
	
	public void setCapacidadDisponible(BigDecimal capacidadDisponible) {
		this.capacidadDisponible = capacidadDisponible;
	}
	
	public String getCodigoRiesgoNivelExistencia() {
		return codigoRiesgoNivelExistencia;
	}
	
	public void setCodigoRiesgoNivelExistencia(String codigoRiesgoNivelExistencia) {
		this.codigoRiesgoNivelExistencia = codigoRiesgoNivelExistencia;
	}
	
	public String getNombreRiesgoNivelExistencia() {
		return nombreRiesgoNivelExistencia;
	}
	
	public void setNombreRiesgoNivelExistencia(String nombreRiesgoNivelExistencia) {
		this.nombreRiesgoNivelExistencia = nombreRiesgoNivelExistencia;
	}
	
	@Override
	public String toString() {
		return "ExistenciaCombustibleDTO [departamento=" + departamento
				+ ", provincia=" + provincia + ", distrito=" + distrito
				+ ", zonaGeografica=" + zonaGeografica + ", evp=" + evp
				+ ", producto=" + producto + ", componenteAlmacenamiento="
				+ componenteAlmacenamiento + ", capacidadTotal="
				+ capacidadTotal + ", capacidadOcupada=" + capacidadOcupada
				+ ", capacidadDisponible=" + capacidadDisponible
				+ ", codigoRiesgoNivelExistencia="
				+ codigoRiesgoNivelExistencia
				+ ", nombreRiesgoNivelExistencia="
				+ nombreRiesgoNivelExistencia + "]";
	}

}
