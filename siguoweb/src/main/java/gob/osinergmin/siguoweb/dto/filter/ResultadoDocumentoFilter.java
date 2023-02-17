package gob.osinergmin.siguoweb.dto.filter;

import javax.persistence.Column;

import gob.osinergmin.siguoweb.domain.BasePaginatorFilter;


public class ResultadoDocumentoFilter extends BasePaginatorFilter{
	private Long idResultadoDocumento;
	private Long idResultadoRevision;
	private Long idDocumentoAdjunto;
	
	public Long getIdResultadoDocumento() {
		return idResultadoDocumento;
	}
	public void setIdResultadoDocumento(Long idResultadoDocumento) {
		this.idResultadoDocumento = idResultadoDocumento;
	}
	public void setIdDocumentoAdjunto(Long idDocumentoAdjunto) {
		this.idDocumentoAdjunto = idDocumentoAdjunto;
	}
	public Long getIdDocumentoAdjunto() {
		return idDocumentoAdjunto;
	}
	public Long getIdResultadoRevision() {
		return idResultadoRevision;
	}
	public void setIdResultadoRevision(Long idResultadoRevision) {
		this.idResultadoRevision = idResultadoRevision;
	}
	
}
