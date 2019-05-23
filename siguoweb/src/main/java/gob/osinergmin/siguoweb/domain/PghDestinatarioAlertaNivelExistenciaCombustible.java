package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.DestinatarioAlertaNivelExistenciaCombustibleDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "PGH_DEST_ALE_NIV_EXIS_COMB")
@NamedQueries({
    @NamedQuery(name = PghDestinatarioAlertaNivelExistenciaCombustible.FIND_ALL, query = "SELECT t FROM PghDestinatarioAlertaNivelExistenciaCombustible t"),
    @NamedQuery(name = PghDestinatarioAlertaNivelExistenciaCombustible.FIND_BY_UK, query = "SELECT t FROM PghDestinatarioAlertaNivelExistenciaCombustible t " +
																					       "WHERE t.idAlertaNivelExistenciaCombustible = :idAlertaNivelExistenciaCombustible " +
																					       "AND t.emailDestinatarioAlertaNivelExistenciaCombustible = :emailDestinatarioAlertaNivelExistenciaCombustible "
																					       ),
	@NamedQuery(name = PghDestinatarioAlertaNivelExistenciaCombustible.GET_ALL_BY_ALERTA_NIVEL_EXISTENCIA, query = "SELECT t FROM PghDestinatarioAlertaNivelExistenciaCombustible t " +
																										           "WHERE t.idAlertaNivelExistenciaCombustible = :idAlertaNivelExistenciaCombustible "
																										           )														       
    })
public class PghDestinatarioAlertaNivelExistenciaCombustible extends Auditoria {
	
	private static final long serialVersionUID = 1L;

	public static final String FIND_ALL = "PghDestinatarioAlertaNivelExistenciaCombustible.findAll";
	public static final String FIND_BY_UK = "PghDestinatarioAlertaNivelExistenciaCombustible.findByUk";
	public static final String GET_ALL_BY_ALERTA_NIVEL_EXISTENCIA = "PghDestinatarioAlertaNivelExistenciaCombustible.getAllByAlertaNivelExistencia";
	
	public static final String MODIFICAR_DESTINANARIO_ALERTA_NIVEL_EXISTENCIA = "modificar";
	public static final String ANULAR_DESTINANARIO_ALERTA_NIVEL_EXISTENCIA = "anular";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PGH_DEST_ALE_NIV_EXIS_COMB_SEQ")
    @SequenceGenerator(name = "PGH_DEST_ALE_NIV_EXIS_COMB_SEQ", sequenceName = "PGH_DEST_ALE_NIV_EXIS_COMB_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "ID_DEST_ALE_NIV_EXIS_COMB", nullable = false)
    private Long idDestinatarioAlertaNivelExistenciaCombustible;
    
    @Column(name = "ID_ALERTA_NIV_EXIST_COMB", nullable = false)
    private Long idAlertaNivelExistenciaCombustible;
    
    @Column(name = "EMAIL", nullable = false, length = 100)
    private String emailDestinatarioAlertaNivelExistenciaCombustible;
    
    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estadoDestinatarioAlertaNivelExistenciaCombustible;
    
    public PghDestinatarioAlertaNivelExistenciaCombustible(){
    }
    
    public PghDestinatarioAlertaNivelExistenciaCombustible(Long idDestinatarioAlertaNivelExistenciaCombustible){
    	this.idDestinatarioAlertaNivelExistenciaCombustible = idDestinatarioAlertaNivelExistenciaCombustible;
    }
    
    public PghDestinatarioAlertaNivelExistenciaCombustible(DestinatarioAlertaNivelExistenciaCombustibleDTO DestinatarioAlertaNivelExistenciaCombustible){
    	idAlertaNivelExistenciaCombustible = DestinatarioAlertaNivelExistenciaCombustible.getIdAlertaNivelExistenciaCombustible();
    	emailDestinatarioAlertaNivelExistenciaCombustible = DestinatarioAlertaNivelExistenciaCombustible.getEmailDestinatarioAlertaNivelExistenciaCombustible();
    	if(DestinatarioAlertaNivelExistenciaCombustible.getEstadoDestinatarioAlertaNivelExistenciaCombustible() == null || DestinatarioAlertaNivelExistenciaCombustible.getEstadoDestinatarioAlertaNivelExistenciaCombustible().equals("")){
    		estadoDestinatarioAlertaNivelExistenciaCombustible = Constantes.ESTADO_ACTIVO;
    	}else{
    		estadoDestinatarioAlertaNivelExistenciaCombustible = DestinatarioAlertaNivelExistenciaCombustible.getEstadoDestinatarioAlertaNivelExistenciaCombustible();
    	}
    	usuarioCreacion = DestinatarioAlertaNivelExistenciaCombustible.getUsuario();
    	fechaCreacion = new Date();;
    	terminalCreacion = DestinatarioAlertaNivelExistenciaCombustible.getTerminal();
    }
    
    public void setUpdateData(DestinatarioAlertaNivelExistenciaCombustibleDTO DestinatarioAlertaNivelExistenciaCombustible, String transaccion){
    	if(transaccion.equals(MODIFICAR_DESTINANARIO_ALERTA_NIVEL_EXISTENCIA)){
    		idAlertaNivelExistenciaCombustible = DestinatarioAlertaNivelExistenciaCombustible.getIdAlertaNivelExistenciaCombustible();
        	emailDestinatarioAlertaNivelExistenciaCombustible = DestinatarioAlertaNivelExistenciaCombustible.getEmailDestinatarioAlertaNivelExistenciaCombustible();
        	usuarioActualizacion = DestinatarioAlertaNivelExistenciaCombustible.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = DestinatarioAlertaNivelExistenciaCombustible.getTerminal();
    	}else if(transaccion.equals(ANULAR_DESTINANARIO_ALERTA_NIVEL_EXISTENCIA)){
    		estadoDestinatarioAlertaNivelExistenciaCombustible = Constantes.ESTADO_INACTIVO;
    		usuarioActualizacion = DestinatarioAlertaNivelExistenciaCombustible.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = DestinatarioAlertaNivelExistenciaCombustible.getTerminal();
    	}
    }

    public DestinatarioAlertaNivelExistenciaCombustibleDTO getDestinatarioAlertaNivelExistenciaCombustibleDTO() {
    	DestinatarioAlertaNivelExistenciaCombustibleDTO DestinatarioAlertaNivelExistenciaCombustible = new DestinatarioAlertaNivelExistenciaCombustibleDTO();
    	DestinatarioAlertaNivelExistenciaCombustible.setIdDestinatarioAlertaNivelExistenciaCombustible(idDestinatarioAlertaNivelExistenciaCombustible);
    	DestinatarioAlertaNivelExistenciaCombustible.setIdAlertaNivelExistenciaCombustible(idAlertaNivelExistenciaCombustible);
    	DestinatarioAlertaNivelExistenciaCombustible.setEmailDestinatarioAlertaNivelExistenciaCombustible(emailDestinatarioAlertaNivelExistenciaCombustible);
    	DestinatarioAlertaNivelExistenciaCombustible.setEstadoDestinatarioAlertaNivelExistenciaCombustible(estadoDestinatarioAlertaNivelExistenciaCombustible);
    	return DestinatarioAlertaNivelExistenciaCombustible;
    }

	public Long getIdDestinatarioAlertaNivelExistenciaCombustible() {
		return idDestinatarioAlertaNivelExistenciaCombustible;
	}

	public void setIdDestinatarioAlertaNivelExistenciaCombustible(Long idDestinatarioAlertaNivelExistenciaCombustible) {
		this.idDestinatarioAlertaNivelExistenciaCombustible = idDestinatarioAlertaNivelExistenciaCombustible;
	}

	public Long getIdAlertaNivelExistenciaCombustible() {
		return idAlertaNivelExistenciaCombustible;
	}

	public void setIdAlertaNivelExistenciaCombustible(
			Long idAlertaNivelExistenciaCombustible) {
		this.idAlertaNivelExistenciaCombustible = idAlertaNivelExistenciaCombustible;
	}

	public String getEmailDestinatarioAlertaNivelExistenciaCombustible() {
		return emailDestinatarioAlertaNivelExistenciaCombustible;
	}

	public void setEmailDestinatarioAlertaNivelExistenciaCombustible(
			String emailDestinatarioAlertaNivelExistenciaCombustible) {
		this.emailDestinatarioAlertaNivelExistenciaCombustible = emailDestinatarioAlertaNivelExistenciaCombustible;
	}

	public String getEstadoDestinatarioAlertaNivelExistenciaCombustible() {
		return estadoDestinatarioAlertaNivelExistenciaCombustible;
	}

	public void setEstadoDestinatarioAlertaNivelExistenciaCombustible(
			String estadoDestinatarioAlertaNivelExistenciaCombustible) {
		this.estadoDestinatarioAlertaNivelExistenciaCombustible = estadoDestinatarioAlertaNivelExistenciaCombustible;
	}

	@Override
    public int hashCode(){
        int hash = 0;
        hash += (idDestinatarioAlertaNivelExistenciaCombustible!=null?idDestinatarioAlertaNivelExistenciaCombustible.hashCode():0);
        return hash;
    }

	@Override
    public boolean equals(Object object){
        if(!(object instanceof PghDestinatarioAlertaNivelExistenciaCombustible)){
            return false;
        }
        PghDestinatarioAlertaNivelExistenciaCombustible other = (PghDestinatarioAlertaNivelExistenciaCombustible)object;
        if((this.idDestinatarioAlertaNivelExistenciaCombustible == null && other.idDestinatarioAlertaNivelExistenciaCombustible != null) || (this.idDestinatarioAlertaNivelExistenciaCombustible != null && !this.idDestinatarioAlertaNivelExistenciaCombustible.equals(other.idDestinatarioAlertaNivelExistenciaCombustible))){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghDestinatarioAlertaNivelExistenciaCombustible[idDestinatarioAlertaNivelExistenciaCombustible=" + idDestinatarioAlertaNivelExistenciaCombustible + "]";
    }
    
}
