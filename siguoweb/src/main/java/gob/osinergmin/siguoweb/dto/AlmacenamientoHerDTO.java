package gob.osinergmin.siguoweb.dto;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.util.UtilComunes;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.util.CollectionUtils;

public class AlmacenamientoHerDTO {
    private Long idAlmacenamiento;
    private BigDecimal capacidadTotal;
    private BigInteger numero; //nuevo
    private String sistemaRecVapores; //nuevo
    private Long idUnidadSupervisada; //nuevo
    private Short anioFabricacion; //nuevo
    private String numeroSerie;
    private String observacion;
    private MaestroColumnaDTO idMesFabricacion = new MaestroColumnaDTO(); //nuevo
    private MaestroColumnaDTO idTipoEstado = new MaestroColumnaDTO(); //nuevo
    private String estado;    
    private Long numCompartimiento;              
    private Integer index;    
    private Long numTrazabilidad;
    private String usuarioCreacion;
    private Date fechaCreacion;
    private Long cantidadCompartimientos;
    private String capacidadAlmacenamientoGrilla;
    private BigDecimal diametro;
    private String espesor;
    private String tuberiaEnterrada;
    private Long proteccionCatodica;
    private Long proteccionPintura;
    private Long proteccionRevestimiento;
    private String nombreFabricante;
    private String mesAnioFabricacion;
    private BigDecimal longitud;
    private Long idUbicacionTanque;
    private Long idTipoTanque;
    private Long idPared;
    
    private List<CompartimientoViewDTO> listaCompartimientos = new ArrayList<CompartimientoViewDTO>();
    //private Integer numTanque;
    
    private Date fechaActualizacion;
    private String usuarioActualizacion; 
    
    public AlmacenamientoHerDTO(){    	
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

	public MaestroColumnaDTO getIdMesFabricacion() {
		return idMesFabricacion;
	}

	public void setIdMesFabricacion(MaestroColumnaDTO idMesFabricacion) {
		this.idMesFabricacion = idMesFabricacion;
	}

	public MaestroColumnaDTO getIdTipoEstado() {
		return idTipoEstado;
	}

	public void setIdTipoEstado(MaestroColumnaDTO idTipoEstado) {
		this.idTipoEstado = idTipoEstado;
	}

	public Long getCantidadCompartimientos() {
		return cantidadCompartimientos;
	}

	public void setCantidadCompartimientos(Long cantidadCompartimientos) {
		this.cantidadCompartimientos = cantidadCompartimientos;
	}

	public String getCapacidadAlmacenamientoGrilla() {
		return capacidadAlmacenamientoGrilla;
	}

	public void setCapacidadAlmacenamientoGrilla(String capacidadAlmacenamientoGrilla) {
		this.capacidadAlmacenamientoGrilla = capacidadAlmacenamientoGrilla;
	}

	public BigDecimal getDiametro() {
		return diametro;
	}

	public void setDiametro(BigDecimal diametro) {
		this.diametro = diametro;
	}

	public String getEspesor() {
		return espesor;
	}

	public void setEspesor(String string) {
		this.espesor = string;
	}

	public String getTuberiaEnterrada() {
		return tuberiaEnterrada;
	}

	public void setTuberiaEnterrada(String tuberiaEnterrada) {
		this.tuberiaEnterrada = tuberiaEnterrada;
	}

	public Long getProteccionCatodica() {
		return proteccionCatodica;
	}

	public void setProteccionCatodica(Long proteccionCatodica) {
		this.proteccionCatodica = proteccionCatodica;
	}

	public Long getProteccionPintura() {
		return proteccionPintura;
	}

	public void setProteccionPintura(Long proteccionPintura) {
		this.proteccionPintura = proteccionPintura;
	}

	public Long getProteccionRevestimiento() {
		return proteccionRevestimiento;
	}

	public void setProteccionRevestimiento(Long proteccionRevestimiento) {
		this.proteccionRevestimiento = proteccionRevestimiento;
	}

	public String getNombreFabricante() {
		return nombreFabricante;
	}

	public void setNombreFabricante(String nombreFabricante) {
		this.nombreFabricante = nombreFabricante;
	}

	public String getMesAnioFabricacion() {
		return mesAnioFabricacion;
	}

	public void setMesAnioFabricacion(String mesAnioFabricacion) {
		this.mesAnioFabricacion = mesAnioFabricacion;
	}

	public BigDecimal getLongitud() {
		return longitud;
	}

	public void setLongitud(BigDecimal longitud) {
		this.longitud = longitud;
	}

	public Long getIdUbicacionTanque() {
		return idUbicacionTanque;
	}

	public void setIdUbicacionTanque(Long idUbicacionTanque) {
		this.idUbicacionTanque = idUbicacionTanque;
	}

	public Long getIdTipoTanque() {
		return idTipoTanque;
	}

	public void setIdTipoTanque(Long idTipoTanque) {
		this.idTipoTanque = idTipoTanque;
	}

	public Long getIdPared() {
		return idPared;
	}

	public void setIdPared(Long idPared) {
		this.idPared = idPared;
	}
    
    
}
