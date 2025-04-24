package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


@Entity
@Table(name = "MDI_DIRCCION_UNIDAD_SUPRVISADA")
@NamedQueries({
    
})
public class MdiUnidadSupervisadaDireccion implements Serializable{
	
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "ID_DIRCCION_UNIDAD_SUPRVISADA")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_DIR_UNI_SUP_GEN")
    @SequenceGenerator(name = "SEQ_DIR_UNI_SUP_GEN", sequenceName = "MDI_DIRE_UNID_SUPERVISADA_SEQ", allocationSize = 1)
    private Long idDireccionUnidadSupervisada;

    @Column(name = "ETAPA")
    private String etapa;

    @Column(name = "REFERENCIA")
    private String referencia;

    @Column(name = "URBANIZACION")
    private String urbanizacion;

    
    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long unidadSupervisada;

    @Column(name = "FECHA_ACTUALIZACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;

    @Column(name = "FECHA_CREACION", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;

    @Column(name = "USUARIO_CREACION", nullable = false)
    private String usuarioCreacion;

    @Column(name = "USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;

    @Column(name = "TERMINAL_CREACION", nullable = false)
    private String terminalCreacion;

    @Column(name = "TERMINAL_ACTUALIZACION")
    private String terminalActualizacion;

    @Column(name = "DIRECCION_COMPLETA")
    private String direccionCompleta;

    @Column(name = "ID_TIPO_DIRECCION", nullable = false)
    private Long idTipoDireccion;

    @Column(name = "ID_DEPARTAMENTO", nullable = false)
    private String idDepartamento;

    @Column(name = "ID_PROVINCIA", nullable = false)
    private String idProvincia;

    @Column(name = "ID_DISTRITO", nullable = false)
    private String idDistrito;

    @Column(name = "ESTADO", nullable = false)
    private String estado;

    @Column(name = "ID_TIPO_VIA")
    private Long idTipoVia;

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

    @Column(name = "DESCRIPCION_VIA", nullable = false)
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

    @Column(name = "ID_EJECUCION_CREACION")
    private Long idEjecucionCreacion;

    @Column(name = "ID_EJECUCION_MODIFICACION")
    private Long idEjecucionModificacion;

	public Long getIdDireccionUnidadSupervisada() {
		return idDireccionUnidadSupervisada;
	}

	public void setIdDireccionUnidadSupervisada(Long idDireccionUnidadSupervisada) {
		this.idDireccionUnidadSupervisada = idDireccionUnidadSupervisada;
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

	public Long getUnidadSupervisada() {
		return unidadSupervisada;
	}

	public void setUnidadSupervisada(Long unidadSupervisada) {
		this.unidadSupervisada = unidadSupervisada;
	}

	public Date getFechaActualizacion() {
		return fechaActualizacion;
	}

	public void setFechaActualizacion(Date fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}

	public String getUsuarioActualizacion() {
		return usuarioActualizacion;
	}

	public void setUsuarioActualizacion(String usuarioActualizacion) {
		this.usuarioActualizacion = usuarioActualizacion;
	}

	public String getTerminalCreacion() {
		return terminalCreacion;
	}

	public void setTerminalCreacion(String terminalCreacion) {
		this.terminalCreacion = terminalCreacion;
	}

	public String getTerminalActualizacion() {
		return terminalActualizacion;
	}

	public void setTerminalActualizacion(String terminalActualizacion) {
		this.terminalActualizacion = terminalActualizacion;
	}

	public String getDireccionCompleta() {
		return direccionCompleta;
	}

	public void setDireccionCompleta(String direccionCompleta) {
		this.direccionCompleta = direccionCompleta;
	}

	public Long getIdTipoDireccion() {
		return idTipoDireccion;
	}

	public void setIdTipoDireccion(Long idTipoDireccion) {
		this.idTipoDireccion = idTipoDireccion;
	}

	public String getIdDepartamento() {
		return idDepartamento;
	}

	public void setIdDepartamento(String idDepartamento) {
		this.idDepartamento = idDepartamento;
	}

	public String getIdProvincia() {
		return idProvincia;
	}

	public void setIdProvincia(String idProvincia) {
		this.idProvincia = idProvincia;
	}

	public String getIdDistrito() {
		return idDistrito;
	}

	public void setIdDistrito(String idDistrito) {
		this.idDistrito = idDistrito;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Long getIdTipoVia() {
		return idTipoVia;
	}

	public void setIdTipoVia(Long idTipoVia) {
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

	public Long getIdEjecucionCreacion() {
		return idEjecucionCreacion;
	}

	public void setIdEjecucionCreacion(Long idEjecucionCreacion) {
		this.idEjecucionCreacion = idEjecucionCreacion;
	}

	public Long getIdEjecucionModificacion() {
		return idEjecucionModificacion;
	}

	public void setIdEjecucionModificacion(Long idEjecucionModificacion) {
		this.idEjecucionModificacion = idEjecucionModificacion;
	}
    
    
    
}
