/**
* Resumen		
* Objeto			: MdiCoordenada.java
* Descripción		: Clase del modelo de dominio MdiCoordenada
* Fecha de Creación	: 01/09/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 09
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 

package gob.osinergmin.siguoweb.domain;
import java.util.List;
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
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author kperezm
 */
@Entity
@Table(name = "MDI_COORDENADA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiCoordenada.findAll", query = "SELECT m FROM MdiCoordenada m WHERE m.estado = '1'"),
    @NamedQuery(name = "MdiCoordenada.findByIdCoordenada", query = "SELECT m FROM MdiCoordenada m WHERE m.idCoordenada = :idCoordenada and m.estado = '1'"),
    @NamedQuery(name = "MdiCoordenada.findByIdDirccionUnidadSuprvisada", query = "SELECT m FROM MdiCoordenada m WHERE m.idDireccionUnidadSup.idDirccionUnidadSuprvisada = :idDirccionUnidadSuprvisada"),
    @NamedQuery(name = "MdiCoordenada.findByTipoCoordenada", query = "SELECT m FROM MdiCoordenada m WHERE m.tipoCoordenada = :tipoCoordenada"),
    @NamedQuery(name = "MdiCoordenada.findByEstado", query = "SELECT m FROM MdiCoordenada m WHERE m.estado = :estado")})
public class MdiCoordenada extends Auditoria {

	private static final long serialVersionUID = 1L;
	
    @Id
    @Basic(optional = false)
    @Column(name = "ID_COORDENADA", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "MDI_COORDENADA_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idCoordenada;
    @Column(name = "BANDA")
    private String banda;
    @JoinColumn(name = "TIPO_COORDENADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna tipoCoordenada;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @OneToMany(mappedBy = "idCoordenada", fetch = FetchType.LAZY)
    private List<MdiPunto> mdiPuntoSet;

    @JoinColumn(name = "ID_DIRCCION_UNIDAD_SUPRVISADA", referencedColumnName = "ID_DIRCCION_UNIDAD_SUPRVISADA")
    @ManyToOne
    private MdiDirccionUnidadSuprvisada idDireccionUnidadSup;
    
    public MdiCoordenada() {
    }

    public MdiCoordenada(Long idCoordenada) {
        this.idCoordenada = idCoordenada;
    }

    public Long getIdCoordenada() {
        return idCoordenada;
    }

    public void setIdCoordenada(Long idCoordenada) {
        this.idCoordenada = idCoordenada;
    }

    public String getBanda() {
        return banda;
    }

    public void setBanda(String banda) {
        this.banda = banda;
    }

    public MdiMaestroColumna getTipoCoordenada() {
        return tipoCoordenada;
    }

    public void setTipoCoordenada(MdiMaestroColumna tipoCoordenada) {
        this.tipoCoordenada = tipoCoordenada;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public MdiDirccionUnidadSuprvisada getIdDirccionUnidadSuprvisada() {
        return idDireccionUnidadSup;
    }

    public void setIdDirccionUnidadSuprvisada(MdiDirccionUnidadSuprvisada idDireccionUnidadSup) {
        this.idDireccionUnidadSup = idDireccionUnidadSup;
    }

    @XmlTransient
    public List<MdiPunto> getMdiPuntoSet() {
        return mdiPuntoSet;
    }

    public void setMdiPuntoSet(List<MdiPunto> mdiPuntoSet) {
        this.mdiPuntoSet = mdiPuntoSet;
    }
}
