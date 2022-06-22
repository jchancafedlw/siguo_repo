package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.math.BigDecimal;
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
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "PGH_TC_TANQUE_GNL")

@NamedQueries({
        @NamedQuery(name = "PghTanqueGnl.findAll", query = "SELECT p FROM PghTanqueGnl p"),
        @NamedQuery(name = "PghTanqueGnl.findById", query = "SELECT p FROM PghTanqueGnl p WHERE p.idTanqueGnl = :idTanqueGnl"),
        @NamedQuery(name = "PghTanqueGnl.findByUnidadSupervisada", query = "SELECT p FROM PghTanqueGnl p WHERE p.idUnidadSupervisada = :idUnidadSupervisada and tipoTanque = :tipoTanque and p.estadoRegistro = :estadoRegistro order by fechaCreacion"),
        @NamedQuery(name = "PghTanqueGnl.findUnidadesSupervisadas", query = "select distinct idUnidadSupervisada from PghTanqueGnl a where a.estadoRegistro = :estadoRegistro"),
        @NamedQuery(name = "PghTanqueGnl.getNuevoNumero", query = "select nvl(max(a.numero),0) + 1 from PghTanqueGnl a where a.idUnidadSupervisada = :idUnidadSupervisada and tipoTanque = :tipoTanque and a.estadoRegistro = :estadoRegistro"),
})

public class PghTanqueGnl extends GenericoDomain implements Serializable {
	
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TANQUE_GNL", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_SEQ_TANQUE_GNL", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idTanqueGnl;
    
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;
    
    @Column(name = "TI_TANQUE", updatable = false)
    private String tipoTanque;
     
    @Column(name = "NU_TANQUE", updatable = false)
    private Integer numero;
    
    @Column(name = "NU_SERIE")
    private String numeroSerie;

    @Column(name = "FE_INSTALACION")
    @Temporal(TemporalType.DATE)
    private Date fechaInstalacion;
    
    @Column(name = "ID_MES_FABRICACION")
    private Long idMesFabricacion;
    
    @Column(name = "ANIO_FABRICACION")
    private Integer anioFabricacion;
    
    @Column(name = "NO_FABRICANTE")
    private String nombreFabricante;
    
    @Column(name = "ID_SUBTIPO_TANQUE")
    private Long idSubtipoTanque; 
    
    @Column(name = "ID_TIPO_INSTALACION")
    private Long idTipoInstalacion;   
    
    @Column(name = "VOLUMEN_NOMINAL")
    private BigDecimal volumenNominal;

    @Column(name = "FE_CERTIFICACION_TANQUE")
    private Date fechaCertificacionTanque;
    
    @Column(name = "ORG_CERTIFICACION_TANQUE")
    private String organismoCertificacionTanque;

    @Column(name = "REC_INT_LONGITUD_TOTAL")
	private BigDecimal recipienteIntLongitudTotalNominal;
	
    @Column(name = "REC_INT_DIAMETRO")
	private BigDecimal recipienteIntDiametro;
	
    @Column(name = "REC_INT_ID_TIPO_CABEZAL")
	private Long recipienteIntIdTipoCabezal;
	
    @Column(name = "REC_INT_OTRO_TIPO_CABEZAL")
	private String recipienteIntOtroTipoCabezal;
	
    @Column(name = "REC_INT_ID_MATERIAL")
	private Long recipienteIntIdTipoMaterial;
	
    @Column(name = "REC_INT_TIPO_ACERO")
    private String recipienteIntTipoAcero;
	
    @Column(name = "REC_INT_ESPESOR_CUERPO")
	private BigDecimal recipienteIntEspesorCuerpo;
	
    @Column(name = "REC_INT_ESPESOR_CABEZAL")
	private BigDecimal recipienteIntEspesorCabezal;
	
    @Column(name = "REC_INT_NORMA_DISENO")
	private String recipienteIntNormaDisenoFabricacion;
	

    @Column(name = "REC_INT_TEMP_MIN_DISENO")
	private BigDecimal recipienteIntTemperaturaMinima;
	
    @Column(name = "REC_INT_PRES_MAX_OPER")
	private BigDecimal recipienteIntPresionMaxima;
	
    @Column(name = "REC_INT_PRES_PRUEBA")
	private BigDecimal recipienteIntPresionPrueba;
    

    @Column(name = "REC_INT_FECHA_CERTI")
    @Temporal(TemporalType.DATE)
	private Date recipienteIntFechaCertificacion;
    
    @Column(name = "REC_INT_ID_CERTIFICADO")
	private Long recipienteIntIdCertificado;
    
    @Column(name = "REC_INT_OTRO_CERTIFICADO")
	private String recipienteIntOtroCertificado;
    
//    @Column(name = "REC_INT_NOMBRE_INSPECT")
//	private String recipienteIntNombreInspector;
    
    @Column(name = "REC_INT_NUM_CERTIFICADO")
	private String recipienteIntNumCertificado;

    
    @Column(name = "REC_EXT_NORMA_DISENO")
	private String recipienteExtNormaDisenoFabricacion;
    
    @Column(name = "REC_EXT_ID_MATERIAL")
	private Long recipienteExtIdTipoMaterial;

    @Column(name = "REC_EXT_TIPO_ACERO")
    private String recipienteExtTipoAcero;
    
    @Column(name = "REC_EXT_ESPESOR_CUERPO")
	private BigDecimal recipienteExtEspesorCuerpo;
    
    @Column(name = "REC_EXT_ESPESOR_CABEZAL")
	private BigDecimal recipienteExtEspesorCabezal;
    
    @Column(name = "EXPEDIENTE_INGRESO")
    private String nroExpedienteIngreso;

    @Column(name = "ES_REGISTRO")
    private String estadoRegistro;


	public Long getIdTanqueGnl() {
		return idTanqueGnl;
	}

	public void setIdTanqueGnl(Long idTanqueGnl) {
		this.idTanqueGnl = idTanqueGnl;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public String getTipoTanque() {
		return tipoTanque;
	}

	public void setTipoTanque(String tipoTanque) {
		this.tipoTanque = tipoTanque;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	public Date getFechaInstalacion() {
		return fechaInstalacion;
	}

	public void setFechaInstalacion(Date fechaInstalacion) {
		this.fechaInstalacion = fechaInstalacion;
	}

	public Long getIdMesFabricacion() {
		return idMesFabricacion;
	}

	public void setIdMesFabricacion(Long idMesFabricacion) {
		this.idMesFabricacion = idMesFabricacion;
	}

	public Integer getAnioFabricacion() {
		return anioFabricacion;
	}

	public void setAnioFabricacion(Integer anioFabricacion) {
		this.anioFabricacion = anioFabricacion;
	}

	public String getNombreFabricante() {
		return nombreFabricante;
	}

	public void setNombreFabricante(String nombreFabricante) {
		this.nombreFabricante = nombreFabricante;
	}

	public Long getIdSubtipoTanque() {
		return idSubtipoTanque;
	}

	public void setIdSubtipoTanque(Long idSubtipoTanque) {
		this.idSubtipoTanque = idSubtipoTanque;
	}

	public Long getIdTipoInstalacion() {
		return idTipoInstalacion;
	}

	public void setIdTipoInstalacion(Long idTipoInstalacion) {
		this.idTipoInstalacion = idTipoInstalacion;
	}

	public BigDecimal getVolumenNominal() {
		return volumenNominal;
	}

	public void setVolumenNominal(BigDecimal volumenNominal) {
		this.volumenNominal = volumenNominal;
	}

	public BigDecimal getRecipienteIntLongitudTotalNominal() {
		return recipienteIntLongitudTotalNominal;
	}

	public void setRecipienteIntLongitudTotalNominal(
			BigDecimal recipienteIntLongitudTotalNominal) {
		this.recipienteIntLongitudTotalNominal = recipienteIntLongitudTotalNominal;
	}

	public BigDecimal getRecipienteIntDiametro() {
		return recipienteIntDiametro;
	}

	public void setRecipienteIntDiametro(BigDecimal recipienteIntDiametro) {
		this.recipienteIntDiametro = recipienteIntDiametro;
	}

	public Long getRecipienteIntIdTipoCabezal() {
		return recipienteIntIdTipoCabezal;
	}

	public void setRecipienteIntIdTipoCabezal(
			Long recipienteIntIdTipoCabezal) {
		this.recipienteIntIdTipoCabezal = recipienteIntIdTipoCabezal;
	}

	public Long getRecipienteIntIdTipoMaterial() {
		return recipienteIntIdTipoMaterial;
	}

	public void setRecipienteIntIdTipoMaterial(
			Long recipienteIntIdTipoMaterial) {
		this.recipienteIntIdTipoMaterial = recipienteIntIdTipoMaterial;
	}

	public BigDecimal getRecipienteIntEspesorCuerpo() {
		return recipienteIntEspesorCuerpo;
	}

	public void setRecipienteIntEspesorCuerpo(BigDecimal recipienteIntEspesorCuerpo) {
		this.recipienteIntEspesorCuerpo = recipienteIntEspesorCuerpo;
	}

	public BigDecimal getRecipienteIntEspesorCabezal() {
		return recipienteIntEspesorCabezal;
	}

	public void setRecipienteIntEspesorCabezal(
			BigDecimal recipienteIntEspesorCabezal) {
		this.recipienteIntEspesorCabezal = recipienteIntEspesorCabezal;
	}

	public String getRecipienteIntNormaDisenoFabricacion() {
		return recipienteIntNormaDisenoFabricacion;
	}

	public void setRecipienteIntNormaDisenoFabricacion(
			String recipienteIntNormaDisenoFabricacion) {
		this.recipienteIntNormaDisenoFabricacion = recipienteIntNormaDisenoFabricacion;
	}

	public BigDecimal getRecipienteIntTemperaturaMinima() {
		return recipienteIntTemperaturaMinima;
	}

	public void setRecipienteIntTemperaturaMinima(
			BigDecimal recipienteIntTemperaturaMinima) {
		this.recipienteIntTemperaturaMinima = recipienteIntTemperaturaMinima;
	}

	public BigDecimal getRecipienteIntPresionMaxima() {
		return recipienteIntPresionMaxima;
	}

	public void setRecipienteIntPresionMaxima(BigDecimal recipienteIntPresionMaxima) {
		this.recipienteIntPresionMaxima = recipienteIntPresionMaxima;
	}

	public BigDecimal getRecipienteIntPresionPrueba() {
		return recipienteIntPresionPrueba;
	}

	public void setRecipienteIntPresionPrueba(BigDecimal recipienteIntPresionPrueba) {
		this.recipienteIntPresionPrueba = recipienteIntPresionPrueba;
	}

	public Date getRecipienteIntFechaCertificacion() {
		return recipienteIntFechaCertificacion;
	}

	public void setRecipienteIntFechaCertificacion(
			Date recipienteIntFechaCertificacion) {
		this.recipienteIntFechaCertificacion = recipienteIntFechaCertificacion;
	}

	public Long getRecipienteIntIdCertificado() {
		return recipienteIntIdCertificado;
	}

	public void setRecipienteIntIdCertificado(
			Long recipienteIntIdCertificado) {
		this.recipienteIntIdCertificado = recipienteIntIdCertificado;
	}

	public String getRecipienteIntOtroCertificado() {
		return recipienteIntOtroCertificado;
	}

	public void setRecipienteIntOtroCertificado(String recipienteIntOtroCertificado) {
		this.recipienteIntOtroCertificado = recipienteIntOtroCertificado;
	}

	public String getRecipienteIntNumCertificado() {
		return recipienteIntNumCertificado;
	}

	public void setRecipienteIntNumCertificado(String recipienteIntNumCertificado) {
		this.recipienteIntNumCertificado = recipienteIntNumCertificado;
	}

	public String getRecipienteExtNormaDisenoFabricacion() {
		return recipienteExtNormaDisenoFabricacion;
	}

	public void setRecipienteExtNormaDisenoFabricacion(
			String recipienteExtNormaDisenoFabricacion) {
		this.recipienteExtNormaDisenoFabricacion = recipienteExtNormaDisenoFabricacion;
	}

	public Long getRecipienteExtIdTipoMaterial() {
		return recipienteExtIdTipoMaterial;
	}

	public void setRecipienteExtIdTipoMaterial(
			Long recipienteExtIdTipoMaterial) {
		this.recipienteExtIdTipoMaterial = recipienteExtIdTipoMaterial;
	}

	public BigDecimal getRecipienteExtEspesorCuerpo() {
		return recipienteExtEspesorCuerpo;
	}

	public void setRecipienteExtEspesorCuerpo(BigDecimal recipienteExtEspesorCuerpo) {
		this.recipienteExtEspesorCuerpo = recipienteExtEspesorCuerpo;
	}

	public BigDecimal getRecipienteExtEspesorCabezal() {
		return recipienteExtEspesorCabezal;
	}

	public void setRecipienteExtEspesorCabezal(
			BigDecimal recipienteExtEspesorCabezal) {
		this.recipienteExtEspesorCabezal = recipienteExtEspesorCabezal;
	}

	public String getEstadoRegistro() {
		return estadoRegistro;
	}

	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}

	public Date getFechaCertificacionTanque() {
		return fechaCertificacionTanque;
	}

	public void setFechaCertificacionTanque(Date fechaCertificacionTanque) {
		this.fechaCertificacionTanque = fechaCertificacionTanque;
	}

	public String getOrganismoCertificacionTanque() {
		return organismoCertificacionTanque;
	}

	public void setOrganismoCertificacionTanque(String organismoCertificacionTanque) {
		this.organismoCertificacionTanque = organismoCertificacionTanque;
	}

	public String getRecipienteIntOtroTipoCabezal() {
		return recipienteIntOtroTipoCabezal;
	}

	public void setRecipienteIntOtroTipoCabezal(String recipienteIntOtroTipoCabezal) {
		this.recipienteIntOtroTipoCabezal = recipienteIntOtroTipoCabezal;
	}

	public String getRecipienteIntTipoAcero() {
		return recipienteIntTipoAcero;
	}

	public void setRecipienteIntTipoAcero(String recipienteIntTipoAcero) {
		this.recipienteIntTipoAcero = recipienteIntTipoAcero;
	}

	public String getRecipienteExtTipoAcero() {
		return recipienteExtTipoAcero;
	}

	public void setRecipienteExtTipoAcero(String recipienteExtTipoAcero) {
		this.recipienteExtTipoAcero = recipienteExtTipoAcero;
	}

	public String getNroExpedienteIngreso() {
		return nroExpedienteIngreso;
	}

	public void setNroExpedienteIngreso(String nroExpedienteIngreso) {
		this.nroExpedienteIngreso = nroExpedienteIngreso;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idTanqueGnl != null ? idTanqueGnl.hashCode() : 0);
        return hash;
    }

	@Override
    public boolean equals(Object object) {
        if (!(object instanceof PghTanqueGnl)) {
            return false;
        }
        PghTanqueGnl other = (PghTanqueGnl) object;
        if ((this.idTanqueGnl == null && other.idTanqueGnl != null)
                || (this.idTanqueGnl != null && !this.idTanqueGnl
                .equals(other.idTanqueGnl))) {
            return false;
        }
        return true;
    }


}
