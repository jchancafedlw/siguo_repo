package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;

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
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "PGH_TD_TANQUE_ACCES")
@NamedQueries({
    @NamedQuery(name = "PghTanqueAccesorio.findByEquipamiento", query = "SELECT p FROM PghTanqueAccesorio p WHERE idTanqueEquipamiento = :idTanqueEquipamiento and p.estadoRegistro = :estadoRegistro order by idTanqueEquipamiento, idAccesorio"),
})

public class PghTanqueAccesorio extends GenericoDomain implements Serializable {
	
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TANQUE_ACCES", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_SEQ_TANQUE_ACCES", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idTanqueAccesorio;
    
    @Column(name = "ID_TANQUE_EQUIP")
    private Long idTanqueEquipamiento;

    @Column(name = "ID_ACCESORIO")
    private Long idAccesorio;

    @Column(name = "MARCA")
    private String marca;
    
    @Column(name = "MODELO")
    private String modelo;
    
    @Column(name = "NU_SERIE")
    private String numeroSerie;
    
    @Column(name = "ID_MES_FABRICACION")
    private Long idMesFabricacion;
    
    @Column(name = "ANIO_FABRICACION")
    private Integer anioFabricacion;
    
    @Column(name = "ID_DOCUMENTO_ADJUNTO")
    private Long idDocumentoAdjunto;
    
    @Column(name = "ES_REGISTRO")
    private String estadoRegistro;
   
	public Long getIdTanqueAccesorio() {
		return idTanqueAccesorio;
	}

	public void setIdTanqueAccesorio(Long idTanqueAccesorio) {
		this.idTanqueAccesorio = idTanqueAccesorio;
	}

	public Long getIdTanqueEquipamiento() {
		return idTanqueEquipamiento;
	}

	public void setIdTanqueEquipamiento(Long idTanqueEquipamiento) {
		this.idTanqueEquipamiento = idTanqueEquipamiento;
	}

	public Long getIdAccesorio() {
		return idAccesorio;
	}

	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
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

	public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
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

	public String getEstadoRegistro() {
		return estadoRegistro;
	}

	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}

	public Long getIdDocumentoAdjunto() {
		return idDocumentoAdjunto;
	}

	public void setIdDocumentoAdjunto(Long idDocumentoAdjunto) {
		this.idDocumentoAdjunto = idDocumentoAdjunto;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idTanqueAccesorio != null ? idTanqueAccesorio.hashCode() : 0);
        return hash;
    }

	@Override
    public boolean equals(Object object) {
        if (!(object instanceof PghTanqueAccesorio)) {
            return false;
        }
        PghTanqueAccesorio other = (PghTanqueAccesorio) object;
        if ((this.idTanqueAccesorio == null && other.idTanqueAccesorio != null)
                || (this.idTanqueAccesorio != null && !this.idTanqueAccesorio
                .equals(other.idTanqueAccesorio))) {
            return false;
        }
        return true;
    }

}
