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
@Table(name = "PGH_GRUPO_CILINDRO_CL")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghGrupoCilindroCl.findAll", query = "SELECT p FROM PghGrupoCilindroCl p WHERE p.estado ='1'"),
    @NamedQuery(name = "PghGrupoCilindroCl.findByIdGrupoCilindroCl", query = "SELECT p FROM PghGrupoCilindroCl p WHERE p.idGrupoCilindroCl = :idGrupoCilindroCl"),
    @NamedQuery(name = "PghGrupoCilindroCl.findByIdUnidadSupervisada", query = "SELECT p FROM PghGrupoCilindroCl p WHERE p.idUnidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada AND p.estado =:estado order by p.fechaCreacion")})
public class PghGrupoCilindroCl extends Auditoria {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Basic(optional = false)
    @NotNull
    @Column(name = "ID_GRUPO_CILINDRO_CL")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_GRUPO_CILINDRO_CL_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idGrupoCilindroCl;
	@JoinColumn(name = "ID_UNIDAD_SUPERVISADA" , referencedColumnName = "ID_UNIDAD_SUPERVISADA")
    @ManyToOne(fetch = FetchType.LAZY)
	private MdiUnidadSupervisada idUnidadSupervisada;	
	@JoinColumn(name = "ID_PRODUCTO" , referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(fetch = FetchType.LAZY)
	private MdiProducto idProducto;
	@Column(name = "CAPACIDAD")
    private Long capacidad;
	@Column(name = "CANTIDAD")
    private Long cantidad;
	@Column(name = "CAPACIDAD_TOTAL")
    private Long capacidadTotal;
	@Column(name = "ESTADO")
	private String estado;
	
	public PghGrupoCilindroCl(){
		
	}

	public Long getIdGrupoCilindroCl() {
		return idGrupoCilindroCl;
	}

	public void setIdGrupoCilindroCl(Long idGrupoCilindroCl) {
		this.idGrupoCilindroCl = idGrupoCilindroCl;
	}

	public MdiUnidadSupervisada getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(MdiUnidadSupervisada idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public MdiProducto getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(MdiProducto idProducto) {
		this.idProducto = idProducto;
	}

	public Long getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(Long capacidad) {
		this.capacidad = capacidad;
	}

	public Long getCantidad() {
		return cantidad;
	}

	public void setCantidad(Long cantidad) {
		this.cantidad = cantidad;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Long getCapacidadTotal() {
		return capacidadTotal;
	}

	public void setCapacidadTotal(Long capacidadTotal) {
		this.capacidadTotal = capacidadTotal;
	}
	
}
