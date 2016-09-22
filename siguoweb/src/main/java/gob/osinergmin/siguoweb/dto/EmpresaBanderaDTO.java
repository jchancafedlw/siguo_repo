/**
* Resumen		
* Objeto			: EmpresaBanderaDTO.java
* Descripción		: Clase DTO EmpresaBanderaDTO
* Fecha de Creación	: 13/08/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 07
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/
package gob.osinergmin.siguoweb.dto;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;

public class EmpresaBanderaDTO {
	private Long idEmpresaBandera;
	private String rzonScial;
	private String direccion;
	private String telefono;
	private String ruc;
	private String estado;
	private String fax;
	private String email;
	private String rprsntnteLgalNombre;
	private String rprsntnteLgalDni;
	private String rprsntnteTcnco;
	private String dmclioLgal;    
	private Long idUnidadSupervisada;
	private UbigeoDTO departamento;
	private UbigeoDTO provincia;
	private UbigeoDTO distrito;
	 
	public Long getIdEmpresaBandera() {
		return idEmpresaBandera;
	}
	
	public void setIdEmpresaBandera(Long idEmpresaBandera) {
		this.idEmpresaBandera = idEmpresaBandera;
	}
	
	public String getRzonScial() {
		return rzonScial;
	}
	
	public void setRzonScial(String rzonScial) {
		this.rzonScial = rzonScial;
	}
	public String getDireccion() {
		return direccion;
	}
	
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	public String getTelefono() {
		return telefono;
	}
	
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	
	public String getRuc() {
		return ruc;
	}
	
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	public String getFax() {
		return fax;
	}
	
	public void setFax(String fax) {
		this.fax = fax;
	}
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getRprsntnteLgalNombre() {
		return rprsntnteLgalNombre;
	}
	
	public void setRprsntnteLgalNombre(String rprsntnteLgalNombre) {
		this.rprsntnteLgalNombre = rprsntnteLgalNombre;
	}
	public String getRprsntnteLgalDni() {
		return rprsntnteLgalDni;
	}
	
	public void setRprsntnteLgalDni(String rprsntnteLgalDni) {
		this.rprsntnteLgalDni = rprsntnteLgalDni;
	}
	
	public String getRprsntnteTcnco() {
		return rprsntnteTcnco;
	}
	
	public void setRprsntnteTcnco(String rprsntnteTcnco) {
		this.rprsntnteTcnco = rprsntnteTcnco;
	}
	
	public String getDmclioLgal() {
		return dmclioLgal;
	}
	public void setDmclioLgal(String dmclioLgal) {
		this.dmclioLgal = dmclioLgal;
	}
	
	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}
	
	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}
	
	public UbigeoDTO getDepartamento() {
		return departamento;
	}
	
	public void setDepartamento(UbigeoDTO departamento) {
		this.departamento = departamento;
	}
	
	public UbigeoDTO getProvincia() {
		return provincia;
	}
	
	public void setProvincia(UbigeoDTO provincia) {
		this.provincia = provincia;
	}
	
	public UbigeoDTO getDistrito() {
		return distrito;
	}
	
	public void setDistrito(UbigeoDTO distrito) {
		this.distrito = distrito;
	}
}
