/**
* Resumen		
* Objeto			: MdiDirccionUnidadSuprvisada.java
* Descripción		: Clase del modelo de dominio MdiDirccionUnidadSuprvisada
* Fecha de Creación	: 17/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 10
* Autor				: dcuse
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
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.persistence.OneToMany;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "MDI_DIRCCION_UNIDAD_SUPRVISADA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiDirccionUnidadSuprvisada.findAll", query = "SELECT m FROM MdiDirccionUnidadSuprvisada m"),
    @NamedQuery(name = "MdiDirccionUnidadSuprvisada.findByIdDirccionUnidadSuprvisada", query = "SELECT m FROM MdiDirccionUnidadSuprvisada m WHERE m.idDirccionUnidadSuprvisada = :idDirccionUnidadSuprvisada"),
    @NamedQuery(name = "MdiDirccionUnidadSuprvisada.findByEstado", query = "SELECT m FROM MdiDirccionUnidadSuprvisada m WHERE m.estado = :estado"),
    @NamedQuery(name = "MdiDirccionUnidadSuprvisada.findByIdUnidadSupervisada", query = "SELECT m FROM MdiDirccionUnidadSuprvisada m where m.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and m.estado='1'"),
    @NamedQuery(name = "MdiDirccionUnidadSuprvisada.findByIdTipoDireccion", query = "SELECT m FROM MdiDirccionUnidadSuprvisada m where m.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada and m.idTipoDireccion.idMaestroColumna = :idTipoDireccion and  m.idTipoDireccion.codigo = 'TDIR01' and m.estado='1'")
})
public class MdiDirccionUnidadSuprvisada extends Auditoria {
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy=GenerationType.AUTO, generator = "MDI_DIRE_UNID_SUPERVISADA_SEQ")
    @SequenceGenerator(name = "MDI_DIRE_UNID_SUPERVISADA_SEQ", sequenceName = "MDI_DIRE_UNID_SUPERVISADA_SEQ")
    @Column(name = "ID_DIRCCION_UNIDAD_SUPRVISADA")
    private Long idDirccionUnidadSuprvisada;
    @Column(name = "ETAPA")
    private String etapa;
    @Column(name = "REFERENCIA")
    private String referencia;
    @Column(name = "URBANIZACION")
    private String urbanizacion;
    @Column(name = "DIRECCION_COMPLETA")
    private String direccionCompleta;
    @JoinColumn(name = "ID_TIPO_DIRECCION")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoDireccion;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;    
    @JoinColumn(name = "ID_TIPO_VIA")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoVia; 
    @Column(name = "NUMERO_VIA")
    private String numeroVia;
    @Column(name = "NUMERO_DEPARTAMENTO")
    private String numeroDepartamento;
    @Column(name = "LOTE")
    private String lote;
    @Column(name = "MANZANA")
    private String manzana;
    @Column(name = "INTERIOR")
    private String interior;
    @Column(name = "KILOMETRO")
    private String kilometro;
    @Column(name = "BLOCK_CHALLET")
    private String blockChallet;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION_VIA")
    private String descripcionVia;
    @Column(name = "TELEFONO1")
    private String telefono1;
    @Column(name = "TELEFONO2")
    private String telefono2;
    @Column(name = "TELEFONO3")
    private String telefono3;
    @Column(name = "FAX")
    private String fax;
    @Column(name = "CORREO_ELECTRONICO")
    private String correoElectronico;
	@JoinColumns({
        @JoinColumn(name = "ID_DEPARTAMENTO", referencedColumnName = "ID_DEPARTAMENTO"),
        @JoinColumn(name = "ID_PROVINCIA", referencedColumnName = "ID_PROVINCIA"),
        @JoinColumn(name = "ID_DISTRITO", referencedColumnName = "ID_DISTRITO")})
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiUbigeo mdiUbigeo;
    
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;
    
    @OneToMany(mappedBy = "idDireccionUnidadSup", fetch = FetchType.LAZY)
    private List<MdiCoordenada> mdiCoordenadaList; 
    
    public MdiDirccionUnidadSuprvisada() {
    }

    public MdiDirccionUnidadSuprvisada(Long idDirccionUnidadSuprvisada) {
        this.idDirccionUnidadSuprvisada = idDirccionUnidadSuprvisada;
    }
    
    public Long getIdDirccionUnidadSuprvisada() {
        return idDirccionUnidadSuprvisada;
    }

    public void setIdDirccionUnidadSuprvisada(Long idDirccionUnidadSuprvisada) {
        this.idDirccionUnidadSuprvisada = idDirccionUnidadSuprvisada;
    }

    public String getEtapa() {
        return etapa;
    }

    public void setEtapa(String etapa) {
        this.etapa = etapa;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getUrbanizacion() {
        return urbanizacion;
    }

    public void setUrbanizacion(String urbanizacion) {
        this.urbanizacion = urbanizacion;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public MdiMaestroColumna getIdTipoDireccion() {
        return idTipoDireccion;
    }

    public void setIdTipoDireccion(MdiMaestroColumna idTipoDireccion) {
        this.idTipoDireccion = idTipoDireccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public MdiMaestroColumna getIdTipoVia() {
        return idTipoVia;
    }

    public void setIdTipoVia(MdiMaestroColumna idTipoVia) {
        this.idTipoVia = idTipoVia;
    }

    public String getNumeroVia() {
        return numeroVia;
    }

    public void setNumeroVia(String numeroVia) {
        this.numeroVia = numeroVia;
    }

    public String getNumeroDepartamento() {
        return numeroDepartamento;
    }

    public void setNumeroDepartamento(String numeroDepartamento) {
        this.numeroDepartamento = numeroDepartamento;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getInterior() {
        return interior;
    }

    public void setInterior(String interior) {
        this.interior = interior;
    }

    public String getKilometro() {
        return kilometro;
    }

    public void setKilometro(String kilometro) {
        this.kilometro = kilometro;
    }

    public String getBlockChallet() {
        return blockChallet;
    }

    public void setBlockChallet(String blockChallet) {
        this.blockChallet = blockChallet;
    }

    public String getDescripcionVia() {
        return descripcionVia;
    }

    public void setDescripcionVia(String descripcionVia) {
        this.descripcionVia = descripcionVia;
    }
	
    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }

	public String getTelefono1() {
		return telefono1;
	}

	public void setTelefono1(String telefono1) {
		this.telefono1 = telefono1;
	}

	public String getTelefono2() {
		return telefono2;
	}

	public void setTelefono2(String telefono2) {
		this.telefono2 = telefono2;
	}

	public String getTelefono3() {
		return telefono3;
	}

	public void setTelefono3(String telefono3) {
		this.telefono3 = telefono3;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getCorreoElectronico() {
		return correoElectronico;
	}

	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}

	public MdiUbigeo getMdiUbigeo() {
		return mdiUbigeo;
	}

	public void setMdiUbigeo(MdiUbigeo mdiUbigeo) {
		this.mdiUbigeo = mdiUbigeo;
	} 

	@XmlTransient
    public List<MdiCoordenada> getMdiCoordenadaList() {
		return mdiCoordenadaList;
    }

    public void setMdiCoordenadaList(List<MdiCoordenada> mdiCoordenadaList) {
    	this.mdiCoordenadaList = mdiCoordenadaList;
    }

    @Override
    public int hashCode() {
		int hash = 0;
		hash += (idDirccionUnidadSuprvisada != null ? idDirccionUnidadSuprvisada.hashCode() : 0);
		return hash;
    }

    @Override
    public boolean equals(Object object) {
		if (!(object instanceof MdiDirccionUnidadSuprvisada)) {
		    return false;
	}
	MdiDirccionUnidadSuprvisada other = (MdiDirccionUnidadSuprvisada) object;
		if ((this.idDirccionUnidadSuprvisada == null && other.idDirccionUnidadSuprvisada != null)
			|| (this.idDirccionUnidadSuprvisada != null && !this.idDirccionUnidadSuprvisada.equals(other.idDirccionUnidadSuprvisada))) {
		    return false;
	}
	return true;
    }

    @Override
    public String toString() {
    	return "gob.osinergmin.mdiws.domain.MdiDirccionUnidadSuprvisada[ idDirccionUnidadSuprvisada=" + idDirccionUnidadSuprvisada + " ]";
    }
}
