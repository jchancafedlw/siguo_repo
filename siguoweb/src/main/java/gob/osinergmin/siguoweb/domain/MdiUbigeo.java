/**
* Resumen.
* Objeto            : MdiUbigeo.java.
* Descripción       : Domain con los atributos del Ubigeo.
* Fecha de Creación : 13/08/2016    
* PR de Creación    : OSINE_SFS-598 - RSIS 07               
* Autor             : mdiosesf.
* --------------------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha         Nombre          			Descripción
* --------------------------------------------------------------------------------------------------------------
*                                                        
*/

package gob.osinergmin.siguoweb.domain;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "MDI_UBIGEO")
@XmlRootElement
@NamedQueries({
	@NamedQuery(name = "MdiUbigeo.findByIdUbigeoPK", query = "SELECT u " +
            "FROM MdiUbigeo u " +
            "WHERE " +
            " u.mdiUbigeoPK.idDepartamento = :idDepartamento and " +
            " u.mdiUbigeoPK.idProvincia = :idProvincia and " +
            " u.mdiUbigeoPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "MdiUbigeo.findDepartamento", query = "SELECT u " +
                "FROM MdiUbigeo u " +
                "WHERE " +
                " u.mdiUbigeoPK.idProvincia = '00' and " +
                " u.mdiUbigeoPK.idDistrito = '00'"),
    @NamedQuery(name = "MdiUbigeo.findProvinciaByIdDepartamento", query = "SELECT u " +
                "FROM MdiUbigeo u " +
                "WHERE " +
                " u.mdiUbigeoPK.idProvincia != '00' and " +
                " u.mdiUbigeoPK.idDistrito = '00' and " +
                " u.mdiUbigeoPK.idDepartamento = :idDepartamento "),
    @NamedQuery(name = "MdiUbigeo.findDistritoByParametros", query = "SELECT u " +
                "FROM MdiUbigeo u " +
                "WHERE " +
                " u.mdiUbigeoPK.idDistrito != '00' and " +
                " u.mdiUbigeoPK.idDepartamento = :idDepartamento and " +
                " u.mdiUbigeoPK.idProvincia = :idProvincia "),
    @NamedQuery(name = MdiUbigeo.FIND_BY_NAME_DEPARTAMENTO, query = "SELECT t FROM MdiUbigeo t " +
														    		"WHERE t.mdiUbigeoPK.idProvincia = '00' " +
																	"AND t.mdiUbigeoPK.idDistrito = '00' " +
																	"AND (UPPER(CONVERT(t.nombre, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreUbigeo, 'US7ASCII')) || '%' ) " +
																	"AND (:estadoUbigeo IS NULL OR t.estado IS NULL OR t.estado = '' || :estadoUbigeo) "
																	),
	@NamedQuery(name = MdiUbigeo.FIND_BY_NAME_PROVINCIA, query = "SELECT t FROM MdiUbigeo t " +
																 "WHERE t.mdiUbigeoPK.idProvincia <> '00' " +
																 "AND t.mdiUbigeoPK.idDistrito = '00' " +
																 "AND (UPPER(CONVERT(t.nombre, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreUbigeo, 'US7ASCII')) || '%' ) " +
																 "AND (:estadoUbigeo IS NULL OR t.estado IS NULL OR t.estado = '' || :estadoUbigeo) "
																 ),
	@NamedQuery(name = MdiUbigeo.FIND_BY_NAME_DISTRITO, query = "SELECT t FROM MdiUbigeo t " +
																"WHERE t.mdiUbigeoPK.idProvincia <> '00' " +
																"AND t.mdiUbigeoPK.idDistrito <> '00' " +
																"AND (UPPER(CONVERT(t.nombre, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreUbigeo, 'US7ASCII')) || '%' ) " +
																"AND (:estadoUbigeo IS NULL OR t.estado IS NULL OR t.estado = '' || :estadoUbigeo) "
																),
	@NamedQuery(name = MdiUbigeo.GET_DEPARTAMENTOS, query = "SELECT t FROM MdiUbigeo t " +
															"WHERE t.mdiUbigeoPK.idProvincia = '00' " +
															"AND t.mdiUbigeoPK.idDistrito = '00' " +
															"AND (:estado IS NULL OR t.estado IS NULL OR t.estado = '' || :estado) "
															),
	@NamedQuery(name = MdiUbigeo.GET_PROVINCIAS_BY_DEPARTAMENTO, query = "SELECT t FROM MdiUbigeo t " +
																		 "WHERE t.mdiUbigeoPK.idDistrito = '00' " +
																		 "AND t.mdiUbigeoPK.idDepartamento = :idDepartamento " +
																		 "AND t.mdiUbigeoPK.idProvincia <> '00' " +
																		 "AND (:estado IS NULL OR t.estado IS NULL OR t.estado = '' || :estado) "
																		 ),
	@NamedQuery(name = MdiUbigeo.GET_DISTRITOS_BY_PROVINCIA, query = "SELECT t FROM MdiUbigeo t " +
																	 "WHERE t.mdiUbigeoPK.idDepartamento = :idDepartamento " +
																	 "AND t.mdiUbigeoPK.idProvincia = :idProvincia " +
																	 "AND t.mdiUbigeoPK.idDistrito <> '00' " +
																	 "AND (:estado IS NULL OR t.estado IS NULL OR t.estado = '' || :estado) "
																	 )
})
public class MdiUbigeo implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	public static final String FIND_BY_NAME_DEPARTAMENTO = "MdiUbigeo.finByNameDepartamento";
	public static final String FIND_BY_NAME_PROVINCIA = "MdiUbigeo.finByNameProvincia";
	public static final String FIND_BY_NAME_DISTRITO = "MdiUbigeo.finByNameDistrito";
	public static final String GET_DEPARTAMENTOS = "MdiUbigeo.getDepartamentos";
	public static final String GET_PROVINCIAS_BY_DEPARTAMENTO = "MdiUbigeo.getProvinciasByDepartamento";
	public static final String GET_DISTRITOS_BY_PROVINCIA = "MdiUbigeo.getDistritosByProvincia";
	
	@EmbeddedId
    protected MdiUbigeoPK mdiUbigeoPK;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "ESTADO")
    private String estado;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "mdiUbigeo", fetch = FetchType.LAZY)
    private List<MdiDirccionUnidadSuprvisada> mdiDirccionUnidadSuprvisadaList;

    public MdiUbigeo() {
    }
    
    public MdiUbigeo(MdiUbigeoPK mdiUbigeoPK) {
        this.mdiUbigeoPK = mdiUbigeoPK;
    }

    public MdiUbigeo(String idDepartamento, String idProvincia, String idDistrito) {
        this.mdiUbigeoPK = new MdiUbigeoPK(idDepartamento, idProvincia, idDistrito);
    }
    
    public GenericBeanDTO getGenericBeanDTO(){
    	GenericBeanDTO genericBeanDTO = new GenericBeanDTO();
    	genericBeanDTO.setValue(mdiUbigeoPK.getIdDepartamento() + mdiUbigeoPK.getIdProvincia() + mdiUbigeoPK.getIdDistrito());
    	genericBeanDTO.setLabel(nombre);
    	return genericBeanDTO;
    }

    public MdiUbigeoPK getMdiUbigeoPK() {
        return mdiUbigeoPK;
    }

    public void setMdiUbigeoPK(MdiUbigeoPK mdiUbigeoPK) {
        this.mdiUbigeoPK = mdiUbigeoPK;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
        hash += (mdiUbigeoPK != null ? mdiUbigeoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdiUbigeo)) {
            return false;
        }
        MdiUbigeo other = (MdiUbigeo) object;
        if ((this.mdiUbigeoPK == null && other.mdiUbigeoPK != null) || (this.mdiUbigeoPK != null && !this.mdiUbigeoPK.equals(other.mdiUbigeoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.inpsweb.domain.MdiUbigeo[ mdiUbigeoPK=" + mdiUbigeoPK + " ]";
    }
}
