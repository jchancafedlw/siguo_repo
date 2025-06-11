
package gob.osinergmin.siguoweb.domain;

import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "SIGUO_VW_EXPORTAR_TANQUE_CL")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ExportarTanquesCL.findAll", query = "SELECT t FROM ExportarTanquesCL t"),
    @NamedQuery(name = "ExportarTanquesCL.findByFiltro",   query = "SELECT e FROM ExportarTanquesCL e WHERE "
											          + "(:codigoOsinergmin IS NULL OR e.codigoOsinergmin = :codigoOsinergmin) AND "
											          + "(:numeroRegistroHidrocarburo IS NULL OR e.numeroRegistroHidrocarburo = :numeroRegistroHidrocarburo) AND "
											          + "(:direccionCompleta IS NULL OR e.direccionCompleta LIKE :direccionCompleta) AND "
											          + "(:numeroSerie IS NULL OR e.numeroSerie = :numeroSerie) AND "
											          + "(:departamento IS NULL OR e.departamento LIKE :departamento) AND "
											          + "(:provincia IS NULL OR e.provincia LIKE :provincia) AND "
											          + "(:distrito IS NULL OR e.distrito LIKE :distrito) AND "
											          + "(:razonSocial IS NULL OR e.razonSocial LIKE :razonSocial) AND "
											          + "(:estadoTanque IS NULL OR e.estadoTanque = :estadoTanque)")


})
public class ExportarTanquesCL{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    
	
		@Id
		@Column(name = "NUMERO_FILA") // 
	    private Long id;
	
	    @Column(name = "NUMERO_SERIE") // 
	    private String numeroSerie;

	    @Column(name = "CODIGO_OSINERGMIN")
	    private String codigoOsinergmin;

	    @Column(name = "NOMBRE_UNIDAD")
	    private String nombreUnidad;

	    @Column(name = "RAZON_SOCIAL")
	    private String razonSocial;

	    @Column(name = "NUMERO_REGISTRO_HIDROCARBURO")
	    private String numeroRegistroHidrocarburo;

	    @Column(name = "ANIO_FABRICACION")
	    private Integer anioFabricacion;

	    @Column(name = "NOMBRE_FABRICANTE")
	    private String nombreFabricante;

	    @Column(name = "MES_FABRICACION")
	    private String mesFabricacion;

	    @Column(name = "TIPO_INSTALACION")
	    private String tipoInstalacion;

	    @Column(name = "MATERIAL")
	    private String material;

	    @Column(name = "CAPACIDAD_TANQUE")
	    private Double capacidadTanque;

	    @Column(name = "NUMERO_TANQUE")
	    private String numeroTanque;

	    @Column(name = "NUMERO_COPARTIMIENTO")
	    private String numeroCopartimiento;

	    @Column(name = "CAPACIDAD_COMPARTIMIENTO")
	    private Double capacidadCompartimiento;

	    @Column(name = "F_PROX_PRUEB_HERMETICIDAD")
	    @Temporal(TemporalType.DATE)
	    private Date fProxPruebHermeticidad;

	    @Column(name = "DIRECCION_COMPLETA")
	    private String direccionCompleta;

	    @Column(name = "DEPARTAMENTO")
	    private String departamento;

	    @Column(name = "PROVINCIA")
	    private String provincia;

	    @Column(name = "DISTRITO")
	    private String distrito;

	    @Column(name = "ESTADO_TANQUE")
	    private String estadoTanque;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getNumeroSerie() {
			return numeroSerie;
		}

		public void setNumeroSerie(String numeroSerie) {
			this.numeroSerie = numeroSerie;
		}

		public String getCodigoOsinergmin() {
			return codigoOsinergmin;
		}

		public void setCodigoOsinergmin(String codigoOsinergmin) {
			this.codigoOsinergmin = codigoOsinergmin;
		}

		public String getNombreUnidad() {
			return nombreUnidad;
		}

		public void setNombreUnidad(String nombreUnidad) {
			this.nombreUnidad = nombreUnidad;
		}

		public String getRazonSocial() {
			return razonSocial;
		}

		public void setRazonSocial(String razonSocial) {
			this.razonSocial = razonSocial;
		}

		public String getNumeroRegistroHidrocarburo() {
			return numeroRegistroHidrocarburo;
		}

		public void setNumeroRegistroHidrocarburo(String numeroRegistroHidrocarburo) {
			this.numeroRegistroHidrocarburo = numeroRegistroHidrocarburo;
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

		public String getMesFabricacion() {
			return mesFabricacion;
		}

		public void setMesFabricacion(String mesFabricacion) {
			this.mesFabricacion = mesFabricacion;
		}

		public String getTipoInstalacion() {
			return tipoInstalacion;
		}

		public void setTipoInstalacion(String tipoInstalacion) {
			this.tipoInstalacion = tipoInstalacion;
		}

		public String getMaterial() {
			return material;
		}

		public void setMaterial(String material) {
			this.material = material;
		}

		public Double getCapacidadTanque() {
			return capacidadTanque;
		}

		public void setCapacidadTanque(Double capacidadTanque) {
			this.capacidadTanque = capacidadTanque;
		}

		public String getNumeroTanque() {
			return numeroTanque;
		}

		public void setNumeroTanque(String numeroTanque) {
			this.numeroTanque = numeroTanque;
		}

		public String getNumeroCopartimiento() {
			return numeroCopartimiento;
		}

		public void setNumeroCopartimiento(String numeroCopartimiento) {
			this.numeroCopartimiento = numeroCopartimiento;
		}

		public Double getCapacidadCompartimiento() {
			return capacidadCompartimiento;
		}

		public void setCapacidadCompartimiento(Double capacidadCompartimiento) {
			this.capacidadCompartimiento = capacidadCompartimiento;
		}

		public Date getfProxPruebHermeticidad() {
			return fProxPruebHermeticidad;
		}

		public void setfProxPruebHermeticidad(Date fProxPruebHermeticidad) {
			this.fProxPruebHermeticidad = fProxPruebHermeticidad;
		}

		public String getDireccionCompleta() {
			return direccionCompleta;
		}

		public void setDireccionCompleta(String direccionCompleta) {
			this.direccionCompleta = direccionCompleta;
		}

		public String getDepartamento() {
			return departamento;
		}

		public void setDepartamento(String departamento) {
			this.departamento = departamento;
		}

		public String getProvincia() {
			return provincia;
		}

		public void setProvincia(String provincia) {
			this.provincia = provincia;
		}

		public String getDistrito() {
			return distrito;
		}

		public void setDistrito(String distrito) {
			this.distrito = distrito;
		}

		public String getEstadoTanque() {
			return estadoTanque;
		}

		public void setEstadoTanque(String estadoTanque) {
			this.estadoTanque = estadoTanque;
		}

	    

}
