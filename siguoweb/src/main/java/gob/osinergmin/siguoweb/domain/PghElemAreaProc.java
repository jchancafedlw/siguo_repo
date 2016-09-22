/**
* Resumen
* Objeto			: PghElemAreaProc.java
* Descripción		: Objeto del modelo de dominio Pg_hElem_Area_Proc.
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
@Table(name = "PGH_ELEM_AREA_PROC")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghElemAreaProc.findAll", query = "SELECT p FROM PghElemAreaProc p"),
    @NamedQuery(name = "PghElemAreaProc.findByAreaProcesoTipoElemento", query = "SELECT p FROM PghElemAreaProc p WHERE p.idTipoElementoAreaProc.idMaestroColumna = :idTipoElementoAreaProceso and p.idAreaProceso.idAreaProceso = :idAreaProceso and p.estado = '1' order by p.idElemAreProc"),
    @NamedQuery(name = "PghElemAreaProc.findByIdElemAreProc", query = "SELECT p FROM PghElemAreaProc p WHERE p.idElemAreProc = :idElemAreProc"),
    @NamedQuery(name = "PghElemAreaProc.findByIdTipoElementoAreaProc", query = "SELECT p FROM PghElemAreaProc p WHERE p.idTipoElementoAreaProc = :idTipoElementoAreaProc"),
    @NamedQuery(name = "PghElemAreaProc.findByEstado", query = "SELECT p FROM PghElemAreaProc p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghElemAreaProc.findByFechaCreacion", query = "SELECT p FROM PghElemAreaProc p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghElemAreaProc.findByTerminalCreacion", query = "SELECT p FROM PghElemAreaProc p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghElemAreaProc.findByUsuarioCreacion", query = "SELECT p FROM PghElemAreaProc p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghElemAreaProc.findByFechaActualizacion", query = "SELECT p FROM PghElemAreaProc p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghElemAreaProc.findByTerminalActualizacion", query = "SELECT p FROM PghElemAreaProc p WHERE p.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "PghElemAreaProc.findByUsuarioActualizacion", query = "SELECT p FROM PghElemAreaProc p WHERE p.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "PghElemAreaProc.findByMarca", query = "SELECT p FROM PghElemAreaProc p WHERE p.marca = :marca"),
    @NamedQuery(name = "PghElemAreaProc.findByModelo", query = "SELECT p FROM PghElemAreaProc p WHERE p.modelo = :modelo"),
    @NamedQuery(name = "PghElemAreaProc.findBySerie", query = "SELECT p FROM PghElemAreaProc p WHERE p.serie = :serie")})
public class PghElemAreaProc extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ELEM_ARE_PROC")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_ELEM_AREA_PROC_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idElemAreProc;
    @JoinColumn(name = "ID_TIPO_ELEMENTO_AREA_PROC")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoElementoAreaProc;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "MARCA")
    private String marca;
    @Column(name = "MODELO")
    private String modelo;
    @Column(name = "SERIE")
    private String serie;
    @JoinColumn(name = "ID_AREA_PROCESO", referencedColumnName = "ID_AREA_PROCESO")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghAreaProceso idAreaProceso;

    public PghElemAreaProc() {
    }

    public PghElemAreaProc(Long idElemAreProc) {
        this.idElemAreProc = idElemAreProc;
    }

    public PghElemAreaProc(Long idElemAreProc, String estado) {
        this.idElemAreProc = idElemAreProc;
        this.estado = estado;
    }

    public Long getIdElemAreProc() {
        return idElemAreProc;
    }

    public void setIdElemAreProc(Long idElemAreProc) {
        this.idElemAreProc = idElemAreProc;
    }

    public MdiMaestroColumna getIdTipoElementoAreaProc() {
        return idTipoElementoAreaProc;
    }

    public void setIdTipoElementoAreaProc(MdiMaestroColumna idTipoElementoAreaProc) {
        this.idTipoElementoAreaProc = idTipoElementoAreaProc;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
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

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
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
        hash += (idElemAreProc != null ? idElemAreProc.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghElemAreaProc)) {
            return false;
        }
        PghElemAreaProc other = (PghElemAreaProc) object;
        if ((this.idElemAreProc == null && other.idElemAreProc != null) || (this.idElemAreProc != null && !this.idElemAreProc.equals(other.idElemAreProc))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "areaProceso.PghElemAreaProc[ idElemAreProc=" + idElemAreProc + " ]";
    }
    
}
