/**
* Resumen		
* Objeto			: PghValvulaSistemaApertura.java
* Descripción		: Clase Domain PghValvulaSistemaApertura
* Fecha de Creación	: 26/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 26
* Autor				: kperezm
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author kperezm
 */
@Entity
@Table(name = "PGH_VALVULA_SISTEMA_APERTURA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghValvulaSistemaApertura.findAll", query = "SELECT p FROM PghValvulaSistemaApertura p"),
    @NamedQuery(name = "PghValvulaSistemaApertura.findByIdValvulaActuacion", query = "SELECT p FROM PghValvulaSistemaApertura p INNER JOIN p.idValvulaActuacion val WHERE p.estado = '1' AND val.estado = '1' AND val.idValvulaActuacion = :idValvulaActuacion"),
    @NamedQuery(name = "PghValvulaSistemaApertura.findByIdValvSistAper", query = "SELECT p FROM PghValvulaSistemaApertura p WHERE p.estado = '1' AND p.idValvSistAper = :idValvSistAper"),
    @NamedQuery(name = "PghValvulaSistemaApertura.findByIdTipoApertura", query = "SELECT p FROM PghValvulaSistemaApertura p INNER JOIN p.idTipoApertura ta WHERE p.estado = '1' AND ta.idMaestroColumna = :idTipoApertura")
})
public class PghValvulaSistemaApertura extends Auditoria {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_VALV_SIST_APER_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    @Column(name = "ID_VALV_SIST_APER")
    private Long idValvSistAper;
    @JoinColumn(name = "ID_TIPO_APERTURA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoApertura;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @JoinColumn(name = "ID_VALVULA_ACTUACION", referencedColumnName = "ID_VALVULA_ACTUACION")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PghValvulaActuacion idValvulaActuacion;

    public PghValvulaSistemaApertura() {
    }

    public PghValvulaSistemaApertura(Long idValvSistAper) {
        this.idValvSistAper = idValvSistAper;
    }

    public Long getIdValvSistAper() {
        return idValvSistAper;
    }

    public void setIdValvSistAper(Long idValvSistAper) {
        this.idValvSistAper = idValvSistAper;
    }

    public MdiMaestroColumna getIdTipoApertura() {
        return idTipoApertura;
    }

    public void setIdTipoApertura(MdiMaestroColumna idTipoApertura) {
        this.idTipoApertura = idTipoApertura;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    

    public PghValvulaActuacion getIdValvulaActuacion() {
        return idValvulaActuacion;
    }

    public void setIdValvulaActuacion(PghValvulaActuacion idValvulaActuacion) {
        this.idValvulaActuacion = idValvulaActuacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idValvSistAper != null ? idValvSistAper.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghValvulaSistemaApertura)) {
            return false;
        }
        PghValvulaSistemaApertura other = (PghValvulaSistemaApertura) object;
        if ((this.idValvSistAper == null && other.idValvSistAper != null) || (this.idValvSistAper != null && !this.idValvSistAper.equals(other.idValvSistAper))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghValvulaSistemaApertura[ idValvSistAper=" + idValvSistAper + " ]";
    }
}
