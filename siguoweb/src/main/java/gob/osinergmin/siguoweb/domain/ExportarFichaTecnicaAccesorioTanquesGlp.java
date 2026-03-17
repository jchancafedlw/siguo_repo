package gob.osinergmin.siguoweb.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "NPS_VW_EX_FIC_TEC_TANQ_GLP_ACC")
@NamedQueries({
    @NamedQuery(name = "ExportarFichaTecnicaAccesorioTanquesGlp.findAll", query = "SELECT us FROM ExportarFichaTecnicaAccesorioTanquesGlp us"),
    @NamedQuery(name = "ExportarFichaTecnicaAccesorioTanquesGlp.findByFiltro", query = "SELECT us FROM ExportarFichaTecnicaAccesorioTanquesGlp us WHERE 1=1 AND "
    		+ " us.registroHidrocarburo LIKE :registroHidrocarburo AND "
			 + " us.codigoOsinergmin LIKE :codigoOsinergmin AND "
			 + " us.direccionOperativa LIKE :direccionOperativa AND "
			 + " us.ruc LIKE :ruc AND "
			 + " us.departamento LIKE :departamento AND " 
			 + " us.provincia LIKE :provincia AND "
			 + " us.numeroSerieTanque LIKE :numeroSerieTanque AND "
			 + " us.distrito LIKE :distrito AND " 
			 + " us.razonSocial LIKE :razonSocial "
    		) 
})
public class ExportarFichaTecnicaAccesorioTanquesGlp {
	
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name ="ID_ITEM")
	private Long idItem;
	
	@Column(name ="ID_UNIDAD_SUPERVISADA")
	private Long idUnidadSupervisada;
	
	@Column(name ="CO_OSINERGMIN")
	private String codigoOsinergmin;
	
    @Column(name = "RUC")
    private String ruc;
	
	@Column(name ="DE_REGISTRO_HIDROCARBURO")
	private String registroHidrocarburo;
	
	@Column(name ="DE_ESTADO_RHO")
	private String estadoRHO;
	
	@Column(name ="DE_RAZON_SOCIAL")
	private String razonSocial;
	
	@Column(name ="ID_AGENTE_ACTIVIDAD")
	private Long idAgenteActividad;
	
	@Column(name ="DE_AGENTE_ACTIVIDAD")
	private String descripcionAgenteActividad;
	
    @Column(name = "DIRECCION_OPERATIVA")
    private String direccionOperativa;

    @Column(name = "DISTRITO")
    private String distrito;
    
    @Column(name = "PROVINCIA")
    private String provincia;
    
    @Column(name = "DEPARTAMENTO")
    private String departamento;
	
	@Column(name ="NU_TANQUE_TAN")
	private String numeroTanque;
	
	@Column(name ="NU_SERIE_TAN")
	private String numeroSerieTanque;
	
	@Column(name ="DE_SERVICIO")
	private String descripcionServicio;
	
	@Column(name ="DE_ACCESORIO")
	private String descripcionAccesorio;
	
	@Column(name ="MARCA")
	private String marca;
	
	@Column(name ="MODELO")
	private String modelo;
	
	@Column(name ="DE_DATOS_FABRICACION")
	private String datosFabricacion;
	
	@Column(name ="DE_ARCHIVO_ADJUNTO")
	private String descripcionArchivoAdjunto;
	
	@Column(name ="DE_INFORMACION_ENVIADA")
	private String informacionEnviada;

	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public String getCodigoOsinergmin() {
		return codigoOsinergmin;
	}

	public void setCodigoOsinergmin(String codigoOsinergmin) {
		this.codigoOsinergmin = codigoOsinergmin;
	}

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public String getRegistroHidrocarburo() {
		return registroHidrocarburo;
	}

	public void setRegistroHidrocarburo(String registroHidrocarburo) {
		this.registroHidrocarburo = registroHidrocarburo;
	}

	public String getEstadoRHO() {
		return estadoRHO;
	}

	public void setEstadoRHO(String estadoRHO) {
		this.estadoRHO = estadoRHO;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public Long getIdAgenteActividad() {
		return idAgenteActividad;
	}

	public void setIdAgenteActividad(Long idAgenteActividad) {
		this.idAgenteActividad = idAgenteActividad;
	}

	public String getDescripcionAgenteActividad() {
		return descripcionAgenteActividad;
	}

	public void setDescripcionAgenteActividad(String descripcionAgenteActividad) {
		this.descripcionAgenteActividad = descripcionAgenteActividad;
	}

	public String getDireccionOperativa() {
		return direccionOperativa;
	}

	public void setDireccionOperativa(String direccionOperativa) {
		this.direccionOperativa = direccionOperativa;
	}

	public String getDistrito() {
		return distrito;
	}

	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	public String getNumeroTanque() {
		return numeroTanque;
	}

	public void setNumeroTanque(String numeroTanque) {
		this.numeroTanque = numeroTanque;
	}

	public String getNumeroSerieTanque() {
		return numeroSerieTanque;
	}

	public void setNumeroSerieTanque(String numeroSerieTanque) {
		this.numeroSerieTanque = numeroSerieTanque;
	}

	public String getDescripcionServicio() {
		return descripcionServicio;
	}

	public void setDescripcionServicio(String descripcionServicio) {
		this.descripcionServicio = descripcionServicio;
	}

	public String getDescripcionAccesorio() {
		return descripcionAccesorio;
	}

	public void setDescripcionAccesorio(String descripcionAccesorio) {
		this.descripcionAccesorio = descripcionAccesorio;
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

	public String getDatosFabricacion() {
		return datosFabricacion;
	}

	public void setDatosFabricacion(String datosFabricacion) {
		this.datosFabricacion = datosFabricacion;
	}

	public String getDescripcionArchivoAdjunto() {
		return descripcionArchivoAdjunto;
	}

	public void setDescripcionArchivoAdjunto(String descripcionArchivoAdjunto) {
		this.descripcionArchivoAdjunto = descripcionArchivoAdjunto;
	}

	public String getInformacionEnviada() {
		return informacionEnviada;
	}

	public void setInformacionEnviada(String informacionEnviada) {
		this.informacionEnviada = informacionEnviada;
	}
}
