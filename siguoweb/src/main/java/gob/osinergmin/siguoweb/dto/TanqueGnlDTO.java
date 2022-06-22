package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TanqueGnlDTO extends GenericDTO implements Serializable{

	private static final long serialVersionUID = 1L;
	private Long idTanqueGnl;
	private Long idUnidadSupervisada;
	private String tipoTanque;
	private Integer numero;
	private String numeroSerie;
	private String fechaInstalacion;
	private Long idMesFabricacion;
	private String mesFabricacion;
	private Integer anioFabricacion;
	private String nombreFabricante;
	private Long idSubtipoTanque;
	private String subtipoTanque;
	private Long idTipoInstalacion;
	private String tipoInstalacion;
	private BigDecimal volumenNominal;
	private String fechaCertificacionTanque;
	private String organismoCertificacionTanque;
	private BigDecimal recipienteIntLongitudTotalNominal;
	private BigDecimal recipienteIntDiametro;
	private Long recipienteIntIdTipoCabezal;
	private String recipienteIntOtroTipoCabezal;
	private String recipienteIntTipoCabezal;
	private Long recipienteIntIdTipoMaterial;
	private String recipienteIntTipoMaterial;
	private String recipienteIntTipoAcero;
	private BigDecimal recipienteIntEspesorCuerpo;
	private BigDecimal recipienteIntEspesorCabezal;
	private String recipienteIntNormaDisenoFabricacion;
	private BigDecimal recipienteIntTemperaturaMinima;
	private BigDecimal recipienteIntPresionMaxima;
	private BigDecimal recipienteIntPresionPrueba;
	private String recipienteIntFechaCertificacion;
	private Long recipienteIntIdCertificado;
	private String recipienteIntCertificado;
	private String recipienteIntOtroCertificado;
	private String recipienteIntNumCertificado;
	
	private String recipienteExtNormaDisenoFabricacion;
	private Long recipienteExtIdTipoMaterial;
	private String recipienteExtTipoMaterial;
	private String recipienteExtTipoAcero;
	private BigDecimal recipienteExtEspesorCuerpo;
	private BigDecimal recipienteExtEspesorCabezal;
	private String nroExpedienteIngreso;
	private String estadoRegistro;
	
	private List<String> equipamientoTanqueEstacionario = new ArrayList<String>();
	private List<String> equipamientoTanqueMovil = new ArrayList<String>();
	
	public Long getIdTanqueGnl() {
		return idTanqueGnl;
	}
	public void setIdTanqueGnl(Long idTanqueGnl) {
		this.idTanqueGnl = idTanqueGnl;
	}
	public String getTipoTanque() {
		return tipoTanque;
	}
	public void setTipoTanque(String tipoTanque) {
		this.tipoTanque = tipoTanque;
	}
	public Integer getNumero() {
		return numero;
	}
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}
	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}
	public String getNumeroSerie() {
		return numeroSerie;
	}
	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}
	public String getFechaInstalacion() {
		return fechaInstalacion;
	}
	public void setFechaInstalacion(String fechaInstalacion) {
		this.fechaInstalacion = fechaInstalacion;
	}
	public Long getIdMesFabricacion() {
		return idMesFabricacion;
	}
	public void setIdMesFabricacion(Long idMesFabricacion) {
		this.idMesFabricacion = idMesFabricacion;
	}
	public Integer getAnioFabricacion() {
		return anioFabricacion;
	}
	public void setAnioFabricacion(Integer anioFabricacion) {
		this.anioFabricacion = anioFabricacion;
	}
	public String getNombreFabricante() {
		return nombreFabricante;
	}
	public void setNombreFabricante(String nombreFabricante) {
		this.nombreFabricante = nombreFabricante;
	}
	public Long getIdSubtipoTanque() {
		return idSubtipoTanque;
	}
	public void setIdSubtipoTanque(Long idSubtipoTanque) {
		this.idSubtipoTanque = idSubtipoTanque;
	}
	public Long getIdTipoInstalacion() {
		return idTipoInstalacion;
	}
	public void setIdTipoInstalacion(Long idTipoInstalacion) {
		this.idTipoInstalacion = idTipoInstalacion;
	}
	public BigDecimal getVolumenNominal() {
		return volumenNominal;
	}
	public void setVolumenNominal(BigDecimal volumenNominal) {
		this.volumenNominal = volumenNominal;
	}
	public BigDecimal getRecipienteIntLongitudTotalNominal() {
		return recipienteIntLongitudTotalNominal;
	}
	public void setRecipienteIntLongitudTotalNominal(
			BigDecimal recipienteIntLongitudTotalNominal) {
		this.recipienteIntLongitudTotalNominal = recipienteIntLongitudTotalNominal;
	}
	public BigDecimal getRecipienteIntDiametro() {
		return recipienteIntDiametro;
	}
	public void setRecipienteIntDiametro(BigDecimal recipienteIntDiametro) {
		this.recipienteIntDiametro = recipienteIntDiametro;
	}
	public Long getRecipienteIntIdTipoCabezal() {
		return recipienteIntIdTipoCabezal;
	}
	public void setRecipienteIntIdTipoCabezal(Long recipienteIntIdTipoCabezal) {
		this.recipienteIntIdTipoCabezal = recipienteIntIdTipoCabezal;
	}
	public Long getRecipienteIntIdTipoMaterial() {
		return recipienteIntIdTipoMaterial;
	}
	public void setRecipienteIntIdTipoMaterial(Long recipienteIntIdTipoMaterial) {
		this.recipienteIntIdTipoMaterial = recipienteIntIdTipoMaterial;
	}
	public BigDecimal getRecipienteIntEspesorCuerpo() {
		return recipienteIntEspesorCuerpo;
	}
	public void setRecipienteIntEspesorCuerpo(BigDecimal recipienteIntEspesorCuerpo) {
		this.recipienteIntEspesorCuerpo = recipienteIntEspesorCuerpo;
	}
	public BigDecimal getRecipienteIntEspesorCabezal() {
		return recipienteIntEspesorCabezal;
	}
	public void setRecipienteIntEspesorCabezal(
			BigDecimal recipienteIntEspesorCabezal) {
		this.recipienteIntEspesorCabezal = recipienteIntEspesorCabezal;
	}
	public String getRecipienteIntNormaDisenoFabricacion() {
		return recipienteIntNormaDisenoFabricacion;
	}
	public void setRecipienteIntNormaDisenoFabricacion(
			String recipienteIntNormaDisenoFabricacion) {
		this.recipienteIntNormaDisenoFabricacion = recipienteIntNormaDisenoFabricacion;
	}
	public BigDecimal getRecipienteIntTemperaturaMinima() {
		return recipienteIntTemperaturaMinima;
	}
	public void setRecipienteIntTemperaturaMinima(
			BigDecimal recipienteIntTemperaturaMinima) {
		this.recipienteIntTemperaturaMinima = recipienteIntTemperaturaMinima;
	}
	public BigDecimal getRecipienteIntPresionMaxima() {
		return recipienteIntPresionMaxima;
	}
	public void setRecipienteIntPresionMaxima(BigDecimal recipienteIntPresionMaxima) {
		this.recipienteIntPresionMaxima = recipienteIntPresionMaxima;
	}
	public BigDecimal getRecipienteIntPresionPrueba() {
		return recipienteIntPresionPrueba;
	}
	public void setRecipienteIntPresionPrueba(BigDecimal recipienteIntPresionPrueba) {
		this.recipienteIntPresionPrueba = recipienteIntPresionPrueba;
	}
	public String getRecipienteIntFechaCertificacion() {
		return recipienteIntFechaCertificacion;
	}
	public void setRecipienteIntFechaCertificacion(
			String recipienteIntFechaCertificacion) {
		this.recipienteIntFechaCertificacion = recipienteIntFechaCertificacion;
	}
	public Long getRecipienteIntIdCertificado() {
		return recipienteIntIdCertificado;
	}
	public void setRecipienteIntIdCertificado(Long recipienteIntIdCertificado) {
		this.recipienteIntIdCertificado = recipienteIntIdCertificado;
	}
	public String getRecipienteIntOtroCertificado() {
		return recipienteIntOtroCertificado;
	}
	public void setRecipienteIntOtroCertificado(String recipienteIntOtroCertificado) {
		this.recipienteIntOtroCertificado = recipienteIntOtroCertificado;
	}
	public String getRecipienteIntNumCertificado() {
		return recipienteIntNumCertificado;
	}
	public void setRecipienteIntNumCertificado(String recipienteIntNumCertificado) {
		this.recipienteIntNumCertificado = recipienteIntNumCertificado;
	}
	public String getRecipienteExtNormaDisenoFabricacion() {
		return recipienteExtNormaDisenoFabricacion;
	}
	public void setRecipienteExtNormaDisenoFabricacion(
			String recipienteExtNormaDisenoFabricacion) {
		this.recipienteExtNormaDisenoFabricacion = recipienteExtNormaDisenoFabricacion;
	}
	public Long getRecipienteExtIdTipoMaterial() {
		return recipienteExtIdTipoMaterial;
	}
	public void setRecipienteExtIdTipoMaterial(Long recipienteExtIdTipoMaterial) {
		this.recipienteExtIdTipoMaterial = recipienteExtIdTipoMaterial;
	}
	public BigDecimal getRecipienteExtEspesorCuerpo() {
		return recipienteExtEspesorCuerpo;
	}
	public void setRecipienteExtEspesorCuerpo(BigDecimal recipienteExtEspesorCuerpo) {
		this.recipienteExtEspesorCuerpo = recipienteExtEspesorCuerpo;
	}
	public BigDecimal getRecipienteExtEspesorCabezal() {
		return recipienteExtEspesorCabezal;
	}
	public void setRecipienteExtEspesorCabezal(BigDecimal recipienteExtEspesorCabezal) {
		this.recipienteExtEspesorCabezal = recipienteExtEspesorCabezal;
	}
	public List<String> getEquipamientoTanqueEstacionario() {
		return equipamientoTanqueEstacionario;
	}
	public void setEquipamientoTanqueEstacionario(
			List<String> equipamientoTanqueEstacionario) {
		this.equipamientoTanqueEstacionario = equipamientoTanqueEstacionario;
	}
	public List<String> getEquipamientoTanqueMovil() {
		return equipamientoTanqueMovil;
	}
	public void setEquipamientoTanqueMovil(List<String> equipamientoTanqueMovil) {
		this.equipamientoTanqueMovil = equipamientoTanqueMovil;
	}
	public String getMesFabricacion() {
		return mesFabricacion;
	}
	public void setMesFabricacion(String mesFabricacion) {
		this.mesFabricacion = mesFabricacion;
	}
	public String getSubtipoTanque() {
		return subtipoTanque;
	}
	public void setSubtipoTanque(String subtipoTanque) {
		this.subtipoTanque = subtipoTanque;
	}
	public String getTipoInstalacion() {
		return tipoInstalacion;
	}
	public void setTipoInstalacion(String tipoInstalacion) {
		this.tipoInstalacion = tipoInstalacion;
	}
	public String getRecipienteIntTipoCabezal() {
		return recipienteIntTipoCabezal;
	}
	public void setRecipienteIntTipoCabezal(String recipienteIntTipoCabezal) {
		this.recipienteIntTipoCabezal = recipienteIntTipoCabezal;
	}
	public String getRecipienteIntTipoMaterial() {
		return recipienteIntTipoMaterial;
	}
	public void setRecipienteIntTipoMaterial(String recipienteIntTipoMaterial) {
		this.recipienteIntTipoMaterial = recipienteIntTipoMaterial;
	}
	public String getRecipienteIntCertificado() {
		return recipienteIntCertificado;
	}
	public void setRecipienteIntCertificado(String recipienteIntCertificado) {
		this.recipienteIntCertificado = recipienteIntCertificado;
	}
	public String getRecipienteExtTipoMaterial() {
		return recipienteExtTipoMaterial;
	}
	public void setRecipienteExtTipoMaterial(String recipienteExtTipoMaterial) {
		this.recipienteExtTipoMaterial = recipienteExtTipoMaterial;
	}
	public String getEstadoRegistro() {
		return estadoRegistro;
	}
	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}
	public String getFechaCertificacionTanque() {
		return fechaCertificacionTanque;
	}
	public void setFechaCertificacionTanque(String fechaCertificacionTanque) {
		this.fechaCertificacionTanque = fechaCertificacionTanque;
	}
	public String getOrganismoCertificacionTanque() {
		return organismoCertificacionTanque;
	}
	public void setOrganismoCertificacionTanque(String organismoCertificacionTanque) {
		this.organismoCertificacionTanque = organismoCertificacionTanque;
	}
	public String getRecipienteIntOtroTipoCabezal() {
		return recipienteIntOtroTipoCabezal;
	}
	public void setRecipienteIntOtroTipoCabezal(String recipienteIntOtroTipoCabezal) {
		this.recipienteIntOtroTipoCabezal = recipienteIntOtroTipoCabezal;
	}
	public String getNroExpedienteIngreso() {
		return nroExpedienteIngreso;
	}
	public void setNroExpedienteIngreso(String nroExpedienteIngreso) {
		this.nroExpedienteIngreso = nroExpedienteIngreso;
	}
	public String getRecipienteIntTipoAcero() {
		return recipienteIntTipoAcero;
	}
	public void setRecipienteIntTipoAcero(String recipienteIntTipoAcero) {
		this.recipienteIntTipoAcero = recipienteIntTipoAcero;
	}
	public String getRecipienteExtTipoAcero() {
		return recipienteExtTipoAcero;
	}
	public void setRecipienteExtTipoAcero(String recipienteExtTipoAcero) {
		this.recipienteExtTipoAcero = recipienteExtTipoAcero;
	}

}
