package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;

public class TanqueAccesorioDTO extends GenericDTO implements Serializable{

	private static final long serialVersionUID = 1L;
	private Long idTanqueAccesorio;
    private Long idTanqueEquipamiento;
    private Long idAccesorio;
    private String accesorio;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private Long idMesFabricacion;
    private String mesFabricacion;
    private Integer anioFabricacion;
    private String estadoRegistro;
    private DocumentoAdjuntoDTO documentoAdjunto;
    private TanqueEquipamientoDTO tanqueEquipamiento;
    
	public Long getIdTanqueAccesorio() {
		return idTanqueAccesorio;
	}
	public void setIdTanqueAccesorio(Long idTanqueAccesorio) {
		this.idTanqueAccesorio = idTanqueAccesorio;
	}
	public Long getIdTanqueEquipamiento() {
		return idTanqueEquipamiento;
	}
	public void setIdTanqueEquipamiento(Long idTanqueEquipamiento) {
		this.idTanqueEquipamiento = idTanqueEquipamiento;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getNumeroSerie() {
		return numeroSerie;
	}
	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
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
	public String getEstadoRegistro() {
		return estadoRegistro;
	}
	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}
	public String getMesFabricacion() {
		return mesFabricacion;
	}
	public void setMesFabricacion(String mesFabricacion) {
		this.mesFabricacion = mesFabricacion;
	}
	public Long getIdAccesorio() {
		return idAccesorio;
	}
	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
	}
	public String getAccesorio() {
		return accesorio;
	}
	public void setAccesorio(String accesorio) {
		this.accesorio = accesorio;
	}
	public TanqueEquipamientoDTO getTanqueEquipamiento() {
		return tanqueEquipamiento;
	}
	public void setTanqueEquipamiento(TanqueEquipamientoDTO tanqueEquipamiento) {
		this.tanqueEquipamiento = tanqueEquipamiento;
	}
	public DocumentoAdjuntoDTO getDocumentoAdjunto() {
		return documentoAdjunto;
	}
	public void setDocumentoAdjunto(DocumentoAdjuntoDTO documentoAdjunto) {
		this.documentoAdjunto = documentoAdjunto;
	}
	
}
