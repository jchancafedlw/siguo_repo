package gob.osinergmin.siguoweb.dto;

import gob.osinergmin.siguoweb.util.StringUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Clase para documento de expediente de SIGED
 * @author eortiz
 *
 */
public class DocumentoViewDTO {
	private Integer idDocumento;
	private String numeroDocumento;
	private String tipoDocumento;
	private Date fechaCrecion;
	//private String descripcionVisualDocumento;
	private List<ArchivoDocumentoViewDTO> listaArchivos = new ArrayList<ArchivoDocumentoViewDTO>();	
	
	public DocumentoViewDTO(){		
	}
	
	public String getDescripcionVisualDocumento() {
		String retorno = tipoDocumento + " - Nro. " + (!StringUtil.isEmpty(numeroDocumento)? numeroDocumento :"sn.");
		return retorno;
	}


	public void setDescripcionVisualDocumento(String descripcionVisualDocumento) {
//		this.descripcionVisualDocumento = descripcionVisualDocumento;
		//do nothing		
	}


	public Integer getIdDocumento() {
		return idDocumento;
	}


	public void setIdDocumento(Integer idDocumento) {
		this.idDocumento = idDocumento;
	}


	public String getNumeroDocumento() {
		return numeroDocumento;
	}


	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}


	public String getTipoDocumento() {
		return tipoDocumento;
	}


	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}


	public Date getFechaCrecion() {
		return fechaCrecion;
	}


	public void setFechaCrecion(Date fechaCrecion) {
		this.fechaCrecion = fechaCrecion;
	}


	public List<ArchivoDocumentoViewDTO> getListaArchivos() {
		return listaArchivos;
	}


	public void setListaArchivos(List<ArchivoDocumentoViewDTO> listaArchivos) {
		this.listaArchivos = listaArchivos;
	}

	
}
