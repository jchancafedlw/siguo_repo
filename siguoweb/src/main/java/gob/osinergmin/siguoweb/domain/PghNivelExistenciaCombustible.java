package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.NivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.Date;

import javax.persistence.Basic;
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
@Table(name = "PGH_NIVEL_EXISTENCIA_COMB")
@NamedQueries({
    @NamedQuery(name = PghNivelExistenciaCombustible.FIND_ALL, query = "SELECT t FROM PghNivelExistenciaCombustible t"),
    @NamedQuery(name = PghNivelExistenciaCombustible.GET_COUNT_RECORDS_BY_PARAMETERS, query = "SELECT COUNT(t.idNivelExistenciaCombustible) FROM PghNivelExistenciaCombustible t " +
																				    		  "WHERE (:idTipoNivelExistenciaCombustibleMaestro IS NULL OR t.tipoNivelExistenciaCombustibleMaestro.idMaestroColumna = '' || :idTipoNivelExistenciaCombustibleMaestro) " +
																				    		  "AND (:idDepartamento IS NULL OR t.idDepartamento = '' || :idDepartamento) " +
																				    		  "AND (:idProvincia IS NULL OR t.idProvincia = '' || :idProvincia) " +
																				    		  "AND (:idDistrito IS NULL OR t.idDistrito = '' || :idDistrito) " +
																				    		  "AND (:idZonaGeografica IS NULL OR t.zonaGeografica.idZonaGeografica = '' || :idZonaGeografica) " +
																				    		  "AND (:idUnidadSupervisada IS NULL OR t.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
																				    		  "AND (:idProducto IS NULL OR t.producto.idProducto = '' || :idProducto) " +
																				    		  "AND (:idCompartimiento IS NULL OR t.compartimiento.idCompartimiento = '' || :idCompartimiento) " +
																				    		  "AND (:idTipoUmbralAlertasNivelExistenciaCombustibleMaestro IS NULL OR t.tipoUmbralAlertaNivelExistenciaCombustibleMaestro.idMaestroColumna = '' || :idTipoUmbralAlertasNivelExistenciaCombustibleMaestro) " +
																				    		  "AND (:estadoNivelExistenciaCombustible IS NULL OR t.estadoNivelExistenciaCombustible = '' || :estadoNivelExistenciaCombustible) "
																						  	  ),
    @NamedQuery(name = PghNivelExistenciaCombustible.FIND_BY_UK_1, query = "SELECT t FROM PghNivelExistenciaCombustible t " +
																	       "WHERE t.tipoNivelExistenciaCombustibleMaestro.idMaestroColumna = :idTipoNivelExistenciaCombustibleMaestro " +
																	       "AND t.idDepartamento = :idDepartamento " +
																	       "AND t.idProvincia = :idProvincia " +
																	       "AND t.idDistrito = :idDistrito " +
																	       "AND t.producto.idProducto = :idProducto "
																	       ),
	@NamedQuery(name = PghNivelExistenciaCombustible.FIND_BY_UK_2, query = "SELECT t FROM PghNivelExistenciaCombustible t " +
																	       "WHERE t.tipoNivelExistenciaCombustibleMaestro.idMaestroColumna = :idTipoNivelExistenciaCombustibleMaestro " +
																	       "AND t.zonaGeografica.idZonaGeografica = :idZonaGeografica " +
																	       "AND t.producto.idProducto = :idProducto "
																	       ),
	@NamedQuery(name = PghNivelExistenciaCombustible.FIND_BY_UK_3, query = "SELECT t FROM PghNivelExistenciaCombustible t " +
																	       "WHERE t.tipoNivelExistenciaCombustibleMaestro.idMaestroColumna = :idTipoNivelExistenciaCombustibleMaestro " +
																	       "AND t.unidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada " +
																	       "AND t.producto.idProducto = :idProducto "
																	       ),
	@NamedQuery(name = PghNivelExistenciaCombustible.FIND_BY_UK_4, query = "SELECT t FROM PghNivelExistenciaCombustible t " +
																	       "WHERE t.tipoNivelExistenciaCombustibleMaestro.idMaestroColumna = :idTipoNivelExistenciaCombustibleMaestro " +
																	       "AND t.unidadSupervisada.idUnidadSupervisada = :idUnidadSupervisada " +
																	       "AND t.producto.idProducto = :idProducto " +
																	       "AND t.compartimiento.idCompartimiento = :idCompartimiento "
																	       ),
	@NamedQuery(name = PghNivelExistenciaCombustible.FIND_BY_PARAMETERS, query = "SELECT t FROM PghNivelExistenciaCombustible t " +
																    		     "WHERE (:idTipoNivelExistenciaCombustibleMaestro IS NULL OR t.tipoNivelExistenciaCombustibleMaestro.idMaestroColumna = '' || :idTipoNivelExistenciaCombustibleMaestro) " +
																    		     "AND (:idDepartamento IS NULL OR t.idDepartamento = '' || :idDepartamento) " +
																    		     "AND (:idProvincia IS NULL OR t.idProvincia = '' || :idProvincia) " +
																    		     "AND (:idDistrito IS NULL OR t.idDistrito = '' || :idDistrito) " +
																    		     "AND (:idZonaGeografica IS NULL OR t.zonaGeografica.idZonaGeografica = '' || :idZonaGeografica) " +
																    		     "AND (:idUnidadSupervisada IS NULL OR t.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
																    		     "AND (:idProducto IS NULL OR t.producto.idProducto = '' || :idProducto) " +
																    		     "AND (:idCompartimiento IS NULL OR t.compartimiento.idCompartimiento = '' || :idCompartimiento) " +
																    		     "AND (:idTipoUmbralAlertasNivelExistenciaCombustibleMaestro IS NULL OR t.tipoUmbralAlertaNivelExistenciaCombustibleMaestro.idMaestroColumna = '' || :idTipoUmbralAlertasNivelExistenciaCombustibleMaestro) " +
																    		     "AND (:estadoNivelExistenciaCombustible IS NULL OR t.estadoNivelExistenciaCombustible = '' || :estadoNivelExistenciaCombustible) "
																			  	 )
    })
public class PghNivelExistenciaCombustible extends Auditoria {
	
	private static final long serialVersionUID = 1L;

	public static final String FIND_ALL = "PghNivelExistenciaCombustible.findAll";
	public static final String GET_COUNT_RECORDS_BY_PARAMETERS = "PghNivelExistenciaCombustible.getCountRecordsByParameters";
	public static final String FIND_BY_UK_1 = "PghNivelExistenciaCombustible.findByUk1";
	public static final String FIND_BY_UK_2 = "PghNivelExistenciaCombustible.findByUk2";
	public static final String FIND_BY_UK_3 = "PghNivelExistenciaCombustible.findByUk3";
	public static final String FIND_BY_UK_4 = "PghNivelExistenciaCombustible.findByUk4";
	public static final String FIND_BY_PARAMETERS = "PghNivelExistenciaCombustible.findByParameters";
	
	public static final String MODIFICAR_NIVEL_EXISTENCIA_COMBUSTIBLE = "modificar";
	public static final String ANULAR_NIVEL_EXISTENCIA_COMBUSTIBLE = "anular";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PGH_NIVEL_EXISTENCIA_COMB_SEQ")
    @SequenceGenerator(name = "PGH_NIVEL_EXISTENCIA_COMB_SEQ", sequenceName = "PGH_NIVEL_EXISTENCIA_COMB_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "ID_NIVEL_EXISTENCIA_COMB", nullable = false)
    private Long idNivelExistenciaCombustible;
    
    @ManyToOne
    @JoinColumn(name = "ID_TIPO_NIV_EXIST_COMB_MAESTRO", referencedColumnName = "ID_MAESTRO_COLUMNA", nullable = false)
    private MdiMaestroColumna tipoNivelExistenciaCombustibleMaestro;
    
    @Basic(optional = false)
    @Column(name = "ID_DEPARTAMENTO")
    private String idDepartamento;
    
    @Basic(optional = false)
    @Column(name = "ID_PROVINCIA")
    private String idProvincia;
    
    @Basic(optional = false)
    @Column(name = "ID_DISTRITO")
    private String idDistrito;
    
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
    
    @ManyToOne
    @JoinColumn(name = "ID_ZONA_GEOGRAFICA", referencedColumnName = "ID_ZONA_GEOGRAFICA", nullable = true)
    private PghZonaGeografica zonaGeografica;
    
    @ManyToOne
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA", nullable = true)
    private MdiUnidadSupervisada unidadSupervisada;
    
    @ManyToOne
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO", nullable = false)
    private MdiProducto producto;
    
    @ManyToOne
    @JoinColumn(name = "ID_ALMACENAMIENTO", referencedColumnName = "ID_ALMACENAMIENTO", nullable = true)
    private PghAlmacenamiento almacenamiento;
    
    @ManyToOne
    @JoinColumn(name = "ID_COMPARTIMIENTO", referencedColumnName = "ID_COMPARTIMIENTO", nullable = true)
    private PghCompartimiento compartimiento;
    
    @ManyToOne
    @JoinColumn(name = "ID_TIP_UMB_ALE_EX_COMB_MAESTRO", referencedColumnName = "ID_MAESTRO_COLUMNA", nullable = false)
    private MdiMaestroColumna tipoUmbralAlertaNivelExistenciaCombustibleMaestro;
    
    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estadoNivelExistenciaCombustible;
    
    public PghNivelExistenciaCombustible(){
    }
    
    public PghNivelExistenciaCombustible(Long idNivelExistenciaCombustible){
    	this.idNivelExistenciaCombustible = idNivelExistenciaCombustible;
    }
    
    public PghNivelExistenciaCombustible(NivelExistenciaCombustibleDTO nivelExistenciaCombustible){
    	if(nivelExistenciaCombustible.getIdTipoNivelExistenciaCombustibleMaestro() != null){
    		tipoNivelExistenciaCombustibleMaestro = new MdiMaestroColumna(nivelExistenciaCombustible.getIdTipoNivelExistenciaCombustibleMaestro());
    	}else{
    		tipoNivelExistenciaCombustibleMaestro = null;
    	}    	
    	idDepartamento = nivelExistenciaCombustible.getIdDepartamento();
    	idProvincia = nivelExistenciaCombustible.getIdProvincia();
    	idDistrito = nivelExistenciaCombustible.getIdDistrito();
    	if(nivelExistenciaCombustible.getIdZonaGeografica() != null){
    		zonaGeografica = new PghZonaGeografica(nivelExistenciaCombustible.getIdZonaGeografica());
    	}else{
    		zonaGeografica = null;
    	}
    	if(nivelExistenciaCombustible.getIdUnidadSupervisada() != null){
    		unidadSupervisada = new MdiUnidadSupervisada(nivelExistenciaCombustible.getIdUnidadSupervisada());
    	}else{
    		unidadSupervisada = null;
    	}
    	if(nivelExistenciaCombustible.getIdProducto() != null){
    		producto = new MdiProducto(nivelExistenciaCombustible.getIdProducto());
    	}else{
    		producto = null;
    	}
    	if(nivelExistenciaCombustible.getIdAlmacenamiento() != null){
    		almacenamiento = new PghAlmacenamiento(nivelExistenciaCombustible.getIdAlmacenamiento());
    	}else{
    		almacenamiento = null;
    	}
    	if(nivelExistenciaCombustible.getIdCompartimiento() != null){
    		compartimiento = new PghCompartimiento(nivelExistenciaCombustible.getIdCompartimiento());
    	}else{
    		compartimiento = null;
    	}
    	if(nivelExistenciaCombustible.getIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro() != null){
    		tipoUmbralAlertaNivelExistenciaCombustibleMaestro = new MdiMaestroColumna(nivelExistenciaCombustible.getIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro());
    	}else{
    		tipoUmbralAlertaNivelExistenciaCombustibleMaestro = null;
    	}    
     	if(nivelExistenciaCombustible.getEstadoNivelExistenciaCombustible() == null || nivelExistenciaCombustible.getEstadoNivelExistenciaCombustible().equals("")){
    		estadoNivelExistenciaCombustible = Constantes.ESTADO_ACTIVO;
    	}else{
    		estadoNivelExistenciaCombustible = nivelExistenciaCombustible.getEstadoNivelExistenciaCombustible();
    	}
    	usuarioCreacion = nivelExistenciaCombustible.getUsuario();
    	fechaCreacion = new Date();;
    	terminalCreacion = nivelExistenciaCombustible.getTerminal();
    }
    
    public void setUpdateData(NivelExistenciaCombustibleDTO nivelExistenciaCombustible, String transaccion){
    	if(transaccion.equals(MODIFICAR_NIVEL_EXISTENCIA_COMBUSTIBLE)){
    		idDepartamento = nivelExistenciaCombustible.getIdDepartamento();
        	idProvincia = nivelExistenciaCombustible.getIdProvincia();
        	idDistrito = nivelExistenciaCombustible.getIdDistrito();
        	if(nivelExistenciaCombustible.getIdZonaGeografica() != null){
        		zonaGeografica = new PghZonaGeografica(nivelExistenciaCombustible.getIdZonaGeografica());
        	}else{
        		zonaGeografica = null;
        	}
        	if(nivelExistenciaCombustible.getIdUnidadSupervisada() != null){
        		unidadSupervisada = new MdiUnidadSupervisada(nivelExistenciaCombustible.getIdUnidadSupervisada());
        	}else{
        		unidadSupervisada = null;
        	}
        	if(nivelExistenciaCombustible.getIdProducto() != null){
        		producto = new MdiProducto(nivelExistenciaCombustible.getIdProducto());
        	}else{
        		producto = null;
        	}
        	if(nivelExistenciaCombustible.getIdAlmacenamiento() != null){
        		almacenamiento = new PghAlmacenamiento(nivelExistenciaCombustible.getIdAlmacenamiento());
        	}else{
        		almacenamiento = null;
        	}
        	if(nivelExistenciaCombustible.getIdCompartimiento() != null){
        		compartimiento = new PghCompartimiento(nivelExistenciaCombustible.getIdCompartimiento());
        	}else{
        		compartimiento = null;
        	}
        	if(nivelExistenciaCombustible.getIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro() != null){
        		tipoUmbralAlertaNivelExistenciaCombustibleMaestro = new MdiMaestroColumna(nivelExistenciaCombustible.getIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro());
        	}else{
        		tipoUmbralAlertaNivelExistenciaCombustibleMaestro = null;
        	}
        	estadoNivelExistenciaCombustible = nivelExistenciaCombustible.getEstadoNivelExistenciaCombustible();
        	usuarioActualizacion = nivelExistenciaCombustible.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = nivelExistenciaCombustible.getTerminal();
    	}else if(transaccion.equals(ANULAR_NIVEL_EXISTENCIA_COMBUSTIBLE)){
    		estadoNivelExistenciaCombustible = Constantes.ESTADO_INACTIVO;
    		usuarioActualizacion = nivelExistenciaCombustible.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = nivelExistenciaCombustible.getTerminal();
    	}
    }

    public NivelExistenciaCombustibleDTO getNivelExistenciaCombustibleDTO() {
    	NivelExistenciaCombustibleDTO nivelExistenciaCombustible = new NivelExistenciaCombustibleDTO();
    	nivelExistenciaCombustible.setIdNivelExistenciaCombustible(idNivelExistenciaCombustible);
    	if(tipoNivelExistenciaCombustibleMaestro != null){
    		nivelExistenciaCombustible.setIdTipoNivelExistenciaCombustibleMaestro(tipoNivelExistenciaCombustibleMaestro.getIdMaestroColumna());
    		nivelExistenciaCombustible.setNombreTipoNivelExistenciaCombustibleMaestro(tipoNivelExistenciaCombustibleMaestro.getDescripcion());
    	}else{
    		nivelExistenciaCombustible.setIdTipoNivelExistenciaCombustibleMaestro(null);
    		nivelExistenciaCombustible.setNombreTipoNivelExistenciaCombustibleMaestro("");
    	}
    	if(departamento != null){
    		nivelExistenciaCombustible.setIdDepartamento(departamento.getMdiUbigeoPK().getIdDepartamento());
    		nivelExistenciaCombustible.setNombreDepartamento(departamento.getNombre());
    	}else{
    		nivelExistenciaCombustible.setIdDepartamento("");
    		nivelExistenciaCombustible.setNombreDepartamento("");
    	}
    	if(provincia != null && !provincia.equals("00")){
    		nivelExistenciaCombustible.setIdProvincia(provincia.getMdiUbigeoPK().getIdProvincia());
    		if(!idProvincia.equals("00")){
    			nivelExistenciaCombustible.setNombreProvincia(provincia.getNombre());
    		}else{
    			nivelExistenciaCombustible.setNombreProvincia("");
    		}
    	}else{
    		nivelExistenciaCombustible.setIdProvincia("");
    		nivelExistenciaCombustible.setNombreProvincia("");
    	}
    	if(distrito != null){
    		nivelExistenciaCombustible.setIdDistrito(distrito.getMdiUbigeoPK().getIdDistrito());
    		if(!idDistrito.equals("00")){
    			nivelExistenciaCombustible.setNombreDistrito(distrito.getNombre());
    		}else{
    			nivelExistenciaCombustible.setNombreDistrito("");
    		}
    	}else{
    		nivelExistenciaCombustible.setIdDistrito("");
    		nivelExistenciaCombustible.setNombreDistrito("");
    	}
    	if(!nivelExistenciaCombustible.getNombreDepartamento().equals("") || !nivelExistenciaCombustible.getNombreProvincia().equals("") || !nivelExistenciaCombustible.getNombreDistrito().equals("")){
    		nivelExistenciaCombustible.setNombreUbigeo(nivelExistenciaCombustible.getNombreDepartamento() + " " + nivelExistenciaCombustible.getNombreProvincia() + " " + nivelExistenciaCombustible.getNombreDistrito());
    	}else{
    		nivelExistenciaCombustible.setNombreUbigeo("");
    	}
    	if(zonaGeografica != null){
    		nivelExistenciaCombustible.setIdZonaGeografica(zonaGeografica.getIdZonaGeografica());
    		nivelExistenciaCombustible.setNombreZonaGeografica(zonaGeografica.getNombreZonaGeografica());
    	}else{
    		nivelExistenciaCombustible.setIdZonaGeografica(null);
    		nivelExistenciaCombustible.setNombreZonaGeografica("");
    	}
    	if(unidadSupervisada != null){
    		nivelExistenciaCombustible.setIdUnidadSupervisada(unidadSupervisada.getIdUnidadSupervisada());
    		nivelExistenciaCombustible.setCodigoOsinergminUnidadSupervisada(unidadSupervisada.getCodigoOsinergmin());
    		nivelExistenciaCombustible.setCodigoNombreUnidadSupervisada(unidadSupervisada.getCodigoOsinergmin() + " - " + unidadSupervisada.getNombreUnidad());
    	}else{
    		nivelExistenciaCombustible.setIdUnidadSupervisada(null);
    		nivelExistenciaCombustible.setCodigoOsinergminUnidadSupervisada("");
    		nivelExistenciaCombustible.setCodigoNombreUnidadSupervisada("");
    	}
    	if(producto != null){
    		nivelExistenciaCombustible.setIdProducto(producto.getIdProducto());
    		nivelExistenciaCombustible.setNombreProducto(producto.getNombreLargo());
    	}else{
    		nivelExistenciaCombustible.setIdProducto(null);
    		nivelExistenciaCombustible.setNombreProducto("");
    	}
    	if(almacenamiento != null){
    		nivelExistenciaCombustible.setIdAlmacenamiento(almacenamiento.getIdAlmacenamiento());
    	}else{
    		nivelExistenciaCombustible.setIdAlmacenamiento(null);
    	}
    	if(compartimiento != null){
    		nivelExistenciaCombustible.setIdCompartimiento(compartimiento.getIdCompartimiento());
    	}else{
    		nivelExistenciaCombustible.setIdCompartimiento(null);
    	}
    	if(almacenamiento != null && compartimiento != null){
    		GenericBeanDTO compartimientoDTO = compartimiento.getGenericBeanDTO();
    		nivelExistenciaCombustible.setNombreComponenteAlmacenamiento(compartimientoDTO.getLabel());
    	}else{
    		nivelExistenciaCombustible.setNombreComponenteAlmacenamiento("");
    	}
    	if(tipoUmbralAlertaNivelExistenciaCombustibleMaestro != null){
    		nivelExistenciaCombustible.setIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro(tipoUmbralAlertaNivelExistenciaCombustibleMaestro.getIdMaestroColumna());
    		nivelExistenciaCombustible.setNombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro(tipoUmbralAlertaNivelExistenciaCombustibleMaestro.getDescripcion());
    	}else{
    		nivelExistenciaCombustible.setIdTipoUmbralAlertasNivelExistenciaCombustibleMaestro(null);
    		nivelExistenciaCombustible.setNombreTipoUmbralAlertasNivelExistenciaCombustibleMaestro("");
    	}
    	nivelExistenciaCombustible.setEstadoNivelExistenciaCombustible(estadoNivelExistenciaCombustible);
    	if(estadoNivelExistenciaCombustible != null){
    		if(estadoNivelExistenciaCombustible.equals(Constantes.ESTADO_ACTIVO)){
    			nivelExistenciaCombustible.setNombreEstadoNivelExistenciaCombustible(Constantes.NOMBRE_ESTADO_ACTIVO);
    		}else if(estadoNivelExistenciaCombustible.equals(Constantes.ESTADO_INACTIVO)){
    			nivelExistenciaCombustible.setNombreEstadoNivelExistenciaCombustible(Constantes.NOMBRE_ESTADO_INACTIVO);
    		}else{
    			nivelExistenciaCombustible.setNombreEstadoNivelExistenciaCombustible("");
    		}
    	}else{
    		nivelExistenciaCombustible.setNombreEstadoNivelExistenciaCombustible("");
    	}
    	return nivelExistenciaCombustible;
    }

	public Long getIdNivelExistenciaCombustible() {
		return idNivelExistenciaCombustible;
	}

	public void setIdNivelExistenciaCombustible(Long idNivelExistenciaCombustible) {
		this.idNivelExistenciaCombustible = idNivelExistenciaCombustible;
	}

	public MdiMaestroColumna getTipoNivelExistenciaCombustibleMaestro() {
		return tipoNivelExistenciaCombustibleMaestro;
	}

	public void setTipoNivelExistenciaCombustibleMaestro(
			MdiMaestroColumna tipoNivelExistenciaCombustibleMaestro) {
		this.tipoNivelExistenciaCombustibleMaestro = tipoNivelExistenciaCombustibleMaestro;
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


	public MdiUbigeo getDepartamento() {
		return departamento;
	}

	public void setDepartamento(MdiUbigeo departamento) {
		this.departamento = departamento;
	}

	public MdiUbigeo getProvincia() {
		return provincia;
	}

	public void setProvincia(MdiUbigeo provincia) {
		this.provincia = provincia;
	}

	public MdiUbigeo getDistrito() {
		return distrito;
	}

	public void setDistrito(MdiUbigeo distrito) {
		this.distrito = distrito;
	}

	public PghZonaGeografica getZonaGeografica() {
		return zonaGeografica;
	}

	public void setZonaGeografica(PghZonaGeografica zonaGeografica) {
		this.zonaGeografica = zonaGeografica;
	}

	public MdiUnidadSupervisada getUnidadSupervisada() {
		return unidadSupervisada;
	}

	public void setUnidadSupervisada(MdiUnidadSupervisada unidadSupervisada) {
		this.unidadSupervisada = unidadSupervisada;
	}

	public MdiProducto getProducto() {
		return producto;
	}

	public void setProducto(MdiProducto producto) {
		this.producto = producto;
	}

	public PghAlmacenamiento getAlmacenamiento() {
		return almacenamiento;
	}

	public void setAlmacenamiento(PghAlmacenamiento almacenamiento) {
		this.almacenamiento = almacenamiento;
	}

	public PghCompartimiento getCompartimiento() {
		return compartimiento;
	}

	public void setCompartimiento(PghCompartimiento compartimiento) {
		this.compartimiento = compartimiento;
	}

	public MdiMaestroColumna getTipoUmbralAlertasNivelExistenciaCombustibleMaestro() {
		return tipoUmbralAlertaNivelExistenciaCombustibleMaestro;
	}

	public void setTipoUmbralAlertasNivelExistenciaCombustibleMaestro(
			MdiMaestroColumna tipoUmbralAlertaNivelExistenciaCombustibleMaestro) {
		this.tipoUmbralAlertaNivelExistenciaCombustibleMaestro = tipoUmbralAlertaNivelExistenciaCombustibleMaestro;
	}

	public String getEstadoNivelExistenciaCombustible() {
		return estadoNivelExistenciaCombustible;
	}

	public void setEstadoNivelExistenciaCombustible(
			String estadoNivelExistenciaCombustible) {
		this.estadoNivelExistenciaCombustible = estadoNivelExistenciaCombustible;
	}

	@Override
    public int hashCode(){
        int hash = 0;
        hash += (idNivelExistenciaCombustible!=null?idNivelExistenciaCombustible.hashCode():0);
        return hash;
    }

	@Override
    public boolean equals(Object object){
        if(!(object instanceof PghNivelExistenciaCombustible)){
            return false;
        }
        PghNivelExistenciaCombustible other = (PghNivelExistenciaCombustible)object;
        if((this.idNivelExistenciaCombustible == null && other.idNivelExistenciaCombustible != null) || (this.idNivelExistenciaCombustible != null && !this.idNivelExistenciaCombustible.equals(other.idNivelExistenciaCombustible))){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghNivelExistenciaCombustible[idNivelExistenciaCombustible=" + idNivelExistenciaCombustible + "]";
    }
    
}
