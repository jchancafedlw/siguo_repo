package gob.osinergmin.siguoweb.domain;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.util.Constantes;


@Entity
@Table(name = "PGH_COMPARTIMIENTO_TEMP")
@NamedQueries({
	@NamedQuery(name = "PghCompartimientoTemp.getNuevoItem", query = "SELECT nvl(max(p.idItem), 0) + 1 FROM PghCompartimientoTemp p "),
	@NamedQuery(name = "PghCompartimientoTemp.findUltimoByIdCompartimiento", query = "select p from PghCompartimientoTemp p where p.idCompartimiento = :idCompartimiento and p.flagUltimaVersion = :flagUltimaVersion"),
	@NamedQuery(name = PghCompartimientoTemp.FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO, query = "SELECT p FROM PghCompartimientoTemp p " +
			" where " +
			" p.idAlmacenamientoItem=:idAlmacenamientoItem " +
			" and p.estado=:estado" +
			" order by p.numero"),
	@NamedQuery(name = "PghCompartimientoTemp.findByIdItem", query = "select p from PghCompartimientoTemp p where p.idItem = :idItem"),

})
public class PghCompartimientoTemp extends Auditoria {
	public static final String FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO = "PghCompartimientoTemp.findByUnidadSupervisadaEstado";

	private static final long serialVersionUID = 1L;
	
	@Id
    @Column(name = "ID_ITEM",nullable=false)
    private Long idItem;
    
    @Column(name = "ID_COMPARTIMIENTO", nullable = false)
    private Long idCompartimiento;

    @Column(name = "NUMERO", nullable = false)
    private BigInteger numero;

    @Column(name = "EXCLUSIVO", length = 1)
    private String exclusivo;
    
    @Column(name = "SISTEMA_REC_VAPORES", length = 1)
    private String sistemaRecVapores;             

    @Column(name = "CAPACIDAD", nullable = false)
    private BigDecimal capacidad;

    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;

    @Column(name = "POSICION", nullable = false)
    private Long posicion;
    
    @JoinColumn(name = "ID_ALMACENAMIENTO", referencedColumnName = "ID_ALMACENAMIENTO", nullable = false)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PghAlmacenamiento idAlmacenamiento;
    
    @Column(name = "ID_ALMACENAMIENTO_ITEM", nullable = false)
    private Long idAlmacenamientoItem;

    @JoinColumn(name = "ID_UNID_MEDI_COMPARTIMIENTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadMedida idUnidMediCompartimiento;

    @JoinColumn(name = "ID_TIPO_ESTADO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoEstado;

    @Column(name = "FECHA_PROXIMA_PRUEBA", nullable = true)
    @Temporal(TemporalType.DATE)
	private Date fechaProxPruebHermeticidad;
    
    @Column(name = "ID_COMPART_SIFON_HACIA", nullable = true)
    private Long idCompartimientoSifonHacia;
    
    @Column(name = "ID_EVENTO")
    private Long idEvento;
    
    @Column(name = "FLAGFINALIZADO")
    private String flagFinalizado;
    
    @Column(name = "FL_ULTIMA_VERSION")
    private String flagUltimaVersion;
    
    @Column(name = "FL_SINCRONIZADO")
    private String flagSincronizado;  
       

    public MdiUnidadMedida getIdUnidMediCompartimiento() {
		return idUnidMediCompartimiento;
	}
	public void setIdUnidMediCompartimiento(MdiUnidadMedida idUnidMediCompartimiento) {
		this.idUnidMediCompartimiento = idUnidMediCompartimiento;
	}

    public String getSistemaRecVapores() {
		return sistemaRecVapores;
	}

	public void setSistemaRecVapores(String sistemaRecVapores) {
		this.sistemaRecVapores = sistemaRecVapores;
	}

    public Long getIdCompartimiento() {
        return idCompartimiento;
    }

    public void setIdCompartimiento(Long idCompartimiento) {
        this.idCompartimiento = idCompartimiento;
    }

    public BigInteger getNumero() {
        return numero;
    }

    public void setNumero(BigInteger numero) {
        this.numero = numero;
    }

    public String getExclusivo() {
        return exclusivo;
    }

    public void setExclusivo(String exclusivo) {
        this.exclusivo = exclusivo;
    }

    public BigDecimal getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(BigDecimal capacidad) {
        this.capacidad = capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getPosicion() {
        return posicion;
    }

    public void setPosicion(Long posicion) {
        this.posicion = posicion;
    }

    public PghAlmacenamiento getIdAlmacenamiento() {
        return idAlmacenamiento;
    }

    public void setIdAlmacenamiento(PghAlmacenamiento idAlmacenamiento) {
        this.idAlmacenamiento = idAlmacenamiento;
    }

    public MdiMaestroColumna getIdTipoEstado() {
        return idTipoEstado;
    }

    public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
        this.idTipoEstado = idTipoEstado;
    }

    public Date getFechaProxPruebHermeticidad() {
		return fechaProxPruebHermeticidad;
	}
    
	public void setFechaProxPruebHermeticidad(Date fechaProxPruebHermeticidad) {
		this.fechaProxPruebHermeticidad = fechaProxPruebHermeticidad;
	}
	
    public Long getIdCompartimientoSifonHacia() {
		return idCompartimientoSifonHacia;
	}
    
	public void setIdCompartimientoSifonHacia(Long idCompartimientoSifonHacia) {
		this.idCompartimientoSifonHacia = idCompartimientoSifonHacia;
	}
	
	public Long getIdAlmacenamientoItem() {
		return idAlmacenamientoItem;
	}
	public void setIdAlmacenamientoItem(Long idAlmacenamientoItem) {
		this.idAlmacenamientoItem = idAlmacenamientoItem;
	}
	public Long getIdItem() {
		return idItem;
	}
	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}
	public Long getIdEvento() {
		return idEvento;
	}
	public void setIdEvento(Long idEvento) {
		this.idEvento = idEvento;
	}
	public String getFlagFinalizado() {
		return flagFinalizado;
	}
	public void setFlagFinalizado(String flagFinalizado) {
		this.flagFinalizado = flagFinalizado;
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
    
    public GenericBeanDTO getGenericBeanDTO(){
    	GenericBeanDTO genericBeanDTO = new GenericBeanDTO();
    	genericBeanDTO.setValue(idCompartimiento.toString());
    	String numeroTanque = idAlmacenamiento.getNumero()!=null?idAlmacenamiento.getNumero().toString():" ";
    	String numeroCompartimiento = numero!=null?numero.toString():" ";
    	String nombreCompartimiento = "Tanque Nro. " +  numeroTanque + " Compartimiento Nro. " + numeroCompartimiento + " (" + capacidad.toString() + " " + idUnidMediCompartimiento.getAbreviatura() + ")";
    	genericBeanDTO.setLabel(nombreCompartimiento.toUpperCase());
    	return genericBeanDTO;
    }
    
    
	@Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghCompartimientoTemp)) {
            return false;
        }
        PghCompartimientoTemp other = (PghCompartimientoTemp) object;
        if ((this.idItem == null && other.idItem != null) || (this.idItem != null && !this.idItem.equals(other.idItem))) {
            return false;
        }
        return true;
    }

}
