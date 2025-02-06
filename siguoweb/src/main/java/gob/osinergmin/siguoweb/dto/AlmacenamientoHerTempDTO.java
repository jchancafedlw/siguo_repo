package gob.osinergmin.siguoweb.dto;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.util.UtilComunes;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.util.CollectionUtils;

import com.fasterxml.jackson.annotation.JsonInclude;


public class AlmacenamientoHerTempDTO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	
	private Long idUnidadSupervisada;
	private Long idItem;  
	private Long idAlmacenamiento;
	private BigInteger numero;
	private BigDecimal capacidadTotal;
	private BigDecimal capacidad;
	private String numeroSerie;
	private Short anioFabricacion;
	private BigDecimal diametro;
	private Long idUnidadMedidaDiametro;
	private String unidadMedidaDiametro;
	private BigDecimal longitud;
	private Long idUnidadMedidaLongitud;
	private String unidadMedidaLongitud;
	private String color;
	private String unidadMedidad;
	private MaestroColumnaDTO idMesFabricacion;
	private String mesFabricacion;
	private Long idUbicacionTanque;
	private String ubicacionTanque;
	private String codigoUbicacionTanque;
	private String tuberiaEnterrada;
	
	private Long idUnidadMedidaCapacidad;
	private String unidadMedidaCapacidad;
    private Date fechaInstalacion;
    private String nombreFabricante;
    private Long idTipoTanque;
    private Long tipoTanque;
    private BigDecimal lado;
    private Long idUnidadLado;
    private String unidadLado;
    
    private Long idMaterial;
    private String material;
    private String espesor;
    private Long idPared;
    private String pared;
    private Long proteccionPintura;
    private Long proteccionCatodica;
    private Long proteccionRevestimiento;
    //private String proximaPruebaHermaticidad;
    private String estado;
    private MdiMaestroColumna idTipoEstado;
    private Long tipoEstado;
    
    private BigDecimal profundidad;
    private Long idUnidadProfundidad;
    private String unidadProfundidad;
    private BigDecimal ejeMayor;
    private Long idUnidadEjeMayor;
    private String unidadEjeMayor;
    private BigDecimal ejeMenor;
    private Long idUnidadEjeMenor;
    private String unidadEjeMenor;
    private BigDecimal alto;
    private Long idUnidadAlto;
    private String unidadAlto;
    private BigDecimal ancho;
    private Long idUnidadAncho;
    private String unidadAncho;
    private Long idUnidadEspesor;
    private String unidadEspesor;
    private Integer flagFinalizado;
    private String flagUltimaVersion;
    private String flagSincronizado;
    private Long idUnidadSupervisadaTemp;
    private Long idEvento;
    private Integer index;
    private Integer totalCompartimiento;
    private Long idAlmacenamientoItem;
    private String capacidadAlmacenamientoGrilla;
    private List<CompartimientoViewDTO> listaCompartimientos = new ArrayList<CompartimientoViewDTO>();
    //private Integer numTanque;
    
    private Date fechaActualizacion;
    private String usuarioActualizacion; 
    private Long tipo;
    private String sistemaRecVapores;
    private String observaciones;

    
    
    public AlmacenamientoHerTempDTO(){    	
    }
    
//    public Integer getNumTanque() {
//	return index+1;
//    }
//
//    public void setNumTanque(Integer numTanque) {
//	//do nothing this.numTanque = numTanque;
//    }
//    
    public List<CompartimientoViewDTO> getListaCompartimientos() {
	return listaCompartimientos;
    }

    public void setListaCompartimientos(
	List<CompartimientoViewDTO> listaCompartimientos) {
	this.listaCompartimientos = listaCompartimientos;
    }

	
    public Integer getNumeroCompartimientos() {		
	return listaCompartimientos.size();
    }

    public void setNumeroCompartimientos(Integer numeroCompartimientos) {    }

	public Long getIdItem() {
		return idItem;
	}

	public void setIdItem(Long idItem) {
		this.idItem = idItem;
	}

	public Long getIdAlmacenamiento() {
		return idAlmacenamiento;
	}

	public void setIdAlmacenamiento(Long idAlmacenamiento) {
		this.idAlmacenamiento = idAlmacenamiento;
	}

	public BigInteger getNumero() {
		return numero;
	}

	public void setNumero(BigInteger numero) {
		this.numero = numero;
	}

	public BigDecimal getCapacidadTotal() {
		return capacidadTotal;
	}

	public void setCapacidadTotal(BigDecimal capacidadTotal) {
		this.capacidadTotal = capacidadTotal;
	}

	public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	public Short getAnioFabricacion() {
		return anioFabricacion;
	}

	public void setAnioFabricacion(Short anioFabricacion) {
		this.anioFabricacion = anioFabricacion;
	}

	public BigDecimal getDiametro() {
		return diametro;
	}

	public void setDiametro(BigDecimal diametro) {
		this.diametro = diametro;
	}

	public Long getIdUnidadMedidaDiametro() {
		return idUnidadMedidaDiametro;
	}

	public void setIdUnidadMedidaDiametro(Long idUnidadMedidaDiametro) {
		this.idUnidadMedidaDiametro = idUnidadMedidaDiametro;
	}

	public String getUnidadMedidaDiametro() {
		return unidadMedidaDiametro;
	}

	public void setUnidadMedidaDiametro(String unidadMedidaDiametro) {
		this.unidadMedidaDiametro = unidadMedidaDiametro;
	}

	public BigDecimal getLongitud() {
		return longitud;
	}

	public void setLongitud(BigDecimal longitud) {
		this.longitud = longitud;
	}

	public Long getIdUnidadMedidaLongitud() {
		return idUnidadMedidaLongitud;
	}

	public void setIdUnidadMedidaLongitud(Long idUnidadMedidaLongitud) {
		this.idUnidadMedidaLongitud = idUnidadMedidaLongitud;
	}

	public String getUnidadMedidaLongitud() {
		return unidadMedidaLongitud;
	}

	public void setUnidadMedidaLongitud(String unidadMedidaLongitud) {
		this.unidadMedidaLongitud = unidadMedidaLongitud;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getUnidadMedidad() {
		return unidadMedidad;
	}

	public void setUnidadMedidad(String unidadMedidad) {
		this.unidadMedidad = unidadMedidad;
	}

	public MaestroColumnaDTO getIdMesFabricacion() {
		return idMesFabricacion;
	}

	public void setIdMesFabricacion(MaestroColumnaDTO idMesFabricacion) {
		this.idMesFabricacion = idMesFabricacion;
	}

	public String getMesFabricacion() {
		return mesFabricacion;
	}

	public void setMesFabricacion(String mesFabricacion) {
		this.mesFabricacion = mesFabricacion;
	}

	public Long getIdUbicacionTanque() {
		return idUbicacionTanque;
	}

	public void setIdUbicacionTanque(Long idUbicacionTanque) {
		this.idUbicacionTanque = idUbicacionTanque;
	}

	public String getUbicacionTanque() {
		return ubicacionTanque;
	}

	public void setUbicacionTanque(String ubicacionTanque) {
		this.ubicacionTanque = ubicacionTanque;
	}

	public String getCodigoUbicacionTanque() {
		return codigoUbicacionTanque;
	}

	public void setCodigoUbicacionTanque(String codigoUbicacionTanque) {
		this.codigoUbicacionTanque = codigoUbicacionTanque;
	}

	public String getTuberiaEnterrada() {
		return tuberiaEnterrada;
	}

	public void setTuberiaEnterrada(String tuberiaEnterrada) {
		this.tuberiaEnterrada = tuberiaEnterrada;
	}

	public Long getIdUnidadMedidaCapacidad() {
		return idUnidadMedidaCapacidad;
	}

	public void setIdUnidadMedidaCapacidad(Long idUnidadMedidaCapacidad) {
		this.idUnidadMedidaCapacidad = idUnidadMedidaCapacidad;
	}

	public String getUnidadMedidaCapacidad() {
		return unidadMedidaCapacidad;
	}

	public void setUnidadMedidaCapacidad(String unidadMedidaCapacidad) {
		this.unidadMedidaCapacidad = unidadMedidaCapacidad;
	}

	public Date getFechaInstalacion() {
		return fechaInstalacion;
	}

	public void setFechaInstalacion(Date fechaInstalacion) {
		this.fechaInstalacion = fechaInstalacion;
	}

	public String getNombreFabricante() {
		return nombreFabricante;
	}

	public void setNombreFabricante(String nombreFabricante) {
		this.nombreFabricante = nombreFabricante;
	}

	public Long getIdTipoTanque() {
		return idTipoTanque;
	}

	public void setIdTipoTanque(Long idTipoTanque) {
		this.idTipoTanque = idTipoTanque;
	}

	public Long getTipoTanque() {
		return tipoTanque;
	}

	public void setTipoTanque(Long tipoTanque) {
		this.tipoTanque = tipoTanque;
	}

	public BigDecimal getLado() {
		return lado;
	}

	public void setLado(BigDecimal lado) {
		this.lado = lado;
	}

	public Long getIdUnidadLado() {
		return idUnidadLado;
	}

	public void setIdUnidadLado(Long idUnidadLado) {
		this.idUnidadLado = idUnidadLado;
	}

	public String getUnidadLado() {
		return unidadLado;
	}

	public void setUnidadLado(String unidadLado) {
		this.unidadLado = unidadLado;
	}

	public Long getIdMaterial() {
		return idMaterial;
	}

	public void setIdMaterial(Long idMaterial) {
		this.idMaterial = idMaterial;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public String getEspesor() {
		return espesor;
	}

	public void setEspesor(String espesor) {
		this.espesor = espesor;
	}

	public Long getIdPared() {
		return idPared;
	}

	public void setIdPared(Long idPared) {
		this.idPared = idPared;
	}

	public String getPared() {
		return pared;
	}

	public void setPared(String pared) {
		this.pared = pared;
	}

	public Long getProteccionPintura() {
		return proteccionPintura;
	}

	public void setProteccionPintura(Long proteccionPintura) {
		this.proteccionPintura = proteccionPintura;
	}

	public Long getProteccionCatodica() {
		return proteccionCatodica;
	}

	public void setProteccionCatodica(Long proteccionCatodica) {
		this.proteccionCatodica = proteccionCatodica;
	}

	public Long getProteccionRevestimiento() {
		return proteccionRevestimiento;
	}

	public void setProteccionRevestimiento(Long proteccionRevestimiento) {
		this.proteccionRevestimiento = proteccionRevestimiento;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}


	public MdiMaestroColumna getIdTipoEstado() {
		return idTipoEstado;
	}

	public void setIdTipoEstado(MdiMaestroColumna idTipoEstado) {
		this.idTipoEstado = idTipoEstado;
	}

	public Long getTipoEstado() {
		return tipoEstado;
	}

	public void setTipoEstado(Long tipoEstado) {
		this.tipoEstado = tipoEstado;
	}

	public BigDecimal getProfundidad() {
		return profundidad;
	}

	public void setProfundidad(BigDecimal profundidad) {
		this.profundidad = profundidad;
	}

	public Long getIdUnidadProfundidad() {
		return idUnidadProfundidad;
	}

	public void setIdUnidadProfundidad(Long idUnidadProfundidad) {
		this.idUnidadProfundidad = idUnidadProfundidad;
	}

	public String getUnidadProfundidad() {
		return unidadProfundidad;
	}

	public void setUnidadProfundidad(String unidadProfundidad) {
		this.unidadProfundidad = unidadProfundidad;
	}

	public BigDecimal getEjeMayor() {
		return ejeMayor;
	}

	public void setEjeMayor(BigDecimal ejeMayor) {
		this.ejeMayor = ejeMayor;
	}

	public Long getIdUnidadEjeMayor() {
		return idUnidadEjeMayor;
	}

	public void setIdUnidadEjeMayor(Long idUnidadEjeMayor) {
		this.idUnidadEjeMayor = idUnidadEjeMayor;
	}

	public String getUnidadEjeMayor() {
		return unidadEjeMayor;
	}

	public void setUnidadEjeMayor(String unidadEjeMayor) {
		this.unidadEjeMayor = unidadEjeMayor;
	}

	public BigDecimal getEjeMenor() {
		return ejeMenor;
	}

	public void setEjeMenor(BigDecimal ejeMenor) {
		this.ejeMenor = ejeMenor;
	}

	public Long getIdUnidadEjeMenor() {
		return idUnidadEjeMenor;
	}

	public void setIdUnidadEjeMenor(Long idUnidadEjeMenor) {
		this.idUnidadEjeMenor = idUnidadEjeMenor;
	}

	public String getUnidadEjeMenor() {
		return unidadEjeMenor;
	}

	public void setUnidadEjeMenor(String unidadEjeMenor) {
		this.unidadEjeMenor = unidadEjeMenor;
	}

	public BigDecimal getAlto() {
		return alto;
	}

	public void setAlto(BigDecimal alto) {
		this.alto = alto;
	}

	public Long getIdUnidadAlto() {
		return idUnidadAlto;
	}

	public void setIdUnidadAlto(Long idUnidadAlto) {
		this.idUnidadAlto = idUnidadAlto;
	}

	public String getUnidadAlto() {
		return unidadAlto;
	}

	public void setUnidadAlto(String unidadAlto) {
		this.unidadAlto = unidadAlto;
	}

	public BigDecimal getAncho() {
		return ancho;
	}

	public void setAncho(BigDecimal ancho) {
		this.ancho = ancho;
	}

	public Long getIdUnidadAncho() {
		return idUnidadAncho;
	}

	public void setIdUnidadAncho(Long idUnidadAncho) {
		this.idUnidadAncho = idUnidadAncho;
	}

	public String getUnidadAncho() {
		return unidadAncho;
	}

	public void setUnidadAncho(String unidadAncho) {
		this.unidadAncho = unidadAncho;
	}

	public Long getIdUnidadEspesor() {
		return idUnidadEspesor;
	}

	public void setIdUnidadEspesor(Long idUnidadEspesor) {
		this.idUnidadEspesor = idUnidadEspesor;
	}

	public String getUnidadEspesor() {
		return unidadEspesor;
	}

	public void setUnidadEspesor(String unidadEspesor) {
		this.unidadEspesor = unidadEspesor;
	}

	public Integer getFlagFinalizado() {
		return flagFinalizado;
	}

	public void setFlagFinalizado(Integer flagFinalizado) {
		this.flagFinalizado = flagFinalizado;
	}

	public String getFlagUltimaVersion() {
		return flagUltimaVersion;
	}

	public void setFlagUltimaVersion(String flagUltimaVersion) {
		this.flagUltimaVersion = flagUltimaVersion;
	}

	public String getFlagSincronizado() {
		return flagSincronizado;
	}

	public void setFlagSincronizado(String flagSincronizado) {
		this.flagSincronizado = flagSincronizado;
	}

	public Long getIdUnidadSupervisadaTemp() {
		return idUnidadSupervisadaTemp;
	}

	public void setIdUnidadSupervisadaTemp(Long idUnidadSupervisadaTemp) {
		this.idUnidadSupervisadaTemp = idUnidadSupervisadaTemp;
	}

	public Long getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Long idEvento) {
		this.idEvento = idEvento;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public Integer getTotalCompartimiento() {
		return totalCompartimiento;
	}

	public void setTotalCompartimiento(Integer totalCompartimiento) {
		this.totalCompartimiento = totalCompartimiento;
	}

	public Long getIdAlmacenamientoItem() {
		return idAlmacenamientoItem;
	}

	public void setIdAlmacenamientoItem(Long idAlmacenamientoItem) {
		this.idAlmacenamientoItem = idAlmacenamientoItem;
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

	public String getCapacidadAlmacenamientoGrilla() {
		return capacidadAlmacenamientoGrilla;
	}

	public void setCapacidadAlmacenamientoGrilla(String capacidadAlmacenamientoGrilla) {
		this.capacidadAlmacenamientoGrilla = capacidadAlmacenamientoGrilla;
	}

	public BigDecimal getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(BigDecimal capacidad) {
		this.capacidad = capacidad;
	}

	public Long getTipo() {
		return tipo;
	}

	public void setTipo(Long tipo) {
		this.tipo = tipo;
	}

	public String getSistemaRecVapores() {
		return sistemaRecVapores;
	}

	public void setSistemaRecVapores(String sistemaRecVapores) {
		this.sistemaRecVapores = sistemaRecVapores;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}
	



}
