package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.AlertaNivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "PGH_ALERTA_NIV_EXIST_COMB")
@NamedQueries({
    @NamedQuery(name = PghAlertaNivelExistenciaCombustible.FIND_ALL, query = "SELECT t FROM PghAlertaNivelExistenciaCombustible t"),
    @NamedQuery(name = PghAlertaNivelExistenciaCombustible.FIND_BY_UK, query = "SELECT t FROM PghAlertaNivelExistenciaCombustible t " +
																		       "WHERE t.idNivelExistenciaCombustible = :idNivelExistenciaCombustible " +
																		       "AND t.riesgoNivelExistenciaCombustibleMaestro.idMaestroColumna = :idRiesgoNivelExistenciaCombustibleMaestro "
																		       ),
	@NamedQuery(name = PghAlertaNivelExistenciaCombustible.GET_ID_ALERTA_BY_NIVEL_AND_RIESGO, query = "SELECT t.idAlertaNivelExistenciaCombustible FROM PghAlertaNivelExistenciaCombustible t " +
																						     		  "WHERE t.idNivelExistenciaCombustible = :idNivelExistenciaCombustible " +
																						     		  "AND t.riesgoNivelExistenciaCombustibleMaestro.codigo = :codigoRiesgoNivelExistenciaCombustibleMaestro "
																						       		  ),
	@NamedQuery(name = PghAlertaNivelExistenciaCombustible.GET_ALERTA_BY_CODIGO_RIESGO, query = "SELECT t FROM PghAlertaNivelExistenciaCombustible t " +
																					     		"WHERE t.idNivelExistenciaCombustible = :idNivelExistenciaCombustible " +
																					     		"AND t.riesgoNivelExistenciaCombustibleMaestro.codigo = :codigoRiesgoNivelExistenciaCombustibleMaestro "
																					       		)
    })
public class PghAlertaNivelExistenciaCombustible extends Auditoria {
	
	private static final long serialVersionUID = 1L;

	public static final String FIND_ALL = "PghAlertaNivelExistenciaCombustible.findAll";
	public static final String FIND_BY_UK = "PghAlertaNivelExistenciaCombustible.findByUk";
	public static final String GET_ID_ALERTA_BY_NIVEL_AND_RIESGO = "PghAlertaNivelExistenciaCombustible.getIdAlertaByNivelAndRiesgo";
	public static final String GET_ALERTA_BY_CODIGO_RIESGO = "PghAlertaNivelExistenciaCombustible.getAlertaCodigoRiesgo";
	
	public static final String MODIFICAR_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE = "modificar";
	public static final String ANULAR_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE = "anular";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PGH_ALERTA_NIV_EXIST_COMB_SEQ")
    @SequenceGenerator(name = "PGH_ALERTA_NIV_EXIST_COMB_SEQ", sequenceName = "PGH_ALERTA_NIV_EXIST_COMB_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "ID_ALERTA_NIV_EXIST_COMB", nullable = false)
    private Long idAlertaNivelExistenciaCombustible;
    
    @Column(name = "ID_NIVEL_EXISTENCIA_COMB", nullable = false)
    private Long idNivelExistenciaCombustible;
    
    @ManyToOne
    @JoinColumn(name = "ID_RIESG_NIV_EXIS_COMB_MAESTRO", referencedColumnName = "ID_MAESTRO_COLUMNA", nullable = false)
    private MdiMaestroColumna riesgoNivelExistenciaCombustibleMaestro;
    
    @Column(name = "ENVIO_ACTIVO_EMAILS", nullable = false, length = 1)
    private String envioActivoEmailsAlertaNivelExistenciaCombustible;
    
    @ManyToOne
    @JoinColumn(name = "ID_FREC_ALER_EXIS_COMB_MAESTRO", referencedColumnName = "ID_MAESTRO_COLUMNA", nullable = true)
    private MdiMaestroColumna frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro;
    
    @Column(name = "UMBRAL_INFERIOR", nullable = false)
    private BigDecimal umbralInferiorAlertaNivelExistenciaCombustible;
    
    @Column(name = "UMBRAL_SUPERIOR", nullable = false)
    private BigDecimal umbralSuperiorAlertaNivelExistenciaCombustible;
    
    @Column(name = "ASUNTO_EMAIL", nullable = true, length = 100)
    private String asuntoEmailAlertaNivelExistenciaCombustible;
    
    @Column(name = "CUERPO_EMAIL", nullable = true, length = 4000)
    private String cuerpoEmailAlertaNivelExistenciaCombustible;
    
    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estadoAlertaNivelExistenciaCombustible;
    
    public PghAlertaNivelExistenciaCombustible(){
    }
    
    public PghAlertaNivelExistenciaCombustible(Long idAlertaNivelExistenciaCombustible){
    	this.idAlertaNivelExistenciaCombustible = idAlertaNivelExistenciaCombustible;
    }
    
    public PghAlertaNivelExistenciaCombustible(AlertaNivelExistenciaCombustibleDTO alertaNivelExistenciaCombustible){
    	idNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getIdNivelExistenciaCombustible();
    	envioActivoEmailsAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getEnvioActivoEmailsAlertaNivelExistenciaCombustible();
    	if(alertaNivelExistenciaCombustible.getIdRiesgoNivelExistenciaCombustibleMaestro() != null){
    		riesgoNivelExistenciaCombustibleMaestro = new MdiMaestroColumna(alertaNivelExistenciaCombustible.getIdRiesgoNivelExistenciaCombustibleMaestro());
    	}else{
    		riesgoNivelExistenciaCombustibleMaestro = null;
    	}
    	if(alertaNivelExistenciaCombustible.getIdFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro() != null){
    		frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro = new MdiMaestroColumna(alertaNivelExistenciaCombustible.getIdFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro());
    	}else{
    		frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro = null;
    	}
    	umbralSuperiorAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getUmbralSuperiorAlertaNivelExistenciaCombustible();
    	umbralInferiorAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getUmbralInferiorAlertaNivelExistenciaCombustible();
    	asuntoEmailAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getAsuntoEmailAlertaNivelExistenciaCombustible();
    	cuerpoEmailAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getCuerpoEmailAlertaNivelExistenciaCombustible();
    	if(alertaNivelExistenciaCombustible.getEstadoAlertaNivelExistenciaCombustible() == null || alertaNivelExistenciaCombustible.getEstadoAlertaNivelExistenciaCombustible().equals("")){
    		estadoAlertaNivelExistenciaCombustible = Constantes.ESTADO_ACTIVO;
    	}else{
    		estadoAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getEstadoAlertaNivelExistenciaCombustible();
    	}
    	usuarioCreacion = alertaNivelExistenciaCombustible.getUsuario();
    	fechaCreacion = new Date();;
    	terminalCreacion = alertaNivelExistenciaCombustible.getTerminal();
    }
    
    public void setUpdateData(AlertaNivelExistenciaCombustibleDTO alertaNivelExistenciaCombustible, String transaccion){
    	if(transaccion.equals(MODIFICAR_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE)){
    		idNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getIdNivelExistenciaCombustible();
        	envioActivoEmailsAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getEnvioActivoEmailsAlertaNivelExistenciaCombustible();
        	if(alertaNivelExistenciaCombustible.getIdRiesgoNivelExistenciaCombustibleMaestro() != null){
        		riesgoNivelExistenciaCombustibleMaestro = new MdiMaestroColumna(alertaNivelExistenciaCombustible.getIdRiesgoNivelExistenciaCombustibleMaestro());
        	}else{
        		riesgoNivelExistenciaCombustibleMaestro = null;
        	}
        	if(alertaNivelExistenciaCombustible.getIdFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro() != null){
        		frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro = new MdiMaestroColumna(alertaNivelExistenciaCombustible.getIdFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro());
        	}else{
        		frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro = null;
        	}
        	umbralSuperiorAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getUmbralSuperiorAlertaNivelExistenciaCombustible();
        	umbralInferiorAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getUmbralInferiorAlertaNivelExistenciaCombustible();
        	asuntoEmailAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getAsuntoEmailAlertaNivelExistenciaCombustible();
        	cuerpoEmailAlertaNivelExistenciaCombustible = alertaNivelExistenciaCombustible.getCuerpoEmailAlertaNivelExistenciaCombustible();
        	usuarioActualizacion = alertaNivelExistenciaCombustible.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = alertaNivelExistenciaCombustible.getTerminal();
    	}else if(transaccion.equals(ANULAR_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE)){
    		estadoAlertaNivelExistenciaCombustible = Constantes.ESTADO_INACTIVO;
    		usuarioActualizacion = alertaNivelExistenciaCombustible.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = alertaNivelExistenciaCombustible.getTerminal();
    	}
    }

    public AlertaNivelExistenciaCombustibleDTO getAlertaNivelExistenciaCombustibleDTO() {
    	AlertaNivelExistenciaCombustibleDTO alertaNivelExistenciaCombustible = new AlertaNivelExistenciaCombustibleDTO();
    	alertaNivelExistenciaCombustible.setIdAlertaNivelExistenciaCombustible(idAlertaNivelExistenciaCombustible);
    	alertaNivelExistenciaCombustible.setIdNivelExistenciaCombustible(idNivelExistenciaCombustible);
    	alertaNivelExistenciaCombustible.setEnvioActivoEmailsAlertaNivelExistenciaCombustible(envioActivoEmailsAlertaNivelExistenciaCombustible);
    	if(riesgoNivelExistenciaCombustibleMaestro != null){
    		alertaNivelExistenciaCombustible.setIdRiesgoNivelExistenciaCombustibleMaestro(riesgoNivelExistenciaCombustibleMaestro.getIdMaestroColumna());
    	}else{
    		alertaNivelExistenciaCombustible.setIdRiesgoNivelExistenciaCombustibleMaestro(null);
    	}
    	if(frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro != null){
    		alertaNivelExistenciaCombustible.setIdFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro(frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro.getIdMaestroColumna());
    		alertaNivelExistenciaCombustible.setNombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro(riesgoNivelExistenciaCombustibleMaestro.getDescripcion());
    	}else{
    		alertaNivelExistenciaCombustible.setIdFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro(null);
    		alertaNivelExistenciaCombustible.setNombreFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro("");
    	}
    	alertaNivelExistenciaCombustible.setUmbralSuperiorAlertaNivelExistenciaCombustible(umbralSuperiorAlertaNivelExistenciaCombustible);
    	alertaNivelExistenciaCombustible.setUmbralInferiorAlertaNivelExistenciaCombustible(umbralInferiorAlertaNivelExistenciaCombustible);
    	alertaNivelExistenciaCombustible.setAsuntoEmailAlertaNivelExistenciaCombustible(asuntoEmailAlertaNivelExistenciaCombustible);
    	alertaNivelExistenciaCombustible.setCuerpoEmailAlertaNivelExistenciaCombustible(cuerpoEmailAlertaNivelExistenciaCombustible);
    	alertaNivelExistenciaCombustible.setEstadoAlertaNivelExistenciaCombustible(estadoAlertaNivelExistenciaCombustible);
    	return alertaNivelExistenciaCombustible;
    }

	public Long getIdAlertaNivelExistenciaCombustible() {
		return idAlertaNivelExistenciaCombustible;
	}

	public void setIdAlertaNivelExistenciaCombustible(Long idAlertaNivelExistenciaCombustible) {
		this.idAlertaNivelExistenciaCombustible = idAlertaNivelExistenciaCombustible;
	}

	public Long getIdNivelExistenciaCombustible() {
		return idNivelExistenciaCombustible;
	}

	public void setIdNivelExistenciaCombustible(Long idNivelExistenciaCombustible) {
		this.idNivelExistenciaCombustible = idNivelExistenciaCombustible;
	}

	public MdiMaestroColumna getRiesgoNivelExistenciaCombustibleMaestro() {
		return riesgoNivelExistenciaCombustibleMaestro;
	}

	public void setRiesgoNivelExistenciaCombustibleMaestro(
			MdiMaestroColumna riesgoNivelExistenciaCombustibleMaestro) {
		this.riesgoNivelExistenciaCombustibleMaestro = riesgoNivelExistenciaCombustibleMaestro;
	}

	public String getEnvioActivoEmailsAlertaNivelExistenciaCombustible() {
		return envioActivoEmailsAlertaNivelExistenciaCombustible;
	}

	public void setEnvioActivoEmailsAlertaNivelExistenciaCombustible(
			String envioActivoEmailsAlertaNivelExistenciaCombustible) {
		this.envioActivoEmailsAlertaNivelExistenciaCombustible = envioActivoEmailsAlertaNivelExistenciaCombustible;
	}

	public MdiMaestroColumna getFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro() {
		return frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro;
	}

	public void setFrecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro(
			MdiMaestroColumna frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro) {
		this.frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro = frecuenciaEnvioEmailsAlertaNivelExistenciaCombustibleMaestro;
	}

	public BigDecimal getUmbralSuperiorAlertaNivelExistenciaCombustible() {
		return umbralSuperiorAlertaNivelExistenciaCombustible;
	}

	public void setUmbralSuperiorAlertaNivelExistenciaCombustible(
			BigDecimal umbralSuperiorAlertaNivelExistenciaCombustible) {
		this.umbralSuperiorAlertaNivelExistenciaCombustible = umbralSuperiorAlertaNivelExistenciaCombustible;
	}

	public BigDecimal getUmbralInferiorAlertaNivelExistenciaCombustible() {
		return umbralInferiorAlertaNivelExistenciaCombustible;
	}

	public void setUmbralInferiorAlertaNivelExistenciaCombustible(
			BigDecimal umbralInferiorAlertaNivelExistenciaCombustible) {
		this.umbralInferiorAlertaNivelExistenciaCombustible = umbralInferiorAlertaNivelExistenciaCombustible;
	}

	public String getAsuntoEmailAlertaNivelExistenciaCombustible() {
		return asuntoEmailAlertaNivelExistenciaCombustible;
	}

	public void setAsuntoEmailAlertaNivelExistenciaCombustible(
			String asuntoEmailAlertaNivelExistenciaCombustible) {
		this.asuntoEmailAlertaNivelExistenciaCombustible = asuntoEmailAlertaNivelExistenciaCombustible;
	}

	public String getCuerpoEmailAlertaNivelExistenciaCombustible() {
		return cuerpoEmailAlertaNivelExistenciaCombustible;
	}

	public void setCuerpoEmailAlertaNivelExistenciaCombustible(
			String cuerpoEmailAlertaNivelExistenciaCombustible) {
		this.cuerpoEmailAlertaNivelExistenciaCombustible = cuerpoEmailAlertaNivelExistenciaCombustible;
	}

	public String getEstadoAlertaNivelExistenciaCombustible() {
		return estadoAlertaNivelExistenciaCombustible;
	}

	public void setEstadoAlertaNivelExistenciaCombustible(
			String estadoAlertaNivelExistenciaCombustible) {
		this.estadoAlertaNivelExistenciaCombustible = estadoAlertaNivelExistenciaCombustible;
	}

	@Override
    public int hashCode(){
        int hash = 0;
        hash += (idAlertaNivelExistenciaCombustible!=null?idAlertaNivelExistenciaCombustible.hashCode():0);
        return hash;
    }

	@Override
    public boolean equals(Object object){
        if(!(object instanceof PghAlertaNivelExistenciaCombustible)){
            return false;
        }
        PghAlertaNivelExistenciaCombustible other = (PghAlertaNivelExistenciaCombustible)object;
        if((this.idAlertaNivelExistenciaCombustible == null && other.idAlertaNivelExistenciaCombustible != null) || (this.idAlertaNivelExistenciaCombustible != null && !this.idAlertaNivelExistenciaCombustible.equals(other.idAlertaNivelExistenciaCombustible))){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghAlertaNivelExistenciaCombustible[idAlertaNivelExistenciaCombustible=" + idAlertaNivelExistenciaCombustible + "]";
    }
    
}
