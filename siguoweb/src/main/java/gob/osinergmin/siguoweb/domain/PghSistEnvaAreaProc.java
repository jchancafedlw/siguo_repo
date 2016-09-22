/**
* Resumen
* Objeto			: PghSistEnvaAreaProc.java
* Descripción		: Objeto del modelo de dominio Pgh_Sist_Enva_Area_Proc.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.domain;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "PGH_SIST_ENVA_AREA_PROC")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghSistEnvaAreaProc.findAll", query = "SELECT p FROM PghSistEnvaAreaProc p"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByAreaProceso", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.idAreaProceso.idAreaProceso = :idAreaProceso"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByIdSistemaEnvasado", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.idSistemaEnvasado = :idSistemaEnvasado"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByIdTipoSistemaEnvasado", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.idTipoSistemaEnvasado = :idTipoSistemaEnvasado"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByCantidadBalanzas", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.cantidadBalanzas = :cantidadBalanzas"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByEstado", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByFechaCreacion", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByTerminalCreacion", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByUsuarioCreacion", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByFechaActualizacion", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByTerminalActualizacion", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "PghSistEnvaAreaProc.findByUsuarioActualizacion", query = "SELECT p FROM PghSistEnvaAreaProc p WHERE p.usuarioActualizacion = :usuarioActualizacion")})
public class PghSistEnvaAreaProc extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_SISTEMA_ENVASADO")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_SIST_ENVA_AREA_PROC_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idSistemaEnvasado;
    
    @Column(name = "CANTIDAD_BALANZAS")
    private Integer cantidadBalanzas;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_AREA_PROCESO", referencedColumnName = "ID_AREA_PROCESO")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghAreaProceso idAreaProceso;
    
    @JoinColumn(name = "ID_TIPO_SISTEMA_ENVASADO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoSistemaEnvasado;
    
    public PghSistEnvaAreaProc() {
    }

    public PghSistEnvaAreaProc(Long idSistemaEnvasado) {
        this.idSistemaEnvasado = idSistemaEnvasado;
    }

    public Long getIdSistemaEnvasado() {
        return idSistemaEnvasado;
    }

    public void setIdSistemaEnvasado(Long idSistemaEnvasado) {
        this.idSistemaEnvasado = idSistemaEnvasado;
    }

    public MdiMaestroColumna getIdTipoSistemaEnvasado() {
        return idTipoSistemaEnvasado;
    }

    public void setIdTipoSistemaEnvasado(MdiMaestroColumna idTipoSistemaEnvasado) {
        this.idTipoSistemaEnvasado = idTipoSistemaEnvasado;
    }

    public Integer getCantidadBalanzas() {
        return cantidadBalanzas;
    }

    public void setCantidadBalanzas(Integer cantidadBalanzas) {
        this.cantidadBalanzas = cantidadBalanzas;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public PghAreaProceso getIdAreaProceso() {
        return idAreaProceso;
    }

    public void setIdAreaProceso(PghAreaProceso idAreaProceso) {
        this.idAreaProceso = idAreaProceso;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSistemaEnvasado != null ? idSistemaEnvasado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghSistEnvaAreaProc)) {
            return false;
        }
        PghSistEnvaAreaProc other = (PghSistEnvaAreaProc) object;
        if ((this.idSistemaEnvasado == null && other.idSistemaEnvasado != null) || (this.idSistemaEnvasado != null && !this.idSistemaEnvasado.equals(other.idSistemaEnvasado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "areaProceso.PghSistEnvaAreaProc[ idSistemaEnvasado=" + idSistemaEnvasado + " ]";
    }
    
}
