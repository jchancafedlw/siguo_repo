package gob.osinergmin.siguoweb.dto;
import gob.osinergmin.siguoweb.util.UtilComunes;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.util.CollectionUtils;

public class AlmacenamientoViewDTO {
    private Long idAlmacenamiento;
    private BigDecimal capacidadTotal;
    private BigInteger numero; //nuevo
    private String sistemaRecVapores; //nuevo
    private Long idUnidadSupervisada; //nuevo
    private UnidadMedidaViewDTO unidadMedida = new UnidadMedidaViewDTO(); //nuevo
    private Short anioFabricacion; //nuevo
    private String numeroSerie;
    private String observacion;
    private MaestroColumnaViewDTO tipo = new MaestroColumnaViewDTO(); //nuevo
    private String estado;    
    private Long numCompartimiento;              
    private Integer index;    
    private Long numTrazabilidad;
    private String usuarioCreacion;
    private Date fechaCreacion;
    
    private List<CompartimientoViewDTO> listaCompartimientos = new ArrayList<CompartimientoViewDTO>();
    //private Integer numTanque;
    
    private Date fechaActualizacion;
    private String usuarioActualizacion; 
    
    public AlmacenamientoViewDTO(){    	
    }
    
    public Integer getNumTanque() {
	return index+1;
    }

    public void setNumTanque(Integer numTanque) {
	//do nothing this.numTanque = numTanque;
    }
    
    public List<CompartimientoViewDTO> getListaCompartimientos() {
	return listaCompartimientos;
    }

    public void setListaCompartimientos(
	List<CompartimientoViewDTO> listaCompartimientos) {
	this.listaCompartimientos = listaCompartimientos;
    }

    public Long getIdAlmacenamiento() {
	return idAlmacenamiento;
    }

    public void setIdAlmacenamiento(Long idAlmacenamiento) {
	this.idAlmacenamiento = idAlmacenamiento;
    }

    public BigDecimal getCapacidadTotal() {
	return capacidadTotal;
    }

    public void setCapacidadTotal(BigDecimal capacidadTotal) {
	this.capacidadTotal = capacidadTotal;
    }

    public BigInteger getNumero() {
	return numero;
    }

    public void setNumero(BigInteger numero) {
	this.numero = numero;
    }

    public String getSistemaRecVapores() {
	return sistemaRecVapores;
    }

    public void setSistemaRecVapores(String sistemaRecVapores) {
	this.sistemaRecVapores = sistemaRecVapores;
    }

    public Long getIdUnidadSupervisada() {
	return idUnidadSupervisada;
    }

    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
	this.idUnidadSupervisada = idUnidadSupervisada;
    }

    public UnidadMedidaViewDTO getUnidadMedida() {
	return unidadMedida;
    }

    public void setUnidadMedida(UnidadMedidaViewDTO unidadMedida) {
	this.unidadMedida = unidadMedida;
    }

    public Short getAnioFabricacion() {
	return anioFabricacion;
    }

    public void setAnioFabricacion(Short anioFabricacion) {
	this.anioFabricacion = anioFabricacion;
    }

    public String getNumeroSerie() {
	return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
	this.numeroSerie = numeroSerie;
    }

    public String getObservacion() {
	return observacion;
    }

    public void setObservacion(String observacion) {
	this.observacion = observacion;
    }

    public String getEstado() {
	return estado;
    }

    public void setEstado(String estado) {
	this.estado = estado;
    }

    public MaestroColumnaViewDTO getTipo() {
	return tipo;
    }

    public void setTipo(MaestroColumnaViewDTO tipo) {
	this.tipo = tipo;
    }

    public Long getNumCompartimiento() {
	return numCompartimiento;
    }

    public void setNumCompartimiento(Long numCompartimiento) {
	this.numCompartimiento = numCompartimiento;
    }

    public Integer getIndex() {
	return index;
    }

    public void setIndex(Integer index) {
	this.index = index;
    }        
	
    public String getDescripcionCapacidadTotal() {
	String capacidad = "";
	if(unidadMedida==null || unidadMedida.getIdUnidadMedida()==null){
	    return capacidad;
	}
	if (capacidadTotal != null) {
	    capacidad =  UtilComunes.formatCapacidad(capacidadTotal) + " " + unidadMedida.getNombreLargo();
	}else{
	    capacidad = "0" + " " + unidadMedida.getNombreLargo();
	}
		return capacidad;
	}
	
    public Date getFechaActualizacion() {
	return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
	this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
	return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
	this.usuarioActualizacion = usuarioActualizacion;
    }

    public void setDescripcionCapacidadTotal(String sdct){
		//do nothing
    }
	
    public Integer getNumeroCompartimientos() {		
	return listaCompartimientos.size();
    }

    public void setNumeroCompartimientos(Integer numeroCompartimientos) {
	//do nothing
    }

    public Long getNumTrazabilidad() {
	return numTrazabilidad;
    }

    public void setNumTrazabilidad(Long numTrazabilidad) {
	this.numTrazabilidad = numTrazabilidad;
    }

    public String getUsuarioCreacion() {
	return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
	this.usuarioCreacion = usuarioCreacion;
    }

    public Date getFechaCreacion() {
	return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
	this.fechaCreacion = fechaCreacion;
    }
    
//    private Date fechaFabricacion;
    
//    private String nombreTipoAlmacenamiento;
//    private String nombreUnidadMedidad;
//    private Date fechaRegistro;
//    
//    private Integer indice;
//    private Integer numeroCompartimientos;
//    private Date fechaCreacion;
//    private String usuarioCreacion;
//    
//    private String descripcionCapacidadTotal;    	
//	private Long numTrazabilidad;    

//    public Long getNumTrazabilidad() {
//		return numTrazabilidad;
//	}
//
//	public void setNumTrazabilidad(Long numTrazabilidad) {
//		this.numTrazabilidad = numTrazabilidad;
//	}
//    
//    
//    public Long getNumCompartimiento() {
//		return numCompartimiento;
//	}
//
//	public void setNumCompartimiento(Long numCompartimiento) {
//		this.numCompartimiento = numCompartimiento;
//	}
//    
//    public String getDescripcionCapacidadTotal() {
//	String capacidad = "";
//	if(capacidadTotal != null){
//	    capacidad = capacidadTotal.toString() +" "+ nombreUnidadMedidad;
//	}
//        return capacidad; 
//    }
//
//    public void setDescripcionCapacidadTotal(String descripcionCapacidadTotal) {
//        this.descripcionCapacidadTotal = descripcionCapacidadTotal;
//    }
//
//    public String getObservacion() {
//        return observacion;
//    }
//
//    public void setObservacion(String observacion) {
//        this.observacion = observacion;
//    }
//
//    public Long getIdAlmacenamiento() {
//	return idAlmacenamiento;
//    }
//
//    public void setIdAlmacenamiento(Long idAlmacenamiento) {
//	this.idAlmacenamiento = idAlmacenamiento;
//    }
//
//    public BigDecimal getCapacidadTotal() {
//	return capacidadTotal;
//    }
//
//    public void setCapacidadTotal(BigDecimal capacidadTotal) {
//	this.capacidadTotal = capacidadTotal;
//    }
//
//    public Date getFechaFabricacion() {
//	return fechaFabricacion;
//    }
//
//    public void setFechaFabricacion(Date fechaFabricacion) {
//	this.fechaFabricacion = fechaFabricacion;
//    }
//
//    public String getNumeroSerie() {
//	return numeroSerie;
//    }
//
//    public void setNumeroSerie(String numeroSerie) {
//	this.numeroSerie = numeroSerie;
//    }
//
//    public String getNombreTipoAlmacenamiento() {
//	return nombreTipoAlmacenamiento;
//    }
//
//    public void setNombreTipoAlmacenamiento(String nombreTipoAlmacenamiento) {
//	this.nombreTipoAlmacenamiento = nombreTipoAlmacenamiento;
//    }
//
//    public String getNombreUnidadMedidad() {
//	return nombreUnidadMedidad;
//    }
//
//    public void setNombreUnidadMedidad(String nombreUnidadMedidad) {
//	this.nombreUnidadMedidad = nombreUnidadMedidad;
//    }
//
//    public Date getFechaRegistro() {
//	return fechaRegistro;
//    }
//
//    public void setFechaRegistro(Date fechaRegistro) {
//	this.fechaRegistro = fechaRegistro;
//    }
//
//    public Integer getIndice() {
//        return indice;
//    }
//
//    public void setIndice(Integer indice) {
//        this.indice = indice;
//    }
//
//    public Integer getNumeroCompartimientos() {
//        return numeroCompartimientos;
//    }
//
//    public void setNumeroCompartimientos(Integer numeroCompartimientos) {
//        this.numeroCompartimientos = numeroCompartimientos;
//    }
//
//    public Date getFechaCreacion() {
//        return fechaCreacion;
//    }
//
//    public void setFechaCreacion(Date fechaCreacion) {
//        this.fechaCreacion = fechaCreacion;
//    }
//
//    public String getUsuarioCreacion() {
//        return usuarioCreacion;
//    }
//
//    public void setUsuarioCreacion(String usuarioCreacion) {
//        this.usuarioCreacion = usuarioCreacion;
//    }
//    
}
