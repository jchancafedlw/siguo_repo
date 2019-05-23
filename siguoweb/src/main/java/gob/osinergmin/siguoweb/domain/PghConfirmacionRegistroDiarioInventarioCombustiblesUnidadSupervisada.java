package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.ConsultaRicDTO;
import gob.osinergmin.siguoweb.util.Constantes;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "PGH_CONF_REG_DIA_X_UNI_SUP")
@NamedQueries({
    @NamedQuery(name = PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.FIND_ALL, query = "SELECT t FROM PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada t"),
    @NamedQuery(name = PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.GET_COUNT_RECORDS_BY_PARAMETERS, query = "SELECT COUNT(t.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) FROM PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada t " +
    																																 "WHERE (:idUnidadSupervisada IS NULL OR t.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
    																																 "AND (:codigoOsinergminUnidadSupervisada IS NULL OR t.unidadSupervisada.codigoOsinergmin = '' || :codigoOsinergminUnidadSupervisada) " +
    																																 "AND t.tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = :tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada " +
    																																 "AND (:estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada IS NULL OR t.estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = '' || :estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) "
    																																 ),
    @NamedQuery(name = PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.FIND_BY_PARAMETERS, query = "SELECT t FROM PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada t " +
    																													"WHERE (:idUnidadSupervisada IS NULL OR t.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
    																													"AND (:codigoOsinergminUnidadSupervisada IS NULL OR t.unidadSupervisada.codigoOsinergmin = '' || :codigoOsinergminUnidadSupervisada) " +
    																													"AND t.tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = :tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada " +
    																													"AND (:estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada IS NULL OR t.estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = '' || :estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) "
    																													)
    })
public class PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada extends Auditoria implements Serializable{
	
	private static final long serialVersionUID = 20190225001L;

	public static final String FIND_ALL = "PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.findAll";
	public static final String GET_COUNT_RECORDS_BY_PARAMETERS = "PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.getCountRecordsByParameters";
	public static final String FIND_BY_PARAMETERS = "PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.findByParameters";
	
	@Id
    @Column(name = "ID_CONF_REG_DIA_X_UNI_SUP", nullable = false)
    private Long idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	
    @ManyToOne
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA", nullable = false)
    private MdiUnidadSupervisada unidadSupervisada;
    
    @Column(name = "TIPO_CONFIRMACION", nullable = false, length = 6)
    private String tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    
    @Column(name = "NUMERO_CONFIRMACIONES", nullable = false)
    private Long numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    
    @Column(name = "NUMERO_CONFIR_ACUMULADAS", nullable = false)
    private Long numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    
    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	
    public PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(){
    }
    
    public PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(Long idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada){
    	this.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    }
    
    public ConsultaRicDTO getConsultaRicDTO() {
    	ConsultaRicDTO consultaRicDTO = new ConsultaRicDTO();
    	consultaRicDTO.setIdConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada);
    	if(unidadSupervisada != null){
    		consultaRicDTO.setIdUnidadSupervisada(unidadSupervisada.getIdUnidadSupervisada());
    		consultaRicDTO.setCodigoOsinergminUnidadSupervisada(unidadSupervisada.getCodigoOsinergmin());
    		consultaRicDTO.setNombreUnidadSupervisada(unidadSupervisada.getNombreUnidad());
    	}else{
    		consultaRicDTO.setIdUnidadSupervisada(null);
    		consultaRicDTO.setCodigoOsinergminUnidadSupervisada("");
    		consultaRicDTO.setNombreUnidadSupervisada("");
    	}
    	consultaRicDTO.setTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada);
    	if(tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada != null){
    		if(tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.equals(Constantes.CODIGO_TIPO_CONFIRMACION_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES_UNIDAD_SUPERVISADA_POR_HORA_CORTE)){
    			consultaRicDTO.setNombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(Constantes.NOMBRE_TIPO_CONFIRMACION_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES_UNIDAD_SUPERVISADA_POR_HORA_CORTE);
    		}else{
    			consultaRicDTO.setNombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada("");
    		}
    	}else{
    		consultaRicDTO.setNombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada("");
    	}
    	consultaRicDTO.setNumeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada(numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada);
    	consultaRicDTO.setNumeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada(numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada);
    	consultaRicDTO.setEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada);
    	if(estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada != null){
    		if(estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.equals(Constantes.ESTADO_ACTIVO)){
    			consultaRicDTO.setNombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(Constantes.NOMBRE_ESTADO_ACTIVO);
    		}else if(estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.equals(Constantes.ESTADO_INACTIVO)){
    			consultaRicDTO.setNombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(Constantes.NOMBRE_ESTADO_INACTIVO);
    		}else{
    			consultaRicDTO.setNombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada("");
    		}
    	}else{
    		consultaRicDTO.setNombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada("");
    	}
    	return consultaRicDTO;
    }

	public Long getIdConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setIdConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			Long idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public MdiUnidadSupervisada getUnidadSupervisada() {
		return unidadSupervisada;
	}

	public void setUnidadSupervisada(MdiUnidadSupervisada unidadSupervisada) {
		this.unidadSupervisada = unidadSupervisada;
	}

	public String getTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			String tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public Long getNumeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setNumeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			Long numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada = numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public Long getNumeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setNumeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			Long numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada = numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public String getEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			String estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	@Override
    public int hashCode(){
        int hash = 0;
        hash += (idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada!=null?idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.hashCode():0);
        return hash;
    }

	@Override
    public boolean equals(Object object){
        if(!(object instanceof PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada)){
            return false;
        }
        PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada other = (PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada)object;
        if((this.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada == null && other.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada != null) || (this.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada != null && !this.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada.equals(other.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada))){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada[idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada=" + idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada + "]";
    }
    
}
