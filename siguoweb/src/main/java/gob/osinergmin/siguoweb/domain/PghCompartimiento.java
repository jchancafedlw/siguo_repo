/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import javax.persistence.Basic;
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
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author lchancayauri
 */
@Entity
@Table(name = "PGH_COMPARTIMIENTO")
@NamedQueries({
    @NamedQuery(name = "PghCompartimiento.findAll", query = "SELECT p FROM PghCompartimiento p"),
    @NamedQuery(name = "PghCompartimiento.findByUnidad", query = "SELECT p FROM PghCompartimiento p " +
    																		  " where " +
    																		  " p.idAlmacenamiento.idAlmacenamiento=:idAlmacenamiento and " +
    																		  " p.estado=:estado " +
    																		  " order by p.fechaCreacion "),
    @NamedQuery(name = PghCompartimiento.GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO, query = "SELECT t FROM PghCompartimiento t " +
																						    "LEFT JOIN t.pghProductoXCompartimientoList p " +
																						    "WHERE t.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
																						    "AND p.idProducto.idProducto = :idProducto " +
																						    "AND t.idAlmacenamiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																						    "AND t.idAlmacenamiento.idTipoEstado.idMaestroColumna IN (" + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO + ", " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL + ") " +
																						    "AND t.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																						    "AND t.idTipoEstado.idMaestroColumna = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																						    "AND p.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																						    "AND p.idTipoEstado = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																						    "ORDER BY t.idAlmacenamiento.numero, t.numero "
																							),
	@NamedQuery(name = PghCompartimiento.GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO, query = "SELECT t FROM PghCompartimiento t " +
																								    "LEFT JOIN t.pghProductoXCompartimientoList p " +
																								    "WHERE t.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
																								    "AND p.idProducto.idProducto = :idProducto " +
																								    "AND t.idCompartimiento <> :idCompartimiento " +
																								    "AND t.idAlmacenamiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																								    "AND t.idAlmacenamiento.idTipoEstado.idMaestroColumna IN (" + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO + ", " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL + ") " +
																								    "AND t.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																								    "AND t.idTipoEstado.idMaestroColumna = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																								    "AND p.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																								    "AND p.idTipoEstado = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																								    "ORDER BY t.idAlmacenamiento.numero, t.numero "
																									),
	@NamedQuery(name = PghCompartimiento.GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO_MANGUERA, query = "SELECT t FROM PghCompartimiento t " +
																										    "LEFT JOIN t.pghProductoXCompartimientoList p " +
																										    "WHERE t.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
																										    "AND p.idProducto.idProducto = :idProducto " +
																										    "AND t.idCompartimientoSifonHacia is null " +
																										    "AND t.idAlmacenamiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																										    "AND t.idAlmacenamiento.idTipoEstado.idMaestroColumna IN (" + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO + ", " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL + ") " +
																										    "AND t.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																										    "AND t.idTipoEstado.idMaestroColumna = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																										    "AND p.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																										    "AND p.idTipoEstado = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																										    "ORDER BY t.idAlmacenamiento.numero, t.numero "
																											),
    @NamedQuery(name = PghCompartimiento.GET_ALL_BY_UNIDAD_SUPERVISADA_PRODUCTO, query = "SELECT t FROM PghCompartimiento t " +
																					     "LEFT JOIN t.pghProductoXCompartimientoList p " +
																					     "WHERE t.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
																					     "AND p.idProducto.idProducto = :idProducto " +
																					     "ORDER BY t.idAlmacenamiento.numero, t.numero "
																					 	 ),
	@NamedQuery(name = PghCompartimiento.GET_ALL_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO, query = "SELECT t FROM PghCompartimiento t " +
																							     "LEFT JOIN t.pghProductoXCompartimientoList p " +
																							     "WHERE t.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
																							     "AND p.idProducto.idProducto = :idProducto " +
																							     "AND t.idCompartimiento <> :idCompartimiento " +
																							     "ORDER BY t.idAlmacenamiento.numero, t.numero "
																							 	 ),
	@NamedQuery(name = PghCompartimiento.FIND_UNIDAD_SUPERVISADA_AND_PRODUCTO, query = "SELECT new gob.osinergmin.siguoweb.dto.ProductoUnidadSupervisadaDTO " +
																					   "( " +
																					   "a.idUnidadSupervisada, t.idProducto.idProducto " +
																					   ") " +
																					   "FROM PghProductoXCompartimiento t " +
																					   "LEFT JOIN t.idCompartimiento.idAlmacenamiento a " +
																					   "WHERE (:idUnidadSupervisada IS NULL OR a.idUnidadSupervisada = '' || :idUnidadSupervisada) " +																				    		
																					   "AND (:idProducto IS NULL OR t.idProducto.idProducto = '' || :idProducto) " +
																			       	   "AND t.idCompartimiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																			       	   "AND t.idCompartimiento.idAlmacenamiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																			       	   "AND t.idCompartimiento.idAlmacenamiento.idTipoEstado.idMaestroColumna IN (" + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO + ", " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL + ") " +
																			       	   "AND t.idCompartimiento.idTipoEstado.idMaestroColumna = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																			       	   "AND t.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																			       	   "AND t.idTipoEstado = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																			       	   "GROUP BY (a.idUnidadSupervisada, t.idProducto.idProducto) "
																					   ),
	@NamedQuery(name = PghCompartimiento.FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO, query = "SELECT p FROM PghCompartimiento p " +
					    																" where " +
					    																" p.idAlmacenamiento.idAlmacenamiento=:idAlmacenamiento " +
					    																" and p.estado=:estado " +
					    																" order by p.numero")
    })
public class PghCompartimiento extends Auditoria {
    /**
	 * 
	 */
	public static final String FIND_BY_UNIDAD_SUPERVISADA_AND_ESTADO = "PghCompartimiento.findByUnidadSupervisadaEstado";
	public static final String GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO = "PghCompartimiento.getActiveByUnidadSupervisadaProducto";
    public static final String GET_ALL_BY_UNIDAD_SUPERVISADA_PRODUCTO = "PghCompartimiento.getAllByUnidadSupervisadaProducto";
    public static final String FIND_UNIDAD_SUPERVISADA_AND_PRODUCTO = "PghCompartimiento.finUnidadSupervisadaAndProducto";
    public static final String GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO = "PghCompartimiento.getActiveByUnidadSupervisadaProductoCompartimientoSifon";
    public static final String GET_ALL_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO = "PghCompartimiento.getAllByUnidadSupervisadaProductoCompartimiento";
    public static final String GET_ACTIVE_BY_UNIDAD_SUPERVISADA_PRODUCTO_COMPARTIMIENTO_MANGUERA = "PghCompartimiento.getActiveByUnidadSupervisadaProductoCompartimientoManguera";
    
    
	private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_COMPARTIMIENTO", nullable = false)
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "PGH_COMPARTIMIENTO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idCompartimiento;
    @Basic(optional = false)
    @Column(name = "NUMERO", nullable = false)
    private BigInteger numero;
    @Basic(optional = false)
    @Column(name = "EXCLUSIVO", length = 1)
    private String exclusivo;
    @Column(name = "SISTEMA_REC_VAPORES", length = 1)
    private String sistemaRecVapores;             
	@Basic(optional = false)
    @Column(name = "CAPACIDAD", nullable = false)
    private BigDecimal capacidad;
    @Basic(optional = false)
    @Column(name = "ESTADO", nullable = false, length = 2)
    private String estado;
    @Basic(optional = false)
    @Column(name = "POSICION", nullable = false)
    private Long posicion;
    @JoinColumn(name = "ID_ALMACENAMIENTO", referencedColumnName = "ID_ALMACENAMIENTO", nullable = false)
    //@ManyToOne(optional = false)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PghAlmacenamiento idAlmacenamiento;
    //@OneToMany(cascade = CascadeType.ALL, mappedBy = "pghCompartimiento")
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idCompartimiento" , fetch = FetchType.LAZY)
    private List<PghProductoXCompartimiento> pghProductoXCompartimientoList;
    /* OSINE_SFS-598 - RSIS 26 - Inicio */
    @JoinColumn(name = "ID_UNID_MEDI_COMPARTIMIENTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiUnidadMedida idUnidMediCompartimiento;
    // REQF-002 - BITMINDS - Inicio
    @JoinColumn(name = "ID_TIPO_ESTADO")
    @ManyToOne(fetch = FetchType.LAZY)
    private MdiMaestroColumna idTipoEstado;
    // REQF-002 - BITMINDS - Fin
    @Column(name = "FECHA_PROXIMA_PRUEBA", nullable = true)
    @Temporal(TemporalType.DATE)
	private Date fechaProxPruebHermeticidad;
    
    @Column(name = "ID_COMPART_SIFON_HACIA", nullable = true)
    private Long idCompartimientoSifonHacia;
    
    public MdiUnidadMedida getIdUnidMediCompartimiento() {
		return idUnidMediCompartimiento;
	}
	public void setIdUnidMediCompartimiento(MdiUnidadMedida idUnidMediCompartimiento) {
		this.idUnidMediCompartimiento = idUnidMediCompartimiento;
	}
	/* OSINE_SFS-598 - RSIS 26 - Fin */
    public PghCompartimiento() {
    }

    public PghCompartimiento(Long idCompartimiento) {
        this.idCompartimiento = idCompartimiento;
    }

    public PghCompartimiento(Long idCompartimiento, BigInteger numero, String exclusivo, BigDecimal capacidad, Date fechaCreacion, Date fechaActualizacion, String usuarioCreacion, String usuarioActualizacion, String estado, String terminalCreacion, String terminalActualizacion, Long posicion) {
        this.idCompartimiento = idCompartimiento;
        this.numero = numero;
        this.exclusivo = exclusivo;
        this.capacidad = capacidad;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.usuarioCreacion = usuarioCreacion;
        this.usuarioActualizacion = usuarioActualizacion;
        this.estado = estado;
        this.terminalCreacion = terminalCreacion;
        this.terminalActualizacion = terminalActualizacion;
        this.posicion = posicion;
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

    public List<PghProductoXCompartimiento> getPghProductoXCompartimientoList() {
        return pghProductoXCompartimientoList;
    }

    public void setPghProductoXCompartimientoList(List<PghProductoXCompartimiento> pghProductoXCompartimientoList) {
        this.pghProductoXCompartimientoList = pghProductoXCompartimientoList;
    }

    // REQF-002 - BITMINDS - Inicio
    public MdiMaestroColumna getIdTipoEstado() {
        return idTipoEstado;
    }

    public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
        this.idTipoEstado = idTipoEstado;
    }
    // REQF-002 - BITMINDS - Fin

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
	
	@Override
    public int hashCode() {
        int hash = 0;
        hash += (idCompartimiento != null ? idCompartimiento.hashCode() : 0);
        return hash;
    }
    
	@Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PghCompartimiento)) {
            return false;
        }
        PghCompartimiento other = (PghCompartimiento) object;
        if ((this.idCompartimiento == null && other.idCompartimiento != null) || (this.idCompartimiento != null && !this.idCompartimiento.equals(other.idCompartimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergming.siguoweb.domain.PghCompartimiento[ idCompartimiento=" + idCompartimiento + " ]";
    }
    
}
