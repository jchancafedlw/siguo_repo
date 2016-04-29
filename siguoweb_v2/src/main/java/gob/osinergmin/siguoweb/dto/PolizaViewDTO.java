package gob.osinergmin.siguoweb.dto;

import gob.osinergmin.siguoweb.util.UtilComunes;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PolizaViewDTO {

    private Long idPoliza;
    private MaestroColumnaViewDTO moneda = new MaestroColumnaViewDTO();
    private MaestroColumnaViewDTO aseguradora = new MaestroColumnaViewDTO();
    private String segundoNombreBroker;
    private MaestroColumnaViewDTO tipoPoliza = new MaestroColumnaViewDTO();
    private String apellidoPaternoBroker;
    private String numeroPoliza;
    private String apellidoMaternoBroker;
    private Float montoCobertura;
    private String primerNombreBroker;
    private Date fechaInicio;
    private Date fechaFin;
    private String telefonoContacto;
    private String telefonoPersonal;
    private String telefonoEmergencia;
    private String correoElectronico;
    private BigDecimal valorUit;
    private String observaciones;
    private String estado;
    private MaestroColumnaViewDTO estadoProceso = new MaestroColumnaViewDTO();
    private Long idUnidadSupervisada;
    private Long idSupervisoraEmpresa;
    private Long idLocador;
    private String certificadoPoliza;
    private Integer index;              
    
    private String descripcionMontoCobertura;
    private String descripcionFechaPoliza;
    private String descripcionValorUit;
    
    private String usuarioCreacion;
    private Date fechaCreacion;
    private Long numTrazabilidad;    
    //private String montoAsString;
   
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
    
    public String getDescripcionMontoCobertura() {
	String simboloMoneda;
	if(moneda.getIdMaestroColumna() == 614L){
	    simboloMoneda = "S/. ";
	}else{
	    simboloMoneda = "$ ";
	}
	return simboloMoneda + montoCobertura;
    }

    public void setDescripcionMontoCobertura(String descripcionMontoCobertura) {
	this.descripcionMontoCobertura = descripcionMontoCobertura;
    }

    public String getDescripcionFechaPoliza() {
	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy ");
	return formatoDeFecha.format(fechaInicio) + " - " + formatoDeFecha.format(fechaFin);
    }

    public void setDescripcionFechaPoliza(String descripcionFechaPoliza) {
	this.descripcionFechaPoliza = descripcionFechaPoliza;
    }
    
    public String getDescripcionValorUit() {
	return valorUit + " UIT";
        //return descripcionValorUit;
    }

    public void setDescripcionValorUit(String descripcionValorUit) {
        this.descripcionValorUit = descripcionValorUit;
    }

	public String getMontoAsString() {
		if(montoCobertura!=null){
			return UtilComunes.formatCapacidad(new BigDecimal(montoCobertura));
		}
		return "";			
	}

	public void setMontoAsString(String montoAsString) {
		//this.montoAsString = montoAsString; do nothing
	}

	public PolizaViewDTO(){    	
    }
	
	public String getCertificadoPoliza() {
		return certificadoPoliza;
	}

	public void setCertificadoPoliza(String certificadoPoliza) {
		this.certificadoPoliza = certificadoPoliza;
	}

	public Long getIdPoliza() {
		return idPoliza;
	}

	public void setIdPoliza(Long idPoliza) {
		this.idPoliza = idPoliza;
	}

	public MaestroColumnaViewDTO getMoneda() {
		return moneda;
	}

	public void setMoneda(MaestroColumnaViewDTO moneda) {
		this.moneda = moneda;
	}

	public MaestroColumnaViewDTO getAseguradora() {
		return aseguradora;
	}

	public void setAseguradora(MaestroColumnaViewDTO aseguradora) {
		this.aseguradora = aseguradora;
	}

	public String getSegundoNombreBroker() {
		return segundoNombreBroker;
	}

	public void setSegundoNombreBroker(String segundoNombreBroker) {
		this.segundoNombreBroker = segundoNombreBroker;
	}

	public MaestroColumnaViewDTO getTipoPoliza() {
		return tipoPoliza;
	}

	public void setTipoPoliza(MaestroColumnaViewDTO tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}

	public String getApellidoPaternoBroker() {
		return apellidoPaternoBroker;
	}

	public void setApellidoPaternoBroker(String apellidoPaternoBroker) {
		this.apellidoPaternoBroker = apellidoPaternoBroker;
	}

	public String getNumeroPoliza() {
		return numeroPoliza;
	}

	public void setNumeroPoliza(String numeroPoliza) {
		this.numeroPoliza = numeroPoliza;
	}

	public String getApellidoMaternoBroker() {
		return apellidoMaternoBroker;
	}

	public void setApellidoMaternoBroker(String apellidoMaternoBroker) {
		this.apellidoMaternoBroker = apellidoMaternoBroker;
	}

	public Float getMontoCobertura() {
		return montoCobertura;
	}

	public void setMontoCobertura(Float montoCobertura) {
		this.montoCobertura = montoCobertura;
	}

	public String getPrimerNombreBroker() {
		return primerNombreBroker;
	}

	public void setPrimerNombreBroker(String primerNombreBroker) {
		this.primerNombreBroker = primerNombreBroker;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getTelefonoContacto() {
		return telefonoContacto;
	}

	public void setTelefonoContacto(String telefonoContacto) {
		this.telefonoContacto = telefonoContacto;
	}

	public String getTelefonoPersonal() {
		return telefonoPersonal;
	}

	public void setTelefonoPersonal(String telefonoPersonal) {
		this.telefonoPersonal = telefonoPersonal;
	}

	public String getTelefonoEmergencia() {
		return telefonoEmergencia;
	}

	public void setTelefonoEmergencia(String telefonoEmergencia) {
		this.telefonoEmergencia = telefonoEmergencia;
	}

	public String getCorreoElectronico() {
		return correoElectronico;
	}

	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}

	public BigDecimal getValorUit() {
		return valorUit;
	}

	public void setValorUit(BigDecimal valorUit) {
		this.valorUit = valorUit;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public MaestroColumnaViewDTO getEstadoProceso() {
		return estadoProceso;
	}

	public void setEstadoProceso(MaestroColumnaViewDTO estadoProceso) {
		this.estadoProceso = estadoProceso;
	}

	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public Long getIdSupervisoraEmpresa() {
		return idSupervisoraEmpresa;
	}

	public void setIdSupervisoraEmpresa(Long idSupervisoraEmpresa) {
		this.idSupervisoraEmpresa = idSupervisoraEmpresa;
	}

	public Long getIdLocador() {
		return idLocador;
	}

	public void setIdLocador(Long idLocador) {
		this.idLocador = idLocador;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public Long getNumTrazabilidad() {
	    return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
	    this.numTrazabilidad = numTrazabilidad;
	}
    
    
//    private String nroPoliza;
//    private String certificadoPoliza;
//    private Date fechaInicio;
//    private Date fechaFin;
////    private Long montoCobertura;
////    private Long montoUIT;
////    private Long montoAseguradora;
//    
//    private Date fechaCreacion;
//    private String usuarioCreacion;
//    
//    
//    
//    
//    private Float montoCobertura;
//    
//    private String activo;
//    
//    private String nombreMoneda;
//    private String nombreAseguradora;
//    private String nombreTipo;
//    private String fechaPoliza;
//    private String montoCoberturaMoneda;
//    private String montoUITMoneda;
//    private String montoAseguradoraMoneda;
          
    
       

	

//	public Integer getIndex() {
//		return index;
//	}
//
//	public void setIndex(Integer index) {
//		this.index = index;
//	}
//	
//	public String getActivo() {
//		return activo;
//	}
//
//	public void setActivo(String activo) {
//		this.activo = activo;
//	}
//	
//
//    public Long getIdPoliza() {
//	return idPoliza;
//    }
//
//    public void setIdPoliza(Long idPoliza) {
//	this.idPoliza = idPoliza;
//    }
//
//    public String getNroPoliza() {
//	return nroPoliza;
//    }
//
//    public void setNroPoliza(String nroPoliza) {
//	this.nroPoliza = nroPoliza;
//    }
//
//    public String getCertificadoPoliza() {
//	return certificadoPoliza;
//    }
//
//    public void setCertificadoPoliza(String certificadoPoliza) {
//	this.certificadoPoliza = certificadoPoliza;
//    }
//
//    public Date getFechaInicio() {
//	return fechaInicio;
//    }
//
//    public void setFechaInicio(Date fechaInicio) {
//	this.fechaInicio = fechaInicio;
//    }
//
//    public Date getFechaFin() {
//	return fechaFin;
//    }
//
//    public void setFechaFin(Date fechaFin) {
//	this.fechaFin = fechaFin;
//    }
//
//    public String getNombreAseguradora() {
//	return nombreAseguradora;
//    }
//
//    public void setNombreAseguradora(String nombreAseguradora) {
//	this.nombreAseguradora = nombreAseguradora;
//    }
//
//    public String getNombreTipo() {
//	return nombreTipo;
//    }
//
//    public void setNombreTipo(String nombreTipo) {
//	this.nombreTipo = nombreTipo;
//    }
//
//    public String getFechaPoliza() {
//	SimpleDateFormat formatoDeFecha = new SimpleDateFormat("dd/MM/yyyy");
//	return formatoDeFecha.format(fechaInicio) + " -  " + formatoDeFecha.format(fechaFin);
//    }
//
//    public void setFechaPoliza(String fechaPoliza) {
//	this.fechaPoliza = fechaPoliza;
//    }
//
//    public Long getMontoCobertura() {
//        return montoCobertura;
//    }
//
//    public void setMontoCobertura(Long montoCobertura) {
//        this.montoCobertura = montoCobertura;
//    }
//
//    public Long getMontoUIT() {
//        return montoUIT;
//    }
//
//    public void setMontoUIT(Long montoUIT) {
//        this.montoUIT = montoUIT;
//    }
//
//    public Long getMontoAseguradora() {
//        return montoAseguradora;
//    }
//
//    public void setMontoAseguradora(Long montoAseguradora) {
//        this.montoAseguradora = montoAseguradora;
//    }
//
//    public String getNombreMoneda() {
//        return nombreMoneda;
//    }
//
//    public void setNombreMoneda(String nombreMoneda) {
//        this.nombreMoneda = nombreMoneda;
//    }
//
//    public String getMontoCoberturaMoneda() {
//	String strNumero = UtilComunes.formatroNumero(montoCobertura, UtilComunes.FORMATO_NUMERO);
//	return "S/. "+strNumero;
//        //return montoCobertura + " " + nombreMoneda;
//    }
//
//    public void setMontoCoberturaMoneda(String montoCoberturaMoneda) {
//        this.montoCoberturaMoneda = montoCoberturaMoneda;
//    }
//
//    public String getMontoUITMoneda() {
//        return montoUIT + " UIT";
//    }
//
//    public void setMontoUITMoneda(String montoUITMoneda) {
//        this.montoUITMoneda = montoUITMoneda;
//    }
//
//    public String getMontoAseguradoraMoneda() {
//	String strNumero = UtilComunes.formatroNumero(montoAseguradora, UtilComunes.FORMATO_NUMERO);
//	return "S/. "+strNumero;
////        return montoAseguradora + " " + nombreMoneda;
//    }
//
//    public void setMontoAseguradoraMoneda(String montoAseguradoraMoneda) {
//        this.montoAseguradoraMoneda = montoAseguradoraMoneda;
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
