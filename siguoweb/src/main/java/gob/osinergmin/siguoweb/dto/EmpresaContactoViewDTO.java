package gob.osinergmin.siguoweb.dto;

import java.util.Date;

/**
 * Clase de dominio.
 * @author Erick Ortiz
 * @version 1.0
 */
public class EmpresaContactoViewDTO {
	private Long idEmpresaContacto;
	private String numeroDocIdentidad;
	private String nombre;
	private String apellidoPaterno;
	private String telefonoPersonal;
	private String telefonoContacto;
	private MaestroColumnaViewDTO nacionalidadContacto = new MaestroColumnaViewDTO();	
	private String apellidoMaterno;
	private String correoElectronico;
	private String cargo;
	private String telefonoVivienda;
	private Long idTipoDireccionEmpresa;
	private String principal;
	private Long telefono;
	private String celular;
	private String nacionalidad;	
	private String estado;	
	private MaestroColumnaViewDTO tipoDocumentoIdentidad = new MaestroColumnaViewDTO();
	private MaestroColumnaViewDTO tipoContacto = new MaestroColumnaViewDTO();		
	private Long idEmpresaSupervisora;
	private Long idUnidadSupervisada;
	private Long idSupervisoraEmpresa;				
	private Long idLocador;	
	private Long idEmpresaSupervisada;
	
	
	//adicionales
	private Integer index;		
	private String nombreCompleto;   
    	private String origenInformacion;      

    	private Long numTrazabilidad;
    	private Date fechaCreacion;
    	private String usuarioCreacion;
    	private String codigoYNumeroIdentificacion;
    
	private boolean tieneNombreCompleto;
	//sunat
	private String docIdeSunat;

	public EmpresaContactoViewDTO(){		
	}

	public Long getIdEmpresaContacto() {
		return idEmpresaContacto;
	}

	public void setIdEmpresaContacto(Long idEmpresaContacto) {
		this.idEmpresaContacto = idEmpresaContacto;
	}

	public String getNumeroDocIdentidad() {
		return numeroDocIdentidad;
	}

	public void setNumeroDocIdentidad(String numeroDocIdentidad) {
		this.numeroDocIdentidad = numeroDocIdentidad;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidoPaterno() {
		return apellidoPaterno;
	}

	public void setApellidoPaterno(String apellidoPaterno) {
		this.apellidoPaterno = apellidoPaterno;
	}

	public String getTelefonoPersonal() {
		return telefonoPersonal;
	}

	public void setTelefonoPersonal(String telefonoPersonal) {
		this.telefonoPersonal = telefonoPersonal;
	}

	public String getTelefonoContacto() {
		return telefonoContacto;
	}

	public void setTelefonoContacto(String telefonoContacto) {
		this.telefonoContacto = telefonoContacto;
	}

	public MaestroColumnaViewDTO getNacionalidadContacto() {
		return nacionalidadContacto;
	}

	public void setNacionalidadContacto(MaestroColumnaViewDTO nacionalidadContacto) {
		this.nacionalidadContacto = nacionalidadContacto;
	}

	public String getApellidoMaterno() {
		return apellidoMaterno;
	}

	public void setApellidoMaterno(String apellidoMaterno) {
		this.apellidoMaterno = apellidoMaterno;
	}

	public String getCorreoElectronico() {
		return correoElectronico;
	}

	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public String getTelefonoVivienda() {
		return telefonoVivienda;
	}

	public void setTelefonoVivienda(String telefonoVivienda) {
		this.telefonoVivienda = telefonoVivienda;
	}

	public Long getIdTipoDireccionEmpresa() {
		return idTipoDireccionEmpresa;
	}

	public void setIdTipoDireccionEmpresa(Long idTipoDireccionEmpresa) {
		this.idTipoDireccionEmpresa = idTipoDireccionEmpresa;
	}

	public String getPrincipal() {
		return principal;
	}

	public void setPrincipal(String principal) {
		this.principal = principal;
	}

	public Long getTelefono() {
		return telefono;
	}

	public void setTelefono(Long telefono) {
		this.telefono = telefono;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public MaestroColumnaViewDTO getTipoDocumentoIdentidad() {
		return tipoDocumentoIdentidad;
	}

	public void setTipoDocumentoIdentidad(MaestroColumnaViewDTO tipoDocumentoIdentidad) {
		this.tipoDocumentoIdentidad = tipoDocumentoIdentidad;
	}

	public MaestroColumnaViewDTO getTipoContacto() {
		return tipoContacto;
	}

	public void setTipoContacto(MaestroColumnaViewDTO tipoContacto) {
		this.tipoContacto = tipoContacto;
	}

	public Long getIdEmpresaSupervisora() {
		return idEmpresaSupervisora;
	}

	public void setIdEmpresaSupervisora(Long idEmpresaSupervisora) {
		this.idEmpresaSupervisora = idEmpresaSupervisora;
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

	public Long getIdEmpresaSupervisada() {
		return idEmpresaSupervisada;
	}

	public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
		this.idEmpresaSupervisada = idEmpresaSupervisada;
	}	    
    
//    public String getNombreCompleto() {
//        return nombreCompleto;
//    }
//
//    public void setNombreCompleto(String nombreCompleto) {
//        this.nombreCompleto = nombreCompleto;
//    }
	
	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}
    
	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
	
	public String getNombreCompleto() {
		if(this.nombreCompleto!=null && this.nombreCompleto.trim().length()>0){
			return this.nombreCompleto;
		}else{
			String retorno = ((apellidoPaterno!=null)? apellidoPaterno.toUpperCase():"")+ " " +
					 ((apellidoMaterno!=null)? apellidoMaterno.toUpperCase():"")+ " " +
					 ((nombre!=null)? nombre.toUpperCase():"");
			return retorno;
		}		
	}
	
	public String getOrigenInformacion() {
		return origenInformacion;
	}

	public void setOrigenInformacion(String origenInformacion) {
		this.origenInformacion = origenInformacion;
	}
	
	public String getDocIdeSunat() {
		return docIdeSunat;
	}

	public void setDocIdeSunat(String docIdeSunat) {
		this.docIdeSunat = docIdeSunat;
	}
	
	public boolean isTieneNombreCompleto() {
		if(this.nombre==null && this.apellidoMaterno==null && this.apellidoPaterno==null && this.nombreCompleto!=null)		
			return true;
		return false;
	}

	public void setTieneNombreCompleto(boolean tieneNombreCompleto) {
		this.tieneNombreCompleto = tieneNombreCompleto;
	}

	public Long getNumTrazabilidad() {
	    return numTrazabilidad;
	}

	public void setNumTrazabilidad(Long numTrazabilidad) {
	    this.numTrazabilidad = numTrazabilidad;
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

	public String getCodigoYNumeroIdentificacion() {
//	    return codigoYNumeroIdentificacion;
	    return tipoDocumentoIdentidad.getDescripcion() + " : "+numeroDocIdentidad;
	}

	public void setCodigoYNumeroIdentificacion(String codigoYNumeroIdentificacion) {
	    this.codigoYNumeroIdentificacion = codigoYNumeroIdentificacion;
	}
	
	
}

