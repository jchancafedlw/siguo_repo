/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author dmedrano
 */
@Entity
@Table(name = "PGH_DETALLE_UNIDAD_SUPERVISADA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghDetalleUnidadSupervisada.findAll", query = "SELECT p FROM PghDetalleUnidadSupervisada p") })
public class PghDetalleUnidadSupervisada extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_DETALLE_UNIDAD_SUPERVISADA")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_DETALLE_UNIDAD_SUP_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idDetalleUnidadSupervisada;
    @Basic(optional = false)
    @Column(name = "DIFERENCIADA")
    private String diferenciada;
    @Basic(optional = false)
    @Column(name = "PUNTO_TRANSFERENCIA")
    private String puntoTransferencia;
    @Basic(optional = false)
    @Column(name = "SISTEMA_ENFRIAMIENTO")
    private String sistemaEnfriamiento;
    @Basic(optional = false)
    @Column(name = "NUMERO_RESOLUCION_DICAPI")
    private String numeroResolucionDicapi;
    @Column(name = "FECHA_RESOLUCION_DICAPI")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaResolucionDicapi;
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    @Column(name = "CAPACIDAD")
    private BigInteger capacidad;
    @Column(name = "ID_UNIDAD_MEDIDA")
    private Long idUnidadMedida;
    @Column(name = "FECHA_INFORME_TECNICO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInformeTecnico;
    @Column(name = "NUMERO_INFORME_TECNICO")
    private String numeroInformeTecnico;
    @Basic(optional = false)
    @Column(name = "ES_ESTRATEGICA")
    private String esEstrategica;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "TIPO_TRANSPORTE")
    private Long tipoTransporte;
    @Column(name = "UBICACION_BOCAS_LLENADO")
    private Long ubicacionBocasLlenado;
    @Column(name = "UBICACION_EQUIPO_DESPACHO")
    private Long ubicacionEquipoDespacho;
    @Column(name = "TIPO_DESPACHO_GNV")
    private Long tipoDespachoGnv;

    public PghDetalleUnidadSupervisada() {
    }

    public PghDetalleUnidadSupervisada(Long idDetalleUnidadSupervisada) {
        this.idDetalleUnidadSupervisada = idDetalleUnidadSupervisada;
    }

    public PghDetalleUnidadSupervisada(Long idDetalleUnidadSupervisada, String diferenciada, String puntoTransferencia, String sistemaEnfriamiento, String numeroResolucionDicapi, Long idUnidadSupervisada, Date fechaCreacion, String usuarioCreacion, String terminalCreacion, String esEstrategica, String estado) {
        this.idDetalleUnidadSupervisada = idDetalleUnidadSupervisada;
        this.diferenciada = diferenciada;
        this.puntoTransferencia = puntoTransferencia;
        this.sistemaEnfriamiento = sistemaEnfriamiento;
        this.numeroResolucionDicapi = numeroResolucionDicapi;
        this.idUnidadSupervisada = idUnidadSupervisada;
        this.fechaCreacion = fechaCreacion;
        this.usuarioCreacion = usuarioCreacion;
        this.terminalCreacion = terminalCreacion;
        this.esEstrategica = esEstrategica;
        this.estado = estado;
    }

    public Long getIdDetalleUnidadSupervisada() {
        return idDetalleUnidadSupervisada;
    }

    public void setIdDetalleUnidadSupervisada(Long idDetalleUnidadSupervisada) {
        this.idDetalleUnidadSupervisada = idDetalleUnidadSupervisada;
    }

    public String getDiferenciada() {
        return diferenciada;
    }

    public void setDiferenciada(String diferenciada) {
        this.diferenciada = diferenciada;
    }

    public String getPuntoTransferencia() {
        return puntoTransferencia;
    }

    public void setPuntoTransferencia(String puntoTransferencia) {
        this.puntoTransferencia = puntoTransferencia;
    }

    public String getSistemaEnfriamiento() {
        return sistemaEnfriamiento;
    }

    public void setSistemaEnfriamiento(String sistemaEnfriamiento) {
        this.sistemaEnfriamiento = sistemaEnfriamiento;
    }

    public String getNumeroResolucionDicapi() {
        return numeroResolucionDicapi;
    }

    public void setNumeroResolucionDicapi(String numeroResolucionDicapi) {
        this.numeroResolucionDicapi = numeroResolucionDicapi;
    }

    public Date getFechaResolucionDicapi() {
        return fechaResolucionDicapi;
    }

    public void setFechaResolucionDicapi(Date fechaResolucionDicapi) {
        this.fechaResolucionDicapi = fechaResolucionDicapi;
    }

    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public BigInteger getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(BigInteger capacidad) {
        this.capacidad = capacidad;
    }

    public Long getIdUnidadMedida() {
        return idUnidadMedida;
    }

    public void setIdUnidadMedida(Long idUnidadMedida) {
        this.idUnidadMedida = idUnidadMedida;
    }

    public Date getFechaInformeTecnico() {
        return fechaInformeTecnico;
    }

    public void setFechaInformeTecnico(Date fechaInformeTecnico) {
        this.fechaInformeTecnico = fechaInformeTecnico;
    }

    public String getNumeroInformeTecnico() {
        return numeroInformeTecnico;
    }

    public void setNumeroInformeTecnico(String numeroInformeTecnico) {
        this.numeroInformeTecnico = numeroInformeTecnico;
    }

    public String getEsEstrategica() {
        return esEstrategica;
    }

    public void setEsEstrategica(String esEstrategica) {
        this.esEstrategica = esEstrategica;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getTipoTransporte() {
        return tipoTransporte;
    }

    public void setTipoTransporte(Long tipoTransporte) {
        this.tipoTransporte = tipoTransporte;
    }

    public Long getUbicacionBocasLlenado() {
        return ubicacionBocasLlenado;
    }

    public void setUbicacionBocasLlenado(Long ubicacionBocasLlenado) {
        this.ubicacionBocasLlenado = ubicacionBocasLlenado;
    }

    public Long getUbicacionEquipoDespacho() {
        return ubicacionEquipoDespacho;
    }

    public void setUbicacionEquipoDespacho(Long ubicacionEquipoDespacho) {
        this.ubicacionEquipoDespacho = ubicacionEquipoDespacho;
    }

    public Long getTipoDespachoGnv() {
        return tipoDespachoGnv;
    }

    public void setTipoDespachoGnv(Long tipoDespachoGnv) {
        this.tipoDespachoGnv = tipoDespachoGnv;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDetalleUnidadSupervisada != null ? idDetalleUnidadSupervisada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghDetalleUnidadSupervisada)) {
            return false;
        }
        PghDetalleUnidadSupervisada other = (PghDetalleUnidadSupervisada) object;
        if ((this.idDetalleUnidadSupervisada == null && other.idDetalleUnidadSupervisada != null) || (this.idDetalleUnidadSupervisada != null && !this.idDetalleUnidadSupervisada.equals(other.idDetalleUnidadSupervisada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.mdiws.domain.PghDetalleUnidadSupervisada[ idDetalleUnidadSupervisada=" + idDetalleUnidadSupervisada + " ]";
    }
    
}
