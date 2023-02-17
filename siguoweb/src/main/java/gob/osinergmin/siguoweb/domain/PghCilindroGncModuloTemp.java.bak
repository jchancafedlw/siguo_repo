package gob.osinergmin.siguoweb.domain;

import java.math.BigInteger;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "SIGUO_TT_MODCILINDRO_GNC")
@NamedQueries({
    @NamedQuery(name = "PghCilindroGncModuloTemp.getNuevoItem", query = "SELECT nvl(max(p.idItem), 0) + 1 FROM PghCilindroGncModuloTemp p "),
    @NamedQuery(name = "PghCilindroGncModuloTemp.findByIdModulo", query = "SELECT p FROM PghCilindroGncModuloTemp p WHERE idModulo = :idModulo ")
})
public class PghCilindroGncModuloTemp extends AuditoriaGNC {
    private static final long serialVersionUID = 1L;
    @Id
    @NotNull
    @Column(name = "ID_ITEM", nullable = false)
    private Long idItem;
    
    @Column(name = "ID_MODULO")
    private Long idModulo;

    @Column(name = "ID_UNIDAD_SUPERVISADA")
    private Long idUnidadSupervisada;

    @Column(name = "ID_ACTIVIDAD")
    private Long idActividad;

    @Column(name = "NU_MODULO")
    private BigInteger numero;
    
    @Column(name = "ID_TIPO_CILINDRO")
    private Long idTipocilindro;

    @Column(name = "ES_MODULO")
    private String estado;
    
    @Column(name = "NU_FLAGFINALIZADO")
    private Integer flagFinalizado;
 
    @Column(name = "ID_EVENTO")
    private Long idEvento;

    @Column(name = "FL_ULTIMA_VERSION")
    private String flagUltimaVersion;

    @Column(name = "FL_SINCRONIZADO")
    private String flagSincronizado;
    
	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public Long getIdActividad() {
		return idActividad;
	}

	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}

	public Long getIdTipocilindro() {
		return idTipocilindro;
	}

	public void setIdTipocilindro(Long idTipocilindro) {
		this.idTipocilindro = idTipocilindro;
	}

	public BigInteger getNumero() {
		return numero;
	}

	public void setNumero(BigInteger numero) {
		this.numero = numero;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Integer getFlagFinalizado() {
		return flagFinalizado;
	}

	public void setFlagFinalizado(Integer flagFinalizado) {
		this.flagFinalizado = flagFinalizado;
	}

	public Long getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Long idEvento) {
		this.idEvento = idEvento;
	}

	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}

	public Long getIdModulo() {
		return idModulo;
	}

	public void setIdModulo(Long idModulo) {
		this.idModulo = idModulo;
	}

	public String getFlagUltimaVersion() {
		return flagUltimaVersion;
	}

	public void setFlagUltimaVersion(String flagUltimaVersion) {
		this.flagUltimaVersion = flagUltimaVersion;
	}

	public String getFlagSincronizado() {
		return flagSincronizado;
	}

	public void setFlagSincronizado(String flagSincronizado) {
		this.flagSincronizado = flagSincronizado;
	}

	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idItem != null ? idItem.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof PghCilindroGncModuloTemp)) {
            return false;
        }
        
        PghCilindroGncModuloTemp other = (PghCilindroGncModuloTemp) object;
        if ((this.idItem == null && other.idItem != null) || (this.idItem != null && !this.idItem.equals(other.idItem))) {
            return false;
        }
        return true;
    }

    
}
