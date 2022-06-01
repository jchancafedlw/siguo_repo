/**
* Resumen		
* Objeto			: MdiMaestroColumna.java
* Descripción		: Clase del modelo de dominio Mdi_Maestro_Columna.
* Fecha de Creación	: 25/07/2016.
* PR de Creación	: OSINE_SFS-480-RSIS18.
* Autor				: Hernán Torres Sáenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
*
*/ 

package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "MDI_MAESTRO_COLUMNA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdiMaestroColumna.findAll", query = "SELECT m FROM MdiMaestroColumna m"),
    /* OSINE_SFS-598 - RSIS 21 - Inicio */
    @NamedQuery(name = "MdiMaestroColumna.findByAllDominioAplicacion", query = "SELECT m FROM MdiMaestroColumna m where m.aplicacion=:aplicacion and m.dominio=:dominio "),
    /* OSINE_SFS-598 - RSIS 21 - Fin */
    @NamedQuery(name = "MdiMaestroColumna.findByDominioAplicacion", query = "SELECT m FROM MdiMaestroColumna m where m.aplicacion=:aplicacion and m.dominio=:dominio and m.estado='1' "),
    @NamedQuery(name = "MdiMaestroColumna.findByDominioAplicacionIdOrder", query = "SELECT m FROM MdiMaestroColumna m where m.aplicacion=:aplicacion and m.dominio=:dominio and m.estado='1' order by m.idMaestroColumna"),
    @NamedQuery(name = "MdiMaestroColumna.findByDominioAplicacionActivity", query = "SELECT m FROM MdiMaestroColumna m where m.aplicacion=:aplicacion and m.dominio=:dominio and m.estado='1' and codigo='TCCGNV-01' "),
    @NamedQuery(name = "MdiMaestroColumna.findByIdMaestroColumna", query = "SELECT m FROM MdiMaestroColumna m where m.idMaestroColumna=:idMaestroColumna "),
    @NamedQuery(name = "MdiMaestroColumna.findByDominioAplicacionCodigo", query = "SELECT mc FROM MdiMaestroColumna mc " +
            "WHERE mc.dominio = :dominio " +
            "and mc.aplicacion = :aplicacion " +
            "and mc.codigo= :codigo " +
            "and mc.estado='1' order by mc.descripcion "),
    @NamedQuery(name = "MdiMaestroColumna.findByDominioAplicacionDescripcion", query = "SELECT mc FROM MdiMaestroColumna mc " +
                    "WHERE mc.dominio = :dominio " +
                    "and mc.aplicacion = :aplicacion " +
                    "and mc.descripcion= :descripcion " +
                    "and mc.estado='1' order by mc.descripcion "),
    @NamedQuery(name = MdiMaestroColumna.GET_DATOS_GENERICOS, query = "SELECT t FROM MdiMaestroColumna t " +
    																  "WHERE t.dominio = :dominio " +
    																  "AND t.aplicacion = :aplicacion " +
    																  "AND (:estado IS NULL OR t.estado IS NULL OR t.estado = '' || :estado) "
    																  ),
    @NamedQuery(name = MdiMaestroColumna.GET_BY_CODIGO, query = "SELECT t FROM MdiMaestroColumna t " +
    															"WHERE t.dominio = :dominio " +
    															"AND t.codigo = :codigo " +
    															"AND t.aplicacion = :aplicacion " +
    															"AND (:estado IS NULL OR t.estado IS NULL OR t.estado = '' || :estado) "
    															)
})
public class MdiMaestroColumna extends Auditoria {
	
	private static final long serialVersionUID = 1L;
	
	public static final String GET_DATOS_GENERICOS = "MdiMaestroColumna.getDatosGenericos";
	public static final String GET_BY_CODIGO = "MdiMaestroColumna.getByCodigo";
	
	@Size(max = 200)
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Size(max = 5)
    @Column(name = "CODIGO")
    private String codigo;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_MAESTRO_COLUMNA")
    private Long idMaestroColumna;
    @Size(max = 20)
    @Column(name = "DOMINIO")
    private String dominio;  
	@Size(max = 25)
    @Column(name = "APLICACION")
    private String aplicacion;
    @Column(name = "ESTADO")
    private String estado;

    public MdiMaestroColumna() {
    }   

    public MdiMaestroColumna(String descripcion, String codigo,
			Long idMaestroColumna, String dominio) {
		super();
		this.descripcion = descripcion;
		this.codigo = codigo;
		this.idMaestroColumna = idMaestroColumna;
		this.dominio = dominio;
	}
    
    public MdiMaestroColumna(Long idMaestroColumna,String descripcion, String codigo) {
        this.idMaestroColumna = idMaestroColumna;
        this.descripcion = descripcion;
        this.codigo = codigo;
    }

	public MdiMaestroColumna(Long idMaestroColumna) {
        this.idMaestroColumna = idMaestroColumna;
    }

    public MdiMaestroColumna(Long idMaestroColumna,String descripcion) {
        this.idMaestroColumna = idMaestroColumna;
        this.descripcion = descripcion;
    }
    
    public MaestroColumnaDTO getMaestroColumnaDTO(){
    	MaestroColumnaDTO maestroColumnaDTO = new MaestroColumnaDTO();
    	maestroColumnaDTO.setIdMaestroColumna(idMaestroColumna);
    	maestroColumnaDTO.setCodigo(codigo);
    	maestroColumnaDTO.setDominio(dominio);
    	maestroColumnaDTO.setAplicacion(aplicacion);
    	maestroColumnaDTO.setDescripcion(descripcion);
    	maestroColumnaDTO.setEstado(estado);
    	return maestroColumnaDTO;
    }
    
    public GenericBeanDTO getGenericBeanDTO(){
    	GenericBeanDTO genericBeanDTO = new GenericBeanDTO();
    	genericBeanDTO.setValue(idMaestroColumna.toString());
    	genericBeanDTO.setValueCode(codigo);
    	genericBeanDTO.setLabel(descripcion);
    	return genericBeanDTO;
    }
    
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getIdMaestroColumna() {
        return idMaestroColumna;
    }

    public void setIdMaestroColumna(Long idMaestroColumna) {
        this.idMaestroColumna = idMaestroColumna;
    }

    public String getDominio() {
        return dominio;
    }

    public void setDominio(String dominio) {
        this.dominio = dominio;
    }

    public String getAplicacion() {
        return aplicacion;
    }

    public void setAplicacion(String aplicacion) {
        this.aplicacion = aplicacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMaestroColumna != null ? idMaestroColumna.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiMaestroColumna)) {
            return false;
        }
        MdiMaestroColumna other = (MdiMaestroColumna) object;
        if ((this.idMaestroColumna == null && other.idMaestroColumna != null) || (this.idMaestroColumna != null && !this.idMaestroColumna.equals(other.idMaestroColumna))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.MdiMaestroColumna[ idMaestroColumna=" + idMaestroColumna + " ]";
    }
}
