package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

public class AudProductoXUnidadSupDTO implements Serializable {

    private static final long serialVersionUID = 8169977917484347772L;

    private Long idUnidadSupervisada;
    private String idProducto;    
    private Date fechaActualizacion;
    private Date fechaCreacion;
    private String usuarioCreacion;
    private String terminalCreacion;
    private String terminalActualizacion;
    private String estado;
    private Long idAuditoria;
    private BigInteger cantidad;

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }

    public Date getFechaActualizacion() {
	return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
	this.fechaActualizacion = fechaActualizacion;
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

    public String getTerminalCreacion() {
	return terminalCreacion;
    }

    public void setTerminalCreacion(String terminalCreacion) {
	this.terminalCreacion = terminalCreacion;
    }

    public String getTerminalActualizacion() {
	return terminalActualizacion;
    }

    public void setTerminalActualizacion(String terminalActualizacion) {
	this.terminalActualizacion = terminalActualizacion;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

    public Long getIdAuditoria() {
	return idAuditoria;
    }

    public void setIdAuditoria(Long idAuditoria) {
	this.idAuditoria = idAuditoria;
    }

    public BigInteger getCantidad() {
	return cantidad;
    }

    public void setCantidad(BigInteger cantidad) {
	this.cantidad = cantidad;
    }

}
