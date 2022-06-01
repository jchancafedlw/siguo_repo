/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author kperezm
 */
@Entity
@Table(name = "MDI_PRODUCTO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiProducto.findAll", query = "SELECT m FROM MdiProducto m"),
    @NamedQuery(name = "MdiProducto.findByDedicado", query = "SELECT m FROM MdiProducto m WHERE m.dedicado = :dedicado"),
    @NamedQuery(name = "MdiProducto.findByNombresProductoCompartimiento", query = "SELECT m FROM MdiProducto m WHERE m.nombreCorto LIKE :nombreCorto and m.nombreLargo LIKE :nombreLargo"),
    @NamedQuery(name = "MdiProducto.findByNombreLargo", query = "SELECT m FROM MdiProducto m WHERE upper(m.nombreLargo) LIKE upper(:nombreLargo)"),
    @NamedQuery(name = "MdiProducto.findByNombreCorto", query = "SELECT m FROM MdiProducto m WHERE m.nombreCorto LIKE :nombreCorto"),
    @NamedQuery(name = "MdiProducto.findByCodigo", query = "SELECT m FROM MdiProducto m WHERE m.codigo = :codigo"),
    @NamedQuery(name = "MdiProducto.findByIdProducto", query = "SELECT m FROM MdiProducto m WHERE m.idProducto = :idProducto"),
    @NamedQuery(name = "MdiProducto.findByFechaCreacion", query = "SELECT m FROM MdiProducto m WHERE m.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "MdiProducto.findByFechaActualizacion", query = "SELECT m FROM MdiProducto m WHERE m.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "MdiProducto.findByUsuarioCreacion", query = "SELECT m FROM MdiProducto m WHERE m.usuarioCreacion = :usuarioCreacion"),
    @NamedQuery(name = "MdiProducto.findByUsuarioActualizacion", query = "SELECT m FROM MdiProducto m WHERE m.usuarioActualizacion = :usuarioActualizacion"),
    @NamedQuery(name = "MdiProducto.findByTerminalActualizacion", query = "SELECT m FROM MdiProducto m WHERE m.terminalActualizacion = :terminalActualizacion"),
    @NamedQuery(name = "MdiProducto.findByTerminalCreacion", query = "SELECT m FROM MdiProducto m WHERE m.terminalCreacion = :terminalCreacion"),
    @NamedQuery(name = "MdiProducto.findByNivel", query = "SELECT m FROM MdiProducto m WHERE m.nivel = :nivel"),
    @NamedQuery(name = "MdiProducto.findByEstado", query = "SELECT m FROM MdiProducto m WHERE m.estado = :estado"),
    @NamedQuery(name = "MdiProducto.findByIdentificador", query = "SELECT m FROM MdiProducto m WHERE m.identificador = :identificador "),
    @NamedQuery(name = "MdiProducto.findByEstadoCilindro", query = "SELECT m FROM MdiProducto m WHERE m.codigo=52 and m.estado = :estado"),
    @NamedQuery(name = MdiProducto.GET_PRODUCTOS, query = "SELECT t FROM MdiProducto t WHERE :estado IS NULL OR t.estado IS NULL OR t.estado = '' || :estado"),
    @NamedQuery(name = MdiProducto.GET_ALL_BY_NAME_AND_STATE, query = "SELECT t FROM MdiProducto t " +
    																  "WHERE (:estado IS NULL OR t.estado IS NULL OR t.estado = '' || :estado) " +
    																  "AND " +
																	  "( " +
																	  "(:nombreProducto IS NULL OR UPPER(CONVERT(t.nombreLargo, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreProducto, 'US7ASCII')) || '%') " +
																	  "OR (:nombreProducto IS NULL OR UPPER(CONVERT(t.nombreCorto, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreProducto, 'US7ASCII')) || '%') " +
																	  ") " 
    															      ),
    @NamedQuery(name = MdiProducto.GET_ACTIVE_BY_UNIDAD_SUPERVISADA, query = "SELECT t FROM MdiProducto t " +
																			 "WHERE t.idProducto.idProducto IN " +
																			 "( " +
																			 "	SELECT pc.idProducto " +
																			 "	FROM PghProductoXCompartimiento pc " +
																			 "	WHERE pc.idCompartimiento.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
																			 "	AND pc.idCompartimiento.idAlmacenamiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																			 "	AND pc.idCompartimiento.idAlmacenamiento.idTipoEstado.idMaestroColumna IN (" + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO + ", " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL + ") " +
																			 "	AND pc.idCompartimiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																			 "	AND pc.idCompartimiento.idTipoEstado.idMaestroColumna = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																			 "	AND pc.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																			 "	AND pc.idTipoEstado = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																			 ") " +
																			 "ORDER BY t.nombreLargo "
																			 ),
    @NamedQuery(name = MdiProducto.GET_ACTIVE_BY_UNIDAD_SUPERVISADA_TANQUE, query = "SELECT t FROM MdiProducto t " +
			 "WHERE t.nombreCorto LIKE :nombreCorto and t.nombreLargo LIKE :nombreLargo and t.idProducto.idProducto IN " +
			 "( " +
			 "	SELECT pc.idProducto " +
			 "	FROM PghProductoXCompartimiento pc " +
			 "	WHERE pc.idCompartimiento.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
			 "	AND pc.idCompartimiento.idAlmacenamiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
			 "	AND pc.idCompartimiento.idAlmacenamiento.idTipoEstado.idMaestroColumna IN (" + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO + ", " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL + ") " +
			 "	AND pc.idCompartimiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
			 "	AND pc.idCompartimiento.idTipoEstado.idMaestroColumna = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
			 "	AND pc.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
			 "	AND pc.idTipoEstado = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
			 ") " +
			 "ORDER BY t.nombreLargo "
			 ),    
	@NamedQuery(name = MdiProducto.GET_ALL_BY_UNIDAD_SUPERVISADA, query = "SELECT t FROM MdiProducto t " +
																	      "WHERE t.idProducto.idProducto IN " +
																	      "( " +
																	      " SELECT pc.idProducto " +
																	      " FROM PghProductoXCompartimiento pc " +
																	      " WHERE pc.idCompartimiento.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
																	      ") " +
																	      "ORDER BY t.nombreLargo "
																	   	  ),
	@NamedQuery(name = MdiProducto.GET_ACTIVE_BY_NAME_AND_UNIDAD_SUPERVISADA, query = "SELECT t FROM MdiProducto t " +
																					  "WHERE t.idProducto.idProducto IN " +
																					  "( " +
																					  "	SELECT pc.idProducto " +
																					  "	FROM PghProductoXCompartimiento pc " +
																					  "	WHERE pc.idCompartimiento.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
																					  "AND " +
																					  "( " +
																					  "(:nombreProducto IS NULL OR UPPER(CONVERT(t.nombreLargo, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreProducto, 'US7ASCII')) || '%') " +
																					  "OR (:nombreProducto IS NULL OR UPPER(CONVERT(t.nombreCorto, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreProducto, 'US7ASCII')) || '%') " +
																					  ") " +
																					  "	AND pc.idCompartimiento.idAlmacenamiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																					  "	AND pc.idCompartimiento.idAlmacenamiento.idTipoEstado.idMaestroColumna IN (" + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO + ", " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL + ") " +
																					  "	AND pc.idCompartimiento.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																					  "	AND pc.idCompartimiento.idTipoEstado.idMaestroColumna = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																					  "	AND pc.estado = '" + Constantes.CONSTANTE_ESTADO_ACTIVO + "' " +
																					  "	AND pc.idTipoEstado = " + Constantes.CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO + " " +
																					  ") " +
																					  "ORDER BY t.nombreLargo "
																					  ),
	@NamedQuery(name = MdiProducto.GET_ALL_BY_NAME_AND_UNIDAD_SUPERVISADA, query = "SELECT t FROM MdiProducto t " +
																			       "WHERE t.idProducto.idProducto IN " +
																			       "( " +
																			       " SELECT pc.idProducto " +
																			       " FROM PghProductoXCompartimiento pc " +
																			       " WHERE pc.idCompartimiento.idAlmacenamiento.idUnidadSupervisada = :idUnidadSupervisada " +
																			       ") " +
																			       "AND " +
																				   "( " +
																				   "(:nombreProducto IS NULL OR UPPER(CONVERT(t.nombreLargo, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreProducto, 'US7ASCII')) || '%') " +
																				   "OR (:nombreProducto IS NULL OR UPPER(CONVERT(t.nombreCorto, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreProducto, 'US7ASCII')) || '%') " +
																				   ") " +
																			       "ORDER BY t.nombreLargo "
																			   	   )
})
public class MdiProducto extends Auditoria {
	
    private static final long serialVersionUID = 1L;
    
    public static final String GET_PRODUCTOS = "MdiProducto.getProductos";
    public static final String GET_ALL_BY_NAME_AND_STATE = "MdiProducto.getAllByNameAndState";
    public static final String GET_ACTIVE_BY_UNIDAD_SUPERVISADA = "MdiProducto.getActiveByUnidadSupervisada";
    public static final String GET_ALL_BY_UNIDAD_SUPERVISADA = "MdiProducto.getAllByUnidadSupervisada";
    public static final String GET_ACTIVE_BY_NAME_AND_UNIDAD_SUPERVISADA = "MdiProducto.getActiveByNameAndUnidadSupervisada";
    public static final String GET_ALL_BY_NAME_AND_UNIDAD_SUPERVISADA = "MdiProducto.getAllByNameAndUnidadSupervisada";
    public static final String GET_ACTIVE_BY_UNIDAD_SUPERVISADA_TANQUE = "MdiProducto.getActiveByUnidadSupervisadaTanque";
    
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_PRODUCTO")
    @SequenceGenerator(name = "SEQ_GENERATOR", sequenceName = "MDI_PRODUCTO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GENERATOR")
    private Long idProducto;
    @Column(name = "DEDICADO")
    private String dedicado;
    @Basic(optional = false)
    @Column(name = "NOMBRE_LARGO")
    private String nombreLargo;
    @Basic(optional = false)
    @Column(name = "NOMBRE_CORTO")
    private String nombreCorto;
    @Basic(optional = false)
    @Column(name = "CODIGO")
    private String codigo;
    @Basic(optional = false)
    @Column(name = "NIVEL")
    private int nivel;
    @Column(name = "CO_COLOR", nullable = true, length = 7)
    private String codigoColor;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "mdiProducto", fetch = FetchType.LAZY)
    private List<MdiProductoNivel> mdiProductoNivelList;
    
    /*@OneToMany(mappedBy = "idProductoPadre", fetch = FetchType.LAZY)   
    private List<MdiProducto> mdiProductoList;
    @JoinColumn(name = "ID_PRODUCTO_PADRE", referencedColumnName = "ID_PRODUCTO")
    @ManyToOne(fetch = FetchType.LAZY)
    
    private MdiProducto idProductoPadre;
    @OneToMany(mappedBy = "idProducto", fetch = FetchType.LAZY)    

    private List<PghDetalleIsla> pghDetalleIslaList;
    @OneToMany(mappedBy = "idProducto", fetch = FetchType.LAZY)
    private List<PghProductoXLocalDetalle> pghProductoXLocalDetalleList;
  
    @OneToMany(mappedBy = "idProducto", fetch = FetchType.LAZY)
    private List<PghAlmacenamientoProducto> pghAlmacenamientoProductoList;
    */
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProducto", fetch = FetchType.LAZY)
    private List<PghProductoXCompartimiento> pghProductoXCompartimientoList;
    
    @OneToMany(mappedBy = "idProducto", fetch = FetchType.LAZY)
    private List<PghBalon> pghBalonList;
    
    @Basic(optional = false)
    @Column(name = "IDENTIFICADOR")
    private String identificador;

	public MdiProducto() {
    }

    public MdiProducto(Long idProducto) {
        this.idProducto = idProducto;
    }
    public MdiProducto(Long idProducto,String nombreLargo) {
        this.idProducto = idProducto;
        this.nombreLargo = nombreLargo;
    }

    
    public MdiProducto(Long idProducto, String nombreLargo, String nombreCorto, String codigo, int nivel, String estado) {
        this.idProducto = idProducto;
        this.nombreLargo = nombreLargo;
        this.nombreCorto = nombreCorto;
        this.codigo = codigo;
        this.nivel = nivel;
        this.estado = estado;
    }
    
    public GenericBeanDTO getGenericBeanDTO(){
    	GenericBeanDTO genericBeanDTO = new GenericBeanDTO();
    	genericBeanDTO.setValue(idProducto.toString());
    	genericBeanDTO.setValueCode(codigoColor);
    	genericBeanDTO.setLabel(nombreLargo);
    	return genericBeanDTO;
    }

    public String getDedicado() {
        return dedicado;
    }

    public void setDedicado(String dedicado) {
        this.dedicado = dedicado;
    }

    public String getNombreLargo() {
        return nombreLargo;
    }

    public void setNombreLargo(String nombreLargo) {
        this.nombreLargo = nombreLargo;
    }

    public String getNombreCorto() {
        return nombreCorto;
    }

    public void setNombreCorto(String nombreCorto) {
        this.nombreCorto = nombreCorto;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public String getCodigoColor() {
		return codigoColor;
	}

	public void setCodigoColor(String codigoColor) {
		this.codigoColor = codigoColor;
	}

	public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @XmlTransient
    public List<MdiProductoNivel> getMdiProductoNivelList() {
        return mdiProductoNivelList;
    }

    public void setMdiProductoNivelList(List<MdiProductoNivel> mdiProductoNivelList) {
        this.mdiProductoNivelList = mdiProductoNivelList;
    }
/*
    @XmlTransient
    public List<MdiProducto> getMdiProductoList() {
        return mdiProductoList;
    }

    public void setMdiProductoList(List<MdiProducto> mdiProductoList) {
        this.mdiProductoList = mdiProductoList;
    }

    public MdiProducto getIdProductoPadre() {
        return idProductoPadre;
    }

    public void setIdProductoPadre(MdiProducto idProductoPadre) {
        this.idProductoPadre = idProductoPadre;
    }

    @XmlTransient
    public List<PghDetalleIsla> getPghDetalleIslaList() {
        return pghDetalleIslaList;
    }

    public void setPghDetalleIslaList(List<PghDetalleIsla> pghDetalleIslaList) {
        this.pghDetalleIslaList = pghDetalleIslaList;
    }

    @XmlTransient
    public List<PghProductoXLocalDetalle> getPghProductoXLocalDetalleList() {
        return pghProductoXLocalDetalleList;
    }

    public void setPghProductoXLocalDetalleList(List<PghProductoXLocalDetalle> pghProductoXLocalDetalleList) {
        this.pghProductoXLocalDetalleList = pghProductoXLocalDetalleList;
    }

    

    @XmlTransient
    public List<PghAlmacenamientoProducto> getPghAlmacenamientoProductoList() {
        return pghAlmacenamientoProductoList;
    }

    public void setPghAlmacenamientoProductoList(List<PghAlmacenamientoProducto> pghAlmacenamientoProductoList) {
        this.pghAlmacenamientoProductoList = pghAlmacenamientoProductoList;
    }
*/
    @XmlTransient
    public List<PghBalon> getPghBalonList() {
        return pghBalonList;
    }

    public void setPghBalonList(List<PghBalon> pghBalonList) {
        this.pghBalonList = pghBalonList;
    }
    
    public List<PghProductoXCompartimiento> getPghProductoXCompartimientoList() {
		return pghProductoXCompartimientoList;
	}

	public void setPghProductoXCompartimientoList(
			List<PghProductoXCompartimiento> pghProductoXCompartimientoList) {
		this.pghProductoXCompartimientoList = pghProductoXCompartimientoList;
	}
    
    public String getIdentificador() {
		return identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProducto != null ? idProducto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiProducto)) {
            return false;
        }
        MdiProducto other = (MdiProducto) object;
        if ((this.idProducto == null && other.idProducto != null) || (this.idProducto != null && !this.idProducto.equals(other.idProducto))) {
            return false;
        }
        return true;
    }

    public boolean equalsDos(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiProducto)) {
            return false;
        }
        MdiProducto other = (MdiProducto) object;
        if ((this.idProducto == null && other.idProducto != null) || (this.idProducto != null && !this.idProducto.equals(other.idProducto))) {
            return false;
        }
        return true;
    }
    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.MdiProducto[ idProducto=" + idProducto + " ]";
    }
    
}
