package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.UbigeoZonaGeograficaDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.JoinColumnOrFormula;
import org.hibernate.annotations.JoinColumnsOrFormulas;
import org.hibernate.annotations.JoinFormula;

@Entity
@Table(name = "PGH_UBIGEO_ZONA_GEOGRAFICA")
@NamedQueries({
    @NamedQuery(name = PghUbigeoZonaGeografica.FIND_ALL, query = "SELECT t FROM PghUbigeoZonaGeografica t"),
    @NamedQuery(name = PghUbigeoZonaGeografica.FIND_BY_UK, query = "SELECT t FROM PghUbigeoZonaGeografica t " +
															       "WHERE t.zonaGeografica.idZonaGeografica = :idZonaGeografica " +
															       "AND t.idDepartamento = :idDepartamento " +
													    		   "AND t.idProvincia = :idProvincia " +
													    		   "AND t.idDistrito = :idDistrito "
															       ),
    @NamedQuery(name = PghUbigeoZonaGeografica.GET_ALL_BY_ZONA_GEOGRAFICA, query = "SELECT t FROM PghUbigeoZonaGeografica t " +
																			       "WHERE t.zonaGeografica.idZonaGeografica = :idZonaGeografica " +
																			       "AND (:estadoUbigeoZonaGeografica IS NULL OR t.estadoUbigeoZonaGeografica = '' || :estadoUbigeoZonaGeografica) "
			  																	   )
    })
public class PghUbigeoZonaGeografica extends Auditoria {
	
	private static final long serialVersionUID = 1L;

	public static final String FIND_ALL = "PghUbigeoZonaGeografica.findAll";
	public static final String FIND_BY_UK = "PghUbigeoZonaGeografica.findByUk";
	public static final String GET_ALL_BY_ZONA_GEOGRAFICA = "PghUbigeoZonaGeografica.getAllByZonaGeografica";
	
	public static final String MODIFICAR_UBIGEO_ZONA_GEOGRAFICA = "modificar";
	public static final String ANULAR_UBIGEO_ZONA_GEOGRAFICA = "anular";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PGH_UBIGEO_ZONA_GEOGRAFICA_SEQ")
    @SequenceGenerator(name = "PGH_UBIGEO_ZONA_GEOGRAFICA_SEQ", sequenceName = "PGH_UBIGEO_ZONA_GEOGRAFICA_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "ID_UBIGEO_ZONA_GEOGRAFICA", nullable = false)
    private Long idUbigeoZonaGeografica;
    
    @ManyToOne
    @JoinColumn(name = "ID_ZONA_GEOGRAFICA", referencedColumnName = "ID_ZONA_GEOGRAFICA", nullable = false)
    private PghZonaGeografica zonaGeografica;
    
    @Column(name = "ID_DEPARTAMENTO", nullable = false, length = 2)
    private String idDepartamento;
    
    @Column(name = "ID_PROVINCIA", nullable = false, length = 2)
    private String idProvincia;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumnsOrFormulas({
    	@JoinColumnOrFormula(column=@JoinColumn(name ="ID_DEPARTAMENTO", referencedColumnName="ID_DEPARTAMENTO", insertable=false, updatable=false)),
    	@JoinColumnOrFormula(formula=@JoinFormula(value="'00'", referencedColumnName="ID_PROVINCIA")),
    	@JoinColumnOrFormula(formula=@JoinFormula(value="'00'", referencedColumnName="ID_DISTRITO"))
    	})
    private MdiUbigeo departamento;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumnsOrFormulas({
    	@JoinColumnOrFormula(column=@JoinColumn(name ="ID_DEPARTAMENTO", referencedColumnName="ID_DEPARTAMENTO", insertable=false, updatable=false)),
    	@JoinColumnOrFormula(column=@JoinColumn(name ="ID_PROVINCIA", referencedColumnName="ID_PROVINCIA", insertable=false, updatable=false)),
    	@JoinColumnOrFormula(formula=@JoinFormula(value="'00'", referencedColumnName="ID_DISTRITO"))
    	})
    private MdiUbigeo provincia;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
        @JoinColumn(name = "ID_DEPARTAMENTO", referencedColumnName = "ID_DEPARTAMENTO", insertable=false, updatable=false),
        @JoinColumn(name = "ID_PROVINCIA", referencedColumnName = "ID_PROVINCIA", insertable=false, updatable=false),
        @JoinColumn(name = "ID_DISTRITO", referencedColumnName = "ID_DISTRITO", insertable=false, updatable=false)
        })
    private MdiUbigeo distrito;
    
    @Column(name = "ID_DISTRITO", nullable = false, length = 2)
    private String idDistrito;
    
    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estadoUbigeoZonaGeografica;
    
    public PghUbigeoZonaGeografica(){
    }
    
    public PghUbigeoZonaGeografica(Long idUbigeoZonaGeografica){
    	this.idUbigeoZonaGeografica = idUbigeoZonaGeografica;
    }
    
    public PghUbigeoZonaGeografica(UbigeoZonaGeograficaDTO ubigeoZonaGeografica){
    	if(ubigeoZonaGeografica.getIdZonaGeografica() != null){
    		zonaGeografica = new PghZonaGeografica(ubigeoZonaGeografica.getIdZonaGeografica());
    	}else{
    		zonaGeografica = null;
    	}
    	idDepartamento = ubigeoZonaGeografica.getIdDepartamento();
    	idDistrito = ubigeoZonaGeografica.getIdDistrito();
    	idProvincia = ubigeoZonaGeografica.getIdProvincia();
    	if(ubigeoZonaGeografica.getEstadoUbigeoZonaGeografica() == null || ubigeoZonaGeografica.getEstadoUbigeoZonaGeografica().equals("")){
    		estadoUbigeoZonaGeografica = Constantes.ESTADO_ACTIVO;
    	}else{
    		estadoUbigeoZonaGeografica = ubigeoZonaGeografica.getEstadoUbigeoZonaGeografica();
    	}
    	usuarioCreacion = ubigeoZonaGeografica.getUsuario();
    	fechaCreacion = new Date();;
    	terminalCreacion = ubigeoZonaGeografica.getTerminal();
    }
    
    public void setUpdateData(UbigeoZonaGeograficaDTO ubigeoZonaGeografica, String transaccion){
    	if(transaccion.equals(MODIFICAR_UBIGEO_ZONA_GEOGRAFICA)){
    		if(ubigeoZonaGeografica.getIdZonaGeografica() != null){
        		zonaGeografica = new PghZonaGeografica(ubigeoZonaGeografica.getIdZonaGeografica());
        	}else{
        		zonaGeografica = null;
        	}
    		idDepartamento = ubigeoZonaGeografica.getIdDepartamento();
        	idDistrito = ubigeoZonaGeografica.getIdDistrito();
        	idProvincia = ubigeoZonaGeografica.getIdProvincia();
        	usuarioActualizacion = ubigeoZonaGeografica.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = ubigeoZonaGeografica.getTerminal();
    	}else if(transaccion.equals(ANULAR_UBIGEO_ZONA_GEOGRAFICA)){
    		estadoUbigeoZonaGeografica = Constantes.ESTADO_INACTIVO;
    		usuarioActualizacion = ubigeoZonaGeografica.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = ubigeoZonaGeografica.getTerminal();
    	}
    }

    public UbigeoZonaGeograficaDTO getUbigeoZonaGeograficaDTO() {
    	UbigeoZonaGeograficaDTO ubigeoZonaGeografica = new UbigeoZonaGeograficaDTO();
    	ubigeoZonaGeografica.setIdUbigeoZonaGeografica(idUbigeoZonaGeografica);
    	if(zonaGeografica != null){
    		ubigeoZonaGeografica.setIdZonaGeografica(zonaGeografica.getIdZonaGeografica());
    	}else{
    		ubigeoZonaGeografica.setIdZonaGeografica(null);
    	}
    	if(departamento != null){
    		ubigeoZonaGeografica.setIdDepartamento(departamento.getMdiUbigeoPK().getIdDepartamento());
    		ubigeoZonaGeografica.setNombreDepartamento(departamento.getNombre());
    	}else{
    		ubigeoZonaGeografica.setIdDepartamento("");
    		ubigeoZonaGeografica.setNombreDepartamento("");
    	}
    	if(provincia != null && !provincia.equals("00")){
    		ubigeoZonaGeografica.setIdProvincia(provincia.getMdiUbigeoPK().getIdProvincia());
    		if(!idProvincia.equals("00")){
    			ubigeoZonaGeografica.setNombreProvincia(provincia.getNombre());
    		}else{
    			ubigeoZonaGeografica.setNombreProvincia("");
    		}
    	}else{
    		ubigeoZonaGeografica.setIdProvincia("");
    		ubigeoZonaGeografica.setNombreProvincia("");
    	}
    	if(distrito != null){
    		ubigeoZonaGeografica.setIdDistrito(distrito.getMdiUbigeoPK().getIdDistrito());
    		if(!idDistrito.equals("00")){
    			ubigeoZonaGeografica.setNombreDistrito(distrito.getNombre());
    		}else{
    			ubigeoZonaGeografica.setNombreDistrito("");
    		}
    	}else{
    		ubigeoZonaGeografica.setIdDistrito("");
    		ubigeoZonaGeografica.setNombreDistrito("");
    	}
    	ubigeoZonaGeografica.setEstadoUbigeoZonaGeografica(estadoUbigeoZonaGeografica);
    	return ubigeoZonaGeografica;
    }

	public Long getIdUbigeoZonaGeografica() {
		return idUbigeoZonaGeografica;
	}

	public void setIdUbigeoZonaGeografica(Long idUbigeoZonaGeografica) {
		this.idUbigeoZonaGeografica = idUbigeoZonaGeografica;
	}

	public PghZonaGeografica getZonaGeografica() {
		return zonaGeografica;
	}

	public void setZonaGeografica(PghZonaGeografica zonaGeografica) {
		this.zonaGeografica = zonaGeografica;
	}

	public String getIdDepartamento() {
		return idDepartamento;
	}

	public void setIdDepartamento(String idDepartamento) {
		this.idDepartamento = idDepartamento;
	}

	public String getIdProvincia() {
		return idProvincia;
	}

	public void setIdProvincia(String idProvincia) {
		this.idProvincia = idProvincia;
	}

	public String getIdDistrito() {
		return idDistrito;
	}

	public void setIdDistrito(String idDistrito) {
		this.idDistrito = idDistrito;
	}

	public String getEstadoUbigeoZonaGeografica() {
		return estadoUbigeoZonaGeografica;
	}

	public void setEstadoUbigeoZonaGeografica(String estadoUbigeoZonaGeografica) {
		this.estadoUbigeoZonaGeografica = estadoUbigeoZonaGeografica;
	}

	@Override
    public int hashCode(){
        int hash = 0;
        hash += (idUbigeoZonaGeografica!=null?idUbigeoZonaGeografica.hashCode():0);
        return hash;
    }

	@Override
    public boolean equals(Object object){
        if(!(object instanceof PghUbigeoZonaGeografica)){
            return false;
        }
        PghUbigeoZonaGeografica other = (PghUbigeoZonaGeografica)object;
        if((this.idUbigeoZonaGeografica == null && other.idUbigeoZonaGeografica != null) || (this.idUbigeoZonaGeografica != null && !this.idUbigeoZonaGeografica.equals(other.idUbigeoZonaGeografica))){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghUbigeoZonaGeografica[idUbigeoZonaGeografica=" + idUbigeoZonaGeografica + "]";
    }
    
}
