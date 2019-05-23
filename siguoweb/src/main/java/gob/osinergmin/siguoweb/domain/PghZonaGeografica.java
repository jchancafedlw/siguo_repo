package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.GenericBeanDTO;
import gob.osinergmin.siguoweb.dto.ZonaGeograficaDTO;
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
@Table(name = "PGH_ZONA_GEOGRAFICA")
@NamedQueries({
    @NamedQuery(name = PghZonaGeografica.FIND_ALL, query = "SELECT t FROM PghZonaGeografica t"),
    @NamedQuery(name = PghZonaGeografica.FIND_BY_NAME, query = "SELECT t FROM PghZonaGeografica t " +
															   "WHERE t.nombreZonaGeografica = :nombreZonaGeografica "
															   ),
	@NamedQuery(name = PghZonaGeografica.FIND_BY_NAME_AND_ESTADO, query = "SELECT t FROM PghZonaGeografica t " +
																		  "WHERE (:nombreZonaGeografica IS NULL OR UPPER(CONVERT(t.nombreZonaGeografica, 'US7ASCII')) LIKE '%' || UPPER(CONVERT(:nombreZonaGeografica, 'US7ASCII')) || '%') " +
																		  "AND (:estadoZonaGeografica IS NULL OR t.estadoZonaGeografica = '' || :estadoZonaGeografica) "
																		  )
    })
public class PghZonaGeografica extends Auditoria {
	
	private static final long serialVersionUID = 1L;

	public static final String FIND_ALL = "PghZonaGeografica.findAll";
	public static final String FIND_BY_NAME = "PghZonaGeografica.findByName";
	public static final String FIND_BY_NAME_AND_ESTADO = "PghZonaGeografica.findByNameAndEstado";
	
	public static final String MODIFICAR_ZONA_GEOGRAFICA = "modificar";
	public static final String ANULAR_ZONA_GEOGRAFICA = "anular";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PGH_ZONA_GEOGRAFICA_SEQ")
    @SequenceGenerator(name = "PGH_ZONA_GEOGRAFICA_SEQ", sequenceName = "PGH_ZONA_GEOGRAFICA_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "ID_ZONA_GEOGRAFICA", nullable = false)
    private Long idZonaGeografica;
    
    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombreZonaGeografica;
    
    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estadoZonaGeografica;
    
    public PghZonaGeografica(){
    }
    
    public PghZonaGeografica(Long idZonaGeografica){
    	this.idZonaGeografica = idZonaGeografica;
    }
    
    public PghZonaGeografica(ZonaGeograficaDTO zonaGeograficaDTO){
    	nombreZonaGeografica = zonaGeograficaDTO.getNombreZonaGeografica();
    	if(zonaGeograficaDTO.getEstadoZonaGeografica() == null || zonaGeograficaDTO.getEstadoZonaGeografica().equals("")){
    		estadoZonaGeografica = Constantes.ESTADO_ACTIVO;
    	}else{
    		estadoZonaGeografica = zonaGeograficaDTO.getEstadoZonaGeografica();
    	}
    	usuarioCreacion = zonaGeograficaDTO.getUsuario();
    	fechaCreacion = new Date();;
    	terminalCreacion = zonaGeograficaDTO.getTerminal();
    }
    
    public void setUpdateData(ZonaGeograficaDTO zonaGeograficaDTO, String transaccion){
    	if(transaccion.equals(MODIFICAR_ZONA_GEOGRAFICA)){
    		nombreZonaGeografica = zonaGeograficaDTO.getNombreZonaGeografica();
    		usuarioActualizacion = zonaGeograficaDTO.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = zonaGeograficaDTO.getTerminal();
    	}else if(transaccion.equals(ANULAR_ZONA_GEOGRAFICA)){
    		estadoZonaGeografica = Constantes.ESTADO_INACTIVO;
    		usuarioActualizacion = zonaGeograficaDTO.getUsuario();
	    	fechaActualizacion = new Date();
	    	terminalActualizacion = zonaGeograficaDTO.getTerminal();
    	}
    }

    public ZonaGeograficaDTO getZonaGeograficaDTO() {
    	ZonaGeograficaDTO zonaGeograficaDTO = new ZonaGeograficaDTO();
    	zonaGeograficaDTO.setIdZonaGeografica(idZonaGeografica);
    	zonaGeograficaDTO.setEstadoZonaGeografica(estadoZonaGeografica);
    	if(estadoZonaGeografica != null){
    		if(estadoZonaGeografica.equals(Constantes.ESTADO_ACTIVO)){
    			zonaGeograficaDTO.setNombreEstadoZonaGeografica(Constantes.NOMBRE_ESTADO_ACTIVO);
    		}else if(estadoZonaGeografica.equals(Constantes.ESTADO_INACTIVO)){
    			zonaGeograficaDTO.setNombreEstadoZonaGeografica(Constantes.NOMBRE_ESTADO_INACTIVO);
    		}else{
    			zonaGeograficaDTO.setNombreEstadoZonaGeografica("");
    		}
    	}else{
    		zonaGeograficaDTO.setNombreEstadoZonaGeografica("");
    	}
    	return zonaGeograficaDTO;
    }
    
    public GenericBeanDTO getGenericBeanDTO(){
    	GenericBeanDTO genericBeanDTO = new GenericBeanDTO();
    	genericBeanDTO.setValue(idZonaGeografica.toString());
    	genericBeanDTO.setLabel(nombreZonaGeografica);
    	return genericBeanDTO;
    }

	public Long getIdZonaGeografica() {
		return idZonaGeografica;
	}

	public void setIdZonaGeografica(Long idZonaGeografica) {
		this.idZonaGeografica = idZonaGeografica;
	}

	public String getNombreZonaGeografica() {
		return nombreZonaGeografica;
	}

	public void setNombreZonaGeografica(String nombreZonaGeografica) {
		this.nombreZonaGeografica = nombreZonaGeografica;
	}

	public String getEstadoZonaGeografica() {
		return estadoZonaGeografica;
	}

	public void setEstadoZonaGeografica(String estadoZonaGeografica) {
		this.estadoZonaGeografica = estadoZonaGeografica;
	}

	@Override
    public int hashCode(){
        int hash = 0;
        hash += (idZonaGeografica!=null?idZonaGeografica.hashCode():0);
        return hash;
    }

	@Override
    public boolean equals(Object object){
        if(!(object instanceof PghZonaGeografica)){
            return false;
        }
        PghZonaGeografica other = (PghZonaGeografica)object;
        if((this.idZonaGeografica == null && other.idZonaGeografica != null) || (this.idZonaGeografica != null && !this.idZonaGeografica.equals(other.idZonaGeografica))){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghZonaGeografica[idZonaGeografica=" + idZonaGeografica + "]";
    }
    
}
