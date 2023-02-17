package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;

public class DocumentoAdjuntoDTO extends GenericDTO implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
    private Long idDocumentoAdjunto;
    private String descripcionDocumento;
    private String nombreDocumento;
    private byte[] archivoAdjunto;
    private String estadoDocumento;
    private String nombreTemporalDocumento;
    
	public Long getIdDocumentoAdjunto() {
		return idDocumentoAdjunto;
	}
	public void setIdDocumentoAdjunto(Long idDocumentoAdjunto) {
		this.idDocumentoAdjunto = idDocumentoAdjunto;
	}
	public String getDescripcionDocumento() {
		return descripcionDocumento;
	}
	public void setDescripcionDocumento(String descripcionDocumento) {
		this.descripcionDocumento = descripcionDocumento;
	}
	public String getNombreDocumento() {
		return nombreDocumento;
	}
	public void setNombreDocumento(String nombreDocumento) {
		this.nombreDocumento = nombreDocumento;
	}
	public byte[] getArchivoAdjunto() {
		return archivoAdjunto;
	}
	public void setArchivoAdjunto(byte[] archivoAdjunto) {
		this.archivoAdjunto = archivoAdjunto;
	}
	public String getEstadoDocumento() {
		return estadoDocumento;
	}
	public void setEstadoDocumento(String estadoDocumento) {
		this.estadoDocumento = estadoDocumento;
	}
	public String getNombreTemporalDocumento() {
		return nombreTemporalDocumento;
	}
	public void setNombreTemporalDocumento(String nombreTemporalDocumento) {
		this.nombreTemporalDocumento = nombreTemporalDocumento;
	}
}
