package gob.osinergmin.siguoweb.dto;

import gob.osinergmin.mdicommon.domain.dto.LocadorDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;

import java.util.Date;

public class DocumentoAdjuntoViewDTO {

    private Long idDocumentoAdjunto;
    private String estado;
    private LocadorDTO idLocador;
    private Long idUnidadSupervisada;
    private String nombreArchivo;
    private String titulo;
    private String comentario;
    private Date fechaDocumento;
    private Date fechaCarga;
    private Date fechaCaptura;
    private Long tipoProceso;
    private String nroDocumento;
    private String fotoPrincipal;
    private String descTipoProceso;
    private byte[] rutaAlfresco;
    private String archivo;

    private String descripcionTipoProceso;
    private Date fechaCreacion;
    private String usuarioCreacion;
    private Long numTrazabilidad;

    private Long tipoDocumentoCarga;

    public Long getIdDocumentoAdjunto() {
	return idDocumentoAdjunto;
    }

    public void setIdDocumentoAdjunto(Long idDocumentoAdjunto) {
	this.idDocumentoAdjunto = idDocumentoAdjunto;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

    public LocadorDTO getIdLocador() {
	return idLocador;
    }

    public void setIdLocador(LocadorDTO idLocador) {
	this.idLocador = idLocador;
    }

    public Long getIdUnidadSupervisada() {
	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public String getNombreArchivo() {
	return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
	this.nombreArchivo = nombreArchivo;
    }

    public String getTitulo() {
	return titulo;
    }

    public void setTitulo(String titulo) {
	this.titulo = titulo;
    }

    public String getComentario() {
	return comentario;
    }

    public void setComentario(String comentario) {
	this.comentario = comentario;
    }

    public Date getFechaDocumento() {
	return fechaDocumento;
    }

    public void setFechaDocumento(Date fechaDocumento) {
	this.fechaDocumento = fechaDocumento;
    }

    public Date getFechaCarga() {
	return fechaCarga;
    }

    public void setFechaCarga(Date fechaCarga) {
	this.fechaCarga = fechaCarga;
    }

    public Date getFechaCaptura() {
	return fechaCaptura;
    }

    public void setFechaCaptura(Date fechaCaptura) {
	this.fechaCaptura = fechaCaptura;
    }

    public String getNroDocumento() {
	return nroDocumento;
    }

    public void setNroDocumento(String nroDocumento) {
	this.nroDocumento = nroDocumento;
    }

    public String getFotoPrincipal() {
	return fotoPrincipal;
    }

    public void setFotoPrincipal(String fotoPrincipal) {
	this.fotoPrincipal = fotoPrincipal;
    }

    public Long getTipoProceso() {
	return tipoProceso;
    }

    public void setTipoProceso(Long tipoProceso) {
	this.tipoProceso = tipoProceso;
    }

    public Long getTipoDocumentoCarga() {
	return tipoDocumentoCarga;
    }

    public void setTipoDocumentoCarga(Long tipoDocumentoCarga) {
	this.tipoDocumentoCarga = tipoDocumentoCarga;
    }

    public String getDescTipoProceso() {
	return descTipoProceso;
    }

    public void setDescTipoProceso(String descTipoProceso) {
	this.descTipoProceso = descTipoProceso;
    }

    public byte[] getRutaAlfresco() {
	return rutaAlfresco;
    }

    public void setRutaAlfresco(byte[] rutaAlfresco) {
	this.rutaAlfresco = rutaAlfresco;
    }

    public String getArchivo() {
	return archivo;
    }

    public void setArchivo(String archivo) {
	this.archivo = archivo;
    }

    public String getDescripcionTipoProceso() {
        return descripcionTipoProceso;
    }

    public void setDescripcionTipoProceso(String descripcionTipoProceso) {
        this.descripcionTipoProceso = descripcionTipoProceso;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Long getNumTrazabilidad() {
        return numTrazabilidad;
    }

    public void setNumTrazabilidad(Long numTrazabilidad) {
        this.numTrazabilidad = numTrazabilidad;
    }
    
}
