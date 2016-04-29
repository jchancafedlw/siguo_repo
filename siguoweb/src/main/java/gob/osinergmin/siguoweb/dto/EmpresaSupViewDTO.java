package gob.osinergmin.siguoweb.dto;

import gob.osinergmin.siguoweb.util.StringUtil;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.util.Date;


/**
 * Clase de dto web.
 * @author Erick Ortiz
 * @version 1.0
 */
public class EmpresaSupViewDTO {
	private Long idEmpresaSupervisada;
	private String razonSocial;
	private String nroIdentificacion;
	private String nombreComercial;
	private String apellidoPaterno;
	private String apellidoMaterno;
	private String telefono;
	private String nombre;	
//	private String ciiuPrincipal;
	private MaestroColumnaViewDTO ciiuPrincipal = new MaestroColumnaViewDTO();
	private String flagBandera;
	private MaestroColumnaViewDTO tipoDocumentoIdentidad = new MaestroColumnaViewDTO();
	private String naturaleza;  //N natural, J jurídica
	private String origenInformacion;
	private Long codigoEmpresa;
	private String ruc;
	private String utm;
	private String nombreCorto;	
	private String estado;	
	//adicionales
	private String codigoYNumeroIdentificacion;
	private String razonSocialYNombreCompleto;
	private String descripcionTipoEmpresa;
	private Integer index;
	private Date fechaCreacion;
	private String usuarioCreacion;
	private Long numtrazabilidad;
	//private String editable;

	//campos adicionales solo sunat
	private String tipoContribuyente;
	private String fechaInscripcion;
	private String fechaInicioActividades;
	private String condicionContribuyente;	
	
	private String codigoCiuuSunat;
	
	private String codigoYDescCiiu;

	public EmpresaSupViewDTO(){		
	}

	public String getCodigoYNumeroIdentificacion() {
		String retorno = (tipoDocumentoIdentidad != null ? tipoDocumentoIdentidad.getCodigo() : "") +" - " + nroIdentificacion;		
		//return codigoTipoIdentificacion + " - " + empresa.getNumeroIdentificacion();		
		return retorno;
	}

	public void setCodigoYNumeroIdentificacion(String codigoYNumeroIdentificacion) {
		//do nothing
		//this.codigoYNumeroIdentificacion = codigoYNumeroIdentificacion;
	}

	public String getRazonSocialYNombreCompleto() {
		if(razonSocial!= null && razonSocial.trim().length() > 0){
			return razonSocial.toUpperCase();
		}else{
			String retorno = ((apellidoPaterno!=null) ? apellidoPaterno.toUpperCase() : "" ) + " " +
							 ((apellidoMaterno!=null) ? apellidoMaterno.toUpperCase() : "" )+ " " +
							 ((nombre!=null) ? nombre.toUpperCase() : "" );						
			return retorno;//apellidoPaterno + " " + apellidoMaterno + " " + nombre;
		}
		//return razonSocialYNombreCompleto;
	}

	public void setRazonSocialYNombreCompleto(String razonSocialYNombreCompleto) {
		//do nothing
		//this.razonSocialYNombreCompleto = razonSocialYNombreCompleto;		
	}

	public String getDescripcionTipoEmpresa() {
		return descripcionTipoEmpresa;
	}

	public void setDescripcionTipoEmpresa(String descripcionTipoEmpresa) {
		this.descripcionTipoEmpresa = descripcionTipoEmpresa;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}

	public Long getNumtrazabilidad() {
		return numtrazabilidad;
	}

	public void setNumtrazabilidad(Long numtrazabilidad) {
		this.numtrazabilidad = numtrazabilidad;
	}

	public Long getIdEmpresaSupervisada() {
		return idEmpresaSupervisada;
	}

	public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
		this.idEmpresaSupervisada = idEmpresaSupervisada;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public String getNroIdentificacion() {
		return nroIdentificacion;
	}

	public void setNroIdentificacion(String nroIdentificacion) {
		this.nroIdentificacion = nroIdentificacion;
	}

	public String getNombreComercial() {
		return nombreComercial;
	}

	public void setNombreComercial(String nombreComercial) {
		this.nombreComercial = nombreComercial;
	}

	public String getApellidoPaterno() {
		return apellidoPaterno;
	}

	public void setApellidoPaterno(String apellidoPaterno) {
		this.apellidoPaterno = apellidoPaterno;
	}

	public String getApellidoMaterno() {
		return apellidoMaterno;
	}

	public void setApellidoMaterno(String apellidoMaterno) {
		this.apellidoMaterno = apellidoMaterno;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public MaestroColumnaViewDTO getCiiuPrincipal() {
		return ciiuPrincipal;
	}

	public void setCiiuPrincipal(MaestroColumnaViewDTO ciiuPrincipal) {
		this.ciiuPrincipal = ciiuPrincipal;
	}

	public String getFlagBandera() {
		return flagBandera;
	}

	public void setFlagBandera(String flagBandera) {
		this.flagBandera = flagBandera;
	}

	public MaestroColumnaViewDTO getTipoDocumentoIdentidad() {
		return tipoDocumentoIdentidad;
	}

	public void setTipoDocumentoIdentidad(MaestroColumnaViewDTO tipoDocumentoIdentidad) {
		this.tipoDocumentoIdentidad = tipoDocumentoIdentidad;
	}

	public String getNaturaleza() {
		return naturaleza;
	}

	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}

	public String getOrigenInformacion() {
		return origenInformacion;
	}

	public void setOrigenInformacion(String origenInformacion) {
		this.origenInformacion = origenInformacion;
	}

	public Long getCodigoEmpresa() {
		return codigoEmpresa;
	}

	public void setCodigoEmpresa(Long codigoEmpresa) {
		this.codigoEmpresa = codigoEmpresa;
	}

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public String getUtm() {
		return utm;
	}

	public void setUtm(String utm) {
		this.utm = utm;
	}

	public String getNombreCorto() {
		return nombreCorto;
	}

	public void setNombreCorto(String nombreCorto) {
		this.nombreCorto = nombreCorto;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	public String getEditable() {
		if(Constantes.TIPO_ORIGEN_MANUAL.equals(origenInformacion)){
			return "1";
		}else{
			return "0";
		}
	}

	public void setEditable(String editable) {
		//do nothing
	}
	
	
	public String getTipoContribuyente() {
		return tipoContribuyente;
	}

	public void setTipoContribuyente(String tipoContribuyente) {
		this.tipoContribuyente = tipoContribuyente;
	}

	public String getFechaInscripcion() {
		return fechaInscripcion;
	}

	public void setFechaInscripcion(String fechaInscripcion) {
		this.fechaInscripcion = fechaInscripcion;
	}

	public String getFechaInicioActividades() {
		return fechaInicioActividades;
	}

	public void setFechaInicioActividades(String fechaInicioActividades) {
		this.fechaInicioActividades = fechaInicioActividades;
	}

	public String getCondicionContribuyente() {
		return condicionContribuyente;
	}

	public void setCondicionContribuyente(String condicionContribuyente) {
		this.condicionContribuyente = condicionContribuyente;
	}
	
	public String getCodigoCiuuSunat() {
		return codigoCiuuSunat;
	}

	public void setCodigoCiuuSunat(String codigoCiuuSunat) {
		this.codigoCiuuSunat = codigoCiuuSunat;
	}
	
	public String getCodigoYDescCiiu() {
		if(ciiuPrincipal!=null && !StringUtil.isEmpty(ciiuPrincipal.getCodigo()) && !StringUtil.isEmpty(ciiuPrincipal.getDescripcion())){
			return ciiuPrincipal.getCodigo() + "-" + ciiuPrincipal.getDescripcion();
		}
		return null;		
	}

	public void setCodigoYDescCiiu(String codigoYDescCiiu) {
		this.codigoYDescCiiu = codigoYDescCiiu;
	}

//	public MaestroColumnaDTO getTipoEmpresa() {
//		return tipoEmpresa;
//	}
//
//	public void setTipoEmpresa(MaestroColumnaDTO tipoEmpresa) {
//		this.tipoEmpresa = tipoEmpresa;
//	}
//	
}
