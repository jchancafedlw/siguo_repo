/**
* Resumen		
* Objeto			: MdiUnidadMedida.java
* Descripción		: Clase del modelo de dominio Mdi_Unidad_Medida.
* Fecha de Creación	: 03/08/2016.
* PR de Creación	: OSINE_SFS-480-RSIS18.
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
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.validation.constraints.Size;

@Entity
@Table(name = "MDI_UNIDAD_MEDIDA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiUnidadMedida.findAll", query = "SELECT m FROM MdiUnidadMedida m"),
    @NamedQuery(name = "MdiUnidadMedida.findByDescripcion", query = "SELECT m FROM MdiUnidadMedida m WHERE m.descripcion IN (:descripcion) and m.estado = '1'"),
    @NamedQuery(name = "MdiUnidadMedida.findByAbreviatura", query = "SELECT m FROM MdiUnidadMedida m WHERE m.abreviatura = :abreviatura"),
    @NamedQuery(name = "MdiUnidadMedida.findByIdUnidadMedida", query = "SELECT m FROM MdiUnidadMedida m WHERE m.idUnidadMedida = :idUnidadMedida"),
    @NamedQuery(name = "MdiUnidadMedida.findByUsuarioActualizacion", query = "SELECT m FROM MdiUnidadMedida m WHERE m.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "MdiUnidadMedida.findByUsuarioCreacion", query = "SELECT m FROM MdiUnidadMedida m WHERE m.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "MdiUnidadMedida.findByFechaActualizacion", query = "SELECT m FROM MdiUnidadMedida m WHERE m.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "MdiUnidadMedida.findByFechaCreacion", query = "SELECT m FROM MdiUnidadMedida m WHERE m.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "MdiUnidadMedida.findByTerminalActualizacion", query = "SELECT m FROM MdiUnidadMedida m WHERE m.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "MdiUnidadMedida.findByTerminalCreacion", query = "SELECT m FROM MdiUnidadMedida m WHERE m.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "MdiUnidadMedida.findByEstado", query = "SELECT m FROM MdiUnidadMedida m WHERE m.estado = :estado"),
	@NamedQuery(name = "MdiUnidadMedida.findByIdentificador", query = "SELECT m FROM MdiUnidadMedida m WHERE m.identificador = :identificador")})
public class MdiUnidadMedida extends Auditoria {

    private static final long serialVersionUID = 1L;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "ABREVIATURA")
    private String abreviatura;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_UNIDAD_MEDIDA")
    private Long idUnidadMedida;    
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Size(max = 200)
    @Column(name = "IDENTIFICADOR")
    private String identificador;
    
    
    public MdiUnidadMedida() {
    }

    public MdiUnidadMedida(Long idUnidadMedida) {
        this.idUnidadMedida = idUnidadMedida;
    }

    public MdiUnidadMedida(Long idUnidadMedida, String estado) {
        this.idUnidadMedida = idUnidadMedida;
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Long getIdUnidadMedida() {
        return idUnidadMedida;
    }

    public void setIdUnidadMedida(Long idUnidadMedida) {
        this.idUnidadMedida = idUnidadMedida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUnidadMedida != null ? idUnidadMedida.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiUnidadMedida)) {
            return false;
        }
        MdiUnidadMedida other = (MdiUnidadMedida) object;
        if ((this.idUnidadMedida == null && other.idUnidadMedida != null) || (this.idUnidadMedida != null && !this.idUnidadMedida.equals(other.idUnidadMedida))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.MdiUnidadMedida[ idUnidadMedida=" + idUnidadMedida + " ]";
    }

	public String getIdentificador() {
		return identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}
    
}
