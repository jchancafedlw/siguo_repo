/**
* Resumen
* Objeto			: PghCilindroAreaProc.java
* Descripción		: Objeto del modelo de dominio Pgh_Cilindro_Area_Proc.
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
@Table(name = "PGH_CILINDRO_AREA_PROC")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghCilindroAreaProc.findAll", query = "SELECT p FROM PghCilindroAreaProc p"),
    @NamedQuery(name = "PghCilindroAreaProc.findByAreaProceso", query = "SELECT p FROM PghCilindroAreaProc p WHERE p.idAreaProceso.idAreaProceso = :idAreaProceso ORDER BY LPAD(p.idProducto.nombreCorto, 10)"),
    @NamedQuery(name = "PghCilindroAreaProc.findByIdCilindroAreaProc", query = "SELECT p FROM PghCilindroAreaProc p WHERE p.idCilindroAreaProc = :idCilindroAreaProc"),
    @NamedQuery(name = "PghCilindroAreaProc.findByEstado", query = "SELECT p FROM PghCilindroAreaProc p WHERE p.estado = :estado"),
    @NamedQuery(name = "PghCilindroAreaProc.findByTerminalCreacion", query = "SELECT p FROM PghCilindroAreaProc p WHERE p.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "PghCilindroAreaProc.findByFechaCreacion", query = "SELECT p FROM PghCilindroAreaProc p WHERE p.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "PghCilindroAreaProc.findByUsuarioCreacion", query = "SELECT p FROM PghCilindroAreaProc p WHERE p.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "PghCilindroAreaProc.findByFechaActualizacion", query = "SELECT p FROM PghCilindroAreaProc p WHERE p.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "PghCilindroAreaProc.findByTerminalActualizacion", query = "SELECT p FROM PghCilindroAreaProc p WHERE p.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "PghCilindroAreaProc.findByUsuarioActualizacion", query = "SELECT p FROM PghCilindroAreaProc p WHERE p.usuarioActualizacion = :usuarioActualizacion")})
public class PghCilindroAreaProc extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_CILINDRO_AREA_PROC")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_CILINDRO_AREA_PROCESO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idCilindroAreaProc;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_AREA_PROCESO", referencedColumnName = "ID_AREA_PROCESO")
    @ManyToOne(fetch = FetchType.LAZY)
    private PghAreaProceso idAreaProceso;
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiProducto idProducto;
    @Column(name = "SELECCIONADO")
    private String seleccionado;

    

	public PghCilindroAreaProc() {
    }

    public PghCilindroAreaProc(Long idCilindroAreaProc) {
        this.idCilindroAreaProc = idCilindroAreaProc;
    }

    public PghCilindroAreaProc(Long idCilindroAreaProc, String estado) {
        this.idCilindroAreaProc = idCilindroAreaProc;
        this.estado = estado;
    }

    public Long getIdCilindroAreaProc() {
        return idCilindroAreaProc;
    }

    public void setIdCilindroAreaProc(Long idCilindroAreaProc) {
        this.idCilindroAreaProc = idCilindroAreaProc;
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

    public MdiProducto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(MdiProducto idProducto) {
        this.idProducto = idProducto;
    }
    
    public String getSeleccionado() {
		return seleccionado;
	}

	public void setSeleccionado(String seleccionado) {
		this.seleccionado = seleccionado;
	}
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCilindroAreaProc != null ? idCilindroAreaProc.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghCilindroAreaProc)) {
            return false;
        }
        PghCilindroAreaProc other = (PghCilindroAreaProc) object;
        if ((this.idCilindroAreaProc == null && other.idCilindroAreaProc != null) || (this.idCilindroAreaProc != null && !this.idCilindroAreaProc.equals(other.idCilindroAreaProc))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "areaProceso.PghCilindroAreaProc[ idCilindroareaProc=" + idCilindroAreaProc + " ]";
    }
    
}
