/**
* Resumen
* Objeto			: PghTanque.java
* Descripción		: Objeto del modelo de dominio Pgh_Tanque.
* Fecha de Creación	: 25/07/2016.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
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
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "PGH_TANQUE")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghTanque.findAll", query = "SELECT p FROM PghTanque p"),
    @NamedQuery(name = "PghTanque.findByIdTanque", query = "SELECT p FROM PghTanque p WHERE p.idTanque = :idTanque"),
    @NamedQuery(name = "PghTanque.findBySerie", query = "SELECT p FROM PghTanque p WHERE p.serie = :serie"),
    @NamedQuery(name = "PghTanque.findByCapacidadNominal", query = "SELECT p FROM PghTanque p WHERE p.capacidadNominal = :capacidadNominal"),
    @NamedQuery(name = "PghTanque.findByIdUnidadMedidaCapNom", query = "SELECT p FROM PghTanque p WHERE p.idUnidadMedidaCapNom = :idUnidadMedidaCapNom"),
    @NamedQuery(name = "PghTanque.findByIdTipoInstalacion", query = "SELECT p FROM PghTanque p WHERE p.idTipoInstalacion = :idTipoInstalacion"),
    @NamedQuery(name = "PghTanque.findByAnioFabricacion", query = "SELECT p FROM PghTanque p WHERE p.anioFabricacion = :anioFabricacion"),
    @NamedQuery(name = "PghTanque.findByPresionDisenio", query = "SELECT p FROM PghTanque p WHERE p.presionDisenio = :presionDisenio"),
	@NamedQuery(name = "PghTanque.findByUnidadSupervisada", query = "SELECT p FROM PghTanque p WHERE p.estado = '1' and p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada order by p.numero "),
    @NamedQuery(name = "PghTanque.findByIdTipoTanque", query = "SELECT p FROM PghTanque p WHERE p.idTipoTanque = :idTipoTanque")})
public class PghTanque  extends Auditoria  {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TANQUE")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_TANQUE_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idTanque;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;    
    @Column(name = "SERIE")
    private String serie;
    @Column(name = "CAPACIDAD_NOMINAL")
    private Long capacidadNominal;
    @Column(name = "ID_UNIDAD_MEDIDA_CAP_NOM")
    private Long idUnidadMedidaCapNom;
    @JoinColumn(name = "ID_TIPO_INSTALACION")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoInstalacion;   
    @Column(name = "ANIO_FABRICACION")
    private Long anioFabricacion;
    @Column(name = "PRESION_DISENIO")
    private Long presionDisenio;
    @Column(name = "ID_UNIDAD_MEDIDA_PRE_DIS")
    private Long idUnidadMedidaPreDis;
    @Column(name = "PRESION_PRUEBA")
    private Long presionPrueba;
    @Column(name = "ID_UNIDAD_MEDIDA_PRE_PRU")
    private Long idUnidadMedidaPrePru;
    @Column(name = "PRUEBA_RADIOGRAFICA")
    private Long pruebaRadiografica;
    @Column(name = "ID_UNIDAD_MEDIDA_PRU_RAD")
    private Long idUnidadMedidaPruRad;
    @Column(name = "DIAMETRO_INTERIOR")
    private BigDecimal diametroInterior;
    @Column(name = "ID_UNIDAD_MEDIDA_DIA_INT")
    private Long idUnidadMedidaDiaInt;
    @Column(name = "DIAMETRO_EXTERIOR")
    private BigDecimal diametroExterior;
    @Column(name = "ID_UNIDAD_MEDIDA_DIA_EXT")
    private Long idUnidadMedidaDiaExt;
    @Column(name = "LONGITUD_CILINDRO")
    private BigDecimal longitudCilindro;
    @Column(name = "ID_UNIDAD_MEDIDA_LON_CIL")
    private Long idUnidadMedidaLonCil;
    @Column(name = "LONGITUD_TOTAL")
    private BigDecimal longitudTotal;
    @Column(name = "ID_UNIDAD_MEDIDA_LON_TOT")
    private Long idUnidadMedidaLonTot;
    @Column(name = "ESPESOR_TAPAS")
    private BigDecimal espesorTapas;
    @Column(name = "ID_UNIDAD_MEDIDA_ESP_TAP")
    private Long idUnidadMedidaEspTap;
    @Column(name = "ESPESOR_CUERPO")
    private BigDecimal espesorCuerpo;
    @Column(name = "ID_UNIDAD_MEDIDA_ESP_CUE")
    private Long idUnidadMedidaEspCue;
    @Column(name = "MATERIAL_TAPAS")
    private String materialTapas;
    @Column(name = "MATERIAL_CUERPO")
    private String materialCuerpo;    
    @Column(name = "NUMERO")
    private Long numero;    
    @JoinColumn(name = "ID_TIPO_TANQUE")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoTanque;
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadSupervisada idUnidadSupervisada;
    @OneToMany(mappedBy = "idTanque", fetch = FetchType.LAZY)
    private List<PghDetalleValvulaActuacion> pghDetalleValvulaActuacionList;
    @OneToMany(mappedBy = "idTanque", fetch = FetchType.LAZY)
    private List<PghAspersor> pghAspersorList;

    public PghTanque() {
    }

    public PghTanque(Long idTanque) {
        this.idTanque = idTanque;
    }

    public PghTanque(Long idTanque, String estado) {
        this.idTanque = idTanque;
        this.estado = estado;
    }

    public Long getIdTanque() {
        return idTanque;
    }

    public void setIdTanque(Long idTanque) {
        this.idTanque = idTanque;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public Long getCapacidadNominal() {
        return capacidadNominal;
    }

    public void setCapacidadNominal(Long capacidadNominal) {
        this.capacidadNominal = capacidadNominal;
    }

    public Long getIdUnidadMedidaCapNom() {
        return idUnidadMedidaCapNom;
    }

    public void setIdUnidadMedidaCapNom(Long idUnidadMedidaCapNom) {
        this.idUnidadMedidaCapNom = idUnidadMedidaCapNom;
    }

    public MdiMaestroColumna getIdTipoInstalacion() {
        return idTipoInstalacion;
    }

    public void setIdTipoInstalacion(MdiMaestroColumna idTipoInstalacion) {
        this.idTipoInstalacion = idTipoInstalacion;
    }

    public Long getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(Long anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }

    public Long getPresionDisenio() {
        return presionDisenio;
    }

    public void setPresionDisenio(Long presionDisenio) {
        this.presionDisenio = presionDisenio;
    }

    public Long getIdUnidadMedidaPreDis() {
        return idUnidadMedidaPreDis;
    }

    public void setIdUnidadMedidaPreDis(Long idUnidadMedidaPreDis) {
        this.idUnidadMedidaPreDis = idUnidadMedidaPreDis;
    }

    public Long getPresionPrueba() {
        return presionPrueba;
    }

    public void setPresionPrueba(Long presionPrueba) {
        this.presionPrueba = presionPrueba;
    }

    public Long getIdUnidadMedidaPrePru() {
        return idUnidadMedidaPrePru;
    }

    public void setIdUnidadMedidaPrePru(Long idUnidadMedidaPrePru) {
        this.idUnidadMedidaPrePru = idUnidadMedidaPrePru;
    }

    public Long getPruebaRadiografica() {
        return pruebaRadiografica;
    }

    public void setPruebaRadiografica(Long pruebaRadiografica) {
        this.pruebaRadiografica = pruebaRadiografica;
    }

    public Long getIdUnidadMedidaPruRad() {
        return idUnidadMedidaPruRad;
    }

    public void setIdUnidadMedidaPruRad(Long idUnidadMedidaPruRad) {
        this.idUnidadMedidaPruRad = idUnidadMedidaPruRad;
    }

    public BigDecimal getDiametroInterior() {
        return diametroInterior;
    }

    public void setDiametroInterior(BigDecimal diametroInterior) {
        this.diametroInterior = diametroInterior;
    }

    public Long getIdUnidadMedidaDiaInt() {
        return idUnidadMedidaDiaInt;
    }

    public void setIdUnidadMedidaDiaInt(Long idUnidadMedidaDiaInt) {
        this.idUnidadMedidaDiaInt = idUnidadMedidaDiaInt;
    }

    public BigDecimal getDiametroExterior() {
        return diametroExterior;
    }

    public void setDiametroExterior(BigDecimal diametroExterior) {
        this.diametroExterior = diametroExterior;
    }

    public Long getIdUnidadMedidaDiaExt() {
        return idUnidadMedidaDiaExt;
    }

    public void setIdUnidadMedidaDiaExt(Long idUnidadMedidaDiaExt) {
        this.idUnidadMedidaDiaExt = idUnidadMedidaDiaExt;
    }

    public BigDecimal getLongitudCilindro() {
        return longitudCilindro;
    }

    public void setLongitudCilindro(BigDecimal longitudCilindro) {
        this.longitudCilindro = longitudCilindro;
    }

    public Long getIdUnidadMedidaLonCil() {
        return idUnidadMedidaLonCil;
    }

    public void setIdUnidadMedidaLonCil(Long idUnidadMedidaLonCil) {
        this.idUnidadMedidaLonCil = idUnidadMedidaLonCil;
    }

    public BigDecimal getLongitudTotal() {
        return longitudTotal;
    }

    public void setLongitudTotal(BigDecimal longitudTotal) {
        this.longitudTotal = longitudTotal;
    }

    public Long getIdUnidadMedidaLonTot() {
        return idUnidadMedidaLonTot;
    }

    public void setIdUnidadMedidaLonTot(Long idUnidadMedidaLonTot) {
        this.idUnidadMedidaLonTot = idUnidadMedidaLonTot;
    }

    public BigDecimal getEspesorTapas() {
        return espesorTapas;
    }

    public void setEspesorTapas(BigDecimal espesorTapas) {
        this.espesorTapas = espesorTapas;
    }

    public Long getIdUnidadMedidaEspTap() {
        return idUnidadMedidaEspTap;
    }

    public void setIdUnidadMedidaEspTap(Long idUnidadMedidaEspTap) {
        this.idUnidadMedidaEspTap = idUnidadMedidaEspTap;
    }

    public BigDecimal getEspesorCuerpo() {
        return espesorCuerpo;
    }

    public void setEspesorCuerpo(BigDecimal espesorCuerpo) {
        this.espesorCuerpo = espesorCuerpo;
    }

    public Long getIdUnidadMedidaEspCue() {
        return idUnidadMedidaEspCue;
    }

    public void setIdUnidadMedidaEspCue(Long idUnidadMedidaEspCue) {
        this.idUnidadMedidaEspCue = idUnidadMedidaEspCue;
    }

    public String getMaterialTapas() {
        return materialTapas;
    }

    public void setMaterialTapas(String materialTapas) {
        this.materialTapas = materialTapas;
    }

    public String getMaterialCuerpo() {
        return materialCuerpo;
    }

    public void setMaterialCuerpo(String materialCuerpo) {
        this.materialCuerpo = materialCuerpo;
    }

    public MdiMaestroColumna getIdTipoTanque() {
        return idTipoTanque;
    }

    public void setIdTipoTanque(MdiMaestroColumna idTipoTanque) {
        this.idTipoTanque = idTipoTanque;
    }

    public MdiUnidadSupervisada getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }
    
    public List<PghDetalleValvulaActuacion> getPghDetalleValvulaActuacionList() {
		return pghDetalleValvulaActuacionList;
	}

	public void setPghDetalleValvulaActuacionList(List<PghDetalleValvulaActuacion> pghDetalleValvulaActuacionList) {
		this.pghDetalleValvulaActuacionList = pghDetalleValvulaActuacionList;
	}

	public List<PghAspersor> getPghAspersorList() {
		return pghAspersorList;
	}

	public void setPghAspersorList(List<PghAspersor> pghAspersorList) {
		this.pghAspersorList = pghAspersorList;
	}
	
	public Long getNumero() {
		return numero;
	}

	public void setNumero(Long numero) {
		this.numero = numero;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idTanque != null ? idTanque.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghTanque)) {
            return false;
        }
        PghTanque other = (PghTanque) object;
        if ((this.idTanque == null && other.idTanque != null) || (this.idTanque != null && !this.idTanque.equals(other.idTanque))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghTanque[ idTanque=" + idTanque + " ]";
    }
}
